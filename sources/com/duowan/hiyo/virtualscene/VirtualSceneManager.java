package com.duowan.hiyo.virtualscene;

import com.duowan.hiyo.virtualscene.gamevirtual.GameVirtualScene;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.p1;
import com.yy.framework.core.m;
import com.yy.hiyo.game.base.module.appcallgamemodle.AppNotifyGameDefine;
import com.yy.hiyo.game.service.callback.n;
import com.yy.hiyo.game.service.callback.p;
import com.yy.hiyo.game.service.callback.t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class VirtualSceneManager implements com.duowan.hiyo.virtualscene.a.b {

    @NotNull
    private final m a;

    @NotNull
    private final String b;

    @NotNull
    private final j c;

    @NotNull
    private final j d;

    @Nullable
    private com.duowan.hiyo.virtualscene.base.b e;

    @SourceDebugExtension
    public final class a implements d {

        @NotNull
        private final String a;

        @NotNull
        private final String b;
        final /* synthetic */ VirtualSceneManager c;

        public a(@NotNull VirtualSceneManager r2, @NotNull String r3, String r4) {
            Intrinsics.checkNotNullParameter(r3, "sceneId");
            Intrinsics.checkNotNullParameter(r4, "sessionId");
            this.c = r2;
            this.a = r3;
            this.b = r4;
        }

        @Override // com.duowan.hiyo.virtualscene.d
        public void a(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "mSessionId");
            d.a.c(this, this.b);
            List r4 = (List) VirtualSceneManager.a(this.c).get(this.b);
            if (r4 == null) goto L8;
            Iterator r5 = r4.iterator();
        L6:
            if (r5.hasNext() == false) goto L10;
            ((d) r5.next()).a(this.b);
            goto L6
        L10:
            return;
        }

        @Override // com.duowan.hiyo.virtualscene.d
        public void b(int r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "mSessionId");
            d.a.b(this, r3, this.b);
            com.yy.base.logger.m.d(this.c.h(), "onVirtualSceneLeaved sceneId=" + this.a, new Object[0]);
            VirtualSceneManager.b(this.c).remove(this.b);
            LinkedHashMap r5 = new LinkedHashMap();
            r5.putAll(VirtualSceneManager.a(this.c));
            VirtualSceneManager.a(this.c).remove(this.b);
            List r6 = (List) r5.get(this.b);
            if (r6 == null) goto L8;
            Iterator r7 = r6.iterator();
        L6:
            if (r7.hasNext() == false) goto L10;
            ((d) r7.next()).b(r3, this.b);
            goto L6
        L10:
            return;
        }

        @Override // com.duowan.hiyo.virtualscene.d
        public void c(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "sessionId");
            d.a.a(this, r3);
            List r0 = (List) VirtualSceneManager.a(this.c).get(r3);
            if (r0 == null) goto L8;
            Iterator r1 = r0.iterator();
        L6:
            if (r1.hasNext() == false) goto L10;
            ((d) r1.next()).c(r3);
            goto L6
        L10:
            return;
        }
    }

    public static final class b implements com.duowan.hiyo.virtualscene.base.a {
        final /* synthetic */ Ref$ObjectRef<com.duowan.hiyo.virtualscene.base.b> a;
        final /* synthetic */ VirtualSceneManager b;
        final /* synthetic */ com.duowan.hiyo.virtualscene.base.a c;

        b(Ref$ObjectRef<com.duowan.hiyo.virtualscene.base.b> r1, VirtualSceneManager r2, com.duowan.hiyo.virtualscene.base.a r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.duowan.hiyo.virtualscene.base.a
        public void a(int r10, @NotNull String r11, @NotNull String r12, @Nullable c r13, @NotNull String r14) {
            Intrinsics.checkNotNullParameter(r11, "sceneId");
            Intrinsics.checkNotNullParameter(r12, RemoteMessageConst.MessageBody.MSG);
            Intrinsics.checkNotNullParameter(r14, "sessionId");
            this.a.element.b(new a(this.b, r11, r14));
            com.duowan.hiyo.virtualscene.base.a r3 = this.c;
            if (r3 == null) goto L6;
            r3.a(r10, r11, r12, r13, r14);
            return;
        }
    }

    public VirtualSceneManager(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        this.a = r2;
        this.b = com.duowan.hiyo.virtualscene.base.bean.a.a() + "VirtualSceneManager";
        this.c = k.b(VirtualSceneManager$mVirtualSceneMap$2.INSTANCE);
        this.d = k.b(VirtualSceneManager$mVirtualListenerMap$2.INSTANCE);
    }

    public static final /* synthetic */ ConcurrentHashMap a(VirtualSceneManager r0) {
        return r0.e();
    }

    public static final /* synthetic */ Map b(VirtualSceneManager r0) {
        return r0.f();
    }

    private final com.duowan.hiyo.virtualscene.base.b d() {
        return this.e;
    }

    private final ConcurrentHashMap<String, List<d>> e() {
        return (ConcurrentHashMap) this.d.getValue();
    }

    private final Map<String, com.duowan.hiyo.virtualscene.base.b> f() {
        return (Map) this.c.getValue();
    }

    @Nullable
    public final com.duowan.hiyo.virtualscene.base.b c(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "sessionId");
        return f().get(r2);
    }

    @Nullable
    public final p g(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "sceneId");
        com.duowan.hiyo.virtualscene.base.b r3 = c(r2);
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.e();
    }

    @Override // com.duowan.hiyo.virtualscene.a.b
    @NotNull
    public m getEnv() {
        return this.a;
    }

    @NotNull
    public final String h() {
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, com.duowan.hiyo.virtualscene.base.b] */
    /* JADX WARN: Type inference failed for: r1v4, types: [T, com.duowan.hiyo.virtualscene.base.b] */
    public final synchronized void i(@NotNull com.duowan.hiyo.virtualscene.base.bean.b r5, @Nullable com.duowan.hiyo.virtualscene.base.a r6) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.PARAM);     // Catch: Throwable -> L13
        com.yy.base.logger.m.l(this.b, "joinVirtualScene sceneId=" + r5.g() + ", gid=" + r5.d() + ", sessionId = " + r5.h(), new Object[0]);     // Catch: Throwable -> L13
        Ref$ObjectRef r0 = new Ref$ObjectRef();     // Catch: Throwable -> L13
        ?? r1 = d();     // Catch: Throwable -> L13
        r0.element = r1;     // Catch: Throwable -> L13
        if (r1 != 0) goto L6;
    L9:
        m();     // Catch: Throwable -> L13
        r0.element = e.a.a(r5.g(), r5.d(), this);     // Catch: Throwable -> L13
    L10:
        f().put(r5.h(), r0.element);     // Catch: Throwable -> L13
        this.e = null;     // Catch: Throwable -> L13
        ((com.duowan.hiyo.virtualscene.base.b) r0.element).h(r5, new b(r0, this, r6));     // Catch: Throwable -> L13
        monitor-exit(this);
        return;
    L6:
        if (Intrinsics.c(((com.duowan.hiyo.virtualscene.base.b) r1).f(), r5.g()) == false) goto L9;
        if (Intrinsics.c(r5.h(), ((com.duowan.hiyo.virtualscene.base.b) r0.element).getSessionId()) == true) goto L10;
    L13:
        th = move-exception;
        throw th;
    }

    public final void j(@NotNull String r2, int r3, @Nullable n r4) {
        Intrinsics.checkNotNullParameter(r2, "sessionId");
        com.duowan.hiyo.virtualscene.base.b r5 = c(r2);
        if (r5 == null) goto L6;
        r5.a(r3, r4);
        return;
    }

    public final synchronized void k(@NotNull String r5, @NotNull String r6, @NotNull String r7) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r5, "sceneId");     // Catch: Throwable -> L24
        Intrinsics.checkNotNullParameter(r6, "sessionId");     // Catch: Throwable -> L24
        Intrinsics.checkNotNullParameter(r7, "cid");     // Catch: Throwable -> L24
        com.yy.base.logger.m.l(this.b, "preLoadVirtualScene gid=" + r5 + ", sessionId = " + r6, new Object[0]);     // Catch: Throwable -> L24
        com.duowan.hiyo.virtualscene.base.b r0 = this.e;     // Catch: Throwable -> L24
        if (r0 == null) goto L16;
        if (r0 == null) goto L7;
        String r1 = r0.getSessionId();     // Catch: Throwable -> L24
    L9:
        if (Intrinsics.c(r1, r6) == false) goto L16;
        com.yy.base.logger.m.d(this.b, "has preload same gid scene gid=" + r5 + " sessionId=" + r6, new Object[0]);     // Catch: Throwable -> L24
        if (com.yy.base.g.f == true) goto L15;
        monitor-exit(this);
        return;
    L15:
        throw new IllegalArgumentException("预加载虚拟场景参数错误gid=" + r5 + ",sessionId=" + r6);     // Catch: Throwable -> L24
    L7:
        r1 = null;
    L16:
        com.duowan.hiyo.virtualscene.base.b r2 = this.e;     // Catch: Throwable -> L24
        if (r2 == null) goto L19;
        com.duowan.hiyo.virtualscene.base.b.a.a(r2, 2, null, 2, null);     // Catch: Throwable -> L24
    L19:
        String r3 = ((com.duowan.hago.virtualscenelist.base.c) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.c.class)).rF(r5);     // Catch: Throwable -> L24
        if (p1.G(r3) == false) goto L22;
        com.duowan.hiyo.virtualscene.base.b r8 = e.a.a(r5, r3, this);     // Catch: Throwable -> L24
        r8.c(r3, r6, r7);     // Catch: Throwable -> L24
        this.e = r8;     // Catch: Throwable -> L24
    L22:
        monitor-exit(this);
        return;
    L24:
        th = move-exception;
        throw th;
    }

    public final void l(@NotNull String r3, @NotNull d r4) {
        Intrinsics.checkNotNullParameter(r3, "sessionId");
        Intrinsics.checkNotNullParameter(r4, "virtualSceneLife");
        if (c(r3) != null) goto L6;
        return;
    L6:
        if (e().get(r3) != null) goto L8;
        e().put(r3, new ArrayList());
    L8:
        List<d> r5 = e().get(r3);
        if (r5 == null) goto L12;
        r5.add(r4);
        return;
    }

    public final synchronized void m() {
        monitor-enter(this);
        com.duowan.hiyo.virtualscene.base.b r0 = this.e;     // Catch: Throwable -> L9
        if (r0 == null) goto L6;
        com.duowan.hiyo.virtualscene.base.b.a.a(r0, 2, null, 2, null);     // Catch: Throwable -> L9
    L6:
        this.e = null;     // Catch: Throwable -> L9
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public final void n(@NotNull String r4, @NotNull AppNotifyGameDefine r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r5, "baseGameNotify");
        Iterator<Map.Entry<String, com.duowan.hiyo.virtualscene.base.b>> r0 = f().entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        com.duowan.hiyo.virtualscene.base.b r1 = r0.next().getValue();
        if ((r1 instanceof GameVirtualScene) == false) goto L4;
        ((GameVirtualScene) r1).u(r4, r5);
        goto L4
    }

    public final void o(@NotNull String r2, @NotNull t r3) {
        Intrinsics.checkNotNullParameter(r2, "sessionId");
        Intrinsics.checkNotNullParameter(r3, "bridge");
        com.duowan.hiyo.virtualscene.base.b r4 = c(r2);
        if ((r4 instanceof GameVirtualScene) == false) goto L6;
        ((GameVirtualScene) r4).v(r3);
        return;
    }

    public final void p(@NotNull String r2, @NotNull d r3) {
        Intrinsics.checkNotNullParameter(r2, "sessionId");
        Intrinsics.checkNotNullParameter(r3, "virtualSceneLife");
        if (c(r2) != null) goto L5;
        return;
    L5:
        List<d> r4 = e().get(r2);
        if (r4 == null) goto L9;
        r4.remove(r3);
        return;
    }
}
