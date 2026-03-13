package com.xcx.common.constant;

public enum ResultConstant {
    SUCCESS(20000, "操作成功"),
    FAIL(20001, "操作失败"),
    FAIL_LOGIN_ERROR(20002,"用户名或密码错误"),
    FAIL_NO_LOGIN(20003,"请先登录"),
    FAIL_NO_AUTH(20004,"权限不足"),
    FAIL_FILE_UPLOAD_ERROR(20010,"文件上传失败"),
    FAIL_FILE_UPLOAD_NULL(20011,"文件上传失败");

    private final Integer code;
    private final String msg;

    private ResultConstant(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public Integer getCode() {
        return this.code;
    }

    public String getMsg() {
        return this.msg;
    }
}
