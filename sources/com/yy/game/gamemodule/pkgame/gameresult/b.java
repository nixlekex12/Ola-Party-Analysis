package com.yy.game.gamemodule.pkgame.gameresult;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    @NotNull
    public static final b a = null;

    static {
        a = new b();
    }

    private b() {
    }

    public final void a(@NotNull String r8, @Nullable com.yy.hiyo.game.service.bean.j r9) {
        Intrinsics.checkNotNullParameter(r8, "reportFunction");
        if (r9 != null) goto L6;
        return;
    L6:
        if (r9.getGameInfo() == null) goto L8;
        String r0 = r9.getGameInfo().gid;
    L9:
        String r2 = r9.getPlayerSessionId();
        if (r9.getOtherUserInfo() == null) goto L12;
        long r3 = r9.getOtherUserInfo().uid;
    L13:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023777").p("function_id", r8).p("gid", r0).p("act_id", "" + r3).p("room_id", r2).q(com.yy.hiyo.game.service.bean.b.a(r9)));
        return;
    L12:
        r3 = 0;
        goto L13
    L8:
        r0 = "";
        goto L9
    }
}
