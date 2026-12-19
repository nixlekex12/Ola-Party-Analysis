package com.yy.hiyo.app.wrapper;

import android.os.SystemClock;
import com.live.party.R;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes5.dex */
class n extends c {
    private com.yy.appbase.ui.toast.g b;
    private long c;

    class a implements Runnable {
        final /* synthetic */ n a;

        a(n r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.yy.base.g.t == true) goto L5;
            return;
        L5:
            if ((SystemClock.elapsedRealtime() - n.s(this.a)) <= 8000) goto L9;
            boolean r0 = com.yy.base.utils.network.g.N(com.yy.base.g.b);
            n.t(this.a, r0);
            return;
        }
    }

    n() {
    }

    static /* synthetic */ long s(n r2) {
        return r2.c;
    }

    static /* synthetic */ void t(n r0, boolean r1) {
        r0.u(r1);
    }

    private void u(boolean r3) {
        com.yy.appbase.ui.toast.g r0 = this.b;
        if (r0 == null) goto L5;
        com.yy.appbase.ui.toast.h.b(r0);
        this.b = null;
    L5:
        if (r3 == false) goto L7;
        return;
    L7:
        if (com.yy.appbase.constant.b.c(com.yy.base.g.u) == true) goto L11;
        this.b = com.yy.appbase.ui.toast.h.c(x0.k(R.string.network_error), 1);
        this.c = SystemClock.elapsedRealtime();
        return;
    }

    @Override // com.yy.hiyo.app.wrapper.c
    public void f(boolean r3) {
        if (d1.g("shownetunavailabletips", true) == false) goto L6;
        u.X(new a(this), 1500);
        return;
    }

    @Override // com.yy.hiyo.app.wrapper.c
    public void j(boolean r1) {
        u(r1);
    }
}
