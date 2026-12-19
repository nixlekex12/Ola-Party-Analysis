package com.yy.game.gamemodule.pkgame;

import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.hiyo.voice.base.roomvoice.AbsVoiceRoom;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends com.yy.hiyo.game.framework.msg.controller.c {

    @NotNull
    private final a d;

    public interface a extends com.yy.hiyo.game.service.b {
        void H(@NotNull String r1);

        void MJ(int r1, int r2);

        void V5();

        void f4(@NotNull String r1);

        @NotNull
        com.yy.hiyo.voice.base.roomvoice.e<AbsVoiceRoom> g8();
    }

    public b(@NotNull com.yy.framework.core.m r2, @NotNull com.yy.hiyo.game.service.c r3, @NotNull a r4) {
        Intrinsics.checkNotNullParameter(r2, "env");
        Intrinsics.checkNotNullParameter(r3, "iCocosProxyService");
        Intrinsics.checkNotNullParameter(r4, "iPkGameCallBack");
        super(r2, r3);
        this.d = r4;
    }

    @Override // com.yy.hiyo.game.base.module.ISupportHandler
    @NotNull
    public IGameCallAppHandler[] getSupportHandler() {
        return new IGameCallAppHandler[]{new com.yy.game.module.jscallappmodule.handlers.pkhandlers.b(this.d), new com.yy.game.module.jscallappmodule.handlers.pkhandlers.e(this.d), new com.yy.game.module.jscallappmodule.handlers.pkhandlers.f(this.d), new com.yy.game.module.jscallappmodule.handlers.pkhandlers.a(this.d), new com.yy.game.module.jscallappmodule.handlers.pkhandlers.d(this.d), new com.yy.game.module.jscallappmodule.handlers.pkhandlers.c(this.d)};
    }
}
