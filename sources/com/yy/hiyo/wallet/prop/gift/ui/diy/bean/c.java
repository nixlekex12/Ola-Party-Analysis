package com.yy.hiyo.wallet.prop.gift.ui.diy.bean;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class c {

    @SerializedName("svga")
    @Nullable
    private String a;

    @SerializedName(RemoteMessageConst.Notification.ICON)
    @Nullable
    private String b;

    @SerializedName("partType")
    private int c;

    @SerializedName("expand")
    @Nullable
    private String d;

    public c() {
    }

    @Nullable
    public final String a() {
        return this.d;
    }

    @Nullable
    public final String b() {
        return this.b;
    }

    public final int c() {
        return this.c;
    }

    @Nullable
    public final String d() {
        return this.a;
    }
}
