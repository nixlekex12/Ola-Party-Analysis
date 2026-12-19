package com.yy.hiyo.wallet.module.recharge.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.u;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.y9;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.base.pay.bean.ProductItemInfo;
import com.yy.hiyo.wallet.recharge.ThirdWebViewTab;
import com.yy.weight.viewpager.YYViewPager;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class f implements com.yy.framework.core.ui.dialog.frame.f {
    private com.yy.hiyo.wallet.module.recharge.dialog.a a;
    private m b;
    private SlidingTabLayout c;
    private YYViewPager d;
    private com.yy.hiyo.wallet.recharge.page.c f;
    private int g;
    private Context h;
    private ActivityWebViewTab i;
    private final List<com.yy.hiyo.wallet.recharge.page.tab.b> j;
    private k k;
    private u<ActivityAction> l;
    private boolean m;
    private boolean n;
    private View o;
    private YYTextView p;
    private String q;
    private String r;
    private ThirdWebViewTab s;
    private String t;
    private boolean u;

    class a extends ViewPager.SimpleOnPageChangeListener {
        final /* synthetic */ f a;

        a(f r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r2) {
            f.d(this.a, r2);
        }
    }

    class b implements com.yy.weight.tablayout.e {
        final /* synthetic */ f a;

        b(f r1) {
            this.a = r1;
        }

        @Override // com.yy.weight.tablayout.e
        public void H7(int r1) {
        }

        @Override // com.yy.weight.tablayout.e
        public /* synthetic */ boolean M0(int r1) {
            return com.yy.weight.tablayout.d.a(this, r1);
        }

        @Override // com.yy.weight.tablayout.e
        public void o4(int r4) {
            if (r4 != 1) goto L10;
            com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("60129186").p("function_id", "room_charge_popup_integral_tab_click");
            if (f.e(this.a).p(r4) == false) goto L7;
            String r5 = "1";
        L8:
            com.yy.yylite.commonbase.hiido.i.O(r0.p("red_dot_status", r5));
            return;
        L7:
            r5 = "0";
            goto L8
        }
    }

    public f(Context r3, com.yy.hiyo.wallet.module.recharge.dialog.a r4, String r5, String r6, String r7, boolean r8) {
        this.j = new ArrayList(2);
        this.n = false;
        this.h = r3;
        this.u = r8;
        this.q = r5;
        this.r = r7;
        this.t = r6;
        this.a = r4;
    }

    public static /* synthetic */ void a(f r0, ActivityAction r1) {
        r0.m(r1);
    }

    public static /* synthetic */ void b(Dialog r0, View r1) {
        l(r0, r1);
    }

    public static /* synthetic */ void c(f r0, DialogInterface r1) {
        r0.k(r1);
    }

    static /* synthetic */ int d(f r0, int r1) {
        r0.g = r1;
        return r1;
    }

    static /* synthetic */ SlidingTabLayout e(f r0) {
        return r0.c;
    }

    private Boolean f() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.RECHARGE_TIPS_SWITCH);
        if ((r0 instanceof y9) == false) goto L7;
        return Boolean.valueOf(((y9) r0).a(com.yy.appbase.account.b.v()));
    L7:
        return Boolean.FALSE;
    }

    private View g() {
        ThirdWebViewTab r0 = this.s;
        if (r0 == null) goto L5;
        return r0;
    L5:
        ThirdWebViewTab r1 = new ThirdWebViewTab(this.h);
        this.s = r1;
        r1.lc("", this.r);
        this.s.setPageId(this.t);
        return this.s;
    }

    private View h() {
        ThirdWebViewTab r0 = this.s;
        if (r0 == null) goto L5;
        return r0;
    L5:
        ThirdWebViewTab r1 = new ThirdWebViewTab(this.h);
        this.s = r1;
        r1.lc("", this.q);
        this.s.setPageId(this.t);
        return this.s;
    }

    private boolean j() {
        if (TextUtils.isEmpty(this.q) == true) goto L5;
    L8:
        return true;
    L5:
        if (TextUtils.isEmpty(this.r) == false) goto L8;
        return false;
    }

    private /* synthetic */ void k(DialogInterface r1) {
        com.yy.hiyo.wallet.module.recharge.dialog.a r2 = this.a;
        if (r2 == null) goto L5;
        r2.XC(this);
    L5:
        p();
    }

    private static /* synthetic */ void l(Dialog r0, View r1) {
        r0.dismiss();
    }

    private /* synthetic */ void m(ActivityAction r3) {
        if (this.i == null) goto L5;
    L7:
        if (r3 == null) goto L12;
        ActivityWebViewTab r0 = this.i;
        if (r0 == null) goto L13;
        r0.lc(r3.title, r3.linkUrl);
        return;
    L13:
        return;
    L12:
        return;
    L5:
        if (this.m == false) goto L7;
        v();
        goto L7
    }

    private void o() {
        if (this.l != null) goto L6;
        this.l = new e(this);
        this.k.a().k(this.l);
        return;
    }

    private void p() {
        k r0 = this.k;
        if (r0 != null) goto L5;
    L7:
        com.yy.hiyo.wallet.module.recharge.page.g.a.b();
        ActivityWebViewTab r1 = this.i;
        if (r1 == null) goto L10;
        r1.destroy();
    L10:
        ThirdWebViewTab r2 = this.s;
        if (r2 == null) goto L13;
        r2.destroy();
    L13:
        m r3 = this.b;
        if (r3 == null) goto L17;
        r3.destroy();
        return;
    L17:
        return;
    L5:
        if (this.l == null) goto L7;
        r0.a().o(this.l);
        goto L7
    }

    private void s() {
        YYTextView r0 = this.p;
        if (f().booleanValue() == false) goto L5;
        int r1 = 0;
    L6:
        r0.setVisibility(r1);
        return;
    L5:
        r1 = 8;
        goto L6
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public int getId() {
        return com.yy.framework.core.ui.dialog.frame.g.E;
    }

    public List<ProductItemInfo> i() {
        if (this.b != null) goto L5;
        return null;
    L5:
        if (j() == false) goto L7;
        return null;
    L7:
        return this.b.getProductData();
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(final Dialog r5) {
        ViewGroup.LayoutParams r0 = new ViewGroup.LayoutParams(w0.j(this.h), w0.g(this.h));
        View r1 = LayoutInflater.from(this.h).inflate(R.layout.layout_recharge_dialog, null);
        Window r2 = r5.getWindow();
        if (r2 == null) goto L5;
        r2.clearFlags(131072);
        r2.setSoftInputMode(4);
    L5:
        r5.setContentView(r1, r0);
        r5.setOnDismissListener(new c(this));
        View r3 = r5.findViewById(R.id.recharge_dialog_container);
        this.o = r3;
        r3.setClipToOutline(true);
        this.c = (SlidingTabLayout) r5.findViewById(R.id.wallet_tab);
        this.d = (YYViewPager) r5.findViewById(R.id.wallet_pager);
        this.p = (YYTextView) r5.findViewById(R.id.tvTips);
        r5.findViewById(R.id.close_icon).setOnClickListener(new d(r5));
        r5.setCancelable(true);
        r5.setCanceledOnTouchOutside(false);
        com.yy.hiyo.wallet.recharge.page.c r4 = new com.yy.hiyo.wallet.recharge.page.c();
        this.f = r4;
        this.d.setAdapter(r4);
        this.c.setViewPager(this.d);
        if (a1.h() != 2) goto L12;
        int r6 = w0.j(r5.getContext());
        int r7 = com.yy.appbase.f.F;
        if (r6 > r7) goto L10;
        int r8 = r6 - com.yy.appbase.f.a;
    L11:
        this.o.getLayoutParams().height = r8;
        this.o.getLayoutParams().width = r7;
        goto L12
    L10:
        r8 = r7;
    L12:
        this.d.addOnPageChangeListener(new a(this));
        this.c.setOnTabSelectListener(new b(this));
        v();
        s();
    }

    public void n() {
        if (this.b != null) goto L5;
        return;
    L5:
        if (j() == true) goto L10;
        this.b.uc();
        return;
    }

    public void q(String r2, boolean r3) {
        if (this.b != null) goto L5;
        return;
    L5:
        if (j() == true) goto L9;
        this.b.wc(r2, r3);
        return;
    }

    public void r(boolean r1, boolean r2) {
        this.m = r1;
        this.n = r2;
    }

    public void t(k r1) {
        this.k = r1;
    }

    public void u(String r2) {
        if (this.b != null) goto L5;
        return;
    L5:
        if (j() == true) goto L9;
        this.b.setProductId(r2);
        return;
    }

    public void v() {
        com.yy.base.logger.m.l("RechargeDialog", "showBeanItemView hasActivity %b, isSelectActivity %b", new Object[]{Boolean.valueOf(this.m), Boolean.valueOf(this.n)});
        this.j.clear();
        if (this.u == false) goto L12;
        if (TextUtils.isEmpty(this.r) == true) goto L8;
        List<com.yy.hiyo.wallet.recharge.page.tab.b> r0 = this.j;
        com.yy.hiyo.wallet.recharge.page.tab.b r4 = new com.yy.hiyo.wallet.recharge.page.tab.b(x0.k(R.string.short_tips_tittle_crystal), g());
    L14:
        r0.add(r4);
        if (this.m == false) goto L29;
        k r1 = this.k;
        if (r1 != null) goto L24;
    L28:
        o();
        goto L29
    L24:
        if (r1.a() == null) goto L28;
        ActivityAction r2 = this.k.a().f();
        if (r2 == null) goto L28;
        ActivityWebViewTab r3 = new ActivityWebViewTab(this.h);
        this.i = r3;
        this.j.add(new com.yy.hiyo.wallet.recharge.page.tab.b(r2.title, r3));
    L29:
        this.f.c(this.j);
        if (this.j.size() != 1) goto L32;
        this.c.setIndicatorHeight(0.0f);
        this.c.setTextSelectColor(-16777216);
        this.c.setTextSize(w0.n(20.0f));
    L32:
        this.c.r();
        if (this.m == true) goto L35;
    L39:
        this.d.setCurrentItem(0);
        return;
    L35:
        if (this.n == false) goto L39;
        if (this.j.size() <= 1) goto L39;
        this.d.setCurrentItem(1);
        return;
    L8:
        if (this.b != null) goto L10;
        this.b = new com.yy.hiyo.wallet.module.recharge.dialog.b(this.h, this.a);
    L10:
        r0 = this.j;
        r4 = new com.yy.hiyo.wallet.recharge.page.tab.b(x0.k(R.string.short_tips_tittle_crystal), this.b);
        goto L14
    L12:
        if (TextUtils.isEmpty(this.q) == true) goto L16;
        r0 = this.j;
        r4 = new com.yy.hiyo.wallet.recharge.page.tab.b(x0.k(R.string.short_title_buy_diamond), h());
        goto L14
    L16:
        if (this.b != null) goto L18;
        this.b = new n(this.h, this.a);
    L18:
        r0 = this.j;
        r4 = new com.yy.hiyo.wallet.recharge.page.tab.b(x0.k(R.string.short_title_buy_diamond), this.b);
        goto L14
    }

    public void w() {
        if (this.b != null) goto L5;
        return;
    L5:
        if (j() == true) goto L9;
        this.b.Ac();
        return;
    }

    public void x(List<ProductItemInfo> r2) {
        if (this.b != null) goto L5;
        return;
    L5:
        if (j() == true) goto L10;
        this.b.Bc(r2);
        return;
    }

    public void y(boolean r3) {
        if (this.j.size() > 1) goto L5;
        return;
    L5:
        if (r3 == false) goto L7;
        this.c.A(1);
        return;
    L7:
        this.c.o(1);
    }
}
