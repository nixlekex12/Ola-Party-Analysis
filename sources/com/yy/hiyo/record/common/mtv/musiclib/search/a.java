package com.yy.hiyo.record.common.mtv.musiclib.search;

import android.os.Message;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;

/* JADX INFO: loaded from: classes9.dex */
public class a extends k {
    private MusicLibSearchWindow a;
    private MusicLibSearchPresenter b;

    public a(m r1) {
        super(r1);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r7) {
        super.handleMessage(r7);
        int r0 = r7.what;
        if (r0 != com.yy.appbase.a.L) goto L11;
        MusicLibSearchWindow r1 = this.a;
        if (r1 == null) goto L7;
        this.mWindowMgr.p(false, r1);
    L7:
        Object r2 = r7.obj;
        if ((r2 instanceof j) == false) goto L17;
        j r3 = (j) r2;
        MusicLibSearchWindow r4 = new MusicLibSearchWindow(this.mContext, this, r3.c());
        this.a = r4;
        MusicLibSearchPresenter r5 = new MusicLibSearchPresenter(this.mContext, r4, ((j) r7.obj).b());
        this.b = r5;
        this.a.setPresenter2(r5);
        this.a.setSelectSongListener(r3.a());
        this.mWindowMgr.r(this.a, true);
        return;
    L17:
        return;
    L11:
        if (r0 != com.yy.appbase.a.M) goto L19;
        MusicLibSearchWindow r8 = this.a;
        if (r8 == null) goto L15;
        this.mWindowMgr.p(true, r8);
    L15:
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
