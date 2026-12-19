package com.yy.hiyo.wallet.module.recharge.dialog;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.appbase.thirdreport.ThirdTrackEvent;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.t1;
import com.yy.base.utils.x0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.wallet.base.pay.bean.BalanceResponse;
import com.yy.hiyo.wallet.base.pay.bean.CouponBean;
import com.yy.hiyo.wallet.base.pay.bean.ProductItemInfo;
import com.yy.hiyo.wallet.pay.PayUtils;
import com.yy.hiyo.wallet.pay.s;
import com.yy.webservice.WebEnvSettings;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import net.ihago.money.api.rechargepage.RechargeScene;

/* JADX INFO: loaded from: classes9.dex */
public class j extends com.yy.hiyo.wallet.module.recharge.c implements com.yy.hiyo.wallet.module.recharge.dialog.a {
    private int A;
    private String B;
    private boolean C;
    private String[] D;
    private com.yy.hiyo.game.service.protocol.a E;
    long F;
    boolean G;
    Runnable H;
    private com.yy.hiyo.wallet.module.recharge.dialog.f w;
    private com.yy.hiyo.wallet.base.pay.callback.a<com.yy.hiyo.wallet.base.pay.bean.c> x;
    private long y;
    private k z;

    class a extends com.yy.hiyo.game.service.protocol.a {
        final /* synthetic */ j a;

        a(j r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onGameExited(com.yy.hiyo.game.service.bean.j r3, int r4) {
            super.onGameExited(r3, r4);
            Object[] r0 = new Object[2];
            r0[0] = Integer.valueOf(r4);
            if (r3 != null) goto L5;
            Object r5 = "mContext id null";
        L6:
            r0[1] = r5;
            com.yy.base.logger.m.l("FTPayRechargeDialogController", "game exist gameExitType: %d, GamePlayContext: %s", r0);
            j.eP(this.a, true);
            return;
        L5:
            r5 = r3.getGameInfo();
            goto L6
        }
    }

    class b implements Runnable {
        final /* synthetic */ Message a;
        final /* synthetic */ j b;

        b(j r1, Message r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            j.fP(this.b, this.a);
        }
    }

    class c extends com.yy.hiyo.wallet.base.pay.callback.d {
        final /* synthetic */ int a;
        final /* synthetic */ ProductItemInfo b;
        final /* synthetic */ j c;

        c(j r1, int r2, ProductItemInfo r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.d, com.yy.hiyo.wallet.base.pay.callback.c
        public void a(com.yy.billing.base.b r5) {
            this.c.G = false;
            com.yy.base.logger.m.l("FTPayRechargeDialogController", "onRechargeSuccess data: %s", new Object[]{r5});
            j.eP(this.c, false);
            if (r5 == null) goto L6;
            j.rP(this.c, PayUtils.r(r5.d));
            return;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.d, com.yy.hiyo.wallet.base.pay.callback.a
        public /* bridge */ /* synthetic */ void b(@Nullable com.yy.hiyo.wallet.base.pay.bean.c r1) {
            e(r1);
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.d, com.yy.hiyo.wallet.base.pay.callback.c
        public int c() {
            if (1000 == this.a) goto L5;
            return 1;
        L5:
            return 2;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.d
        public void e(@Nullable com.yy.hiyo.wallet.base.pay.bean.c r4) {
            this.c.G = false;
            com.yy.base.logger.m.l("FTPayRechargeDialogController", "onSucceed data: %s", new Object[]{r4});
            j.wP(this.c);
            j r0 = this.c;
            j.yP(r0, this.b, r4, j.xP(r0));
            if (j.zP(this.c) == null) goto L5;
            j.zP(this.c).b(r4);
        L5:
            this.c.onFinish();
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.d, com.yy.hiyo.wallet.base.pay.callback.a
        public void onFailed(int r4, String r5) {
            super.onFailed(r4, r5);
            this.c.G = false;
            com.yy.base.logger.m.d("FTPayRechargeDialogController", "onFailed code: %d,  msg: %s", new Object[]{Integer.valueOf(r4), r5});
            j r0 = this.c;
            j.AP(r0, this.b, r4, r5, j.xP(r0));
            j.BP(this.c, this.b.mOffersCurrencyType);
        }
    }

    class d implements Runnable {
        final /* synthetic */ j a;

        d(j r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            j.CP(this.a);
        }
    }

    class e implements com.yy.hiyo.wallet.base.pay.callback.b {
        final /* synthetic */ j a;

        e(j r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.b
        public void a(@Nullable String r2) {
            if (j.gP(this.a) != null) goto L5;
            return;
        L5:
            if (p1.E(r2) == true) goto L7;
            j.gP(this.a).u(r2);
            return;
        L7:
            j.gP(this.a).u("default");
        }
    }

    class f implements com.yy.hiyo.wallet.base.pay.callback.a<List<ProductItemInfo>> {
        final /* synthetic */ long a;
        final /* synthetic */ j b;

        f(j r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public /* bridge */ /* synthetic */ void b(@Nullable List<ProductItemInfo> r1) {
            d(r1);
        }

        public void d(@Nullable List<ProductItemInfo> r7) {
            com.yy.base.logger.m.l("FTPayRechargeDialogController", "requestRechargeList onSucceed data.size: %d", new Object[]{Integer.valueOf(r.t(r7))});
            if (r.f(r7) == true) goto L8;
            if (j.gP(this.b) == null) goto L12;
            j.gP(this.b).x(r7);
            com.yy.hiyo.wallet.pay.stats.a.w(j.hP(this.b), j.iP(this.b), System.currentTimeMillis() - this.a, false, true);
            s.a.h(j.jP(this.b), p1.E(j.kP(this.b)), this.a);
            this.b.PP();
            return;
        L12:
            return;
        L8:
            if (j.gP(this.b) == null) goto L10;
            j.gP(this.b).n();
        L10:
            ToastUtils.q(j.lP(this.b), x0.k(R.string.tips_refresh_again), 0);
            com.yy.hiyo.wallet.pay.stats.a.w(j.mP(this.b), j.nP(this.b), System.currentTimeMillis() - this.a, false, false);
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public void onFailed(int r7, String r8) {
            com.yy.base.logger.m.d("FTPayRechargeDialogController", "request recharge list fail, code: %d, msg: %s", new Object[]{Integer.valueOf(r7), r8});
            j.oP(this.b, null);
            if (j.gP(this.b) == null) goto L5;
            j.gP(this.b).n();
        L5:
            ToastUtils.q(j.pP(this.b), x0.k(R.string.tips_refresh_again), 0);
            com.yy.hiyo.wallet.pay.stats.a.w(j.qP(this.b), j.sP(this.b), System.currentTimeMillis() - this.a, false, false);
        }
    }

    class g implements com.yy.hiyo.wallet.base.pay.callback.a<List<CouponBean>> {
        final /* synthetic */ j a;

        g(j r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public /* bridge */ /* synthetic */ void b(@Nullable List<CouponBean> r1) {
            d(r1);
        }

        public void d(@Nullable List<CouponBean> r4) {
            if (j.gP(this.a) == null) goto L9;
            String r0 = x0.k(R.string.title_coupon);
            j.tP(this.a, null);
            if (r.f(r4) == true) goto L7;
            String r1 = r4.get(0).couponName;
            j.uP(this.a, r4.get(0));
            j r2 = this.a;
            j.vP(r2, j.gP(r2).i());
            r0 = r1;
        L7:
            j.gP(this.a).q(r0, !r.f(r4));
            return;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public void onFailed(int r1, String r2) {
        }
    }

    public j(com.yy.framework.core.m r7) {
        super(r7);
        this.D = new String[]{"hago_default_30diam_0.99_181011", "hago_default_58diam_1.99_181011", "hago_default_150diam_4.99_181011", "hago_default_298diam_9.99_181011", "hago_default_598diam_19.99_181011", "hago_default_1198diam_39.99_181011"};
        this.E = new a(this);
        this.F = System.currentTimeMillis();
        this.G = false;
        this.H = new d(this);
        ((com.yy.hiyo.game.service.f) getServiceManager().U(com.yy.hiyo.game.service.f.class)).registerGameLifecycle(this.E);
        registerMessage(com.yy.appbase.a.b);
        registerMessage(com.yy.appbase.a.j);
        z.i().p(com.yy.framework.core.e.e, this);
    }

    static /* synthetic */ void AP(j r0, ProductItemInfo r1, int r2, String r3, int r4) {
        r0.JO(r1, r2, r3, r4);
    }

    static /* synthetic */ void BP(j r0, int r1) {
        r0.QP(r1);
    }

    static /* synthetic */ void CP(j r0) {
        r0.MP();
    }

    private String DP(String r5) {
        HashMap r0 = new HashMap(4);
        r0.put("source", "2");
        r0.put(RemoteMessageConst.FROM, "" + this.c);
        r0.put("pid", this.k);
        r0.put("dialogFrom", "" + this.c);
        r0.put("packagename", "com.live.party");
        if (p1.E(this.j) == true) goto L6;
        r0.put("actId", this.j);
    L6:
        if (this.g <= 0) goto L8;
        r0.put("plugin", "" + this.g);
        r0.put("inSeat", "" + this.h);
        r0.put("roomGid", EO());
    L8:
        r0.put("clientGid", EO());
        return t1.b(r5, r0);
    }

    private String EP() {
        String r0 = d1.p("key_crystal_url" + com.yy.appbase.account.b.n(), "");
        if (TextUtils.isEmpty(r0) == false) goto L5;
        return r0;
    L5:
        return DP(r0);
    }

    private String FP() {
        com.yy.base.logger.m.l("FTPayRechargeDialogController", "isOnlyNative = " + this.m, new Object[0]);
        if (this.m == false) goto L6;
        return "";
    L6:
        if (this.C == false) goto L9;
        com.yy.base.logger.m.l("FTPayRechargeDialogController", "hadCacheUrl rechargeUrl = " + this.B, new Object[0]);
        return this.B;
    L9:
        this.C = true;
        this.B = d1.p("key_recharge_url" + com.yy.appbase.account.b.n(), "");
        com.yy.base.logger.m.l("FTPayRechargeDialogController", "rechargeUrl = " + this.B, new Object[0]);
        if (TextUtils.isEmpty(this.B) == true) goto L13;
        this.B = DP(this.B);
    L13:
        return this.B;
    }

    private void GP(Message r4) {
        Object r0 = r4.obj;
        if ((r0 instanceof com.yy.hiyo.wallet.base.pay.callback.a) == false) goto L5;
        this.x = (com.yy.hiyo.wallet.base.pay.callback.a) r0;
    L5:
        this.A = 0;
        Bundle r1 = r4.getData();
        if (r1 == null) goto L8;
        this.A = r4.arg1;
    L8:
        HO(r1);
        RP(true);
        com.yy.appbase.thirdreport.h.a.f(new ThirdTrackEvent().a("goods_pop_show").d("gid", EO()).d("enter_type", String.valueOf(this.c)));
        com.yy.hiyo.wallet.pay.stats.a.h(EO(), this.c);
    }

    private void HP(boolean r2) {
        if (this.mDialogLinkManager.m() == false) goto L5;
        this.mDialogLinkManager.a();
    L5:
        u.Z(this.H);
        if (r2 == false) goto L9;
        onDestroy();
        return;
    }

    private boolean IP() {
        if (this.mDialogLinkManager.j() != com.yy.framework.core.ui.dialog.frame.g.E) goto L5;
        return true;
    L5:
        return false;
    }

    private /* synthetic */ void JP() {
        com.yy.hiyo.wallet.module.recharge.preconnection.a.b(getEnvironment().getActivity());
    }

    private /* synthetic */ Unit KP(boolean r1, BalanceResponse r2) {
        if (r1 == false) goto L6;
        CO();
        LO();
        return null;
    L6:
        return null;
    }

    private /* synthetic */ Unit LP(boolean r1, BalanceResponse r2, Long r3, String r4) {
        com.yy.base.logger.m.l("FTPayRechargeDialogController", "request balance fail", new Object[0]);
        if (r1 == false) goto L7;
        CO();
        LO();
        return null;
    L7:
        return null;
    }

    private void MP() {
        if (TextUtils.isEmpty(FP()) == true) goto L5;
        return;
    L5:
        ((com.yy.hiyo.wallet.base.m) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.m.class)).Y0(new e(this));
    }

    private void NP(final boolean r3) {
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(FP()) == false) goto L10;
        ((com.yy.hiyo.wallet.base.m) getServiceManager().U(com.yy.hiyo.wallet.base.m.class)).Sf().forceReq().a(new h(this, r3)).a(new i(this, r3));
        return;
    }

    private void OP(CouponBean r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.equals(this.s) == true) goto L10;
        com.yy.hiyo.wallet.module.recharge.dialog.f r0 = this.w;
        if (r0 == null) goto L11;
        this.s = r3;
        r0.q(r3.couponName, true);
        VO(this.w.i());
        return;
    L11:
        return;
    }

    private void QP(int r12) {
        if (r12 != 1805) goto L8;
        if (TextUtils.isEmpty(FP()) == true) goto L8;
        return;
    L8:
        if (r12 == 1826) goto L10;
    L12:
        long r1 = System.currentTimeMillis();
        List<ProductItemInfo> r3 = ((com.yy.hiyo.wallet.base.m) getServiceManager().U(com.yy.hiyo.wallet.base.m.class)).YG(r12);
        if (r.f(r3) == false) goto L15;
    L21:
        ((com.yy.hiyo.wallet.base.m) getServiceManager().U(com.yy.hiyo.wallet.base.m.class)).sF(this.c, r12, this.k, null, new f(this, r1));
        return;
    L15:
        if (this.w == null) goto L21;
        Iterator<ProductItemInfo> r4 = r3.iterator();
    L18:
        if (r4.hasNext() == false) goto L20;
        ProductItemInfo r5 = r4.next();
        r5.couponDiscountBean = null;
        r5.couponBean = null;
        goto L18
    L20:
        this.w.x(r3);
        com.yy.hiyo.wallet.pay.stats.a.w(EO(), this.c, System.currentTimeMillis() - r1, true, true);
        s.a.h(this.k, p1.E(this.B), r1);
        PP();
        goto L21
    L10:
        if (TextUtils.isEmpty(EP()) == true) goto L12;
    }

    private void RP(boolean r9) {
        String r7 = FP();
        if (this.n == false) goto L5;
        String r0 = EP();
    L6:
        String r5 = r0;
        if (r9 == false) goto L11;
        com.yy.hiyo.wallet.module.recharge.dialog.f r10 = new com.yy.hiyo.wallet.module.recharge.dialog.f(this.mContext, this, r7, this.k, r5, this.n);
    L9:
        this.w = r10;
    L13:
        this.z = new k();
        com.yy.hiyo.wallet.module.recharge.dialog.f r11 = this.w;
        if (DO() == null) goto L16;
        boolean r1 = true;
    L17:
        r11.r(r1, OO());
        this.w.t(this.z);
        this.z.b(DO());
        if (this.mDialogLinkManager.x(this.w) == true) goto L21;
        com.yy.base.logger.m.d("FTPayRechargeDialogController", "showRechargeDialog show dialog fail!", new Object[0]);
        return;
    L21:
        com.yy.hiyo.wallet.pay.stats.a.o(EO(), this.c, this.A, p1.E(r7));
        s.a.g(this.c, this.k, true ^ p1.E(r7));
        NP(false);
        if (this.n == false) goto L24;
        int r12 = 1826;
    L25:
        QP(r12);
        u.X(this.H, 2000);
        return;
    L24:
        r12 = 1805;
        goto L25
    L16:
        r1 = false;
        goto L17
    L11:
        if (this.w != null) goto L13;
        r10 = new com.yy.hiyo.wallet.module.recharge.dialog.f(this.mContext, this, r7, this.k, r5, this.n);
        goto L9
    L5:
        r0 = "";
        goto L6
    }

    public static /* synthetic */ void bP(j r0) {
        r0.JP();
    }

    public static /* synthetic */ Unit cP(j r0, boolean r1, BalanceResponse r2) {
        return r0.KP(r1, r2);
    }

    public static /* synthetic */ Unit dP(j r0, boolean r1, BalanceResponse r2, Long r3, String r4) {
        return r0.LP(r1, r2, r3, r4);
    }

    static /* synthetic */ void eP(j r0, boolean r1) {
        r0.HP(r1);
    }

    static /* synthetic */ void fP(j r0, Message r1) {
        r0.GP(r1);
    }

    static /* synthetic */ com.yy.hiyo.wallet.module.recharge.dialog.f gP(j r0) {
        return r0.w;
    }

    static /* synthetic */ String hP(j r0) {
        return r0.EO();
    }

    static /* synthetic */ int iP(j r0) {
        return r0.c;
    }

    static /* synthetic */ String jP(j r0) {
        return r0.k;
    }

    static /* synthetic */ String kP(j r0) {
        return r0.B;
    }

    static /* synthetic */ Context lP(j r0) {
        return r0.mContext;
    }

    static /* synthetic */ String mP(j r0) {
        return r0.EO();
    }

    static /* synthetic */ int nP(j r0) {
        return r0.c;
    }

    static /* synthetic */ com.yy.hiyo.wallet.base.revenue.pay.b oP(j r0, com.yy.hiyo.wallet.base.revenue.pay.b r1) {
        r0.q = r1;
        return r1;
    }

    static /* synthetic */ Context pP(j r0) {
        return r0.mContext;
    }

    static /* synthetic */ String qP(j r0) {
        return r0.EO();
    }

    static /* synthetic */ String rP(j r0, String r1) {
        r0.r = r1;
        return r1;
    }

    static /* synthetic */ int sP(j r0) {
        return r0.c;
    }

    static /* synthetic */ CouponBean tP(j r0, CouponBean r1) {
        r0.s = r1;
        return r1;
    }

    static /* synthetic */ CouponBean uP(j r0, CouponBean r1) {
        r0.s = r1;
        return r1;
    }

    static /* synthetic */ void vP(j r0, List r1) {
        r0.VO(r1);
    }

    static /* synthetic */ void wP(j r0) {
        r0.LO();
    }

    static /* synthetic */ int xP(j r0) {
        return r0.A;
    }

    static /* synthetic */ void yP(j r0, ProductItemInfo r1, com.yy.hiyo.wallet.base.pay.bean.c r2, int r3) {
        r0.KO(r1, r2, r3);
    }

    static /* synthetic */ com.yy.hiyo.wallet.base.pay.callback.a zP(j r0) {
        return r0.x;
    }

    @Override // com.yy.hiyo.wallet.module.recharge.dialog.a
    public void D1() {
        com.yy.hiyo.wallet.pay.stats.a.f(EO(), this.c);
    }

    @Override // com.yy.hiyo.wallet.module.recharge.dialog.a
    public void Dc(int r1) {
        QP(r1);
        NP(false);
    }

    @Override // com.yy.hiyo.wallet.module.recharge.c
    protected int FO() {
        return 5;
    }

    @Override // com.yy.hiyo.wallet.module.recharge.dialog.a
    public void MN(View r3) {
        CouponBean r0 = this.s;
        if (r0 != null) goto L5;
        long r1 = 0;
    L6:
        r3.setTag(Long.valueOf(r1));
        sendMessage(com.yy.appbase.a.p, -1, -1, r3);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028699").p("function_id", "coupon_enter_click"));
        return;
    L5:
        r1 = r0.id;
        goto L6
    }

    @Override // com.yy.hiyo.wallet.module.recharge.page.e
    public void N5(ProductItemInfo r6, int r7) {
        if (r6 != null) goto L5;
        com.yy.base.logger.m.d("FTPayRechargeDialogController", "onItemClick item info is null", new Object[0]);
        return;
    L5:
        CouponBean r0 = r6.couponBean;
        if (r0 == null) goto L12;
        if (r0.isCouponVaild(this.mContext, true) == true) goto L12;
        QP(r6.mOffersCurrencyType);
        return;
    L12:
        if (AO() == false) goto L14;
        com.yy.hiyo.wallet.pay.stats.a.v(EO(), this.c, this.i, r6, this.A);
        s.a.b(this.k, r6.productId, r7, p1.E(this.B));
        WO();
        this.F = System.currentTimeMillis();
        this.G = true;
        int r8 = this.c;
        this.q = ((com.yy.hiyo.wallet.base.m) getServiceManager().U(com.yy.hiyo.wallet.base.m.class)).Vd(PayUtils.v(), getActivity(), GO(r6), new c(this, r8, r6));
    L14:
        u.Z(this.H);
    }

    public void PP() {
        if (com.yy.base.utils.network.g.N(this.mContext) == true) goto L6;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.network_error), 0);
        return;
    L6:
        ((com.yy.hiyo.wallet.base.m) getServiceManager().U(com.yy.hiyo.wallet.base.m.class)).Yo(false, new g(this));
    }

    @Override // com.yy.hiyo.wallet.module.recharge.c
    protected void RO() {
        super.RO();
        if (IP() == true) goto L6;
        RP(false);
        return;
    }

    @Override // com.yy.hiyo.wallet.module.recharge.c
    protected void SO(com.yy.hiyo.wallet.base.pay.bean.c r1) {
        super.SO(r1);
        QP(r1.h());
    }

    @Override // com.yy.hiyo.wallet.module.recharge.c
    protected void TO() {
        QP(1805);
    }

    @Override // com.yy.hiyo.wallet.module.recharge.c
    protected void UO() {
        super.UO();
        if (this.mDialogLinkManager.m() == false) goto L6;
        this.mDialogLinkManager.a();
        return;
    }

    @Override // com.yy.hiyo.wallet.module.recharge.dialog.a
    public void XC(com.yy.hiyo.wallet.module.recharge.dialog.f r4) {
        if (this.w == r4) goto L6;
        com.yy.base.logger.m.l("FTPayRechargeDialogController", "onDismiss is not same dialog", new Object[0]);
        return;
    L6:
        boolean r5 = this.l;
        if (r5 == false) goto L10;
        com.yy.base.logger.m.l("FTPayRechargeDialogController", "onDismiss isLogining: %b", new Object[]{Boolean.valueOf(r5)});
        return;
    L10:
        this.s = null;
        this.w = null;
        this.C = false;
        this.B = "";
        com.yy.hiyo.wallet.pay.stats.a.g(EO(), this.c);
        this.c = 0;
        BO();
        this.i = "";
    }

    @Override // com.yy.hiyo.wallet.module.recharge.dialog.a
    public void Z0() {
        com.yy.hiyo.wallet.pay.stats.a.e(EO(), this.c);
    }

    @Override // com.yy.hiyo.wallet.module.recharge.c
    protected void aP() {
        if (this.w != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(FP()) == false) goto L9;
        this.w.w();
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r9) {
        super.handleMessage(r9);
        int r0 = r9.what;
        if (r0 != com.yy.appbase.a.a) goto L19;
        if (com.yy.base.utils.network.g.N(this.mContext) == true) goto L8;
        ToastUtils.q(this.mContext, x0.k(R.string.check_network_and_retry), 0);
        return;
    L8:
        sendMessage(com.yy.framework.core.d.MSG_ENTER_RECHARGE);
        ((com.yy.hiyo.wallet.base.l) getServiceManager().U(com.yy.hiyo.wallet.base.l.class)).Kw(RechargeScene.RechargeScenePopWindow);
        long r2 = System.currentTimeMillis();
        if (IP() == true) goto L11;
    L13:
        this.y = r2;
        if (IP() == false) goto L16;
        HP(false);
        u.X(new b(this, r9), 500);
    L17:
        u.X(new com.yy.hiyo.wallet.module.recharge.dialog.g(this), 800);
        return;
    L16:
        GP(r9);
        goto L17
    L11:
        if (Math.abs(r2 - this.y) >= 500) goto L13;
        return;
    L19:
        if (r0 != com.yy.appbase.a.b) goto L29;
        com.yy.hiyo.wallet.base.pay.callback.a<com.yy.hiyo.wallet.base.pay.bean.c> r1 = this.x;
        if (r1 == null) goto L25;
        Object r10 = r9.obj;
        if ((r10 instanceof String) == false) goto L25;
        r1.onFailed(r0, (String) r10);
    L25:
        onFinish();
        if (r0 == 20001) goto L56;
        HP(true);
        return;
    L56:
        return;
    L29:
        if (r0 != com.yy.appbase.a.j) goto L47;
        Object r11 = r9.obj;
        if ((r11 instanceof com.yy.hiyo.wallet.base.pay.bean.a) == false) goto L44;
        com.yy.hiyo.wallet.module.recharge.dialog.f r12 = this.w;
        if (r12 != null) goto L35;
        return;
    L35:
        if (this.s == null) goto L59;
        this.s = null;
        r12.q(x0.k(R.string.short_tips_coupoin), true);
        if (this.w.i() == null) goto L60;
        Iterator<ProductItemInfo> r13 = this.w.i().iterator();
    L40:
        if (r13.hasNext() == false) goto L42;
        ProductItemInfo r3 = r13.next();
        r3.couponDiscountBean = null;
        r3.couponBean = null;
        goto L40
    L42:
        aP();
        return;
    L60:
        return;
    L59:
        return;
    L44:
        if ((r11 instanceof CouponBean) == false) goto L62;
        OP((CouponBean) r11);
        return;
    L62:
        return;
    L47:
        if (r0 != com.yy.appbase.a.e) goto L64;
        Object r14 = r9.obj;
        if ((r14 instanceof Boolean) == false) goto L65;
        com.yy.hiyo.wallet.module.recharge.dialog.f r4 = this.w;
        if (r4 == null) goto L66;
        r4.y(((Boolean) r14).booleanValue());
        return;
    L66:
        return;
    L65:
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r5) {
        super.notify(r5);
        if (com.yy.framework.core.e.e == r5.a) goto L5;
        return;
    L5:
        if (this.G == false) goto L9;
        this.G = false;
        long r0 = System.currentTimeMillis() - this.F;
        com.yy.base.logger.m.l("FTPayRechargeDialogController", "Google Pay Dialog time = " + r0, new Object[0]);
        com.yy.hiyo.wallet.pay.stats.a.j(EO(), this.c, r0);
        return;
    }

    @Override // com.yy.hiyo.wallet.module.recharge.page.e
    public void oJ(ProductItemInfo r3) {
        com.yy.hiyo.wallet.pay.stats.a.i(EO(), this.c, r3);
    }

    @Override // com.yy.hiyo.wallet.module.recharge.c
    protected void onDestroy() {
        com.yy.hiyo.wallet.base.pay.callback.a<com.yy.hiyo.wallet.base.pay.bean.c> r0 = this.x;
        if (r0 == null) goto L5;
        r0.onFailed(10006, "cancel by user");
        this.x = null;
    L5:
        super.onDestroy();
    }

    @Override // com.yy.hiyo.wallet.module.recharge.c
    protected void onFinish() {
        super.onFinish();
        this.x = null;
    }

    @Override // com.yy.hiyo.wallet.module.recharge.dialog.a
    public void qy() {
        HP(true);
        WebEnvSettings r1 = new WebEnvSettings();
        r1.url = UriProvider.n0();
        r1.disablePullRefresh = true;
        ((h0) getServiceManager().U(h0.class)).loadUrl(r1);
        if (this.c != 3) goto L6;
        com.yy.hiyo.wallet.pay.stats.a.d();
        return;
    }
}
