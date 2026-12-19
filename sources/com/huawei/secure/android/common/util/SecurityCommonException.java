package com.huawei.secure.android.common.util;

/* JADX INFO: loaded from: classes4.dex */
public class SecurityCommonException extends Exception {
    private String a;
    private String b;

    public SecurityCommonException() {
    }

    public SecurityCommonException(String r1) {
        super(r1);
        this.b = r1;
    }

    public SecurityCommonException(String r1, String r2) {
        this.a = r1;
        this.b = r2;
    }

    public SecurityCommonException(String r1, Throwable r2) {
        super(r1, r2);
    }

    public SecurityCommonException(Throwable r1) {
        super(r1);
    }

    public String getMsgDes() {
        return this.b;
    }

    public String getRetCd() {
        return this.a;
    }
}
