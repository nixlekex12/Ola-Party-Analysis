package com.yy.hiyo.wallet.module.recharge.page;

import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.wallet.base.action.ActivityAction;
import com.yy.hiyo.wallet.module.recharge.page.tab.RechargeCrystalTab;
import com.yy.hiyo.wallet.module.recharge.page.tab.RechargeDiamondTab;
import com.yy.weight.viewpager.YYViewPager;
import java.util.ArrayList;
import java.util.List;
import net.ihago.money.api.noblerebate.GetGuideInfoRsp;

/* JADX INFO: loaded from: classes9.dex */
public class h extends com.yy.hiyo.wallet.module.recharge.page.b {
    private YYViewPager i;
    private com.yy.hiyo.wallet.recharge.page.c j;
    private com.yy.hiyo.wallet.recharge.page.b k;
    private com.yy.hiyo.wallet.recharge.page.b l;
    private int m;
    private int n;
    private String o;
    private String p;
    private String q;
    private final List<com.yy.hiyo.wallet.recharge.page.tab.b> r;

    class a extends ViewPager.SimpleOnPageChangeListener {
        final /* synthetic */ h a;

        a(h r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r3) {
            int r0 = h.mc(this.a);
            h.pc(this.a, r3);
            if (r3 < h.qc(this.a).size()) goto L5;
        L7:
            h.uc(this.a, r0, r3);
            return;
        L5:
            if ((((com.yy.hiyo.wallet.recharge.page.tab.b) h.qc(this.a).get(r3)).b instanceof com.yy.hiyo.wallet.recharge.page.tab.c) == false) goto L7;
            ((com.yy.hiyo.wallet.recharge.page.tab.c) ((com.yy.hiyo.wallet.recharge.page.tab.b) h.qc(this.a).get(r3)).b).xc();
            goto L7
        }
    }

    class b implements com.yy.base.callback.a<ActivityAction> {
        final /* synthetic */ h a;

        b(h r1) {
            this.a = r1;
        }

        public void a(ActivityAction r3) {
            this.a.Fa(r3, 1805);
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(ActivityAction r1) {
            a(r1);
        }
    }

    public h(Context r1, com.yy.hiyo.wallet.module.recharge.d r2, com.yy.hiyo.wallet.base.pay.bean.e r3, int r4, String r5, String r6) {
        super(r1, r2);
        this.q = "";
        this.r = new ArrayList(3);
        this.q = r2.kg();
        this.o = r5;
        this.p = r6;
        this.n = r4;
        wc();
    }

    private void Ac() {
        if (this.n < this.r.size()) goto L6;
        this.n = 0;
    L6:
        if ((this.r.get(this.n).b instanceof com.yy.hiyo.wallet.recharge.page.tab.c) == false) goto L9;
        ((com.yy.hiyo.wallet.recharge.page.tab.c) this.r.get(this.n).b).xc();
        return;
    L9:
        R9(new b(this), 1805);
    }

    private boolean Bc() {
        return !TextUtils.isEmpty(this.o);
    }

    private void Cc(int r4, int r5) {
        KeyEvent.Callback r0 = this.j.b(r4);
        KeyEvent.Callback r1 = this.j.b(r5);
        if ((r0 instanceof com.yy.hiyo.wallet.recharge.page.tab.a) == false) goto L6;
        ((com.yy.hiyo.wallet.recharge.page.tab.a) r0).D7(false, r4);
    L6:
        if ((r1 instanceof com.yy.hiyo.wallet.recharge.page.tab.a) == false) goto L9;
        ((com.yy.hiyo.wallet.recharge.page.tab.a) r1).D7(true, r5);
        return;
    }

    private void Ec() {
        this.r.add(new com.yy.hiyo.wallet.recharge.page.tab.b(x0.k(R.string.short_tips_tittle_crystal), getCrystalRechargePage()));
    }

    private void Fc() {
        this.r.clear();
        Ic();
        if (com.yy.base.env.a.e() == true) goto L5;
        Ec();
    L5:
        boolean r1 = true;
        int r2 = 0;
        if (r.t(this.r) > 1) goto L9;
        r1 = false;
    L9:
        SlidingTabLayout r0 = getMTabStrip();
        if (r1 == false) goto L12;
        int r3 = 0;
    L13:
        r0.setVisibility(r3);
        YYTextView r4 = getMTitleTv();
        if (r1 == false) goto L16;
        r2 = 8;
    L16:
        r4.setVisibility(r2);
        Jc();
        return;
    L12:
        r3 = 4;
        goto L13
    }

    private void Ic() {
        this.r.add(new com.yy.hiyo.wallet.recharge.page.tab.b(x0.k(R.string.title_wallet_diamond), getDiamondRechargePage()));
    }

    private void Jc() {
        this.j.c(this.r);
        this.i.setAdapter(this.j);
        getMTabStrip().setViewPager(this.i);
        int r0 = this.n;
        if (r0 >= 0) goto L5;
    L7:
        Cc(-1, getMTabStrip().getCurrentTab());
        return;
    L5:
        if (r0 >= this.r.size()) goto L7;
        getMTabStrip().setCurrentTab(this.n);
        goto L7
    }

    private View getCrystalRechargePage() {
        return getCrystalRechargeView().getPage();
    }

    private View getDiamondRechargePage() {
        return getDiamondRechargeView().getPage();
    }

    static /* synthetic */ int mc(h r0) {
        return r0.m;
    }

    static /* synthetic */ int pc(h r0, int r1) {
        r0.m = r1;
        return r1;
    }

    static /* synthetic */ List qc(h r0) {
        return r0.r;
    }

    static /* synthetic */ void uc(h r0, int r1, int r2) {
        r0.Cc(r1, r2);
    }

    private void wc() {
        xc();
        jc(this.i);
        this.j = new com.yy.hiyo.wallet.recharge.page.c();
        this.i.addOnPageChangeListener(new a(this));
        Fc();
        Ac();
    }

    private void xc() {
        YYViewPager r0 = new YYViewPager(getContext());
        this.i = r0;
        r0.setClipChildren(false);
        this.i.setOverScrollMode(2);
    }

    @Override // com.yy.hiyo.wallet.module.recharge.page.b, com.yy.hiyo.wallet.recharge.page.b
    public void B9(com.yy.hiyo.wallet.module.recharge.bean.a r2, int r3) {
        if (lc(r3) == null) goto L6;
        lc(r3).B9(r2, r3);
        return;
    }

    @Override // com.yy.hiyo.wallet.module.recharge.page.b, com.yy.hiyo.wallet.recharge.page.b
    public boolean c9(int r3) {
        if (this.m < this.r.size()) goto L5;
        return false;
    L5:
        if ((this.r.get(this.m).b instanceof com.yy.hiyo.wallet.recharge.page.tab.c) == true) goto L7;
        return false;
    L7:
        if (((com.yy.hiyo.wallet.recharge.page.tab.c) this.r.get(this.m).b).wc() == false) goto L13;
        ((com.yy.hiyo.wallet.recharge.page.tab.c) this.r.get(this.m).b).c9(r3);
        return true;
    L13:
        return false;
    }

    @Nullable
    protected com.yy.hiyo.wallet.recharge.page.b getCrystalRechargeView() {
        com.yy.hiyo.wallet.recharge.page.b r0 = this.l;
        if (r0 == null) goto L6;
        return r0;
    L6:
        if (this.p.isEmpty() == true) goto L8;
        com.yy.hiyo.wallet.recharge.page.tab.c r1 = new com.yy.hiyo.wallet.recharge.page.tab.c(getContext(), this.p);
        r1.setPageId(this.q);
        com.yy.hiyo.wallet.recharge.page.b r2 = r1;
    L9:
        this.l = r2;
        return this.l;
    L8:
        r2 = new RechargeCrystalTab(getContext(), getMRechargeCallBacks(), 4);
        goto L9
    }

    @org.jetbrains.annotations.Nullable
    protected com.yy.hiyo.wallet.recharge.page.b getDiamondRechargeView() {
        com.yy.hiyo.wallet.recharge.page.b r0 = this.k;
        if (r0 == null) goto L6;
        return r0;
    L6:
        if (Bc() == false) goto L8;
        com.yy.hiyo.wallet.recharge.page.tab.c r1 = new com.yy.hiyo.wallet.recharge.page.tab.c(getContext(), this.o);
        r1.setPageId(this.q);
        com.yy.hiyo.wallet.recharge.page.b r2 = r1;
    L9:
        this.k = r2;
        return this.k;
    L8:
        r2 = new RechargeDiamondTab(getContext(), getMRechargeCallBacks(), 4);
        goto L9
    }

    @Override // com.yy.hiyo.wallet.module.recharge.page.b, com.yy.hiyo.wallet.recharge.page.b
    @javax.annotation.Nullable
    public View getTopBar() {
        return getHeaderContainer();
    }

    @Override // com.yy.hiyo.wallet.module.recharge.page.b, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.wallet.module.recharge.page.b
    @org.jetbrains.annotations.Nullable
    protected com.yy.hiyo.wallet.recharge.page.b lc(int r2) {
        if (r2 != 1826) goto L7;
        return this.l;
    L7:
        return this.k;
    }

    @Override // com.yy.hiyo.wallet.module.recharge.page.b, com.yy.hiyo.wallet.recharge.page.b
    public void oa(GetGuideInfoRsp r2, int r3) {
        if (lc(r3) == null) goto L6;
        lc(r3).oa(r2, r3);
        return;
    }

    @Override // com.yy.hiyo.wallet.module.recharge.page.b, com.yy.hiyo.wallet.recharge.page.b
    public void onDestroy() {
        com.yy.hiyo.wallet.recharge.page.b r0 = this.l;
        if (r0 == null) goto L5;
        r0.onDestroy();
    L5:
        com.yy.hiyo.wallet.recharge.page.b r1 = this.k;
        if (r1 == null) goto L9;
        r1.onDestroy();
        return;
    }
}
