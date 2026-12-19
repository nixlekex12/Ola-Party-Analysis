package com.yy.hiyo.tools.revenue.prop;

import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.callback.a0;
import com.yy.base.logger.m;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class f implements a0 {
    private WeakReference<c> a;
    private final List<Long> b;

    public f(c r2, List<Long> r3) {
        this.a = new WeakReference(r2);
        this.b = r3;
    }

    @Override // com.yy.appbase.service.callback.a0
    public void a(int r1, String r2, String r3) {
        m.l("WeakOnProfileCallback", "onSeatUserChanged onfail", new Object[0]);
    }

    @Override // com.yy.appbase.service.callback.a0
    public void b(int r2, List<UserInfoKS> r3) {
        c r4 = this.a.get();
        if (r4 != null) goto L5;
        return;
    L5:
        if (r4.isDestroy() == true) goto L9;
        r4.o(r3, this.b);
        return;
    }

    @Override // com.yy.appbase.service.callback.a0
    public int id() {
        return 0;
    }
}
