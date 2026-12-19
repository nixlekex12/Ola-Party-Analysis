package com.zing.zalo.zalosdk.core.exception;

/* JADX INFO: loaded from: classes10.dex */
public class PreloadException extends Exception {
    private String msg;

    public PreloadException(String r1) {
        this.msg = r1;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.msg;
    }
}
