package com.yy.hiyo.mixmodule.toast;

import com.yy.appbase.ui.toast.g;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.y;

/* JADX INFO: loaded from: classes8.dex */
public class e extends k {
    private com.yy.appbase.ui.toast.e a;

    public e(m r1) {
        super(r1);
    }

    private void tO(boolean r3) {
        com.yy.appbase.ui.toast.e r0 = this.a;
        if (r0 != null) goto L5;
        com.yy.appbase.ui.toast.e r1 = new com.yy.appbase.ui.toast.e(this.mContext);
        this.a = r1;
        r1.j(r3);
        this.mWindowMgr.a(this.a.e());
        return;
    L5:
        r0.j(r3);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r3) {
        super.notify(r3);
        int r0 = r3.a;
        Object r4 = r3.b;
        if (r0 != com.yy.appbase.notify.a.l) goto L8;
        if ((r4 instanceof g) == false) goto L15;
        g r5 = (g) r4;
        tO(r5.f);
        this.a.l(r5);
        return;
    L15:
        return;
    L8:
        if (r0 == com.yy.appbase.notify.a.m) goto L10;
        return;
    L10:
        if ((r4 instanceof g) == false) goto L18;
        com.yy.appbase.ui.toast.e r1 = this.a;
        if (r1 == null) goto L19;
        r1.i((g) r4);
        return;
    L19:
        return;
    }
}
