package com.yy.im.module.room.refactor.game;

import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.singlegame.indie.IndieGamePlayContext;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.bean.GameContextDef$GameFrom;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a {
    public a() {
    }

    public final void a(@Nullable String r4, @Nullable String r5, @Nullable String r6) {
        c0 r0 = ServiceManagerProxy.d();
        IGameService r1 = null;
        if (r0 == null) goto L7;
        com.yy.hiyo.game.service.i r2 = (com.yy.hiyo.game.service.i) r0.U(com.yy.hiyo.game.service.i.class);
        if (r2 == null) goto L7;
        GameInfo r7 = r2.getGameInfoByGid(r4);
    L8:
        if (r7 != null) goto L10;
        return;
    L10:
        c0 r3 = ServiceManagerProxy.d();
        if (r3 == null) goto L13;
        r1 = (IGameService) r3.U(IGameService.class);
    L13:
        if (r1 != null) goto L16;
        return;
    L16:
        if (r1.ry(r7) == false) goto L22;
        IndieGamePlayContext r8 = new IndieGamePlayContext.Builder(GameContextDef$JoinFrom.FROM_IM).roomId(r5).payload(r6).build();
        r8.addExtendValue("game_from", GameContextDef$GameFrom.GAME_INNER_INVITE.getId());
        c0 r9 = ServiceManagerProxy.d();
        if (r9 == null) goto L24;
        com.yy.hiyo.game.service.f r10 = (com.yy.hiyo.game.service.f) r9.U(com.yy.hiyo.game.service.f.class);
        if (r10 == null) goto L25;
        r10.Yx(r7, r8);
        return;
    L25:
        return;
    L24:
        return;
    L22:
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.tips_game_start_download), 1);
        r1.Jk(r7);
        return;
    L7:
        r7 = null;
        goto L8
    }
}
