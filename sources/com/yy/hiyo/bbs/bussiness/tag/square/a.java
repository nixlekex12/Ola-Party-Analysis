package com.yy.hiyo.bbs.bussiness.tag.square;

import android.os.Message;
import com.yy.framework.core.ui.AbstractWindow;
import net.ihago.bbs.srv.mgr.ChannelAct;

/* JADX INFO: loaded from: classes6.dex */
public class a extends com.yy.hiyo.mvp.base.r {
    private FollowingChannelActWindow b;

    public a(com.yy.framework.core.m r1) {
        super(r1);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r5) {
        super.handleMessage(r5);
        if (r5.what != com.yy.framework.core.d.OPEN_FOLLOWING_PENDING_ACTIVITY_PAGE) goto L9;
        FollowingChannelActWindow r0 = this.b;
        if (r0 == null) goto L7;
        this.mWindowMgr.u(r0, false);
    L7:
        FollowingChannelActWindow r1 = new FollowingChannelActWindow(vO().getContext(), this, (ChannelAct) r5.obj);
        this.b = r1;
        this.mWindowMgr.r(r1, true);
    L9:
        if (r5.what != com.yy.framework.core.d.CLOSE_FOLLOWING_PENDING_ACTIVITY_PAGE) goto L12;
        this.mWindowMgr.p(true, this.b);
        this.b = null;
        return;
    }

    @Override // com.yy.hiyo.mvp.base.r, com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (this.b != r2) goto L6;
        this.b = null;
        return;
    }
}
