package com.yy.hiyo.im.session.viewmodel;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a {
    private final long a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;

    @Nullable
    private final String e;
    private final boolean f;

    @NotNull
    private String g;
    private int h;
    private int i;

    @NotNull
    private String j;
    private final int k;
    private final int l;

    public a(long r2, @NotNull String r4, @NotNull String r5, @NotNull String r6, @Nullable String r7, boolean r8, @NotNull String r9, int r10, int r11, @NotNull String r12, int r13, int r14) {
        Intrinsics.checkNotNullParameter(r4, "nick");
        Intrinsics.checkNotNullParameter(r5, "avatar");
        Intrinsics.checkNotNullParameter(r6, "cid");
        Intrinsics.checkNotNullParameter(r9, "roomName");
        Intrinsics.checkNotNullParameter(r12, "pluginId");
        this.a = r2;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.e = r7;
        this.f = r8;
        this.g = r9;
        this.h = r10;
        this.i = r11;
        this.j = r12;
        this.k = r13;
        this.l = r14;
    }

    public /* synthetic */ a(long r18, String r20, String r21, String r22, String r23, boolean r24, String r25, int r26, int r27, String r28, int r29, int r30, int r31, DefaultConstructorMarker r32) {
        if ((r31 & 16) == 0) goto L5;
        String r9 = "";
    L7:
        if ((r31 & 256) == 0) goto L9;
        int r13 = -1;
    L11:
        if ((r31 & 512) == 0) goto L13;
        String r14 = "";
    L15:
        if ((r31 & Segment.SHARE_MINIMUM) == 0) goto L17;
        int r15 = 0;
    L19:
        if ((r31 & 2048) == 0) goto L21;
        int r16 = -1;
    L22:
        this(r18, r20, r21, r22, r9, r24, r25, r26, r13, r14, r15, r16);
        return;
    L21:
        r16 = r30;
        goto L22
    L17:
        r15 = r29;
        goto L19
    L13:
        r14 = r28;
        goto L15
    L9:
        r13 = r27;
        goto L11
    L5:
        r9 = r23;
        goto L7
    }

    @NotNull
    public final String a() {
        return this.c;
    }

    @NotNull
    public final String b() {
        return this.d;
    }

    @Nullable
    public final String c() {
        return this.e;
    }

    @NotNull
    public final String d() {
        return this.b;
    }

    public final int e() {
        return this.h;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof a) == true) goto L8;
        return false;
    L8:
        a r9 = (a) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r9.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r9.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r9.d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r9.e) == true) goto L24;
        return false;
    L24:
        if (this.f == r9.f) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.g, r9.g) == true) goto L30;
        return false;
    L30:
        if (this.h == r9.h) goto L33;
        return false;
    L33:
        if (this.i == r9.i) goto L36;
        return false;
    L36:
        if (Intrinsics.c(this.j, r9.j) == true) goto L39;
        return false;
    L39:
        if (this.k == r9.k) goto L42;
        return false;
    L42:
        if (this.l == r9.l) goto L44;
        return false;
    L44:
        return true;
    }

    @NotNull
    public final String f() {
        return this.j;
    }

    public final int g() {
        return this.i;
    }

    @NotNull
    public final String h() {
        return this.g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10, types: [int] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v21 */
    public int hashCode() {
        int r0 = ((((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31;
        String r1 = this.e;
        if (r1 != null) goto L5;
        int r2 = 0;
    L6:
        int r3 = (r0 + r2) * 31;
        boolean r4 = this.f;
        ?? r5 = r4;
        if (r4 == false) goto L10;
        r5 = 1;
    L10:
        return ((((((((((((r3 + r5) * 31) + this.g.hashCode()) * 31) + this.h) * 31) + this.i) * 31) + this.j.hashCode()) * 31) + this.k) * 31) + this.l;
    L5:
        r2 = r1.hashCode();
        goto L6
    }

    public final int i() {
        return this.l;
    }

    public final int j() {
        return this.k;
    }

    public final long k() {
        return this.a;
    }

    public final boolean l() {
        return this.f;
    }

    public final void m(int r1) {
        this.h = r1;
    }

    public final void n(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.j = r2;
    }

    public final void o(int r1) {
        this.i = r1;
    }

    public final void p(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.g = r2;
    }

    @NotNull
    public String toString() {
        return "ActiveBean(uid=" + this.a + ", nick=" + this.b + ", avatar=" + this.c + ", cid=" + this.d + ", desc=" + this.e + ", isRecommend=" + this.f + ", roomName=" + this.g + ", onlineNum=" + this.h + ", pluginType=" + this.i + ", pluginId=" + this.j + ", type=" + this.k + ", sessionPos=" + this.l + ')';
    }
}
