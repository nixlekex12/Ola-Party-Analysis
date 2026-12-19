package com.yy.hiyo.wallet.coupon.ui.tab;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.view.LayoutInflater;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.wallet.base.pay.bean.CouponBean;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class g extends YYFrameLayout {
    private Context a;
    private CommonStatusLayout b;
    private RecyclerView c;
    private e d;
    private boolean f;
    private com.yy.hiyo.wallet.coupon.ui.g g;

    public g(Context r1, boolean r2, com.yy.hiyo.wallet.coupon.ui.g r3) {
        super(r1);
        this.f = r2;
        this.g = r3;
        hc();
    }

    public static /* synthetic */ void gc(g r0, CouponBean r1) {
        r0.lc(r1);
    }

    private void hc() {
        Context r0 = getContext();
        this.a = r0;
        LayoutInflater.from(r0).inflate(R.layout.layout_coupon_tab_page, this);
        this.b = (CommonStatusLayout) findViewById(R.id.status_layout);
        this.c = (RecyclerView) findViewById(R.id.coupon_rv);
        jc();
    }

    private void jc() {
        this.d = new e(this.f);
        LinearLayoutManager r0 = new LinearLayoutManager(this.a);
        r0.setOrientation(1);
        this.c.setLayoutManager(r0);
        this.c.addItemDecoration(new b(Color.parseColor("#f3f3f3")));
        this.c.setAdapter(this.d);
        this.d.B(new f(this));
    }

    private /* synthetic */ void lc(CouponBean r3) {
        v.r().e(com.yy.appbase.a.i, r3);
        com.yy.hiyo.wallet.coupon.ui.g r4 = this.g;
        if (r4 == null) goto L6;
        r4.d();
        return;
    }

    public CommonStatusLayout getStatusLayout() {
        return this.b;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void mc(List<CouponBean> r2, long r3) {
        this.d.A(r2, r3);
        this.c.scrollToPosition(this.d.u());
        this.b.hideLoading();
        if (this.d.v() == false) goto L10;
        CommonStatusLayout r4 = this.b;
        if (this.f == false) goto L7;
        int r0 = R.string.tips_available_coupons_empty;
    L8:
        r4.showNoData(R.drawable.default_no_data, new SpannableString(x0.k(r0)));
        return;
    L7:
        r0 = R.string.tips_used_coupons_empty;
        goto L8
    }
}
