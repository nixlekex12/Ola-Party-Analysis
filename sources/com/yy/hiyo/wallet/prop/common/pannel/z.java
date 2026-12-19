package com.yy.hiyo.wallet.prop.common.pannel;

import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.param.ShowGiftPanelParam;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes9.dex */
public interface z {
    boolean V0();

    void d(com.yy.hiyo.wallet.prop.gift.data.bean.b r1);

    void destroy();

    List<com.yy.hiyo.wallet.base.revenue.gift.param.b> e();

    com.yy.hiyo.wallet.base.revenue.gift.event.e<List<GiftItemInfo>> f();

    void g();

    com.yy.hiyo.wallet.base.revenue.gift.event.e<com.yy.hiyo.wallet.base.revenue.gift.bean.k> h();

    void i(ShowGiftPanelParam r1, String r2);

    void j();

    CopyOnWriteArrayList<GiftItemInfo> k();
}
