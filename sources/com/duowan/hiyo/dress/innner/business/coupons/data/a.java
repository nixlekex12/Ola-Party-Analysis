package com.duowan.hiyo.dress.innner.business.coupons.data;

import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    @NotNull
    private final b a;

    @Nullable
    private DressCouponItem b;

    @Nullable
    private com.yy.base.event.kvo.helper.a c;
    private int d;

    public a(@NotNull b r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.a = r2;
    }

    private final boolean a() {
        if ((this.d & 7) != 7) goto L9;
        com.yy.base.event.kvo.helper.a r0 = this.c;
        if (r0 == null) goto L7;
        r0.a();
    L7:
        this.c = null;
        this.b = null;
        this.d = 0;
        return true;
    L9:
        return false;
    }

    public final void b(@NotNull DressCouponItem r2) {
        Intrinsics.checkNotNullParameter(r2, "item");
        this.d = 0;
        if (r2.getCommodity() == null) goto L6;
        this.d |= 1;
        this.a.D(r2);
    L6:
        if (r2.getHasLimitCommodity() == false) goto L11;
        if (r2.getLimitGoods() == null) goto L11;
        this.d |= 2;
        this.a.S2(r2);
    L11:
        if (r2.getHasLimitCategory() == false) goto L16;
        if (r2.getLimitCategories() == null) goto L16;
        this.d |= 4;
        this.a.Z1(r2);
    L16:
        if (a() == true) goto L24;
        this.b = r2;
        if (this.c != null) goto L22;
        com.yy.base.event.kvo.helper.a r0 = new com.yy.base.event.kvo.helper.a(this);
        this.c = r0;
    L20:
        Intrinsics.e(r0);
        r0.d(r2);
        return;
    L22:
        if (Intrinsics.c(r2, r2) == true) goto L26;
        com.yy.base.event.kvo.helper.a r1 = this.c;
        Intrinsics.e(r1);
        r1.a();
        r0 = this.c;
        goto L20
    L26:
        return;
    }

    @KvoMethodAnnotation(name = "kvo_commodity", sourceClass = DressCouponItem.class, thread = 1)
    public final void onCommodityReady(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        if (r3.i() == false) goto L5;
        return;
    L5:
        b r0 = this.a;
        e r4 = r3.t();
        Intrinsics.checkNotNullExpressionValue(r4, "event.source()");
        r0.D((DressCouponItem) r4);
        this.d |= 1;
        a();
    }

    @KvoMethodAnnotation(name = "kvo_goods", sourceClass = DressCouponItem.class, thread = 1)
    public final void onLimitGoodsReady(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        if (r3.i() == false) goto L5;
        return;
    L5:
        b r0 = this.a;
        e r4 = r3.t();
        Intrinsics.checkNotNullExpressionValue(r4, "event.source()");
        r0.S2((DressCouponItem) r4);
        this.d |= 2;
        a();
    }

    @KvoMethodAnnotation(name = "kvo_categories", sourceClass = DressCouponItem.class, thread = 1)
    public final void onLimitTabReady(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        if (r3.i() == false) goto L5;
        return;
    L5:
        b r0 = this.a;
        e r4 = r3.t();
        Intrinsics.checkNotNullExpressionValue(r4, "event.source()");
        r0.Z1((DressCouponItem) r4);
        this.d |= 4;
        a();
    }
}
