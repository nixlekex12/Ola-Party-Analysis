package com.yy.im.model;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class f {
    private final int a;

    @Nullable
    private final String b;

    @Nullable
    private final String c;
    private final int d;
    private final boolean e;
    private final int f;
    private final int g;

    @Nullable
    private final String h;
    private final boolean i;
    private final int j;

    public f(int r1, @Nullable String r2, @Nullable String r3, int r4, boolean r5, int r6, int r7, @Nullable String r8, boolean r9, int r10) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
        this.f = r6;
        this.g = r7;
        this.h = r8;
        this.i = r9;
        this.j = r10;
    }

    @Nullable
    public final String a() {
        return this.h;
    }

    public final int b() {
        return this.f;
    }

    public final boolean c() {
        return this.e;
    }

    @Nullable
    public final String d() {
        return this.c;
    }

    public final int e() {
        return this.d;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof f) == true) goto L8;
        return false;
    L8:
        f r6 = (f) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L18;
        return false;
    L18:
        if (this.d == r6.d) goto L21;
        return false;
    L21:
        if (this.e == r6.e) goto L24;
        return false;
    L24:
        if (this.f == r6.f) goto L27;
        return false;
    L27:
        if (this.g == r6.g) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.h, r6.h) == true) goto L33;
        return false;
    L33:
        if (this.i == r6.i) goto L36;
        return false;
    L36:
        if (this.j == r6.j) goto L38;
        return false;
    L38:
        return true;
    }

    @Nullable
    public final String f() {
        return this.b;
    }

    public final int g() {
        return this.g;
    }

    public final int h() {
        return this.j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8, types: [int] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v8, types: [int] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public int hashCode() {
        int r0 = this.a * 31;
        String r1 = this.b;
        int r2 = 0;
        if (r1 != null) goto L5;
        int r3 = 0;
    L6:
        int r4 = (r0 + r3) * 31;
        String r5 = this.c;
        if (r5 != null) goto L9;
        int r6 = 0;
    L10:
        int r7 = (((r4 + r6) * 31) + this.d) * 31;
        boolean r8 = this.e;
        ?? r9 = 1;
        ?? r10 = r8;
        if (r8 == false) goto L13;
        r10 = 1;
    L13:
        int r11 = (((((r7 + r10) * 31) + this.f) * 31) + this.g) * 31;
        String r12 = this.h;
        if (r12 == null) goto L17;
        r2 = r12.hashCode();
    L17:
        int r13 = (r11 + r2) * 31;
        boolean r14 = this.i;
        if (r14 == true) goto L22;
        r9 = r14;
    L22:
        return ((r13 + r9) * 31) + this.j;
    L9:
        r6 = r5.hashCode();
        goto L10
    L5:
        r3 = r1.hashCode();
        goto L6
    }

    public final int i() {
        return this.a;
    }

    public final boolean j() {
        return this.i;
    }

    @NotNull
    public String toString() {
        return "JumpBBSDetailsData(type=" + this.a + ", ppostId=" + this.b + ", postId=" + this.c + ", postType=" + this.d + ", needback=" + this.e + ", jumpType=" + this.f + ", ppostsource=" + this.g + ", channelid=" + this.h + ", isQualityComment=" + this.i + ", ptype=" + this.j + ')';
    }
}
