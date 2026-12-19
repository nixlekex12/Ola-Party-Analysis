package com.huawei.hms.aaid.entity;

import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.core.aidl.annotation.Packed;

/* JADX INFO: loaded from: classes4.dex */
public class DeleteTokenReq implements IMessageEntity {

    @Packed
    public String appId;

    @Packed
    public int deleteType;

    @Packed
    public boolean isFastApp;

    @Packed
    public boolean isMultiSender;

    @Packed
    public String pkgName;

    @Packed
    public String projectId;

    @Packed
    public String scope;

    @Packed
    public String subjectId;

    @Packed
    public String token;

    public DeleteTokenReq() {
        this.isMultiSender = false;
        this.deleteType = 0;
        this.isFastApp = false;
    }

    public String getAppId() {
        return this.appId;
    }

    public int getDeleteType() {
        return this.deleteType;
    }

    public String getPkgName() {
        return this.pkgName;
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

    public String getToken() {
        return this.token;
    }

    public boolean isFastApp() {
        return this.isFastApp;
    }

    public boolean isMultiSender() {
        return this.isMultiSender;
    }

    public void setAppId(String r1) {
        this.appId = r1;
    }

    public void setDeleteType(int r1) {
        this.deleteType = r1;
    }

    public void setFastApp(boolean r1) {
        this.isFastApp = r1;
    }

    public void setMultiSender(boolean r1) {
        this.isMultiSender = r1;
    }

    public void setPkgName(String r1) {
        this.pkgName = r1;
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

    public void setToken(String r1) {
        this.token = r1;
    }

    public String toString() {
        StringBuffer r0 = new StringBuffer();
        r0.append(DeleteTokenReq.class.getName());
        r0.append("{");
        r0.append("pkgName: ");
        r0.append(this.pkgName);
        r0.append(",scope:");
        r0.append(this.scope);
        r0.append(",appId:");
        r0.append(this.appId);
        r0.append(",projectId:");
        r0.append(this.projectId);
        r0.append(",subjectId:");
        r0.append(this.subjectId);
        r0.append(",subjectId:");
        r0.append(this.subjectId);
        r0.append("}");
        return r0.toString();
    }
}
