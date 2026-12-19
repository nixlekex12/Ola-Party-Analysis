package com.yy.hiyo.mixmodule.websocket;

import com.yy.base.g;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.y;

/* JADX INFO: loaded from: classes8.dex */
public class a extends k {
    private WebSocketToastView a;

    public a(m r1) {
        super(r1);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r2) {
        super.notify(r2);
        int r3 = r2.a;
        if (r3 != com.yy.appbase.notify.a.w) goto L11;
        if (g.f == true) goto L7;
        return;
    L7:
        if (this.a != null) goto L9;
        this.a = new WebSocketToastView(this.mContext);
    L9:
        this.mWindowMgr.a(this.a);
        return;
    L11:
        if (r3 != com.yy.appbase.notify.a.v) goto L18;
        WebSocketToastView r4 = this.a;
        if (r4 == null) goto L19;
        this.mWindowMgr.t(r4);
        return;
    L19:
        return;
    }
}
