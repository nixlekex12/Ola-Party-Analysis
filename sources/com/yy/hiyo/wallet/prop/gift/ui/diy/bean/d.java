package com.yy.hiyo.wallet.prop.gift.ui.diy.bean;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class d {

    @SerializedName("svga")
    @Nullable
    private String a;

    @SerializedName("video")
    @Nullable
    private String b;

    @SerializedName(RemoteMessageConst.Notification.COLOR)
    @Nullable
    private String c;

    @SerializedName("keys")
    @Nullable
    private String d;

    public d() {
    }

    @Nullable
    public final String a() {
        return this.c;
    }

    @Nullable
    public final String b() {
        return this.d;
    }

    @Nullable
    public final String c() {
        return this.a;
    }

    @Nullable
    public final String d() {
        return this.b;
    }
}
