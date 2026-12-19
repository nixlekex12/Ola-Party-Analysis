package com.yy.hiyo.bbs.base.bean;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes6.dex */
public final class k0 {

    @NotNull
    private final List<l0> a;

    @Nullable
    private final h0 b;

    @NotNull
    private String c;

    @Nullable
    private final TagBean d;

    @NotNull
    private final g0 e;
    private final int f;

    @NotNull
    private final String g;

    @NotNull
    private final ArrayList<String> h;

    @Nullable
    private final v i;
    private final int j;
    private int k;

    @Nullable
    private ArrayList<a> l;

    public k0(@NotNull List<l0> r2, @Nullable h0 r3, @NotNull String r4, @Nullable TagBean r5, @NotNull g0 r6, int r7, @NotNull String r8, @NotNull ArrayList<String> r9, @Nullable v r10, int r11, int r12, @Nullable ArrayList<a> r13) {
        Intrinsics.checkNotNullParameter(r2, "mPhotoLost");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CONTENT);
        Intrinsics.checkNotNullParameter(r6, "locationInfo");
        Intrinsics.checkNotNullParameter(r8, "activityId");
        Intrinsics.checkNotNullParameter(r9, "cidList");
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
    }

    public /* synthetic */ k0(List r16, h0 r17, String r18, TagBean r19, g0 r20, int r21, String r22, ArrayList r23, v r24, int r25, int r26, ArrayList r27, int r28, DefaultConstructorMarker r29) {
        if ((r28 & 1) == 0) goto L5;
        List r3 = new ArrayList();
    L7:
        if ((r28 & 2) == 0) goto L9;
        h0 r4 = null;
    L11:
        if ((r28 & 4) == 0) goto L13;
        String r1 = "";
    L15:
        if ((r28 & 8) == 0) goto L17;
        TagBean r6 = null;
    L19:
        if ((r28 & 32) == 0) goto L21;
        int r9 = 0;
    L23:
        if ((r28 & 64) == 0) goto L25;
        String r10 = "";
    L27:
        if ((r28 & TJ.FLAG_FORCESSE3) == 0) goto L29;
        ArrayList r11 = new ArrayList();
    L31:
        if ((r28 & 256) == 0) goto L33;
        v r12 = null;
    L35:
        if ((r28 & 512) == 0) goto L37;
        int r13 = 0;
    L39:
        if ((r28 & Segment.SHARE_MINIMUM) == 0) goto L41;
        int r14 = 0;
    L43:
        if ((r28 & 2048) == 0) goto L45;
        ArrayList r0 = null;
    L46:
        this(r3, r4, r1, r6, r20, r9, r10, r11, r12, r13, r14, r0);
        return;
    L45:
        r0 = r27;
        goto L46
    L41:
        r14 = r26;
        goto L43
    L37:
        r13 = r25;
        goto L39
    L33:
        r12 = r24;
        goto L35
    L29:
        r11 = r23;
        goto L31
    L25:
        r10 = r22;
        goto L27
    L21:
        r9 = r21;
        goto L23
    L17:
        r6 = r19;
        goto L19
    L13:
        r1 = r18;
        goto L15
    L9:
        r4 = r17;
        goto L11
    L5:
        r3 = r16;
        goto L7
    }

    @NotNull
    public final String a() {
        return this.g;
    }

    @Nullable
    public final ArrayList<a> b() {
        return this.l;
    }

    public final int c() {
        return this.k;
    }

    @NotNull
    public final ArrayList<String> d() {
        return this.h;
    }

    @NotNull
    public final String e() {
        return this.c;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof k0) == true) goto L8;
        return false;
    L8:
        k0 r6 = (k0) r5;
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
        if (this.f == r6.f) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.g, r6.g) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.h, r6.h) == true) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.i, r6.i) == true) goto L36;
        return false;
    L36:
        if (this.j == r6.j) goto L39;
        return false;
    L39:
        if (this.k == r6.k) goto L42;
        return false;
    L42:
        if (Intrinsics.c(this.l, r6.l) == true) goto L44;
        return false;
    L44:
        return true;
    }

    @Nullable
    public final v f() {
        return this.i;
    }

    @NotNull
    public final g0 g() {
        return this.e;
    }

    @NotNull
    public final List<l0> h() {
        return this.a;
    }

    public int hashCode() {
        int r0 = this.a.hashCode() * 31;
        h0 r1 = this.b;
        int r2 = 0;
        if (r1 != null) goto L5;
        int r3 = 0;
    L6:
        int r4 = (((r0 + r3) * 31) + this.c.hashCode()) * 31;
        TagBean r5 = this.d;
        if (r5 != null) goto L9;
        int r6 = 0;
    L10:
        int r7 = (((((((((r4 + r6) * 31) + this.e.hashCode()) * 31) + this.f) * 31) + this.g.hashCode()) * 31) + this.h.hashCode()) * 31;
        v r8 = this.i;
        if (r8 != null) goto L13;
        int r9 = 0;
    L14:
        int r10 = (((((r7 + r9) * 31) + this.j) * 31) + this.k) * 31;
        ArrayList<a> r11 = this.l;
        if (r11 == null) goto L19;
        r2 = r11.hashCode();
    L19:
        return r10 + r2;
    L13:
        r9 = r8.hashCode();
        goto L14
    L9:
        r6 = r5.hashCode();
        goto L10
    L5:
        r3 = r1.hashCode();
        goto L6
    }

    public final int i() {
        return this.j;
    }

    @Nullable
    public final TagBean j() {
        return this.d;
    }

    @Nullable
    public final h0 k() {
        return this.b;
    }

    public final void l(@Nullable ArrayList<a> r1) {
        this.l = r1;
    }

    public final void m(int r1) {
        this.k = r1;
    }

    public final void n(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.c = r2;
    }

    @NotNull
    public String toString() {
        return "OriginalPostParam(mPhotoLost=" + this.a + ", videoInfo=" + this.b + ", content=" + this.c + ", tag=" + this.d + ", locationInfo=" + this.e + ", fromPage=" + this.f + ", activityId=" + this.g + ", cidList=" + this.h + ", gameInfo=" + this.i + ", sourceType=" + this.j + ", atType=" + this.k + ", atList=" + this.l + ')';
    }
}
