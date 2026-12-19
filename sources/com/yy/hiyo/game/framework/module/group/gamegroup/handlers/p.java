package com.yy.hiyo.game.framework.module.group.gamegroup.handlers;

import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class p extends c {

    @NotNull
    private final com.yy.hiyo.mvp.base.j.a<com.yy.hiyo.channel.base.bean.q> f;

    public p() {
        this.f = new o(this);
    }

    public static /* synthetic */ void s(p r0, com.yy.hiyo.channel.base.bean.q r1) {
        t(r0, r1);
    }

    private static final void t(p r2, com.yy.hiyo.channel.base.bean.q r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        int r0 = r3.b;
        if (r0 != com.yy.hiyo.channel.base.bean.q.b.e) goto L7;
        Object r4 = r3.c.a;
        String r1 = "onUserOnline";
    L5:
        r2.m(r1, r4);
        return;
    L7:
        if (r0 != com.yy.hiyo.channel.base.bean.q.b.f) goto L10;
        r4 = r3.c.b;
        r1 = "onUserOffline";
        goto L5
    }

    @Override // com.yy.hiyo.game.framework.module.group.gamegroup.handlers.c, com.yy.hiyo.game.framework.module.group.gamegroup.interfaces.b
    public void deInit() {
        super.deInit();
        com.yy.hiyo.channel.base.service.j r0 = f();
        if (r0 == null) goto L6;
        r0.e3(this.f);
        return;
    }

    @Override // com.yy.hiyo.game.framework.module.group.gamegroup.handlers.c
    public void k(@NotNull HashSet<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "mHandlerUris");
    }

    @Override // com.yy.hiyo.game.framework.module.group.gamegroup.handlers.c
    public void q() {
        super.q();
        com.yy.hiyo.channel.base.service.j r0 = f();
        if (r0 == null) goto L6;
        r0.k3(this.f);
        return;
    }

    @Override // com.yy.hiyo.game.framework.module.group.gamegroup.handlers.c
    public void r(@Nullable String r1, @Nullable String r2, @NotNull com.yy.hiyo.game.framework.module.group.gamegroup.e r3) {
        Intrinsics.checkNotNullParameter(r3, "groupRequestHandler");
    }
}
