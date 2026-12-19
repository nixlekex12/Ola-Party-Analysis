package com.duowan.hiyo.dress.innner.business.coupons.data;

import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.dressup.CouponItem;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class c {
    @NotNull
    public static final DressCouponItem a(@NotNull CouponItem r6, @NotNull DressCouponState r7) {
        Intrinsics.checkNotNullParameter(r6, "<this>");
        Intrinsics.checkNotNullParameter(r7, "couponState");
        Long r2 = r6.commodity_id;
        Intrinsics.checkNotNullExpressionValue(r2, "this.commodity_id");
        long r3 = r2.longValue();
        Integer r4 = r6.commodity_type;
        Intrinsics.checkNotNullExpressionValue(r4, "this.commodity_type");
        com.duowan.hiyo.virtualmall.resource.a r1 = new com.duowan.hiyo.virtualmall.resource.a(r3, r4.intValue());
        String r5 = r6.coupon_detail_id;
        Intrinsics.checkNotNullExpressionValue(r5, "this.coupon_detail_id");
        DressCouponItem r0 = new DressCouponItem(r1, r5);
        r0.setState(r7);
        Long r8 = r6.expire_ts;
        Intrinsics.checkNotNullExpressionValue(r8, "expire_ts");
        r0.setExpireTs(r8.longValue());
        Long r9 = r6.count;
        Intrinsics.checkNotNullExpressionValue(r9, "this@from.count");
        r0.setCount(r9.longValue());
        return r0;
    }

    @NotNull
    public static final CouponItem b(@NotNull DressCouponItem r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        CouponItem r4 = new CouponItem.Builder().commodity_id(Long.valueOf(r3.getKey().b())).commodity_type(Integer.valueOf(r3.getKey().a())).coupon_detail_id(r3.getDetailId()).expire_ts(Long.valueOf(r3.getExpireTs())).build();
        Intrinsics.checkNotNullExpressionValue(r4, "Builder().commodity_id(t…ts(this.expireTs).build()");
        return r4;
    }
}
