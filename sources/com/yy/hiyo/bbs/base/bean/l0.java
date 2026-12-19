package com.yy.hiyo.bbs.base.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class l0 {

    @NotNull
    private final String a;
    private final int b;
    private final int c;
    private final int d;

    @NotNull
    private String e;

    @NotNull
    private String f;

    public l0() {
        this(null, 0, 0, 0, null, null, 63, null);
    }

    public l0(@NotNull String r2, int r3, int r4, int r5, @NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r2, "path");
        Intrinsics.checkNotNullParameter(r6, "remoteUrl");
        Intrinsics.checkNotNullParameter(r7, "remoteFileName");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
    }

    public /* synthetic */ l0(String r6, int r7, int r8, int r9, String r10, String r11, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 1) == 0) goto L5;
        String r14 = "";
    L6:
        int r1 = 0;
        if ((r12 & 2) == 0) goto L9;
        int r2 = 0;
    L11:
        if ((r12 & 4) == 0) goto L13;
        int r3 = 0;
    L15:
        if ((r12 & 8) != 0) goto L19;
        r1 = r9;
    L19:
        if ((r12 & 16) == 0) goto L21;
        String r4 = "";
    L23:
        if ((r12 & 32) == 0) goto L25;
        String r15 = "";
    L26:
        this(r14, r2, r3, r1, r4, r15);
        return;
    L25:
        r15 = r11;
        goto L26
    L21:
        r4 = r10;
        goto L23
    L13:
        r3 = r8;
        goto L15
    L9:
        r2 = r7;
        goto L11
    L5:
        r14 = r6;
        goto L6
    }

    public final int a() {
        return this.c;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    @NotNull
    public final String c() {
        return this.f;
    }

    @NotNull
    public final String d() {
        return this.e;
    }

    public final int e() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof l0) == true) goto L8;
        return false;
    L8:
        l0 r6 = (l0) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L15;
        return false;
    L15:
        if (this.c == r6.c) goto L18;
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

    public final void f(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    public final void g(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.e = r2;
    }

    public int hashCode() {
        return (((((((((this.a.hashCode() * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e.hashCode()) * 31) + this.f.hashCode();
    }

    @NotNull
    public String toString() {
        return "PhotoEntity(path=" + this.a + ", width=" + this.b + ", height=" + this.c + ", type=" + this.d + ", remoteUrl=" + this.e + ", remoteFileName=" + this.f + ')';
    }
}
