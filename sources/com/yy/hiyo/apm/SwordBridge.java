package com.yy.hiyo.apm;

import android.app.Application;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.opensource.svgaplayer.DownSampleStrategy;
import com.opensource.svgaplayer.a0;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.appbase.unifyconfig.config.DymDownSamplerConfig;
import com.yy.appbase.unifyconfig.config.DymMemoryCacheConfig;
import com.yy.appbase.unifyconfig.config.DymSkipFrameConfig;
import com.yy.appbase.unifyconfig.config.SVGAData;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.sword.SwordHelper;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.DontProguardClass;
import com.yy.framework.core.t;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.q;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public class SwordBridge {
    private static AtomicBoolean hasInited;
    private static t sNotify;

    class a implements t {
        a() {
        }

        public static /* synthetic */ void a() {
            b();
        }

        private static /* synthetic */ void b() {
            z.i().t(com.yy.framework.core.e.i, SwordBridge.access$000());
            z.i().t(com.yy.framework.core.e.j, SwordBridge.access$000());
        }

        @Override // com.yy.framework.core.t
        public void notify(y r4) {
            int r5 = r4.a;
            if (r5 != com.yy.framework.core.e.i) goto L5;
        L12:
            SwordHelper.start();     // Catch: Exception -> L8
        L10:
            u.X(new com.yy.hiyo.apm.d(), 1000);
            return;
        L8:
            e = move-exception;
            m.c("SwordBridge", "start sword error", e, new Object[0]);
            goto L10
        L5:
            if (r5 == com.yy.framework.core.e.j) goto L12;
        }
    }

    class b implements com.yy.appbase.service.oos.b {
        final /* synthetic */ com.duowan.sword.plugin.c.a a;

        b(com.duowan.sword.plugin.c.a r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(UploadObjectRequest r3, int r4, Exception r5) {
            this.a.onFail("upload failed, code: " + r4 + ", exception= " + r5);
        }

        @Override // com.yy.appbase.service.oos.b
        public /* synthetic */ boolean c() {
            return com.yy.appbase.service.oos.a.a(this);
        }

        @Override // com.yy.appbase.service.oos.b
        public void d(UploadObjectRequest r2) {
            this.a.onSuccess(r2.mUrl);
        }
    }

    class c implements com.opensource.svgaplayer.utils.log.b {
        c() {
        }

        @Override // com.opensource.svgaplayer.utils.log.b
        public void debug(@NonNull String r1, @NonNull String r2) {
        }

        @Override // com.opensource.svgaplayer.utils.log.b
        public void error(@NonNull String r2, @Nullable String r3, @Nullable Throwable r4) {
            m.c(r2, r3, r4, new Object[0]);
        }

        @Override // com.opensource.svgaplayer.utils.log.b
        public void info(@NonNull String r2, @NonNull String r3) {
            m.l(r2, r3, new Object[0]);
        }

        @Override // com.opensource.svgaplayer.utils.log.b
        public void verbose(@NonNull String r1, @NonNull String r2) {
        }

        @Override // com.opensource.svgaplayer.utils.log.b
        public void warn(@NonNull String r2, @NonNull String r3) {
            m.w(r2, r3, new Object[0]);
        }
    }

    class d implements com.opensource.svgaplayer.d.a {
        d() {
        }

        @Override // com.opensource.svgaplayer.d.a
        public void a(@NonNull String r1, @Nullable Bitmap r2, long r3, int r5) {
        }
    }

    class e implements DefaultWindow.a {
        e() {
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
        public void e(DefaultWindow r3) {
            if (SwordHelper.NON_SINGLE_PAGE_WINDOW_LST.contains(r3.getWindowName()) == false) goto L5;
            return;
        L5:
            SwordHelper.checkViewLevelAndOverDraw(r3, r3.getWindowName());
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public void f(DefaultWindow r1) {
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
        public void l(DefaultWindow r1) {
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public void n(DefaultWindow r1) {
            SwordHelper.detachViewLevelAndOverDraw(r1);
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

    static {
        hasInited = new AtomicBoolean(false);
        sNotify = new a();
        if (g.c() == false) goto L5;
        z r0 = z.i();
        int r1 = com.yy.framework.core.e.j;
    L6:
        r0.p(r1, sNotify);
        return;
    L5:
        r0 = z.i();
        r1 = com.yy.framework.core.e.i;
        goto L6
    }

    public SwordBridge() {
    }

    public static /* synthetic */ void a(File r0, com.duowan.sword.plugin.c.a r1) {
        lambda$install$0(r0, r1);
    }

    static /* synthetic */ t access$000() {
        return sNotify;
    }

    public static void hideDashBoard() {
        SwordHelper.hideDashboard();
    }

    private static void initDefaultSVGA(Application r18) {
        m.l("SwordBridge", "initSVGA witch default config", new Object[0]);
        boolean r3 = true;
        if (g.c() == false) goto L5;
        int r9 = 2;
    L6:
        a0 r1 = new a0(false, 10, 0.1f, 0.2f, r9);
        if (g.c() == false) goto L9;
        DownSampleStrategy r4 = DownSampleStrategy.MEMORY;
    L10:
        com.opensource.svgaplayer.a r2 = new com.opensource.svgaplayer.a(false, r4, 2, false, 0.1f, 100, 100);
        com.opensource.svgaplayer.c r5 = new com.opensource.svgaplayer.c(true, 1.0f);
        com.opensource.svgaplayer.g.a r6 = new com.opensource.svgaplayer.g.a();
        if (g.f == true) goto L13;
    L15:
        r3 = false;
    L16:
        initSVGAInner(r18, r6.b(r3).f(false).e(r1).c(r2).d(r5).a());
        return;
    L13:
        if (com.yy.base.env.m.e == true) goto L15;
    L9:
        r4 = DownSampleStrategy.BALANCED;
        goto L10
    L5:
        r9 = 1;
        goto L6
    }

    private static void initSVGA(Application r0) {
        initDefaultSVGA(r0);
    }

    private static void initSVGAInner(Application r0, com.opensource.svgaplayer.g r1) {
        com.opensource.svgaplayer.d.k(r0, r1);
        com.opensource.svgaplayer.utils.log.e r2 = com.opensource.svgaplayer.utils.log.e.a;
        if (g.f == false) goto L5;
    L8:
        boolean r3 = true;
    L9:
        r2.e(r3);
        r2.b(new c());
        if (g.f == true) goto L12;
        return;
    L12:
        if (com.yy.base.env.m.e == true) goto L16;
        com.opensource.svgaplayer.d.a.r(new d());
        return;
    L16:
        return;
    L5:
        if (g.c() == false) goto L8;
        r3 = false;
        goto L9
    }

    public static void install(Application r3) {
        if (hasInited.getAndSet(true) == false) goto L10;
        return;
    L10:
        SwordHelper.init(new com.yy.hiyo.apm.c());     // Catch: Exception -> L7
        initSVGA(r3);     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        m.c("SwordBridge", "install sword error", e, new Object[0]);
    }

    private static /* synthetic */ void lambda$install$0(File r3, com.duowan.sword.plugin.c.a r4) {
        ((com.yy.appbase.service.y) ServiceManagerProxy.getService(com.yy.appbase.service.y.class)).bf(r3.getName(), r3.getAbsolutePath(), new b(r4));
    }

    public static void showDashBoard() {
        SwordHelper.showDashboard();
    }

    public static void startViewCanary() {
        if (g.f == true) goto L5;
        return;
    L5:
        DefaultWindow.addGlobalMonitor(new e());
    }

    public static void updateSVGAConfig(SVGAData r0) {
        if (r0 == null) goto L5;
        updateSVGAConfigInner(r0);
        return;
    }

    private static void updateSVGAConfigInner(SVGAData r13) {
        if (r13 == null) goto L43;
        boolean r0 = true;
        m.l("SwordBridge", "initSVGA witch config: %s", new Object[]{r13.toString()});
        DymSkipFrameConfig r1 = r13.getSkipFrameConfig();
        if (g.e != 3) goto L8;
        if (r1.getEnableOnHighPhone() == false) goto L8;
    L14:
        if (r1.getEnabled() == false) goto L16;
        boolean r5 = true;
    L17:
        float r8 = r1.getMinRate();
        float r9 = r1.getMaxRate();
        boolean r4 = g.c();
        int r2 = r1.getLowMemoryMultiplier();
        if (r4 == true) goto L21;
        r2 = r2 / 2;
    L21:
        a0 r3 = new a0(r5, 10, r8, r9, r2);
        DymDownSamplerConfig r6 = r13.getDownSamplerConfig();
        boolean r7 = r6.getEnabled();
        DownSampleStrategy r10 = r6.getDownSampleStrategy();
        int r11 = r6.getMaxSampleSize();
        if (g.c() == true) goto L24;
    L26:
        boolean r12 = false;
    L27:
        com.opensource.svgaplayer.a r14 = new com.opensource.svgaplayer.a(r7, r10, r11, r12, r6.getSimilarThreshold(), r6.getIgnoreWidthThreshold(), r6.getIgnoreHeightThreshold());
        DymMemoryCacheConfig r15 = r13.getMemoryCacheConfig();
        if (g.c() == false) goto L32;
        if (r15.getEnableOnLowPhone() == true) goto L32;
    L34:
        boolean r16 = false;
    L35:
        com.opensource.svgaplayer.c r17 = new com.opensource.svgaplayer.c(r16, r15.getMultiplier());
        com.opensource.svgaplayer.g.a r18 = new com.opensource.svgaplayer.g.a();
        if (g.f == true) goto L38;
    L40:
        r0 = false;
    L41:
        com.opensource.svgaplayer.d.t(r18.b(r0).f(false).e(r3).c(r14).d(r17).a());
        return;
    L38:
        if (com.yy.base.env.m.e == true) goto L40;
    L32:
        if (r15.getEnabled() == false) goto L34;
        r16 = true;
        goto L35
    L24:
        if (r6.getForceSampleToHalf() == false) goto L26;
        r12 = true;
    L16:
        r5 = false;
    L8:
        if (g.e != 2) goto L12;
        if (r1.getEnableOnMiddlePhone() == true) goto L14;
    L12:
        if (g.c() == false) goto L16;
    }
}
