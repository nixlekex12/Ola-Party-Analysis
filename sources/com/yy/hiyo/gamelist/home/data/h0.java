package com.yy.hiyo.gamelist.home.data;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.w1;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class h0 implements com.yy.framework.core.t {

    @NotNull
    private final List<String> a;

    @Nullable
    private List<String> b;
    private volatile boolean c;

    @Nullable
    private com.yy.hiyo.game.service.protocol.a d;

    @Nullable
    private com.yy.hiyo.game.service.protocol.d f;

    @Nullable
    private com.yy.hiyo.game.service.protocol.g g;

    @SourceDebugExtension
    public static final class a implements z {
        final /* synthetic */ h0 a;

        a(h0 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.gamelist.home.data.z
        public void b(@Nullable List<String> r5) {
            if (r5 == null) goto L10;
            h0 r0 = this.a;
            Iterator<T> r1 = r5.iterator();
        L5:
            if (r1.hasNext() == false) goto L7;
            h0.h(r0, (String) r1.next(), false);
            goto L5
        L7:
            h0.j(r0);
            h0.i(r0, r5);
            return;
        }

        @Override // com.yy.hiyo.gamelist.home.data.z
        @Nullable
        public List<String> getList() {
            if (com.yy.base.utils.r.t(h0.g(this.a)) != 2) goto L7;
            return h0.g(this.a);
        L7:
            return h0.f(this.a);
        }
    }

    public static final class b extends com.yy.hiyo.game.service.protocol.a {
        final /* synthetic */ h0 a;

        b(h0 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onPreloadGame(@Nullable com.yy.hiyo.game.service.bean.j r6) {
            super.onPreloadGame(r6);
            h0 r0 = this.a;
            if (r6 == null) goto L7;
            GameInfo r2 = r6.getGameInfo();
            if (r2 == null) goto L7;
            String r3 = r2.gid;
        L8:
            h0.r(r0, r3, false, 2, null);
            if (r6 == null) goto L16;
            GameInfo r7 = r6.getGameInfo();
            if (r7 == null) goto L17;
            GameDownloadInfo r8 = r7.downloadInfo;
            if (r8 == null) goto L18;
            r8.removeExt("needSplashLight");
            return;
        L18:
            return;
        L17:
            return;
        L16:
            return;
        L7:
            r3 = null;
            goto L8
        }
    }

    public static final class c implements com.yy.hiyo.game.service.protocol.d {
        final /* synthetic */ h0 a;

        c(h0 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.protocol.d
        public void e(@Nullable GameInfo r1, @NotNull com.yy.hiyo.game.service.bean.i r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "matchContext");
        }

        @Override // com.yy.hiyo.game.service.protocol.d
        public void f(@Nullable GameInfo r1, @NotNull com.yy.hiyo.game.service.bean.i r2) {
            Intrinsics.checkNotNullParameter(r2, "matchConfig");
        }
    }

    public static final class d implements com.yy.hiyo.game.service.protocol.g {
        final /* synthetic */ h0 a;

        d(h0 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.game.service.protocol.g
        public void b(@Nullable String r1) {
        }

        @Override // com.yy.hiyo.game.service.protocol.g
        public void c(@Nullable com.yy.hiyo.game.service.bean.l r1) {
        }

        @Override // com.yy.hiyo.game.service.protocol.g
        public void d(@NotNull com.yy.hiyo.game.service.bean.l r6) {
            Intrinsics.checkNotNullParameter(r6, "context");
            h0.r(this.a, r6.getGameInfo().gid, false, 2, null);
            GameInfo r7 = r6.getGameInfo();
            if (r7 == null) goto L8;
            GameDownloadInfo r8 = r7.downloadInfo;
            if (r8 == null) goto L9;
            r8.removeExt("needSplashLight");
            return;
        L9:
            return;
        }

        @Override // com.yy.hiyo.game.service.protocol.g
        public void onDestroy() {
        }
    }

    public h0() {
        this.a = new ArrayList();
        com.yy.base.taskexecutor.u.W(new e0(this));
        com.yy.base.taskexecutor.u.q(new f0(this));
    }

    public static /* synthetic */ void a(h0 r0) {
        t(r0);
    }

    public static /* synthetic */ void b(h0 r0) {
        d(r0);
    }

    public static /* synthetic */ void c(h0 r0) {
        e(r0);
    }

    private static final void d(h0 r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.j, r2);
        if (com.yy.base.g.o == false) goto L5;
        r2.o();
        return;
    L5:
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.h, r2);
    }

    private static final void e(h0 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.p();
    }

    public static final /* synthetic */ List f(h0 r0) {
        return r0.a;
    }

    public static final /* synthetic */ List g(h0 r0) {
        return r0.b;
    }

    public static final /* synthetic */ void h(h0 r0, String r1, boolean r2) {
        r0.q(r1, r2);
    }

    public static final /* synthetic */ void i(h0 r0, List r1) {
        r0.b = r1;
    }

    public static final /* synthetic */ void j(h0 r0) {
        r0.s();
    }

    private final void k(String r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (this.a.contains(r2) == true) goto L8;
        this.a.add(r2);
        s();
        return;
    }

    private final void l(GameInfo r3) {
        if (r3.downloadInfo.lastFinishType == GameDownloadInfo.DownloadType.by_hand) goto L5;
        return;
    L5:
        if (r3.getGameMode() == 10) goto L9;
        k(r3.gid);
        return;
    }

    private final String n() {
        String r0 = com.yy.base.utils.filestorage.b.l().h();
        if (r0 == null) goto L6;
        return r0 + File.separator + "haddownloadgamelist.txt";
    L6:
        return "/sdcard/" + com.yy.base.g.m + File.separator + "haddownloadgamelist.txt";
    }

    private final void o() {
        if (this.d != null) goto L5;
        this.d = new b(this);
    L5:
        com.yy.appbase.service.c0 r1 = ServiceManagerProxy.d();
        Intrinsics.e(r1);
        com.hgrouter.service.b r2 = r1.U(com.yy.hiyo.game.service.f.class);
        Intrinsics.e(r2);
        ((com.yy.hiyo.game.service.f) r2).registerGameLifecycle(this.d);
        if (this.f != null) goto L8;
        this.f = new c(this);
    L8:
        com.yy.appbase.service.c0 r3 = ServiceManagerProxy.d();
        Intrinsics.e(r3);
        com.hgrouter.service.b r4 = r3.U(com.yy.hiyo.game.service.f.class);
        Intrinsics.e(r4);
        ((com.yy.hiyo.game.service.f) r4).sx(this.f);
        if (this.g != null) goto L11;
        this.g = new d(this);
    L11:
        com.yy.appbase.service.c0 r5 = ServiceManagerProxy.d();
        Intrinsics.e(r5);
        com.hgrouter.service.b r0 = r5.U(com.yy.hiyo.game.service.f.class);
        Intrinsics.e(r0);
        ((com.yy.hiyo.game.service.f) r0).Qp(this.g);
    }

    private final synchronized void p() {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L4:
        if (this.c == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        String r0 = n();     // Catch: Throwable -> L15
        if (w1.j0(r0) == false) goto L12;
        List r1 = (List) com.yy.base.utils.json.a.h(r0, List.class);     // Catch: Throwable -> L15
        if (r1 == null) goto L12;
        this.a.addAll(r1);     // Catch: Throwable -> L15
    L12:
        this.c = true;     // Catch: Throwable -> L15
        monitor-exit(this);
    }

    private final void q(String r2, boolean r3) {
        if (kotlin.jvm.internal.e0.a(this.a).remove(r2) == false) goto L7;
        if (r3 == false) goto L8;
        s();
        return;
    L8:
        return;
    }

    static /* synthetic */ void r(h0 r0, String r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = true;
    L5:
        r0.q(r1, r2);
    }

    private final synchronized void s() {
        monitor-enter(this);
        Runnable r0 = new g0(this);     // Catch: Throwable -> L9
        if (com.yy.base.taskexecutor.u.O() == false) goto L6;
        com.yy.base.taskexecutor.u.q(r0);     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);
        return;
    L6:
        r0.run();     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    private static final void t(h0 r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.base.utils.json.a.q(r2.n(), r2.a, List.class);
    }

    @NotNull
    public final z m(int r1) {
        p();
        return new a(this);
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r3) {
        if (r3 == null) goto L15;
        int r0 = r3.a;
        if (r0 != com.yy.appbase.notify.a.j) goto L12;
        Object r4 = r3.b;
        if ((r4 instanceof GameInfo) == false) goto L8;
        GameInfo r5 = (GameInfo) r4;
    L9:
        if (r5 == null) goto L16;
        l(r5);
        return;
    L16:
        return;
    L8:
        r5 = null;
        goto L9
    L12:
        if (r0 != com.yy.framework.core.e.h) goto L18;
        o();
        return;
    L18:
        return;
    }
}
