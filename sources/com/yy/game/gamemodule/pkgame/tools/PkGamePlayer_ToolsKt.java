package com.yy.game.gamemodule.pkgame.tools;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.game.gamemodule.pkgame.PkGamePlayer;
import com.yy.hiyo.game.base.GameModel;
import com.yy.hiyo.game.base.bean.CoinGradeInfo;
import com.yy.hiyo.game.framework.container.window.AbsGameWindow;
import com.yy.hiyo.game.service.bean.i;
import com.yy.hiyo.game.service.bean.j;
import com.yy.hiyo.game.service.v;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class PkGamePlayer_ToolsKt {
    public static final void a(@NotNull PkGamePlayer r8, @NotNull j r9, @NotNull final AbsGameWindow r10) {
        Intrinsics.checkNotNullParameter(r8, "<this>");
        Intrinsics.checkNotNullParameter(r9, "playContext");
        Intrinsics.checkNotNullParameter(r10, "window");
        GameModel r11 = r9.buildGameModel();
        i r0 = r9.getPkMatchContext();
        final String r12 = r9.getGameInfo().gid;
        String r3 = r11.getRoomid();
        long r4 = r11.getMyUserInfo().uid;
        long r6 = r11.getOtherInfo().uid;
        c r13 = (c) ServiceManagerProxy.getService(c.class);
        Intrinsics.checkNotNullExpressionValue(r12, "gid");
        Intrinsics.checkNotNullExpressionValue(r3, "pkId");
        r13.ch(r12, r3, r4, r6);
        if (r0 != null) goto L5;
    L7:
        final boolean r1 = false;
    L8:
        final boolean r2 = ((v) ServiceManagerProxy.getService(v.class)).gf(r0);
        r13.sE(new PkGamePlayer_ToolsKt$addToolsEntry$1(r12, r1, r2, r10));
        return;
    L5:
        if ((r0.getExtendValue("coin_grade", null) instanceof CoinGradeInfo) == false) goto L7;
        r1 = true;
        goto L8
    }
}
