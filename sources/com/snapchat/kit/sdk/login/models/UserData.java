package com.snapchat.kit.sdk.login.models;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes4.dex */
public class UserData {

    @SerializedName("me")
    MeData mMe;

    public UserData() {
    }

    public MeData getMe() {
        return this.mMe;
    }
}
