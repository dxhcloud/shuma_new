package com.cyuanli.techno.bean;

/**
 * @Description: 响应码枚举，参考HTTP状态码的语义
 */
public enum ResultCode {
    /* 成功 */
    SUCCESS("200", "success"),
    /* 失败 */
    FAIL("400", "failure"),

    /* 参考HTTP状态码 */
    NO_PERMISSION("403", "need authorities"),//没有权限
    LOGIN_NO("402", "need login"),//未登录
    LOGIN_FAIL("401", "login failure"),//登录失败
    LOGIN_SUCCESS("200", "login success"),//登录成功
    LOGOUT_SUCCESS("200", "logout success"),//退出登录
    SESSION_EXPIRES("101", "session expires"),//会话到期
    SESSION_EXPIRES_OTHER_LOGIN("101", "session expires! other users login");//会话到期,其他用户登录


    private String code;
    private String message;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    /**
     *
     * @param code
     * @param message
     */
    ResultCode(String code, String message) {
        this.code = code;
        this.message = message;
    }

}
