package com.yy.hiyo.game.framework.module.common.comhandlers;

import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class q1 implements IGameCallAppHandler {

    @NotNull
    private final String a;

    public q1() {
        this.a = "UnzipHandler";
    }

    public static /* synthetic */ void a(Object r0, IComGameCallAppCallBack r1, q1 r2) {
        b(r0, r1, r2);
    }

    private static final void b(Object r6, IComGameCallAppCallBack r7, q1 r8) {
        Intrinsics.checkNotNullParameter(r7, "$callback");
        Intrinsics.checkNotNullParameter(r8, "this$0");
        JSONObject r9 = com.yy.base.utils.json.a.f((String) r6);     // Catch: Exception -> L9
        boolean r10 = com.yy.base.utils.w1.K0(r9.optString("zipPath"), r9.optString("dstPath"), r9.optBoolean("isDelete", true));     // Catch: Exception -> L9
        JSONObject r3 = com.yy.base.utils.json.a.e();     // Catch: Exception -> L9
        if (r10 == false) goto L6;
        r3.put("code", 0);     // Catch: Exception -> L9
    L7:
        r7.callGame(r3.toString());     // Catch: Exception -> L9
        return;
    L6:
        r3.put("code", 1);     // Catch: Exception -> L9
    L9:
        e = move-exception;
        JSONObject r4 = com.yy.base.utils.json.a.e();
        r4.put("code", 1);
        r7.callGame(r4.toString());
        com.yy.base.logger.m.d(r8.a, "unzip error" + e, new Object[0]);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(final E r2, @NotNull final IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        if ((r2 instanceof String) == false) goto L6;
        com.yy.base.taskexecutor.u.q(new p1(r2, r3, this));
        return;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEvent() {
        return CocosProxyType.unzipFile;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEventCallback() {
        return CocosProxyType.unzipFileCallback;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public int getPriority() {
        return IGameCallAppHandler.DefaultImpls.getPriority(this);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getType() {
        return "hg.unzipFile";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.unzipFile";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return IGameCallAppHandler.DefaultImpls.isBypass(this);
    }
}
