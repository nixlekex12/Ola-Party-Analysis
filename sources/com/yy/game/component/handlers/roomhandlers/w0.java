package com.yy.game.component.handlers.roomhandlers;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class w0 implements IGameCallAppHandler {

    @NotNull
    private final com.yy.hiyo.game.service.x a;

    public final class a {

        @SerializedName("code")
        private int a;

        @SerializedName(RemoteMessageConst.MessageBody.MSG)
        @NotNull
        private String b;
        final /* synthetic */ w0 c;

        public a(w0 r1) {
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

    public w0(@NotNull com.yy.hiyo.game.service.x r2) {
        Intrinsics.checkNotNullParameter(r2, "playerCallback");
        this.a = r2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r5, @NotNull IComGameCallAppCallBack r6) {
        Intrinsics.checkNotNullParameter(r6, "callback");
        com.yy.base.logger.m.l("PostUserAvatarHandler", "callApp reqJson: " + r5, new Object[0]);
        if ((r5 instanceof String) == false) goto L5;
        String r0 = (String) r5;
    L6:
        if (r0 != null) goto L8;
        r0 = "";
    L8:
        a r2 = new a(this);
        if (TextUtils.isEmpty(r0) == false) goto L13;
        r2.a(-1);
        r2.b("paramJson is empty");
    L11:
        r6.callGame(com.yy.base.utils.json.a.o(r2));
        return;
    L13:
        com.yy.hiyo.game.service.callback.t r1 = this.a.getRoomGameBridge();
        if (r1 == null) goto L16;
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.String");
        r1.d1((String) r5, false);
    L16:
        r2.a(0);
        goto L11
    L5:
        r0 = null;
        goto L6
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEvent() {
        return CocosProxyType.postUserAvatorView;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public CocosProxyType getEventCallback() {
        return CocosProxyType.postUserAvatarViewCallback;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public int getPriority() {
        return IGameCallAppHandler.DefaultImpls.getPriority(this);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getType() {
        return "hg.postUserAvatorView";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getTypeCallback() {
        return "hg.postUserAvatorView.callback";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return IGameCallAppHandler.DefaultImpls.isBypass(this);
    }
}
