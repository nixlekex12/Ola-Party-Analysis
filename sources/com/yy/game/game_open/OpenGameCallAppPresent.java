package com.yy.game.game_open;

import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.hiyo.game.framework.core.base.BaseGamePresenter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class OpenGameCallAppPresent extends BaseGamePresenter {

    @NotNull
    private final com.yy.game.game_open.handler.a i;

    @Nullable
    private b j;

    public OpenGameCallAppPresent() {
        this.i = new com.yy.game.game_open.handler.a();
    }

    @Override // com.yy.hiyo.game.framework.core.base.BaseGamePresenter, com.yy.hiyo.game.base.module.ISupportHandler
    @NotNull
    public IGameCallAppHandler[] getSupportHandler() {
        return new IGameCallAppHandler[]{this.i, new com.yy.game.game_open.handler.b()};
    }

    public final void kf(@Nullable b r2) {
        this.i.a(r2);
        this.j = r2;
    }
}
