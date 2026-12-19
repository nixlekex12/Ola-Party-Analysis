package com.yy.hiyo.component.publicscreen.transform;

import com.yy.hiyo.channel.base.bean.AssistGameFriendsBean;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.LatentFriendsMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class g0 extends d {
    public g0() {
    }

    private final void g(LatentFriendsMsg r4) {
        r4.setAssistGameFriendsBean((AssistGameFriendsBean) com.yy.base.utils.json.a.j(r4.getSections().get(0).getContent(), AssistGameFriendsBean.class));     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        if (com.yy.base.utils.g.e() == true) goto L10;
        com.yy.base.logger.m.w("LatentFriendsMsgTransform", e.toString(), new Object[0]);
        return;
    L10:
        throw e;
    }

    @Nullable
    public BaseImMsg f(@Nullable String r1, @Nullable BaseImMsg r2) {
        Intrinsics.e(r2);
        LatentFriendsMsg r3 = new LatentFriendsMsg(r2);
        g(r3);
        return r3;
    }
}
