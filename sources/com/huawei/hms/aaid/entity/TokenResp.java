package com.huawei.hms.aaid.entity;

import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.core.aidl.annotation.Packed;

/* JADX INFO: loaded from: classes4.dex */
public class TokenResp implements IMessageEntity {

    @Packed
    public String belongId;

    @Packed
    public int retCode;

    @Packed
    public String subjectId;

    @Packed
    public String token;

    public TokenResp() {
        this.token = "";
        this.retCode = 0;
    }

    public String getBelongId() {
        return this.belongId;
    }

    public int getRetCode() {
        return this.retCode;
    }

    public String getSubjectId() {
        return this.subjectId;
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

    public void setSubjectId(String r1) {
        this.subjectId = r1;
    }

    public void setToken(String r1) {
        this.token = r1;
    }
}
