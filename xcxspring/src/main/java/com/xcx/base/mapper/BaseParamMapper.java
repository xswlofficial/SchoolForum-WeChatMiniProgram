package com.xcx.base.mapper;

import com.xcx.base.entity.BaseParam;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author xswl
 * @since 12:24:26
 */
public interface BaseParamMapper extends BaseMapper<BaseParam> {

    @Select("select * from m_base_param where base_name = #{baseName} order by priority")
    List<BaseParam> getParamListByBaseName(String baseName);
}
