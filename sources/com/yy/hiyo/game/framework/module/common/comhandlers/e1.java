package com.yy.hiyo.game.framework.module.common.comhandlers;

import com.huawei.hms.adapter.internal.CommonCode;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class e1 implements IGameCallAppHandler {

    @NotNull
    private final com.yy.hiyo.game.service.b a;

    public static final class a implements com.yy.hiyo.wallet.base.revenue.consume.c<com.yy.hiyo.wallet.base.revenue.consume.b> {
        final /* synthetic */ IComGameCallAppCallBack a;

        a(IComGameCallAppCallBack r1) {
            this.a = r1;
        }

        public void a(@Nullable com.yy.hiyo.wallet.base.revenue.consume.b r4) {
            com.yy.base.logger.m.l("BaseGameCallAppController", "handleRequestPayment success:%s", new Object[]{r4});
            HashMap r5 = new HashMap();
            r5.put("errCode", 0);
            r5.put("errMsg", "success");
            this.a.callGame(r5);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.consume.c
        public /* bridge */ /* synthetic */ void b(com.yy.hiyo.wallet.base.revenue.consume.b r1) {
            a(r1);
        }

        @Override // com.yy.hiyo.wallet.base.revenue.consume.c
        public void onFailed(int r4, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
            com.yy.base.logger.m.l("BaseGameCallAppController", "handleRequestPayment fail: code:%d, msg:%s", new Object[]{Integer.valueOf(r4), r5});
            HashMap r0 = new HashMap();
            r0.put("errCode", Integer.valueOf(r4));
            r0.put("errMsg", r5);
            this.a.callGame(r0);
        }
    }

    public e1(@NotNull com.yy.hiyo.game.service.b r2) {
        Intrinsics.checkNotNullParameter(r2, "iBasePlayGameCallback");
        this.a = r2;
    }

    private final void a(Map<String, ? extends Object> r5, IComGameCallAppCallBack r6) {
        com.yy.hiyo.wallet.base.revenue.consume.a.b r0 = com.yy.hiyo.wallet.base.revenue.consume.a.h().i(this.a.yG().gid);
        Object r1 = r5.get(CommonCode.MapKey.TRANSACTION_ID);
        Intrinsics.f(r1, "null cannot be cast to non-null type kotlin.String");
        com.yy.hiyo.wallet.base.revenue.consume.a r7 = r0.j((String) r1).l(com.yy.base.utils.p1.N(String.valueOf(r5.get("item_id")))).m("" + r5.get("openid")).n("" + r5.get("pageId")).k(this.a.yG().gid).h();
        com.yy.appbase.service.c0 r2 = ServiceManagerProxy.d();
        if (r2 == null) goto L8;
        com.yy.hiyo.wallet.base.j r3 = (com.yy.hiyo.wallet.base.j) r2.U(com.yy.hiyo.wallet.base.j.class);
        if (r3 == null) goto L9;
        r3.G9(this.a.getContext(), r7, new a(r6));
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r2, @NotNull IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        if ((r2 instanceof Map) == false) goto L11;
        a((Map) r2, r3);     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        com.yy.base.logger.m.d("RequestPaymentHandler", "e:" + e, new Object[0]);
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
        return "hg.requestPayment";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.requestPayment";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return IGameCallAppHandler.DefaultImpls.isBypass(this);
    }
}
