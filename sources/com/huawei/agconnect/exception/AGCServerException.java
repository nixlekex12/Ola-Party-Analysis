package com.huawei.agconnect.exception;

/* JADX INFO: loaded from: classes4.dex */
public class AGCServerException extends AGCException {
    private int retCode;

    public AGCServerException(String r1, int r2) {
        super(r1, r2);
    }

    public AGCServerException(String r1, int r2, int r3) {
        this(r1, r2);
        this.retCode = r3;
    }

    public int getRetCode() {
        return this.retCode;
    }
}
