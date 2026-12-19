package com.duowan.hiyo.dress.innner.business.coupons;

import android.content.Context;
import com.duowan.hiyo.dress.innner.business.coupons.data.DressCouponItem;
import com.duowan.hiyo.dress.innner.business.coupons.select.DressCouponSelectData;
import com.duowan.hiyo.dress.innner.business.coupons.select.d;
import com.duowan.hiyo.dress.innner.business.shopcart.data.ShoppingCartData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public interface b extends com.hgrouter.service.b {

    public static final class a {
        public static /* synthetic */ void a(b r0, DressCouponSelectData r1, com.duowan.hiyo.dress.innner.business.coupons.select.b r2, int r3, Object r4) {
            if (r4 != null) goto L9;
            if ((r3 & 2) == 0) goto L6;
            r2 = null;
        L6:
            r0.Z3(r1, r2);
            return;
        L9:
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: computeCoupons");
        }
    }

    void Mx();

    void Td(@NotNull Context r1, @NotNull DressCouponSelectData r2, int r3, @NotNull Function1<? super d, Unit> r4);

    void Z3(@NotNull DressCouponSelectData r1, @Nullable com.duowan.hiyo.dress.innner.business.coupons.select.b r2);

    void Zd(@NotNull ShoppingCartData r1, @NotNull Function1<? super DressCouponSelectData, Unit> r2);

    void eL();

    void g4(@NotNull Context r1, @NotNull DressCouponItem r2, @NotNull CharSequence r3);
}
