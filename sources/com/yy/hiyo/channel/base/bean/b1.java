package com.yy.hiyo.channel.base.bean;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b1 {

    @NotNull
    private final List<Long> a;

    @NotNull
    private final List<Long> b;
    private final long c;
    private final boolean d;

    public b1(@NotNull List<Long> r2, @NotNull List<Long> r3, long r4, boolean r6) {
        Intrinsics.checkNotNullParameter(r2, "priceList");
        Intrinsics.checkNotNullParameter(r3, "viewerNumList");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r6;
    }

    public /* synthetic */ b1(List r7, List r8, long r9, boolean r11, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 4) == 0) goto L5;
        r9 = 0;
    L5:
        long r3 = r9;
        if ((r12 & 8) == 0) goto L8;
        boolean r5 = true;
    L9:
        this(r7, r8, r3, r5);
        return;
    L8:
        r5 = r11;
        goto L9
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ b1 b(b1 r3, List r4, List r5, long r6, boolean r8, int r9, Object r10) {
        if ((r9 & 1) == 0) goto L6;
        r4 = r3.a;
    L6:
        if ((r9 & 2) == 0) goto L8;
        r5 = r3.b;
    L8:
        List r11 = r5;
        if ((r9 & 4) == 0) goto L11;
        r6 = r3.c;
    L11:
        long r0 = r6;
        if ((r9 & 8) == 0) goto L14;
        r8 = r3.d;
    L14:
        List r7 = r4;
        return r3.a(r7, r11, r0, r8);
    }

    @NotNull
    public final b1 a(@NotNull List<Long> r8, @NotNull List<Long> r9, long r10, boolean r12) {
        Intrinsics.checkNotNullParameter(r8, "priceList");
        Intrinsics.checkNotNullParameter(r9, "viewerNumList");
        return new b1(r8, r9, r10, r12);
    }

    public final boolean c() {
        return this.d;
    }

    public final boolean d() {
        if ((!this.a.isEmpty()) == true) goto L5;
    L7:
        return false;
    L5:
        if ((!this.b.isEmpty()) == false) goto L7;
        return true;
    }

    public final long e() {
        return this.c;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof b1) == true) goto L8;
        return false;
    L8:
        b1 r9 = (b1) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r9.b) == true) goto L15;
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

    @NotNull
    public final List<Long> f() {
        return this.a;
    }

    @NotNull
    public final List<Long> g() {
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public int hashCode() {
        int r0 = ((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c)) * 31;
        boolean r1 = this.d;
        ?? r2 = r1;
        if (r1 == false) goto L6;
        r2 = 1;
    L6:
        return r0 + r2;
    }

    @NotNull
    public String toString() {
        return "PaidLiveConfig(priceList=" + this.a + ", viewerNumList=" + this.b + ", previewSecond=" + this.c + ", enableIncomeReminder=" + this.d + ')';
    }
}
