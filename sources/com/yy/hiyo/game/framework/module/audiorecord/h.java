package com.yy.hiyo.game.framework.module.audiorecord;

import com.yy.framework.core.m;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.hiyo.game.framework.module.audiorecord.audiohandlers.j;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class h extends com.yy.hiyo.game.framework.msg.controller.c {

    @NotNull
    private final m d;

    @NotNull
    private com.yy.hiyo.game.framework.msg.controller.a f;

    @NotNull
    private final g g;

    public h(@NotNull m r2, @NotNull com.yy.hiyo.game.service.c r3, @NotNull com.yy.hiyo.game.framework.msg.controller.a r4) {
        Intrinsics.checkNotNullParameter(r2, "env");
        Intrinsics.checkNotNullParameter(r3, "iCocosProxyService");
        Intrinsics.checkNotNullParameter(r4, "notify");
        super(r2, r3);
        this.d = r2;
        this.f = r4;
        this.g = new g(r2, r4);
    }

    @Override // com.yy.hiyo.game.base.module.ISupportHandler
    @NotNull
    public IGameCallAppHandler[] getSupportHandler() {
        return new IGameCallAppHandler[]{new com.yy.hiyo.game.framework.module.audiorecord.audiohandlers.g(this.g), new com.yy.hiyo.game.framework.module.audiorecord.audiohandlers.b(this.g), new com.yy.hiyo.game.framework.module.audiorecord.audiohandlers.i(this.g), new j(this.g), new com.yy.hiyo.game.framework.module.audiorecord.audiohandlers.e(this.g), new com.yy.hiyo.game.framework.module.audiorecord.audiohandlers.d(this.g), new com.yy.hiyo.game.framework.module.audiorecord.audiohandlers.f(this.g), new com.yy.hiyo.game.framework.module.audiorecord.audiohandlers.h(this.g), new com.yy.hiyo.game.framework.module.audiorecord.audiohandlers.c(this.g), new com.yy.hiyo.game.framework.module.audiorecord.audiohandlers.a(this.g)};
    }

    @Override // com.yy.hiyo.game.framework.msg.controller.c
    public void tO() {
        super.tO();
        this.g.destroy();
    }
}
