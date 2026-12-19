package com.huawei.hms.aaid.entity;

import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.core.aidl.annotation.Packed;

/* JADX INFO: loaded from: classes4.dex */
public class TokenReq implements IMessageEntity {

    @Packed
    public String aaid;

    @Packed
    public String appId;

    @Packed
    public boolean firstTime;

    @Packed
    public boolean isFastApp;

    @Packed
    public boolean isMultiSender;

    @Packed
    public String packageName;

    @Packed
    public String projectId;

    @Packed
    public String scope;

    @Packed
    public String subjectId;

    public TokenReq() {
        this.isMultiSender = false;
        this.isFastApp = false;
    }

    public String getAaid() {
        return this.aaid;
    }

    public String getAppId() {
        return this.appId;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public String getProjectId() {
        return this.projectId;
    }

    public String getScope() {
        return this.scope;
    }

    public String getSubjectId() {
        return this.subjectId;
    }

    public boolean isFastApp() {
        return this.isFastApp;
    }

    public boolean isFirstTime() {
        return this.firstTime;
    }

    public boolean isMultiSender() {
        return this.isMultiSender;
    }

    public void setAaid(String r1) {
        this.aaid = r1;
    }

    public void setAppId(String r1) {
        this.appId = r1;
    }

    public void setFastApp(boolean r1) {
        this.isFastApp = r1;
    }

    public void setFirstTime(boolean r1) {
        this.firstTime = r1;
    }

    public void setMultiSender(boolean r1) {
        this.isMultiSender = r1;
    }

    public void setPackageName(String r1) {
        this.packageName = r1;
    }

    public void setProjectId(String r1) {
        this.projectId = r1;
    }

    public void setScope(String r1) {
        this.scope = r1;
    }

    public void setSubjectId(String r1) {
        this.subjectId = r1;
    }

    public String toString() {
        StringBuffer r0 = new StringBuffer();
        r0.append(TokenReq.class.getName());
        r0.append("{");
        r0.append("pkgName: ");
        r0.append(this.packageName);
        r0.append(",isFirstTime: ");
        r0.append(this.firstTime);
        r0.append(",scope:");
        r0.append(this.scope);
        r0.append(",appId:");
        r0.append(this.appId);
        r0.append(",projectId:");
        r0.append(this.projectId);
        r0.append(",subjectId:");
        r0.append(this.subjectId);
        r0.append("}");
        return r0.toString();
    }
}
