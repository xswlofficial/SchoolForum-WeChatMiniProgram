package com.xcx.base.service.impl;

import com.xcx.base.entity.BaseParam;
import com.xcx.base.mapper.BaseParamMapper;
import com.xcx.base.service.IBaseParamService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author xswl
 * @since 12:24:26
 */
@Service
public class BaseParamServiceImpl extends ServiceImpl<BaseParamMapper, BaseParam> implements IBaseParamService {

    @Override
    public List<BaseParam> getParamListByBaseName(String baseName) {
        return this.baseMapper.getParamListByBaseName(baseName);
    }
}
