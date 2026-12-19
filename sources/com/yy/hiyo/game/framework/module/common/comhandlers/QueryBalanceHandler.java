package com.yy.hiyo.game.framework.module.common.comhandlers;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.hiyo.wallet.base.pay.bean.BalanceResponse;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class QueryBalanceHandler implements IGameCallAppHandler {

    public final class a {

        @SerializedName("code")
        private int a;

        @SerializedName(RemoteMessageConst.MessageBody.MSG)
        @NotNull
        private String b;

        @SerializedName(RemoteMessageConst.DATA)
        @Nullable
        private BalanceResponse c;
        final /* synthetic */ QueryBalanceHandler d;

        public a(QueryBalanceHandler r1) {
            this.d = r1;
            this.b = "";
        }

        public final void a(int r1) {
            this.a = r1;
        }

        public final void b(@Nullable BalanceResponse r1) {
            this.c = r1;
        }

        public final void c(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.b = r2;
        }
    }

    public QueryBalanceHandler() {
    }

    public static final /* synthetic */ void a(QueryBalanceHandler r0, int r1, String r2, IComGameCallAppCallBack r3) {
        r0.c(r1, r2, r3);
    }

    public static final /* synthetic */ void b(QueryBalanceHandler r0, BalanceResponse r1, IComGameCallAppCallBack r2) {
        r0.d(r1, r2);
    }

    private final void c(int r2, String r3, IComGameCallAppCallBack r4) {
        a r0 = new a(this);
        r0.a(r2);
        if (r3 != null) goto L5;
        r3 = "";
    L5:
        r0.c(r3);
        r4.callGame(com.yy.base.utils.json.a.o(r0));
    }

    private final void d(BalanceResponse r3, IComGameCallAppCallBack r4) {
        a r0 = new a(this);
        r0.a(0);
        r0.b(r3);
        r4.callGame(com.yy.base.utils.json.a.o(r0));
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r3, @NotNull final IComGameCallAppCallBack r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == true) goto L6;
        ToastUtils.q(com.yy.base.g.b, com.yy.base.utils.x0.k(R.string.check_network_and_retry), 0);
        c(-2, "network unavailable", r4);
        return;
    L6:
        com.yy.appbase.service.c0 r5 = ServiceManagerProxy.d();
        Intrinsics.e(r5);
        ((com.yy.hiyo.wallet.base.m) r5.U(com.yy.hiyo.wallet.base.m.class)).Sf().forceReq().a(new QueryBalanceHandler$callApp$1$1(this, r4)).a(new QueryBalanceHandler$callApp$1$2(this, r4));
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEvent() {
        return CocosProxyType.queryBalance;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEventCallback() {
        return CocosProxyType.onQueryBalanceCallback;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public int getPriority() {
        return IGameCallAppHandler.DefaultImpls.getPriority(this);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getType() {
        return "hg.queryBalance";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.queryBalance.callback";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return true;
    }
}
