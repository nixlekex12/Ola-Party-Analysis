package com.duowan.sword.plugin.javaoom;

import android.os.Build;
import android.os.SystemClock;
import com.duowan.sword.plugin.Issue;
import com.duowan.sword.plugin.PluginConfig;
import com.duowan.sword.plugin.SwordExecutor;
import com.duowan.sword.plugin.javaoom.hprof.ForkJvmHeapDumper;
import com.duowan.sword.plugin.javaoom.monitor.OOMFileManager;
import com.duowan.sword.plugin.javaoom.monitor.OOMPreferenceManager;
import com.duowan.sword.plugin.javaoom.monitor.analysis.AnalysisReceiver;
import com.duowan.sword.plugin.javaoom.monitor.analysis.HeapAnalysisService;
import com.duowan.sword.plugin.javaoom.monitor.tracker.e;
import com.duowan.sword.plugin.javaoom.monitor.tracker.f;
import com.duowan.sword.plugin.javaoom.monitor.tracker.g;
import com.duowan.sword.plugin.javaoom.monitor.tracker.model.SystemInfo;
import com.duowan.sword.plugin.loop.LoopPlugin;
import com.duowan.sword.plugin.s;
import com.duowan.sword.plugin.t;
import com.duowan.sword.utils.m;
import com.google.auto.service.AutoService;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.n;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@AutoService
public final class JavaLeakPlugin extends LoopPlugin<JavaLeakConfig> {

    @NotNull
    public static final a Companion = null;
    private static volatile boolean inWatcherDumping;

    @NotNull
    private List<Runnable> mForegroundPendingRunnables;
    private volatile boolean mHasDumped;
    private volatile boolean mHasProcessOldHprof;
    private volatile boolean mIsLoopPendingStart;
    private volatile boolean mIsLoopStarted;
    private long mMonitorInitTime;

    @NotNull
    private final List<com.duowan.sword.plugin.javaoom.monitor.tracker.d> mOOMTrackers;

    @NotNull
    private final List<String> mTrackReasons;

    @Nullable
    private com.duowan.sword.plugin.javaoom.watcher.c objectDestroyedListener;

    @NotNull
    private JavaLeakReportUploader reportUploader;

    @Nullable
    private com.duowan.sword.plugin.javaoom.watcher.b watcher;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final boolean a() {
            return JavaLeakPlugin.access$getInWatcherDumping$cp();
        }

        public final void b(boolean r1) {
            JavaLeakPlugin.access$setInWatcherDumping$cp(r1);
        }
    }

    @Metadata
    public static final class b implements JavaLeakReportUploader {
        final /* synthetic */ JavaLeakPlugin a;

        @Metadata
        public static final class a implements com.duowan.sword.plugin.c.a {
            final /* synthetic */ JavaLeakPlugin a;
            final /* synthetic */ File b;

            a(JavaLeakPlugin r1, File r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.duowan.sword.plugin.c.a
            public void onFail(@Nullable String r4) {
                s.b(this.a.getTAG(), "upload hprof report error: " + r4, new Object[0]);
                JavaLeakPlugin.uploadHeapReport$default(this.a, this.b, null, 2, null);
            }

            @Override // com.duowan.sword.plugin.c.a
            public void onSuccess(@Nullable String r4) {
                s.f(this.a.getTAG(), "upload hprof report success: " + r4, new Object[0]);
                this.a.uploadHeapReport(this.b, r4);
            }
        }

        b(JavaLeakPlugin r1) {
            this.a = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.duowan.sword.plugin.javaoom.JavaLeakReportUploader
        public void a(@Nullable File r5, @Nullable File r6, @NotNull JavaLeakReportUploader.HprofType r7) {
            Intrinsics.checkNotNullParameter(r7, "type");
            String r0 = null;
            if (this.a.isDebug() == false) goto L11;
            JavaLeakPlugin r8 = this.a;
            if (r5 == null) goto L7;
            String r9 = r5.getAbsolutePath();
        L8:
            if (r6 == null) goto L10;
            r0 = r6.getAbsolutePath();
        L10:
            r8.publishIssue(r9, r0);
            return;
        L7:
            r9 = null;
            goto L8
        L11:
            s.f(this.a.getTAG(), "upload hprof report isKeepHprof: " + ((JavaLeakConfig) this.a.getConfig()).getKeepHprof(), new Object[0]);
            if (((JavaLeakConfig) this.a.getConfig()).getKeepHprof() == false) goto L19;
            if (r6 == null) goto L19;
            if (r6.exists() == false) goto L19;
            com.duowan.sword.plugin.c r10 = t.j;
            if (r10 == null) goto L22;
            r10.a(r6, new a(this.a, r5));
            return;
        L22:
            return;
        L19:
            JavaLeakPlugin.uploadHeapReport$default(this.a, r5, null, 2, null);
        }
    }

    @Metadata
    public static final class c implements AnalysisReceiver.b {
        final /* synthetic */ JavaLeakPlugin a;
        final /* synthetic */ File b;
        final /* synthetic */ File c;

        c(JavaLeakPlugin r1, File r2, File r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.duowan.sword.plugin.javaoom.monitor.analysis.AnalysisReceiver.b
        public void onError() {
            s.b(this.a.getTAG(), "heap analysis error, do file delete", new Object[]{Boolean.TRUE});
            JavaLeakPlugin.Companion.b(false);
            this.b.delete();
            this.c.delete();
        }

        @Override // com.duowan.sword.plugin.javaoom.monitor.analysis.AnalysisReceiver.b
        public void onSuccess() {
            s.f(this.a.getTAG(), "heap analysis success, do upload", new Object[]{Boolean.TRUE});
            this.a.getReportUploader().a(this.c, this.b, JavaLeakReportUploader.HprofType.ORIGIN);
        }
    }

    @Metadata
    public static final class d implements com.duowan.sword.plugin.c.a {
        final /* synthetic */ JavaLeakPlugin a;
        final /* synthetic */ String b;

        d(JavaLeakPlugin r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.duowan.sword.plugin.c.a
        public void onFail(@Nullable String r4) {
            s.b(this.a.getTAG(), "upload heap report error: " + r4, new Object[0]);
            JavaLeakPlugin.Companion.b(false);
        }

        @Override // com.duowan.sword.plugin.c.a
        public void onSuccess(@Nullable String r7) {
            if (r7 == null) goto L5;
            JavaLeakPlugin r1 = this.a;
            String r2 = this.b;
            s.f(r1.getTAG(), "upload heap report success: " + r7, new Object[0]);
            r1.publishIssue(r7, r2);
        L5:
            JavaLeakPlugin.Companion.b(false);
        }
    }

    static {
        Companion = new a(null);
    }

    public JavaLeakPlugin() {
        this.mForegroundPendingRunnables = new ArrayList();
        this.mTrackReasons = new ArrayList();
        this.mOOMTrackers = r.r(new com.duowan.sword.plugin.javaoom.monitor.tracker.d[]{new com.duowan.sword.plugin.javaoom.monitor.tracker.c(), new f(), new com.duowan.sword.plugin.javaoom.monitor.tracker.b(), new e(), new com.duowan.sword.plugin.javaoom.monitor.tracker.a(), new g()});
        this.reportUploader = new b(this);
    }

    public static final /* synthetic */ boolean access$getInWatcherDumping$cp() {
        return inWatcherDumping;
    }

    public static final /* synthetic */ List access$getMTrackReasons$p(JavaLeakPlugin r0) {
        return r0.mTrackReasons;
    }

    public static final /* synthetic */ void access$processOldHprofFile(JavaLeakPlugin r0) {
        r0.processOldHprofFile();
    }

    public static final /* synthetic */ void access$setInWatcherDumping$cp(boolean r0) {
        inWatcherDumping = r0;
    }

    public static /* synthetic */ void b(JavaLeakPlugin r0) {
        m11startLoop$lambda2(r0);
    }

    public static /* synthetic */ void c(JavaLeakPlugin r0) {
        m9onCreate$lambda0(r0);
    }

    public static /* synthetic */ void d(JavaLeakPlugin r0, File r1, File r2, String r3) {
        m10startAnalysisService$lambda10(r0, r1, r2, r3);
    }

    public static /* synthetic */ void dumpAndAnalysis$default(JavaLeakPlugin r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L5;
        r1 = false;
    L5:
        r0.dumpAndAnalysis(r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean isExceedAnalysisTimes() {
        String r0 = getTAG();
        OOMPreferenceManager r1 = OOMPreferenceManager.a;
        s.f(r0, "OOMPreferenceManager.getAnalysisTimes:" + r1.c(), new Object[0]);
        if (isDebug() == false) goto L6;
        return false;
    L6:
        if (r1.c() <= ((JavaLeakConfig) getConfig()).getAnalysisMaxTimesPerVersion()) goto L8;
        boolean r2 = true;
    L9:
        if (r2 == false) goto L11;
        s.b(getTAG(), "current version is out of max analysis times!", new Object[0]);
    L11:
        return r2;
    L8:
        r2 = false;
        goto L9
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean isPluginEnable() {
        if (((JavaLeakConfig) getConfig()).getEnable() == true) goto L5;
    L11:
        return false;
    L5:
        if (isDebug() == true) goto L9;
        if (isVersionPermit() == false) goto L11;
    L9:
        if (isPluginInvalid() == true) goto L11;
        return true;
    }

    private final boolean isVersionPermit() {
        if (Build.VERSION.SDK_INT > 31) goto L5;
        return true;
    L5:
        return false;
    }

    private final void manualDumpHprof() {
        File[] r0 = OOMFileManager.h().listFiles();
        if (r0 != null) goto L5;
        r0 = new File[0];
    L5:
        File[] r1 = r0;
        int r2 = r1.length;
        int r3 = 0;
    L6:
        if (r3 >= r2) goto L8;
        File r4 = r1[r3];
        s.f(getTAG(), "manualDumpHprof upload:" + r4.getAbsolutePath(), new Object[0]);
        this.reportUploader.a(null, r4, JavaLeakReportUploader.HprofType.STRIPPED);
        r3 = r3 + 1;
        goto L6
    }

    /* JADX INFO: renamed from: onCreate$lambda-0, reason: not valid java name */
    private static final void m9onCreate$lambda0(JavaLeakPlugin r8) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        if (r8.isDebug() == false) goto L5;
        long r0 = 5000;
    L6:
        long r4 = r0;
        r8.mMonitorInitTime = SystemClock.elapsedRealtime();
        LoopPlugin.startLoop$default(r8, false, r4, 1, null);
        if (r8.isDebug() == true) goto L10;
        r8.publishStatSampleIssue(r8.getName());
    L10:
        if (r8.isDebug() == false) goto L13;
        com.duowan.sword.plugin.javaoom.watcher.b r1 = new com.duowan.sword.plugin.javaoom.watcher.b(r8);
        r8.watcher = r1;
        r1.q();
        return;
    L13:
        return;
    L5:
        r0 = PluginConstants.a.e();
        goto L6
    }

    private final void processOldHprofFile() {
        s.f(getTAG(), "processHprofFile", new Object[0]);
        if (this.mHasProcessOldHprof == false) goto L5;
        return;
    L5:
        this.mHasProcessOldHprof = true;
        reAnalysisHprof();
        manualDumpHprof();
    }

    public static /* synthetic */ void publishIssue$default(JavaLeakPlugin r1, String r2, String r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 2) == 0) goto L8;
        r3 = null;
    L8:
        r1.publishIssue(r2, r3);
    }

    private final void reAnalysisHprof() {
        File[] r0 = OOMFileManager.g().listFiles();
        if (r0 != null) goto L5;
        r0 = new File[0];
    L5:
        File[] r1 = r0;
        int r2 = r1.length;
        int r3 = 0;
    L6:
        if (r3 >= r2) goto L24;
        File r4 = r1[r3];
        if (r4.exists() == false) goto L23;
        String r5 = r4.getName();
        Intrinsics.checkNotNullExpressionValue(r5, "file.name");
        if (h.P(r5, t.l, false, 2, null) == true) goto L13;
        s.f(getTAG(), "delete other version files " + r4.getName(), new Object[0]);
    L12:
        r4.delete();
        goto L23
    L13:
        String r6 = r4.getCanonicalPath();
        Intrinsics.checkNotNullExpressionValue(r6, "file.canonicalPath");
        if (h.y(r6, ".hprof", false, 2, null) == false) goto L23;
        String r7 = r4.getCanonicalPath();
        Intrinsics.checkNotNullExpressionValue(r7, "file.canonicalPath");
        File r8 = new File(h.J(r7, ".hprof", ".json", false, 4, null));
        if (r8.exists() == true) goto L18;
        s.f(getTAG(), "create json file and then start service", new Object[0]);
        r8.createNewFile();
        Intrinsics.checkNotNullExpressionValue(r4, "file");
        startAnalysisService(r4, r8, "reanalysis");
        goto L23
    L18:
        String r9 = getTAG();
        if (r8.length() != 0) goto L21;
        String r10 = "last analysis isn't succeed, delete file";
    L22:
        s.f(r9, r10, new Object[]{Boolean.TRUE});
        r8.delete();
        goto L12
    L21:
        r10 = "delete old files";
    L23:
        r3 = r3 + 1;
        goto L6
    }

    private final void startAnalysisService(final File r8, final File r9, final String r10) {
        if (r8.length() != 0) goto L7;
        r8.delete();
        s.f(getTAG(), "hprof file size 0", new Object[]{Boolean.TRUE});
        return;
    L7:
        if (isInBackGround() == false) goto L10;
        s.b(getTAG(), "try startAnalysisService, but not foreground", new Object[0]);
        this.mForegroundPendingRunnables.add(new com.duowan.sword.plugin.javaoom.c(this, r8, r9, r10));
        return;
    L10:
        OOMPreferenceManager.a.e();
        com.duowan.sword.plugin.javaoom.monitor.analysis.a r5 = new com.duowan.sword.plugin.javaoom.monitor.analysis.a();
        r5.e(r10);
        com.duowan.sword.plugin.d r11 = t.f;
        if (r11 == null) goto L13;
        String r12 = r11.a();
    L14:
        r5.d(r12);
        r5.f(String.valueOf((SystemClock.elapsedRealtime() - this.mMonitorInitTime) / ((long) 1000)));
        HeapAnalysisService.f.a(getContext(), r8.getCanonicalPath(), r9.getCanonicalPath(), r5, new c(this, r8, r9));
        return;
    L13:
        r12 = null;
        goto L14
    }

    /* JADX INFO: renamed from: startAnalysisService$lambda-10, reason: not valid java name */
    private static final void m10startAnalysisService$lambda10(JavaLeakPlugin r1, File r2, File r3, String r4) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$hprofFile");
        Intrinsics.checkNotNullParameter(r3, "$jsonFile");
        Intrinsics.checkNotNullParameter(r4, "$reason");
        r1.startAnalysisService(r2, r3, r4);
    }

    /* JADX INFO: renamed from: startLoop$lambda-2, reason: not valid java name */
    private static final void m11startLoop$lambda2(final JavaLeakPlugin r7) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        SwordExecutor.f(SwordExecutor.a, 0, new JavaLeakPlugin$startLoop$2$1(r7), 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final LoopPlugin.b trackOOM() {
        SystemInfo.a.s();
        this.mTrackReasons.clear();
        Iterator<com.duowan.sword.plugin.javaoom.monitor.tracker.d> r0 = this.mOOMTrackers.iterator();
    L4:
        if (r0.hasNext() == false) goto L14;
        com.duowan.sword.plugin.javaoom.monitor.tracker.d r1 = r0.next();
        if (r1.d() == false) goto L4;
        if ((r1 instanceof e) == true) goto L13;
        if ((r1 instanceof g) == true) goto L13;
        this.mTrackReasons.add(r1.c());
    L13:
        publishStatSampleIssue(r1.c());
        goto L4
    L14:
        Iterator<T> r2 = this.mTrackReasons.iterator();
    L16:
        if (r2.hasNext() == false) goto L19;
        publishStatSampleIssue((String) r2.next());
        goto L16
    L19:
        if ((!this.mTrackReasons.isEmpty()) == false) goto L29;
        if (((JavaLeakConfig) getConfig()).getEnableHprofDumpAnalysis() == false) goto L29;
        if (isExceedAnalysisTimes() == false) goto L25;
        s.b(getTAG(), "Triggered, but exceed analysis times!", new Object[0]);
    L27:
        return LoopPlugin.b.C0305b.a;
    L25:
        SwordExecutor.f(SwordExecutor.a, 0, new C29292(this), 1, null);
    L29:
        return LoopPlugin.b.a.a;
    }

    public static /* synthetic */ void uploadHeapReport$default(JavaLeakPlugin r0, File r1, String r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        r0.uploadHeapReport(r1, r2);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    @NotNull
    public LoopPlugin.b call() {
        if (isVersionPermit() == true) goto L7;
        return LoopPlugin.b.C0305b.a;
    L7:
        if (this.mHasDumped == false) goto L11;
        return LoopPlugin.b.C0305b.a;
    L11:
        return trackOOM();
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ LoopPlugin.b call() {
        return call();
    }

    public final void dumpAndAnalysis(boolean r18) {
        s.f(getTAG(), "dumpAndAnalysis", new Object[0]);
        Result.a r0 = Result.Companion;     // Catch: Throwable -> L15
        if (OOMFileManager.m() == true) goto L7;
        s.b(getTAG(), "available space not enough", new Object[]{Boolean.TRUE});     // Catch: Throwable -> L15
    L13:
        Object r1 = Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L15
    L17:
        Throwable r2 = Result.m829exceptionOrNullimpl(r1);
        if (r2 == null) goto L23;
        inWatcherDumping = false;
        s.f(getTAG(), "onJvmThreshold Exception " + r2.getMessage(), new Object[]{Boolean.TRUE});
        return;
    L23:
        return;
    L7:
        if (this.mHasDumped == false) goto L10;
        if (r18 == true) goto L10;
        return;
    L10:
        if (r18 == false) goto L12;
        inWatcherDumping = true;     // Catch: Throwable -> L15
    L12:
        this.mHasDumped = true;     // Catch: Throwable -> L15
        Date r3 = new Date();     // Catch: Throwable -> L15
        File r4 = OOMFileManager.e(r3);     // Catch: Throwable -> L15
        File r5 = OOMFileManager.d(r3);     // Catch: Throwable -> L15
        r5.createNewFile();     // Catch: Throwable -> L15
        r5.setWritable(true);     // Catch: Throwable -> L15
        r5.setReadable(true);     // Catch: Throwable -> L15
        s.f(getTAG(), "hprof analysis dir:" + OOMFileManager.g(), new Object[0]);     // Catch: Throwable -> L15
        ForkJvmHeapDumper.getInstance().dump(r5.getAbsolutePath());     // Catch: Throwable -> L15
        s.f(getTAG(), "end hprof dump", new Object[]{Boolean.TRUE});     // Catch: Throwable -> L15
        Thread.sleep(1000);     // Catch: Throwable -> L15
        s.f(getTAG(), "start hprof analysis", new Object[0]);     // Catch: Throwable -> L15
        startAnalysisService(r5, r4, r.r0(this.mTrackReasons, null, null, null, 0, null, null, 63, null));     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        Result.a r6 = Result.Companion;
        r1 = Result.m826constructorimpl(n.a(th));
        goto L17
    }

    @Override // com.duowan.sword.plugin.Plugin
    public /* bridge */ /* synthetic */ PluginConfig fetchConfig() {
        return fetchConfig();
    }

    @Override // com.duowan.sword.plugin.Plugin
    @NotNull
    protected JavaLeakConfig fetchConfig() {
        com.duowan.sword.plugin.a r0 = t.g;
        JavaLeakConfig r1 = null;
        if (r0 == null) goto L5;
        String r2 = r0.c(this);
    L7:
        if (m.a.a(r2) == true) goto L9;
        s.a(getTAG(), "java leak plugin init, Memory Config  from cloud:" + r2, new Object[0]);
        r1 = (JavaLeakConfig) com.duowan.sword.utils.c.a(r2, JavaLeakConfig.class);
    L9:
        if (r1 != null) goto L13;
        r1 = new JavaLeakConfig();
        if (t.f() == false) goto L13;
        r1.setEnable(true);
    L13:
        return r1;
    L5:
        r2 = null;
        goto L7
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.duowan.sword.plugin.loop.LoopPlugin
    protected long getLoopInterval() {
        return ((JavaLeakConfig) getConfig()).getLoopInterval();
    }

    @NotNull
    public final List<Runnable> getMForegroundPendingRunnables() {
        return this.mForegroundPendingRunnables;
    }

    public final boolean getMHasDumped() {
        return this.mHasDumped;
    }

    @Override // com.duowan.sword.plugin.Plugin
    @NotNull
    public String getName() {
        return "java-leak";
    }

    @Nullable
    public final com.duowan.sword.plugin.javaoom.watcher.c getObjectDestroyedListener() {
        return this.objectDestroyedListener;
    }

    @NotNull
    public final JavaLeakReportUploader getReportUploader() {
        return this.reportUploader;
    }

    @Nullable
    public final com.duowan.sword.plugin.javaoom.watcher.b getWatcher() {
        return this.watcher;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.duowan.sword.plugin.Plugin
    protected void onCreate() {
        s.f(getTAG(), "java leak plugin init,  config: %s", new Object[]{((JavaLeakConfig) getConfig()).toString()});
        if (isPluginEnable() == false) goto L11;
        OOMPreferenceManager.a.f(new AnonymousClass1(this));
        OOMFileManager.l(new AnonymousClass2(this));
        Iterator<com.duowan.sword.plugin.javaoom.monitor.tracker.d> r0 = this.mOOMTrackers.iterator();
    L6:
        if (r0.hasNext() == false) goto L8;
        r0.next().b((JavaLeakConfig) getConfig());
        goto L6
    L8:
        SwordExecutor.a.execute(new com.duowan.sword.plugin.javaoom.a(this));
        return;
    }

    @Override // com.duowan.sword.plugin.loop.LoopPlugin, com.duowan.sword.plugin.Plugin
    protected void onDestroy() {
        stopLoop();
    }

    @Override // com.duowan.sword.plugin.loop.LoopPlugin, com.duowan.sword.plugin.Plugin
    protected void onForeground(boolean r9) {
        setInBackGround(!r9);
        if (r9 == true) goto L5;
        this.mIsLoopPendingStart = this.mIsLoopStarted;
        s.f(getTAG(), "background", new Object[0]);
        stopLoop();
        return;
    L5:
        if (this.mHasDumped == false) goto L7;
    L9:
        Iterator<T> r10 = this.mForegroundPendingRunnables.iterator();
    L11:
        if (r10.hasNext() == false) goto L13;
        ((Runnable) r10.next()).run();
        goto L11
    L13:
        this.mForegroundPendingRunnables.clear();
        return;
    L7:
        if (this.mIsLoopPendingStart == false) goto L9;
        s.f(getTAG(), "foreground", new Object[0]);
        LoopPlugin.startLoop$default(this, false, 0, 3, null);
        goto L9
    }

    public final void publishIssue(@Nullable String r10, @Nullable String r11) {
        String r1 = getTAG();     // Catch: Exception -> L25
        PluginConstants r4 = PluginConstants.a;     // Catch: Exception -> L25
        boolean r5 = true;
        s.f(r1, "publish memory issue leakObjectName: %s, reportPath: %s, hprofPath: %s", new Object[]{r4.f(), r10, r11});     // Catch: Exception -> L25
        Issue r2 = Issue.newIssue(this);     // Catch: Exception -> L25
        JSONObject r3 = new JSONObject();     // Catch: Exception -> L25
        if (isDebug() == false) goto L20;
        r3.put(RemoteMessageConst.Notification.TAG, "leak");     // Catch: Exception -> L25
        if (r4.f().length() > 0) goto L10;
        r5 = false;
    L10:
        if (r5 == false) goto L12;
        r2.setKey(r4.f());     // Catch: Exception -> L25
        r3.put("leak_obj", r4.f());     // Catch: Exception -> L25
    L12:
        r2.setDesc("发现泄露：" + r4.f());     // Catch: Exception -> L25
        File r6 = new File(r10);     // Catch: Exception -> L25
        new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss", Locale.CHINESE).format(new Date());     // Catch: Exception -> L25
        if (r6.exists() == false) goto L15;
        r3.put("report_path", r6.getAbsolutePath());     // Catch: Exception -> L25
    L15:
        if (r11 == null) goto L19;
        File r12 = new File(r11);     // Catch: Exception -> L25
        if (r12.exists() == false) goto L19;
        r3.put("hprof_path", r12.getAbsolutePath());     // Catch: Exception -> L25
    L19:
        inWatcherDumping = false;     // Catch: Exception -> L25
        r4.h("");     // Catch: Exception -> L25
    L23:
        r2.setContent(r3);     // Catch: Exception -> L25
        publishIssueAndMark(r2);     // Catch: Exception -> L25
        return;
    L20:
        r3.put(RemoteMessageConst.Notification.TAG, "topping");     // Catch: Exception -> L25
        r3.put("report_path", r10);     // Catch: Exception -> L25
        if (r11 == null) goto L23;
        r3.put("hprof_path", r11);     // Catch: Exception -> L25
    L25:
        e = move-exception;
        s.f(getTAG(), "publishIssue error: " + e.getMessage(), new Object[0]);
    }

    @Override // com.duowan.sword.plugin.Plugin
    public int sampleLevel() {
        return 3;
    }

    public final void setMForegroundPendingRunnables(@NotNull List<Runnable> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.mForegroundPendingRunnables = r2;
    }

    public final void setMHasDumped(boolean r1) {
        this.mHasDumped = r1;
    }

    public final void setObjectDestroyedListener(@Nullable com.duowan.sword.plugin.javaoom.watcher.c r1) {
        this.objectDestroyedListener = r1;
    }

    public final void setReportUploader(@NotNull JavaLeakReportUploader r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.reportUploader = r2;
    }

    public final void setWatcher(@Nullable com.duowan.sword.plugin.javaoom.watcher.b r1) {
        this.watcher = r1;
    }

    @Override // com.duowan.sword.plugin.loop.LoopPlugin
    public void startLoop(boolean r4, boolean r5, long r6) {
        if (isPluginInvalid() == true) goto L13;
        if (com.duowan.sword.utils.e.c(getContext()) == true) goto L7;
        return;
    L7:
        s.f(getTAG(), "startLoop()", new Object[0]);
        if (this.mIsLoopStarted == false) goto L10;
        return;
    L10:
        this.mIsLoopStarted = true;
        super.startLoop(r4, r5, r6);
        getLoopHandler().postDelayed(new com.duowan.sword.plugin.javaoom.b(this), r6);
        return;
    L13:
        if (isDebug() == true) goto L16;
        return;
    L16:
        throw new RuntimeException("plugin is invalid");
    }

    @Override // com.duowan.sword.plugin.loop.LoopPlugin
    public void stopLoop() {
        if (isPluginInvalid() == true) goto L10;
        if (com.duowan.sword.utils.e.c(getContext()) == true) goto L7;
        return;
    L7:
        super.stopLoop();
        s.f(getTAG(), "stopLoop()", new Object[0]);
        this.mIsLoopStarted = false;
        return;
    L10:
        if (isDebug() == true) goto L13;
        return;
    L13:
        throw new RuntimeException("plugin is invalid");
    }

    public final void uploadHeapReport(@Nullable File r3, @Nullable String r4) {
        if (r3 == null) goto L7;
        com.duowan.sword.plugin.c r0 = t.j;
        if (r0 == null) goto L8;
        r0.a(r3, new d(this, r4));
        return;
    L8:
        return;
    }

    public final void watch(@NotNull Object r2) {
        Intrinsics.checkNotNullParameter(r2, "obj");
        if (isPluginInvalid() == false) goto L5;
        return;
    L5:
        com.duowan.sword.plugin.javaoom.watcher.c r0 = this.objectDestroyedListener;
        if (r0 == null) goto L9;
        r0.a(r2);
        return;
    }
}
