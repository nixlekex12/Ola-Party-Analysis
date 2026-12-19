package com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby;

import android.content.Context;
import android.text.TextUtils;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class u {

    @NotNull
    public static final u a = null;

    static {
        a = new u();
    }

    private u() {
    }

    public final boolean a(@NotNull Context r6, @NotNull String r7, boolean r8) {
        Intrinsics.checkNotNullParameter(r6, "context");
        Intrinsics.checkNotNullParameter(r7, "gameId");
        if (TextUtils.isEmpty(r7) == false) goto L6;
        ToastUtils.q(r6, x0.k(R.string.error_team_game_invalid), 0);
        com.yy.base.logger.m.d("GameStartChecker", "canPlay():gameId is empty!!!", new Object[0]);
        return false;
    L6:
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L11;
        com.yy.hiyo.game.service.i r1 = (com.yy.hiyo.game.service.i) r0.U(com.yy.hiyo.game.service.i.class);
        if (r1 == null) goto L11;
        GameInfo r9 = r1.getGameInfoByGid(r7);
    L12:
        if (r9 != null) goto L15;
        ToastUtils.q(r6, x0.k(R.string.error_team_game_invalid), 0);
        com.yy.base.logger.m.d("GameStartChecker", "canPlay():gameInfo is null!!!", new Object[0]);
        return false;
    L15:
        com.yy.appbase.service.c0 r10 = ServiceManagerProxy.d();
        if (r10 == null) goto L20;
        com.yy.hiyo.game.service.f r11 = (com.yy.hiyo.game.service.f) r10.U(com.yy.hiyo.game.service.f.class);
        if (r11 == null) goto L20;
        boolean r12 = r11.isPlaying();
    L21:
        if (r12 == false) goto L26;
        if (r8 == true) goto L26;
        ToastUtils.q(r6, x0.k(R.string.in_game), 0);
        com.yy.base.logger.m.d("GameStartChecker", "canPlay():game is playing!!!", new Object[0]);
        return false;
    L26:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L29;
        com.yy.base.logger.m.d("GameStartChecker", x0.k(R.string.network_error), new Object[0]);
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.network_error), 0);
        return false;
    L29:
        return true;
    L20:
        r12 = false;
    L11:
        r9 = null;
        goto L12
    }
}
