package com.yy.hiyo.wallet.recharge.internal.nonsdk;

import android.text.TextUtils;
import com.yy.base.utils.p1;
import com.yy.hiyo.wallet.base.pay.bean.ProductItemInfo;
import com.yy.hiyo.wallet.pay.PayUtils;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public final class j {
    public static final /* synthetic */ void a(List r0) {
        b(r0);
    }

    private static final void b(List<ProductItemInfo> r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.isEmpty() == true) goto L22;
        String r0 = PayUtils.v().getChannel();
        Iterator<ProductItemInfo> r4 = r3.iterator();
    L8:
        if (r4.hasNext() == false) goto L23;
        ProductItemInfo r1 = r4.next();
        if (TextUtils.isEmpty(r1.payChannel) == true) goto L8;
        if (p1.n(r0, r1.payChannel) == true) goto L8;
        r4.remove();
        goto L8
    L23:
        return;
    }
}
