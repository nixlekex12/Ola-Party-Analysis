package com.yy.hiyo.tools.revenue.prop;

import android.view.ViewGroup;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.service.j;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public interface c {
    void H0(com.yy.hiyo.channel.cbase.tools.f r1);

    void Z0(com.yy.hiyo.channel.cbase.tools.f r1);

    com.yy.hiyo.wallet.base.revenue.gift.a b();

    void c(com.yy.hiyo.wallet.base.revenue.prop.bean.e r1);

    boolean isDestroy();

    void n();

    void o(List<UserInfoKS> r1, List<Long> r2);

    void p(ViewGroup r1);

    void q(com.yy.hiyo.wallet.base.revenue.gift.event.b r1);

    void r(j r1, ChannelDetailInfo r2, com.yy.hiyo.wallet.base.revenue.gift.event.d r3);
}
