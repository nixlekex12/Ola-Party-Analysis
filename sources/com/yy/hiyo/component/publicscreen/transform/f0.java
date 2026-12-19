package com.yy.hiyo.component.publicscreen.transform;

import com.yy.hiyo.channel.base.bean.LackUserInfoBean;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.LackUserInfoMsg;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class f0 extends d {
    public f0() {
    }

    private final void g(LackUserInfoMsg r4) {
        r4.setLackUserInfoBean((LackUserInfoBean) com.yy.base.utils.json.a.j(r4.getSections().get(0).getContent(), LackUserInfoBean.class));     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        if (com.yy.base.utils.g.e() == true) goto L10;
        com.yy.base.logger.m.w("LackUserInfoMsgTransform", e.toString(), new Object[0]);
        return;
    L10:
        throw e;
    }

    @Nullable
    public BaseImMsg f(@Nullable String r1, @Nullable BaseImMsg r2) {
        Intrinsics.e(r2);
        LackUserInfoMsg r3 = new LackUserInfoMsg(r2);
        g(r3);
        return r3;
    }
}
