package com.yy.hiyo.gamelist.statistics;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    @NotNull
    public static final a j = null;

    @NotNull
    private final String a;

    @NotNull
    private final String b;
    private final long c;
    private final int d;
    private final int e;
    private final int f;
    private final int g;

    @NotNull
    private final String h;

    @NotNull
    private final String i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        j = new a(null);
    }

    public b() {
        this(null, null, 0, 0, 0, 0, 0, null, null, 511, null);
    }

    public b(@NotNull String r2, @NotNull String r3, long r4, int r6, int r7, int r8, int r9, @NotNull String r10, @NotNull String r11) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        Intrinsics.checkNotNullParameter(r3, "moduleId");
        Intrinsics.checkNotNullParameter(r10, "mode");
        Intrinsics.checkNotNullParameter(r11, "subMode");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r6;
        this.e = r7;
        this.f = r8;
        this.g = r9;
        this.h = r10;
        this.i = r11;
    }

    public /* synthetic */ b(String r12, String r13, long r14, int r16, int r17, int r18, int r19, String r20, String r21, int r22, DefaultConstructorMarker r23) {
        String r2 = "";
        if ((r22 & 1) == 0) goto L5;
        String r1 = "";
    L7:
        if ((r22 & 2) == 0) goto L9;
        String r3 = "";
    L11:
        if ((r22 & 4) == 0) goto L13;
        long r4 = 0;
    L14:
        int r7 = 1;
        if ((r22 & 8) == 0) goto L17;
        int r6 = 1;
    L19:
        if ((r22 & 16) == 0) goto L21;
        int r8 = 2;
    L23:
        if ((r22 & 32) == 0) goto L25;
        int r9 = 1;
    L27:
        if ((r22 & 64) != 0) goto L31;
        r7 = r19;
    L31:
        if ((r22 & TJ.FLAG_FORCESSE3) == 0) goto L33;
        String r10 = "";
    L35:
        if ((r22 & 256) != 0) goto L38;
        r2 = r21;
    L38:
        this(r1, r3, r4, r6, r8, r9, r7, r10, r2);
        return;
    L33:
        r10 = r20;
        goto L35
    L25:
        r9 = r18;
        goto L27
    L21:
        r8 = r17;
        goto L23
    L17:
        r6 = r16;
        goto L19
    L13:
        r4 = r14;
        goto L14
    L9:
        r3 = r13;
        goto L11
    L5:
        r1 = r12;
        goto L7
    }

    @NotNull
    public final String a() {
        String r0 = this.a + "#" + this.b + "#" + this.c + "#" + this.d + "#" + this.e + "#" + this.f + "#" + this.g + "#" + this.h + "#" + this.i;
        Intrinsics.checkNotNullExpressionValue(r0, "sb.toString()");
        return r0;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof b) == true) goto L8;
        return false;
    L8:
        b r9 = (b) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r9.b) == true) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L18;
        return false;
    L18:
        if (this.d == r9.d) goto L21;
        return false;
    L21:
        if (this.e == r9.e) goto L24;
        return false;
    L24:
        if (this.f == r9.f) goto L27;
        return false;
    L27:
        if (this.g == r9.g) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.h, r9.h) == true) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.i, r9.i) == true) goto L35;
        return false;
    L35:
        return true;
    }

    public int hashCode() {
        return (((((((((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c)) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + this.h.hashCode()) * 31) + this.i.hashCode();
    }

    @NotNull
    public String toString() {
        return "GameListReportItem(gid=" + this.a + ", moduleId=" + this.b + ", tid=" + this.c + ", pageLevel=" + this.d + ", coin=" + this.e + ", tabRow=" + this.f + ", tabInnerPos=" + this.g + ", mode=" + this.h + ", subMode=" + this.i + ')';
    }
}
