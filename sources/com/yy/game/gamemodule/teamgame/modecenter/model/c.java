package com.yy.game.gamemodule.teamgame.modecenter.model;

import com.yy.game.gamemodule.teamgame.teammatch.module.TeamInviteServicesController;
import com.yy.hiyo.game.base.config.GameShareConfig;

/* JADX INFO: loaded from: classes5.dex */
public class c {
    private TeamInviteServicesController.InviteFriendContainer a;
    private GameShareConfig b;

    public c() {
    }

    public TeamInviteServicesController.InviteFriendContainer a() {
        return this.a;
    }

    public GameShareConfig b() {
        return this.b;
    }

    public void c(TeamInviteServicesController.InviteFriendContainer r1) {
        this.a = r1;
    }

    public void d(GameShareConfig r1) {
        this.b = r1;
    }
}
