package com.yy.game.component.handlers.roomhandlers;

import android.util.Log;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class a1 implements IGameCallAppHandler {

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

    public a1(@NotNull com.yy.hiyo.game.service.x r2) {
        Intrinsics.checkNotNullParameter(r2, "playerCallback");
        this.a = r2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r7, @NotNull IComGameCallAppCallBack r8) {
        Intrinsics.checkNotNullParameter(r8, "callback");
        boolean r1 = false;
        com.yy.base.logger.m.l("PvpGetCreateGameBgHandler", "callApp reqJson: " + r7, new Object[0]);
        String r2 = null;
        Intrinsics.f(r7, "null cannot be cast to non-null type kotlin.String");     // Catch: Exception -> L19
        String r9 = com.yy.base.utils.json.a.f((String) r7).optString("gid");     // Catch: Exception -> L19
        if (r9 != null) goto L6;
    L9:
        boolean r4 = true;
    L10:
        if (r4 == true) goto L21;
        com.yy.hiyo.game.service.i r5 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);     // Catch: Exception -> L19
        if (r5 == null) goto L14;
        GameInfo r10 = r5.get3DSceneGameInfoByGid(r9);     // Catch: Exception -> L19
    L15:
        if (r10 == null) goto L17;
        com.yy.base.logger.m.l("PvpGetCreateGameBgHandler", "callApp url: " + r10.getBgPicUrl(), new Object[0]);     // Catch: Exception -> L19
        r2 = r10.getBgPicUrl();     // Catch: Exception -> L19
        goto L21
    L17:
        com.yy.base.logger.m.d("PvpGetCreateGameBgHandler", "callApp game info is null", new Object[0]);     // Catch: Exception -> L19
        goto L21
    L14:
        r10 = null;
    L21:
        if (r2 != null) goto L23;
    L24:
        r1 = true;
    L25:
        if (r1 == false) goto L27;
        JSONObject r11 = com.yy.base.utils.json.a.e();
        r11.put("filePath", "");
        r11.put("code", -1);
        r11.put(RemoteMessageConst.MessageBody.MSG, "");
        r8.callGame(r11.toString());
        return;
    L27:
        ((com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class)).mi(r2, r8);
        return;
    L23:
        if (kotlin.text.h.C(r2) == false) goto L25;
    L6:
        if (kotlin.text.h.C(r9) == true) goto L9;
        r4 = false;
    L19:
        e = move-exception;
        com.yy.base.logger.m.d("PvpGetCreateGameBgHandler", "callApp error: " + Log.getStackTraceString(e), new Object[0]);
        goto L21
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
        return "hg.pvpGetCreateGameBg";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.pvpGetCreateGameBg.callback";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return true;
    }
}
