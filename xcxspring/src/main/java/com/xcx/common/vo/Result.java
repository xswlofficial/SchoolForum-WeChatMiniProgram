package com.xcx.common.vo;

import com.xcx.common.constant.ResultConstant;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Result<T> {
    private Integer code;
    private String msg;
    private T data;

    public static <T> Result<T> success() {
        return new Result<>(ResultConstant.SUCCESS.getCode(), ResultConstant.SUCCESS.getMsg(), null);
    }

    public static <T> Result<T> success(T data) {
        return new Result<>(ResultConstant.SUCCESS.getCode(), ResultConstant.SUCCESS.getMsg(), data);
    }

    public static <T> Result<T> success(T data, String msg) {
        return new Result<>(ResultConstant.SUCCESS.getCode(), msg, data);
    }

    public static <T> Result<T> success( String msg) {
        return new Result<>(ResultConstant.SUCCESS.getCode(), msg, null);
    }

    public static <T> Result<T> fail() {
        return new Result<>(ResultConstant.FAIL.getCode(), ResultConstant.FAIL.getMsg(),null);
    }

    public static <T> Result<T> fail(Integer code) {
        return new Result<>(code,ResultConstant.FAIL.getMsg(),null);
    }

    public static <T> Result<T> fail(Integer code, String msg) {
        return new Result<>(code, msg, null);
    }
}
