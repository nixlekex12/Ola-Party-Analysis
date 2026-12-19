package com.yy.game.gamemodule.simplegame.samescreen;

import android.os.Bundle;
import android.os.Message;
import com.yy.framework.core.m;
import com.yy.hiyo.game.base.MsgGameDefProvider;
import com.yy.hiyo.game.service.bean.k;
import com.yy.hiyo.game.service.protocol.e;

/* JADX INFO: loaded from: classes5.dex */
public class c extends com.yy.hiyo.game.framework.b {
    public c(m r1, e r2) {
        super(r1, r2);
    }

    @Override // com.yy.hiyo.game.framework.b
    public void tO(k r7) {
        if (r7 == null) goto L14;
        com.yy.base.logger.m.l("SameScreenSelector", "SameScreenSelector toSelectPage game id:%s", new Object[]{r7.b()});
        Message r1 = Message.obtain();
        r1.what = MsgGameDefProvider.SELECT_SAMESCREEN;
        r1.obj = r7.b();
        Bundle r2 = new Bundle();
        if ("selectDownloadGame".equals(r7.c()) == false) goto L7;
        r2.putBoolean("KEY_AUTO_DOWNLOAD", true);
    L7:
        if ("selectOpenGame".equals(r7.c()) == false) goto L10;
        r2.putBoolean("KEY_AUTO_START", true);
    L10:
        if ("selectDownloadAndOpen".equals(r7.c()) == false) goto L12;
        r2.putBoolean("KEY_AUTO_DOWNLOAD", true);
        r2.putBoolean("KEY_AUTO_START", true);
    L12:
        r1.setData(r2);
        sendMessage(r1);
        return;
    }
}
