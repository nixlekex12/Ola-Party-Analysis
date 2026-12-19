package com.yy.hiyo.channel.plugins.micup.guide;

import android.os.Message;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;

/* JADX INFO: loaded from: classes7.dex */
public class g extends k implements f {
    private MicUpGuideWindow a;

    public g(m r1) {
        super(r1);
    }

    private void tO(Message r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        r3.getData();
        MicUpGuideWindow r4 = new MicUpGuideWindow(this.mContext, this);
        this.a = r4;
        this.mWindowMgr.r(r4, false);
    }

    @Override // com.yy.hiyo.channel.plugins.micup.guide.f
    public void A1() {
        MicUpGuideWindow r0 = this.a;
        if (r0 == null) goto L6;
        this.mWindowMgr.p(false, r0);
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r3) {
        if (r3.what != com.yy.hiyo.channel.plugins.micup.common.a.c) goto L6;
        tO(r3);
        return;
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        A1();
        return true;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r1) {
        super.onWindowDetach(r1);
        this.a = null;
    }
}
