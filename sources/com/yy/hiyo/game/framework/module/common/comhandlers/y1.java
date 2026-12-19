package com.yy.hiyo.game.framework.module.common.comhandlers;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class y1 implements IGameCallAppHandler {

    public final class a {

        @SerializedName("uid")
        private long a;

        public final long a() {
            return this.a;
        }
    }

    public final class b {

        @SerializedName("code")
        private int a;

        @SerializedName(RemoteMessageConst.MessageBody.MSG)
        @NotNull
        private String b;

        @SerializedName("level")
        private int c;
        final /* synthetic */ y1 d;

        public b(y1 r1) {
            this.d = r1;
            this.b = "";
        }

        public final void a(int r1) {
            this.a = r1;
        }

        public final void b(int r1) {
            this.c = r1;
        }

        public final void c(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.b = r2;
        }
    }

    public static final class c implements com.yy.hiyo.wallet.base.revenue.a {
        final /* synthetic */ b a;
        final /* synthetic */ IComGameCallAppCallBack b;

        c(b r1, IComGameCallAppCallBack r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.wallet.base.revenue.a
        public void b(long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
            this.a.a((int) r3);
            this.a.c(r5);
            this.b.callGame(com.yy.base.utils.json.a.o(this.a));
            com.yy.base.logger.m.d("UserPayLevelHandler", "queryUserPayLevel error code= %d", new Object[]{Long.valueOf(r3)});
        }

        @Override // com.yy.hiyo.wallet.base.revenue.a
        public void onSuccess(int r3) {
            this.a.a(0);
            this.a.b(r3);
            this.b.callGame(com.yy.base.utils.json.a.o(this.a));
        }
    }

    public y1() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r7, @NotNull IComGameCallAppCallBack r8) {
        Intrinsics.checkNotNullParameter(r8, "callback");
        com.yy.base.logger.m.l("UserPayLevelHandler", "callApp reqJson: " + r7, new Object[0]);
        if ((r7 instanceof String) == false) goto L5;
        String r9 = (String) r7;
    L6:
        if (r9 != null) goto L8;
        r9 = "";
    L8:
        b r0 = new b(this);
        if (TextUtils.isEmpty(r9) == false) goto L25;
        r0.a(-1);
        r0.c("paramJson is empty");
        r8.callGame(com.yy.base.utils.json.a.o(r0));
        return;
    L25:
        a r10 = (a) com.yy.base.utils.json.a.j(r9, a.class);     // Catch: Exception -> L22
        if (r10 != null) goto L16;
        r0.a(-2);     // Catch: Exception -> L22
        r0.c("paramJson error");     // Catch: Exception -> L22
        r8.callGame(com.yy.base.utils.json.a.o(r0));     // Catch: Exception -> L22
        return;
    L16:
        com.yy.appbase.service.c0 r2 = ServiceManagerProxy.d();     // Catch: Exception -> L22
        if (r2 == null) goto L26;
        com.yy.hiyo.wallet.base.l r3 = (com.yy.hiyo.wallet.base.l) r2.U(com.yy.hiyo.wallet.base.l.class);     // Catch: Exception -> L22
        if (r3 == null) goto L27;
        r3.Rj(r10.a(), new c(r0, r8));     // Catch: Exception -> L22
        return;
    L27:
        return;
    L26:
        return;
    L22:
        e = move-exception;
        StringBuilder r4 = new StringBuilder();
        r4.append("e: ");
        e.printStackTrace();
        r4.append(Unit.a);
        com.yy.base.logger.m.d("UserPayLevelHandler", r4.toString(), new Object[0]);
        r0.a(-3);
        r0.c("unknow error");
        r8.callGame(com.yy.base.utils.json.a.o(r0));
        return;
    L5:
        r9 = null;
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
        return "hg.getUserPayLevel";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getTypeCallback() {
        return "hg.getUserPayLevel.callback";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return IGameCallAppHandler.DefaultImpls.isBypass(this);
    }
}
