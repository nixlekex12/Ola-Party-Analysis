package com.yy.hiyo.component.publicscreen.transform;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.TeamUpCodeMsg;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class y0 extends d {
    public y0() {
    }

    private final void g(TeamUpCodeMsg r4) {
        r4.setBean((com.yy.hiyo.component.publicscreen.msg.g) com.yy.base.utils.json.a.j(r4.getSections().get(0).getContent(), com.yy.hiyo.component.publicscreen.msg.g.class));     // Catch: Exception -> L13
        com.yy.hiyo.channel.base.l r1 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);     // Catch: Exception -> L13
        if (r1 == null) goto L10;
        com.yy.hiyo.channel.base.service.j r2 = r1.tm(r4.getCid());     // Catch: Exception -> L13
        if (r2 == null) goto L10;
        h1 r3 = r2.T2();     // Catch: Exception -> L13
        if (r3 == null) goto L10;
        Boolean r5 = Boolean.valueOf(r3.W8());     // Catch: Exception -> L13
    L11:
        r4.setValid(com.yy.appbase.extension.a.a(r5));     // Catch: Exception -> L13
        return;
    L10:
        r5 = null;
    L13:
        e = move-exception;
        if (com.yy.base.utils.g.e() == true) goto L18;
        com.yy.base.logger.m.w("TeamUpCodeMsgTransform", e.toString(), new Object[0]);
        return;
    L18:
        throw e;
    }

    @Nullable
    public BaseImMsg f(@Nullable String r1, @Nullable BaseImMsg r2) {
        Intrinsics.e(r2);
        TeamUpCodeMsg r3 = new TeamUpCodeMsg(r2);
        g(r3);
        return r3;
    }
}
