package com.yy.hiyo.bbs.base.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes6.dex */
public final class t {

    @SerializedName("uid")
    private final long a;

    @SerializedName("nick")
    @NotNull
    private final String b;

    @SerializedName("avatar")
    @NotNull
    private final String c;

    @SerializedName("sex")
    private final int d;

    @SerializedName("birthday")
    @NotNull
    private String e;

    @SerializedName("location")
    @NotNull
    private final String f;

    @SerializedName("ts")
    private final long g;

    @SerializedName("isNew")
    private final boolean h;
    private int i;

    public t(long r2, @NotNull String r4, @NotNull String r5, int r6, int r7, @NotNull String r8, long r9, boolean r11) {
        Intrinsics.checkNotNullParameter(r4, "nick");
        Intrinsics.checkNotNullParameter(r5, "avatar");
        Intrinsics.checkNotNullParameter(r8, "city");
        this.e = "";
        this.a = r2;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.i = r7;
        this.f = r8;
        this.g = r9;
        this.h = r11;
    }

    public /* synthetic */ t(long r13, String r15, String r16, int r17, int r18, String r19, long r20, boolean r22, int r23, DefaultConstructorMarker r24) {
        if ((r23 & TJ.FLAG_FORCESSE3) == 0) goto L5;
        boolean r11 = false;
    L6:
        this(r13, r15, r16, r17, r18, r19, r20, r11);
        return;
    L5:
        r11 = r22;
        goto L6
    }

    public final int a() {
        if (this.i > 0) goto L6;
        this.i = com.yy.base.utils.m.e(this.e);
    L6:
        return this.i;
    }

    @NotNull
    public final String b() {
        return this.c;
    }

    @NotNull
    public final String c() {
        return this.e;
    }

    @NotNull
    public final String d() {
        return this.f;
    }

    @NotNull
    public final String e() {
        return this.b;
    }

    public final int f() {
        return this.d;
    }

    public final long g() {
        return this.g;
    }

    public final long h() {
        return this.a;
    }

    public final boolean i() {
        return this.h;
    }
}
