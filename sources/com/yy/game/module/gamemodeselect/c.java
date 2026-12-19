package com.yy.game.module.gamemodeselect;

import android.os.Message;
import com.yy.framework.core.d;
import com.yy.framework.core.l;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.t;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.gamemode.GameModeInfo;
import com.yy.hiyo.game.base.gamemode.GameModeSelectArg;
import com.yy.hiyo.game.base.gamemode.IModeSelectCallback;

/* JADX INFO: loaded from: classes5.dex */
public class c extends l implements com.yy.game.module.gamemodeselect.adapter.a.c, b {
    private IModeSelectCallback a;
    private GameInfo b;
    private int c;
    private com.yy.game.module.gamemodeselect.ui.a d;

    public c(m r1) {
        super(r1);
    }

    @Override // com.yy.game.module.gamemodeselect.adapter.a.c
    public void Hw(String r2) {
        com.yy.game.module.gamemodeselect.ui.a r0 = this.d;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.c(r2);
    }

    @Override // com.yy.game.module.gamemodeselect.adapter.a.c
    public void Qq(int r2, GameModeInfo r3) {
        IModeSelectCallback r4 = this.a;
        if (r4 == null) goto L5;
        r4.onModeSelected(r3);
    L5:
        this.mDialogLinkManager.a();
        a.b(this.b, r3, this.c);
    }

    @Override // com.yy.game.module.gamemodeselect.b
    public void Yb() {
        this.mDialogLinkManager.a();
        a.a(this.b, this.c);
    }

    @Override // com.yy.game.module.gamemodeselect.b
    public int Yi() {
        return this.mWindowMgr.f().getMeasuredWidth();
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(Message r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.what != d.MSG_SHOW_GAME_MODE_SELECT) goto L11;
        Object r4 = r3.obj;
        if ((r4 instanceof GameModeSelectArg) == true) goto L9;
        return;
    L9:
        GameModeSelectArg r5 = (GameModeSelectArg) r4;
        com.yy.game.module.gamemodeselect.adapter.a r0 = com.yy.game.module.gamemodeselect.adapter.a.A().f(r5.isShowGuide()).c(r5.isNewUser()).b(r5.getModeInfoList()).d(this).e(r5.getSelectedMode()).a();
        this.a = r5.getModeSelectCallback();
        this.b = r5.getGameInfo();
        this.c = r5.getFrom();
        com.yy.game.module.gamemodeselect.ui.a r6 = new com.yy.game.module.gamemodeselect.ui.a(r0, this);
        this.d = r6;
        r6.b(!t.u());
        this.mDialogLinkManager.x(this.d);
        a.c(this.b, this.c);
        return;
    }

    @Override // com.yy.game.module.gamemodeselect.b
    public void onCanceled() {
        IModeSelectCallback r0 = this.a;
        if (r0 == null) goto L5;
        r0.onCanceled();
    L5:
        this.a = null;
    }
}
