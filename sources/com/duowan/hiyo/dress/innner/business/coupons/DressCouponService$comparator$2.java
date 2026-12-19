package com.duowan.hiyo.dress.innner.business.coupons;

import com.duowan.hiyo.dress.innner.business.coupons.select.c;
import com.duowan.hiyo.dress.innner.business.coupons.select.d;
import java.util.Comparator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
final class DressCouponService$comparator$2 extends Lambda implements Function0<Comparator<d>> {
    public static final DressCouponService$comparator$2 INSTANCE = null;

    static {
        INSTANCE = new DressCouponService$comparator$2();
    }

    DressCouponService$comparator$2() {
        super(0);
    }

    public static /* synthetic */ int a(d r0, d r1) {
        return invoke$lambda$0(r0, r1);
    }

    private static final int invoke$lambda$0(d r7, d r8) {
        if ((r7 instanceof c) == false) goto L6;
        return -1;
    L6:
        if ((r8 instanceof c) == false) goto L8;
        return 1;
    L8:
        Intrinsics.f(r7, "null cannot be cast to non-null type com.duowan.hiyo.dress.innner.business.coupons.select.DressCouponSelectItem");
        com.duowan.hiyo.dress.innner.business.coupons.select.b r9 = (com.duowan.hiyo.dress.innner.business.coupons.select.b) r7;
        Intrinsics.f(r8, "null cannot be cast to non-null type com.duowan.hiyo.dress.innner.business.coupons.select.DressCouponSelectItem");
        com.duowan.hiyo.dress.innner.business.coupons.select.b r10 = (com.duowan.hiyo.dress.innner.business.coupons.select.b) r8;
        if (r9.c() <= r10.c()) goto L12;
        return -1;
    L12:
        if (r9.c() >= r10.c()) goto L15;
        return 1;
    L15:
        if (r9.b().getExpireTs() > 0) goto L18;
        return 1;
    L18:
        if (r10.b().getExpireTs() > 0) goto L21;
        return -1;
    L21:
        return Intrinsics.i(r9.b().getExpireTs(), r10.b().getExpireTs());
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Comparator<d> invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Comparator<d> invoke2() {
        return new a();
    }
}
