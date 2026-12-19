package com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.furniture;

import com.duowan.hiyo.virtualscene.core.VirtualSceneMvpContext;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.cocosproxy.CocosProxyType;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.game.base.module.jscallappmodule.IComGameCallAppCallBack;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class a extends com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a {

    @NotNull
    public static final C0287a c = null;

    @NotNull
    private final VirtualSceneMvpContext b;

    /* JADX INFO: renamed from: com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.furniture.a$a, reason: collision with other inner class name */
    public static final class C0287a {
        private C0287a() {
        }

        public /* synthetic */ C0287a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ a b;

        public b(String r1, a r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            long r0 = new JSONObject(this.a).optLong("id");
            if (u.O() == false) goto L5;
            ((com.duowan.hiyo.furniture.base.c) ServiceManagerProxy.getService(com.duowan.hiyo.furniture.base.c.class)).Ku(this.b.b().getContext(), r0);
            return;
        L5:
            u.W(new c(this.b, r0));
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ a a;
        final /* synthetic */ long b;

        public c(a r1, long r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ((com.duowan.hiyo.furniture.base.c) ServiceManagerProxy.getService(com.duowan.hiyo.furniture.base.c.class)).Ku(this.a.b().getContext(), this.b);
        }
    }

    static {
        c = new C0287a(null);
    }

    public a(@NotNull VirtualSceneMvpContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super(r2);
        this.b = r2;
    }

    @Override // com.duowan.hiyo.virtualscene.gamevirtual.gamehandler.a
    public void a(@NotNull String r3, @NotNull IComGameCallAppCallBack r4) {
        Intrinsics.checkNotNullParameter(r3, "reqJson");
        Intrinsics.checkNotNullParameter(r4, "callback");
        m.l("OpenSceneUpgradeDialogHandler", "callApp, reqJson=" + r3, new Object[0]);
        if (u.O() == false) goto L5;
        u.S(new b(r3, this));
    L9:
        com.duowan.hiyo.furniture.base.common.a.a.g();
        return;
    L5:
        long r5 = new JSONObject(r3).optLong("id");
        if (u.O() == false) goto L8;
        ((com.duowan.hiyo.furniture.base.c) ServiceManagerProxy.getService(com.duowan.hiyo.furniture.base.c.class)).Ku(b().getContext(), r5);
        goto L9
    L8:
        u.W(new c(this, r5));
        goto L9
    }

    @NotNull
    public final VirtualSceneMvpContext b() {
        return this.b;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEvent() {
        return CocosProxyType.openSceneUpgradeDialog;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public CocosProxyType getEventCallback() {
        return null;
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @NotNull
    public String getType() {
        return "hg.openSceneUpgradeDialog";
    }

    @Override // com.yy.hiyo.game.base.module.jscallappmodule.IGameCallAppHandler
    @Nullable
    public String getTypeCallback() {
        return "";
    }
}
