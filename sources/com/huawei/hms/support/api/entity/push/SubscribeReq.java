package com.huawei.hms.support.api.entity.push;

import android.content.Context;
import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.core.aidl.annotation.Packed;
import com.huawei.hms.push.s;
import com.huawei.hms.utils.Util;

/* JADX INFO: loaded from: classes4.dex */
public class SubscribeReq implements IMessageEntity {

    @Packed
    public String appId;

    @Packed
    public boolean isFastApp;

    @Packed
    public String operation;

    @Packed
    public String packageName;

    @Packed
    public String projectId;

    @Packed
    public String subjectId;

    @Packed
    public String token;

    @Packed
    public String topic;

    public SubscribeReq() {
        this.isFastApp = false;
    }

    public SubscribeReq(Context r2, String r3, String r4) {
        this.isFastApp = false;
        this.packageName = r2.getPackageName();
        this.operation = r3;
        this.topic = r4;
        this.appId = Util.getAppId(r2);
        this.projectId = s.c(r2);
    }

    public String getAppId() {
        return this.appId;
    }

    public String getOperation() {
        return this.operation;
    }

    public String getPackageName() {
        return this.packageName;
    }

    public String getProjectId() {
        return this.projectId;
    }

    public String getSubjectId() {
        return this.subjectId;
    }

    public String getToken() {
        return this.token;
    }

    public String getTopic() {
        return this.topic;
    }

    public boolean isFastApp() {
        return this.isFastApp;
    }

    public void setAppId(String r1) {
        this.appId = r1;
    }

    public void setFastApp(boolean r1) {
        this.isFastApp = r1;
    }

    public void setOperation(String r1) {
        this.operation = r1;
    }

    public void setPackageName(String r1) {
        this.packageName = r1;
    }

    public void setProjectId(String r1) {
        this.projectId = r1;
    }

    public void setSubjectId(String r1) {
        this.subjectId = r1;
    }

    public void setToken(String r1) {
        this.token = r1;
    }

    public void setTopic(String r1) {
        this.topic = r1;
    }

    public String toString() {
        return "SubscribeReq{packageName='" + this.packageName + "', operation='" + this.operation + "'}";
    }
}
