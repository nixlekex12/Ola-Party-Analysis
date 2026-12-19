package com.yy.hiyo.share.hagoshare.selectpage.main.domain;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.bean.MyChannelControlConfig;
import com.yy.hiyo.channel.base.l;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class b {
    public b() {
    }

    public static /* synthetic */ void a(com.yy.base.callback.a r0, MyChannelControlConfig r1) {
        c(r0, r1);
    }

    private static final void c(com.yy.base.callback.a r1, MyChannelControlConfig r2) {
        Intrinsics.checkNotNullParameter(r1, "$callback");
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.canCreateChannel == false) goto L15;
        String r3 = r2.channelId;
        if (r3 != null) goto L9;
    L12:
        boolean r4 = true;
    L13:
        if (r4 == false) goto L15;
        Boolean r5 = Boolean.TRUE;
    L16:
        r1.onResponse(r5);
        return;
    L9:
        if (r3.length() == 0) goto L12;
        r4 = false;
    L15:
        r5 = Boolean.FALSE;
        goto L16
    }

    public final void b(@NotNull final com.yy.base.callback.a<Boolean> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        ((l) ServiceManagerProxy.c().U(l.class)).SJ(new a(r3));
    }
}
