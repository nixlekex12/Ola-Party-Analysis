package com.yy.hiyo.channel.base.bean;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class e1 {
    private int a;
    private long b;
    private long c;
    private boolean d;

    public e1() {
        this(0, 0, 0, false, 15, null);
    }

    public e1(int r1, long r2, long r4, boolean r6) {
        this.a = r1;
        this.b = r2;
        this.c = r4;
        this.d = r6;
    }

    public /* synthetic */ e1(int r6, long r7, long r9, boolean r11, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 1) == 0) goto L5;
        int r14 = 0;
    L6:
        long r1 = 0;
        if ((r12 & 2) == 0) goto L9;
        long r3 = 0;
    L11:
        if ((r12 & 4) != 0) goto L15;
        r1 = r9;
    L15:
        if ((r12 & 8) == 0) goto L17;
        boolean r15 = false;
    L18:
        this(r14, r3, r1, r15);
        return;
    L17:
        r15 = r11;
        goto L18
    L9:
        r3 = r7;
        goto L11
    L5:
        r14 = r6;
        goto L6
    }

    public final long a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }

    public final long c() {
        return this.c;
    }

    public final boolean d() {
        return this.d;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof e1) == true) goto L8;
        return false;
    L8:
        e1 r9 = (e1) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L18;
        return false;
    L18:
        if (this.d == r9.d) goto L20;
        return false;
    L20:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public int hashCode() {
        int r0 = ((((this.a * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c)) * 31;
        boolean r1 = this.d;
        ?? r2 = r1;
        if (r1 == false) goto L6;
        r2 = 1;
    L6:
        return r0 + r2;
    }

    @NotNull
    public String toString() {
        return "Party3dRoomLevelInfo(curLevel=" + this.a + ", curExp=" + this.b + ", expTarget=" + this.c + ", isLastLevel=" + this.d + ')';
    }
}
