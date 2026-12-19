package com.yy.game.gamemodule.webgame;

import com.yy.game.module.share.CoopGameShareDialogHandler;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.hiyo.game.service.z;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends com.yy.hiyo.game.framework.msg.controller.c {

    @NotNull
    private final IGameCallAppHandler[] d;

    public c(@NotNull com.yy.framework.core.m r3, @NotNull com.yy.hiyo.game.service.c r4, @NotNull z r5) {
        Intrinsics.checkNotNullParameter(r3, "env");
        Intrinsics.checkNotNullParameter(r4, "iCocosProxyService");
        Intrinsics.checkNotNullParameter(r5, "iWebGameCallAppCallback");
        super(r3, r4);
        this.d = new IGameCallAppHandler[]{new b(r5), new com.yy.game.module.jscallappmodule.handlers.webhandler.a(r5), new com.yy.game.module.jscallappmodule.handlers.webhandler.b(r5), new CoopGameShareDialogHandler(r3)};
    }

    @Override // com.yy.hiyo.game.base.module.ISupportHandler
    @NotNull
    public IGameCallAppHandler[] getSupportHandler() {
        return this.d;
    }
}
