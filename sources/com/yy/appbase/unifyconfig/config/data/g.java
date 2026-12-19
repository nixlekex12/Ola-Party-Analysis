package com.yy.appbase.unifyconfig.config.data;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class g {

    @SerializedName("key")
    @Nullable
    private String a;

    @SerializedName("value")
    @Nullable
    private String b;

    @SerializedName(RemoteMessageConst.Notification.COLOR)
    @Nullable
    private String c;

    @SerializedName("testSize")
    private int d;

    @SerializedName("textStyle")
    private int e;

    public g() {
    }

    @Nullable
    public final String a() {
        return this.c;
    }

    @Nullable
    public final String b() {
        return this.a;
    }

    public final int c() {
        return this.d;
    }

    public final int d() {
        return this.e;
    }

    @Nullable
    public final String e() {
        return this.b;
    }
}
