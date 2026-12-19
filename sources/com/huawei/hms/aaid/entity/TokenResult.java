package com.huawei.hms.aaid.entity;

import com.huawei.hms.core.aidl.annotation.Packed;
import com.huawei.hms.support.api.client.Result;

/* JADX INFO: loaded from: classes4.dex */
public class TokenResult extends Result {

    @Packed
    public String belongId;

    @Packed
    public int retCode;

    @Packed
    public String token;

    public TokenResult() {
        this.token = "";
        this.retCode = 0;
    }

    public String getBelongId() {
        return this.belongId;
    }

    public int getRetCode() {
        return this.retCode;
    }

    public String getToken() {
        return this.token;
    }

    public void setBelongId(String r1) {
        this.belongId = r1;
    }

    public void setRetCode(int r1) {
        this.retCode = r1;
    }

    public void setToken(String r1) {
        this.token = r1;
    }
}
