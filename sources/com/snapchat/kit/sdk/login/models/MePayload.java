package com.snapchat.kit.sdk.login.models;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.actions.SearchIntents;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class MePayload implements Serializable {

    @SerializedName(SearchIntents.EXTRA_QUERY)
    private final String mQuery;

    @SerializedName("variables")
    private final Map<String, Object> mVariables;

    public MePayload(@NonNull String r1, @Nullable Map<String, Object> r2) {
        this.mQuery = r1;
        this.mVariables = r2;
    }
}
