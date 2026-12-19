package com.yy.game.gamemodule.teamgame.teammatch.factory;

import android.content.Context;
import androidx.annotation.NonNull;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.g0;
import com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow;
import com.yy.game.gamemodule.teamgame.teammatch.ui.TeamMatchLandWindow;
import com.yy.game.gamemodule.teamgame.teammatch.ui.TeamMatchWindow;
import com.yy.hiyo.game.base.bean.GameInfo;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: com.yy.game.gamemodule.teamgame.teammatch.factory.a$a, reason: collision with other inner class name */
    private static class C0936a {
        static a a;

        static {
            a = new a();
        }
    }

    public a() {
    }

    public static a a() {
        return C0936a.a;
    }

    @NonNull
    public AbsTeamMatchWindow b(GameInfo r3, Context r4, g0 r5) {
        if (r3.getScreenDire() != 2) goto L7;
        return new TeamMatchLandWindow(r4, r5, AbstractWindow.WindowLayerType.USE_ALL_LAYER, "TeamMatch");
    L7:
        return new TeamMatchWindow(r4, r5, AbstractWindow.WindowLayerType.USE_ALL_LAYER, "TeamMatch");
    }
}
