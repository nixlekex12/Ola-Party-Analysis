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
public final class DressCheckUserHandler extends com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a {

    @NotNull
    private final VirtualSceneMvpContext b;

    public final class a {

        @SerializedName("uid")
        private long a;

        @SerializedName("check_paid")
        private boolean b;

        @SerializedName("check_new")
        private boolean c;

        public final boolean a() {
            return this.c;
        }

        public final boolean b() {
            return this.b;
        }

        public final long c() {
            return this.a;
        }
    }

    public final class b {

        @SerializedName("code")
        private int a;

        @SerializedName(RemoteMessageConst.MessageBody.MSG)
        @NotNull
        private String b;

        @SerializedName("isPaid")
        private boolean c;

        @SerializedName("isNew")
        private boolean d;
        final /* synthetic */ DressCheckUserHandler e;

        public b(DressCheckUserHandler r1) {
            this.e = r1;
            this.b = "";
        }

        public final void a(int r1) {
            this.a = r1;
        }

        public final void b(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.b = r2;
        }

        public final void c(boolean r1) {
            this.d = r1;
        }

        public final void d(boolean r1) {
            this.c = r1;
        }
    }

    public DressCheckUserHandler(@NotNull VirtualSceneMvpContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super(r2);
        this.b = r2;
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a
    public void a(@NotNull String r17, @NotNull final IComGameCallAppCallBack r18) {
        Intrinsics.checkNotNullParameter(r17, "reqJson");
        Intrinsics.checkNotNullParameter(r18, "callback");
        if (this.b.isDestroy() == false) goto L6;
        m.d("DressCheckUserHandler", "download resource isDestroy", new Object[0]);
        return;
    L6:
        m.l("DressCheckUserHandler", "callApp reqJson: " + r17, new Object[0]);
        final b r3 = new b(this);
        if (TextUtils.isEmpty(r17) == false) goto L11;
        r3.a(-1);
        r3.b("paramJson is empty");
        r18.callGame(com.yy.base.utils.json.a.o(r3));
        return;
    L11:
        if (g.N(com.yy.base.g.b) == true) goto L19;
        ToastUtils.q(com.yy.base.g.b, x0.k(R.string.check_network_and_retry), 0);
        r3.a(-2);
        r3.b("network unavailable");
        r18.callGame(com.yy.base.utils.json.a.o(r3));
        return;
    L19:
        a r0 = (a) com.yy.base.utils.json.a.j(r17, a.class);     // Catch: Exception -> L16
        ((com.duowan.hiyo.dress.base.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class)).c2(new com.duowan.hiyo.dress.base.bean.b(r0.c(), r0.b(), r0.a(), false, false, 24, null), new DressCheckUserHandler$callApp$1(r3, r18));     // Catch: Exception -> L16
        return;
    L16:
        e = move-exception;
        StringBuilder r5 = new StringBuilder();
        r5.append("e: ");
        e.printStackTrace();
        r5.append(Unit.a);
        m.d("DressCheckUserHandler", r5.toString(), new Object[0]);
        r3.a(-3);
        r3.b("unknow error");
        r18.callGame(com.yy.base.utils.json.a.o(r3));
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
        return "hg.dressCheckUser";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.dressCheckUser.callback";
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a, com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return true;
    }
}
