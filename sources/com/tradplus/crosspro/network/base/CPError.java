package com.tradplus.crosspro.network.base;

/* JADX INFO: loaded from: classes4.dex */
public class CPError {
    protected String code;
    protected String desc;

    public CPError(String r1, String r2) {
        this.code = r1;
        this.desc = r2;
    }

    public String getCode() {
        return this.code;
    }

    public String getDesc() {
        return this.desc;
    }

    public String printStackTrace() {
        return "code[ " + this.code + " ],desc[ " + this.desc + " ]";
    }
}
