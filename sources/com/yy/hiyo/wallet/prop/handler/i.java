package com.yy.hiyo.wallet.prop.handler;

import androidx.annotation.NonNull;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.mobile.framework.revenuesdk.gift.o;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public interface i {
    List<GiftItemInfo> b(int r1, int r2);

    void c(com.yy.hiyo.wallet.base.revenue.prop.e r1, com.yy.hiyo.wallet.base.revenue.gift.event.e<List<GiftItemInfo>> r2);

    void e(com.yy.hiyo.wallet.base.revenue.gift.bean.j r1);

    void f(int r1, int r2, @NonNull o<com.yy.mobile.framework.revenuesdk.gift.callbackresult.i> r3);

    List<GiftItemInfo> h(long r1, int r3);

    void j(com.yy.hiyo.wallet.base.revenue.prop.e r1);

    void k(com.yy.hiyo.wallet.prop.data.param.d r1, com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.prop.bean.d> r2);

    void l(com.yy.hiyo.wallet.base.revenue.prop.e r1, com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.gift.bean.k> r2, boolean r3);
}
