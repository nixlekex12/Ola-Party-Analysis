package com.yy.game.gamemodule.teamgame;

import android.widget.RelativeLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.hiyo.game.framework.container.window.AbsGameWindow;

/* JADX INFO: loaded from: classes5.dex */
public class TeamGameWindow extends AbsGameWindow {
    private e n;

    @Override // com.yy.hiyo.game.framework.container.window.AbsGameWindow
    public void Jc(RecycleImageView r3) {
        if (r3 == null) goto L5;
        com.yy.hiyo.game.framework.module.common.f.e().g(r3, AbsGameWindow.m);
        return;
    }

    public void setTeamGameUICallBack(e r1) {
        this.n = r1;
    }

    @Override // com.yy.hiyo.game.framework.container.window.AbsGameWindow
    public void wc(RelativeLayout r2) {
        e r0 = this.n;
        if (r0 == null) goto L6;
        r0.yE(r2);
        return;
    }
}
