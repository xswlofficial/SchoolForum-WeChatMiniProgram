package com.xcx.user.controller;

import com.xcx.common.constant.ResultConstant;
import com.xcx.common.vo.Result;
import com.xcx.user.entity.User;
import com.xcx.user.service.IUserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author xswl
 * @since 12:21:40
 */
@Tag(name = "用户模块", description = "用户模块接口列表")
@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private IUserService userService;

    @Secured("ROLE_ADMIN")
    @Operation(summary = "查询所有用户")
    @GetMapping("/all")
    public Result<List<User>> getAll() {
        userService.list();
        return Result.success(userService.list());
    }

    @Operation(summary = "判断用户名是否被使用")
    @GetMapping("/count/{username}")
    public Result<Integer> countUserByName(@PathVariable("username") String username) {
        Integer count = userService.countUserByName(username);
        return Result.success(count);
    }

    //发送验证码
    @Operation(summary = "发送验证码")
    @GetMapping("/sms/{phone}")
    public Result<Object> sendSms(@PathVariable("phone") String phone) {
        userService.sendSms(phone);
        return Result.success();
    }

    //校验验证码
    @Operation(summary = "校验验证码")
    @GetMapping("/sms/check")
    public Result<Boolean> checkSmsCode(@RequestParam("phone") String phone, @RequestParam("code") String code) {
        boolean isValid = userService.checkSmsCode(phone, code);
        return Result.success(isValid);
    }

    @Operation(summary = "用户注册")
    @PostMapping("/reg")
    public Result<User> regUser(@RequestBody User user) {
        userService.regUser(user);
        return Result.success(user);
    }

    @Operation(summary = "获取用户信息")
    @GetMapping("/info")
    public Result<User> getUserInfo(@RequestParam("token") String token) {
        User user = userService.getUserInfo(token);
        if (user != null) {
            return Result.success(user);
        }
        return Result.fail(ResultConstant.FAIL_NO_LOGIN.getCode(), ResultConstant.FAIL_NO_LOGIN.getMsg());
    }

    @Operation(summary = "更新头像")
    @PutMapping("/avatar")
    public Result<Map<String, Object>> updateUserAvatar(@RequestParam("userId")  Integer userId,
                                                        @RequestParam("avatar") String avatar) {
        Map<String, Object> data = userService.updateUserAvatar(userId, avatar);
        return Result.success(data);
    }

    @Operation(summary = "更新用户名")
    @PutMapping("/username")
    public Result<Map<String, Object>> updateUsername(@RequestParam("userId")  Integer userId,
                                                        @RequestParam("username") String username) {
        Map<String, Object> data = userService.updateUsername(userId, username);
        return Result.success(data);
    }

    @Operation(summary = "更新性别")
    @PutMapping("/sex")
    public Result<Map<String, Object>> updateSex(@RequestParam("userId")  Integer userId,
                                                        @RequestParam("sex") String sex) {
        Map<String, Object> data = userService.updateSex(userId, sex);
        return Result.success(data);
    }

    @Operation(summary = "更新学院")
    @PutMapping("/school")
    public Result<Map<String, Object>> updateSchool(@RequestParam("userId")  Integer userId,
                                                        @RequestParam("school") String school) {
        Map<String, Object> data = userService.updateSchool(userId, school);
        return Result.success(data);
    }

    @Operation(summary = "更新电话")
    @PutMapping("/phone")
    public Result<Map<String, Object>> updatePhone(@RequestParam("userId")  Integer userId,
                                                        @RequestParam("phone") String phone) {
        Map<String, Object> data = userService.updatePhone(userId, phone);
        return Result.success(data);
    }

    @Operation(summary = "微信登录")
    @PostMapping("/wxlogin")
    public Result<String> wxlogin(@RequestParam("jscode") String jscode) {
        String token = userService.wxlogin(jscode);
        return Result.success(token, "微信登录成功");
    }
}
