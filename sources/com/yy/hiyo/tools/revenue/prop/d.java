package com.yy.hiyo.tools.revenue.prop;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.utils.r;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.wallet.base.revenue.gift.param.GiftFlashLocation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class d {
    public static synchronized List<com.yy.hiyo.wallet.base.revenue.gift.param.b> a(List<UserInfoKS> r9, long r10, h1 r12) {
        monitor-enter(d.class);
        ArrayList r1 = new ArrayList();     // Catch: Throwable -> L23
        if (r.f(r9) == false) goto L8;
        monitor-exit(d.class);
        return r1;
    L8:
        Iterator<UserInfoKS> r2 = r9.iterator();     // Catch: Throwable -> L23
    L9:
        if (r2.hasNext() == false) goto L21;
        UserInfoKS r3 = r2.next();     // Catch: Throwable -> L23
        if (r3.uid == 0) goto L9;
        com.yy.hiyo.wallet.base.revenue.gift.param.b r4 = new com.yy.hiyo.wallet.base.revenue.gift.param.b();     // Catch: Throwable -> L23
        r4.n(r3);     // Catch: Throwable -> L23
        r4.j(r9.indexOf(r3));     // Catch: Throwable -> L23
        if (r12.M4(r3.uid) == true) goto L16;
        r4.o(2);     // Catch: Throwable -> L23
    L19:
        r1.add(r4);     // Catch: Throwable -> L23
        goto L9
    L16:
        if (r10 != r3.uid) goto L19;
        r4.o(1);     // Catch: Throwable -> L23
        goto L19
    L21:
        monitor-exit(d.class);
        return r1;
    L23:
        th = move-exception;
        throw th;
    }

    public static GiftFlashLocation b(int[] r3) {
        GiftFlashLocation r0 = new GiftFlashLocation();
        if (r3 != null) goto L5;
    L8:
        return r0;
    L5:
        if (r3.length != 2) goto L8;
        r0.setMarginLeft(r3[0]);
        r0.setMarginTop(r3[1]);
        r0.notifyLocationChanged();
        goto L8
    }
}
