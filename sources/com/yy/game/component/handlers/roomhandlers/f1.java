package com.yy.game.component.handlers.roomhandlers;

import com.yy.appbase.service.cocosproxy.CocosProxyType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class f1 extends a {
    public f1(@NotNull com.yy.hiyo.game.service.x r2) {
        Intrinsics.checkNotNullParameter(r2, "playerCallback");
        super(r2);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEvent() {
        return CocosProxyType.shareCurrentChannelToUser;
    }

    @Override // com.yy.game.component.handlers.roomhandlers.a, com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getType() {
        return "hg.shareCurrentChannelToUser";
    }
}
