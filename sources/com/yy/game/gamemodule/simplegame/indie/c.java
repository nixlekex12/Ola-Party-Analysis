package com.yy.game.gamemodule.simplegame.indie;

import com.yy.framework.core.m;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.hiyo.game.service.bean.j;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends com.yy.hiyo.game.framework.msg.controller.c {

    @NotNull
    private final b d;

    public c(@NotNull m r2, @NotNull com.yy.hiyo.game.service.c r3, @NotNull b r4) {
        Intrinsics.checkNotNullParameter(r2, "env");
        Intrinsics.checkNotNullParameter(r3, "cocosProxyService");
        Intrinsics.checkNotNullParameter(r4, "indieGameCallAppCallback");
        super(r2, r3);
        this.d = r4;
    }

    @Override // com.yy.hiyo.game.base.module.ISupportHandler
    @NotNull
    public IGameCallAppHandler[] getSupportHandler() {
        j r2 = this.d.s();
        Intrinsics.checkNotNullExpressionValue(r2, "indieGameCallAppCallback.gameContext");
        return new IGameCallAppHandler[]{new f(this.d), new com.yy.game.module.jscallappmodule.handlers.indiehandlers.a(this.d), new a(r2)};
    }
}
