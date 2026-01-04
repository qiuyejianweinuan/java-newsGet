package com.yxy.newsget.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.yxy.newsget.domain.Newsmodules;
import com.yxy.newsget.service.NewsmodulesService;
import com.yxy.newsget.mapper.NewsmodulesMapper;
import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.annotation.Resource;
/**
 * @author yangxinyu
 * @description 针对表【newsmodules】的数据库操作Service实现
 * @createDate 2023-03-26 18:29:16
 */
@Service
public class NewsmodulesServiceImpl extends ServiceImpl<NewsmodulesMapper, Newsmodules>
        implements NewsmodulesService {

    @Resource
    NewsmodulesMapper newsmodulesMapper;

    @Override
    public Integer getModuleIdByModuleName(String moduleName) {
        QueryWrapper<Newsmodules> queryWrapper = new QueryWrapper<Newsmodules>();
        queryWrapper.eq("name", moduleName);
        Newsmodules newsmodules = newsmodulesMapper.selectOne(queryWrapper);
        if(newsmodules == null){
            return null;
        }
        return newsmodules.getId();
    }
}




