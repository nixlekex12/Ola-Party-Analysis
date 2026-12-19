package com.yy.game.component.handlers.roomhandlers;

import android.util.Log;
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
public final class y0 implements IGameCallAppHandler {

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

    public y0(@NotNull com.yy.hiyo.game.service.x r2) {
        Intrinsics.checkNotNullParameter(r2, "playerCallback");
        this.a = r2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r6, @NotNull IComGameCallAppCallBack r7) {
        Intrinsics.checkNotNullParameter(r7, "callback");
        com.yy.base.logger.m.l("PvpBuyDressHandler", "callApp reqJson: " + r6, new Object[0]);
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.String");     // Catch: Exception -> L25
        JSONObject r8 = com.yy.base.utils.json.a.f((String) r6);     // Catch: Exception -> L25
        String r9 = r8.optString("id");     // Catch: Exception -> L25
        String r10 = r8.optString("category");     // Catch: Exception -> L25
        boolean r1 = true;
        if (r9 != null) goto L6;
    L9:
        boolean r3 = true;
    L10:
        if (r3 == true) goto L24;
        if (r10 != null) goto L13;
    L16:
        if (r1 == true) goto L30;
        com.yy.appbase.service.c0 r2 = ServiceManagerProxy.d();     // Catch: Exception -> L25
        if (r2 == null) goto L31;
        com.yy.appbase.service.i0 r4 = (com.yy.appbase.service.i0) r2.U(com.yy.appbase.service.i0.class);     // Catch: Exception -> L25
        if (r4 == null) goto L32;
        r4.nO(com.yy.base.env.a.a() + "game/openDressPanel?dressId=" + r9 + "&category=" + r10 + "&isWear=true");     // Catch: Exception -> L25
        return;
    L32:
        return;
    L31:
        return;
    L30:
        return;
    L13:
        if (kotlin.text.h.C(r10) == true) goto L16;
        r1 = false;
        goto L16
    L24:
        return;
    L6:
        if (kotlin.text.h.C(r9) == true) goto L9;
        r3 = false;
    L25:
        e = move-exception;
        com.yy.base.logger.m.d("PvpBuyDressHandler", "callApp error: " + Log.getStackTraceString(e), new Object[0]);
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
        return "hg.pvpBuyDress";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "hg.pvpBuyDress.callback";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return true;
    }
}
