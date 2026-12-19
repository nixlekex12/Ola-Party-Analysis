package com.yy.hiyo.component.publicscreen.transform;

import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.GameRankMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class x extends d {
    public x() {
    }

    private final void g(GameRankMsg r4) {
        r4.setBean((com.yy.hiyo.component.publicscreen.msg.b) com.yy.base.utils.json.a.j(r4.getSections().get(0).getContent(), com.yy.hiyo.component.publicscreen.msg.b.class));     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        if (com.yy.base.utils.g.e() == true) goto L10;
        com.yy.base.logger.m.w("GameRankMsgTransform", e.toString(), new Object[0]);
        return;
    L10:
        throw e;
    }

    @Nullable
    public BaseImMsg f(@Nullable String r1, @Nullable BaseImMsg r2) {
        Intrinsics.e(r2);
        GameRankMsg r3 = new GameRankMsg(r2);
        g(r3);
        return r3;
    }
}
