package com.yy.hiyo.wallet.coupon.consume;

import android.app.Activity;
import androidx.annotation.NonNull;
import com.yy.base.logger.m;
import com.yy.hiyo.wallet.base.j;
import com.yy.hiyo.wallet.base.revenue.consume.d;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class b implements j, c {
    private List<a> a;

    public b() {
    }

    @Override // com.yy.hiyo.wallet.base.j
    @NonNull
    public d G9(Activity r2, com.yy.hiyo.wallet.base.revenue.consume.a r3, com.yy.hiyo.wallet.base.revenue.consume.c<com.yy.hiyo.wallet.base.revenue.consume.b> r4) {
        a r0 = new a(this);
        r0.n(r2, r3, r4);
        if (this.a != null) goto L5;
        this.a = new ArrayList();
    L5:
        this.a.add(r0);
        return r0;
    }

    @Override // com.yy.hiyo.wallet.coupon.consume.c
    public synchronized void b(a r4) {
        monitor-enter(this);
        m.l("ConsumeService", "onFinished", new Object[0]);     // Catch: Throwable -> L8
        List<a> r0 = this.a;     // Catch: Throwable -> L8
        if (r0 == null) goto L6;
        r0.remove(r4);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }
}
