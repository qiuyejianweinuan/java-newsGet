package com.yxy.newsget.utils;

import com.yxy.newsget.domain.News;
import com.yxy.newsget.domain.Newsmodules;
import com.yxy.newsget.service.NewsmodulesService;
import lombok.extern.slf4j.Slf4j;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.net.SocketTimeoutException;
import java.sql.Wrapper;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * @author yangxinyu
 * @date 2023/3/23 22:23
 **/
@Slf4j
@Component
public class NewsUtil {

    public static void getNews() throws IOException {
        String url = "https://www.163.com/";
        // 获取 页面对象
        Document document = Jsoup.connect(url).get();
        Elements lis = document.getElementsByTag("li");
        for (Element li : lis) {
            if (li.getElementsByTag("a").size() == 0) {
                continue;
            } else {
                Element a = li.getElementsByTag("a").get(0);
                String title = a.text();
                //去除标题小于5个字的、非新闻的<li>标签
                String regex = ".{10,}";
                Pattern pattern = Pattern.compile(regex);
                Matcher match = pattern.matcher(title);
                if (!match.find()) {
                    continue;
                }
                String newsUrl = a.attr("href");

//                getNewsDetails(newsUrl);
            }
        }
    }


    public static void getNewsDetails() throws IOException {
        int count = 0;
        System.out.println("test run" + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
        String url1 = "https://www.163.com/";
        // 获取 页面对象
        Document document = Jsoup.connect(url1).get();
        Elements lis = document.getElementsByTag("li");
        int i = 0;
        for (Element li : lis) {
            if (li.getElementsByTag("a").size() == 0) {
                continue;
            } else {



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

                Document docu2 = Jsoup.connect(url).get();
                Elements eles = docu2.getElementsByClass("post_crumb");
                //没有面包屑导航栏的忽略：不是正规新闻
                if (eles.size() == 0) {
                    continue;
                }


                String avatar = null;
                String userName = null;
                // 查找用户头像
                Elements postWemediaAvatar = docu2.getElementsByClass("post_wemedia_avatar");
                if (postWemediaAvatar.size() > 0) {
                    Element element = postWemediaAvatar.get(0).getElementsByTag("a").get(0).getElementsByTag("img").get(0);

                    avatar = element.attr("src");
                }
                // 查找用户昵称
                Elements postName = docu2.getElementsByClass("post_wemedia_name");
                if (postWemediaAvatar.size() > 0) {
                    userName = postName.get(0).getElementsByTag("a").text();

                }
                // 模块名称
                String moduleName = eles.get(0).getElementsByTag("a").get(1).text();

                News news = new News();
                Document docDetail = Jsoup.connect(url).get();
                Elements titles = docDetail.getElementsByClass("post_title");
                if (titles.size() == 0) {
                    continue;
                }
                i++;
                if (i >= 500) {
                    break;
                }
                String title1 = titles.get(0).html();
                Elements postBody = docDetail.getElementsByClass("post_body");
                if (postBody.get(0).getElementsByTag("img").size() != 0) {
                    Element img = postBody.get(0).getElementsByTag("img").get(0);
                    if(!img.attr("src").contains("logo")){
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

                if (news.getAvatar() != null)
                    System.out.println(news.getTitle());
            }
        }
        log.info("本次爬取了{}条新闻", i);
        log.info("this is a scheduled method" + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss:S").format(new Date()));

    }

//    public static News getNewsDetails(String url) throws IOException {
//        //图集类忽略，Redirect表示广告类忽略
//        if (url.contains("photoview") || url.contains("Redirect") || url.contains("{")) {
//            return null;
//        }
//
//        Document docu2 = Jsoup.connect(url).get();
//        Elements eles = docu2.getElementsByClass("post_crumb");
//        //没有面包屑导航栏的忽略：不是正规新闻
//        if (eles.size() == 0) {
//            return null;
//        }
//        String moduleName = eles.get(0).getElementsByTag("a").get(1).text();
//
//        News news = new News();
//        Document document = Jsoup.connect(url).get();
//        Elements titles = document.getElementsByClass("post_title");
//        String title = titles.get(0).html();
//        Elements postBody = document.getElementsByClass("post_body");
//        String content = postBody.get(0).html();
//        Integer moduleId = newsmodulesService.getModuleIdByModuleName(moduleName);
//
//        if (moduleId == null) {
//            return null;
//        }
//        news.setModuleId(moduleId);
//        // 发布时间
//        news.setNewsTime(new Date());
//        // 链接
//        news.setUrl(url);
//        // 正文
//        news.setContent(content);
//        // 标题
//        news.setTitle(title);
//
//        return news;
//
//    }
}
