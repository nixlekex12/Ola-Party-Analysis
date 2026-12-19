package com.yy.hiyo.channel.module.recommend.v6;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final int a;
    private long b;

    @Nullable
    private Boolean c;
    private final int d;
    private final int e;

    public a(int r1, long r2, @Nullable Boolean r4, int r5, int r6) {
        this.a = r1;
        this.b = r2;
        this.c = r4;
        this.d = r5;
        this.e = r6;
    }

    public /* synthetic */ a(int r8, long r9, Boolean r11, int r12, int r13, int r14, DefaultConstructorMarker r15) {
        if ((r14 & 2) == 0) goto L5;
        r9 = -1;
    L5:
        long r2 = r9;
        if ((r14 & 4) == 0) goto L8;
        r11 = Boolean.FALSE;
    L8:
        Boolean r4 = r11;
        if ((r14 & 8) == 0) goto L11;
        int r5 = -1;
    L13:
        if ((r14 & 16) == 0) goto L15;
        int r6 = -1;
    L16:
        this(r8, r2, r4, r5, r6);
        return;
    L15:
        r6 = r13;
        goto L16
    L11:
        r5 = r12;
        goto L13
    }

    public final int a() {
        return this.e;
    }

    public final long b() {
        return this.b;
    }

    public final int c() {
        return this.d;
    }

    public final int d() {
        return this.a;
    }

    @Nullable
    public final Boolean e() {
        return this.c;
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
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r9.c) == true) goto L18;
        return false;
    L18:
        if (this.d == r9.d) goto L21;
        return false;
    L21:
        if (this.e == r9.e) goto L23;
        return false;
    L23:
        return true;
    }

    public final void f(@Nullable Boolean r1) {
        this.c = r1;
    }

    public int hashCode() {
        int r0 = ((this.a * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31;
        Boolean r1 = this.c;
        if (r1 != null) goto L5;
        int r2 = 0;
    L7:
        return ((((r0 + r2) * 31) + this.d) * 31) + this.e;
    L5:
        r2 = r1.hashCode();
        goto L7
    }

    @NotNull
    public String toString() {
        return "FocusTabAction(type=" + this.a + ", tabId=" + this.b + ", isFocused=" + this.c + ", topType=" + this.d + ", subTabIndex=" + this.e + ')';
    }
}
