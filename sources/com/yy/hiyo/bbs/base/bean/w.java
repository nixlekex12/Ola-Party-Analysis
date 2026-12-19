package com.yy.hiyo.bbs.base.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class w {

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;

    @NotNull
    private final String e;

    @NotNull
    private final String f;

    public w() {
        this(null, null, null, null, null, null, 63, null);
    }

    public w(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull String r5, @NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r2, "jumpLinkStar");
        Intrinsics.checkNotNullParameter(r3, "jumpLinkUser");
        Intrinsics.checkNotNullParameter(r4, "postBannerIcon");
        Intrinsics.checkNotNullParameter(r5, "videoPageIcon");
        Intrinsics.checkNotNullParameter(r6, "jumpLinkTotal");
        Intrinsics.checkNotNullParameter(r7, "cover");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
    }

    public /* synthetic */ w(String r6, String r7, String r8, String r9, String r10, String r11, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 1) == 0) goto L5;
        String r14 = "";
    L7:
        if ((r12 & 2) == 0) goto L9;
        String r1 = "";
    L11:
        if ((r12 & 4) == 0) goto L13;
        String r2 = "";
    L15:
        if ((r12 & 8) == 0) goto L17;
        String r3 = "";
    L19:
        if ((r12 & 16) == 0) goto L21;
        String r4 = "";
    L23:
        if ((r12 & 32) == 0) goto L25;
        String r15 = "";
    L26:
        this(r14, r1, r2, r3, r4, r15);
        return;
    L25:
        r15 = r11;
        goto L26
    L21:
        r4 = r10;
        goto L23
    L17:
        r3 = r9;
        goto L19
    L13:
        r2 = r8;
        goto L15
    L9:
        r1 = r7;
        goto L11
    L5:
        r14 = r6;
        goto L7
    }

    @NotNull
    public final String a() {
        return this.f;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    @NotNull
    public final String c() {
        return this.e;
    }

    @NotNull
    public final String d() {
        return this.b;
    }

    @NotNull
    public final String e() {
        return this.c;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof w) == true) goto L8;
        return false;
    L8:
        w r6 = (w) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r6.d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r6.e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f, r6.f) == true) goto L26;
        return false;
    L26:
        return true;
    }

    @NotNull
    public final String f() {
        return this.d;
    }

    public int hashCode() {
        return (((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode();
    }

    @NotNull
    public String toString() {
        return "GameMeta(jumpLinkStar=" + this.a + ", jumpLinkUser=" + this.b + ", postBannerIcon=" + this.c + ", videoPageIcon=" + this.d + ", jumpLinkTotal=" + this.e + ", cover=" + this.f + ')';
    }
}
