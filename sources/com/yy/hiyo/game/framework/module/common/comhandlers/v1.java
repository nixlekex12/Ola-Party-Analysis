package com.yy.hiyo.game.framework.module.common.comhandlers;

import android.net.Uri;
import com.yy.appbase.deeplink.InnerDLSource;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class v1 implements IGameCallAppHandler {

    @NotNull
    public static final a b = null;

    @NotNull
    private final com.yy.hiyo.game.framework.core.player.u a;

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

    public v1(@NotNull com.yy.hiyo.game.framework.core.player.u r2) {
        Intrinsics.checkNotNullParameter(r2, "mCallback");
        this.a = r2;
    }

    public static /* synthetic */ void a(Ref$BooleanRef r0, v1 r1, Ref$ObjectRef r2) {
        e(r0, r1, r2);
    }

    public static /* synthetic */ void b(Object r0, v1 r1) {
        d(r0, r1);
    }

    public static /* synthetic */ void c(Ref$ObjectRef r0) {
        f(r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v8, types: [T, java.lang.String] */
    private static final void d(Object r7, final v1 r8) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        com.yy.base.logger.m.l("UriJumpHandler", "callApp:" + r7, new Object[0]);
        if ((r7 instanceof String) == false) goto L18;
        JSONObject r9 = com.yy.base.utils.json.a.f((String) r7);
        final Ref$ObjectRef r0 = new Ref$ObjectRef();
        r0.element = r9.optString("uri");
        final Ref$BooleanRef r3 = new Ref$BooleanRef();
        r3.element = r9.optBoolean("exitGame", true);
        String r10 = "in_ddl_source=" + InnerDLSource.GAME;
        String r4 = Uri.parse((String) r0.element).getQueryParameter("game_id");     // Catch: Exception -> L9
        if (CommonExtensionsKt.k(r4) == false) goto L10;
        r10 = r10 + "&dl_param_1=" + r4;     // Catch: Exception -> L9
    L10:
        T r5 = r0.element;
        Intrinsics.checkNotNullExpressionValue(r5, "uri");
        if (kotlin.text.h.U((CharSequence) r5, "?", false, 2, null) == false) goto L13;
        StringBuilder r1 = new StringBuilder();
        r1.append((String) r0.element);
        char r2 = '&';
    L14:
        r1.append(r2);
        r1.append(r10);
        r0.element = r1.toString();
        com.yy.base.taskexecutor.u.W(new t1(r3, r8, r0));
        return;
    L13:
        r1 = new StringBuilder();
        r1.append((String) r0.element);
        r2 = '?';
        goto L14
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void e(Ref$BooleanRef r1, v1 r2, final Ref$ObjectRef r3) {
        Intrinsics.checkNotNullParameter(r1, "$exitGame");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$uri");
        if (r1.element == false) goto L5;
        r2.a.He(new u1(r3), true);
        return;
    L5:
        ((com.yy.appbase.service.i0) ServiceManagerProxy.c().U(com.yy.appbase.service.i0.class)).nO((String) r3.element);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void f(Ref$ObjectRef r2) {
        Intrinsics.checkNotNullParameter(r2, "$uri");
        ((com.yy.appbase.service.i0) ServiceManagerProxy.c().U(com.yy.appbase.service.i0.class)).nO((String) r2.element);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(final E r2, @NotNull IComGameCallAppCallBack r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        com.yy.base.taskexecutor.u.q(new s1(r2, this));
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEvent() {
        return CocosProxyType.jumpUri;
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
        return "hg.jumpUri";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return null;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return IGameCallAppHandler.DefaultImpls.isBypass(this);
    }
}
