package com.duowan.sword.plugin.basicPerf;

import android.system.Os;
import com.duowan.sword.plugin.PluginConfig;
import com.duowan.sword.plugin.PluginFileManager;
import com.duowan.sword.plugin.c;
import com.duowan.sword.plugin.loop.LoopPlugin;
import com.duowan.sword.plugin.m;
import com.duowan.sword.plugin.monitor.base.d;
import com.duowan.sword.plugin.s;
import com.duowan.sword.plugin.t;
import com.google.auto.service.AutoService;
import com.yy.appbase.kvo.UserInfoKS;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.io.g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import kotlin.n;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@AutoService
public final class BasicPerfPlugin extends LoopPlugin<BasicPerfConfig> implements m {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private static final String GLOBAL_JSON = null;

    @NotNull
    private static final String SCENE_JSON_FORMAT = null;
    private static final long uniqueId = 0;

    @NotNull
    private String currentScene;

    @NotNull
    private final BasicPerfData globalBasicPerfData;
    private int lastGlobalFdCount;
    private int lastGlobalThreadCount;
    private int overFDThresholdCount;
    private int overThresholdCount;

    @NotNull
    private final Map<String, BasicPerfData> sceneBasicPerfData;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public static final class b implements c.a {
        final /* synthetic */ Function1<String, Unit> a;
        final /* synthetic */ BasicPerfPlugin b;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super String, Unit> r1, BasicPerfPlugin r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.duowan.sword.plugin.c.a
        public void onFail(@Nullable String r4) {
            this.a.invoke(null);
            s.b(this.b.getTAG(), "upload report file error: " + r4, new Object[0]);
        }

        @Override // com.duowan.sword.plugin.c.a
        public void onSuccess(@Nullable String r4) {
            this.a.invoke(r4);
            s.f(this.b.getTAG(), "upload report file success: " + r4, new Object[0]);
        }
    }

    static {
        Companion = new a(null);
        long r0 = System.currentTimeMillis();
        uniqueId = r0;
        GLOBAL_JSON = "global_" + r0 + ".json";
        SCENE_JSON_FORMAT = "scene_%s_" + r0 + ".json";
    }

    public BasicPerfPlugin() {
        this.globalBasicPerfData = new BasicPerfData(null, 0, 0, 0, 0, 0, null, null, 255, null);
        this.currentScene = "";
        this.sceneBasicPerfData = new LinkedHashMap();
    }

    public static final /* synthetic */ void access$getOverThresholdFileUrl(BasicPerfPlugin r0, String r1, Function1 r2) {
        r0.getOverThresholdFileUrl(r1, r2);
    }

    public static final /* synthetic */ long access$getUniqueId$cp() {
        return uniqueId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void dumpFdIfNeed(int r12) {
        if (r12 > ((BasicPerfConfig) getConfig()).getFdThreshold()) goto L5;
        return;
    L5:
        if (((BasicPerfConfig) getConfig()).getNeedThresholdGap() == true) goto L7;
    L10:
        boolean r13 = true;
    L11:
        if (r13 == false) goto L55;
        int r14 = this.overFDThresholdCount + 1;
        this.overFDThresholdCount = r14;
        if (r14 <= ((BasicPerfConfig) getConfig()).getMaxOverThresholdCount()) goto L15;
        return;
    L15:
        s.i(getTAG(), "over threshold dumpFdIfNeed", new Object[0]);
        Result.a r15 = Result.Companion;     // Catch: Throwable -> L18
        Object r16 = Result.m826constructorimpl(new File("/proc/self/fd").listFiles());     // Catch: Throwable -> L18
    L21:
        if (Result.m829exceptionOrNullimpl(r16) == null) goto L24;
        s.f(getTAG(), "/proc/self/fd child files is empty", new Object[0]);
        r16 = new File[0];
    L24:
        File[] r17 = (File[]) r16;
        if (r17 == null) goto L38;
        Collection r0 = new ArrayList(r17.length);
        int r1 = r17.length;
        int r3 = 0;
    L27:
        if (r3 >= r1) goto L39;
        File r4 = r17[r3];
        Result.a r5 = Result.Companion;     // Catch: Throwable -> L31
        Object r6 = Result.m826constructorimpl(Os.readlink(r4.getPath()));     // Catch: Throwable -> L31
    L34:
        if (Result.m829exceptionOrNullimpl(r6) == null) goto L37;
        r6 = "failed to read link " + r4.getPath();
    L37:
        r0.add((String) r6);
        r3 = r3 + 1;
    L31:
        th = move-exception;
        Result.a r7 = Result.Companion;
        r6 = Result.m826constructorimpl(n.a(th));
    L39:
        s.a(getTAG(), "fdNames = " + r0, new Object[0]);
        File r18 = PluginFileManager.c(getName(), "fds.txt");
        Result.a r2 = Result.Companion;     // Catch: Throwable -> L42
        g.n(r18, r.r0(r.I0(r0), ",", null, null, 0, null, null, 62, null), null, 2, null);     // Catch: Throwable -> L42
        Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L42
        return;
    L42:
        th = move-exception;
        Result.a r8 = Result.Companion;
        Result.m826constructorimpl(n.a(th));
        return;
    L38:
        r0 = r.m();
    L18:
        th = move-exception;
        Result.a r9 = Result.Companion;
        r16 = Result.m826constructorimpl(n.a(th));
        goto L21
    L55:
        return;
    L7:
        if (r12 >= (this.lastGlobalFdCount - 50)) goto L10;
        r13 = false;
        goto L11
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void dumpThreadIfNeed(int r14) {
        if (r14 > ((BasicPerfConfig) getConfig()).getThreadThreshold()) goto L5;
        return;
    L5:
        if (((BasicPerfConfig) getConfig()).getNeedThresholdGap() == true) goto L7;
    L10:
        boolean r15 = true;
    L11:
        if (r15 == false) goto L65;
        int r16 = this.overThresholdCount + 1;
        this.overThresholdCount = r16;
        if (r16 <= ((BasicPerfConfig) getConfig()).getMaxOverThresholdCount()) goto L15;
        return;
    L15:
        s.i(getTAG(), "over threshold dumpThreadIfNeed", new Object[0]);
        Result.a r17 = Result.Companion;     // Catch: Throwable -> L18
        Object r18 = Result.m826constructorimpl(new File("/proc/self/task").listFiles());     // Catch: Throwable -> L18
    L21:
        if (Result.m829exceptionOrNullimpl(r18) == null) goto L24;
        s.f(getTAG(), "/proc/self/task child files is empty", new Object[0]);
        r18 = new File[0];
    L24:
        File[] r19 = (File[]) r18;
        if (r19 == null) goto L45;
        ArrayList r4 = new ArrayList(r19.length);
        int r5 = r19.length;
        int r6 = 0;
    L27:
        if (r6 >= r5) goto L38;
        File r7 = r19[r6];
        Result.a r8 = Result.Companion;     // Catch: Throwable -> L31
        Object r9 = Result.m826constructorimpl(g.k(new File(r7, "comm"), null, 1, null));     // Catch: Throwable -> L31
    L33:
        Throwable r10 = Result.m829exceptionOrNullimpl(r9);
        if (r10 == null) goto L37;
        r9 = "failed to read " + r10 + "/comm";
    L37:
        r4.add((String) r9);
        r6 = r6 + 1;
    L31:
        th = move-exception;
        Result.a r11 = Result.Companion;
        r9 = Result.m826constructorimpl(n.a(th));
        goto L33
    L38:
        Collection r110 = new ArrayList(r.w(r4, 10));
        Iterator r12 = r4.iterator();
    L40:
        if (r12.hasNext() == false) goto L46;
        String r13 = (String) r12.next();
        if (h.y(r13, "\n", false, 2, null) == false) goto L44;
        r13 = r13.substring(0, r13.length() - 1);
        Intrinsics.checkNotNullExpressionValue(r13, "this as java.lang.String…ing(startIndex, endIndex)");
    L44:
        r110.add(r13);
    L46:
        Collection r20 = r110;
        s.a(getTAG(), "threadNames = " + r20, new Object[0]);
        File r111 = PluginFileManager.c(getName(), "threads.txt");
        Result.a r1 = Result.Companion;     // Catch: Throwable -> L49
        g.n(r111, r.r0(r20, ",", null, null, 0, null, null, 62, null), null, 2, null);     // Catch: Throwable -> L49
        Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L49
        return;
    L49:
        th = move-exception;
        Result.a r0 = Result.Companion;
        Result.m826constructorimpl(n.a(th));
        return;
    L45:
        r110 = r.m();
    L18:
        th = move-exception;
        Result.a r2 = Result.Companion;
        r18 = Result.m826constructorimpl(n.a(th));
        goto L21
    L65:
        return;
    L7:
        if (r14 >= (this.lastGlobalThreadCount - 50)) goto L10;
        r15 = false;
        goto L11
    }

    private final void getOverThresholdFileUrl(String r3, Function1<? super String, Unit> r4) {
        File r5 = PluginFileManager.c(getName(), r3);
        if (r5.exists() == false) goto L10;
        c r0 = t.j;
        if (r0 == null) goto L10;
        if (r0 == null) goto L12;
        r0.a(r5, new b(r4, this));
        return;
    L12:
        return;
    L10:
        r4.invoke(null);
    }

    private final void publishIssueOnCreate() {
        s.f(getTAG(), "publishIssueOnCreate", new Object[0]);
        getOverThresholdFileUrl("threads.txt", new AnonymousClass1(this));
    }

    private final void recordGlobal(int r5, long r6, long r8, long r10, long r12) {
        BasicPerfData r0 = this.globalBasicPerfData;
        if (r0.fdCount >= r5) goto L6;
        r0.fdCount = r5;
    L6:
        if (r0.threadsCount >= r6) goto L9;
        r0.threadsCount = r6;
    L9:
        if (r0.totalPssInKb >= r8) goto L12;
        r0.totalPssInKb = r8;
    L12:
        if (r0.javaPssInKb >= r10) goto L15;
        r0.javaPssInKb = r10;
    L15:
        if (r0.nativePssInKb >= r12) goto L17;
        r0.nativePssInKb = r12;
    L17:
        dumpFdIfNeed(r5);
        int r7 = (int) r6;
        dumpThreadIfNeed(r7);
        this.lastGlobalFdCount = r5;
        this.lastGlobalThreadCount = r7;
        if (t.g() == true) goto L25;
        s.f(getTAG(), "basicPerfData = " + this.globalBasicPerfData, new Object[0]);
    L25:
        Result.a r9 = Result.Companion;     // Catch: Throwable -> L22
        File r11 = PluginFileManager.d(getName(), GLOBAL_JSON);     // Catch: Throwable -> L22
        String r13 = this.globalBasicPerfData.toJson().toString();     // Catch: Throwable -> L22
        Intrinsics.checkNotNullExpressionValue(r13, "globalBasicPerfData.toJson().toString()");     // Catch: Throwable -> L22
        g.n(r11, r13, null, 2, null);     // Catch: Throwable -> L22
        Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L22
        return;
    L22:
        th = move-exception;
        Result.a r14 = Result.Companion;
        Result.m826constructorimpl(n.a(th));
    }

    private final void recordScene(int r6, long r7, long r9, long r11, long r13) {
        if (this.currentScene.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        return;
    L8:
        BasicPerfData r1 = this.sceneBasicPerfData.get(this.currentScene);
        if (r1 != null) goto L12;
        return;
    L12:
        if (r1.fdCount >= r6) goto L15;
        r1.fdCount = r6;
    L15:
        if (r1.threadsCount >= r7) goto L18;
        r1.threadsCount = r7;
    L18:
        if (r1.totalPssInKb >= r9) goto L21;
        r1.totalPssInKb = r9;
    L21:
        if (r1.javaPssInKb >= r11) goto L24;
        r1.javaPssInKb = r11;
    L24:
        if (r1.nativePssInKb >= r13) goto L27;
        r1.nativePssInKb = r13;
    L27:
        if (t.g() == true) goto L34;
        s.f(getTAG(), "currentScene: " + this.currentScene + ",  sceneBasicPerfData = " + r1, new Object[0]);
    L34:
        Result.a r8 = Result.Companion;     // Catch: Throwable -> L31
        String r10 = getName();     // Catch: Throwable -> L31
        d0 r12 = d0.a;     // Catch: Throwable -> L31
        String r14 = String.format(SCENE_JSON_FORMAT, Arrays.copyOf(new Object[]{this.currentScene}, 1));     // Catch: Throwable -> L31
        Intrinsics.checkNotNullExpressionValue(r14, "format(format, *args)");     // Catch: Throwable -> L31
        File r15 = PluginFileManager.d(r10, r14);     // Catch: Throwable -> L31
        String r16 = r1.toJson().toString();     // Catch: Throwable -> L31
        Intrinsics.checkNotNullExpressionValue(r16, "sceneData.toJson().toString()");     // Catch: Throwable -> L31
        g.n(r15, r16, null, 2, null);     // Catch: Throwable -> L31
        Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L31
        return;
    L31:
        th = move-exception;
        Result.a r17 = Result.Companion;
        Result.m826constructorimpl(n.a(th));
        return;
    L5:
        r0 = false;
        goto L6
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    @NotNull
    public LoopPlugin.b call() {
        if (isPluginInvalid() == false) goto L7;
        return LoopPlugin.b.C0305b.a;
    L7:
        if (t.g() == true) goto L9;
        s.f(getTAG(), "loop call", new Object[0]);
    L9:
        int r0 = com.duowan.sword.plugin.monitor.base.c.b();
        long r1 = com.duowan.sword.plugin.monitor.base.c.f().c;
        d r3 = com.duowan.sword.plugin.monitor.base.c.e();
        long r13 = r3.a;
        long r11 = r3.b;
        long r9 = r3.c;
        recordGlobal(r0, r1, r13, r11, r9);
        recordScene(r0, r1, r13, r11, r9);
        return LoopPlugin.b.a.a;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ LoopPlugin.b call() {
        return call();
    }

    @Override // com.duowan.sword.plugin.Plugin
    public /* bridge */ /* synthetic */ PluginConfig fetchConfig() {
        return fetchConfig();
    }

    @Override // com.duowan.sword.plugin.Plugin
    @NotNull
    protected BasicPerfConfig fetchConfig() {
        com.duowan.sword.plugin.a r0 = t.g;
        BasicPerfConfig r1 = null;
        if (r0 == null) goto L15;
        String r2 = r0.c(this);
        if (r2 == null) goto L15;
        if (r2.length() <= 0) goto L9;
        boolean r3 = true;
    L10:
        if (r3 == true) goto L13;
        r2 = null;
    L13:
        if (r2 == null) goto L15;
        r1 = (BasicPerfConfig) com.duowan.sword.utils.c.a(r2, BasicPerfConfig.class);
        goto L15
    L9:
        r3 = false;
    L15:
        if (r1 == null) goto L17;
        return r1;
    L17:
        return new BasicPerfConfig();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.duowan.sword.plugin.loop.LoopPlugin
    protected long getLoopInterval() {
        return ((BasicPerfConfig) getConfig()).getLoopInterval();
    }

    @Override // com.duowan.sword.plugin.Plugin
    @NotNull
    public String getName() {
        return "basic-perf";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.duowan.sword.plugin.Plugin
    protected void onCreate() {
        if (isPluginInvalid() == true) goto L27;
        boolean r1 = true;
        if (t.s <= 1) goto L7;
    L9:
        t r0 = t.a;
        if (r0.c().length() <= 0) goto L12;
        boolean r2 = true;
    L13:
        if (r2 == false) goto L22;
        String r3 = h.J(r0.c(), "/", "_", false, 4, null);
        this.currentScene = r3;
        if (r3.length() > 0) goto L18;
        r1 = false;
    L18:
        if (r1 == false) goto L22;
        if (this.sceneBasicPerfData.containsKey(this.currentScene) == true) goto L22;
        Map<String, BasicPerfData> r4 = this.sceneBasicPerfData;
        String r5 = this.currentScene;
        r4.put(r5, new BasicPerfData(r5, 0, 0, 0, 0, 0, null, null, 254, null));
    L22:
        publishIssueOnCreate();
        LoopPlugin.startLoop$default(this, true, 0, 2, null);
        if (t.g() == true) goto L25;
        s.f(getTAG(), "file path  = " + PluginFileManager.d(getName(), GLOBAL_JSON), new Object[0]);
    L25:
        r0.a(this);
        return;
    L12:
        r2 = false;
        goto L13
    L7:
        if (((BasicPerfConfig) getConfig()).getEnableInLowPhone() == true) goto L9;
    L27:
        stopLoop();
        Result.a r6 = Result.Companion;     // Catch: Throwable -> L30
        PluginFileManager.a(getName());     // Catch: Throwable -> L30
        Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L30
        return;
    L30:
        th = move-exception;
        Result.a r7 = Result.Companion;
        Result.m826constructorimpl(n.a(th));
    }

    @Override // com.duowan.sword.plugin.loop.LoopPlugin, com.duowan.sword.plugin.Plugin
    protected void onDestroy() {
        super.onDestroy();
        t.a.i(this);
    }

    @Override // com.duowan.sword.plugin.m
    public void onSceneChange(@NotNull String r22) {
        Intrinsics.checkNotNullParameter(r22, UserInfoKS.kvo_scene);
        String r1 = h.J(r22, "/", "_", false, 4, null);
        this.currentScene = r1;
        if (r1.length() <= 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == true) goto L8;
        return;
    L8:
        if (this.sceneBasicPerfData.containsKey(this.currentScene) == true) goto L12;
        Map<String, BasicPerfData> r3 = this.sceneBasicPerfData;
        String r15 = this.currentScene;
        r3.put(r15, new BasicPerfData(r15, 0, 0, 0, 0, 0, null, null, 254, null));
        return;
    L12:
        return;
    L5:
        r2 = false;
        goto L6
    }

    @Override // com.duowan.sword.plugin.Plugin
    public int sampleLevel() {
        return 1;
    }
}
