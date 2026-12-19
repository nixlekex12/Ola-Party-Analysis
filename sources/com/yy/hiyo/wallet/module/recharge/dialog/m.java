package com.yy.hiyo.wallet.module.recharge.dialog;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.a1;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.wallet.base.pay.bean.ProductItemInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class m extends YYFrameLayout {
    private YYTextView a;
    private RecyclerView b;
    private com.yy.hiyo.wallet.module.recharge.page.f c;
    private CommonStatusLayout d;
    private com.yy.hiyo.wallet.module.recharge.dialog.a f;
    private List<ProductItemInfo> g;
    private YYTextView h;
    YYTextView i;
    YYImageView j;
    private Context k;
    private View l;
    private TextView m;
    private int n;
    private View o;
    private Runnable p;

    class a implements Runnable {
        final /* synthetic */ m a;

        a(m r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (m.hc(this.a) == null) goto L6;
            m.jc(this.a).setVisibility(0);
            return;
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ m a;

        b(m r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            if (m.lc(this.a) == null) goto L6;
            m.lc(this.a).qy();
            return;
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ m a;

        c(m r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (m.lc(this.a) == null) goto L6;
            m.lc(this.a).MN(this.a);
            return;
        }
    }

    public m(Context r2, com.yy.hiyo.wallet.module.recharge.dialog.a r3, int r4) {
        super(r2);
        this.g = new ArrayList();
        this.n = 0;
        this.p = new a(this);
        this.k = r2;
        this.f = r3;
        this.n = r4;
        mc();
    }

    public static /* synthetic */ void gc(m r0, View r1) {
        r0.qc(r1);
    }

    static /* synthetic */ CommonStatusLayout hc(m r0) {
        return r0.d;
    }

    private void hideAllStatus() {
        CommonStatusLayout r0 = this.d;
        if (r0 == null) goto L5;
        r0.hideAllStatus();
    L5:
        YYTextView r1 = this.h;
        if (r1 == null) goto L9;
        r1.setVisibility(8);
        return;
    }

    static /* synthetic */ YYTextView jc(m r0) {
        return r0.h;
    }

    static /* synthetic */ com.yy.hiyo.wallet.module.recharge.dialog.a lc(m r0) {
        return r0.f;
    }

    private int pc(boolean r1) {
        if (r1 == false) goto L4;
        return 8;
    L4:
        return 6;
    }

    private /* synthetic */ void qc(View r2) {
        this.f.Dc(this.n);
        hideAllStatus();
        showLoading();
    }

    private void showError() {
        CommonStatusLayout r0 = this.d;
        if (r0 == null) goto L5;
        r0.hideAllStatus();
    L5:
        YYTextView r1 = this.h;
        if (r1 == null) goto L8;
        r1.setVisibility(0);
    L8:
        YYTextView r2 = this.h;
        if (r2 == null) goto L11;
        r2.setText(x0.k(R.string.tips_error_status_touch));
    L11:
        com.yy.hiyo.wallet.module.recharge.dialog.a r3 = this.f;
        if (r3 == null) goto L15;
        r3.Z0();
        return;
    }

    private void showLoading() {
        if (this.d == null) goto L6;
        this.h.setVisibility(8);
        this.d.showLoading();
        u.Z(this.p);
        u.X(this.p, 10000);
        return;
    }

    private void showNetworkError() {
        CommonStatusLayout r0 = this.d;
        if (r0 == null) goto L5;
        r0.hideAllStatus();
    L5:
        YYTextView r1 = this.h;
        if (r1 == null) goto L8;
        r1.setVisibility(0);
    L8:
        YYTextView r2 = this.h;
        if (r2 == null) goto L11;
        r2.setText(x0.k(R.string.check_network_and_retry));
    L11:
        com.yy.hiyo.wallet.module.recharge.dialog.a r3 = this.f;
        if (r3 == null) goto L15;
        r3.D1();
        return;
    }

    private void xc() {
        ConstraintLayout.LayoutParams r0 = (ConstraintLayout.LayoutParams) this.l.getLayoutParams();
        r0.i = -1;
        r0.q = -1;
        r0.h = R.id.ll_diamond_container;
        r0.s = R.id.ll_diamond_container;
        this.l.setLayoutParams(r0);
    }

    public void Ac() {
        com.yy.hiyo.wallet.module.recharge.page.f r0 = this.c;
        if (r0 == null) goto L6;
        r0.notifyDataSetChanged();
        return;
    }

    public void Bc(List<ProductItemInfo> r2) {
        if (r.f(r2) == true) goto L7;
        hideAllStatus();
        u.Z(this.p);
        com.yy.hiyo.wallet.module.recharge.page.f r0 = this.c;
        if (r0 == null) goto L9;
        r0.setData(r2);
        return;
    L9:
        return;
    L7:
        uc();
    }

    public void destroy() {
    }

    public List<ProductItemInfo> getProductData() {
        com.yy.hiyo.wallet.module.recharge.page.f r0 = this.c;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.s();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void mc() {
        View r0 = View.inflate(this.k, R.layout.layout_recharge_dialog_tab, this);
        this.d = (CommonStatusLayout) r0.findViewById(R.id.status_layout);
        this.j = (YYImageView) r0.findViewById(R.id.icon_diamond);
        this.a = (YYTextView) r0.findViewById(R.id.feedback_faq);
        this.h = (YYTextView) r0.findViewById(R.id.text_status);
        this.i = (YYTextView) r0.findViewById(R.id.balance_tv);
        this.l = r0.findViewById(R.id.recharge_dialog_coupon);
        this.o = r0.findViewById(R.id.ll_container);
        this.m = (TextView) r0.findViewById(R.id.tv_coupon_name);
        this.b = (RecyclerView) r0.findViewById(R.id.recharge_list);
        if (a1.h() != 2) goto L5;
        boolean r1 = true;
    L6:
        int r2 = pc(r1);
        this.b.setLayoutManager(new LinearLayoutManager(this.k));
        com.yy.hiyo.wallet.module.recharge.page.f r3 = new com.yy.hiyo.wallet.module.recharge.page.f(this.f, this.n);
        this.c = r3;
        r3.w(r2);
        if (r2 != 8) goto L10;
        this.b.setPadding(0, 0, 0, 0);
        this.b.setBackgroundColor(x0.b(R.color.white));
        xc();
    L12:
        this.b.setAdapter(this.c);
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L15;
        showNetworkError();
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.check_network_and_retry), 0);
    L16:
        this.h.setOnClickListener(new l(this));
        this.a.setOnClickListener(new b(this));
        this.l.setOnClickListener(new c(this));
        return;
    L15:
        this.f.Dc(this.n);
        showLoading();
        goto L16
    L10:
        if (r2 != 6) goto L12;
        xc();
        this.b.setPadding(0, 0, 0, 0);
        this.b.setBackgroundColor(x0.b(R.color.white));
        goto L12
    L5:
        r1 = false;
        goto L6
    }

    public void setProductId(String r2) {
        com.yy.hiyo.wallet.module.recharge.page.f r0 = this.c;
        if (r0 == null) goto L6;
        r0.x(r2);
        return;
    }

    public void uc() {
        com.yy.hiyo.wallet.module.recharge.page.f r0 = this.c;
        if (r0 != null) goto L5;
    L8:
        u.Z(this.p);
        return;
    L5:
        if (r0.getItemCount() > 0) goto L7;
        showError();
        goto L8
    L7:
        hideAllStatus();
        goto L8
    }

    public void wc(String r2, boolean r3) {
        View r0 = this.l;
        if (r3 == false) goto L5;
        int r4 = 0;
    L6:
        r0.setVisibility(r4);
        this.m.setText(r2);
        return;
    L5:
        r4 = 8;
        goto L6
    }
}
