package com.yy.hiyo.module.performancemonitor.perfcollect.global;

import com.yy.appbase.data.GlobalPerItemBean;
import com.yy.base.taskexecutor.j;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.q1;

/* JADX INFO: loaded from: classes8.dex */
public class g extends com.yy.hiyo.module.performancemonitor.perfcollect.global.a implements q1.a {
    private final j b;

    class a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ boolean b;
        final /* synthetic */ g c;

        a(g r1, String r2, boolean r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            GlobalPerItemBean r0 = this.c.a.a(4, 0, 0, this.a, this.b);
            this.c.a.b(r0);
        }
    }

    public g(f r2) {
        super(r2);
        this.b = u.n(true, false);
    }

    private void o(Runnable r4) {
        this.b.execute(r4, 0);
    }

    private boolean p(String r3) {
        boolean r0 = u.O();
        o(new a(this, r3, r0));
        return r0;
    }

    @Override // com.yy.base.utils.q1.a
    public void a(String r1) {
        p(r1);
    }

    public void q() {
        if (d1.g("global_ipc_monitor", false) == true) goto L7;
        if (com.yy.base.utils.g.e() == true) goto L7;
    L9:
        g r0 = null;
    L10:
        q1.s(r0);
        return;
    L7:
        if (this.a == null) goto L9;
        r0 = this;
        goto L10
    }

    public void r() {
        q1.s(null);
    }
}
