package com.yxy.newsget;

import com.yxy.newsget.task.newsGetTask;
import com.yxy.newsget.utils.NewsUtil;
import jakarta.annotation.Resource;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

import java.io.IOException;


/**
 * @author yangxinyu
 * @date ${DATE} ${TIME}
 **/
@SpringBootApplication
@EnableScheduling
@MapperScan("com.yxy.newsget.mapper")
public class Main {


    public static void main(String[] args) throws IOException {
        SpringApplication.run(Main.class, args);
//        NewsUtil.getNewsDetails();
    }


}