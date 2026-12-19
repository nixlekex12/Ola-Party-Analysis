package com.yy.game.gamemodule.simplegame.single;

import android.os.Bundle;
import android.os.Message;
import com.yy.base.g;
import com.yy.base.utils.p1;
import com.yy.framework.core.d;
import com.yy.framework.core.m;
import com.yy.hiyo.game.service.bean.k;
import com.yy.hiyo.game.service.protocol.e;

/* JADX INFO: loaded from: classes5.dex */
public class c extends com.yy.hiyo.game.framework.b {
    public c(m r1, e r2) {
        super(r1, r2);
    }

    @Override // com.yy.hiyo.game.framework.b
    public void tO(k r8) {
        if (r8 == null) goto L22;
        com.yy.base.logger.m.l("SingleGameSelector", "SingleGameSelector toSelectPage game id:%s", new Object[]{r8.b()});
        Message r1 = new Message();
        Bundle r2 = new Bundle();
        r2.putString("game_id", r8.b());
        if (r8.c() == null) goto L15;
        if ("selectOpenGame".equals(r8.c()) == false) goto L9;
        r2.putBoolean("KEY_AUTO_START", true);
    L9:
        if ("selectDownloadGame".equals(r8.c()) == false) goto L12;
        r2.putBoolean("KEY_AUTO_DOWNLOAD", true);
    L12:
        if ("selectDownloadAndOpen".equals(r8.c()) == false) goto L15;
        r2.putBoolean("KEY_AUTO_START", true);
        r2.putBoolean("KEY_AUTO_DOWNLOAD", true);
    L15:
        if (r8.a() == null) goto L18;
        r1.obj = r8.a();
    L18:
        if (p1.G(r8.getExtendValue("mpl_id", "").toString()) == false) goto L20;
        r2.putString("mpl_game_id", r8.getExtendValue("mpl_game_id", "").toString());
        r2.putString("mpl_id", r8.getExtendValue("mpl_id", "").toString());
        r2.putInt("mpl_playType", Integer.parseInt(r8.getExtendValue("mpl_playType", "").toString()));
        r2.putInt("mpl_award_type", Integer.parseInt(r8.getExtendValue("mpl_award_type", "").toString()));
        r2.putString("key_activity", r8.getExtendValue("key_activity", "").toString());
    L20:
        r1.setData(r2);
        r1.what = d.MSG_OPEN_SINGLE_GAME_LIST_WINDOW;
        sendMessage(r1);
        return;
    L22:
        if (g.f == true) goto L25;
        return;
    L25:
        throw new IllegalArgumentException("SingleGameSelector toSelectPage argument can not be null.");
    }
}
