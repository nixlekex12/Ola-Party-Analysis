package com.snapchat.kit.sdk.login.models;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes4.dex */
public class MeData {

    @SerializedName("displayName")
    private String displayName;

    @SerializedName("externalId")
    private String externalId;

    @SerializedName("bitmoji")
    private UserBitmojiData mBitmojiData;

    public MeData() {
    }

    public UserBitmojiData getBitmojiData() {
        return this.mBitmojiData;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public String getExternalId() {
        return this.externalId;
    }
}
