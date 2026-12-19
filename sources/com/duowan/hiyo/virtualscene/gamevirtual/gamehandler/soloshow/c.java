package com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.soloshow;

import com.duowan.hiyo.soloshow.base.AvatarPoint;
import com.duowan.hiyo.soloshow.base.e;
import com.duowan.hiyo.virtualscene.core.VirtualSceneMvpContext;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class c extends com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a {

    @NotNull
    private final VirtualSceneMvpContext b;

    @NotNull
    private final String c;

    public c(@NotNull VirtualSceneMvpContext r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, "sessionId");
        super(r2);
        this.b = r2;
        this.c = r3;
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a
    public void a(@NotNull String r4, @NotNull IComGameCallAppCallBack r5) {
        Intrinsics.checkNotNullParameter(r4, "reqJson");
        Intrinsics.checkNotNullParameter(r5, "callback");
        AvatarPoint r6 = ((e) ServiceManagerProxy.getService(e.class)).zl(this.c);
        ImPointPosition r0 = new ImPointPosition();
        if (r6 != null) goto L5;
        r0.setCode(1);
        r0.setMsg("position is null");
    L6:
        r5.callGame(r0);
        return;
    L5:
        r0.getData().setLeft(r6.getLeft());
        r0.getData().setTop(r6.getTop());
        goto L6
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
        return "hg.getImAvatarPosition";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.getImAvatarPosition.callback";
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a, com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return true;
    }
}
