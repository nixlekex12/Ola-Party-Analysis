package com.yy.game.game_open;

import com.yy.framework.core.m;
import com.yy.hiyo.game.base.module.ISupportHandler;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends com.yy.hiyo.game.framework.msg.controller.c {

    @Nullable
    private final ISupportHandler d;

    public a(@NotNull m r2, @NotNull com.yy.hiyo.game.service.c r3, @Nullable ISupportHandler r4) {
        Intrinsics.checkNotNullParameter(r2, "env");
        Intrinsics.checkNotNullParameter(r3, "iCocosProxyService");
        super(r2, r3);
        this.d = r4;
    }

    @Override // com.yy.hiyo.game.base.module.ISupportHandler
    @NotNull
    public IGameCallAppHandler[] getSupportHandler() {
        ISupportHandler r0 = this.d;
        if (r0 == null) goto L7;
        IGameCallAppHandler[] r1 = r0.getSupportHandler();
        if (r1 == null) goto L7;
        return r1;
    L7:
        return new IGameCallAppHandler[0];
    }
}
