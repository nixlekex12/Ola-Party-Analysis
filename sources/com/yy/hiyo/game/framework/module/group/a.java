package com.yy.hiyo.game.framework.module.group;

import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a implements IGameCallAppHandler {

    @NotNull
    private g a;

    public a(@NotNull g r2) {
        Intrinsics.checkNotNullParameter(r2, "mGameGroupCallback");
        this.a = r2;
    }

    public abstract void a();

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public int getPriority() {
        return IGameCallAppHandler.DefaultImpls.getPriority(this);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return IGameCallAppHandler.DefaultImpls.isBypass(this);
    }
}
