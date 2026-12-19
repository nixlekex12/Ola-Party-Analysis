package com.yy.game.module.jscallappmodule.handlers.webhandler;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.hiyo.game.service.z;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements IGameCallAppHandler {

    @NotNull
    private final z a;

    public final class a {

        @SerializedName("code")
        private int a;

        @SerializedName(RemoteMessageConst.MessageBody.MSG)
        @NotNull
        private String b;
        final /* synthetic */ b c;

        public a(b r1) {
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

    public b(@NotNull z r2) {
        Intrinsics.checkNotNullParameter(r2, "mCallBack");
        this.a = r2;
    }

    private final void a(int r2, String r3, IComGameCallAppCallBack r4) {
        a r0 = new a(this);
        r0.a(r2);
        r0.b(r3);
        r4.callGame(com.yy.base.utils.json.a.o(r0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r4, @NotNull IComGameCallAppCallBack r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        if ((r4 instanceof String) == false) goto L10;
        JSONObject r6 = com.yy.base.utils.json.a.f((String) r4);
        boolean r0 = r6.optBoolean("removeClose", false);
        boolean r7 = r6.optBoolean("performClickExit", false);
        if (r0 == false) goto L7;
        this.a.A8();
    L7:
        if (r7 == false) goto L9;
        this.a.Nh();
    L9:
        a(0, "", r5);
        return;
    L10:
        a(-1, "param error", r5);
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
        return "hg.operateGamePlayerState";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.operateGamePlayerState.callback";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return true;
    }
}
