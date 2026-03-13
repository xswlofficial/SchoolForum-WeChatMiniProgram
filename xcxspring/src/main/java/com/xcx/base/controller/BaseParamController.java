package com.xcx.base.controller;

import com.xcx.base.entity.BaseParam;
import com.xcx.base.service.IBaseParamService;
import com.xcx.common.vo.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author xswl
 * @since 12:24:26
 */
@Tag(name = "基础模块", description = "基础模块接口列表")
@RestController
@RequestMapping("/base")
public class BaseParamController {
    @Autowired
    private IBaseParamService baseParamService;

    @GetMapping
    public Result<List<BaseParam>> getAll(){
        List<BaseParam> list = baseParamService.list();
        return Result.success(list);
    }

    @Operation(summary = "查询参数列表")
    @GetMapping("/{baseName}")
    public Result<List<BaseParam>> getParamListByBaseName(@PathVariable("baseName") String baseName){
        List<BaseParam> list = baseParamService.getParamListByBaseName(baseName);
        return Result.success(list);
    }
}
