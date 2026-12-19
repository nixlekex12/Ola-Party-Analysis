package com.yy.hiyo.channel.plugins.voiceroom.plugin.game.handler;

import com.yy.hiyo.game.base.GameGoldChangeBean;
import com.yy.hiyo.game.base.RoomUserInfo;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;

/* JADX INFO: loaded from: classes7.dex */
public class a {
    InterfaceC1667a a;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.voiceroom.plugin.game.handler.a$a, reason: collision with other inner class name */
    public interface InterfaceC1667a {
        void hd(AppNotifyGameDefine r1, Object r2);
    }

    public a(InterfaceC1667a r1) {
        this.a = r1;
    }

    public void a(GameGoldChangeBean r3) {
        InterfaceC1667a r0 = this.a;
        if (r0 == null) goto L6;
        r0.hd(AppNotifyGameDefine.GoldChangeNotify, r3);
        return;
    }

    public void b(RoomUserInfo r3) {
        InterfaceC1667a r0 = this.a;
        if (r0 == null) goto L6;
        r0.hd(AppNotifyGameDefine.NotifyRoomUserInfo, r3);
        return;
    }
}
