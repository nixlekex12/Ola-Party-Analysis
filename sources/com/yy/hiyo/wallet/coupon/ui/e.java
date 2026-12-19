package com.yy.hiyo.wallet.coupon.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.x0;
import com.yy.hiyo.wallet.base.pay.bean.CouponBean;
import com.yy.weight.viewpager.YYViewPager;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class e extends YYFrameLayout {
    private Context a;
    private YYImageView b;
    private YYViewPager c;
    private SlidingTabLayout d;
    private g f;
    private com.yy.hiyo.wallet.coupon.ui.tab.g g;
    private com.yy.hiyo.wallet.coupon.ui.tab.g h;
    private boolean i;

    class a implements ViewPager.OnPageChangeListener {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r2) {
            if (r2 == 0) goto L4;
            return;
        L4:
            if (e.lc(this.a).getCurrentItem() == 1) goto L6;
            return;
        L6:
            if (e.mc(this.a) == false) goto L8;
            return;
        L8:
            if (e.pc(this.a) == null) goto L14;
            e.pc(this.a).JJ(true);
            return;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r1) {
        }
    }

    public e(Context r1, g r2) {
        super(r1);
        this.f = r2;
        qc();
    }

    private /* synthetic */ void Ac(View r2) {
        g r3 = this.f;
        if (r3 == null) goto L6;
        r3.JJ(false);
        return;
    }

    private /* synthetic */ void Bc(View r2) {
        g r3 = this.f;
        if (r3 == null) goto L6;
        r3.JJ(true);
        return;
    }

    public static /* synthetic */ void gc(e r0, View r1) {
        r0.xc(r1);
    }

    public static /* synthetic */ void hc(e r0, View r1) {
        r0.Ac(r1);
    }

    public static /* synthetic */ void jc(e r0, View r1) {
        r0.Bc(r1);
    }

    static /* synthetic */ YYViewPager lc(e r0) {
        return r0.c;
    }

    static /* synthetic */ boolean mc(e r0) {
        return r0.i;
    }

    static /* synthetic */ g pc(e r0) {
        return r0.f;
    }

    private void qc() {
        Context r0 = getContext();
        this.a = r0;
        LayoutInflater.from(r0).inflate(R.layout.layout_coupon_list_page, this);
        this.b = (YYImageView) findViewById(R.id.coupon_back);
        this.c = (YYViewPager) findViewById(R.id.coupon_pager);
        this.d = (SlidingTabLayout) findViewById(R.id.coupon_tab);
        wc();
        this.b.setOnClickListener(new b(this));
    }

    private void wc() {
        f r0 = new f();
        ArrayList r1 = new ArrayList();
        this.g = new com.yy.hiyo.wallet.coupon.ui.tab.g(this.a, true, this.f);
        this.h = new com.yy.hiyo.wallet.coupon.ui.tab.g(this.a, false, this.f);
        r1.add(new com.yy.hiyo.wallet.coupon.bean.a(x0.k(R.string.tips_available), this.g));
        r1.add(new com.yy.hiyo.wallet.coupon.bean.a(x0.k(R.string.tips_used), this.h));
        r0.b(r1);
        this.c.setOffscreenPageLimit(1);
        this.c.setAdapter(r0);
        this.d.setViewPager(this.c);
        this.c.addOnPageChangeListener(new a(this));
        this.g.getStatusLayout().setOnStatusClickListener(new c(this));
        this.h.getStatusLayout().setOnStatusClickListener(new d(this));
    }

    private /* synthetic */ void xc(View r1) {
        g r2 = this.f;
        if (r2 == null) goto L6;
        r2.d();
        return;
    }

    public void Cc(boolean r1) {
        uc(r1);
        if (r1 == false) goto L5;
        com.yy.hiyo.wallet.coupon.ui.tab.g r2 = this.h;
    L6:
        r2.getStatusLayout().showError();
        return;
    L5:
        r2 = this.g;
        goto L6
    }

    public void Ec(List<CouponBean> r1, boolean r2, long r3) {
        if (r2 == false) goto L4;
        this.h.mc(r1, r3);
        this.i = true;
        return;
    L4:
        if (r1 != null) goto L6;
    L8:
        this.g.mc(r1, r3);
        return;
    L6:
        if (r1.isEmpty() == true) goto L8;
        r1.add(new com.yy.hiyo.wallet.base.pay.bean.a());
        goto L8
    }

    public void Fc(boolean r1) {
        if (r1 == true) goto L4;
        com.yy.hiyo.wallet.coupon.ui.tab.g r2 = this.g;
    L5:
        r2.getStatusLayout().showLoading();
        return;
    L4:
        r2 = this.h;
        goto L5
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void uc(boolean r1) {
        if (r1 == true) goto L4;
        com.yy.hiyo.wallet.coupon.ui.tab.g r2 = this.g;
    L5:
        r2.getStatusLayout().hideLoading();
        return;
    L4:
        r2 = this.h;
        goto L5
    }
}
