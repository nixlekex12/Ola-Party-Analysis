package com.yy.hiyo.game.framework.module.common.comhandlers;

import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class j0 implements IGameCallAppHandler {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ IComGameCallAppCallBack a;

        public b(IComGameCallAppCallBack r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            String r0 = com.yy.base.utils.json.a.e().put("serverTime", com.yy.base.utils.s1.l()).toString();
            Intrinsics.checkNotNullExpressionValue(r0, "obtainJSONObject().put(\"…meByDefault()).toString()");
            if (com.yy.base.taskexecutor.u.O() == false) goto L5;
            this.a.callGame(r0);
            return;
        L5:
            com.yy.base.taskexecutor.u.W(new c(this.a, r0));
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ IComGameCallAppCallBack a;
        final /* synthetic */ String b;

        public c(IComGameCallAppCallBack r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.callGame(this.b);
        }
    }

    static {
        a = new a(null);
    }

    public j0() {
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public <E> void callApp(E r4, @NotNull IComGameCallAppCallBack r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        com.yy.base.logger.m.l("GetServerTimeHandler", "reqJson:" + r4, new Object[0]);
        if (com.yy.base.taskexecutor.u.O() == false) goto L5;
        com.yy.base.taskexecutor.u.S(new b(r5));
        return;
    L5:
        String r6 = com.yy.base.utils.json.a.e().put("serverTime", com.yy.base.utils.s1.l()).toString();
        Intrinsics.checkNotNullExpressionValue(r6, "obtainJSONObject().put(\"…meByDefault()).toString()");
        if (com.yy.base.taskexecutor.u.O() == false) goto L8;
        r5.callGame(r6);
        return;
    L8:
        com.yy.base.taskexecutor.u.W(new c(r5, r6));
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public CocosProxyType getEvent() {
        return CocosProxyType.getServerTime;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEventCallback() {
        return CocosProxyType.getServerTimeCallback;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public int getPriority() {
        return IGameCallAppHandler.DefaultImpls.getPriority(this);
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getType() {
        return "hg.getServerTime";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getTypeCallback() {
        return "hg.getServerTime.callback";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    public boolean isBypass() {
        return true;
    }
}
