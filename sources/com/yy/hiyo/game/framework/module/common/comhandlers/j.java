package com.yy.hiyo.game.framework.module.common.comhandlers;

import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.e4;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class j implements IGameCallAppHandler {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.base.taskexecutor.u.i {
        final /* synthetic */ E a;
        final /* synthetic */ IComGameCallAppCallBack b;

        b(E r1, IComGameCallAppCallBack r2) {
            this.a = r1;
            this.b = r2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            String r2 = com.yy.base.utils.json.a.f((String) this.a).optString("gid", "");     // Catch: Throwable -> L25
            if (r2 != null) goto L6;
        L9:
            boolean r4 = true;
        L10:
            if (r4 == false) goto L13;
            com.yy.base.logger.m.d("GameAdConfigHandler", "run gid is null", new Object[0]);     // Catch: Throwable -> L25
            return;
        L13:
            com.yy.base.logger.m.l("GameAdConfigHandler", "callApp gid: " + r2, new Object[0]);     // Catch: Throwable -> L25
            e4 r3 = (e4) UnifyConfig.INSTANCE.getConfigData(BssCode.GAME_AD_CONFIG);     // Catch: Throwable -> L25
            if (r3 == null) goto L16;
            e4.a r5 = r3.a(r2);     // Catch: Throwable -> L25
        L17:
            JSONObject r6 = com.yy.base.utils.json.a.e();     // Catch: Throwable -> L25
            r6.put("gid", r2);     // Catch: Throwable -> L25
            if (r5 == null) goto L21;
            r6.put("gameTimesInterval", r5.b);     // Catch: Throwable -> L25
        L23:
            this.b.callGame(r6.toString());     // Catch: Throwable -> L25
            return;
        L21:
            r6.put("gameTimesInterval", -1);     // Catch: Throwable -> L25
            goto L23
        L16:
            r5 = null;
            goto L17
        L6:
            if (kotlin.text.h.C(r2) == true) goto L9;
            r4 = false;
        L25:
            th = move-exception;
            com.yy.base.logger.m.e("GameAdConfigHandler", th);
        }
    }

    static {
        a = new a(null);
    }

    public j() {
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r2, @NotNull IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        if ((r2 instanceof String) == false) goto L6;
        com.yy.base.taskexecutor.u.q(new b(r2, r3));
        return;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public CocosProxyType getEvent() {
        return CocosProxyType.getGameAdConfig;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public CocosProxyType getEventCallback() {
        return CocosProxyType.getGameAdConfigCallback;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public int getPriority() {
        return IGameCallAppHandler.DefaultImpls.getPriority(this);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getType() {
        return "";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getTypeCallback() {
        return "";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return IGameCallAppHandler.DefaultImpls.isBypass(this);
    }
}
