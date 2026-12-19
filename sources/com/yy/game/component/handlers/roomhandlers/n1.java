package com.yy.game.component.handlers.roomhandlers;

import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: loaded from: classes5.dex */
public final class n1 implements IGameCallAppHandler {

    @NotNull
    private final com.yy.hiyo.game.service.x a;

    public n1(@NotNull com.yy.hiyo.game.service.x r2) {
        Intrinsics.checkNotNullParameter(r2, "playerCallback");
        this.a = r2;
    }

    public static /* synthetic */ void a(Object r0, n1 r1) {
        b(r0, r1);
    }

    private static final void b(Object r3, n1 r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        long r0 = com.yy.base.utils.json.a.f((String) r3).optLong("uid", 0);     // Catch: JSONException -> L7
        com.yy.hiyo.game.service.callback.t r5 = r4.a.getRoomGameBridge();     // Catch: JSONException -> L7
        if (r5 == null) goto L12;
        r5.k0(r0);     // Catch: JSONException -> L7
        return;
    L12:
        return;
    L7:
        e = move-exception;
        com.yy.base.logger.m.e("ShowProfileCardHandler", e);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(final E r3, @NotNull IComGameCallAppCallBack r4) {
        Intrinsics.checkNotNullParameter(r4, "callback");
        if ((r3 instanceof Map) == false) goto L13;
    L10:
        e = move-exception;
        com.yy.base.logger.m.d("RequestPaymentHandler", "e:" + e, new Object[0]);
        return;
    L5:
        if ((((Map) r3).get("uid") instanceof Long) == false) goto L18;
        Object r5 = ((Map) r3).get("uid");     // Catch: Exception -> L10
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Long");     // Catch: Exception -> L10
        long r6 = ((Long) r5).longValue();     // Catch: Exception -> L10
        com.yy.hiyo.game.service.callback.t r0 = this.a.getRoomGameBridge();     // Catch: Exception -> L10
        if (r0 == null) goto L19;
        r0.k0(r6);     // Catch: Exception -> L10
        return;
    L19:
        return;
    L18:
        return;
    L13:
        if ((r3 instanceof String) == false) goto L21;
        com.yy.base.taskexecutor.u.q(new m1(r3, this));
        return;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEvent() {
        return CocosProxyType.showUserInfoDialog;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEventCallback() {
        return null;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public int getPriority() {
        return 0;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getType() {
        return "hg.showUserCard";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return true;
    }
}
