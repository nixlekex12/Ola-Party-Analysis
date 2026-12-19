package com.yy.hiyo.game.framework.module.common.comhandlers.officialMsg;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.hiyo.game.service.p;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.base.api.subaccount.GetMySubAccountInfoResp;
import net.ihago.base.api.subaccount.PopWindowMode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements IGameCallAppHandler {

    public static final class a implements com.yy.appbase.callback.b<GetMySubAccountInfoResp> {
        final /* synthetic */ b a;
        final /* synthetic */ IComGameCallAppCallBack b;

        a(b r1, IComGameCallAppCallBack r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(GetMySubAccountInfoResp r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            b r5 = this.a;
            IComGameCallAppCallBack r0 = this.b;
            if (r3 != null) goto L5;
            r3 = "";
        L5:
            b.b(r5, r2, r0, r3);
        }

        public void a(@Nullable GetMySubAccountInfoResp r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            String r5 = "";
            int r0 = -1;
            if (r3 != null) goto L6;
            r5 = "can not get account info";
        L12:
            b.b(this.a, r0, this.b, r5);
            return;
        L6:
            if (r3.member.__isDefaultInstance() == true) goto L9;
            r0 = 1003;
            goto L12
        L9:
            if (r3.pop_mode.getValue() != PopWindowMode.NOTHING.getValue()) goto L11;
            r5 = "has not ab permission";
            goto L12
        L11:
            r0 = 1000;
            goto L12
        }
    }

    public b() {
    }

    public static /* synthetic */ void a(int r0, String r1, IComGameCallAppCallBack r2) {
        d(r0, r1, r2);
    }

    public static final /* synthetic */ void b(b r0, int r1, IComGameCallAppCallBack r2, String r3) {
        r0.c(r1, r2, r3);
    }

    private final void c(final int r2, final IComGameCallAppCallBack r3, final String r4) {
        u.q(new com.yy.hiyo.game.framework.module.common.comhandlers.officialMsg.a(r2, r4, r3));
    }

    private static final void d(int r2, String r3, IComGameCallAppCallBack r4) {
        Intrinsics.checkNotNullParameter(r3, "$msg");
        Intrinsics.checkNotNullParameter(r4, "$callback");
        JSONObject r0 = com.yy.base.utils.json.a.e();
        r0.put("code", r2);
        r0.put(RemoteMessageConst.MessageBody.MSG, r3);
        r4.callGame(r0.toString());
    }

    private final void e(String r4, IComGameCallAppCallBack r5) {
        String r6 = com.yy.base.utils.json.a.f(r4).getString("gameId");
        if (p1.G(r6) == false) goto L10;
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L11;
        p r2 = (p) r1.U(p.class);
        if (r2 == null) goto L12;
        Intrinsics.checkNotNullExpressionValue(r6, "gameId");
        r2.zw(r6, new a(this, r5));
        return;
    L12:
        return;
    L11:
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r2, @NotNull IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        if ((r2 instanceof String) == false) goto L6;
        e((String) r2, r3);
        return;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEvent() {
        return CocosProxyType.getGameSubscribeStatus;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEventCallback() {
        return CocosProxyType.getGameSubscribeStatusCallback;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public int getPriority() {
        return IGameCallAppHandler.DefaultImpls.getPriority(this);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getType() {
        return "hg.getGameSubscribeStatus";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.getGameSubscribeStatus.callback";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return IGameCallAppHandler.DefaultImpls.isBypass(this);
    }
}
