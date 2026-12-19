package com.yy.base.utils;

/* JADX INFO: loaded from: classes5.dex */
public class ResultException extends Exception {
    private int errorCode;
    private String errorMsg;

    public ResultException(int r2, String r3) {
        this(r2, r3, null);
    }

    public ResultException(int r3, String r4, Throwable r5) {
        super("errorCode: " + r3 + " errorMsg:" + r4, r5);
        this.errorCode = r3;
        this.errorMsg = r4;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }
}
