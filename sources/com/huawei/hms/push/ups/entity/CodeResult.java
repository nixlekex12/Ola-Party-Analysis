package com.huawei.hms.push.ups.entity;

/* JADX INFO: loaded from: classes4.dex */
public class CodeResult {
    public int a;
    public String b;

    public CodeResult() {
    }

    public CodeResult(int r1) {
        this.a = r1;
    }

    public CodeResult(int r1, String r2) {
        this.a = r1;
        this.b = r2;
    }

    public String getReason() {
        return this.b;
    }

    public int getReturnCode() {
        return this.a;
    }

    public void setReason(String r1) {
        this.b = r1;
    }

    public void setReturnCode(int r1) {
        this.a = r1;
    }
}
