package com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.dressup;

import android.text.TextUtils;
import com.duowan.hiyo.virtualscene.core.VirtualSceneMvpContext;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.network.g;
import com.yy.base.utils.x0;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class a extends com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a {

    @NotNull
    private final VirtualSceneMvpContext b;

    /* JADX INFO: renamed from: com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.dressup.a$a, reason: collision with other inner class name */
    public final class C0286a {

        @SerializedName("containList")
        private boolean a;
        final /* synthetic */ a b;

        public C0286a(a r1) {
            this.b = r1;
        }

        public final void a(boolean r1) {
            this.a = r1;
        }
    }

    public final class b {

        @SerializedName("code")
        private int a;

        @SerializedName(RemoteMessageConst.MessageBody.MSG)
        @NotNull
        private String b;

        @SerializedName(RemoteMessageConst.DATA)
        @Nullable
        private C0286a c;
        final /* synthetic */ a d;

        public b(a r1) {
            this.d = r1;
            this.b = "";
        }

        public final void a(int r1) {
            this.a = r1;
        }

        public final void b(@Nullable C0286a r1) {
            this.c = r1;
        }

        public final void c(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.b = r2;
        }
    }

    public a(@NotNull VirtualSceneMvpContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super(r2);
        this.b = r2;
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a
    public void a(@NotNull String r6, @NotNull IComGameCallAppCallBack r7) {
        Intrinsics.checkNotNullParameter(r6, "reqJson");
        Intrinsics.checkNotNullParameter(r7, "callback");
        if (this.b.isDestroy() == false) goto L6;
        m.d("DressCheckUserHandler", "isDestroy", new Object[0]);
        return;
    L6:
        m.l("DressCheckUserHandler", "callApp reqJson: " + r6, new Object[0]);
        b r0 = new b(this);
        if (TextUtils.isEmpty(r6) == false) goto L11;
        r0.a(-1);
        r0.c("paramJson is empty");
        r7.callGame(com.yy.base.utils.json.a.o(r0));
        return;
    L11:
        if (g.N(com.yy.base.g.b) == true) goto L19;
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.check_network_and_retry), 0);
        r0.a(-2);
        r0.c("network unavailable");
        r7.callGame(com.yy.base.utils.json.a.o(r0));
        return;
    L19:
        C0286a r8 = new C0286a(this);     // Catch: Exception -> L16
        r8.a(((com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class)).TG());     // Catch: Exception -> L16
        r0.b(r8);     // Catch: Exception -> L16
        r7.callGame(com.yy.base.utils.json.a.o(r0));     // Catch: Exception -> L16
        return;
    L16:
        e = move-exception;
        StringBuilder r3 = new StringBuilder();
        r3.append("e: ");
        e.printStackTrace();
        r3.append(Unit.a);
        m.d("DressCheckUserHandler", r3.toString(), new Object[0]);
        r0.a(-3);
        r0.c("unknow error");
        r7.callGame(com.yy.base.utils.json.a.o(r0));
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
        return "hg.dressCheckRecommendList";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.dressCheckRecommendList.callback";
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a, com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return true;
    }
}
