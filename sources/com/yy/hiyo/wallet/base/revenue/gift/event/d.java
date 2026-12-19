package com.yy.hiyo.wallet.base.revenue.gift.event;

import android.graphics.Point;
import android.util.Pair;
import android.view.View;
import androidx.annotation.Nullable;
import com.yy.appbase.common.FacePoint;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.hiyo.wallet.base.revenue.gift.bean.GiftPushBroMessage;
import com.yy.hiyo.wallet.base.revenue.gift.param.ShowGiftPanelParam;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public interface d {
    void A(int r1, String r2, long r3);

    boolean B();

    @Nullable
    String C();

    int D();

    void E(CharSequence r1);

    Point F();

    void G(GiftPushBroMessage r1);

    String H();

    int I();

    boolean J(long r1);

    int K();

    int L();

    void M(com.yy.hiyo.wallet.base.revenue.prop.e r1, com.yy.hiyo.wallet.base.revenue.gift.param.a r2);

    Map<Long, FacePoint> N(com.yy.hiyo.wallet.base.revenue.gift.d r1, Collection<Long> r2);

    boolean O();

    boolean P(com.yy.hiyo.wallet.base.revenue.gift.d r1, long r2);

    int Q();

    boolean R();

    void S(UserInfoKS r1, CharSequence r2);

    com.yy.hiyo.wallet.base.bean.d a();

    void b(long r1, String r3);

    int b3();

    String getGameId();

    @Nullable
    View getGiftBox();

    @Nullable
    com.yy.hiyo.wallet.base.revenue.gift.param.c getGiftButtonParam();

    String getPkId();

    com.yy.hiyo.wallet.base.bean.b h();

    void k(ShowGiftPanelParam r1);

    void k0(long r1);

    int l();

    int m();

    void m1(String r1, long r2, long r4);

    boolean n();

    e<com.yy.hiyo.wallet.base.revenue.prop.bean.d> o();

    Pair<List<Long>, List<Long>> p();

    String q();

    int r();

    void s();

    String t();

    int u();

    boolean v();

    boolean w();

    void x(com.yy.weight.reddot.a r1);

    void y(com.yy.appbase.roomfloat.a r1);

    long z();
}
