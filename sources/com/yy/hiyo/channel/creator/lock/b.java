package com.yy.hiyo.channel.creator.lock;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.y;

/* JADX INFO: loaded from: classes7.dex */
public class b {
    public b() {
    }

    public void a(String r3, String r4, int r5, y.l r6) {
        if (ServiceManagerProxy.d() == null) goto L8;
        j r7 = ((l) ServiceManagerProxy.d().U(l.class)).tm(r3);
        if (r7 == null) goto L9;
        r7.x().E0(2, r4, r5, r6);
        return;
    L9:
        return;
    }
}
