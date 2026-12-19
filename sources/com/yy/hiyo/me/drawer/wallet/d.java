package com.yy.hiyo.me.drawer.wallet;

import com.yy.hiyo.wallet.base.pay.bean.CouponBean;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class d {
    private final long a;

    @Nullable
    private final List<CouponBean> b;

    @Nullable
    private CouponBean c;

    /* JADX WARN: Multi-variable type inference failed */
    public d(long r5, @Nullable List<? extends CouponBean> r7) {
        this.a = r5;
        this.b = r7;
        if (r7 == 0) goto L13;
        Iterator r6 = r7.iterator();
    L6:
        if (r6.hasNext() == false) goto L20;
        CouponBean r8 = (CouponBean) r6.next();
        CouponBean r9 = this.c;
        if (r9 == null) goto L9;
        long r0 = r8.validEndTime;
        Intrinsics.e(r9);
        if (r0 >= r9.validEndTime) goto L6;
    L9:
        this.c = r8;
        goto L6
    L20:
        return;
    }

    @Nullable
    public final CouponBean a() {
        return this.c;
    }

    @Nullable
    public final List<CouponBean> b() {
        return this.b;
    }

    public final long c() {
        return this.a;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof d) == true) goto L8;
        return false;
    L8:
        d r9 = (d) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r9.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        int r0 = androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31;
        List<CouponBean> r1 = this.b;
        if (r1 != null) goto L5;
        int r2 = 0;
    L7:
        return r0 + r2;
    L5:
        r2 = r1.hashCode();
        goto L7
    }

    @NotNull
    public String toString() {
        return "MeDrawerWalletData(diamond=" + this.a + ", couponList=" + this.b + ')';
    }
}
