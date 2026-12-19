package com.yy.game.gamemodule.teamgame.teammatch.services;

import android.graphics.drawable.Drawable;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.gamemode.GameModeInfo;
import com.yy.hiyo.game.framework.bean.GamePlayCountBean;
import com.yy.hiyo.game.framework.bean.MultiModePlayBean;

/* JADX INFO: loaded from: classes5.dex */
public interface b {
    boolean An(String r1);

    GamePlayCountBean Ap(String r1);

    GameModeInfo C2();

    String Cd(String r1);

    com.yy.game.gamemodule.teamgame.teammatch.model.invite.b D5();

    Drawable DB();

    boolean Jz(String r1);

    void Sd(int r1);

    void To(String r1, int r2);

    void U9(String r1);

    MultiModePlayBean X4(String r1, int r2);

    boolean ec(String r1);

    String js(String r1);

    GameInfo l();

    String wK(String r1);
}
