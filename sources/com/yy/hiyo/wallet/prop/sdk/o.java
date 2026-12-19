package com.yy.hiyo.wallet.prop.sdk;

import androidx.annotation.NonNull;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftPushBroMessage;
import com.yy.hiyo.wallet.prop.sdk.pack.PropsItem;
import com.yy.mobile.framework.revenuesdk.gift.callbackresult.GetPropsPartsResult;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public interface o {
    void a(com.yy.hiyo.wallet.prop.data.param.d r1, com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.prop.bean.d> r2);

    void b(com.yy.hiyo.wallet.prop.data.param.c r1, com.yy.hiyo.wallet.base.revenue.gift.event.e<List<PropsItem>> r2);

    void c(com.yy.hiyo.wallet.base.revenue.prop.b<com.yy.hiyo.wallet.base.revenue.gift.bean.d> r1);

    void d(com.yy.mobile.framework.revenuesdk.gift.requestparam.a r1, com.yy.mobile.framework.revenuesdk.gift.o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.a> r2);

    void e(n<GiftPushBroMessage> r1);

    void f(com.yy.hiyo.wallet.prop.data.param.a r1, boolean r2, com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.gift.bean.k> r3);

    void g(com.yy.hiyo.wallet.prop.data.param.b r1, com.yy.hiyo.wallet.base.revenue.gift.event.e<List<GiftItemInfo>> r2);

    void getPropsDynamicResource(@NonNull com.yy.mobile.framework.revenuesdk.gift.requestparam.l r1, @NonNull com.yy.mobile.framework.revenuesdk.gift.o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.i> r2);

    void getPropsParts(@NonNull com.yy.mobile.framework.revenuesdk.gift.requestparam.c r1, @NonNull com.yy.mobile.framework.revenuesdk.gift.o<GetPropsPartsResult> r2);

    void h(com.yy.hiyo.wallet.base.revenue.gift.bean.j r1);

    List<GiftItemInfo> i(com.yy.hiyo.wallet.prop.data.param.a r1);

    void j(com.yy.hiyo.wallet.base.revenue.prop.b<com.yy.hiyo.wallet.base.revenue.gift.bean.d> r1);
}
