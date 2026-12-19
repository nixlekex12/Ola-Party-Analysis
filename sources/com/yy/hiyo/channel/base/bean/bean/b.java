package com.yy.hiyo.channel.base.bean.bean;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    @NotNull
    private final String a;
    private final int b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;

    @Nullable
    private final a e;

    @NotNull
    private final String f;

    @NotNull
    private final String g;
    private final int h;

    @NotNull
    private final String i;

    @Nullable
    private final c j;

    @Nullable
    private final c k;
    private final int l;

    @NotNull
    private String m;

    public b(@NotNull String r2, int r3, @NotNull String r4, @NotNull String r5, @Nullable a r6, @NotNull String r7, @NotNull String r8, int r9, @NotNull String r10, @Nullable c r11, @Nullable c r12, int r13, @NotNull String r14) {
        Intrinsics.checkNotNullParameter(r2, "bgUrl");
        Intrinsics.checkNotNullParameter(r4, "bodyUrl");
        Intrinsics.checkNotNullParameter(r5, "jumpUrl");
        Intrinsics.checkNotNullParameter(r7, "fromSname");
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.MSGID);
        Intrinsics.checkNotNullParameter(r10, "gameId");
        Intrinsics.checkNotNullParameter(r14, "roomMsg");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
        this.g = r8;
        this.h = r9;
        this.i = r10;
        this.j = r11;
        this.k = r12;
        this.l = r13;
        this.m = r14;
    }

    public /* synthetic */ b(String r16, int r17, String r18, String r19, a r20, String r21, String r22, int r23, String r24, c r25, c r26, int r27, String r28, int r29, DefaultConstructorMarker r30) {
        if ((r29 & 4096) == 0) goto L5;
        String r14 = "";
    L6:
        this(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r14);
        return;
    L5:
        r14 = r28;
        goto L6
    }

    public final int a() {
        return this.h;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    public final int c() {
        return this.b;
    }

    @NotNull
    public final String d() {
        return this.c;
    }

    @Nullable
    public final c e() {
        return this.k;
    }

    public boolean equals(@Nullable Object r4) {
        if ((r4 instanceof b) == true) goto L5;
        return false;
    L5:
        b r5 = (b) r4;
        if (Intrinsics.c(r5.a, this.a) == true) goto L8;
        return false;
    L8:
        if (Intrinsics.c(r5.d, this.d) == true) goto L10;
        return false;
    L10:
        if (r5.b == this.b) goto L12;
        return false;
    L12:
        if (Intrinsics.c(r5.c, this.c) == true) goto L14;
        return false;
    L14:
        if (Intrinsics.c(r5.e, this.e) == true) goto L16;
        return false;
    L16:
        if (Intrinsics.c(r5.f, this.f) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(r5.g, this.g) == true) goto L20;
        return false;
    L20:
        if (r5.h == this.h) goto L22;
        return false;
    L22:
        if (Intrinsics.c(r5.i, this.i) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(r5.j, this.j) == true) goto L26;
        return false;
    L26:
        if (Intrinsics.c(r5.k, this.k) == true) goto L28;
        return false;
    L28:
        if (Intrinsics.c(r5.m, this.m) == true) goto L30;
        return false;
    L30:
        if (r5.l != this.l) goto L45;
        return true;
    L45:
        return false;
    }

    @Nullable
    public final a f() {
        return this.e;
    }

    public final int g() {
        return this.l;
    }

    @NotNull
    public final String h() {
        return this.f;
    }

    public int hashCode() {
        int r0 = ((((((this.a.hashCode() * 31) + this.b) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31;
        a r1 = this.e;
        int r2 = 0;
        if (r1 != null) goto L5;
        int r3 = 0;
    L6:
        int r4 = (((((((((r0 + r3) * 31) + this.f.hashCode()) * 31) + this.g.hashCode()) * 31) + this.h) * 31) + this.i.hashCode()) * 31;
        c r5 = this.j;
        if (r5 != null) goto L9;
        int r6 = 0;
    L10:
        int r7 = (r4 + r6) * 31;
        c r8 = this.k;
        if (r8 == null) goto L15;
        r2 = r8.hashCode();
    L15:
        return ((((r7 + r2) * 31) + this.l) * 31) + this.m.hashCode();
    L9:
        r6 = r5.hashCode();
        goto L10
    L5:
        r3 = r1.hashCode();
        goto L6
    }

    @NotNull
    public final String i() {
        return this.i;
    }

    @NotNull
    public final String j() {
        return this.d;
    }

    @NotNull
    public final String k() {
        return this.g;
    }

    @NotNull
    public final String l() {
        return this.m;
    }

    public final void m(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.m = r2;
    }

    @NotNull
    public String toString() {
        return "MsgItem(bgUrl=" + this.a + ", bodyType=" + this.b + ", bodyUrl=" + this.c + ", jumpUrl=" + this.d + ", countDownItem=" + this.e + ", fromSname=" + this.f + ", msgId=" + this.g + ", actType=" + this.h + ", gameId=" + this.i + ", tittle=" + this.j + ", content=" + this.k + ", eOriginnType=" + this.l + ", roomMsg=" + this.m + ')';
    }
}
