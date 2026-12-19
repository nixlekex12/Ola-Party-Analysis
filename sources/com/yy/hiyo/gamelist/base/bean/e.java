package com.yy.hiyo.gamelist.base.bean;

import android.net.Uri;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes8.dex */
public final class e {
    private final boolean a;
    private final int b;

    @Nullable
    private final String c;
    private final long d;
    private final boolean e;
    private final boolean f;
    private final boolean g;

    @Nullable
    private final Uri h;

    @NotNull
    private final String i;

    @NotNull
    private final String j;

    public e() {
        this(false, 0, null, 0, false, false, false, null, null, null, 1023, null);
    }

    public e(boolean r2, int r3, @Nullable String r4, long r5, boolean r7, boolean r8, boolean r9, @Nullable Uri r10, @NotNull String r11, @NotNull String r12) {
        Intrinsics.checkNotNullParameter(r11, "tabType");
        Intrinsics.checkNotNullParameter(r12, "contentType");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r7;
        this.f = r8;
        this.g = r9;
        this.h = r10;
        this.i = r11;
        this.j = r12;
    }

    public /* synthetic */ e(boolean r13, int r14, String r15, long r16, boolean r18, boolean r19, boolean r20, Uri r21, String r22, String r23, int r24, DefaultConstructorMarker r25) {
        boolean r2 = false;
        if ((r24 & 1) == 0) goto L5;
        boolean r1 = false;
    L7:
        if ((r24 & 2) == 0) goto L9;
        int r3 = -1;
    L10:
        Uri r5 = null;
        if ((r24 & 4) == 0) goto L13;
        String r4 = null;
    L15:
        if ((r24 & 8) == 0) goto L17;
        long r6 = -1;
    L19:
        if ((r24 & 16) == 0) goto L21;
        boolean r8 = false;
    L23:
        if ((r24 & 32) == 0) goto L25;
        boolean r9 = false;
    L27:
        if ((r24 & 64) != 0) goto L31;
        r2 = r20;
    L31:
        if ((r24 & TJ.FLAG_FORCESSE3) != 0) goto L34;
        r5 = r21;
    L34:
        String r11 = "";
        if ((r24 & 256) == 0) goto L37;
        String r10 = "";
    L39:
        if ((r24 & 512) != 0) goto L42;
        r11 = r23;
    L42:
        this(r1, r3, r4, r6, r8, r9, r2, r5, r10, r11);
        return;
    L37:
        r10 = r22;
        goto L39
    L25:
        r9 = r19;
        goto L27
    L21:
        r8 = r18;
        goto L23
    L17:
        r6 = r16;
        goto L19
    L13:
        r4 = r15;
        goto L15
    L9:
        r3 = r14;
        goto L10
    L5:
        r1 = r13;
        goto L7
    }

    @NotNull
    public final String a() {
        return this.j;
    }

    public final boolean b() {
        return this.a;
    }

    @Nullable
    public final String c() {
        return this.c;
    }

    public final int d() {
        return this.b;
    }

    public final boolean e() {
        return this.g;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof e) == true) goto L8;
        return false;
    L8:
        e r9 = (e) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r9.c) == true) goto L18;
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
        if (Intrinsics.c(this.i, r9.i) == true) goto L36;
        return false;
    L36:
        if (Intrinsics.c(this.j, r9.j) == true) goto L38;
        return false;
    L38:
        return true;
    }

    public final boolean f() {
        return this.e;
    }

    @NotNull
    public final String g() {
        return this.i;
    }

    public final long h() {
        return this.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v6, types: [int] */
    /* JADX WARN: Type inference failed for: r2v8, types: [int] */
    public int hashCode() {
        boolean r0 = this.a;
        ?? r1 = 1;
        ?? r2 = r0;
        if (r0 == false) goto L5;
        r2 = 1;
    L5:
        int r3 = ((r2 * 31) + this.b) * 31;
        String r4 = this.c;
        int r5 = 0;
        if (r4 != null) goto L8;
        int r6 = 0;
    L9:
        int r7 = (((r3 + r6) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.d)) * 31;
        boolean r8 = this.e;
        ?? r9 = r8;
        if (r8 == false) goto L12;
        r9 = 1;
    L12:
        int r10 = (r7 + r9) * 31;
        boolean r11 = this.f;
        ?? r12 = r11;
        if (r11 == false) goto L15;
        r12 = 1;
    L15:
        int r13 = (r10 + r12) * 31;
        boolean r14 = this.g;
        if (r14 == true) goto L19;
        r1 = r14;
    L19:
        int r15 = (r13 + r1) * 31;
        Uri r16 = this.h;
        if (r16 == null) goto L24;
        r5 = r16.hashCode();
    L24:
        return ((((r15 + r5) * 31) + this.i.hashCode()) * 31) + this.j.hashCode();
    L8:
        r6 = r4.hashCode();
        goto L9
    }

    public final boolean i() {
        return this.f;
    }

    @Nullable
    public final Uri j() {
        return this.h;
    }

    @NotNull
    public String toString() {
        return "OpenGameListParam(ddl=" + this.a + ", index=" + this.b + ", gid=" + this.c + ", tid=" + this.d + ", start=" + this.e + ", top=" + this.f + ", scroll=" + this.g + ", uri=" + this.h + ", tabType=" + this.i + ", contentType='" + this.j + "')";
    }
}
