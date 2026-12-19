package com.yy.hiyo.channel.component.bigface;

import com.yy.appbase.data.FaceDbBean;
import com.yy.appbase.dowload.DownloadBussinessGroup;
import com.yy.appbase.resource.file.ResDefine;
import com.yy.base.download.pause.DownloadPauseBusiness;
import com.yy.base.download.pause.DownloadPauseManager;
import com.yy.base.download.pause.strategy.PauseStrategy;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public class o implements com.yy.base.download.pause.d {
    private static File f;
    private final ArrayList<i> a;
    private com.yy.base.taskexecutor.j b;
    private final List<FaceDbBean> c;
    private com.yy.base.download.pause.c d;

    class a implements Runnable {
        final /* synthetic */ FaceDbBean a;
        final /* synthetic */ o b;

        a(o r1, FaceDbBean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            o.b(this.b, this.a);
        }
    }

    class b implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ o b;

        b(o r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a == null) goto L6;
            o.c(this.b).clear();
            o.c(this.b).addAll(this.a);
            o.d(this.b);
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ o a;

        c(o r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (o.c(this.a).size() > 0) goto L6;
            return;
        L6:
            if (o.e(this.a) != null) goto L8;
        L10:
            ArrayList r0 = o.f(this.a);
            monitor-enter(r0);
            int r1 = 2 - o.f(this.a).size();     // Catch: Throwable -> L30
            monitor-exit(r0);     // Catch: Throwable -> L30
            if (r1 <= 0) goto L43;
            ArrayList r2 = new ArrayList(r1);
            Iterator r3 = o.c(this.a).iterator();
        L17:
            if (r3.hasNext() == false) goto L27;
            FaceDbBean r4 = (FaceDbBean) r3.next();
            if (r1 <= 0) goto L27;
            if (o.b(this.a, r4) == false) goto L17;
            r1 = r1 - 1;
            r2.add(r4);
            if (com.yy.base.utils.g.e() == false) goto L17;
            com.yy.base.logger.m.l("BigFace_ResDownloader", "start preload:%s", new Object[]{r4.getSvgaurl()});
        L27:
            if (r2.size() <= 0) goto L44;
            o.c(this.a).removeAll(r2);
            return;
        L44:
            return;
        L43:
            return;
        L30:
            th = move-exception;
            throw th;
        L8:
            if (o.e(this.a).d0() == false) goto L10;
        }
    }

    class d implements downloader.e {
        final /* synthetic */ i a;
        final /* synthetic */ o b;

        d(o r1, i r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // downloader.e
        public /* synthetic */ void a(downloader.c r1, long r2, long r4, byte[] r6) {
            downloader.d.b(this, r1, r2, r4, r6);
        }

        @Override // downloader.e
        public void b(downloader.c r1) {
        }

        @Override // downloader.e
        public void c(downloader.c r1, long r2, long r4) {
        }

        @Override // downloader.e
        public void d(downloader.c r1, int r2, String r3) {
            ArrayList r4 = o.f(this.b);
            monitor-enter(r4);
            o.f(this.b).remove(this.a);     // Catch: Throwable -> L8
            monitor-exit(r4);     // Catch: Throwable -> L8
            o.d(this.b);
            return;
        L8:
            th = move-exception;
            throw th;
        }

        @Override // downloader.e
        public /* synthetic */ void e(downloader.c r1) {
            downloader.d.a(this, r1);
        }

        @Override // downloader.e
        public void f(downloader.c r3) {
            ArrayList r4 = o.f(this.b);
            monitor-enter(r4);
            o.f(this.b).remove(this.a);     // Catch: Throwable -> L8
            monitor-exit(r4);     // Catch: Throwable -> L8
            o.d(this.b);
            return;
        L8:
            th = move-exception;
            throw th;
        }
    }

    class e implements Runnable {
        final /* synthetic */ com.yy.hiyo.channel.base.callback.bigface.b a;
        final /* synthetic */ o b;

        e(o r1, com.yy.hiyo.channel.base.callback.bigface.b r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.hiyo.channel.base.callback.bigface.b r0 = this.a;
            if (r0 == null) goto L6;
            r0.onError(-1, "param error!");
            return;
        }
    }

    class f implements downloader.e {
        final /* synthetic */ i a;
        final /* synthetic */ FaceDbBean b;
        final /* synthetic */ ArrayList c;
        final /* synthetic */ com.yy.hiyo.channel.base.callback.bigface.b d;
        final /* synthetic */ o e;

        class a implements Runnable {
            final /* synthetic */ f a;

            a(f r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                ArrayList r0 = o.f(this.a.e);
                monitor-enter(r0);
                o.f(this.a.e).remove(this.a.a);     // Catch: Throwable -> L8
                monitor-exit(r0);     // Catch: Throwable -> L8
                o.d(this.a.e);
                f r1 = this.a;
                o.g(r1.e, r1.b, r1.c, r1.d);
                return;
            L8:
                th = move-exception;
                throw th;
            }
        }

        f(o r1, i r2, FaceDbBean r3, ArrayList r4, com.yy.hiyo.channel.base.callback.bigface.b r5) {
            this.e = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // downloader.e
        public /* synthetic */ void a(downloader.c r1, long r2, long r4, byte[] r6) {
            downloader.d.b(this, r1, r2, r4, r6);
        }

        @Override // downloader.e
        public void b(downloader.c r1) {
        }

        @Override // downloader.e
        public void c(downloader.c r1, long r2, long r4) {
        }

        @Override // downloader.e
        public void d(downloader.c r3, int r4, String r5) {
            ArrayList r6 = o.f(this.e);
            monitor-enter(r6);
            o.f(this.e).remove(this.a);     // Catch: Throwable -> L10
            monitor-exit(r6);     // Catch: Throwable -> L10
            o.d(this.e);
            com.yy.hiyo.channel.base.callback.bigface.b r7 = this.d;
            if (r7 == null) goto L15;
            r7.onError(r4, r5);
            return;
        L15:
            return;
        L10:
            th = move-exception;
            throw th;
        }

        @Override // downloader.e
        public /* synthetic */ void e(downloader.c r1) {
            downloader.d.a(this, r1);
        }

        @Override // downloader.e
        public void f(downloader.c r1) {
            com.yy.base.taskexecutor.u.q(new a(this));
        }
    }

    class g implements Runnable {
        final /* synthetic */ FaceDbBean a;
        final /* synthetic */ ArrayList b;
        final /* synthetic */ com.yy.hiyo.channel.base.callback.bigface.b c;
        final /* synthetic */ o d;

        g(o r1, FaceDbBean r2, ArrayList r3, com.yy.hiyo.channel.base.callback.bigface.b r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            o.h(this.d, this.a, this.b, this.c);
        }
    }

    class h implements Runnable {
        final /* synthetic */ com.yy.hiyo.channel.base.callback.bigface.b a;
        final /* synthetic */ HashMap b;
        final /* synthetic */ o c;

        h(o r1, com.yy.hiyo.channel.base.callback.bigface.b r2, HashMap r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.hiyo.channel.base.callback.bigface.b r0 = this.a;
            if (r0 == null) goto L6;
            r0.b(this.b);
            return;
        }
    }

    private static class i implements downloader.e {
        public downloader.c a;
        public String b;
        public String c;
        public String d;
        public ArrayList<downloader.e> e;
        private volatile boolean f;

        class a extends com.yy.base.taskexecutor.u.i {
            final /* synthetic */ downloader.c a;
            final /* synthetic */ i b;

            /* JADX INFO: renamed from: com.yy.hiyo.channel.component.bigface.o$i$a$a, reason: collision with other inner class name */
            class C1255a extends com.yy.base.taskexecutor.u.i {
                final /* synthetic */ a a;

                C1255a(a r1) {
                    this.a = r1;
                }

                @Override // java.lang.Runnable
                public void run() {
                    i r0 = this.a.b;
                    monitor-enter(r0);
                    Iterator<downloader.e> r1 = this.a.b.e.iterator();     // Catch: Throwable -> L10
                L6:
                    if (r1.hasNext() == false) goto L8;
                    r1.next().f(this.a.a);     // Catch: Throwable -> L10
                    goto L6
                L8:
                    monitor-exit(r0);     // Catch: Throwable -> L10
                    return;
                L10:
                    th = move-exception;
                    throw th;
                }
            }

            class b extends com.yy.base.taskexecutor.u.i {
                final /* synthetic */ a a;

                b(a r1) {
                    this.a = r1;
                }

                @Override // java.lang.Runnable
                public void run() {
                    i r0 = this.a.b;
                    monitor-enter(r0);
                    Iterator<downloader.e> r1 = this.a.b.e.iterator();     // Catch: Throwable -> L10
                L6:
                    if (r1.hasNext() == false) goto L8;
                    r1.next().d(this.a.a, -2, "unzip error!");     // Catch: Throwable -> L10
                    goto L6
                L8:
                    monitor-exit(r0);     // Catch: Throwable -> L10
                    return;
                L10:
                    th = move-exception;
                    throw th;
                }
            }

            a(i r1, downloader.c r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                File r0 = this.b.i();
                long r1 = r0.length();
                if (o.a(r0, this.b.j()) == false) goto L5;
                i r2 = this.b;
                com.yy.base.logger.m.l("BigFace_ResDownloader", "onComplete %s fileSize:%d md5:%s url:%s ", new Object[]{this.b.d, Integer.valueOf((int) r1), r2.c, r2.b});
                Runnable r3 = new C1255a(this);
            L6:
                com.yy.base.taskexecutor.u.W(r3);
                return;
            L5:
                i r4 = this.b;
                com.yy.base.logger.m.l("BigFace_ResDownloader", "onError %s fileSize:%d md5:%s url:%s ", new Object[]{this.b.d, Integer.valueOf((int) r1), r4.c, r4.b});
                r3 = new b(this);
                goto L6
            }
        }

        public i() {
            this.e = new ArrayList(1);
        }

        public static i h(FaceDbBean r5, int r6) {
            i r0 = new i();
            r0.c = r5.getMd5();
            String r1 = r5.getSvgaurl();
            r0.b = r1;
            downloader.c.a r2 = new downloader.c.a(r1, r0.i());
            r2.j(r6);
            r2.f(r0);
            r2.h("md5", r0.c);
            r2.m(true);
            r2.n(DownloadBussinessGroup.f);
            r2.q(r5.getFaceId());
            r2.p(ResDefine.a.a(0));
            r0.a = r2.a();
            com.yy.base.logger.m.l("BigFace_ResDownloader", "create dowloader:%s, %s!", new Object[]{r0.b, r5.getFaceId()});
            return r0;
        }

        @Override // downloader.e
        public /* synthetic */ void a(downloader.c r1, long r2, long r4, byte[] r6) {
            downloader.d.b(this, r1, r2, r4, r6);
        }

        @Override // downloader.e
        public void b(downloader.c r3) {
            monitor-enter(this);
            Iterator<downloader.e> r0 = this.e.iterator();     // Catch: Throwable -> L9
        L5:
            if (r0.hasNext() == false) goto L7;
            r0.next().b(r3);     // Catch: Throwable -> L9
            goto L5
        L7:
            monitor-exit(this);     // Catch: Throwable -> L9
            return;
        L9:
            th = move-exception;
            throw th;
        }

        @Override // downloader.e
        public void c(downloader.c r9, long r10, long r12) {
            monitor-enter(this);
            Iterator<downloader.e> r0 = this.e.iterator();     // Catch: Throwable -> L9
        L5:
            if (r0.hasNext() == false) goto L7;
            r0.next().c(r9, r10, r12);     // Catch: Throwable -> L9
            goto L5
        L7:
            monitor-exit(this);     // Catch: Throwable -> L9
            return;
        L9:
            th = move-exception;
            throw th;
        }

        @Override // downloader.e
        public void d(downloader.c r6, int r7, String r8) {
            com.yy.base.logger.m.l("BigFace_ResDownloader", "onError %s md5:%s url:%s ", new Object[]{this.d, this.c, this.b});
            monitor-enter(this);
            Iterator<downloader.e> r0 = this.e.iterator();     // Catch: Throwable -> L10
        L6:
            if (r0.hasNext() == false) goto L8;
            r0.next().d(r6, r7, r8);     // Catch: Throwable -> L10
            goto L6
        L8:
            monitor-exit(this);     // Catch: Throwable -> L10
            return;
        L10:
            th = move-exception;
            throw th;
        }

        @Override // downloader.e
        public /* synthetic */ void e(downloader.c r1) {
            downloader.d.a(this, r1);
        }

        @Override // downloader.e
        public void f(downloader.c r2) {
            com.yy.base.taskexecutor.u.q(new a(this, r2));
        }

        public synchronized void g(downloader.e r2) {
            monitor-enter(this);
            this.e.add(r2);     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }

        public File i() {
            return new File(o.i().getAbsolutePath(), this.c + ".zip");
        }

        public File j() {
            return new File(o.i().getAbsolutePath(), this.c);
        }

        public synchronized void k() {
            monitor-enter(this);
        L10:
            th = move-exception;
            throw th;
        L4:
            if (this.f == false) goto L7;
            monitor-exit(this);
            return;
        L7:
            com.yy.base.logger.m.l("BigFace_ResDownloader", "start %s md5:%s url:%s ", new Object[]{this.d, this.c, this.b});     // Catch: Throwable -> L10
            this.a.k();     // Catch: Throwable -> L10
            this.f = true;     // Catch: Throwable -> L10
            monitor-exit(this);
        }
    }

    private static final class j {
        private static final o a = null;

        static {
            a = new o(null);
        }

        static /* synthetic */ o a() {
            return a;
        }
    }

    static {
    }

    private o() {
        this.a = new ArrayList(2);
        this.b = com.yy.base.taskexecutor.u.k();
        this.c = new ArrayList();
        this.d = DownloadPauseManager.a.e(this);
    }

    /* synthetic */ o(a r1) {
        this();
    }

    static /* synthetic */ boolean a(File r0, File r1) {
        return v(r0, r1);
    }

    static /* synthetic */ boolean b(o r0, FaceDbBean r1) {
        return r0.t(r1);
    }

    static /* synthetic */ List c(o r0) {
        return r0.c;
    }

    static /* synthetic */ void d(o r0) {
        r0.j();
    }

    static /* synthetic */ com.yy.base.download.pause.c e(o r0) {
        return r0.d;
    }

    static /* synthetic */ ArrayList f(o r0) {
        return r0.a;
    }

    static /* synthetic */ boolean g(o r0, FaceDbBean r1, ArrayList r2, com.yy.hiyo.channel.base.callback.bigface.b r3) {
        return r0.p(r1, r2, r3);
    }

    static /* synthetic */ void h(o r0, FaceDbBean r1, ArrayList r2, com.yy.hiyo.channel.base.callback.bigface.b r3) {
        r0.q(r1, r2, r3);
    }

    static /* synthetic */ File i() {
        return m();
    }

    private void j() {
        this.b.execute(new c(this), 0);
    }

    private i k(FaceDbBean r6) {
        ArrayList<i> r0 = this.a;
        monitor-enter(r0);
        Iterator<i> r1 = this.a.iterator();     // Catch: Throwable -> L19
    L6:
        if (r1.hasNext() == false) goto L16;
        i r2 = r1.next();     // Catch: Throwable -> L19
        if (r2 == null) goto L6;
        if (p1.k(r2.c, r6.getMd5()) == false) goto L6;
        if (p1.k(r2.b, r6.getSvgaurl()) == false) goto L6;
        monitor-exit(r0);     // Catch: Throwable -> L19
        return r2;
    L16:
        monitor-exit(r0);     // Catch: Throwable -> L19
        return null;
    L19:
        th = move-exception;
        throw th;
    }

    public static o l() {
        return j.a();
    }

    private static File m() {
        if (w1.k0() == false) goto L8;
        File r0 = f;
        if (r0 == null) goto L8;
        return r0;
    L8:
        if (com.yy.base.g.f == false) goto L10;
        com.yy.base.utils.filestorage.b r1 = com.yy.base.utils.filestorage.b.l();
        boolean r2 = false;
    L11:
        f = r1.c(r2, "BigFace");
        return f;
    L10:
        r1 = com.yy.base.utils.filestorage.b.l();
        r2 = true;
        goto L11
    }

    private boolean p(FaceDbBean r8, ArrayList<String> r9, com.yy.hiyo.channel.base.callback.bigface.b r10) {
        File r11 = r(r8);
        if (r11 != null) goto L6;
        return false;
    L6:
        if (r10 == null) goto L21;
        HashMap r2 = new HashMap(2);
        Iterator<String> r12 = r9.iterator();
    L9:
        if (r12.hasNext() == false) goto L20;
        String r4 = r12.next();
        if (r4 == null) goto L9;
        File r5 = new File(r11, r4);
        if (r5.exists() == false) goto L18;
        if (r5.isFile() == false) goto L18;
        r2.put(r4, r5.getAbsolutePath());
    L18:
        com.yy.base.logger.m.d("BigFace_ResDownloader", "get res error, dir:%s exist but fileName:%s not exist!", new Object[]{r11.getAbsolutePath(), r4});
        return false;
    L20:
        com.yy.base.taskexecutor.u.W(new h(this, r10, r2));
    L21:
        return true;
    }

    private synchronized void q(FaceDbBean r9, ArrayList<String> r10, com.yy.hiyo.channel.base.callback.bigface.b r11) {
        monitor-enter(this);
        if (r9 != null) goto L35;
    L27:
        com.yy.base.taskexecutor.u.W(new e(this, r11));     // Catch: Throwable -> L30
        monitor-exit(this);
        return;
    L35:
    L30:
        th = move-exception;
        throw th;
    L5:
        if (p1.E(r9.getMd5()) == true) goto L27;
        if (r10 == null) goto L27;
        if (r10.size() <= 0) goto L27;
        if (p(r9, r10, r11) == false) goto L14;
        monitor-exit(this);
        return;
    L14:
        i r0 = k(r9);     // Catch: Throwable -> L30
        if (r0 != null) goto L24;
        r0 = i.h(r9, 150);     // Catch: Throwable -> L30
        ArrayList<i> r1 = this.a;     // Catch: Throwable -> L30
        monitor-enter(r1);     // Catch: Throwable -> L30
        this.a.add(r0);     // Catch: Throwable -> L21
        monitor-exit(r1);     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        throw th;     // Catch: Throwable -> L30
    L24:
        i r6 = r0;
        r6.g(new f(this, r6, r9, r10, r11));     // Catch: Throwable -> L30
        r6.k();     // Catch: Throwable -> L30
        monitor-exit(this);
    }

    private static synchronized File r(FaceDbBean r3) {
        monitor-enter(o.class);
        File r1 = new File(m(), r3.getMd5());     // Catch: Throwable -> L15
        if (w1.f0(r1) == false) goto L13;
        String[] r4 = r1.list();     // Catch: Throwable -> L15
        if (r4 == null) goto L13;
        if (r4.length <= 0) goto L13;
        monitor-exit(o.class);
        return r1;
    L13:
        monitor-exit(o.class);
        return null;
    L15:
        th = move-exception;
        throw th;
    }

    private boolean t(FaceDbBean r5) {
        if (r5 != null) goto L5;
    L24:
        Object[] r0 = new Object[1];
        if (r5 != null) goto L27;
        String r6 = "null";
    L28:
        r0[0] = r6;
        com.yy.base.logger.m.d("BigFace_ResDownloader", "preload params error : %s!", r0);
        return false;
    L27:
        r6 = r5.getFaceId();
        goto L28
    L5:
        if (p1.E(r5.getMd5()) == true) goto L24;
        if (p1.E(r5.getSvgaurl()) == true) goto L24;
        if (r(r5) == null) goto L13;
        return false;
    L13:
        if (k(r5) != null) goto L23;
        i r7 = i.h(r5, 10);
        r7.g(new d(this, r7));
        ArrayList<i> r2 = this.a;
        monitor-enter(r2);
        this.a.add(r7);     // Catch: Throwable -> L20
        monitor-exit(r2);     // Catch: Throwable -> L20
        r7.k();
        return true;
    L20:
        th = move-exception;
        throw th;
    L23:
        return false;
    }

    private static synchronized boolean v(File r7, File r8) {
        monitor-enter(o.class);
        if (r7 == null) goto L31;
        if (r8 == null) goto L31;
    L15:
        th = move-exception;
        throw th;
    L17:
        e = move-exception;
        com.yy.base.logger.m.d("BigFace_ResDownloader", "unizp %s", new Object[]{r7, e});     // Catch: Throwable -> L15
    L25:
        e = move-exception;
        w1.C(r8);     // Catch: Throwable -> L15
        com.yy.base.logger.m.e("BigFace_ResDownloader_FileUtilUnzip_", e);     // Catch: Throwable -> L15
        return false;
    L20:
        if (r8.exists() == false) goto L22;
        w1.C(r8);     // Catch: Throwable -> L15 Exception -> L25
    L22:
        w1.L0(r7.getAbsolutePath(), r8.getAbsolutePath(), "");     // Catch: Throwable -> L15 Exception -> L25
        w1.C(r7);     // Catch: Throwable -> L15 Exception -> L25
    L24:
        return true;
    L10:
        if (r8.exists() == false) goto L12;
        w1.C(r8);     // Catch: Throwable -> L15 Exception -> L17
    L12:
        w1.L0(r7.getAbsolutePath(), r8.getAbsolutePath(), "");     // Catch: Throwable -> L15 Exception -> L17
        w1.C(r7);     // Catch: Throwable -> L15 Exception -> L17
        monitor-exit(o.class);
        return true;
    L31:
        monitor-exit(o.class);
        return false;
    }

    @Override // com.yy.base.download.pause.d
    @NotNull
    public Set<PauseStrategy> EK() {
        HashSet r0 = new HashSet();
        r0.add(PauseStrategy.CHANNEL_BACKGROUND);
        r0.add(PauseStrategy.DRESS_MALL);
        r0.add(PauseStrategy.CLOUD_GAME);
        r0.add(PauseStrategy.CHANNEL_GAME_DOWNLOADING);
        return r0;
    }

    @Override // com.yy.base.download.pause.d
    @NotNull
    public DownloadPauseBusiness FJ() {
        return DownloadPauseBusiness.FaceResManager;
    }

    @Override // com.yy.base.download.pause.d
    public void Ml() {
    }

    @Override // com.yy.base.download.pause.d
    public void Wc() {
        j();
    }

    public synchronized void n(FaceDbBean r3, String r4, com.yy.hiyo.channel.base.callback.bigface.b r5) {
        monitor-enter(this);
        if (r3 != null) goto L20;
    L12:
        if (r5 != null) goto L14;
    L18:
        monitor-exit(this);
        return;
    L14:
        r5.onError(-1, "param error!");     // Catch: Throwable -> L10
        goto L18
    L20:
    L10:
        th = move-exception;
        throw th;
    L5:
        if (p1.E(r4) == true) goto L12;
        ArrayList<String> r0 = new ArrayList(1);     // Catch: Throwable -> L10
        r0.add(r4);     // Catch: Throwable -> L10
        o(r3, r0, r5);     // Catch: Throwable -> L10
        monitor-exit(this);
    }

    public synchronized void o(FaceDbBean r3, ArrayList<String> r4, com.yy.hiyo.channel.base.callback.bigface.b r5) {
        monitor-enter(this);
        this.b.execute(new g(this, r3, r4, r5), 0);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public void s(FaceDbBean r5) {
        this.b.execute(new a(this, r5), 0);
    }

    public void u(List<FaceDbBean> r5) {
        this.b.execute(new b(this, r5), 0);
    }
}
