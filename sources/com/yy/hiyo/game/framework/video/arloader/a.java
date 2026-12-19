package com.yy.hiyo.game.framework.video.arloader;

import com.yy.framework.core.m;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.hiyo.game.framework.video.videohandlers.j;
import com.yy.hiyo.game.framework.video.videohandlers.k;
import com.yy.hiyo.game.framework.video.videohandlers.l;
import com.yy.hiyo.game.framework.video.videohandlers.n;
import com.yy.hiyo.game.framework.video.videohandlers.o;
import com.yy.hiyo.game.framework.video.videohandlers.p;
import com.yy.hiyo.game.framework.video.videohandlers.q;
import com.yy.hiyo.game.framework.video.videohandlers.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends com.yy.hiyo.game.framework.msg.controller.c {

    @NotNull
    private final m d;

    @NotNull
    private final i f;

    public a(@NotNull m r2, @NotNull com.yy.hiyo.game.service.c r3, @NotNull i r4) {
        Intrinsics.checkNotNullParameter(r2, "env");
        Intrinsics.checkNotNullParameter(r3, "iCocosProxyService");
        Intrinsics.checkNotNullParameter(r4, "videoRecorderLoader");
        super(r2, r3);
        this.d = r2;
        this.f = r4;
    }

    @Override // com.yy.hiyo.game.base.module.ISupportHandler
    @NotNull
    public IGameCallAppHandler[] getSupportHandler() {
        return new IGameCallAppHandler[]{new com.yy.hiyo.game.framework.video.videohandlers.m(this.f), new com.yy.hiyo.game.framework.video.videohandlers.e(this.f), new j(this.f), new l(this.f), new r(this.f), new p(this.f), new q(this.f), new com.yy.hiyo.game.framework.video.videohandlers.a(this.f), new com.yy.hiyo.game.framework.video.videohandlers.c(), new com.yy.hiyo.game.framework.video.videohandlers.b(this.f), new com.yy.hiyo.game.framework.video.videohandlers.d(this.f), new n(this.f), new o(this.f), new k(this.f)};
    }
}
