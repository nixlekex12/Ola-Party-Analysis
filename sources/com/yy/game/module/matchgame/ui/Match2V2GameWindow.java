package com.yy.game.module.matchgame.ui;

import android.content.Context;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.g0;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.framework.match.MatchGameWindow;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class Match2V2GameWindow extends MatchGameWindow {
    private com.yy.game.module.matchgame.a f;

    public Match2V2GameWindow(Context r1, g0 r2, AbstractWindow.WindowLayerType r3, GameInfo r4) {
        super(r1, r2, r3, r4);
    }

    public void W8(UserInfoKS r2) {
        com.yy.game.module.matchgame.a r0 = this.f;
        if (r0 == null) goto L6;
        r0.W8(r2);
        return;
    }

    public void Z0(boolean r2) {
        com.yy.game.module.matchgame.a r0 = this.f;
        if (r0 == null) goto L6;
        r0.Z0(r2);
        return;
    }

    public void l3(List<UserInfoKS> r2) {
        com.yy.game.module.matchgame.a r0 = this.f;
        if (r0 == null) goto L6;
        r0.l3(r2);
        return;
    }

    @Override // com.yy.hiyo.game.framework.match.MatchGameWindow
    public void xc(GameInfo r2) {
        super.xc(r2);
        if (this.f != null) goto L8;
        com.yy.hiyo.game.framework.match.c r3 = this.c;
        if ((r3 instanceof com.yy.game.module.matchgame.a) == false) goto L9;
        this.f = (com.yy.game.module.matchgame.a) r3;
        return;
    L9:
        return;
    }
}
