package com.yy.game.component.handlers.roomhandlers;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class l0 implements IGameCallAppHandler {

    @NotNull
    private final com.yy.hiyo.game.service.x a;

    public final class a {

        @SerializedName("state")
        private int a;

        public final int a() {
            return this.a;
        }
    }

    public final class b {

        @SerializedName("code")
        private int a;

        @SerializedName(RemoteMessageConst.MessageBody.MSG)
        @NotNull
        private String b;
        final /* synthetic */ l0 c;

        public b(l0 r1) {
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

    public l0(@NotNull com.yy.hiyo.game.service.x r2) {
        Intrinsics.checkNotNullParameter(r2, "playerCallback");
        this.a = r2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r6, @NotNull IComGameCallAppCallBack r7) {
        Intrinsics.checkNotNullParameter(r7, "callback");
        if ((r6 instanceof String) == false) goto L5;
        String r8 = (String) r6;
    L6:
        if (r8 != null) goto L8;
        r8 = "";
    L8:
        com.yy.base.logger.m.l("NotifyBocaiGameStateHandler", "callApp reqJson: " + r8, new Object[0]);
        b r0 = new b(this);
        if (TextUtils.isEmpty(r8) == false) goto L24;
        r0.a(-1);
        r0.b("paramJson is empty");
        r7.callGame(com.yy.base.utils.json.a.o(r0));
        return;
    L24:
        a r9 = (a) com.yy.base.utils.json.a.j(r8, a.class);     // Catch: Exception -> L21
        if (r9 != null) goto L16;
        r0.a(-2);     // Catch: Exception -> L21
        r0.b("paramJson error");     // Catch: Exception -> L21
        r7.callGame(com.yy.base.utils.json.a.o(r0));     // Catch: Exception -> L21
        return;
    L16:
        com.yy.hiyo.game.service.callback.t r2 = this.a.getRoomGameBridge();     // Catch: Exception -> L21
        if (r2 == null) goto L19;
        r2.J0(r9.a());     // Catch: Exception -> L21
    L19:
        r0.a(0);     // Catch: Exception -> L21
        r7.callGame(com.yy.base.utils.json.a.o(r0));     // Catch: Exception -> L21
        return;
    L21:
        e = move-exception;
        StringBuilder r3 = new StringBuilder();
        r3.append("e: ");
        e.printStackTrace();
        r3.append(Unit.a);
        com.yy.base.logger.m.d("NotifyBocaiGameStateHandler", r3.toString(), new Object[0]);
        r0.a(-3);
        r0.b("unknow error");
        r7.callGame(com.yy.base.utils.json.a.o(r0));
        return;
    L5:
        r8 = null;
        goto L6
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
        return "hg.syncBocaiGamePluginState";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getTypeCallback() {
        return "hg.syncBocaiGamePluginState.callback";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return IGameCallAppHandler.DefaultImpls.isBypass(this);
    }
}
