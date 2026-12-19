package com.yy.hiyo.game.framework.module.common.comhandlers.officialMsg;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.hiyo.game.service.b0;
import com.yy.hiyo.game.service.p;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements IGameCallAppHandler {

    public static final class a implements b0 {
        final /* synthetic */ d a;
        final /* synthetic */ IComGameCallAppCallBack b;

        a(d r1, IComGameCallAppCallBack r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.game.service.b0
        public void onFailed(int r3, @Nullable String r4) {
            d.b(this.a, r3, this.b, r4);
        }

        @Override // com.yy.hiyo.game.service.b0
        public void onSuccess() {
            d.d(this.a, 0, this.b, null, 4, null);
        }
    }

    public d() {
    }

    public static /* synthetic */ void a(int r0, String r1, IComGameCallAppCallBack r2) {
        e(r0, r1, r2);
    }

    public static final /* synthetic */ void b(d r0, int r1, IComGameCallAppCallBack r2, String r3) {
        r0.c(r1, r2, r3);
    }

    private final void c(final int r2, final IComGameCallAppCallBack r3, final String r4) {
        u.q(new c(r2, r4, r3));
    }

    static /* synthetic */ void d(d r0, int r1, IComGameCallAppCallBack r2, String r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = "";
    L5:
        r0.c(r1, r2, r3);
    }

    private static final void e(int r2, String r3, IComGameCallAppCallBack r4) {
        Intrinsics.checkNotNullParameter(r4, "$callback");
        JSONObject r0 = com.yy.base.utils.json.a.e();
        r0.put("code", r2);
        r0.put(RemoteMessageConst.MessageBody.MSG, r3);
        r4.callGame(r0.toString());
    }

    private final void f(String r6, IComGameCallAppCallBack r7) {
        JSONObject r8 = com.yy.base.utils.json.a.f(r6);
        String r0 = "";
        int r1 = 0;
        String r2 = r8.getString("gameId");     // Catch: Exception -> L8
        Intrinsics.checkNotNullExpressionValue(r2, "jsonObject.getString(\"gameId\")");     // Catch: Exception -> L8
        r1 = r8.getInt("triggerType");     // Catch: Exception -> L6
    L11:
        if (p1.G(r2) == false) goto L22;
        c0 r9 = ServiceManagerProxy.d();
        if (r9 == null) goto L23;
        p r10 = (p) r9.U(p.class);
        if (r10 == null) goto L24;
        r10.Yv(r2, new a(this, r7), r1);
        return;
    L24:
        return;
    L23:
        return;
    L22:
        return;
    L6:
        e = e;
        r0 = r2;
    L9:
        m.d(com.yy.appbase.extensions.b.a(this), "parse Param error: " + e, new Object[0]);
        r2 = r0;
    L8:
        e = e;
        goto L9
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r2, @NotNull IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        if ((r2 instanceof String) == false) goto L6;
        f((String) r2, r3);
        return;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEvent() {
        return CocosProxyType.subscribeOfficialMsg;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEventCallback() {
        return CocosProxyType.subscribeOfficialMsgCallback;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public int getPriority() {
        return IGameCallAppHandler.DefaultImpls.getPriority(this);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getType() {
        return "hg.subscribeGame";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.subscribeGame.callback";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return IGameCallAppHandler.DefaultImpls.isBypass(this);
    }
}
