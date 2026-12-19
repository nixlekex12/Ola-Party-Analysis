package com.yy.hiyo.wallet.pay.proto.bean;

import android.text.TextUtils;
import com.yy.hiyo.wallet.base.pay.bean.d;
import com.yy.hiyo.wallet.pay.PayUtils;

/* JADX INFO: loaded from: classes9.dex */
public class a {
    public final d a;
    public final OrderResponse b;
    private String c;
    public int d;
    public String e;

    public a(d r2, OrderResponse r3, int r4) {
        this.c = "";
        this.e = "";
        this.a = r2;
        this.b = r3;
        this.d = r4;
        a();
    }

    public String a() {
        if (TextUtils.isEmpty(this.c) == true) goto L7;
        return this.c;
    L7:
        if (TextUtils.isEmpty(this.b.chOrderId) == true) goto L9;
        this.c = this.b.chOrderId;
    L9:
        String r0 = PayUtils.r(this.b.payUrl);
        if (TextUtils.isEmpty(r0) == true) goto L13;
        this.c = r0;
    L13:
        return this.c;
    }

    public String b() {
        String r0 = this.b.payUrl;
        if (r0 != null) goto L6;
        return "";
    L6:
        return r0;
    }

    public long c() {
        return this.b.orderId;
    }
}
