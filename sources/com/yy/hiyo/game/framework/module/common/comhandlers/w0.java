package com.yy.hiyo.game.framework.module.common.comhandlers;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.socialplatformbase.data.BBSShareData;
import com.yy.socialplatformbase.data.ShareData;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.bbs.srv.mgr.SourceType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class w0 implements IGameCallAppHandler {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new a(null);
    }

    public w0() {
    }

    public static /* synthetic */ void a(ShareData r0) {
        d(r0);
    }

    public static /* synthetic */ void b(Object r0) {
        c(r0);
    }

    private static final void c(Object r3) {
        if ((r3 instanceof String) == false) goto L5;
        BBSShareData r0 = (BBSShareData) com.yy.base.utils.json.a.j((String) r3, BBSShareData.class);
        r0.setSourceType(SourceType.GAME_Source.getValue());
        final ShareData r1 = ShareData.builder().k(3).a(r0).b();
        com.yy.base.taskexecutor.u.W(new v0(r1));
    L5:
        com.yy.base.logger.m.l("PostToBBSHandler", "callApp, reqJson=" + r3, new Object[0]);
    }

    private static final void d(ShareData r3) {
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        com.yy.hiyo.share.base.c r1 = (com.yy.hiyo.share.base.c) r0.U(com.yy.hiyo.share.base.c.class);
        if (r1 == null) goto L9;
        r1.IJ(14, r3, null);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(final E r2, @NotNull IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        com.yy.base.taskexecutor.u.q(new u0(r2));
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
        return "hg.postToBBS";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getTypeCallback() {
        return "hg.postToBBS.callback";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return IGameCallAppHandler.DefaultImpls.isBypass(this);
    }
}
