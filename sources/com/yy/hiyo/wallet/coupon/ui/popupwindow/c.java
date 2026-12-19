package com.yy.hiyo.wallet.coupon.ui.popupwindow;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.ani.h;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.wallet.base.pay.bean.CouponBean;
import com.yy.hiyo.wallet.coupon.ui.tab.e;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class c extends PopupWindow {
    private Context a;
    private View b;
    private RecyclerView c;
    private View d;
    private TextView e;
    private CommonStatusLayout f;
    private e g;

    class a implements View.OnClickListener {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r4) {
            if (c.c(this.a) != null) goto L5;
            return;
        L5:
            if (c.c(this.a).t() == null) goto L10;
            v.r().d(com.yy.appbase.a.j, -1, -1, c.c(this.a).t());
            this.a.dismiss();
            return;
        }
    }

    class b implements Runnable {
        final /* synthetic */ c a;

        class a implements ValueAnimator.AnimatorUpdateListener {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator r2) {
                if (c.d(this.a.a) == null) goto L6;
                c.d(this.a.a).setAlpha(((Float) r2.getAnimatedValue()).floatValue());
                return;
            }
        }

        b(c r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            ValueAnimator r0 = h.ofFloat(new float[]{0.0f, 1.0f});
            r0.addUpdateListener(new a(this));
            r0.setDuration(100);
            com.yy.base.ani.a.c(r0, c.e(this.a), "");
            r0.start();
        }
    }

    public c(Context r1) {
        this.a = r1;
        g();
    }

    public static /* synthetic */ void a(c r0) {
        r0.j();
    }

    public static /* synthetic */ void b(c r0, View r1) {
        r0.i(r1);
    }

    static /* synthetic */ e c(c r0) {
        return r0.g;
    }

    static /* synthetic */ View d(c r0) {
        return r0.d;
    }

    static /* synthetic */ View e(c r0) {
        return r0.b;
    }

    private void g() {
        View r0 = ((LayoutInflater) this.a.getSystemService("layout_inflater")).inflate(R.layout.layout_coupon_list_pop, null);
        this.b = r0;
        setContentView(r0);
        setWidth(-1);
        setHeight(-1);
        setFocusable(true);
        setOutsideTouchable(true);
        update();
        setBackgroundDrawable(new ColorDrawable(0));
        setAnimationStyle(R.style.popWindowAnimation);
        this.c = (RecyclerView) this.b.findViewById(R.id.coupon_dialog_rv);
        this.d = this.b.findViewById(R.id.view_pop_shadow);
        this.e = (TextView) this.b.findViewById(R.id.tv_confirm);
        this.f = (CommonStatusLayout) this.b.findViewById(R.id.status_layout);
        h();
        this.d.setOnClickListener(new com.yy.hiyo.wallet.coupon.ui.popupwindow.a(this));
        setOnDismissListener(new com.yy.hiyo.wallet.coupon.ui.popupwindow.b(this));
        this.e.setOnClickListener(new a(this));
    }

    private void h() {
        this.g = new e(true);
        LinearLayoutManager r0 = new LinearLayoutManager(this.a);
        r0.setOrientation(1);
        this.c.setLayoutManager(r0);
        this.c.addItemDecoration(new com.yy.hiyo.wallet.coupon.ui.tab.b(Color.parseColor("#f3f3f3")));
        this.c.setAdapter(this.g);
    }

    private /* synthetic */ void i(View r1) {
        dismiss();
    }

    private /* synthetic */ void j() {
        this.d.setAlpha(0.0f);
    }

    private void l() {
        u.X(new b(this), 500);
    }

    public void f() {
        this.f.hideLoading();
    }

    public void k() {
        f();
        e r0 = this.g;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.v() == false) goto L9;
        this.f.showNoData(R.drawable.default_no_data, new SpannableString(x0.k(R.string.tips_available_coupons_empty)));
        return;
    }

    public void m(List<CouponBean> r2, long r3) {
        if (r2 != null) goto L4;
    L6:
        this.g.A(r2, r3);
        this.c.scrollToPosition(this.g.u());
        f();
        if (this.g.v() == false) goto L10;
        this.f.showNoData(R.drawable.default_no_data, new SpannableString(x0.k(R.string.tips_available_coupons_empty)));
        return;
    L10:
        return;
    L4:
        if (r2.isEmpty() == true) goto L6;
        r2.add(new com.yy.hiyo.wallet.base.pay.bean.a());
        goto L6
    }

    public void n(View r3) {
        this.d.setAlpha(0.0f);
        l();
        showAtLocation(r3, 49, 0, 0);
    }

    public void o() {
        this.f.showLoading();
    }
}
