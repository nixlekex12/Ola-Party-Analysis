package com.yy.hiyo.component.publicscreen.transform;

import com.yy.hiyo.channel.base.bean.TeamUpGameInfoBean;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.TeamUpGameCardMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class z0 extends d {
    public z0() {
    }

    private final void g(TeamUpGameCardMsg r4) {
        r4.setTeamUpInfoBean((TeamUpGameInfoBean) com.yy.base.utils.json.a.j(r4.getSections().get(0).getContent(), TeamUpGameInfoBean.class));     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        if (com.yy.base.utils.g.e() == true) goto L10;
        com.yy.base.logger.m.w("TeamUpGameCardMsgTransform", e.toString(), new Object[0]);
        return;
    L10:
        throw e;
    }

    @Nullable
    public BaseImMsg f(@Nullable String r1, @Nullable BaseImMsg r2) {
        Intrinsics.e(r2);
        TeamUpGameCardMsg r3 = new TeamUpGameCardMsg(r2);
        g(r3);
        return r3;
    }
}
