package com.huawei.hms.support.api.entity.opendevice;

import com.huawei.hms.core.aidl.AbstractMessageEntity;
import com.huawei.hms.core.aidl.annotation.Packed;

/* JADX INFO: loaded from: classes4.dex */
public class OdidResp extends AbstractMessageEntity {

    @Packed
    public String id;

    public OdidResp() {
    }

    public String getId() {
        return this.id;
    }

    public void setId(String r1) {
        this.id = r1;
    }
}
