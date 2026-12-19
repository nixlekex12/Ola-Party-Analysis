package com.yy.hiyo.bbs.bussiness.tag.bean;

import com.yy.hiyo.bbs.base.bean.e0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements e0 {
    private long a;

    @NotNull
    private String b;

    @NotNull
    private String c;
    private long d;
    private long f;
    private int g;

    @NotNull
    private String h;

    @NotNull
    private String i;

    @NotNull
    private String j;

    public a() {
        this(0, null, null, 0, 0, 0, null, null, null, 511, null);
    }

    public a(long r2, @NotNull String r4, @NotNull String r5, long r6, long r8, int r10, @NotNull String r11, @NotNull String r12, @NotNull String r13) {
        Intrinsics.checkNotNullParameter(r4, "nick");
        Intrinsics.checkNotNullParameter(r5, "avatar");
        Intrinsics.checkNotNullParameter(r11, "jumpLink");
        Intrinsics.checkNotNullParameter(r12, "moduleTitle");
        Intrinsics.checkNotNullParameter(r13, "bbsToken");
        this.a = r2;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.f = r8;
        this.g = r10;
        this.h = r11;
        this.i = r12;
        this.j = r13;
    }

    public /* synthetic */ a(long r14, String r16, String r17, long r18, long r20, int r22, String r23, String r24, String r25, int r26, DefaultConstructorMarker r27) {
        long r2 = 0;
        if ((r26 & 1) == 0) goto L5;
        long r4 = 0;
    L6:
        String r6 = "";
        if ((r26 & 2) == 0) goto L9;
        String r1 = "";
    L11:
        if ((r26 & 4) == 0) goto L13;
        String r7 = "";
    L15:
        if ((r26 & 8) == 0) goto L17;
        long r8 = 0;
    L19:
        if ((r26 & 16) != 0) goto L23;
        r2 = r20;
    L23:
        if ((r26 & 32) == 0) goto L25;
        int r10 = 0;
    L27:
        if ((r26 & 64) == 0) goto L29;
        String r11 = "";
    L31:
        if ((r26 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        String r12 = "";
    L35:
        if ((r26 & 256) != 0) goto L38;
        r6 = r25;
    L38:
        this(r4, r1, r7, r8, r2, r10, r11, r12, r6);
        return;
    L33:
        r12 = r24;
        goto L35
    L29:
        r11 = r23;
        goto L31
    L25:
        r10 = r22;
        goto L27
    L17:
        r8 = r18;
        goto L19
    L13:
        r7 = r17;
        goto L15
    L9:
        r1 = r16;
        goto L11
    L5:
        r4 = r14;
        goto L6
    }

    @NotNull
    public final String a() {
        return this.c;
    }

    @NotNull
    public final String b() {
        return this.j;
    }

    @NotNull
    public final String c() {
        return this.i;
    }

    @NotNull
    public final String d() {
        return this.b;
    }

    public final long e() {
        return this.f;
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
        if (this.d == r9.d) goto L21;
        return false;
    L21:
        if (this.f == r9.f) goto L24;
        return false;
    L24:
        if (this.g == r9.g) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.h, r9.h) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.i, r9.i) == true) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.j, r9.j) == true) goto L35;
        return false;
    L35:
        return true;
    }

    public final long f() {
        return this.d;
    }

    public final int g() {
        return this.g;
    }

    public final long h() {
        return this.a;
    }

    public int hashCode() {
        return (((((((((((((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.d)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.f)) * 31) + this.g) * 31) + this.h.hashCode()) * 31) + this.i.hashCode()) * 31) + this.j.hashCode();
    }

    @NotNull
    public String toString() {
        return "ARGameBean(uid=" + this.a + ", nick=" + this.b + ", avatar=" + this.c + ", score=" + this.d + ", pkNum=" + this.f + ", stars=" + this.g + ", jumpLink=" + this.h + ", moduleTitle=" + this.i + ", bbsToken=" + this.j + ')';
    }
}
