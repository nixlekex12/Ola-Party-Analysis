package com.yy.hiyo.game.framework.module.common.comhandlers;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.hiyo.game.utils.JsonParam;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class x1 implements IGameCallAppHandler {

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

    public x1() {
    }

    public static /* synthetic */ void a(Object r0, IComGameCallAppCallBack r1) {
        b(r0, r1);
    }

    private static final void b(Object r2, IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r3, "$callback");
        String r4 = com.yy.base.utils.json.a.f((String) r2).optString(RemoteMessageConst.Notification.URL);
        if (r4 != null) goto L5;
    L8:
        boolean r0 = true;
    L9:
        if (r0 == false) goto L13;
        JsonParam<?> r5 = JsonParam.Companion.b(-1, "empty url");
    L11:
        r3.callGame(r5);
        return;
    L13:
        ((com.yy.appbase.service.i0) ServiceManagerProxy.c().U(com.yy.appbase.service.i0.class)).nO(r4);
        r5 = JsonParam.Companion.c("");
        goto L11
    L5:
        if (r4.length() == 0) goto L8;
        r0 = false;
        goto L9
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(final E r4, @NotNull final IComGameCallAppCallBack r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        com.yy.base.logger.m.l("UriStringHandler", "callApp json:%s", new Object[]{r4});
        if ((r4 instanceof String) == false) goto L6;
        com.yy.base.taskexecutor.u.q(new w1(r4, r5));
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
        return "hg.handleUri";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getTypeCallback() {
        return "hg.handleUri.callback";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return IGameCallAppHandler.DefaultImpls.isBypass(this);
    }
}
