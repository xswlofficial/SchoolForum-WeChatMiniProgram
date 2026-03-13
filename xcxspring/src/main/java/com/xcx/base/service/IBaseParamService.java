package com.xcx.base.service;

import com.xcx.base.entity.BaseParam;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author xswl
 * @since 12:24:26
 */
public interface IBaseParamService extends IService<BaseParam> {

    List<BaseParam> getParamListByBaseName(String baseName);
}
