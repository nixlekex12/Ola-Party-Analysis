package com.huawei.hms.support.api.entity.opendevice;

import android.app.PendingIntent;
import com.huawei.hms.core.aidl.AbstractMessageEntity;
import com.huawei.hms.core.aidl.annotation.Packed;

/* JADX INFO: loaded from: classes4.dex */
public class OaidResp extends AbstractMessageEntity {

    @Packed
    public String id;

    @Packed
    public boolean isTrackLimited;

    @Packed
    public PendingIntent settingIntent;

    public OaidResp() {
    }

    public String getId() {
        return this.id;
    }

    public PendingIntent getSettingIntent() {
        return this.settingIntent;
    }

    public boolean isTrackLimited() {
        return this.isTrackLimited;
    }

    public void setId(String r1) {
        this.id = r1;
    }

    public void setSettingIntent(PendingIntent r1) {
        this.settingIntent = r1;
    }

    public void setTrackLimited(boolean r1) {
        this.isTrackLimited = r1;
    }
}
