package com.yy.hiyo.channel.base.bean.video;

import androidx.privacysandbox.ads.adservices.adselection.b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class a {
    private boolean a;
    private final int b;
    private int c;

    @Nullable
    private final String d;
    private long e;
    private final boolean f;
    private boolean g;

    public a() {
        this(false, 0, 0, null, 0, false, 63, null);
    }

    public a(boolean r1, int r2, int r3, @Nullable String r4, long r5, boolean r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
        this.f = r7;
    }

    public /* synthetic */ a(boolean r7, int r8, int r9, String r10, long r11, boolean r13, int r14, DefaultConstructorMarker r15) {
        if ((r14 & 1) == 0) goto L5;
        boolean r16 = false;
    L7:
        if ((r14 & 2) == 0) goto L9;
        int r1 = 0;
    L11:
        if ((r14 & 4) == 0) goto L13;
        int r2 = 0;
    L15:
        if ((r14 & 8) == 0) goto L17;
        r10 = "";
    L17:
        String r3 = r10;
        if ((r14 & 16) == 0) goto L20;
        r11 = 0;
    L20:
        long r4 = r11;
        if ((r14 & 32) == 0) goto L23;
        boolean r17 = false;
    L24:
        this(r16, r1, r2, r3, r4, r17);
        return;
    L23:
        r17 = r13;
        goto L24
    L13:
        r2 = r9;
        goto L15
    L9:
        r1 = r8;
        goto L11
    L5:
        r16 = r7;
        goto L7
    }

    public final boolean a() {
        return this.a;
    }

    @Nullable
    public final String b() {
        return this.d;
    }

    public final int c() {
        return this.c;
    }

    public final long d() {
        return this.e;
    }

    public final boolean e() {
        return this.g;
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
        if (this.c == r9.c) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r9.d) == true) goto L21;
        return false;
    L21:
        if (this.e == r9.e) goto L24;
        return false;
    L24:
        if (this.f == r9.f) goto L26;
        return false;
    L26:
        return true;
    }

    public final boolean f() {
        return this.f;
    }

    public final void g(boolean r1) {
        this.a = r1;
    }

    public final void h(boolean r1) {
        this.g = r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v11, types: [int] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public int hashCode() {
        boolean r0 = this.a;
        ?? r1 = 1;
        ?? r2 = r0;
        if (r0 == false) goto L5;
        r2 = 1;
    L5:
        int r3 = ((((r2 * 31) + this.b) * 31) + this.c) * 31;
        String r4 = this.d;
        if (r4 != null) goto L8;
        int r5 = 0;
    L9:
        int r6 = (((r3 + r5) * 31) + b.a(this.e)) * 31;
        boolean r7 = this.f;
        if (r7 == true) goto L14;
        r1 = r7;
    L14:
        return r6 + r1;
    L8:
        r5 = r4.hashCode();
        goto L9
    }

    public final void i(int r1) {
        this.c = r1;
    }

    public final void j(long r1) {
        this.e = r1;
    }

    @NotNull
    public String toString() {
        return "BarrageConfigData(has=" + this.a + ", dailyLimit=" + this.b + ", remainCnt=" + this.c + ", popUrl=" + this.d + ", resetSecond=" + this.e + ", isWhite=" + this.f + ')';
    }
}
