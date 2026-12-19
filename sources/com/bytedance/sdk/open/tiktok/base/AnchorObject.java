package com.bytedance.sdk.open.tiktok.base;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.google.gson.e;

/* JADX INFO: loaded from: classes2.dex */
public class AnchorObject {

    @SerializedName("anchor_business_type")
    int mAnchorBusinessType;

    @SerializedName("anchor_content")
    String mAnchorContent;

    @SerializedName("anchor_title")
    String mAnchorTitle;

    public AnchorObject() {
    }

    public static AnchorObject unserialize(Bundle r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        String r4 = r3.getString("_aweme_open_sdk_params_anchor_info");
    L10:
        e = move-exception;
        e.printStackTrace();
    L12:
        return null;
    L7:
        if (TextUtils.isEmpty(r4) == true) goto L12;
        return (AnchorObject) new e().l(r4, AnchorObject.class);
    }

    public int getAnchorBusinessType() {
        return this.mAnchorBusinessType;
    }

    public String getAnchorContent() {
        return this.mAnchorContent;
    }

    public String getAnchorTitle() {
        return this.mAnchorTitle;
    }

    public void serialize(Bundle r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        r3.putString("_aweme_open_sdk_params_anchor_info", new e().u(this));
    }

    public void setAnchorBusinessType(int r1) {
        this.mAnchorBusinessType = r1;
    }

    public void setAnchorContent(String r1) {
        this.mAnchorContent = r1;
    }

    public void setAnchorTitle(String r1) {
        this.mAnchorTitle = r1;
    }
}
