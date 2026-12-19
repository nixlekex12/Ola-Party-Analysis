package com.huawei.hms.push.ups.entity;

/* JADX INFO: loaded from: classes4.dex */
public class TokenResult extends CodeResult {
    public String c;

    public TokenResult() {
    }

    public TokenResult(int r1) {
        super(r1);
    }

    public TokenResult(int r1, String r2) {
        super(r1, r2);
    }

    public TokenResult(String r1) {
        this.c = r1;
    }

    public String getToken() {
        return this.c;
    }

    public void setToken(String r1) {
        this.c = r1;
    }
}
