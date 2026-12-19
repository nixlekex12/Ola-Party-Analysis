package com.yy.hiyo.wallet.prop.buy.proto.callback;

import com.yy.hiyo.wallet.base.pay.bean.c;
import com.yy.hiyo.wallet.base.revenue.prop.bean.d;
import com.yy.hiyo.wallet.prop.buy.proto.res.ConsumeConfirmBroInfo;
import com.yy.hiyo.wallet.prop.buy.proto.res.GiftBagAcquireBroInfo;

/* JADX INFO: loaded from: classes9.dex */
public interface a {
    void a(ConsumeConfirmBroInfo r1);

    void b(GiftBagAcquireBroInfo r1);

    void c(c r1);

    void d(d r1);

    void onFail(int r1, String r2);
}
