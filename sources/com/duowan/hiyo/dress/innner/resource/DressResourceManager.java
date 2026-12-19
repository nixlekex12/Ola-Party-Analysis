package com.duowan.hiyo.dress.innner.resource;

import android.text.TextUtils;
import com.duowan.hiyo.dress.base.bean.DressResourceInfo;
import com.duowan.hiyo.dress.innner.DressMonitor;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.dowload.DownloadBussinessGroup;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.unifyconfig.config.DataConfig;
import com.yy.appbase.unifyconfig.config.p3;
import com.yy.base.download.pause.DownloadPauseBusiness;
import com.yy.base.download.pause.DownloadPauseManager;
import com.yy.base.download.pause.strategy.PauseStrategy;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.sword.SwordHelper;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.u1;
import com.yy.base.utils.w1;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.s0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DressResourceManager implements com.yy.base.download.pause.d {

    @NotNull
    public static final DressResourceManager a = null;

    @NotNull
    private static final Object b = null;

    @NotNull
    private static final kotlin.j c = null;

    @NotNull
    private static final kotlin.j d = null;

    @NotNull
    private static final ConcurrentHashMap<String, DressResourceInfo> f = null;

    @Nullable
    private static com.yy.base.download.pause.c g;
    private static boolean h;

    @NotNull
    private static final t i = null;

    public static final class a implements downloader.e {
        private long a;
        final /* synthetic */ DressResourceInfo b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ long e;

        a(DressResourceInfo r1, String r2, String r3, long r4) {
            this.b = r1;
            this.c = r2;
            this.d = r3;
            this.e = r4;
            this.a = -1;
        }

        public static /* synthetic */ void g() {
            i();
        }

        public static /* synthetic */ void h(int r0, DressResourceInfo r1, String r2, long r3, a r5) {
            j(r0, r1, r2, r3, r5);
        }

        private static final void i() {
            DressResourceManager.k(DressResourceManager.a);
        }

        private static final void j(int r9, DressResourceInfo r10, String r11, long r12, a r14) {
            Intrinsics.checkNotNullParameter(r10, "$info");
            Intrinsics.checkNotNullParameter(r11, "$errorInfo");
            Intrinsics.checkNotNullParameter(r14, "this$0");
            DressMonitor.INSTANCE.dressResourceDownloadFail(r9, r10.getUrl(), r11, System.currentTimeMillis() - r12, r14.a);
        }

        @Override // downloader.e
        public /* synthetic */ void a(downloader.c r1, long r2, long r4, byte[] r6) {
            downloader.d.b(this, r1, r2, r4, r6);
        }

        @Override // downloader.e
        public void b(@NotNull downloader.c r6) {
            Intrinsics.checkNotNullParameter(r6, "downloader");
            m.l("FTDressResourceManager", "dressDownloadRes start url: %s, path: %s, duration: %d, " + this.b.getModel(), new Object[]{this.c, this.d, Long.valueOf(System.currentTimeMillis() - this.e)});
            DressResourceManager.n(DressResourceManager.a, this.b, DressResourceInfo.State.DOWNLOADING);
        }

        @Override // downloader.e
        public void c(@NotNull downloader.c r3, long r4, long r6) {
            Intrinsics.checkNotNullParameter(r3, "downloader");
            if (this.a >= 0) goto L6;
            this.a = r4;
        L6:
            if (this.b.getTotalBytes() > 0) goto L9;
            this.b.setValue("kvo_total", Long.valueOf(r4));
            return;
        }

        @Override // downloader.e
        public void d(@NotNull downloader.c r9, final int r10, @NotNull final String r11) {
            Intrinsics.checkNotNullParameter(r9, "downloader");
            Intrinsics.checkNotNullParameter(r11, "errorInfo");
            m.d("FTDressResourceManager", "dressDownloadRes onError url: %s, path: %s error:%s, totalTime: %d, " + this.b.getModel(), new Object[]{this.c, this.d, r11, Long.valueOf(System.currentTimeMillis() - this.e)});
            if (r10 == 3) goto L5;
        L11:
            DressResourceManager r3 = DressResourceManager.a;
            DressResourceManager.n(r3, this.b, DressResourceInfo.State.FAIL);
            DressResourceManager.l(r3, new j());
        L13:
            if (l.F() == false) goto L20;
            if (r10 != 3) goto L20;
            if (kotlin.text.h.U(r11, "the download task with the same url", false, 2, null) == false) goto L20;
            throw new IllegalAccessException("装扮资源重复下载，找仁湛看");
        L20:
            DressResourceManager r12 = DressResourceManager.a;
            final DressResourceInfo r2 = this.b;
            final long r4 = this.e;
            DressResourceManager.l(r12, new k(r10, r2, r11, r4, this));
            return;
        L5:
            if (kotlin.text.h.U(r11, "the download task with the same url", false, 2, null) == false) goto L11;
            if (com.yy.base.utils.g.e() == true) goto L10;
            m.d("FTDressResourceManager", "装扮资源重复下载 " + this.c + ", " + this.b.getModel(), new Object[0]);
            goto L13
        L10:
            throw new IllegalAccessException("装扮资源重复下载，找仁湛看");
        }

        @Override // downloader.e
        public /* synthetic */ void e(downloader.c r1) {
            downloader.d.a(this, r1);
        }

        @Override // downloader.e
        public void f(@NotNull downloader.c r9) {
            Intrinsics.checkNotNullParameter(r9, "downloader");
            m.l("FTDressResourceManager", "dressDownloadRes success url: %s, path: %s, totalSize: %d, " + this.b.getModel(), new Object[]{this.c, this.d, Long.valueOf(System.currentTimeMillis() - this.e)});
            DressResourceManager.m(DressResourceManager.a, this.b, this.e, this.a);
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ DressResourceInfo a;

        public b(DressResourceInfo r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            SwordHelper.INSTANCE.extendLife(this.a.getFilePath());
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ DressResourceInfo a;

        public c(DressResourceInfo r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            SwordHelper.INSTANCE.extendLife(this.a.getFilePath());
        }
    }

    static {
        DressResourceManager r0 = new DressResourceManager();
        a = r0;
        b = new Object();
        c = kotlin.k.b(DressResourceManager$resDirPath$2.INSTANCE);
        d = kotlin.k.b(DressResourceManager$queueExecutor$2.INSTANCE);
        f = new ConcurrentHashMap();
        t r1 = new com.duowan.hiyo.dress.innner.resource.a();
        i = r1;
        z.i().p(com.yy.framework.core.e.p, r1);
        r0.w(1000, new com.duowan.hiyo.dress.innner.resource.b());
    }

    private DressResourceManager() {
    }

    private final String A() {
        return (String) c.getValue();
    }

    private static final void C(DressResourceInfo r3) {
        Intrinsics.checkNotNullParameter(r3, "$info");
        DressResourceManager r0 = a;
        r0.p(r3);
        if (r3.isFileValid() == true) goto L9;
        if (r3.getState() != DressResourceInfo.State.FAIL) goto L7;
        r3.setState(DressResourceInfo.State.NONE);
    L7:
        r0.v(r3);
        return;
    L9:
        if (u.O() == false) goto L11;
        u.S(new c(r3));
        return;
    L11:
        SwordHelper.INSTANCE.extendLife(r3.getFilePath());
    }

    public static /* synthetic */ DressResourceInfo E(DressResourceManager r0, String r1, DressResourceInfo.Model r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = DressResourceInfo.Model.NONE;
    L6:
        return r0.D(r1, r2);
    }

    private final boolean F() {
        return com.yy.base.utils.network.g.N(com.yy.base.g.b);
    }

    private final boolean G() {
        return com.yy.base.utils.network.g.Q(com.yy.base.g.b);
    }

    private final boolean H(DressResourceInfo r3) {
        if (r3.isFileValid() == false) goto L5;
    L9:
        return false;
    L5:
        if (r3.getState() != DressResourceInfo.State.NONE) goto L7;
    L8:
        return true;
    L7:
        if (r3.getState() != DressResourceInfo.State.FAIL) goto L9;
        goto L8
    }

    private static final void I(y r1) {
        if (r1.a != com.yy.framework.core.e.p) goto L8;
        DressResourceManager r2 = a;
        if (r2.F() == false) goto L9;
        r2.q();
        return;
    L9:
        return;
    }

    private static final void J() {
        a.q();
    }

    private final void K(final DressResourceInfo r8, final long r9, final long r11) {
        S(r8, DressResourceInfo.State.SUCCESS);
        x(new e(r8, r9, r11));
        w(500, new f(r8));
    }

    private static final void L(DressResourceInfo r8, long r9, long r11) {
        Intrinsics.checkNotNullParameter(r8, "$info");
        DressMonitor.INSTANCE.dressResourceDownloadSuccess(0, r8.getUrl(), System.currentTimeMillis() - r9, r11);
        a.q();
    }

    private static final void M(DressResourceInfo r1) {
        Intrinsics.checkNotNullParameter(r1, "$info");
        a.u(r1);
    }

    private static final void O() {
        a.q();
    }

    private final void P() {
        if (h == false) goto L5;
        return;
    L5:
        h = true;
        g = DownloadPauseManager.a.e(this);
    }

    private static final void R() {
        a.q();
    }

    private final void S(DressResourceInfo r4, DressResourceInfo.State r5) {
        m.l("FTDressResourceManager", "updateState state: " + r5 + ", info: " + r4 + ' ', new Object[0]);
        if (r5 != DressResourceInfo.State.SUCCESS) goto L5;
        r4.setFileValid(true);
    L5:
        r4.setState(r5);
    }

    public static /* synthetic */ void a() {
        j();
    }

    public static /* synthetic */ void b() {
        J();
    }

    public static /* synthetic */ void c(String r0) {
        t(r0);
    }

    public static /* synthetic */ void d(y r0) {
        I(r0);
    }

    public static /* synthetic */ void e() {
        O();
    }

    public static /* synthetic */ void f() {
        R();
    }

    public static /* synthetic */ void g(DressResourceInfo r0) {
        M(r0);
    }

    public static /* synthetic */ void h(DressResourceInfo r0) {
        C(r0);
    }

    public static /* synthetic */ void i(DressResourceInfo r0, long r1, long r3) {
        L(r0, r1, r3);
    }

    private static final void j() {
        a.o();
    }

    public static final /* synthetic */ void k(DressResourceManager r0) {
        r0.q();
    }

    public static final /* synthetic */ void l(DressResourceManager r0, Runnable r1) {
        r0.x(r1);
    }

    public static final /* synthetic */ void m(DressResourceManager r0, DressResourceInfo r1, long r2, long r4) {
        r0.K(r1, r2, r4);
    }

    public static final /* synthetic */ void n(DressResourceManager r0, DressResourceInfo r1, DressResourceInfo.State r2) {
        r0.S(r1, r2);
    }

    private final void o() {
        if (u1.a.a("50103") == false) goto L32;
        File r0 = new File(A());
        if (r0.exists() == true) goto L7;
    L9:
        boolean r1 = false;
    L11:
        if (r1 == true) goto L14;
        r0 = null;
    L14:
        if (r0 == null) goto L37;
        File[] r2 = r0.listFiles();
        if (r2 == null) goto L38;
        ArrayList r3 = new ArrayList();
        int r5 = r2.length;
        int r6 = 0;
    L18:
        if (r6 >= r5) goto L28;
        File r7 = r2[r6];
        if (r7.isFile() == false) goto L24;
        String r8 = r7.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r8, "it.absolutePath");
        if (kotlin.text.h.y(r8, ".zip", false, 2, null) == false) goto L24;
        boolean r9 = true;
    L25:
        if (r9 == false) goto L27;
        r3.add(r7);
    L27:
        r6 = r6 + 1;
    L24:
        r9 = false;
        goto L25
    L28:
        Iterator r4 = r3.iterator();
    L30:
        if (r4.hasNext() == false) goto L39;
        ((File) r4.next()).delete();
        goto L30
    L39:
        return;
    L38:
        return;
    L37:
        return;
    L7:
        if (r0.isDirectory() == false) goto L9;
        r1 = true;
        goto L11
    }

    private final void p(DressResourceInfo r5) {
        String r0 = r5.getFilePath();
        boolean r2 = false;
        if (r0.length() != 0) goto L5;
        boolean r1 = true;
    L6:
        if (r1 == false) goto L8;
        r0 = y(r5);
        r5.setFilePath(r0);
    L8:
        File r3 = new File(r0);
        if (w1.f0(r3) == false) goto L22;
        File[] r4 = r3.listFiles();
        if (r4 != null) goto L13;
    L19:
        if (r2 == false) goto L23;
        S(r5, DressResourceInfo.State.SUCCESS);
        return;
    L23:
        return;
    L13:
        if (r4.length != 0) goto L15;
        boolean r6 = true;
    L17:
        if ((!r6) != true) goto L19;
        r2 = true;
        goto L19
    L15:
        r6 = false;
        goto L17
    L22:
        return;
    L5:
        r1 = false;
        goto L6
    }

    private final void q() {
        com.yy.base.download.pause.c r0 = g;
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == false) goto L11;
        return;
    L11:
        if (F() == true) goto L13;
        return;
    L13:
        Collection<DressResourceInfo> r2 = f.values();
        Intrinsics.checkNotNullExpressionValue(r2, "resMap.values");
        Iterator<T> r3 = r2.iterator();
    L15:
        if (r3.hasNext() == false) goto L26;
        Object r4 = r3.next();
        DressResourceInfo r5 = (DressResourceInfo) r4;
        if (r5.getModel().getPriority() > DressResourceInfo.Model.PRE.getPriority()) goto L23;
        DressResourceManager r6 = a;
        Intrinsics.checkNotNullExpressionValue(r5, "it");
        if (r6.H(r5) == false) goto L23;
        if (CommonExtensionsKt.k(r5.getUrl()) == false) goto L23;
        boolean r7 = true;
    L24:
        if (r7 == false) goto L15;
    L27:
        DressResourceInfo r8 = (DressResourceInfo) r4;
        if (r8 == null) goto L30;
        p(r8);
        m.l("FTDressResourceManager", "checkPreDownload next: %s", new Object[]{r8});
        v(r8);
        return;
    L30:
        r();
        return;
    L23:
        r7 = false;
        goto L24
    L26:
        r4 = null;
        goto L27
    L5:
        if (r0.d0() != true) goto L7;
        r1 = true;
        goto L8
    }

    private final void r() {
        com.yy.base.download.pause.c r0 = g;
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == false) goto L11;
        return;
    L11:
        if (G() == true) goto L13;
        return;
    L13:
        Collection<DressResourceInfo> r2 = f.values();
        Intrinsics.checkNotNullExpressionValue(r2, "resMap.values");
        Iterator<T> r3 = r2.iterator();
    L15:
        if (r3.hasNext() == false) goto L24;
        Object r4 = r3.next();
        DressResourceInfo r5 = (DressResourceInfo) r4;
        if (r5.getModel().getPriority() > DressResourceInfo.Model.SILENCE.getPriority()) goto L21;
        DressResourceManager r6 = a;
        Intrinsics.checkNotNullExpressionValue(r5, "it");
        if (r6.H(r5) == false) goto L21;
        boolean r7 = true;
    L22:
        if (r7 == false) goto L15;
    L25:
        DressResourceInfo r8 = (DressResourceInfo) r4;
        if (r8 == null) goto L34;
        p(r8);
        m.l("FTDressResourceManager", "checkSilenceDownload next: %s", new Object[]{r8});
        v(r8);
        return;
    L34:
        return;
    L21:
        r7 = false;
        goto L22
    L24:
        r4 = null;
        goto L25
    L5:
        if (r0.d0() != true) goto L7;
        r1 = true;
        goto L8
    }

    private static final void t(String r5) {
        Intrinsics.checkNotNullParameter(r5, "$url");
        DressResourceManager r0 = a;
        DressResourceInfo r6 = E(r0, r5, null, 2, null);
        m.l("FTDressResourceManager", "deleteResource " + r6, new Object[0]);
        if (r6.getState() != DressResourceInfo.State.DOWNLOADING) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r6.getFilePath()) == true) goto L9;
        w1.D(r6.getFilePath());
        r6.setFileValid(false);
        r0.S(r6, DressResourceInfo.State.NONE);
        return;
    }

    private final void u(DressResourceInfo r9) {
        if (r9.isFileValid() == true) goto L5;
        return;
    L5:
        String r0 = r9.getUrl();
        int r2 = -1;
        int r1 = r0.length() - 1;
        boolean r3 = true;
        if (r1 < 0) goto L16;
    L7:
        int r5 = r1 - 1;
        if (r0.charAt(r1) != '.') goto L10;
        boolean r6 = true;
    L11:
        if (r6 == true) goto L12;
        if (r5 < 0) goto L16;
        r1 = r5;
        goto L7
    L12:
        r2 = r1;
        goto L16
    L10:
        r6 = false;
    L16:
        if (r2 <= 0) goto L18;
        String r4 = r9.getUrl().substring(r2);
        Intrinsics.checkNotNullExpressionValue(r4, "this as java.lang.String).substring(startIndex)");
    L20:
        if (r4.length() == 0) goto L23;
        r3 = false;
    L23:
        if (r3 == false) goto L25;
        r4 = ".zip";
    L25:
        w1.D(r9.getFilePath() + r4);
        return;
    L18:
        r4 = "";
        goto L20
    }

    private final void v(DressResourceInfo r9) {
        if (H(r9) == true) goto L6;
        q();
        return;
    L6:
        String r3 = r9.getUrl();
        String r4 = r9.getFilePath();
        if (TextUtils.isEmpty(r3) == false) goto L13;
        m.d("FTDressResourceManager", "download url isEmpty! filePath=" + r4, new Object[0]);
        S(r9, DressResourceInfo.State.FAIL);
        if (com.yy.base.g.f == true) goto L12;
        return;
    L12:
        throw new IllegalStateException("download url isEmpty! filePath=" + r4);
    L13:
        downloader.c.a r0 = new downloader.c.a(r3, r4);
        r0.r(true);
        r0.n(DownloadBussinessGroup.q);
        r0.m(true);
        r0.o("5");
        if (p1.G(r9.getFileMd5()) == false) goto L16;
        r0.h("md5", r9.getFileMd5());
    L16:
        r0.f(new a(r9, r3, r4, System.currentTimeMillis()));
        downloader.c r1 = r0.a();
        S(r9, DressResourceInfo.State.PENDING);
        r1.k();
    }

    private final void w(long r2, Runnable r4) {
        z().execute(r4, r2);
    }

    private final void x(Runnable r4) {
        z().execute(r4, 0);
    }

    private final String y(DressResourceInfo r3) {
        return A() + '/' + r3.getUrlMd5();
    }

    private final com.yy.base.taskexecutor.j z() {
        return (com.yy.base.taskexecutor.j) d.getValue();
    }

    @NotNull
    public final DressResourceInfo B(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        final DressResourceInfo r0 = D(r3, DressResourceInfo.Model.AT_ONCE);
        if (TextUtils.isEmpty(r3) == false) goto L10;
        if (com.yy.base.g.f == false) goto L10;
        throw new IllegalStateException("getResource url isEmpty!");
    L10:
        if (r0.isFileValid() == true) goto L13;
        x(new h(r0));
    L16:
        return r0;
    L13:
        if (u.O() == false) goto L15;
        u.S(new b(r0));
        goto L16
    L15:
        SwordHelper.INSTANCE.extendLife(r0.getFilePath());
        goto L16
    }

    @NotNull
    public final DressResourceInfo D(@NotNull String r4, @NotNull DressResourceInfo.Model r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r5, "model");
        ConcurrentHashMap<String, DressResourceInfo> r0 = f;
        if (r0.containsKey(r4) == false) goto L5;
        DressResourceInfo r1 = r0.get(r4);
    L6:
        if (r1 != null) goto L18;
        Object r2 = b;
        monitor-enter(r2);
        DressResourceInfo r3 = r0.get(r4);     // Catch: Throwable -> L15
        if (r3 != null) goto L12;
        r3 = new DressResourceInfo(r4);     // Catch: Throwable -> L15
        r0.put(r4, r3);     // Catch: Throwable -> L15
    L12:
        Unit r6 = Unit.a;     // Catch: Throwable -> L15
        monitor-exit(r2);
        r1 = r3;
    L15:
        th = move-exception;
        throw th;
    L18:
        DressResourceInfo r7 = r1;
        if (r7.getModel().getPriority() <= r5.getPriority()) goto L21;
        r7.setModel(r5);
    L21:
        return r7;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.base.download.pause.d
    @NotNull
    public Set<PauseStrategy> EK() {
        return s0.c(PauseStrategy.CHANNEL_BACKGROUND);
    }

    @Override // com.yy.base.download.pause.d
    @NotNull
    public DownloadPauseBusiness FJ() {
        return DownloadPauseBusiness.DressResourceManager;
    }

    @Override // com.yy.base.download.pause.d
    public void Ml() {
    }

    public final void N(@NotNull Collection<String> r4) {
        Intrinsics.checkNotNullParameter(r4, "urls");
        if (r4.isEmpty() == false) goto L5;
        return;
    L5:
        m.l("FTDressResourceManager", "preLoad size: " + r4.size(), new Object[0]);
        ArrayList r0 = new ArrayList();
        Iterator<T> r5 = r4.iterator();
    L7:
        if (r5.hasNext() == false) goto L11;
        Object r1 = r5.next();
        if (CommonExtensionsKt.k((String) r1) == false) goto L7;
        r0.add(r1);
        goto L7
    L11:
        Iterator r6 = r0.iterator();
    L13:
        if (r6.hasNext() == false) goto L15;
        a.D((String) r6.next(), DressResourceInfo.Model.PRE);
        goto L13
    L15:
        P();
        x(new com.duowan.hiyo.dress.innner.resource.c());
    }

    public final void Q(@NotNull Collection<String> r5) {
        Intrinsics.checkNotNullParameter(r5, "urls");
        if (r5.isEmpty() == false) goto L5;
        return;
    L5:
        m.l("FTDressResourceManager", "silenceLoad size: " + r5.size(), new Object[0]);
        DataConfig r0 = p3.b.a();
        if (r0 != null) goto L8;
    L10:
        boolean r1 = false;
    L11:
        if (r1 == false) goto L14;
        m.l("FTDressResourceManager", "silenceLoad enableSilence false", new Object[0]);
        return;
    L14:
        ArrayList r2 = new ArrayList();
        Iterator<T> r6 = r5.iterator();
    L16:
        if (r6.hasNext() == false) goto L20;
        Object r3 = r6.next();
        if (CommonExtensionsKt.k((String) r3) == false) goto L16;
        r2.add(r3);
        goto L16
    L20:
        Iterator r7 = r2.iterator();
    L22:
        if (r7.hasNext() == false) goto L24;
        a.D((String) r7.next(), DressResourceInfo.Model.SILENCE);
        goto L22
    L24:
        P();
        x(new g());
        return;
    L8:
        if (r0.getEnableSilence() == true) goto L10;
        r1 = true;
        goto L11
    }

    @Override // com.yy.base.download.pause.d
    public void Wc() {
        x(new d());
    }

    public final void s(@NotNull final String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        x(new i(r2));
    }
}
