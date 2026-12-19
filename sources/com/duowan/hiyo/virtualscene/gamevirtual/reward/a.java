package com.duowan.hiyo.virtualscene.gamevirtual.reward;

import com.duowan.hiyo.virtualscene.core.VirtualSceneMvpContext;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.logger.m;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class a extends com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a {

    @NotNull
    private final VirtualSceneMvpContext b;

    @NotNull
    private final String c;

    public a(@NotNull VirtualSceneMvpContext r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, "sessionId");
        super(r2);
        this.b = r2;
        this.c = r3;
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a
    public void a(@NotNull String r6, @NotNull IComGameCallAppCallBack r7) {
        Intrinsics.checkNotNullParameter(r6, "reqJson");
        Intrinsics.checkNotNullParameter(r7, "callback");
        m.l("GameRewardBoxFinishHandler", "reqJson: " + r6, new Object[0]);
        ((anchoract.a) ServiceManagerProxy.getService(anchoract.a.class)).UM(com.yy.base.utils.json.a.f(r6).optInt("state", -1));     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        m.l("GameRewardBoxFinishHandler", "reqJson: " + r6 + " e: " + e, new Object[0]);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEvent() {
        return null;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEventCallback() {
        return null;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getType() {
        return "hg.rewardBoxEvent";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return null;
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a, com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return true;
    }
}
