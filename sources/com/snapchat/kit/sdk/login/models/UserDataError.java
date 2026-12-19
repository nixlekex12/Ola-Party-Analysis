package com.snapchat.kit.sdk.login.models;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes4.dex */
public class UserDataError {

    @SerializedName("errorType")
    private String mErrorType;

    public UserDataError() {
    }

    public String getErrorType() {
        return this.mErrorType;
    }
}
