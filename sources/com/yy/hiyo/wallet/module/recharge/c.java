package com.yy.hiyo.wallet.module.recharge;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.m0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.login.base.l;
import com.yy.hiyo.login.base.m;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.base.action.ActivityActionList;
import com.yy.hiyo.wallet.base.pay.bean.CouponBean;
import com.yy.hiyo.wallet.base.pay.bean.CouponDiscountBean;
import com.yy.hiyo.wallet.base.pay.bean.ProductItemInfo;
import com.yy.hiyo.wallet.pay.PayUtils;
import com.yy.hiyo.wallet.pay.s;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.ihago.money.api.rechargepage.RechargeScene;

/* JADX INFO: loaded from: classes9.dex */
public abstract class c extends com.yy.framework.core.k {
    private com.yy.framework.core.ui.dialog.frame.h a;
    private com.yy.framework.core.ui.dialog.frame.h b;
    protected int c;

    @Deprecated
    private String d;
    private String f;
    protected int g;
    protected boolean h;
    protected String i;
    protected String j;
    protected String k;
    protected boolean l;
    protected boolean m;
    protected boolean n;
    private ActivityAction o;
    private boolean p;
    protected com.yy.hiyo.wallet.base.revenue.pay.b q;
    protected String r;
    protected CouponBean s;
    private com.yy.hiyo.wallet.base.revenue.pay.c t;
    private Runnable u;
    m v;

    class a implements com.yy.hiyo.wallet.base.revenue.pay.c {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.pay.c
        public void mM(com.yy.hiyo.wallet.base.pay.bean.c r2) {
            this.a.SO(r2);
        }
    }

    class b implements Runnable {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.vO(this.a, R.string.tips_unknown_error);
            this.a.LO();
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.module.recharge.c$c, reason: collision with other inner class name */
    class C2488c extends l {
        final /* synthetic */ c a;

        C2488c(c r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.login.base.l, com.yy.hiyo.login.base.m
        public void a() {
            this.a.RO();
        }

        @Override // com.yy.hiyo.login.base.l, com.yy.hiyo.login.base.m
        public void b() {
            this.a.UO();
        }

        @Override // com.yy.hiyo.login.base.l, com.yy.hiyo.login.base.m
        public void c(boolean r2) {
            this.a.l = r2;
        }
    }

    class d implements com.yy.hiyo.wallet.base.pay.callback.a<List<CouponDiscountBean>> {
        final /* synthetic */ List a;
        final /* synthetic */ c b;

        d(c r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public /* bridge */ /* synthetic */ void b(@Nullable List<CouponDiscountBean> r1) {
            d(r1);
        }

        public void d(@Nullable List<CouponDiscountBean> r6) {
            if (r.f(r6) == true) goto L39;
            Iterator<CouponDiscountBean> r7 = r6.iterator();
        L6:
            if (r7.hasNext() == false) goto L26;
            CouponDiscountBean r0 = r7.next();
            if (r0.couponEnabled == false) goto L16;
            if (TextUtils.isEmpty(r0.discountProductId) == false) goto L16;
            String r1 = r0.cid + " 优惠券商品id 为空";
            if (com.yy.base.utils.g.e() == true) goto L15;
            com.yy.base.logger.m.d("FTPayBaseRechargeController", r1, new Object[0]);
            goto L6
        L15:
            throw new IllegalStateException(r1);
        L16:
            Iterator r2 = this.a.iterator();
        L18:
            if (r2.hasNext() == false) goto L6;
            ProductItemInfo r3 = (ProductItemInfo) r2.next();
            if (r3.cid != r0.cid) goto L18;
            r3.couponDiscountBean = r0;
            if (r0.couponEnabled == false) goto L24;
            CouponBean r4 = this.b.s;
        L25:
            r3.couponBean = r4;
            goto L6
        L24:
            r4 = null;
            goto L25
        L26:
            this.b.aP();
            return;
        }

        @Override // com.yy.hiyo.wallet.base.pay.callback.a
        public void onFailed(int r1, String r2) {
            if (r1 != (-400)) goto L5;
            ToastUtils.l(c.wO(this.b), R.string.tips_coupon_overdue);
        L5:
            this.b.TO();
        }
    }

    public c(com.yy.framework.core.m r2) {
        super(r2);
        this.d = "";
        this.f = "";
        this.i = "";
        this.j = "";
        this.k = "";
        this.t = new a(this);
        this.u = new b(this);
        this.v = new C2488c(this);
        ((com.yy.hiyo.wallet.base.m) getServiceManager().U(com.yy.hiyo.wallet.base.m.class)).fa(this.t);
    }

    private void IO() {
        ActivityActionList r0 = ((com.yy.hiyo.wallet.base.e) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.e.class)).Ad("", null, 6);
        com.yy.base.logger.m.l("FTPayBaseRechargeController", "getActivityBannerInfoFromCache:" + r0, new Object[0]);
        if (r0 != null) goto L5;
    L7:
        this.p = false;
        this.o = null;
        return;
    L5:
        if (r.f(r0.list) == true) goto L7;
        ActivityAction r1 = r0.list.get(0);
        this.o = r1;
        r1.spliceLinkUrl(RemoteMessageConst.FROM, String.valueOf(this.c));
        this.o.title = x0.k(R.string.title_recharge_activity);
        this.p = true;
    }

    private void NO() {
        com.yy.framework.core.ui.dialog.frame.h r0 = this.b;
        if (r0 == null) goto L6;
        r0.a();
        this.b = null;
        return;
    }

    private /* synthetic */ void PO() {
        ((com.yy.hiyo.wallet.base.l) getServiceManager().U(com.yy.hiyo.wallet.base.l.class)).Kw(RechargeScene.RechargeScenePage);
    }

    private static /* synthetic */ int QO(ProductItemInfo r0, ProductItemInfo r1) {
        return r0.getLevel() - r1.getLevel();
    }

    private void YO(@StringRes int r3) {
        ToastUtils.q(com.yy.base.g.b, x0.k(r3), 0);
    }

    public static /* synthetic */ void tO(c r0) {
        r0.PO();
    }

    public static /* synthetic */ int uO(ProductItemInfo r0, ProductItemInfo r1) {
        return QO(r0, r1);
    }

    static /* synthetic */ void vO(c r0, int r1) {
        r0.YO(r1);
    }

    static /* synthetic */ Context wO(c r0) {
        return r0.mContext;
    }

    protected boolean AO() {
        if (com.yy.base.utils.network.g.N(this.mContext) == true) goto L8;
        Context r0 = this.mContext;
        int r2 = R.string.check_network_and_retry;
    L5:
        ToastUtils.q(r0, x0.k(r2), 0);
        return false;
    L8:
        if (com.yy.appbase.account.b.r() == false) goto L10;
        XO();
        r0 = this.mContext;
        r2 = R.string.short_tips_login_first;
        goto L5
    L10:
        return true;
    }

    protected void BO() {
        this.d = "";
        this.f = "";
    }

    protected void CO() {
        u.Z(this.u);
    }

    public ActivityAction DO() {
        return this.o;
    }

    protected String EO() {
        if (TextUtils.isEmpty(this.f) == true) goto L7;
        return this.f;
    L7:
        return this.d;
    }

    protected abstract int FO();

    protected com.yy.hiyo.wallet.base.pay.bean.d GO(ProductItemInfo r7) {
        com.yy.hiyo.wallet.base.pay.bean.d.b r0 = com.yy.hiyo.wallet.base.pay.bean.d.z().u(r7.getProductId()).o(r7.cid).w(1).y(r7.getSrcAmount()).x(r7.getSrcCurrencySymbol()).z(PayUtils.t(r7.mOffersCurrencyType)).q(r7.destAmount).p(r7.mOffersCurrencyType);
        CouponBean r1 = r7.couponBean;
        if (r1 != null) goto L5;
        long r2 = 0;
    L6:
        com.yy.hiyo.wallet.base.pay.bean.d r8 = r0.A(r2).v(r7.productType).t(this.k).r(r7.isCurrencyCodeEnable()).n();
        r8.A(this.c);
        if (TextUtils.isEmpty(this.d) == true) goto L10;
        r8.a("gameId", this.d);
    L10:
        if (TextUtils.isEmpty(this.j) == true) goto L12;
        r8.a("clientActId", this.j);
    L12:
        r8.c(this.c, this.g, this.h, EO(), this.i);
        xO(r8.h());
        return r8;
    L5:
        r2 = r1.id;
        goto L6
    }

    protected void HO(Bundle r5) {
        if (r5 == null) goto L17;
        this.c = r5.getInt("fromType", 0);
        this.d = r5.getString("gid", "");
        this.f = r5.getString("gameId", "");
        this.g = r5.getInt("plugin_type");
        this.h = r5.getBoolean("is_on_seat");
        this.i = r5.getString("roomId", "");
        this.m = r5.getBoolean("onlyNativeRecharge", false);
        this.n = r5.getBoolean("crystal_tab", false);
        if (com.yy.base.env.a.e() == false) goto L6;
        this.n = false;
    L6:
        this.j = r5.getString("actId", "");
        int r0 = r5.getInt("recharge_dialog_act_type", 0);
        String r2 = r5.getString("pageId", "");
        this.k = r2;
        if (p1.E(r2) == false) goto L10;
        this.k = s.a.e();
    L10:
        if (r0 != 1) goto L12;
        IO();
        return;
    L12:
        if (r0 == 2) goto L14;
        this.o = null;
        this.p = false;
        return;
    L14:
        this.o = (ActivityAction) r5.getSerializable("activity_action");
        this.p = r5.getBoolean("is_select_activity");
        return;
    }

    protected void JO(ProductItemInfo r8, int r9, String r10, int r11) {
        com.yy.hiyo.wallet.pay.stats.a.x(EO(), this.c, this.i, r8, r9, r11, "");
        LO();
    }

    protected void KO(ProductItemInfo r8, com.yy.hiyo.wallet.base.pay.bean.c r9, int r10) {
        String r0 = EO();
        int r1 = this.c;
        String r2 = this.i;
        if (r9 == null) goto L5;
        String r11 = r9.e();
    L6:
        com.yy.hiyo.wallet.pay.stats.a.x(r0, r1, r2, r8, 1, r10, r11);
        return;
    L5:
        r11 = "";
        goto L6
    }

    protected void LO() {
        com.yy.framework.core.ui.dialog.frame.h r0 = this.a;
        if (r0 == null) goto L6;
        r0.a();
        this.a = null;
        return;
    }

    protected void MO() {
        sendMessage(com.yy.framework.core.d.MSG_HIDE_LOGIN_GUIDE_DIALOG);
    }

    public boolean OO() {
        return this.p;
    }

    @CallSuper
    protected void RO() {
        this.l = false;
    }

    protected void SO(com.yy.hiyo.wallet.base.pay.bean.c r3) {
        u.r(new com.yy.hiyo.wallet.module.recharge.a(this), CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
    }

    protected abstract void TO();

    protected void UO() {
    }

    protected void VO(List<ProductItemInfo> r6) {
        CouponBean r0 = this.s;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.id == 0) goto L20;
        if (r6 != null) goto L9;
        return;
    L9:
        if (r6.isEmpty() == true) goto L21;
        ArrayList r1 = new ArrayList();
        Iterator<ProductItemInfo> r2 = r6.iterator();
    L13:
        if (r2.hasNext() == false) goto L15;
        r1.add(Integer.valueOf(r2.next().cid));
        goto L13
    L15:
        ((com.yy.hiyo.wallet.base.m) getServiceManager().U(com.yy.hiyo.wallet.base.m.class)).ac(this.s.id, r1, new d(this, r6));
        return;
    L21:
        return;
    }

    protected void WO() {
        if (this.a != null) goto L5;
        this.a = new com.yy.framework.core.ui.dialog.frame.h(this.mContext);
    L5:
        m0 r0 = new m0();
        r0.h(false);
        this.a.x(r0);
    }

    protected void XO() {
        Bundle r0 = new Bundle();
        r0.putInt("type_from_key", FO());
        r0.putString("gid", this.d);
        com.yy.hiyo.login.base.utils.a.g(r0, this.v);
    }

    protected List<ProductItemInfo> ZO(List<ProductItemInfo> r2) {
        Collections.sort(r2, new com.yy.hiyo.wallet.module.recharge.b());
        return r2;
    }

    protected abstract void aP();

    protected void onDestroy() {
        yO();
        LO();
        MO();
        NO();
        this.l = false;
    }

    protected void onFinish() {
        this.q = null;
    }

    protected Map<String, Object> xO(Map<String, Object> r3) {
        if (r3 != null) goto L4;
        r3 = new HashMap();
    L4:
        r3.put("native", 1);
        return r3;
    }

    protected void yO() {
        com.yy.hiyo.wallet.base.revenue.pay.b r0 = this.q;
        if (r0 == null) goto L6;
        r0.c();
        this.q = null;
        return;
    }

    protected void zO() {
        ((com.yy.hiyo.wallet.base.m) getServiceManager().U(com.yy.hiyo.wallet.base.m.class)).NE();
    }
}
