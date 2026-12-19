package com.yy.hiyo.game.framework.module.common.comhandlers;

import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class b0 implements IGameCallAppHandler {

    @NotNull
    private final com.yy.hiyo.game.service.b a;

    @NotNull
    private final String b;

    public b0(@NotNull com.yy.hiyo.game.service.b r2) {
        Intrinsics.checkNotNullParameter(r2, "iBasePlayGameCallback");
        this.a = r2;
        this.b = "HiddoGroupRportHandler";
    }

    public static /* synthetic */ void a(b0 r0, IComGameCallAppCallBack r1) {
        b(r0, r1);
    }

    private static final void b(b0 r3, IComGameCallAppCallBack r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$callback");
        JSONObject r0 = com.yy.base.utils.json.a.e();
        r0.put("gameVersion", r3.a.s().getGameInfo().getModulerVer());     // Catch: Throwable -> L9 Exception -> L14
        r0.put("wsType", r3.a.s().getGameInfo().getSocketType());     // Catch: Throwable -> L9 Exception -> L14
        r0.put("gameId", r3.a.s().getGameInfo().gid);     // Catch: Throwable -> L9 Exception -> L14
        com.yy.hiyo.game.service.bean.c r5 = r3.a.o2();     // Catch: Throwable -> L9 Exception -> L14
        if (r5 == null) goto L6;
        String r6 = r5.a();     // Catch: Throwable -> L9 Exception -> L14
    L7:
        r0.put("wsDomin", com.yy.base.utils.t1.d(r6));     // Catch: Throwable -> L9 Exception -> L14
        goto L12
    L6:
        r6 = null;
    L9:
        th = move-exception;
        r4.callGame(r0.toString());
        throw th;
    L12:
        r4.callGame(r0.toString());
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r2, @NotNull final IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        if ((r2 instanceof String) == false) goto L6;
        com.yy.base.taskexecutor.u.q(new a0(this, r3));
        return;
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
    public int getPriority() {
        return IGameCallAppHandler.DefaultImpls.getPriority(this);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getType() {
        return "hg.getGameInfo";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.getGameInfo.callback";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return IGameCallAppHandler.DefaultImpls.isBypass(this);
    }
}
