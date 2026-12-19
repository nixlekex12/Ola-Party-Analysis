package com.yy.hiyo.wallet.ad.appopen;

import androidx.privacysandbox.ads.adservices.adselection.b;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
final class a {
    private final int a;
    private boolean b;

    @Nullable
    private com.yy.socialplatformbase.data.a c;
    private final long d;

    public a(int r1, boolean r2, @Nullable com.yy.socialplatformbase.data.a r3, long r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    public /* synthetic */ a(int r7, boolean r8, com.yy.socialplatformbase.data.a r9, long r10, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 2) == 0) goto L5;
        boolean r2 = false;
    L7:
        if ((r12 & 8) == 0) goto L9;
        r10 = System.currentTimeMillis();
    L9:
        this(r7, r2, r9, r10);
        return;
    L5:
        r2 = r8;
        goto L7
    }

    private final boolean b() {
        if ((System.currentTimeMillis() - this.d) <= TimeUnit.HOURS.toMillis(3)) goto L5;
        return true;
    L5:
        return false;
    }

    public final int a() {
        return this.a;
    }

    public final boolean c() {
        if (this.a > 0) goto L5;
    L9:
        return false;
    L5:
        if (this.b == false) goto L9;
        if (b() == true) goto L9;
        return true;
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
        if (this.d == r9.d) goto L20;
        return false;
    L20:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public int hashCode() {
        int r0 = this.a * 31;
        boolean r1 = this.b;
        ?? r2 = r1;
        if (r1 == false) goto L5;
        r2 = 1;
    L5:
        int r3 = (r0 + r2) * 31;
        com.yy.socialplatformbase.data.a r4 = this.c;
        if (r4 != null) goto L8;
        int r5 = 0;
    L10:
        return ((r3 + r5) * 31) + b.a(this.d);
    L8:
        r5 = r4.hashCode();
        goto L10
    }

    @NotNull
    public String toString() {
        return "CacheAd(adId=" + this.a + ", hasEntity=" + this.b + ", entity=" + this.c + ", requestAt=" + this.d + ')';
    }
}
