package com.yy.game.component.handlers.roomhandlers;

import android.util.Log;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class z0 implements IGameCallAppHandler {

    @NotNull
    public static final a b = null;

    @NotNull
    private final com.yy.hiyo.game.service.x a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public z0(@NotNull com.yy.hiyo.game.service.x r2) {
        Intrinsics.checkNotNullParameter(r2, "playerCallback");
        this.a = r2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r5, @NotNull IComGameCallAppCallBack r6) {
        Intrinsics.checkNotNullParameter(r6, "callback");
        boolean r1 = false;
        com.yy.base.logger.m.l("PvpDownloadResHandler", "callApp reqJson: " + r5, new Object[0]);
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.String");     // Catch: Exception -> L5
        String r7 = com.yy.base.utils.json.a.f((String) r5).optString(RemoteMessageConst.Notification.URL);     // Catch: Exception -> L5
    L7:
        if (r7 != null) goto L9;
    L10:
        r1 = true;
    L11:
        if (r1 == false) goto L13;
        JSONObject r8 = com.yy.base.utils.json.a.e();
        r8.put("filePath", "");
        r8.put("code", -1);
        r8.put(RemoteMessageConst.MessageBody.MSG, "");
        r6.callGame(r8.toString());
        return;
    L13:
        ((com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class)).mi(r7, r6);
        return;
    L9:
        if (kotlin.text.h.C(r7) == false) goto L11;
    L5:
        e = move-exception;
        com.yy.base.logger.m.d("PvpDownloadResHandler", "callApp error: " + Log.getStackTraceString(e), new Object[0]);
        r7 = null;
        goto L7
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
        return "hg.pvpDownloadRes";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.pvpDownloadRes.callback";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return true;
    }
}
