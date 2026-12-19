package com.yy.hiyo.module.setting.notification;

import android.os.Message;
import com.yy.framework.core.l;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;

/* JADX INFO: loaded from: classes8.dex */
public class a extends l {
    private NotificationWindow a;

    public a(m r1) {
        super(r1);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r3) {
        int r4 = r3.what;
        if (r4 != com.yy.hiyo.main.msg.a.w) goto L6;
        NotificationWindow r5 = new NotificationWindow(this.mContext, this);
        this.a = r5;
        this.mWindowMgr.r(r5, true);
        return;
    L6:
        if (r4 != com.yy.hiyo.main.msg.a.x) goto L10;
        this.mWindowMgr.p(true, this.a);
        this.a = null;
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r1) {
        super.notify(r1);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r1) {
        super.onWindowDetach(r1);
        this.a = null;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(AbstractWindow r1) {
        super.onWindowShown(r1);
    }

    public void t() {
        NotificationWindow r0 = this.a;
        if (r0 == null) goto L5;
        this.mWindowMgr.p(true, r0);
    L5:
        this.a = null;
    }
}
