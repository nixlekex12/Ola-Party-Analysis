package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class ma {

    @SerializedName(RemoteMessageConst.DATA)
    @NotNull
    private HashMap<String, m0> a;

    public ma() {
        this.a = new HashMap();
    }

    @NotNull
    public final HashMap<String, m0> a() {
        return this.a;
    }
}
