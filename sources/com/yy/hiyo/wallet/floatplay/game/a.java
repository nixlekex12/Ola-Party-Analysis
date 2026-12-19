package com.yy.hiyo.wallet.floatplay.game;

import com.yy.hiyo.game.base.module.ISupportHandler;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements ISupportHandler {

    @NotNull
    private final k a;

    public a(@NotNull k r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.a = r2;
    }

    @Override // com.yy.hiyo.game.base.module.ISupportHandler
    @NotNull
    public IGameCallAppHandler[] getSupportHandler() {
        return new IGameCallAppHandler[]{new com.yy.hiyo.wallet.floatplay.game.event.d(this.a), new com.yy.hiyo.wallet.floatplay.game.event.c(this.a)};
    }
}
