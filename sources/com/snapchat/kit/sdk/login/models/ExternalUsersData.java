package com.snapchat.kit.sdk.login.models;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ExternalUsersData {

    @SerializedName("users")
    private List<MeData> mUsers;

    public ExternalUsersData() {
    }

    public List<MeData> getUsers() {
        return this.mUsers;
    }
}
