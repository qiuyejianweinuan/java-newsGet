package com.yxy.newsget;

import com.yxy.newsget.domain.News;
import com.yxy.newsget.service.NewsService;
import com.yxy.newsget.service.NewsmodulesService;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;



/**
 * @author yangxinyu
 * @date 2023/3/26 18:59
 **/
@SpringBootTest
public class TestNewsGet {

    @Resource
    NewsmodulesService newsmodulesService;

    @Resource
    NewsService newsService;

    @Test
    public void test1() {
        System.out.println(newsmodulesService.getModuleIdByModuleName("新闻中心"));
    }

}
