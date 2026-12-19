package com.bytedance.sdk.open.tiktok.base;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.google.gson.e;

/* JADX INFO: loaded from: classes2.dex */
public class MicroAppInfo {

    @SerializedName("appId")
    private String appId;

    @SerializedName("appTitle")
    private String appTitle;

    @SerializedName("appUrl")
    private String appUrl;

    @SerializedName("description")
    private String description;

    public MicroAppInfo() {
    }

    public static MicroAppInfo unserialize(Bundle r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        String r4 = r3.getString("_aweme_open_sdk_params_micro_app_info");
    L10:
        e = move-exception;
        e.printStackTrace();
    L12:
        return null;
    L7:
        if (TextUtils.isEmpty(r4) == true) goto L12;
        return (MicroAppInfo) new e().l(r4, MicroAppInfo.class);
    }

    public String getAppId() {
        return this.appId;
    }

    public String getAppTitle() {
        return this.appTitle;
    }

    public String getAppUrl() {
        return this.appUrl;
    }

    public String getDescription() {
        return this.description;
    }

    public void serialize(Bundle r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        r3.putString("_aweme_open_sdk_params_micro_app_info", new e().u(this));
    }

    public void setAppId(String r1) {
        this.appId = r1;
    }

    public void setAppTitle(String r1) {
        this.appTitle = r1;
    }

    public void setAppUrl(String r1) {
        this.appUrl = r1;
    }

    public void setDescription(String r1) {
        this.description = r1;
    }
}
