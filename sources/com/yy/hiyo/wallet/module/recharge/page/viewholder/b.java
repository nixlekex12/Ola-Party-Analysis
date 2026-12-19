package com.yy.hiyo.wallet.module.recharge.page.viewholder;

import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.s0;
import com.yy.base.utils.w0;
import com.yy.hiyo.wallet.base.pay.bean.CouponDiscountBean;
import com.yy.hiyo.wallet.base.pay.bean.ProductItemInfo;
import com.yy.hiyo.wallet.module.recharge.page.e;
import com.yy.hiyo.wallet.module.recharge.page.g;
import java.util.Currency;
import java.util.Locale;

/* JADX INFO: loaded from: classes9.dex */
public abstract class b extends RecyclerView.a0 {
    protected YYTextView b;
    protected RecycleImageView c;
    protected YYTextView d;
    private TextView f;
    private View g;
    private e h;
    public View i;
    private ProductItemInfo j;
    private View k;
    private String l;
    protected View m;
    private Rect n;
    private Paint o;
    private int p;

    public b(View r2, String r3) {
        super(r2);
        this.p = -1;
        this.i = r2;
        this.l = r3;
        this.b = (YYTextView) r2.findViewById(R.id.recharge_diamond_num_tv);
        this.c = (RecycleImageView) r2.findViewById(R.id.diamond_img);
        this.d = (YYTextView) r2.findViewById(R.id.recharge_num_tv);
        this.f = (TextView) r2.findViewById(R.id.tv_src_amount);
        this.g = r2.findViewById(R.id.line_src_amount);
        this.k = r2.findViewById(R.id.ll_recharge_item);
        this.m = r2.findViewById(R.id.bg_recharge);
        this.k.setOnClickListener(new a(this));
    }

    private /* synthetic */ void lambda$new$0(View r3) {
        m.l("BaseRechargeViewHolder", "click recharge item", new Object[0]);
        e r4 = this.h;
        if (r4 == null) goto L6;
        r4.N5(this.j, this.p);
        return;
    }

    public static /* synthetic */ void s(b r0, View r1) {
        r0.lambda$new$0(r1);
    }

    private String x(Double r4) {
        return s0.a.a(r4.doubleValue());
    }

    private void y(ProductItemInfo r7) {
        if (u(r7) == true) goto L7;
        this.f.setVisibility(8);
        this.g.setVisibility(8);
        return;
    L7:
        if (TextUtils.isEmpty(this.j.getSrcCurrencySymbol()) == false) goto L9;
        Locale r0 = Locale.US;
        String r1 = Currency.getInstance(r0).getSymbol(r0);
    L10:
        String r8 = String.format(Locale.getDefault(), "%s%s", new Object[]{r1, x(Double.valueOf(r7.couponDiscountBean.srcAmount))});
        this.f.setVisibility(0);
        this.g.setVisibility(0);
        this.f.setText(r8);
        if (this.n != null) goto L14;
        this.n = new Rect();
    L14:
        if (this.o != null) goto L16;
        Paint r2 = new Paint();
        this.o = r2;
        r2.setTextSize(w0.d(11.0f));
    L16:
        this.o.getTextBounds(r8, 0, r8.length(), this.n);
        int r9 = this.n.width();
        ViewGroup.LayoutParams r3 = this.g.getLayoutParams();
        r3.width = r9 + w0.d(7.0f);
        this.g.setLayoutParams(r3);
        return;
    L9:
        r1 = this.j.getSrcCurrencySymbol();
        goto L10
    }

    public void t(int r6, ProductItemInfo r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        this.p = r6;
        this.j = r7;
        this.b.setText(String.valueOf(r7.destAmount));
        if (TextUtils.isEmpty(this.j.getSrcCurrencySymbol()) == false) goto L7;
        Locale r8 = Locale.US;
        String r9 = Currency.getInstance(r8).getSymbol(r8);
    L8:
        this.d.setText(String.format(Locale.getDefault(), "%s%s", new Object[]{r9, x(Double.valueOf(this.j.getSrcAmount()))}));
        e r10 = this.h;
        if (r10 == null) goto L12;
        r10.oJ(r7);
    L12:
        if (this.d.getAnimation() == null) goto L15;
        this.d.clearAnimation();
    L15:
        if (p1.k(r7.getProductId(), this.l) == false) goto L17;
        g.a.d(this.d);
    L17:
        y(r7);
        return;
    L7:
        r9 = this.j.getSrcCurrencySymbol();
        goto L8
    }

    public boolean u(ProductItemInfo r5) {
        CouponDiscountBean r6 = r5.couponDiscountBean;
        if (r6 != null) goto L5;
    L9:
        return false;
    L5:
        if (r6.couponEnabled == false) goto L9;
        if (r6.discountAmount <= 0.0d) goto L9;
        return true;
    }

    public void v(String r1) {
        this.l = r1;
    }

    public void w(e r1) {
        this.h = r1;
    }
}
