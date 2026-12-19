package com.huawei.hms.aaid.entity;

import com.huawei.hms.core.aidl.IMessageEntity;

/* JADX INFO: loaded from: classes4.dex */
public class AAIDResult implements IMessageEntity {
    public String id;

    public AAIDResult() {
    }

    public String getId() {
        return this.id;
    }

    public void setId(String r1) {
        this.id = r1;
    }
}
