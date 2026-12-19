package com.yy.hiyo.wallet.base.revenue.prop;

import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftItemInfo;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftPushBroMessage;
import com.yy.hiyo.wallet.base.revenue.gift.param.GiftHandlerParam;
import com.yy.hiyo.wallet.base.revenue.gift.param.ShowGiftPanelParam;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public interface e {
    void A(boolean r1, GiftItemInfo r2, com.yy.appbase.push.pushhiido.a<Boolean> r3);

    boolean B();

    int D();

    com.yy.hiyo.wallet.base.revenue.gift.e I();

    boolean X0();

    String a();

    void c(com.yy.hiyo.wallet.base.revenue.prop.bean.e r1);

    @NonNull
    GiftHandlerParam e();

    void j();

    void k(ShowGiftPanelParam r1);

    void m(@NonNull com.yy.hiyo.wallet.base.revenue.gift.bean.d r1);

    void n();

    void o(ViewGroup r1);

    void r(@NonNull GiftPushBroMessage r1);

    void t();

    void v(com.yy.hiyo.wallet.base.revenue.gift.event.e<List<GiftItemInfo>> r1);
}
