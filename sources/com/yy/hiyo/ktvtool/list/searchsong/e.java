package com.yy.hiyo.ktvtool.list.searchsong;

import android.os.Message;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;

/* JADX INFO: loaded from: classes8.dex */
public class e extends com.yy.framework.core.k {
    private KTVSearchWindow a;
    private g b;

    public e(m r1) {
        super(r1);
    }

    private void tO(com.yy.hiyo.ktvtool.base.common.b r4) {
        KTVSearchWindow r0 = this.a;
        if (r0 == null) goto L5;
        this.mWindowMgr.p(false, r0);
    L5:
        KTVSearchWindow r1 = new KTVSearchWindow(this.mContext, this);
        this.a = r1;
        g r2 = new g(this.mContext, r1, r4);
        this.b = r2;
        this.a.setPresenter2(r2);
        this.mWindowMgr.r(this.a, true);
        com.yy.hiyo.ktvtool.report.a.N();
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r3) {
        super.handleMessage(r3);
        int r0 = r3.what;
        if (r0 != com.yy.framework.core.d.OPEN_SEARCH_SONG_WINDOW) goto L8;
        Object r4 = r3.obj;
        if ((r4 instanceof com.yy.hiyo.ktvtool.base.common.b) == false) goto L14;
        tO((com.yy.hiyo.ktvtool.base.common.b) r4);
        return;
    L14:
        return;
    L8:
        if (r0 != com.yy.framework.core.d.CLOSE_SEARCH_SONG_WINDOW) goto L16;
        KTVSearchWindow r5 = this.a;
        if (r5 == null) goto L12;
        this.mWindowMgr.p(true, r5);
    L12:
        this.a = null;
        this.b = null;
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (this.a != r2) goto L6;
        this.a = null;
        this.b = null;
        return;
    }
}
