package com.yxy.newsget.task;

import com.yxy.newsget.domain.News;
import com.yxy.newsget.service.NewsService;
import com.yxy.newsget.service.NewsmodulesService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.jsoup.Connection;
import org.jsoup.HttpStatusException;
import org.jsoup.Jsoup;
import org.jsoup.UnsupportedMimeTypeException;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;


import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @author yangxinyu
 * @date 2023/3/26 19:02
 **/
@Component
@Slf4j
public class newsGetTask {

    @Resource
    NewsService newsService;

    @Scheduled(cron = "0 0 12 * * ?")
    public void newsGet() throws IOException {
        executeTask();
    }

    public void executeTask() throws IOException {
        System.out.println("test run");
        String url1 = "https://www.163.com/";
        // 获取 页面对象
        int i = 0;
        Document document = Jsoup.connect(url1).get();
        Elements lis = document.getElementsByTag("li"); // 列出所有li元素
        for (Element li : lis) {
            if (li.getElementsByTag("a").isEmpty()) {
                continue;
            } else {
                i++;
                Element a = li.getElementsByTag("a").get(0);
                String title = a.text();
                //去除标题小于5个字的、非新闻的<li>标签
                String regex = ".{10,}";
                Pattern pattern = Pattern.compile(regex);
                Matcher match = pattern.matcher(title);
                if (!match.find()) {
                    continue;
                }
                String url = a.attr("href");

                if (url.contains("photoview") || url.contains("Redirect") || url.contains("{")) {
                    continue;
                }

                Document docu2 = null; // 这个是单个新闻的内容
                try {
                    // 先执行请求，获取响应（不直接 get()，这样能检查内容类型）
                    Connection.Response response = Jsoup.connect(url)
                            .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36")
                            .referrer("https://www.163.com")
                            .timeout(30000)
                            .ignoreContentType(false)  // 重要：默认 false，会检查 MIME 类型
                            .execute();  // 先 execute，不直接 get()

                    String contentType = response.contentType();

                    // 判断是否为 HTML 或 XML 类型（Jsoup 支持的）
                    if (contentType != null &&
                            (contentType.startsWith("text/html") ||
                                    contentType.contains("application/xml") ||
                                    contentType.contains("+xml"))) {

                        docu2 = response.parse();  // 只有 HTML 时才解析
                        // ... 正常处理 HTML 内容，提取标题、正文等

                    } else {
                        // 非 HTML 文件（如 PDF、图片、视频等），直接跳过
                        System.out.println("跳过非 HTML 文件: " + url + " (Content-Type: " + contentType + ")");
                        // 可选：记录日志或计数
                        continue;  // 或 continue;（如果在循环中）
                    }

                } catch (UnsupportedMimeTypeException e) {
                    // Jsoup 明确抛出的 MIME 不支持异常（如 application/pdf）
                    System.out.println("跳过不支持的 MIME 类型文件: " + url + " (" + e.getMessage() + ")");
                } catch (HttpStatusException e) {
                    // 403、404 等 HTTP 错误
                    System.out.println("HTTP 错误，跳过: " + url + " (Status: " + e.getStatusCode() + ")");
                } catch (IOException e) {
                    // 网络超时、连接失败等
                    System.out.println("网络异常，跳过: " + url + " (" + e.getMessage() + ")");
                } catch (Exception e) {
                    // 其他未知异常，防止崩溃
                    System.out.println("未知异常，跳过: " + url + " (" + e.getMessage() + ")");
                }


//                Document docu2 = Jsoup.connect(url)
//                        .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36")
//                        .referrer("https://www.163.com")  // 可选：添加来源页面
//                        .header("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,image/webp,*/*;q=0.8")
//                        .header("Accept-Language", "zh-CN,zh;q=0.9")
//                        .timeout(30000)  // 可选：增加超时
//                        .ignoreHttpErrors(true)  // 可选：忽略 HTTP 错误，继续获取响应（但对于 403 可能仍需检查 status）
//                        .get();
//                if(docu2 == null) return;
                Elements eles = null;
                if (docu2 != null) {
                    eles = docu2.getElementsByClass("post_crumb");
                }else{
                    continue;
                }
                //没有面包屑导航栏的忽略：不是正规新闻
                if (eles.isEmpty()) {
                    continue;
                }


                String avatar = null;
                String userName = null;
                // 查找用户头像
                Elements postWemediaAvatar = docu2.getElementsByClass("post_wemedia_avatar");
                if (!postWemediaAvatar.isEmpty()) {
                    Element element = postWemediaAvatar.get(0).getElementsByTag("a").get(0).getElementsByTag("img").get(0);

                    avatar = element.attr("src");
                }
                // 查找用户昵称
                Elements postName = docu2.getElementsByClass("post_wemedia_name");
                if (!postWemediaAvatar.isEmpty()) {
                    userName = postName.get(0).getElementsByTag("a").text();

                }
                // 模块名称
                String moduleName = eles.get(0).getElementsByTag("a").get(1).text();

                News news = new News();
                Document docDetail = Jsoup.connect(url).get();
                Elements titles = docDetail.getElementsByClass("post_title");
                if (titles.isEmpty()) {
                    continue;
                }
                i++;
                if (i >= 500) {
                    break;
                }
                String title1 = titles.get(0).html();
                Elements postBody = docDetail.getElementsByClass("post_body");
                if (!postBody.get(0).getElementsByTag("img").isEmpty()) {
                    Element img = postBody.get(0).getElementsByTag("img").get(0);
                    if (!img.attr("src").contains("logo")) {
                        news.setCover(img.attr("src"));
                    }
                }

                String content = postBody.get(0).html();


//                news.setCover();
                // 发布时间
                news.setNewsTime(new Date());
                // 链接
                news.setUrl(url);
                // 正文
                news.setContent(content);
                // 标题
                news.setTitle(title1);

                news.setAvatar(avatar);

                news.setType(moduleName);
                news.setAuthor(userName);
                // 写入数据库
                newsService.save(news);
                if (news.getAvatar() != null)
                    System.out.println(news.getTitle());
            }
        }
        log.info("本次爬取了{}条新闻", i);
        log.info("this is a scheduled method{}", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss:S").format(new Date()));

    }

}