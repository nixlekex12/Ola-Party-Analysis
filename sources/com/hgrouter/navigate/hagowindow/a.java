package com.hgrouter.navigate.hagowindow;

import com.hgrouter.HgRouter;
import com.yy.framework.core.m;
import com.yy.framework.service.g;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends com.yy.framework.core.b {
    public a() {
        g r0 = (g) HgRouter.g(g.class);
        if (r0 == null) goto L5;
        m r1 = r0.getEnv();
    L6:
        super(r1);
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        if (this.mWindowMgr.f() != null) goto L5;
        return false;
    L5:
        if (this.mWindowMgr.f() != this.mWindowMgr.e()) goto L7;
        return false;
    L7:
        if (this.mWindowMgr.f().isCanPopByBackKey() == false) goto L13;
        this.mWindowMgr.o(true);
        return true;
    L13:
        return false;
    }
}
