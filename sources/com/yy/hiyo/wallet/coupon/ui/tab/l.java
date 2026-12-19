package com.yy.hiyo.wallet.coupon.ui.tab;

import android.view.View;
import android.widget.CheckBox;
import com.live.party.R;
import com.yy.hiyo.wallet.base.pay.bean.CouponBean;

/* JADX INFO: loaded from: classes9.dex */
public class l extends a {
    private CheckBox b;
    private View c;

    public l(View r2, final j r3) {
        super(r2);
        this.c = r2;
        this.b = (CheckBox) r2.findViewById(R.id.coupon_cb);
        r2.setOnClickListener(new k(this, r3));
    }

    public static /* synthetic */ void t(l r0, j r1, View r2) {
        r0.u(r1, r2);
    }

    private /* synthetic */ void u(j r3, View r4) {
        CheckBox r0 = this.b;
        r0.setChecked(!r0.isChecked());
        if (r3 == null) goto L6;
        r3.a(this.b.isChecked(), ((Integer) r4.getTag()).intValue());
        return;
    }

    @Override // com.yy.hiyo.wallet.coupon.ui.tab.a
    public void s(CouponBean r2, int r3) {
        this.c.setTag(Integer.valueOf(r3));
        if (r2 != null) goto L5;
        return;
    L5:
        this.b.setChecked(r2.isCheck);
    }
}
