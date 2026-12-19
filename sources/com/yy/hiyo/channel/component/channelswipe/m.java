package com.yy.hiyo.channel.component.channelswipe;

import android.content.Context;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.mediaservice.c0;
import com.yy.mediaservice.n0;
import com.yy.mediaservice.x;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class m {

    @NotNull
    private final String a;

    @Nullable
    private String b;

    public m() {
        this.a = "PreloadStream";
    }

    public final void a() {
        com.yy.base.logger.m.l(this.a, "destroyPreLoad :null", new Object[0]);
        String r0 = this.b;
        if (r0 == null) goto L9;
        x r1 = (x) ServiceManagerProxy.getService(x.class);
        if (r1 == null) goto L9;
        c0 r2 = x.a.b(r1, r0, false, 2, null);
        if (r2 == null) goto L9;
        r2.destroy();
    L9:
        this.b = null;
    }

    public final void b(@Nullable com.yy.appbase.recommend.bean.c r5, @Nullable Context r6) {
        String r0 = this.b;
        if (r5 == null) goto L5;
        String r1 = r5.getId();
    L7:
        if (Intrinsics.c(r0, r1) == true) goto L19;
        if (r5 == null) goto L20;
        if (r6 != null) goto L11;
        return;
    L11:
        if (com.yy.appbase.account.b.n() <= 0) goto L24;
        a();
        this.b = r5.getId();
        com.yy.base.logger.m.l(this.a, "preloadChannel cid:" + r5.getId(), new Object[0]);
        x r7 = (x) ServiceManagerProxy.c().U(x.class);
        if (r7 == null) goto L22;
        c0 r8 = r7.Y8(r5.getId(), true);
        if (r8 == null) goto L23;
        r8.b(new n0.a().b(com.yy.hiyo.channel.cbase.module.common.d.a.b(com.yy.hiyo.channel.cbase.module.radio.config.d.a.a(false))).d(r5.getMiddlewareInfo()).c(com.yy.hiyo.voice.base.mediav1.protocal.a.a()).a());
        return;
    L23:
        return;
    L22:
        return;
    L24:
        return;
    L20:
        return;
    L19:
        return;
    L5:
        r1 = null;
        goto L7
    }
}
