package com.yy.hiyo.component.publicscreen.transform;

import com.yy.hiyo.channel.base.bean.TeamUpInfoBean;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.JoinTeamUpMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class d0 extends d {
    public d0() {
    }

    private final void g(JoinTeamUpMsg r4) {
        r4.setTeamUpInfoBean((TeamUpInfoBean) com.yy.base.utils.json.a.j(r4.getSections().get(0).getContent(), TeamUpInfoBean.class));     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        if (com.yy.base.utils.g.e() == true) goto L10;
        com.yy.base.logger.m.w("JoinTeamUpMsgTransform", e.toString(), new Object[0]);
        return;
    L10:
        throw e;
    }

    @Nullable
    public BaseImMsg f(@Nullable String r1, @Nullable BaseImMsg r2) {
        Intrinsics.e(r2);
        JoinTeamUpMsg r3 = new JoinTeamUpMsg(r2);
        g(r3);
        return r3;
    }
}
