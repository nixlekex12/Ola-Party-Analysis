package com.yy.hiyo.game.framework.module.common.comhandlers;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class r0 implements IGameCallAppHandler {

    @NotNull
    private final String a;

    public r0() {
        this.a = "IsSupportRecordHandler";
    }

    public static /* synthetic */ void a(IComGameCallAppCallBack r0) {
        c(r0);
    }

    private final void b(final IComGameCallAppCallBack r4) {
        com.yy.base.logger.m.l(this.a, "isRecordSupport", new Object[0]);
        com.yy.base.taskexecutor.u.q(new q0(r4));
    }

    private static final void c(IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r3, "$callback");
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L7;
        com.yy.hiyo.record.base.b r1 = (com.yy.hiyo.record.base.b) r0.U(com.yy.hiyo.record.base.b.class);
        if (r1 == null) goto L7;
        Integer r2 = Integer.valueOf(r1.BI());
    L8:
        JSONObject r4 = com.yy.base.utils.json.a.e();
        r4.put("support", r2);
        r3.callGame(r4.toString());
        return;
    L7:
        r2 = null;
        goto L8
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r2, @NotNull IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        if ((r2 instanceof String) == false) goto L6;
        b(r3);
        return;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEvent() {
        return CocosProxyType.isRecordSupport;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEventCallback() {
        return CocosProxyType.isRecordCallBack;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public int getPriority() {
        return IGameCallAppHandler.DefaultImpls.getPriority(this);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getType() {
        return "hg.isRecordSupport";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.isRecordSupport.callback";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return IGameCallAppHandler.DefaultImpls.isBypass(this);
    }
}
