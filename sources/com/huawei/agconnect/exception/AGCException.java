package com.huawei.agconnect.exception;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AGCException extends Exception {
    private int code;
    private String errMsg;

    public AGCException(String r1, int r2) {
        this.code = r2;
        this.errMsg = r1;
    }

    public int getCode() {
        return this.code;
    }

    public String getErrMsg() {
        return this.errMsg;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return " code: " + this.code + " message: " + this.errMsg;
    }
}
