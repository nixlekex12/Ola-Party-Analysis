package com.yy.hiyo.gamelist.home.adapter.item.coingame;

import android.os.Build;
import android.os.Message;
import android.text.TextUtils;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.k;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.coins.base.CoinActivityInfo;
import com.yy.hiyo.coins.base.g;
import com.yy.hiyo.gamelist.home.adapter.module.coinnew.CarouselData;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.act.api.goldcoingame.ExchangeLog;

/* JADX INFO: loaded from: classes8.dex */
public class b extends k implements com.yy.hiyo.gamelist.home.adapter.item.coingame.d {
    private static final String d = null;
    private HomeCoinGameWindow a;
    private String b;
    private boolean c;

    class a implements com.yy.hiyo.gamelist.home.adapter.item.coingame.a.e {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.gamelist.home.adapter.item.coingame.a.e
        public void a(List<CoinGameItemData> r2) {
            if (b.tO(this.a) == null) goto L8;
            b.tO(this.a).setData(r2);
            if (b.uO(this.a) == true) goto L9;
            b.vO(this.a, true);
            b.tO(this.a).wc();
            return;
        L9:
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.adapter.item.coingame.b$b, reason: collision with other inner class name */
    class C1883b implements com.yy.hiyo.gamelist.home.adapter.item.coingame.a.i {
        final /* synthetic */ b a;

        C1883b(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.gamelist.home.adapter.item.coingame.a.i
        public void a(long r2) {
            if (b.tO(this.a) == null) goto L6;
            b.tO(this.a).setCoinInfo(r2);
            return;
        }
    }

    class c implements com.yy.appbase.callback.b<List<CoinActivityInfo>> {
        final /* synthetic */ b a;

        c(b r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(List<CoinActivityInfo> r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, String r2, Object... r3) {
            m.l("HomeCoinGameController", "getActivityRes onFail onError code: %d", new Object[]{Integer.valueOf(r1)});
        }

        public void a(List<CoinActivityInfo> r4, Object... r5) {
            if (b.tO(this.a) != null) goto L5;
            return;
        L5:
            int r6 = 0;
            m.l("HomeCoinGameController", "getActivityRes onSuccess", new Object[0]);
            ArrayList r0 = new ArrayList();
            if (r4 != null) goto L8;
        L10:
            r0.add(b.wO(this.a));
            b.tO(this.a).setActivityInfoList(r0);
            return;
        L8:
            if (r6 >= Math.min(2, r4.size())) goto L10;
            r0.add(r4.get(r6));
            r6 = r6 + 1;
            goto L8
        }
    }

    class d implements com.yy.hiyo.gamelist.home.adapter.item.coingame.a.f {
        final /* synthetic */ b a;

        d(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.gamelist.home.adapter.item.coingame.a.f
        public void a(List<ExchangeLog> r3) {
            if (b.tO(this.a) == null) goto L11;
            ArrayList r0 = new ArrayList();
            Iterator<ExchangeLog> r4 = r3.iterator();
        L6:
            if (r4.hasNext() == false) goto L8;
            r0.add(CarouselData.parseExchangeLog(r4.next()));
            goto L6
        L8:
            b.tO(this.a).xc(r0);
            return;
        }
    }

    class e implements com.yy.hiyo.gamelist.home.adapter.item.coingame.a.h {
        final /* synthetic */ b a;

        e(b r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.gamelist.home.adapter.item.coingame.a.h
        public void a(int r2, int r3) {
            if (b.tO(this.a) == null) goto L6;
            b.tO(this.a).Ac(r2, r3);
            return;
        }
    }

    static {
        d = UriProvider.J();
    }

    public b(com.yy.framework.core.m r1) {
        super(r1);
        this.b = "";
    }

    private void AO() {
        com.yy.hiyo.gamelist.home.adapter.item.coingame.a.h().g(new d(this));
    }

    private void BO() {
        com.yy.hiyo.gamelist.home.adapter.item.coingame.a.h().i(new C1883b(this));
    }

    private void CO() {
        com.yy.hiyo.gamelist.home.adapter.item.coingame.a.h().j(new e(this));
    }

    private void DO() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "second_pg_show").p("topentrance_gid", this.b));
    }

    private void EO() {
        if (Build.VERSION.SDK_INT < 23) goto L6;
        StatusBarManager.INSTANCE.setTransparentState(getActivity(), false);
        return;
    }

    static /* synthetic */ HomeCoinGameWindow tO(b r0) {
        return r0.a;
    }

    static /* synthetic */ boolean uO(b r0) {
        return r0.c;
    }

    static /* synthetic */ boolean vO(b r0, boolean r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ CoinActivityInfo wO(b r0) {
        return r0.xO();
    }

    private CoinActivityInfo xO() {
        return new CoinActivityInfo("coin_shop", x0.k(R.string.home_coin_game_shop), "https://o-static.ihago.net/ikxd/338dc1438ee8875e82cadf0da84504a6/icon_mall.png", UriProvider.g + "/a/hago-coin/index.html");
    }

    private void yO() {
        if (ServiceManagerProxy.d() != null) goto L5;
        return;
    L5:
        ((g) ServiceManagerProxy.d().U(g.class)).ae("coinGame", new c(this));
    }

    private void zO() {
        com.yy.hiyo.gamelist.home.adapter.item.coingame.a.h().m(new a(this));
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.coingame.d
    public void WF() {
        m.l("HomeCoinGameController", "gotoDailyTask", new Object[0]);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "earncoins_dailytask_click").p("topentrance_gid", this.b));
        if (ServiceManagerProxy.d() != null) goto L5;
        return;
    L5:
        ((h0) ServiceManagerProxy.d().U(h0.class)).sw(d, "");
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.coingame.d
    public void az() {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "earncoins_wallet_click").p("topentrance_gid", this.b));
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.coingame.d
    public void f() {
        HomeCoinGameWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(true, r0);
        this.a = null;
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r5) {
        super.handleMessage(r5);
        if (r5.what != com.yy.framework.core.d.SHOW_HOME_COIN_GAME) goto L14;
        boolean r0 = false;
        this.c = false;
        Object r1 = r5.obj;
        if ((r1 instanceof String) == false) goto L7;
        String r2 = p1.I((String) r1);
    L8:
        this.b = r2;
        HomeCoinGameWindow r3 = new HomeCoinGameWindow(this.mContext, this.b, this);
        this.a = r3;
        if (r5.arg1 == 1) goto L12;
        r0 = true;
    L12:
        this.mWindowMgr.r(r3, r0);
        zO();
        AO();
        yO();
        DO();
        return;
    L7:
        r2 = "";
        goto L8
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r4) {
        super.notify(r4);
        if (r4.b != null) goto L5;
        return;
    L5:
        if (com.yy.framework.core.e.e != r4.a) goto L13;
        m.l("HomeCoinGameController", "notify: N_FOREGROUND_CHANGE", new Object[0]);
        if (((Boolean) r4.b).booleanValue() == true) goto L9;
        return;
    L9:
        if (this.a == null) goto L15;
        DO();
        this.a.uc();
        return;
    L15:
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(AbstractWindow r2) {
        super.onWindowAttach(r2);
        z.i().p(com.yy.framework.core.e.e, this);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r3) {
        super.onWindowDetach(r3);
        z.i().t(com.yy.framework.core.e.e, this);
        if (this.a != r3) goto L6;
        this.a = null;
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(AbstractWindow r1) {
        super.onWindowShown(r1);
        EO();
        BO();
        CO();
        if (this.a == null) goto L6;
        DO();
        this.a.uc();
        return;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.coingame.d
    public void refresh() {
        m.l("HomeCoinGameController", "refresh", new Object[0]);
        BO();
        zO();
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.item.coingame.d
    public void xB(CoinActivityInfo r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        m.l("HomeCoinGameController", "gotoLeftTask", new Object[0]);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "earncoins_activity_click").p("topentrance_gid", this.b).p("gid", r4.getGameId()));
        if (TextUtils.isEmpty(r4.getJumpUrl()) == false) goto L7;
        return;
    L7:
        if (ServiceManagerProxy.d() != null) goto L9;
        return;
    L9:
        ((h0) ServiceManagerProxy.d().U(h0.class)).sw(r4.getJumpUrl(), "");
    }
}
