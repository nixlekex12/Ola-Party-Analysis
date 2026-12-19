package com.yy.game.module.jscallappmodule.handlers.pkhandlers;

import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements IGameCallAppHandler {

    @NotNull
    private final com.yy.game.gamemodule.pkgame.b.a a;

    public a(@NotNull com.yy.game.gamemodule.pkgame.b.a r2) {
        Intrinsics.checkNotNullParameter(r2, "iPkGameCallAppCallback");
        this.a = r2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r3, @NotNull IComGameCallAppCallBack r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        int r0 = 1001;
        int r1 = 1005;
        if ((r3 instanceof String) == false) goto L5;
        JSONObject r5 = com.yy.base.utils.json.a.f((String) r3);
        r1 = r5.optInt("exitCode", 1005);
        r0 = r5.optInt("exitCode", 1001);
    L5:
        this.a.MJ(r1, r0);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public CocosProxyType getEvent() {
        return CocosProxyType.gameForceExit;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEventCallback() {
        return null;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public int getPriority() {
        return IGameCallAppHandler.DefaultImpls.getPriority(this);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getType() {
        return "hg.pkExit";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getTypeCallback() {
        return "";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return IGameCallAppHandler.DefaultImpls.isBypass(this);
    }
}
