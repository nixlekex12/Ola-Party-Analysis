package com.yy.game.gamemodule.teamgame.modecenter.ui;

import android.content.Context;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.game.gamemodule.teamgame.modecenter.model.c;
import com.yy.hiyo.game.base.gamemode.GameModeInfo;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbsModeCenterWindow extends DefaultWindow {
    public AbsModeCenterWindow(Context r2, g0 r3, String r4) {
        super(r2, r3, AbstractWindow.WindowLayerType.USE_ALL_LAYER, r4);
    }

    public abstract void Ac();

    public abstract void Bc();

    public abstract void setGuideVisiable(boolean r1);

    public abstract void setUserInfo(UserInfoKS r1);

    public abstract void uc(String r1, String r2);

    public abstract void wc(List<GameModeInfo> r1, c r2);

    public abstract void xc(int r1, int r2);
}
