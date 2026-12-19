package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class x7 {
    private boolean a;

    @SerializedName("name")
    @NotNull
    private String b;

    @SerializedName(RemoteMessageConst.Notification.ICON)
    @NotNull
    private String c;

    @SerializedName("dresource")
    @Nullable
    private z6 d;

    public x7() {
        this.b = "1";
        this.c = "";
    }

    @Nullable
    public final z6 a() {
        return this.d;
    }

    @NotNull
    public final String b() {
        return this.c;
    }

    @NotNull
    public final String c() {
        return this.b;
    }

    public final boolean d() {
        return this.a;
    }

    public final void e(boolean r1) {
        this.a = r1;
    }
}
