package com.yy.hiyo.linkmic.data.entity;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class e {
    private final int a;

    @Nullable
    private Long b;

    @Nullable
    private Long c;
    private final int d;

    @Nullable
    private Long e;

    @Nullable
    private Long f;

    public e(int r1, @Nullable Long r2, @Nullable Long r3, int r4, @Nullable Long r5, @Nullable Long r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
        this.f = r6;
    }

    public /* synthetic */ e(int r10, Long r11, Long r12, int r13, Long r14, Long r15, int r16, DefaultConstructorMarker r17) {
        if ((r16 & 2) == 0) goto L5;
        Long r4 = null;
    L7:
        if ((r16 & 4) == 0) goto L9;
        Long r5 = null;
    L11:
        if ((r16 & 16) == 0) goto L13;
        Long r7 = null;
    L15:
        if ((r16 & 32) == 0) goto L17;
        Long r8 = null;
    L18:
        this(r10, r4, r5, r13, r7, r8);
        return;
    L17:
        r8 = r15;
        goto L18
    L13:
        r7 = r14;
        goto L15
    L9:
        r5 = r12;
        goto L11
    L5:
        r4 = r11;
        goto L7
    }

    public static /* synthetic */ e b(e r4, int r5, Long r6, Long r7, int r8, Long r9, Long r10, int r11, Object r12) {
        if ((r11 & 1) == 0) goto L6;
        r5 = r4.a;
    L6:
        if ((r11 & 2) == 0) goto L8;
        r6 = r4.b;
    L8:
        Long r13 = r6;
        if ((r11 & 4) == 0) goto L11;
        r7 = r4.c;
    L11:
        Long r0 = r7;
        if ((r11 & 8) == 0) goto L14;
        r8 = r4.d;
    L14:
        int r1 = r8;
        if ((r11 & 16) == 0) goto L17;
        r9 = r4.e;
    L17:
        Long r2 = r9;
        if ((r11 & 32) == 0) goto L20;
        r10 = r4.f;
    L20:
        int r14 = r5;
        return r4.a(r14, r13, r0, r1, r2, r10);
    }

    @NotNull
    public final e a(int r9, @Nullable Long r10, @Nullable Long r11, int r12, @Nullable Long r13, @Nullable Long r14) {
        return new e(r9, r10, r11, r12, r13, r14);
    }

    @Nullable
    public final Long c() {
        return this.b;
    }

    @Nullable
    public final Long d() {
        return this.f;
    }

    public final int e() {
        return this.d;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof e) == true) goto L8;
        return false;
    L8:
        e r6 = (e) r5;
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
        if (Intrinsics.c(this.e, r6.e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f, r6.f) == true) goto L26;
        return false;
    L26:
        return true;
    }

    @Nullable
    public final Long f() {
        return this.c;
    }

    @Nullable
    public final Long g() {
        return this.e;
    }

    public final int h() {
        return this.a;
    }

    public int hashCode() {
        int r0 = this.a * 31;
        Long r1 = this.b;
        int r2 = 0;
        if (r1 != null) goto L5;
        int r3 = 0;
    L6:
        int r4 = (r0 + r3) * 31;
        Long r5 = this.c;
        if (r5 != null) goto L9;
        int r6 = 0;
    L10:
        int r7 = (((r4 + r6) * 31) + this.d) * 31;
        Long r8 = this.e;
        if (r8 != null) goto L13;
        int r9 = 0;
    L14:
        int r10 = (r7 + r9) * 31;
        Long r11 = this.f;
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

    @NotNull
    public String toString() {
        return "LinkMicStatus(status=" + this.a + ", anchorUid=" + this.b + ", joinUid=" + this.c + ", joinMicType=" + this.d + ", operationUid=" + this.e + ", joinMicId=" + this.f + ')';
    }
}
