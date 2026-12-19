package com.yy.appbase.kvomodule;

import com.yy.appbase.kvomodule.BaseModuleData;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;

/* JADX INFO: loaded from: classes5.dex */
public class c<Data extends BaseModuleData> extends b<Data> implements t {

    class a implements Runnable {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            z.i().p(com.yy.framework.core.e.r, this.a);
            z.i().p(com.yy.framework.core.e.j, this.a);
            z.i().p(com.yy.framework.core.e.q, this.a);
        }
    }

    public c(Data r1) {
        super(r1);
        u.W(new a(this));
    }

    protected void B0() {
    }

    protected void C0() {
    }

    protected void D0() {
    }

    @Override // com.yy.framework.core.t
    public void notify(y r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        int r3 = r2.a;
        if (r3 != com.yy.framework.core.e.r) goto L11;
        Data r4 = this.d;
        if (r4 == null) goto L9;
        r4.resetWhenLogout();
    L9:
        D0();
        return;
    L11:
        if (r3 != com.yy.framework.core.e.j) goto L14;
        B0();
        return;
    L14:
        if (r3 != com.yy.framework.core.e.q) goto L19;
        C0();
        return;
    }
}
