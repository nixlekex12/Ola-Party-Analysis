package com.yy.hiyo.im.session.whohasseenme;

import android.os.Message;

/* JADX INFO: loaded from: classes8.dex */
public class l extends com.yy.framework.core.k {
    public l(com.yy.framework.core.m r1) {
        super(r1);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r6) {
        if (r6.what != com.yy.framework.core.d.OPEN_NEW_MY_VISITORS_LIST) goto L6;
        this.mWindowMgr.r(new NewMyVisitorsWindow(this.mContext, this, "NewMyVisitors"), true);
    L6:
        if (r6.what != com.yy.framework.core.d.CLOSE_NEW_MY_VISITORS_LIST) goto L9;
        this.mWindowMgr.o(true);
        return;
    }
}
