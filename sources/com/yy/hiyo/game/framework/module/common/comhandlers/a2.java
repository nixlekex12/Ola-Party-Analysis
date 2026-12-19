package com.yy.hiyo.game.framework.module.common.comhandlers;

import android.os.Build;
import android.os.Vibrator;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: loaded from: classes8.dex */
public final class a2 implements IGameCallAppHandler {

    @NotNull
    private final com.yy.hiyo.game.framework.core.player.u a;

    public a2(@NotNull com.yy.hiyo.game.framework.core.player.u r2) {
        Intrinsics.checkNotNullParameter(r2, "mCallback");
        this.a = r2;
    }

    public static /* synthetic */ void a(a2 r0, Object r1) {
        b(r0, r1);
    }

    private static final void b(a2 r4, Object r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Vibrator r6 = com.yy.base.utils.q1.p(r4.a.getContext());     // Catch: JSONException -> L12
        long r0 = com.yy.base.utils.json.a.f((String) r5).optLong("duration", 500);     // Catch: JSONException -> L12
        if (r6 != null) goto L6;
    L15:
        return;
    L6:
        if (r0 <= 0) goto L15;
        if (Build.VERSION.SDK_INT < 26) goto L10;
        com.yy.appbase.util.b0.a(r6, com.yy.appbase.util.a0.a(r0, -1));     // Catch: JSONException -> L12
        goto L15
    L10:
        r6.vibrate(r0);     // Catch: JSONException -> L12
    L12:
        e = move-exception;
        com.yy.base.logger.m.e("VibratorHandler", e);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(final E r2, @NotNull IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        if ((r2 instanceof String) == false) goto L6;
        com.yy.base.taskexecutor.u.q(new z1(this, r2));
        return;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEvent() {
        return CocosProxyType.vibrator;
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
        return "hg.vibrator";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return IGameCallAppHandler.DefaultImpls.isBypass(this);
    }
}
