package com.yy.hiyo.wallet.module.recharge;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.appbase.util.v;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.t1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.wallet.base.pay.bean.BalanceResponse;
import com.yy.hiyo.wallet.base.pay.bean.CouponBean;
import com.yy.hiyo.wallet.base.pay.bean.ProductItemInfo;
import com.yy.hiyo.wallet.base.pay.bean.SuperBeanInfo;
import com.yy.hiyo.wallet.module.recharge.page.RechargeWindow;
import com.yy.hiyo.wallet.pay.PayUtils;
import com.yy.hiyo.wallet.pay.s;
import com.yy.webservice.WebEnvSettings;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import net.ihago.money.api.appconfigcenter.ActivityBannerInfo;
import net.ihago.money.api.appconfigcenter.BannerLocation;
import net.ihago.money.api.appconfigcenter.ELinkOpenType;
import net.ihago.money.api.noblerebate.GetGuideInfoRsp;

/* JADX INFO: loaded from: classes9.dex */
public class j extends com.yy.hiyo.wallet.module.recharge.c implements com.yy.hiyo.wallet.module.recharge.d {
    long A;
    boolean B;
    Runnable C;
    private RechargeWindow w;
    private boolean x;
    private String y;
    private k z;

    class a implements Runnable {
        final /* synthetic */ j a;

        a(j r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            j.gP(this.a, 1805);
        }
    }

    class b implements com.yy.hiyo.wallet.base.pay.callback.b {
        final /* synthetic */ int a;
        final /* synthetic */ j b;

        b(j r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.b
        public void a(@Nullable String r3) {
            if (j.hP(this.b) != null) goto L5;
            return;
        L5:
            if (p1.E(r3) == true) goto L7;
            j.hP(this.b).M7(r3, this.a);
            return;
        L7:
            j.hP(this.b).M7("default", this.a);
        }
    }

    class c implements com.yy.hiyo.wallet.base.pay.callback.a<List<ProductItemInfo>> {
        final /* synthetic */ int a;
        final /* synthetic */ long b;
        final /* synthetic */ j c;

        c(j r1, int r2, long r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public /* bridge */ /* synthetic */ void b(@Nullable List<ProductItemInfo> r1) {
            d(r1);
        }

        public void d(@Nullable List<ProductItemInfo> r10) {
            m.l("FTPayRechargeController", "requestRechargeList size: %d currencyType %d", new Object[]{Integer.valueOf(r.t(r10)), Integer.valueOf(this.a)});
            if (r.f(r10) == true) goto L8;
            if (j.hP(this.c) == null) goto L12;
            j.hP(this.c).v6(this.c.ZO(r10), this.a);
            com.yy.hiyo.wallet.pay.stats.a.w(this.c.EO(), this.c.c, System.currentTimeMillis() - this.b, false, true);
            s r11 = s.a;
            j r0 = this.c;
            r11.h(r0.k, p1.E(j.iP(r0)), this.b);
            j.jP(this.c, false, 0, this.a);
            return;
        L12:
            return;
        L8:
            if (j.hP(this.c) == null) goto L10;
            j.hP(this.c).U2(this.a);
        L10:
            ToastUtils.q(j.kP(this.c), x0.k(R.string.tips_refresh_again), 0);
            com.yy.hiyo.wallet.pay.stats.a.w(this.c.EO(), this.c.c, System.currentTimeMillis() - this.b, false, false);
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public void onFailed(int r7, String r8) {
            m.l("FTPayRechargeController", "request recharge list fail, code: %s, msg: %s", new Object[]{Integer.valueOf(r7), r8});
            if (j.hP(this.c) == null) goto L5;
            j.hP(this.c).U2(this.a);
        L5:
            ToastUtils.q(j.lP(this.c), x0.k(R.string.tips_refresh_again), 0);
            com.yy.hiyo.wallet.pay.stats.a.w(this.c.EO(), this.c.c, System.currentTimeMillis() - this.b, false, false);
        }
    }

    class d implements com.yy.hiyo.wallet.base.pay.callback.a<List<CouponBean>> {
        final /* synthetic */ boolean a;
        final /* synthetic */ int b;
        final /* synthetic */ int c;
        final /* synthetic */ j d;

        class a implements Runnable {
            final /* synthetic */ d a;

            a(d r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                d r0 = this.a;
                j.jP(r0.d, true, r0.c + 1, r0.b);
            }
        }

        d(j r1, boolean r2, int r3, int r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public /* bridge */ /* synthetic */ void b(@Nullable List<CouponBean> r1) {
            d(r1);
        }

        public void d(@Nullable List<CouponBean> r5) {
            if (r.f(r5) == false) goto L8;
            if (this.a == true) goto L8;
            j.jP(this.d, true, 0, this.b);
        L8:
            if (j.hP(this.d) == null) goto L16;
            String r0 = x0.k(R.string.title_coupon);
            if (r.f(r5) == false) goto L12;
        L14:
            j.hP(this.d).uc(r0, !r.f(r5), this.b);
            return;
        L12:
            if (this.a == true) goto L14;
            this.d.s = null;
            r0 = r5.get(0).couponName;
            this.d.s = r5.get(0);
            j r2 = this.d;
            r2.VO(j.hP(r2).getProductData());
            goto L14
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public void onFailed(int r3, String r4) {
            if (this.c >= 3) goto L6;
            u.X(new a(this), this.c * 1000);
            return;
        }
    }

    class e extends com.yy.hiyo.wallet.base.pay.callback.d {
        final /* synthetic */ ProductItemInfo a;
        final /* synthetic */ j b;

        e(j r1, ProductItemInfo r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.d, com.yy.hiyo.wallet.base.pay.callback.c
        public void a(com.yy.billing.base.b r3) {
            super.a(r3);
            j r0 = this.b;
            r0.B = false;
            if (r3 == null) goto L5;
            r0.r = PayUtils.r(r3.d);
        L5:
            this.b.LO();
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.d, com.yy.hiyo.wallet.base.pay.callback.a
        public /* bridge */ /* synthetic */ void b(@Nullable com.yy.hiyo.wallet.base.pay.bean.c r1) {
            e(r1);
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.d, com.yy.hiyo.wallet.base.pay.callback.c
        public int c() {
            if (p1.E(j.iP(this.b)) == false) goto L5;
            return 1;
        L5:
            return 2;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.d
        public void e(@Nullable com.yy.hiyo.wallet.base.pay.bean.c r5) {
            this.b.B = false;
            m.l("FTPayRechargeController", "recharge onSucceed data:  %s", new Object[]{r5});
            this.b.KO(this.a, r5, 0);
            this.b.onFinish();
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.d, com.yy.hiyo.wallet.base.pay.callback.a
        public void onFailed(int r5, String r6) {
            super.onFailed(r5, r6);
            this.b.B = false;
            m.d("FTPayRechargeController", "recharge onFailed code: %d, msg: %s", new Object[]{Integer.valueOf(r5), r6});
            this.b.JO(this.a, r5, r6, 0);
            this.b.onFinish();
            j.mP(this.b, this.a.mOffersCurrencyType);
        }
    }

    class f implements com.yy.hiyo.wallet.base.pay.callback.a<SuperBeanInfo> {
        final /* synthetic */ j a;

        f(j r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public /* bridge */ /* synthetic */ void b(@Nullable SuperBeanInfo r1) {
            d(r1);
        }

        public void d(@Nullable SuperBeanInfo r4) {
            m.l("FTPayRechargeController", "requestSuperBean on success:%s", new Object[]{r4});
            ((com.yy.hiyo.wallet.base.m) this.a.getServiceManager().U(com.yy.hiyo.wallet.base.m.class)).Sf().setSuperBeanInfo(r4);
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public void onFailed(int r3, String r4) {
            m.d("FTPayRechargeController", "requestSuperBean onFailed,code:%d,msg:%s", new Object[]{Integer.valueOf(r3), r4});
        }
    }

    public j(com.yy.framework.core.m r3) {
        super(r3);
        this.A = System.currentTimeMillis();
        this.B = false;
        this.C = new a(this);
        registerMessage(com.yy.appbase.a.h);
        registerMessage(com.yy.appbase.a.i);
        z.i().p(com.yy.framework.core.e.e, this);
    }

    private void AP(final boolean r3) {
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(qP()) == false) goto L10;
        ((com.yy.hiyo.wallet.base.m) getServiceManager().U(com.yy.hiyo.wallet.base.m.class)).Sf().forceReq().a(new g(this, r3)).a(new h(this, r3));
        return;
    }

    private void BP(boolean r3, int r4, int r5) {
        if (TextUtils.isEmpty(qP()) == false) goto L5;
    L7:
        ((com.yy.hiyo.wallet.base.m) getServiceManager().U(com.yy.hiyo.wallet.base.m.class)).Yo(r3, new d(this, r3, r5, r4));
        return;
    L5:
        if (r5 != 1805) goto L7;
    }

    private void DP(int r12) {
        if (r12 != 1805) goto L8;
        if (TextUtils.isEmpty(qP()) == true) goto L8;
        return;
    L8:
        if (r12 == 1826) goto L10;
    L12:
        long r1 = System.currentTimeMillis();
        List<ProductItemInfo> r3 = ((com.yy.hiyo.wallet.base.m) getServiceManager().U(com.yy.hiyo.wallet.base.m.class)).YG(r12);
        if (r.f(r3) == false) goto L15;
    L21:
        ((com.yy.hiyo.wallet.base.m) getServiceManager().U(com.yy.hiyo.wallet.base.m.class)).sF(this.c, r12, this.k, null, new c(this, r12, r1));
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
        this.w.v6(ZO(r3), r12);
        com.yy.hiyo.wallet.pay.stats.a.w(EO(), this.c, System.currentTimeMillis() - r1, true, true);
        s.a.h(this.k, p1.E(qP()), r1);
        BP(false, 0, r12);
        goto L21
    L10:
        if (TextUtils.isEmpty(pP()) == true) goto L12;
    }

    private void EP() {
        ((com.yy.hiyo.wallet.base.m) getServiceManager().U(com.yy.hiyo.wallet.base.m.class)).Sf().setSuperBeanInfo(null);
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(qP()) == false) goto L10;
        ((com.yy.hiyo.wallet.base.m) getServiceManager().U(com.yy.hiyo.wallet.base.m.class)).de(new f(this));
        return;
    }

    public static /* synthetic */ Unit bP(j r0, boolean r1, BalanceResponse r2) {
        return r0.tP(r1, r2);
    }

    public static /* synthetic */ void cP(j r0) {
        r0.sP();
    }

    public static /* synthetic */ Unit dP(j r0, boolean r1, BalanceResponse r2, Long r3, String r4) {
        return r0.uP(r1, r2, r3, r4);
    }

    public static /* synthetic */ void eP(j r0, GetGuideInfoRsp r1) {
        r0.wP(r1);
    }

    public static /* synthetic */ void fP(j r0, com.yy.hiyo.wallet.module.recharge.bean.a r1) {
        r0.vP(r1);
    }

    static /* synthetic */ void gP(j r0, int r1) {
        r0.yP(r1);
    }

    static /* synthetic */ RechargeWindow hP(j r0) {
        return r0.w;
    }

    static /* synthetic */ String iP(j r0) {
        return r0.qP();
    }

    static /* synthetic */ void jP(j r0, boolean r1, int r2, int r3) {
        r0.BP(r1, r2, r3);
    }

    static /* synthetic */ Context kP(j r0) {
        return r0.mContext;
    }

    static /* synthetic */ Context lP(j r0) {
        return r0.mContext;
    }

    static /* synthetic */ void mP(j r0, int r1) {
        r0.DP(r1);
    }

    private String nP(String r5) {
        HashMap r0 = new HashMap(3);
        r0.put("source", "1");
        r0.put(RemoteMessageConst.FROM, "" + this.c);
        r0.put("pid", this.k);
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

    @Nullable
    private String oP() {
        ActivityBannerInfo r0 = ((com.yy.hiyo.wallet.base.e) getServiceManager().U(com.yy.hiyo.wallet.base.e.class)).nz(BannerLocation.OutsideWallet.getValue());
        if (r0 != null) goto L5;
        return "";
    L5:
        String r2 = r0.act_extra_infos.get("link_open_type");
        m.l("FTPayRechargeController", "setWalletBannerInfo openType %s", new Object[]{r2});
        if (p1.k(r2, "" + ELinkOpenType.ELinkOpenTypeReplaceRechargeURL.getValue()) == true) goto L8;
        return "";
    L8:
        return r0.link_url;
    }

    private String pP() {
        String r0 = d1.p("key_crystal_url" + com.yy.appbase.account.b.n(), "");
        if (TextUtils.isEmpty(r0) == false) goto L5;
        return r0;
    L5:
        return nP(r0);
    }

    private String qP() {
        m.l("FTPayRechargeController", "isOnlyNative = " + this.m, new Object[0]);
        if (this.m == false) goto L5;
        return "";
    L5:
        String r0 = oP();
        m.l("FTPayRechargeController", "getWeRechargeUrl ActivityBannerRechargeUrl replaceUrl %s", new Object[]{r0});
        if (r.e(r0) == true) goto L10;
        return nP(r0);
    L10:
        if (this.x == false) goto L13;
        m.l("FTPayRechargeController", "hadCacheUrl  rechargeUrl = " + this.y, new Object[0]);
        return this.y;
    L13:
        this.x = true;
        this.y = d1.p("key_recharge_url" + com.yy.appbase.account.b.n(), "");
        m.l("FTPayRechargeController", "rechargeUrl = " + this.y, new Object[0]);
        if (TextUtils.isEmpty(this.y) == true) goto L17;
        this.y = nP(this.y);
    L17:
        return this.y;
    }

    private void rP(int r3) {
        RechargeWindow r0 = this.w;
        if (r0 == null) goto L5;
        boolean r4 = r0.c9(r3);
    L6:
        if (r4 == true) goto L12;
        RechargeWindow r5 = this.w;
        if (r5 == null) goto L10;
        this.mWindowMgr.p(true, r5);
        return;
    L10:
        this.mWindowMgr.o(true);
        return;
    L12:
        return;
    L5:
        r4 = false;
        goto L6
    }

    private /* synthetic */ void sP() {
        com.yy.hiyo.wallet.module.recharge.preconnection.a.b(getEnvironment().getActivity());
    }

    private /* synthetic */ Unit tP(boolean r1, BalanceResponse r2) {
        if (r1 == false) goto L6;
        CO();
        LO();
        return null;
    L6:
        return null;
    }

    private /* synthetic */ Unit uP(boolean r1, BalanceResponse r2, Long r3, String r4) {
        m.l("FTPayRechargeController", "request balance fail", new Object[0]);
        if (r1 == false) goto L7;
        CO();
        LO();
        return null;
    L7:
        return null;
    }

    private /* synthetic */ void vP(com.yy.hiyo.wallet.module.recharge.bean.a r2) {
        RechargeWindow r0 = this.w;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setRechargeGuide(r2);
    }

    private /* synthetic */ void wP(GetGuideInfoRsp r3) {
        RechargeWindow r0 = this.w;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.oa(r3, 1805);
    }

    private void xP(String r3) {
        WebEnvSettings r0 = new WebEnvSettings();
        r0.url = r3;
        r0.disablePullRefresh = true;
        ((h0) getServiceManager().U(h0.class)).loadUrl(r0);
    }

    private void yP(int r3) {
        if (TextUtils.isEmpty(qP()) == true) goto L5;
        return;
    L5:
        ((com.yy.hiyo.wallet.base.m) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.m.class)).Y0(new b(this, r3));
    }

    private void zP() {
        u.Z(this.C);
    }

    @Override // com.yy.hiyo.wallet.module.recharge.d
    public void Ab() {
        if (this.z != null) goto L5;
        this.z = new k();
    L5:
        this.z.a(new com.yy.hiyo.wallet.module.recharge.e(this));
    }

    public void CP() {
        if (this.z != null) goto L5;
        this.z = new k();
    L5:
        this.z.b(new i(this));
    }

    @Override // com.yy.hiyo.wallet.module.recharge.d
    public void D1() {
        com.yy.hiyo.wallet.pay.stats.a.f(EO(), this.c);
    }

    @Override // com.yy.hiyo.wallet.module.recharge.d
    public void DA() {
        if (v.c("onPrivacyClick", 1000) == false) goto L5;
        com.yy.hiyo.wallet.pay.stats.a.p(EO(), this.c);
        ((h0) getServiceManager().U(h0.class)).sw(UriProvider.T1(), "");
    L5:
        zP();
    }

    @Override // com.yy.hiyo.wallet.module.recharge.c
    protected int FO() {
        return 4;
    }

    @Override // com.yy.hiyo.wallet.module.recharge.d
    public void Gk() {
        int r0 = com.yy.appbase.a.o;
        CouponBean r1 = this.s;
        if (r1 != null) goto L5;
        long r2 = 0;
    L6:
        sendMessage(r0, 1, 1, Long.valueOf(r2));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028699").p("function_id", "coupon_enter_click"));
        return;
    L5:
        r2 = r1.id;
        goto L6
    }

    @Override // com.yy.hiyo.wallet.module.recharge.d
    public void Gl() {
        if (v.c("onPlatformClick", 1000) == false) goto L5;
        com.yy.hiyo.wallet.pay.stats.a.p(EO(), this.c);
        ((h0) getServiceManager().U(h0.class)).sw(UriProvider.R1(), "");
    L5:
        zP();
    }

    @Override // com.yy.hiyo.wallet.module.recharge.d
    public void HA(int r1) {
        DP(r1);
        AP(false);
    }

    @Override // com.yy.hiyo.wallet.module.recharge.page.e
    public void N5(ProductItemInfo r6, int r7) {
        if (r6 != null) goto L6;
        m.d("FTPayRechargeController", "onItemClick item info is null", new Object[0]);
        return;
    L6:
        CouponBean r1 = r6.couponBean;
        if (r1 == null) goto L13;
        if (r1.isCouponVaild(this.mContext, true) == true) goto L13;
        DP(r6.mOffersCurrencyType);
        return;
    L13:
        if (AO() == false) goto L15;
        com.yy.hiyo.wallet.pay.stats.a.v(EO(), this.c, this.i, r6, 0);
        s.a.b(this.k, r6.productId, r7, p1.E(qP()));
        WO();
        this.A = System.currentTimeMillis();
        this.B = true;
        this.q = ((com.yy.hiyo.wallet.base.m) getServiceManager().U(com.yy.hiyo.wallet.base.m.class)).Vd(PayUtils.v(), getActivity(), GO(r6), new e(this, r6));
    L15:
        zP();
    }

    @Override // com.yy.hiyo.wallet.module.recharge.d
    public void Ql(String r4) {
        if (v.c("onRechargeRecordClick", 1000) == false) goto L6;
        com.yy.hiyo.wallet.pay.stats.a.a(EO(), this.c);
        xP(r4);
        return;
    }

    @Override // com.yy.hiyo.wallet.module.recharge.c
    protected void SO(com.yy.hiyo.wallet.base.pay.bean.c r1) {
        super.SO(r1);
        DP(r1.h());
    }

    @Override // com.yy.hiyo.wallet.module.recharge.c
    protected void TO() {
        DP(1805);
    }

    @Override // com.yy.hiyo.wallet.module.recharge.d
    public void Tk() {
        WebEnvSettings r0 = new WebEnvSettings();
        r0.url = UriProvider.M();
        ((h0) getServiceManager().U(h0.class)).loadUrl(r0);
    }

    @Override // com.yy.hiyo.wallet.module.recharge.d
    public void Wp() {
        if (v.c("onTermsOfServiceClick", 1000) == false) goto L5;
        com.yy.hiyo.wallet.pay.stats.a.p(EO(), this.c);
        ((h0) getServiceManager().U(h0.class)).sw(UriProvider.U1(), "");
    L5:
        zP();
    }

    @Override // com.yy.hiyo.wallet.module.recharge.d
    public void Z0() {
        com.yy.hiyo.wallet.pay.stats.a.e(EO(), this.c);
    }

    @Override // com.yy.hiyo.wallet.module.recharge.c
    protected void aP() {
        if (this.w != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(qP()) == false) goto L9;
        this.w.wc(1805);
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r14) {
        super.handleMessage(r14);
        int r1 = r14.what;
        String r11 = null;
        if (r1 != com.yy.appbase.a.f) goto L30;
        sendMessage(com.yy.framework.core.d.MSG_ENTER_RECHARGE);
        Bundle r2 = r14.getData();
        HO(r2);
        RechargeWindow r3 = this.w;
        if (r3 == null) goto L8;
        this.mWindowMgr.p(false, r3);
    L8:
        if (this.m == false) goto L12;
        RechargeWindow r12 = new RechargeWindow(this.mContext, this, null, 0, "", true, null);
    L10:
        this.w = r12;
        if (TextUtils.isEmpty(r11) == false) goto L25;
        Ab();
        CP();
    L25:
        this.mWindowMgr.r(this.w, true);
        DP(1805);
        if (com.yy.base.env.a.e() == true) goto L28;
        DP(1826);
    L28:
        AP(false);
        EP();
        zO();
        u.X(new com.yy.hiyo.wallet.module.recharge.f(this), 800);
        return;
    L12:
        if (this.n == false) goto L14;
        int r4 = 1;
    L17:
        Object r0 = r14.obj;
        if ((r0 instanceof com.yy.hiyo.wallet.base.pay.bean.e) == false) goto L20;
        com.yy.hiyo.wallet.base.pay.bean.e r5 = (com.yy.hiyo.wallet.base.pay.bean.e) r0;
    L21:
        String r7 = pP();
        r11 = qP();
        r12 = new RechargeWindow(this.mContext, this, r5, r4, r11, false, r7);
        goto L10
    L20:
        r5 = null;
        goto L21
    L14:
        if (r2 == null) goto L16;
        r4 = r2.getInt("tab", 0);
        goto L17
    L16:
        r4 = 0;
        goto L17
    L30:
        if (r1 != com.yy.appbase.a.g) goto L35;
        RechargeWindow r6 = this.w;
        if (r6 == null) goto L62;
        this.mWindowMgr.p(true, r6);
        return;
    L62:
        return;
    L35:
        if (r1 != com.yy.appbase.a.h) goto L38;
        AP(false);
        return;
    L38:
        if (r1 != com.yy.appbase.a.i) goto L65;
        Object r8 = r14.obj;
        if ((r8 instanceof com.yy.hiyo.wallet.base.pay.bean.a) == false) goto L53;
        RechargeWindow r9 = this.w;
        if (r9 != null) goto L44;
        return;
    L44:
        if (this.s == null) goto L67;
        this.s = null;
        r9.uc(x0.k(R.string.short_tips_coupoin), true, 1805);
        if (this.w.getProductData() == null) goto L68;
        Iterator<ProductItemInfo> r10 = this.w.getProductData().iterator();
    L49:
        if (r10.hasNext() == false) goto L51;
        ProductItemInfo r13 = r10.next();
        r13.couponDiscountBean = null;
        r13.couponBean = null;
        goto L49
    L51:
        aP();
        return;
    L68:
        return;
    L67:
        return;
    L53:
        if ((r8 instanceof CouponBean) == false) goto L70;
        CouponBean r15 = (CouponBean) r8;
        if (r15.equals(this.s) == true) goto L71;
        RechargeWindow r16 = this.w;
        if (r16 == null) goto L72;
        this.s = r15;
        r16.uc(r15.couponName + "", true, 1805);
        VO(this.w.getProductData());
        return;
    L72:
        return;
    L71:
        return;
    L70:
        return;
    }

    @Override // com.yy.hiyo.wallet.module.recharge.d
    public String kg() {
        return this.k;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r5) {
        super.notify(r5);
        if (com.yy.framework.core.e.e == r5.a) goto L5;
        return;
    L5:
        if (this.B == false) goto L9;
        this.B = false;
        long r0 = System.currentTimeMillis() - this.A;
        m.l("FTPayRechargeController", "Google Pay Dialog time = " + r0, new Object[0]);
        com.yy.hiyo.wallet.pay.stats.a.j(EO(), this.c, r0);
        return;
    }

    @Override // com.yy.hiyo.wallet.module.recharge.page.e
    public void oJ(ProductItemInfo r3) {
        com.yy.hiyo.wallet.pay.stats.a.i(EO(), this.c, r3);
    }

    @Override // com.yy.hiyo.wallet.module.recharge.d
    public void onBack() {
        rP(1);
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        rP(2);
        return true;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r3) {
        super.onWindowDetach(r3);
        if (this.w != r3) goto L5;
        com.yy.hiyo.wallet.pay.stats.a.n(EO(), this.c);
        this.w = null;
    L5:
        onDestroy();
        zP();
        this.c = 0;
        BO();
        this.i = "";
        this.x = false;
        this.y = "";
        this.s = null;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(AbstractWindow r4) {
        super.onWindowShown(r4);
        com.yy.hiyo.wallet.pay.stats.a.o(EO(), this.c, 0, p1.E(qP()));
        s.a.g(this.c, this.k, !p1.E(qP()));
        u.X(this.C, 2000);
    }

    @Override // com.yy.hiyo.wallet.module.recharge.d
    public void x3() {
        if (v.c("getRechargeHelpUrl", 1000) == false) goto L5;
        com.yy.hiyo.wallet.pay.stats.a.q(EO(), this.c);
        WebEnvSettings r0 = new WebEnvSettings();
        r0.url = UriProvider.n0();
        r0.disablePullRefresh = true;
        ((h0) getServiceManager().U(h0.class)).loadUrl(r0);
    L5:
        zP();
    }
}
