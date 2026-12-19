package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class u3 {

    @SerializedName(RemoteMessageConst.DATA)
    @NotNull
    private HashMap<String, String> a;

    public u3() {
        this.a = new HashMap();
    }

    @NotNull
    public final HashMap<String, String> a() {
        return this.a;
    }
}
