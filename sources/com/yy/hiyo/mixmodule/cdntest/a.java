package com.yy.hiyo.mixmodule.cdntest;

import android.os.Message;
import com.yy.framework.core.d;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;

/* JADX INFO: loaded from: classes8.dex */
public class a extends k {
    private CDNTestWindow a;

    public a(m r1) {
        super(r1);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r3) {
        super.handleMessage(r3);
        if (r3.what != d.SHOW_WINDOW_CDN_TEST) goto L9;
        CDNTestWindow r4 = this.a;
        if (r4 == null) goto L7;
        this.mWindowMgr.p(false, r4);
    L7:
        CDNTestWindow r5 = new CDNTestWindow(this.mContext, this);
        this.a = r5;
        this.mWindowMgr.r(r5, true);
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r1) {
        super.onWindowDetach(r1);
        this.a = null;
    }
}
