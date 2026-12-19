package com.snapchat.kit.sdk.login.models;

import androidx.annotation.NonNull;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class GraphQLResponse<T> {

    @SerializedName(RemoteMessageConst.DATA)
    private T mData;

    @SerializedName("errors")
    private List<UserDataError> mErrors;

    public GraphQLResponse() {
    }

    public T getData() {
        return this.mData;
    }

    @NonNull
    public List<UserDataError> getErrors() {
        if (this.mErrors != null) goto L6;
        this.mErrors = new ArrayList();
    L6:
        return this.mErrors;
    }

    public boolean hasError() {
        return !getErrors().isEmpty();
    }
}
