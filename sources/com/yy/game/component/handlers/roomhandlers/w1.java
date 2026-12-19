package com.yy.game.component.handlers.roomhandlers;

import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class w1 implements IGameCallAppHandler {

    @NotNull
    private final com.yy.hiyo.game.service.x a;

    public w1(@NotNull com.yy.hiyo.game.service.x r2) {
        Intrinsics.checkNotNullParameter(r2, "playerCallback");
        this.a = r2;
    }

    @Nullable
    public Void a() {
        return null;
    }

    @Nullable
    public Void b() {
        return null;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r1, @NotNull IComGameCallAppCallBack r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        com.yy.hiyo.game.service.callback.t r3 = this.a.getRoomGameBridge();
        if (r3 == null) goto L10;
        com.yy.hiyo.game.service.callback.interactiveGame.a r4 = r3.o0();
        if (r4 == null) goto L11;
        com.yy.hiyo.game.service.callback.interactiveGame.b r5 = r4.Pa();
        if (r5 == null) goto L12;
        r5.S7(r2);
        return;
    L12:
        return;
    L11:
        return;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public /* bridge */ /* synthetic */ CocosProxyType getEvent() {
        return (CocosProxyType) a();
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public /* bridge */ /* synthetic */ CocosProxyType getEventCallback() {
        return (CocosProxyType) b();
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public int getPriority() {
        return IGameCallAppHandler.DefaultImpls.getPriority(this);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getType() {
        return "hg.isPlayController";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getTypeCallback() {
        return "hg.isPlayController.callback";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return true;
    }
}
