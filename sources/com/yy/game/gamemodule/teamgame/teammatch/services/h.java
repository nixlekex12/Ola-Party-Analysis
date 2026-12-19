package com.yy.game.gamemodule.teamgame.teammatch.services;

import android.content.Context;
import com.yy.game.gamemodule.teamgame.teammatch.module.TeamInviteServicesController;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.config.GameShareConfig;
import com.yy.hiyo.game.base.teamgame.InviteFriendData;
import com.yy.hiyo.game.service.s;

/* JADX INFO: loaded from: classes5.dex */
public interface h {
    GameShareConfig a();

    com.yy.game.gamemodule.teamgame.teammatch.module.panel.d b(boolean r1, Context r2, String r3, boolean r4);

    void c(com.yy.game.gamemodule.teamgame.teammatch.model.invite.b r1);

    TeamInviteServicesController.InviteFriendContainer d();

    void e(com.yy.game.gamemodule.teamgame.teammatch.interfaces.b r1);

    void f(s r1, String r2, GameInfo r3, InviteFriendData r4);

    void g();

    void h(String r1, GameInfo r2, int r3);

    void i(Context r1, int r2, GameInfo r3, String r4);

    void j(s r1, String r2, GameInfo r3, InviteFriendData r4, int r5);

    void k(Context r1, int r2, GameInfo r3, String r4, int r5);

    void l();
}
