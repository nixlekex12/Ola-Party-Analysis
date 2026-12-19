package com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.prop;

import android.text.TextUtils;
import com.duowan.hiyo.virtualscene.core.VirtualSceneMvpContext;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.logger.m;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.wallet.base.k;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a {

    @NotNull
    private final VirtualSceneMvpContext b;

    public final class a {

        @SerializedName("openFlash")
        private boolean a;

        public final boolean a() {
            return this.a;
        }
    }

    public final class b {

        @SerializedName("code")
        private int a;

        @SerializedName(RemoteMessageConst.MessageBody.MSG)
        @NotNull
        private String b;
        final /* synthetic */ d c;

        public b(d r1) {
            this.c = r1;
            this.b = "";
        }

        public final void a(int r1) {
            this.a = r1;
        }

        public final void b(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.b = r2;
        }
    }

    public d(@NotNull VirtualSceneMvpContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super(r2);
        this.b = r2;
    }

    private final void b(int r2, String r3, IComGameCallAppCallBack r4) {
        b r0 = new b(this);
        r0.a(r2);
        if (r3 != null) goto L5;
        r3 = "";
    L5:
        r0.b(r3);
        r4.callGame(com.yy.base.utils.json.a.o(r0));
    }

    private final void c(IComGameCallAppCallBack r3) {
        b r0 = new b(this);
        r0.a(0);
        r3.callGame(com.yy.base.utils.json.a.o(r0));
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a
    public void a(@NotNull String r5, @NotNull IComGameCallAppCallBack r6) {
        Intrinsics.checkNotNullParameter(r5, "reqJson");
        Intrinsics.checkNotNullParameter(r6, "callback");
        if (this.b.isDestroy() == false) goto L7;
        m.d("PropFlashHandler", "isDestroy", new Object[0]);
        return;
    L7:
        if (TextUtils.isEmpty(r5) == false) goto L15;
        b(-1, "paramJson is empty", r6);
        return;
    L15:
        a r7 = (a) com.yy.base.utils.json.a.j(r5, a.class);     // Catch: Exception -> L12
        ((k) ServiceManagerProxy.c().U(k.class)).Qr(r7.a());     // Catch: Exception -> L12
        c(r6);     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        StringBuilder r0 = new StringBuilder();
        r0.append("e: ");
        e.printStackTrace();
        r0.append(Unit.a);
        m.d("PropFlashHandler", r0.toString(), new Object[0]);
        b(-3, "unknow error", r6);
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
        return "hg.controlPropFlash";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.controlPropFlash.callback";
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a, com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return true;
    }
}
