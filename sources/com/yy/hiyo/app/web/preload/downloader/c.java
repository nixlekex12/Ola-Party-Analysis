package com.yy.hiyo.app.web.preload.downloader;

import com.yy.appbase.dowload.DownloadBussinessGroup;
import com.yy.appbase.service.c0;
import com.yy.base.download.pause.DownloadPauseBusiness;
import com.yy.base.download.pause.DownloadPauseManager;
import com.yy.base.download.pause.strategy.PauseStrategy;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.j;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.framework.core.k;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.q;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.app.web.preload.config.ProjectConfigItem;
import com.yy.hiyo.app.web.preload.config.download.WebIncrementItem;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.bean.i;
import com.yy.hiyo.game.service.bean.l;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.annotation.Nonnull;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class c extends k implements com.yy.base.download.pause.d {
    private j a;
    private ArrayList<ProjectConfigItem> b;
    private h c;
    private downloader.e d;
    private f f;
    private boolean g;
    private int h;
    private boolean i;
    private int j;
    private boolean k;
    private g l;
    private com.yy.base.download.pause.c m;

    class a extends u.i {
        final /* synthetic */ List a;
        final /* synthetic */ c b;

        a(c r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            downloader.e r1 = null;
            ProjectConfigItem r2 = null;
            if (c.vO(this.b) != null) goto L5;
        L10:
            ProjectConfigItem r0 = null;
        L11:
            c.xO(this.b);
            ArrayList r3 = new ArrayList(this.a.size());
            ArrayList r4 = new ArrayList(2);
            Iterator r5 = r3.iterator();
        L13:
            if (r5.hasNext() == false) goto L36;
            ProjectConfigItem r6 = (ProjectConfigItem) r5.next();
            if (r6 == null) goto L31;
            if (p1.E(r6.zipMd5) == true) goto L31;
            if (p1.E(r6.name) == true) goto L31;
            if (p1.E(r6.zipUrl) == true) goto L31;
            if (r6.zipUrl.startsWith("http") == false) goto L31;
            if (r0 == null) goto L13;
            if (p1.k(r6.name, r0.name) == false) goto L13;
            if (p1.k(r6.zipMd5, r0.zipMd5) == false) goto L13;
            r4.add(r6);
        L31:
            r4.add(r6);
            Object[] r9 = new Object[1];
            if (r6 == null) goto L34;
            String r7 = r6.name;
        L35:
            r9[0] = r7;
            m.d("Web_Preload_ResDownloader", "unvalid project :%s 请检查配置", r9);
            goto L13
        L34:
            r7 = "名称为空";
            goto L35
        L36:
            r3.removeAll(r4);
            r3.addAll(this.a);
            if (c.GO(this.b) == true) goto L39;
            c.IO(this.b, r3);
            c.HO(this.b, true);
        L39:
            c.JO(this.b, r3);
            if (r3.size() > 0) goto L42;
            m.l("Web_Preload_ResDownloader", "%d projects has preloaded! Now no project to preload!", new Object[]{Integer.valueOf(this.a.size())});
            return;
        L42:
            Collections.sort(r3);
            c.LO(this.b, r3);
            m.l("Web_Preload_ResDownloader", "%d projects has preloaded! Now %d projects to preload!", new Object[]{Integer.valueOf(this.a.size() - c.KO(this.b).size()), Integer.valueOf(c.KO(this.b).size())});
            if (r0 == null) goto L45;
            c.KO(this.b).remove(r0);
            c.KO(this.b).add(0, r0);
        L45:
            c.MO(this.b);
            c.NO(this.b, r0, r1);
            return;
        L5:
            if (c.vO(this.b).e == false) goto L10;
            if (c.vO(this.b) == null) goto L9;
            r2 = c.vO(this.b).b;
        L9:
            ProjectConfigItem r12 = r2;
            r1 = c.vO(this.b).f;
            r0 = r12;
            goto L11
        }
    }

    class b extends u.i {
        final /* synthetic */ ProjectConfigItem a;
        final /* synthetic */ downloader.e b;
        final /* synthetic */ c c;

        b(c r1, ProjectConfigItem r2, downloader.e r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            ProjectConfigItem r1 = null;
            if (com.yy.hiyo.app.web.preload.a.l(this.a) == false) goto L7;
            this.b.f(null);
            return;
        L7:
            if (c.vO(this.c) == null) goto L19;
            if (c.vO(this.c).e == false) goto L19;
            ProjectConfigItem r0 = c.vO(this.c).b;
            if (r0 == null) goto L19;
            if (p1.k(this.a.name, r0.name) == false) goto L19;
            if (p1.k(this.a.zipMd5, r0.zipMd5) == false) goto L19;
            h r2 = c.vO(this.c);
            r2.f = this.b;
            return;
        L19:
            if (c.vO(this.c) == null) goto L21;
            r1 = c.vO(this.c).b;
        L21:
            c.xO(this.c);
            if (r1 == null) goto L27;
            if (c.KO(this.c) == null) goto L27;
            c.KO(this.c).remove(r1);
        L27:
            if (c.KO(this.c) != null) goto L29;
            c.LO(this.c, new ArrayList());
        L39:
            c.KO(this.c).add(0, this.a);
            c.NO(this.c, this.a, this.b);
            return;
        L29:
            Iterator r3 = c.KO(this.c).iterator();
        L31:
            if (r3.hasNext() == false) goto L39;
            ProjectConfigItem r4 = (ProjectConfigItem) r3.next();
            if (r4 == null) goto L31;
            if (p1.k(r4.name, this.a.name) == false) goto L31;
            if (p1.k(r4.zipMd5, this.a.zipMd5) == false) goto L31;
            c.KO(this.c).remove(r4);
            goto L39
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.app.web.preload.downloader.c$c, reason: collision with other inner class name */
    class C1056c extends u.i {
        final /* synthetic */ ProjectConfigItem a;
        final /* synthetic */ c b;

        C1056c(c r1, ProjectConfigItem r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a != null) goto L5;
            return;
        L5:
            if (c.vO(this.b) != null) goto L7;
            return;
        L7:
            if (c.vO(this.b).b != this.a) goto L12;
            c.xO(this.b);
            c.OO(this.b);
            return;
        }
    }

    class d implements downloader.e {
        final /* synthetic */ c a;

        class a extends u.i {
            final /* synthetic */ downloader.c a;
            final /* synthetic */ d b;

            /* JADX INFO: renamed from: com.yy.hiyo.app.web.preload.downloader.c$d$a$a, reason: collision with other inner class name */
            class RunnableC1057a implements Runnable {
                final /* synthetic */ downloader.e a;
                final /* synthetic */ a b;

                RunnableC1057a(a r1, downloader.e r2) {
                    this.b = r1;
                    this.a = r2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    this.a.f(this.b.a);
                }
            }

            class b implements Runnable {
                final /* synthetic */ downloader.e a;
                final /* synthetic */ a b;

                b(a r1, downloader.e r2) {
                    this.b = r1;
                    this.a = r2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    this.a.d(this.b.a, -2, "unzip error!");
                }
            }

            a(d r1, downloader.c r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (c.vO(this.b.a) != null) goto L5;
                return;
            L5:
                if (c.vO(this.b.a).a != this.a) goto L28;
                File r0 = c.vO(this.b.a).b();
                long r1 = r0.length();
                File r3 = c.vO(this.b.a).d();
                c.vO(this.b.a);
                boolean r4 = com.yy.hiyo.app.web.preload.a.q(r0, r3, !h.c());
                if (c.vO(this.b.a) == null) goto L10;
                downloader.e r5 = c.vO(this.b.a).f;
            L11:
                ProjectConfigItem r7 = c.vO(this.b.a).b;
                String r2 = r0.getName();
                if (r4 == false) goto L19;
                if (r5 == null) goto L16;
                u.W(new RunnableC1057a(this, r5));
            L16:
                if (h.c() == false) goto L18;
                com.yy.hiyo.app.web.preload.a.p(r7, r2);
            L18:
                m.l("Web_Preload_ResDownloader", "onSelected %s fileSize:%d md5:%s url:%s ", new Object[]{c.vO(this.b.a).b.name, Integer.valueOf((int) r1), c.vO(this.b.a).b.zipMd5, c.vO(this.b.a).b.zipUrl});
            L23:
                if (p1.k(c.vO(this.b.a).b.name, "corejslib") == true) goto L25;
                c.yO(this.b.a);
            L25:
                c.AO(this.b.a, 0);
                c.wO(this.b.a, null);
                c.OO(this.b.a);
                return;
            L19:
                if (r5 == null) goto L21;
                u.W(new b(this, r5));
            L21:
                m.l("Web_Preload_ResDownloader", "onError %s fileSize:%d md5:%s url:%s ", new Object[]{c.vO(this.b.a).b.name, Integer.valueOf((int) r1), c.vO(this.b.a).b.zipMd5, c.vO(this.b.a).b.zipUrl});
                goto L23
            L10:
                r5 = null;
                goto L11
            }
        }

        class b extends u.i {
            final /* synthetic */ downloader.c a;
            final /* synthetic */ int b;
            final /* synthetic */ String c;
            final /* synthetic */ d d;

            class a implements Runnable {
                final /* synthetic */ downloader.e a;
                final /* synthetic */ b b;

                a(b r1, downloader.e r2) {
                    this.b = r1;
                    this.a = r2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    downloader.e r0 = this.a;
                    b r1 = this.b;
                    r0.d(r1.a, r1.b, r1.c);
                }
            }

            b(d r1, downloader.c r2, int r3, String r4) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (c.vO(this.d.a) != null) goto L5;
                return;
            L5:
                if (c.vO(this.d.a).a == this.a) goto L8;
                return;
            L8:
                if (c.vO(this.d.a) == null) goto L10;
                downloader.e r0 = c.vO(this.d.a).f;
            L11:
                if (r0 == null) goto L13;
                u.W(new a(this, r0));
            L13:
                m.l("Web_Preload_ResDownloader", "onError %s md5:%s url:%s ", new Object[]{c.vO(this.d.a).b.name, c.vO(this.d.a).b.zipMd5, c.vO(this.d.a).b.zipUrl});
                m.l("Web_Preload_ResDownloader", "onError reason:%s ", new Object[]{this.c});
                c.wO(this.d.a, null);
                String r1 = this.c;
                if (r1 != null) goto L16;
            L18:
                c r2 = this.d.a;
                c.AO(r2, c.zO(r2) + 1);
                if (c.zO(this.d.a) > 5) goto L24;
                c.OO(this.d.a);
                return;
            L24:
                return;
            L16:
                if (r1.contains("write failed: ENOSPC") == false) goto L18;
                c.CO(this.d.a, true);
                return;
            L10:
                r0 = null;
                goto L11
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.app.web.preload.downloader.c$d$c, reason: collision with other inner class name */
        class RunnableC1058c implements Runnable {
            final /* synthetic */ downloader.e a;
            final /* synthetic */ downloader.c b;
            final /* synthetic */ long c;
            final /* synthetic */ long d;
            final /* synthetic */ d f;

            RunnableC1058c(d r1, downloader.e r2, downloader.c r3, long r4, long r6) {
                this.f = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
                this.d = r6;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.c(this.b, this.c, this.d);
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.app.web.preload.downloader.c$d$d, reason: collision with other inner class name */
        class C1059d extends u.i {
            final /* synthetic */ downloader.c a;
            final /* synthetic */ d b;

            /* JADX INFO: renamed from: com.yy.hiyo.app.web.preload.downloader.c$d$d$a */
            class a implements Runnable {
                final /* synthetic */ downloader.e a;
                final /* synthetic */ C1059d b;

                a(C1059d r1, downloader.e r2) {
                    this.b = r1;
                    this.a = r2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    this.a.b(this.b.a);
                }
            }

            C1059d(d r1, downloader.c r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (c.vO(this.b.a) != null) goto L5;
                return;
            L5:
                if (c.vO(this.b.a).a == this.a) goto L8;
                return;
            L8:
                if (c.vO(this.b.a) == null) goto L10;
                downloader.e r0 = c.vO(this.b.a).f;
            L11:
                if (r0 == null) goto L13;
                u.W(new a(this, r0));
            L13:
                m.l("Web_Preload_ResDownloader", "onStart %s md5:%s url:%s ", new Object[]{c.vO(this.b.a).b.name, c.vO(this.b.a).b.zipMd5, c.vO(this.b.a).b.zipUrl});
                return;
            L10:
                r0 = null;
                goto L11
            }
        }

        class e extends u.i {
            final /* synthetic */ downloader.c a;
            final /* synthetic */ d b;

            class a implements Runnable {
                final /* synthetic */ downloader.e a;
                final /* synthetic */ e b;

                a(e r1, downloader.e r2) {
                    this.b = r1;
                    this.a = r2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    this.a.e(this.b.a);
                }
            }

            e(d r1, downloader.c r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (c.vO(this.b.a) != null) goto L5;
                return;
            L5:
                if (c.vO(this.b.a).a == this.a) goto L8;
                return;
            L8:
                if (c.vO(this.b.a) == null) goto L10;
                downloader.e r0 = c.vO(this.b.a).f;
            L11:
                if (r0 == null) goto L15;
                u.W(new a(this, r0));
                return;
            L15:
                return;
            L10:
                r0 = null;
                goto L11
            }
        }

        d(c r1) {
            this.a = r1;
        }

        @Override // downloader.e
        public /* synthetic */ void a(downloader.c r1, long r2, long r4, byte[] r6) {
            downloader.d.b(this, r1, r2, r4, r6);
        }

        @Override // downloader.e
        public void b(downloader.c r5) {
            c.BO(this.a).execute(new C1059d(this, r5), 0);
        }

        @Override // downloader.e
        public void c(downloader.c r10, long r11, long r13) {
            if (c.vO(this.a) == null) goto L5;
            downloader.e r0 = c.vO(this.a).f;
        L6:
            downloader.e r3 = r0;
            if (r3 == null) goto L10;
            u.W(new RunnableC1058c(this, r3, r10, r11, r13));
            return;
        L10:
            return;
        L5:
            r0 = null;
            goto L6
        }

        @Override // downloader.e
        public void d(downloader.c r3, int r4, String r5) {
            c.BO(this.a).execute(new b(this, r3, r4, r5), 3000);
        }

        @Override // downloader.e
        public void e(downloader.c r5) {
            c.BO(this.a).execute(new e(this, r5), 0);
        }

        @Override // downloader.e
        public void f(downloader.c r5) {
            c.BO(this.a).execute(new a(this, r5), 0);
        }
    }

    class e extends u.i {
        final /* synthetic */ c a;

        e(c r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            m.l("Web_Preload_ResDownloader", "clearAllCache", new Object[0]);
            com.yy.hiyo.app.web.preload.a.b();
        }
    }

    private class f {
        final /* synthetic */ c a;

        class a extends com.yy.hiyo.game.service.protocol.a {
            final /* synthetic */ f a;

            a(f r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
            public void onGameExited(com.yy.hiyo.game.service.bean.j r1, int r2) {
                f.b(this.a);
            }

            @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
            public void onPlayGameStart(com.yy.hiyo.game.service.bean.j r1) {
                f.b(this.a);
            }

            @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
            public void onPreloadGame(com.yy.hiyo.game.service.bean.j r1) {
                f.b(this.a);
            }
        }

        class b implements com.yy.hiyo.game.service.protocol.d {
            final /* synthetic */ f a;

            b(f r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.game.service.protocol.d
            public void e(GameInfo r1, @Nonnull i r2, int r3) {
                f.b(this.a);
            }

            @Override // com.yy.hiyo.game.service.protocol.d
            public void f(GameInfo r1, @Nonnull i r2) {
                f.b(this.a);
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.app.web.preload.downloader.c$f$c, reason: collision with other inner class name */
        class C1060c implements com.yy.hiyo.game.service.protocol.g {
            final /* synthetic */ f a;

            C1060c(f r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.game.service.protocol.g
            public void b(String r1) {
            }

            @Override // com.yy.hiyo.game.service.protocol.g
            public void c(l r1) {
                f.b(this.a);
            }

            @Override // com.yy.hiyo.game.service.protocol.g
            public void d(l r1) {
                f.b(this.a);
            }

            @Override // com.yy.hiyo.game.service.protocol.g
            public void onDestroy() {
                f.b(this.a);
            }
        }

        class d implements DefaultWindow.a {
            final /* synthetic */ f a;

            d(f r1) {
                this.a = r1;
            }

            @Override // com.yy.framework.core.ui.a0
            public /* synthetic */ void b(AbstractWindow r1) {
                q.c(this, r1);
            }

            @Override // com.yy.framework.core.ui.a0
            public /* synthetic */ void c(AbstractWindow r1) {
                q.a(this, r1);
            }

            @Override // com.yy.framework.core.ui.a0
            public /* synthetic */ void d(boolean r1, int r2, int r3, int r4, int r5) {
                q.g(this, r1, r2, r3, r4, r5);
            }

            @Override // com.yy.framework.core.ui.DefaultWindow.a
            public void e(DefaultWindow r1) {
                f.b(this.a);
            }

            @Override // com.yy.framework.core.ui.DefaultWindow.a
            public /* synthetic */ void f(DefaultWindow r1) {
                q.f(this, r1);
            }

            @Override // com.yy.framework.core.ui.a0
            public /* synthetic */ void h(AbstractWindow r1) {
                q.e(this, r1);
            }

            @Override // com.yy.framework.core.ui.a0
            public /* synthetic */ void i(AbstractWindow r1) {
                q.h(this, r1);
            }

            @Override // com.yy.framework.core.ui.DefaultWindow.a
            public /* synthetic */ void l(DefaultWindow r1) {
                q.k(this, r1);
            }

            @Override // com.yy.framework.core.ui.DefaultWindow.a
            public /* synthetic */ void n(DefaultWindow r1) {
                q.d(this, r1);
            }

            @Override // com.yy.framework.core.ui.DefaultWindow.a
            public /* synthetic */ void p(DefaultWindow r1) {
                q.b(this, r1);
            }

            @Override // com.yy.framework.core.ui.a0
            public /* synthetic */ void q(AbstractWindow r1) {
                q.j(this, r1);
            }
        }

        class e extends u.i {
            final /* synthetic */ f a;

            class a extends u.i {
                final /* synthetic */ boolean a;
                final /* synthetic */ e b;

                a(e r1, boolean r2) {
                    this.b = r1;
                    this.a = r2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (c.vO(this.b.a.a) == null) goto L11;
                    m.l("Web_Preload_ResDownloader", "checkStatu needPause: %b, url: %s", new Object[]{Boolean.valueOf(this.a), c.vO(this.b.a.a).b.webUrl});
                    if (this.a == false) goto L8;
                    c.vO(this.b.a.a).f();
                    return;
                L8:
                    if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == false) goto L13;
                    c.vO(this.b.a.a).e();
                    return;
                L13:
                    return;
                }
            }

            e(f r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                f r0 = this.a;
                boolean r1 = f.a(r0, c.FO(r0.a).f());
                c.BO(this.a.a).execute(new a(this, r1), 0);
            }
        }

        f(c r1, c0 r2) {
            this.a = r1;
            d(r2);
        }

        static /* synthetic */ boolean a(f r0, AbstractWindow r1) {
            return r0.e(r1);
        }

        static /* synthetic */ void b(f r0) {
            r0.c();
        }

        private void c() {
            e r0 = new e(this);
            if (u.O() == false) goto L5;
            r0.run();
            return;
        L5:
            u.W(r0);
        }

        private synchronized void d(c0 r4) {
            monitor-enter(this);
            if (r4 != null) goto L13;
            monitor-exit(this);
            return;
        L13:
            ((com.yy.hiyo.game.service.f) r4.U(com.yy.hiyo.game.service.f.class)).registerGameLifecycle(new a(this));     // Catch: Throwable -> L10
            ((com.yy.hiyo.game.service.f) r4.U(com.yy.hiyo.game.service.f.class)).sx(new b(this));     // Catch: Throwable -> L10
            ((com.yy.hiyo.game.service.f) r4.U(com.yy.hiyo.game.service.f.class)).Qp(new C1060c(this));     // Catch: Throwable -> L10
            DefaultWindow.addGlobalMonitor(new d(this));     // Catch: Throwable -> L10
            monitor-exit(this);
            return;
        L10:
            th = move-exception;
            throw th;
        }

        private boolean e(AbstractWindow r5) {
            h r0 = c.vO(this.a);
            if (r0 == null) goto L8;
            if (r0.e == false) goto L8;
            return false;
        L8:
            if (c.EO(this.a) != null) goto L10;
        L12:
            com.yy.hiyo.game.service.f r1 = (com.yy.hiyo.game.service.f) this.a.getServiceManager().U(com.yy.hiyo.game.service.f.class);
            if (r1.isPlaying() == false) goto L15;
        L31:
            return true;
        L15:
            if (r1.HJ() == true) goto L31;
            if (r1.vq() == true) goto L31;
            if (r5 != null) goto L21;
            return true;
        L21:
            String r6 = r5.getName();
            if (p1.k("Web", r6) == false) goto L24;
        L29:
            return true;
        L24:
            if (p1.k("Feedback", r6) == true) goto L29;
            if (p1.k("LoginTypeSelect", r6) == true) goto L29;
            if (p1.k("BasicProfile", r6) == true) goto L29;
            return false;
        L10:
            if (c.EO(this.a).d0() == false) goto L12;
            return true;
        }
    }

    public interface g {
        WebIncrementItem Lu(ProjectConfigItem r1);
    }

    private static class h {
        public downloader.c a;
        public ProjectConfigItem b;
        public File c;
        private volatile boolean d;
        public boolean e;
        public downloader.e f;

        h() {
        }

        public static h a(int r8, ProjectConfigItem r9, downloader.e r10, g r11) {
            WebIncrementItem r12 = r11.Lu(r9);
            h r0 = new h();
            r0.b = r9;
            if (r12 == null) goto L10;
            File r2 = com.yy.hiyo.app.web.preload.a.e(r9.name, r12.getOldZipMd5());
            if (r2.exists() == true) goto L7;
        L9:
            m.d("Web_Preload_ResDownloader", "create task,incrementItem:%s,oldPatchFilePath:%s not existed!", new Object[]{r12, r2.getAbsolutePath()});
            goto L10
        L7:
            if (r2.isDirectory() == true) goto L9;
            String r3 = r2.getAbsolutePath();
            m.l("Web_Preload_ResDownloader", "create task,incrementItem:%s,oldPatchFilePath:%s", new Object[]{r12, r3});
        L12:
            if (r12 != null) goto L14;
        L18:
            downloader.c.a r4 = new downloader.c.a(r9.zipUrl, r0.b());
            r4.h("md5", r9.zipMd5);
            int r13 = DownloadBussinessGroup.d;
        L19:
            r4.n(r13);
            r4.j(r8);
            r4.f(r10);
            r4.m(true);
            r4.q(r9.name);
            r0.a = r4.a();
            return r0;
        L14:
            if (p1.G(r3) == false) goto L18;
            if (p1.G(r12.getPatchUrl()) == false) goto L18;
            r4 = new downloader.c.a(r12.getPatchUrl(), com.yy.hiyo.app.web.preload.a.e(r9.name, r12.getPatchMd5()));
            r4.h("md5", r12.getPatchMd5());
            r4.d("incremental_download", true);
            r4.d("incremental_deletepatch_when_error", true);
            r4.e("incremental_oldfile", r3);
            r4.e("incremental_oldfilemd5", r12.getOldZipMd5());
            r4.e("incremental_composedfilemd5", r9.zipMd5);
            r4.e("incremental_composedfile", r0.b().getAbsolutePath());
            r13 = DownloadBussinessGroup.e;
        L10:
            r3 = "";
            goto L12
        }

        public static boolean c() {
            return com.yy.hiyo.app.web.preload.config.a.t();
        }

        public File b() {
            File r0 = this.c;
            if (r0 == null) goto L5;
            return r0;
        L5:
            File r1 = com.yy.hiyo.app.web.preload.a.d(this.b);
            this.c = r1;
            return r1;
        }

        public File d() {
            return new File(c.DO().getAbsolutePath(), this.b.zipMd5);
        }

        public synchronized void e() {
            monitor-enter(this);
        L10:
            th = move-exception;
            throw th;
        L4:
            if (this.d == false) goto L7;
            monitor-exit(this);
            return;
        L7:
            ProjectConfigItem r4 = this.b;     // Catch: Throwable -> L10
            m.l("Web_Preload_ResDownloader", "start %s md5:%s url:%s ", new Object[]{r4.name, r4.zipMd5, r4.zipUrl});     // Catch: Throwable -> L10
            this.a.k();     // Catch: Throwable -> L10
            this.d = true;     // Catch: Throwable -> L10
            monitor-exit(this);
        }

        public synchronized void f() {
            monitor-enter(this);
        L10:
            th = move-exception;
            throw th;
        L4:
            if (this.d == true) goto L7;
            monitor-exit(this);
            return;
        L7:
            ProjectConfigItem r3 = this.b;     // Catch: Throwable -> L10
            m.l("Web_Preload_ResDownloader", "stop %s md5:%s url:%s ", new Object[]{r3.name, r3.zipMd5, r3.zipUrl});     // Catch: Throwable -> L10
            this.a.a();     // Catch: Throwable -> L10
            this.d = false;     // Catch: Throwable -> L10
            monitor-exit(this);
        }
    }

    public c(com.yy.framework.core.m r1, g r2) {
        super(r1);
        this.l = r2;
        this.f = new f(this, getServiceManager());
    }

    static /* synthetic */ int AO(c r0, int r1) {
        r0.j = r1;
        return r1;
    }

    static /* synthetic */ j BO(c r0) {
        return r0.VO();
    }

    static /* synthetic */ boolean CO(c r0, boolean r1) {
        r0.i = r1;
        return r1;
    }

    static /* synthetic */ File DO() {
        return UO();
    }

    static /* synthetic */ com.yy.base.download.pause.c EO(c r0) {
        return r0.m;
    }

    static /* synthetic */ com.yy.framework.core.ui.f FO(c r0) {
        return r0.mWindowMgr;
    }

    static /* synthetic */ boolean GO(c r0) {
        return r0.g;
    }

    static /* synthetic */ boolean HO(c r0, boolean r1) {
        r0.g = r1;
        return r1;
    }

    static /* synthetic */ void IO(c r0, ArrayList r1) {
        r0.PO(r1);
    }

    static /* synthetic */ void JO(c r0, ArrayList r1) {
        r0.aP(r1);
    }

    static /* synthetic */ ArrayList KO(c r0) {
        return r0.b;
    }

    static /* synthetic */ ArrayList LO(c r0, ArrayList r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ void MO(c r0) {
        r0.ZO();
    }

    static /* synthetic */ void NO(c r0, ProjectConfigItem r1, downloader.e r2) {
        r0.SO(r1, r2);
    }

    static /* synthetic */ void OO(c r0) {
        r0.RO();
    }

    private void PO(ArrayList<ProjectConfigItem> r1) {
        com.yy.hiyo.app.web.preload.a.a(r1);
    }

    private void QO() {
        VO().execute(new e(this), 0);
    }

    private void RO() {
        SO(null, null);
    }

    private void SO(ProjectConfigItem r8, downloader.e r9) {
        m.l("Web_Preload_ResDownloader", "try executeNext", new Object[0]);
        if (this.c == null) goto L5;
        return;
    L5:
        if (r8 != null) goto L10;
        if (com.yy.base.utils.filestorage.b.w() == false) goto L10;
        return;
    L10:
        if (this.h < d1.l("webpreloadNum", 3)) goto L15;
        if (r8 != null) goto L15;
        m.l("Web_Preload_ResDownloader", "try executeNext return by only preload one flag!", new Object[0]);
        return;
    L15:
        if (this.i == false) goto L19;
        if (r8 != null) goto L19;
        m.l("Web_Preload_ResDownloader", "try executeNext return by happen download write file error!", new Object[0]);
        return;
    L19:
        ArrayList<ProjectConfigItem> r1 = this.b;
        if (r1 != null) goto L22;
        return;
    L22:
        if (r1.size() <= 0) goto L42;
        Iterator<ProjectConfigItem> r2 = this.b.iterator();
        if (r2.hasNext() == false) goto L36;
        ProjectConfigItem r3 = r2.next();
        if (r3 != r8) goto L29;
        int r4 = 150;
    L30:
        h r5 = h.a(r4, r3, TO(), this.l);
        this.c = r5;
        if (r5 != null) goto L33;
        return;
    L33:
        this.b.remove(r3);
        if (r3 != r8) goto L36;
        h r10 = this.c;
        r10.e = true;
        r10.f = r9;
        goto L36
    L29:
        r4 = 50;
    L36:
        m.l("Web_Preload_ResDownloader", "executeNext %s", new Object[]{this.c.b.name});
        if (this.k == true) goto L39;
        this.k = true;
        com.yy.hiyo.mvp.base.a.d(new com.yy.hiyo.app.web.preload.downloader.a(this));
    L39:
        f.b(this.f);
        return;
    }

    private downloader.e TO() {
        if (this.d != null) goto L6;
        this.d = new d(this);
    L6:
        return this.d;
    }

    private static File UO() {
        return com.yy.hiyo.app.web.preload.a.h();
    }

    private j VO() {
        if (this.a != null) goto L6;
        this.a = u.k();
    L6:
        return this.a;
    }

    private /* synthetic */ Unit WO() {
        z.i().p(com.yy.framework.core.e.p, this);
        return null;
    }

    private void ZO() {
        if (this.m != null) goto L6;
        this.m = DownloadPauseManager.a.e(this);
        return;
    }

    private void aP(ArrayList<ProjectConfigItem> r1) {
        com.yy.hiyo.app.web.preload.a.n(r1);
    }

    private void bP() {
        h r0 = this.c;
        if (r0 == null) goto L5;
        r0.e = false;
        r0.f = null;
        r0.f();
        m.l("Web_Preload_ResDownloader", "stop %s", new Object[]{this.c.b.name});
    L5:
        this.c = null;
    }

    public static /* synthetic */ Unit tO(c r0) {
        return r0.WO();
    }

    public static /* synthetic */ void uO(c r0) {
        r0.RO();
    }

    static /* synthetic */ h vO(c r0) {
        return r0.c;
    }

    static /* synthetic */ h wO(c r0, h r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ void xO(c r0) {
        r0.bP();
    }

    static /* synthetic */ int yO(c r2) {
        int r0 = r2.h;
        r2.h = r0 + 1;
        return r0;
    }

    static /* synthetic */ int zO(c r0) {
        return r0.j;
    }

    @Override // com.yy.base.download.pause.d
    @NotNull
    public Set<PauseStrategy> EK() {
        return Collections.singleton(PauseStrategy.CHANNEL_BACKGROUND);
    }

    @Override // com.yy.base.download.pause.d
    @NotNull
    public DownloadPauseBusiness FJ() {
        return DownloadPauseBusiness.WebResDownloader;
    }

    @Override // com.yy.base.download.pause.d
    public void Ml() {
    }

    @Override // com.yy.base.download.pause.d
    public void Wc() {
        VO().execute(new com.yy.hiyo.app.web.preload.downloader.b(this), 0);
    }

    public void XO(List<ProjectConfigItem> r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.size() <= 0) goto L9;
        com.yy.appbase.util.i.a("WebResPreDownload");
        m.d("Web_Preload_ResDownloader", "preload size:%d", new Object[]{Integer.valueOf(r5.size())});
        VO().execute(new a(this, r5), 0);
        return;
    }

    public void YO(ProjectConfigItem r4, downloader.e r5) {
        if (r4 != null) goto L4;
    L14:
        if (r5 == null) goto L17;
        r5.d(null, -1, "project params error!");
        return;
    L17:
        return;
    L4:
        if (p1.E(r4.zipMd5) == true) goto L14;
        if (p1.E(r4.name) == true) goto L14;
        if (p1.E(r4.zipUrl) == true) goto L14;
        if (r4.zipUrl.startsWith("http") == false) goto L14;
        m.d("Web_Preload_ResDownloader", "preloadItemNow:%s", new Object[]{r4.name});
        VO().execute(new b(this, r4, r5), 0);
    }

    public void cP(ProjectConfigItem r5) {
        VO().execute(new C1056c(this, r5), 0);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(y r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.a == com.yy.framework.core.e.p) goto L6;
        return;
    L6:
        if (this.c != null) goto L9;
        return;
    L9:
        if (com.yy.base.utils.network.g.N(com.yy.base.g.b) == false) goto L14;
        f.b(this.f);
        return;
    }

    public void stop() {
        QO();
    }
}
