package com.yy.game.main.moudle.remotedebug.game;

import android.os.Message;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;

/* JADX INFO: loaded from: classes5.dex */
public class b extends k {
    private EnvGameSettingWindow a;

    public b(m r1) {
        super(r1);
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r3) {
        super.handleMessage(r3);
        if (r3.what != com.yy.hiyo.game.a.c) goto L6;
        EnvGameSettingWindow r4 = new EnvGameSettingWindow(this.mContext, this);
        this.a = r4;
        this.mWindowMgr.r(r4, true);
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (this.a != r2) goto L6;
        this.a = null;
        return;
    }

    public void v() {
        this.mWindowMgr.o(true);
    }
}
