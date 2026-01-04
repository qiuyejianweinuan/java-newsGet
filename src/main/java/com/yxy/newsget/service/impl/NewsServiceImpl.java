package com.yxy.newsget.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yxy.newsget.domain.News;
import com.yxy.newsget.service.NewsService;
import com.yxy.newsget.mapper.NewsMapper;
import org.springframework.stereotype.Service;

/**
* @author yangxinyu
* @description 针对表【news】的数据库操作Service实现
* @createDate 2023-04-14 18:50:30
*/
@Service
public class NewsServiceImpl extends ServiceImpl<NewsMapper, News>
    implements NewsService{

}




