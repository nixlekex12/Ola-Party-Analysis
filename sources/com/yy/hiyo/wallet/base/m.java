package com.yy.hiyo.wallet.base;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.hiyo.wallet.base.pay.PayPlatform;
import com.yy.hiyo.wallet.base.pay.bean.BalanceKvoInfo;
import com.yy.hiyo.wallet.base.pay.bean.CouponBean;
import com.yy.hiyo.wallet.base.pay.bean.CouponDiscountBean;
import com.yy.hiyo.wallet.base.pay.bean.OrderInfoRes;
import com.yy.hiyo.wallet.base.pay.bean.ProductItemInfo;
import com.yy.hiyo.wallet.base.pay.bean.SuperBeanInfo;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes9.dex */
public interface m extends com.hgrouter.service.b {
    void Iu(int r1, Map<String, Object> r2, com.yy.hiyo.wallet.base.pay.callback.a<List<ProductItemInfo>> r3);

    void NE();

    n Ot();

    BalanceKvoInfo Sf();

    @NonNull
    com.yy.hiyo.wallet.base.revenue.pay.b Vd(@NonNull PayPlatform r1, @NonNull Activity r2, @NonNull com.yy.hiyo.wallet.base.pay.bean.d r3, com.yy.hiyo.wallet.base.pay.callback.c r4);

    void Xi(com.yy.hiyo.wallet.base.revenue.pay.c r1);

    void Y0(com.yy.hiyo.wallet.base.pay.callback.b r1);

    @Nullable
    List<ProductItemInfo> YG(int r1);

    n Ym(PayPlatform r1);

    void Yo(boolean r1, com.yy.hiyo.wallet.base.pay.callback.a<List<CouponBean>> r2);

    void ac(long r1, List<Integer> r3, com.yy.hiyo.wallet.base.pay.callback.a<List<CouponDiscountBean>> r4);

    void ce(com.yy.hiyo.wallet.base.revenue.pay.a r1);

    void de(com.yy.hiyo.wallet.base.pay.callback.a<SuperBeanInfo> r1);

    void f1(String r1, @Nullable Function2<Integer, String, Unit> r2);

    void fa(com.yy.hiyo.wallet.base.revenue.pay.c r1);

    void hp(com.yy.hiyo.wallet.base.revenue.pay.a r1);

    void r1(String r1);

    void sF(int r1, int r2, String r3, Map<String, Object> r4, com.yy.hiyo.wallet.base.pay.callback.a<List<ProductItemInfo>> r5);

    boolean we();

    void y3(long r1, com.yy.hiyo.wallet.base.pay.callback.a<OrderInfoRes> r3);
}
