package com.yy.hiyo.game.framework.module.share;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    @SerializedName("gameId")
    @NotNull
    private String a;

    @SerializedName("shareType")
    private int b;

    @SerializedName("type")
    private int c;

    @SerializedName(RemoteMessageConst.TO)
    private int d;

    @SerializedName("title")
    @NotNull
    private String e;

    @SerializedName("image")
    @NotNull
    private String f;

    @SerializedName("imageBase64")
    @NotNull
    private String g;

    @SerializedName("audioPath")
    @NotNull
    private String h;

    @SerializedName("webUrl")
    @NotNull
    private String i;

    @SerializedName(RemoteMessageConst.Notification.CONTENT)
    @NotNull
    private String j;

    @SerializedName("isSystemShare")
    private boolean k;

    @SerializedName("imagePath")
    @NotNull
    private String l;

    public g() {
        this.a = "";
        this.e = "";
        this.f = "";
        this.g = "";
        this.h = "";
        this.i = "";
        this.j = "";
        this.l = "";
    }

    @NotNull
    public final String a() {
        return this.h;
    }

    @NotNull
    public final String b() {
        return this.j;
    }

    @NotNull
    public final String c() {
        return this.a;
    }

    @NotNull
    public final String d() {
        return this.f;
    }

    @NotNull
    public final String e() {
        return this.g;
    }

    @NotNull
    public final String f() {
        return this.l;
    }

    public final int g() {
        return this.b;
    }

    @NotNull
    public final String h() {
        return this.e;
    }

    public final int i() {
        return this.d;
    }

    public final int j() {
        return this.c;
    }

    @NotNull
    public final String k() {
        return this.i;
    }

    public final boolean l() {
        return this.k;
    }

    public final void m(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.l = r2;
    }
}
