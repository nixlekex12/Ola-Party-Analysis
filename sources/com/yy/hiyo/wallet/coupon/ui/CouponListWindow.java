package com.yy.hiyo.wallet.coupon.ui;

import android.content.Context;
import com.yy.framework.core.ui.DefaultWindow;

/* JADX INFO: loaded from: classes9.dex */
public class CouponListWindow extends DefaultWindow {
    private e a;

    public CouponListWindow(Context r2, g r3) {
        super(r2, r3, "CouponList");
        this.a = new e(r2, r3);
        getBaseLayer().addView(this.a);
    }

    public e getCouponListPage() {
        return this.a;
    }
}
