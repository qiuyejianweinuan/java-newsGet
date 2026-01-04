package com.yxy.newsget.service;

import com.yxy.newsget.domain.Newsmodules;
import com.baomidou.mybatisplus.extension.service.IService;
import org.springframework.stereotype.Service;

/**
* @author yangxinyu
* @description 针对表【newsmodules】的数据库操作Service
* @createDate 2023-03-26 18:29:16
*/
@Service
public interface NewsmodulesService extends IService<Newsmodules> {
    Integer getModuleIdByModuleName(String moduleName);
}
