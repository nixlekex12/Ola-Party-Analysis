package com.yy.hiyo.component.publicscreen.transform;

import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.ChannelActivityCardMsg;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.callact.ActMsg;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class y extends d {
    public y() {
    }

    private final void g(ChannelActivityCardMsg r4) {
        r4.setChannelActivityBean((ActMsg) com.yy.base.utils.json.a.j(r4.getSections().get(0).getContent(), ActMsg.class));     // Catch: Exception -> L5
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
        ChannelActivityCardMsg r3 = new ChannelActivityCardMsg(r2);
        g(r3);
        return r3;
    }
}
