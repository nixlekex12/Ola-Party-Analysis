package com.duowan.hiyo.dress.innner.business.coupons.select;

import com.duowan.hiyo.dress.innner.business.coupons.data.DressCouponItem;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.dressup.CouponUseInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends d {

    @NotNull
    private final DressCouponItem b;
    private boolean c;
    private long d;

    public b(@NotNull DressCouponItem r2) {
        Intrinsics.checkNotNullParameter(r2, "coupon");
        this.b = r2;
        this.c = true;
    }

    @NotNull
    public final DressCouponItem b() {
        return this.b;
    }

    public final long c() {
        return this.d;
    }

    public final boolean d() {
        return this.c;
    }

    public final void e(long r1) {
        this.d = r1;
    }

    public final void f(boolean r1) {
        this.c = r1;
    }

    @NotNull
    public final CouponUseInfo g() {
        return new CouponUseInfo(com.duowan.hiyo.dress.innner.business.coupons.data.c.b(this.b), Long.valueOf(this.d));
    }

    @NotNull
    public String toString() {
        return "(coupon=" + this.b + ", reduceAmount=" + this.d + ')';
    }
}
