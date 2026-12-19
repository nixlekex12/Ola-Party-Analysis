package com.yy.hiyo.wallet.floatplay.game.event;

import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import com.yy.hiyo.wallet.floatplay.game.k;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: loaded from: classes9.dex */
public final class c implements IGameCallAppHandler {

    @NotNull
    private final k a;

    public c(@NotNull k r2) {
        Intrinsics.checkNotNullParameter(r2, "eventCallback");
        this.a = r2;
    }

    public static /* synthetic */ void a(Object r0, c r1) {
        c(r0, r1);
    }

    public static /* synthetic */ void b(c r0, Param r1) {
        d(r0, r1);
    }

    private static final void c(Object r5, final c r6) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        final Param r3 = (Param) com.yy.base.utils.json.a.j((String) r5, Param.class);     // Catch: JSONException -> L8
        if (r3 == null) goto L6;
        u.W(new b(r6, r3));     // Catch: JSONException -> L8
    L11:
        return;
    L6:
        m.d("FloatGameDragHandler", "floatGameDrag parse null json: %s", new Object[]{r5});     // Catch: JSONException -> L8
    L8:
        e = move-exception;
        m.c("FloatGameDragHandler", "floatGameDrag json: %s", e, new Object[]{r5});
    }

    private static final void d(c r8, Param r9) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        r8.a.d(r9.getShow(), r9.getX(), r9.getY(), r9.getWidth(), r9.getHeight(), r9.getRtl());
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(final E r2, @NotNull IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        boolean r4 = g.a;
        if ((r2 instanceof String) == true) goto L5;
        return;
    L5:
        u.q(new a(r2, this));
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEvent() {
        return CocosProxyType.floatGameDrag;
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
        return "hg.showMoveWindow";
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
