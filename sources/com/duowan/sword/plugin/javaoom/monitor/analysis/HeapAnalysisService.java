package com.duowan.sword.plugin.javaoom.monitor.analysis;

import android.app.IntentService;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Debug;
import android.os.ResultReceiver;
import com.duowan.sword.plugin.javaoom.monitor.OOMFileManager;
import com.duowan.sword.plugin.javaoom.monitor.tracker.model.SystemInfo;
import com.duowan.sword.plugin.s;
import com.duowan.sword.utils.k;
import com.google.gson.e;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.io.File;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.collections.s0;
import kotlin.io.g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.n;
import kshark.AndroidReferenceMatchers;
import kshark.ApplicationLeak;
import kshark.HeapAnalyzer;
import kshark.HeapObject;
import kshark.HprofHeapGraph;
import kshark.HprofRecordTag;
import kshark.LeakTrace;
import kshark.LeakTraceObject;
import kshark.LeakTraceReference;
import kshark.LibraryLeak;
import kshark.OnAnalysisProgressListener;
import kshark.ReferencePattern;
import kshark.h;
import kshark.i;
import kshark.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class HeapAnalysisService extends IntentService {

    @NotNull
    public static final Companion f = null;
    private i a;

    @NotNull
    private final HeapReport b;

    @NotNull
    private final Set<Long> c;

    @NotNull
    private final Map<Long, String> d;

    @Metadata
    public static final class Companion {

        @Retention(RetentionPolicy.RUNTIME)
        @Metadata
        public @interface Info {
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        public final void a(@NotNull Context r8, @Nullable String r9, @Nullable String r10, @NotNull com.duowan.sword.plugin.javaoom.monitor.analysis.a r11, @Nullable AnalysisReceiver.b r12) {
            Intrinsics.checkNotNullParameter(r8, "context");
            Intrinsics.checkNotNullParameter(r11, "extraData");
            s.f("OOMMonitor_HeapAnalysisService", "startAnalysisService", new Object[0]);
            AnalysisReceiver r1 = new AnalysisReceiver();
            r1.setResultCallBack(r12);
            Intent r13 = new Intent(r8, HeapAnalysisService.class);
            r13.putExtra("HPROF_FILE", r9);
            r13.putExtra("JSON_FILE", r10);
            r13.putExtra("ROOT_PATH", OOMFileManager.a.i().getAbsolutePath());
            r13.putExtra("RESULT_RECEIVER", r1);
            k.a r14 = k.a.a;
            SystemInfo r15 = SystemInfo.a;
            r13.putExtra("JAVA_MAX_MEM", String.valueOf(r14.a(r15.l().b())));
            r13.putExtra("JAVA_USED_MEM", String.valueOf(r14.a(r15.l().d() - r15.l().a())));
            k.b r16 = k.b.a;
            r13.putExtra("DEVICE_MAX_MEM", String.valueOf(r16.b(r15.n().f())));
            r13.putExtra("DEVICE_AVA_MEM", String.valueOf(r16.b(r15.n().a())));
            File[] r2 = new File("/proc/self/fd").listFiles();
            if (r2 == null) goto L5;
            int r3 = r2.length;
        L6:
            r13.putExtra("FD", String.valueOf(r3));
            long r4 = Debug.getPss();
            s.f("OOMMonitor_HeapAnalysisService", "startAnalysisService get Pss:" + r4, new Object[0]);
            r13.putExtra("PSS", r16.c(r4) + "mb");
            r13.putExtra("VSS", r16.b(r15.o().c()) + "mb");
            r13.putExtra("RSS", r16.b(r15.o().a()) + "mb");
            r13.putExtra("THREAD", String.valueOf(r15.o().b()));
            r13.putExtra("MANUFACTURE", Build.MANUFACTURER.toString());
            r13.putExtra("SDK", String.valueOf(Build.VERSION.SDK_INT));
            r13.putExtra("MODEL", Build.MODEL.toString());
            r13.putExtra("TIME", new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss_SSS", Locale.CHINESE).format(new Date()));
            if (r11.b() == null) goto L10;
            r13.putExtra("REASON", r11.b());
        L10:
            if (r11.a() == null) goto L13;
            r13.putExtra("CURRENT_PAGE", r11.a());
        L13:
            if (r11.c() == null) goto L19;
            r13.putExtra("USAGE_TIME", r11.c());
        L19:
            r8.startService(r13);     // Catch: Throwable -> L17
            return;
        L17:
            s.b("OOMMonitor_HeapAnalysisService", "startService HeapAnalysisService error", new Object[0]);
            return;
        L5:
            r3 = 0;
            goto L6
        }
    }

    @Metadata
    public static final class a {
        private int a;
        private int b;

        public a() {
        }

        public final int a() {
            return this.a;
        }

        public final int b() {
            return this.b;
        }

        public final void c(int r1) {
            this.a = r1;
        }

        public final void d(int r1) {
            this.b = r1;
        }
    }

    @Metadata
    public static final class b implements z.a {
        b() {
        }

        @Override // kshark.z.a
        public void a(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            System.out.println(r2);
        }
    }

    static {
        f = new Companion(null);
    }

    public HeapAnalysisService() {
        super("HeapAnalysisService");
        this.b = new HeapReport();
        this.c = new LinkedHashSet();
        this.d = new LinkedHashMap();
    }

    public static /* synthetic */ void a(HeapAnalysisService r0, OnAnalysisProgressListener.Step r1) {
        g(r0, r1);
    }

    private final void b(String r10) {
        if (r10 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L11;
        return;
    L11:
        s.f("OOMMonitor_HeapAnalysisService", "start analyze", new Object[0]);
        z.a.b(new b());
        long r4 = System.currentTimeMillis();
        this.a = HprofHeapGraph.i.a(new File(r10), null, s0.h(new HprofRecordTag[]{HprofRecordTag.ROOT_JNI_GLOBAL, HprofRecordTag.ROOT_JNI_LOCAL, HprofRecordTag.ROOT_NATIVE_STACK, HprofRecordTag.ROOT_STICKY_CLASS, HprofRecordTag.ROOT_THREAD_BLOCK, HprofRecordTag.ROOT_THREAD_OBJECT}));
        s.f("OOMMonitor_HeapAnalysisService", "build index cost time: " + (System.currentTimeMillis() - r4), new Object[0]);
        return;
    L5:
        if (r10.length() == 0) goto L8;
        r2 = false;
        goto L9
    }

    private final void c(Intent r10) {
        HeapReport r0 = this.b;
        HeapReport.RunningInfo r1 = new HeapReport.RunningInfo();
        List<String> r2 = null;
        if (r10 == null) goto L5;
        String r3 = r10.getStringExtra("JAVA_MAX_MEM");
    L6:
        r1.jvmMax = r3;
        if (r10 == null) goto L9;
        String r4 = r10.getStringExtra("JAVA_USED_MEM");
    L10:
        r1.jvmUsed = r4;
        if (r10 == null) goto L13;
        String r5 = r10.getStringExtra("THREAD");
    L14:
        r1.threadCount = r5;
        if (r10 == null) goto L17;
        String r6 = r10.getStringExtra("FD");
    L18:
        r1.fdCount = r6;
        if (r10 == null) goto L21;
        String r7 = r10.getStringExtra("VSS");
    L22:
        r1.vss = r7;
        if (r10 == null) goto L25;
        String r8 = r10.getStringExtra("PSS");
    L26:
        r1.pss = r8;
        if (r10 == null) goto L29;
        String r9 = r10.getStringExtra("RSS");
    L30:
        r1.rss = r9;
        if (r10 == null) goto L33;
        String r11 = r10.getStringExtra("SDK");
    L34:
        r1.sdkInt = r11;
        if (r10 == null) goto L37;
        String r12 = r10.getStringExtra("MANUFACTURE");
    L38:
        r1.manufacture = r12;
        if (r10 == null) goto L41;
        String r13 = r10.getStringExtra("MODEL");
    L42:
        r1.buildModel = r13;
        if (r10 == null) goto L45;
        String r14 = r10.getStringExtra("USAGE_TIME");
    L46:
        r1.usageSeconds = r14;
        if (r10 == null) goto L49;
        String r15 = r10.getStringExtra("CURRENT_PAGE");
    L50:
        r1.currentPage = r15;
        if (r10 == null) goto L53;
        String r16 = r10.getStringExtra("TIME");
    L54:
        r1.nowTime = r16;
        if (r10 == null) goto L57;
        String r17 = r10.getStringExtra("DEVICE_MAX_MEM");
    L58:
        r1.deviceMemTotal = r17;
        if (r10 == null) goto L61;
        String r18 = r10.getStringExtra("DEVICE_AVA_MEM");
    L62:
        r1.deviceMemAvaliable = r18;
        if (r10 == null) goto L65;
        String r19 = r10.getStringExtra("REASON");
    L66:
        r1.dumpReason = r19;
        s.f("OOMMonitor_HeapAnalysisService", "handle Intent, fdCount:" + r1.fdCount + " pss:" + r1.pss + " rss:" + r1.rss + " vss:" + r1.vss + " threadCount:" + r1.threadCount, new Object[0]);
        File r110 = OOMFileManager.c(OOMFileManager.f());
        if (Boolean.valueOf(r110.exists()).booleanValue() == true) goto L71;
        r110 = null;
    L71:
        if (r110 == null) goto L73;
        List<String> r111 = g.i(r110, null, 1, null);
    L74:
        r1.fdList = r111;
        File r112 = OOMFileManager.c(OOMFileManager.j());
        if (Boolean.valueOf(r112.exists()).booleanValue() == true) goto L78;
        r112 = null;
    L78:
        if (r112 == null) goto L80;
        r2 = g.i(r112, null, 1, null);
    L80:
        r1.threadList = r2;
        OOMFileManager.c(OOMFileManager.f()).delete();
        OOMFileManager.c(OOMFileManager.j()).delete();
        r0.runningInfo = r1;
        return;
    L73:
        r111 = null;
        goto L74
    L65:
        r19 = null;
        goto L66
    L61:
        r18 = null;
        goto L62
    L57:
        r17 = null;
        goto L58
    L53:
        r16 = null;
        goto L54
    L49:
        r15 = null;
        goto L50
    L45:
        r14 = null;
        goto L46
    L41:
        r13 = null;
        goto L42
    L37:
        r12 = null;
        goto L38
    L33:
        r11 = null;
        goto L34
    L29:
        r9 = null;
        goto L30
    L25:
        r8 = null;
        goto L26
    L21:
        r7 = null;
        goto L22
    L17:
        r6 = null;
        goto L18
    L13:
        r5 = null;
        goto L14
    L9:
        r4 = null;
        goto L10
    L5:
        r3 = null;
        goto L6
    }

    private final void d(String r6) {
        String r0 = new e().u(this.b);
        if (r6 != null) goto L11;
    L7:
        s.f("OOMMonitor", "JSON write success: " + r0, new Object[0]);     // Catch: IOException -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
        s.f("OOMMonitor", "JSON write exception: " + r0, new Object[]{Boolean.TRUE});
        return;
    L11:
        File r3 = new File(r6);     // Catch: IOException -> L5
        Intrinsics.checkNotNullExpressionValue(r0, "json");     // Catch: IOException -> L5
        g.n(r3, r0, null, 2, null);     // Catch: IOException -> L5
        goto L7
    }

    private final void e() {
        long r1 = System.currentTimeMillis();
        s.f("OOMMonitor_HeapAnalysisService", "filterLeakingObjects " + Thread.currentThread(), new Object[0]);
        i r3 = this.a;
        String r5 = "mHeapGraph";
        if (r3 != null) goto L5;
        Intrinsics.x("mHeapGraph");
        r3 = null;
    L5:
        String r8 = "android.app.Activity";
        HeapObject.HeapClass r4 = r3.b("android.app.Activity");
        i r9 = this.a;
        if (r9 != null) goto L8;
        Intrinsics.x("mHeapGraph");
        r9 = null;
    L8:
        String r10 = "com.yy.framework.core.ui.DefaultWindow";
        HeapObject.HeapClass r11 = r9.b("com.yy.framework.core.ui.DefaultWindow");
        i r12 = this.a;
        if (r12 != null) goto L11;
        Intrinsics.x("mHeapGraph");
        r12 = null;
    L11:
        String r13 = "com.yy.hiyo.mvp.base.PageMvpContext";
        HeapObject.HeapClass r14 = r12.b("com.yy.hiyo.mvp.base.PageMvpContext");
        i r15 = this.a;
        if (r15 != null) goto L14;
        Intrinsics.x("mHeapGraph");
        r15 = null;
    L14:
        HeapObject.HeapClass r16 = r15.b("androidx.fragment.app.Fragment");
        if (r16 != null) goto L25;
        i r17 = this.a;
        if (r17 != null) goto L19;
        Intrinsics.x("mHeapGraph");
        r17 = null;
    L19:
        r16 = r17.b("android.app.Fragment");
        if (r16 != null) goto L25;
        i r18 = this.a;
        if (r18 != null) goto L24;
        Intrinsics.x("mHeapGraph");
        r18 = null;
    L24:
        r16 = r18.b("android.support.v4.app.Fragment");
    L25:
        i r19 = this.a;
        if (r19 != null) goto L28;
        Intrinsics.x("mHeapGraph");
        r19 = null;
    L28:
        String r110 = "android.graphics.Bitmap";
        HeapObject.HeapClass r111 = r19.b("android.graphics.Bitmap");
        i r7 = this.a;
        if (r7 != null) goto L31;
        Intrinsics.x("mHeapGraph");
        r7 = null;
    L31:
        HeapObject.HeapClass r6 = r7.b("libcore.util.NativeAllocationRegistry");
        i r20 = this.a;
        if (r20 != null) goto L35;
        Intrinsics.x("mHeapGraph");
        r20 = null;
    L35:
        HeapObject.HeapClass r2 = r20.b("libcore.util.NativeAllocationRegistry$CleanerThunk");
        i r21 = this.a;
        if (r21 != null) goto L38;
        Intrinsics.x("mHeapGraph");
        r21 = null;
    L38:
        HeapObject.HeapClass r22 = r21.b("android.view.Window");
        LinkedHashMap r23 = new LinkedHashMap();
        LinkedHashMap r24 = new LinkedHashMap();
        i r25 = this.a;
        if (r25 != null) goto L41;
        Intrinsics.x("mHeapGraph");
        r25 = null;
    L41:
        Iterator<HeapObject.HeapInstance> r26 = r25.d().iterator();
    L42:
        r5 = r5;
        r6 = r6;
        if (r26.hasNext() == false) goto L163;
        r26 = r26;
        HeapObject.HeapInstance r27 = r26.next();
        if (r27.v() == true) goto L46;
        r111 = r111;
        String r28 = r110;
        long r112 = r27.q();
        String r29 = r13;
        if (r23.get(Long.valueOf(r112)) == null) goto L50;
        Object r113 = r23.get(Long.valueOf(r112));
        Intrinsics.e(r113);
        Triple r114 = (Triple) r113;
    L62:
        long r30 = ((Number) r114.component1()).longValue();
        long r31 = ((Number) r114.component2()).longValue();
        long r115 = ((Number) r114.component3()).longValue();
        LinkedHashMap r33 = r23;
        if (r4 != null) goto L65;
    L67:
        boolean r32 = false;
    L68:
        HeapObject.HeapClass r34 = r4;
        if (r32 == false) goto L82;
        h r35 = r27.l(r8, "mDestroyed");
        Intrinsics.e(r35);
        h r116 = r27.l(r8, "mFinished");
        Intrinsics.e(r116);
        Boolean r117 = r35.c().a();
        Intrinsics.e(r117);
        if (r117.booleanValue() == true) goto L76;
        Boolean r118 = r116.c().a();
        Intrinsics.e(r118);
        if (r118.booleanValue() == true) goto L76;
        String r36 = r8;
    L79:
        r110 = r28;
        r13 = r29;
    L80:
        r10 = r10;
    L81:
        r14 = r14;
        r11 = r11;
        r23 = r33;
        r4 = r34;
        r8 = r36;
    L76:
        a r119 = h(r24, r112, true);
        String r120 = r27.r();
        Boolean r37 = r35.c().a();
        Boolean r121 = r116.c().a();
        long r122 = r27.g() & 4294967295L;
        StringBuilder r38 = new StringBuilder();
        r36 = r8;
        r38.append("activity name : ");
        r38.append(r120);
        r38.append(" mDestroyed:");
        r38.append(r37);
        r38.append(" mFinished:");
        r38.append(r121);
        r38.append(" objectId:");
        r38.append(r122);
        s.f("OOMMonitor_HeapAnalysisService", r38.toString(), new Object[0]);
        if (r119.b() > 45) goto L79;
        this.c.add(Long.valueOf(r27.g()));
        this.d.put(Long.valueOf(r27.g()), "Activity Leak");
        s.f("OOMMonitor", r27.r() + " objectId:" + r27.g(), new Object[0]);
        goto L79
    L82:
        r36 = r8;
        if (r16 != null) goto L85;
    L87:
        boolean r39 = false;
    L88:
        if (r39 == false) goto L103;
        h r40 = r27.l(r16.p(), "mFragmentManager");
        if (r40 == null) goto L79;
        if (r40.c().e() != null) goto L79;
        h r41 = r27.l(r16.p(), "mCalled");
        if (r41 == null) goto L98;
        Boolean r42 = r41.c().a();
        Intrinsics.e(r42);
        if (r42.booleanValue() == false) goto L98;
        boolean r43 = true;
    L99:
        a r44 = h(r24, r112, r43);
        s.f("OOMMonitor_HeapAnalysisService", "fragment name:" + r27.r() + " isLeak:" + r43, new Object[0]);
        if (r44.b() > 45) goto L79;
        if (r43 == false) goto L79;
        this.c.add(Long.valueOf(r27.g()));
        this.d.put(Long.valueOf(r27.g()), "Fragment Leak");
        s.f("OOMMonitor", r27.r() + " objectId:" + r27.g(), new Object[0]);
    L98:
        r43 = false;
        goto L99
    L103:
        if (r11 != 0) goto L105;
    L107:
        boolean r45 = false;
    L108:
        if (r45 == false) goto L115;
        String r46 = r10;
        h r47 = r27.l(r46, "mDetached");
        Intrinsics.e(r47);
        Boolean r48 = r47.c().a();
        Intrinsics.e(r48);
        if (r48.booleanValue() == false) goto L114;
        a r49 = h(r24, r112, true);
        s.f("OOMMonitor_HeapAnalysisService", "hago window name : " + r27.r() + " mDestroyed:" + r47.c().a() + " objectId:" + (r27.g() & 4294967295L), new Object[0]);
        if (r49.b() > 45) goto L114;
        this.c.add(Long.valueOf(r27.g()));
        this.d.put(Long.valueOf(r27.g()), "hago window Leak");
        s.f("OOMMonitor", r27.r() + " objectId:" + r27.g(), new Object[0]);
    L114:
        r10 = r46;
        r110 = r28;
        r5 = r5;
        r6 = r6;
        r26 = r26;
        r111 = r111;
        r13 = r29;
        goto L81
    L115:
        String r50 = r10;
        if (r14 != 0) goto L118;
    L120:
        boolean r51 = false;
    L121:
        if (r51 == false) goto L130;
        h r52 = r27.l(r29, "isDestroy");
        Intrinsics.e(r52);
        Boolean r53 = r52.c().a();
        Intrinsics.e(r53);
        if (r53.booleanValue() == false) goto L127;
        a r54 = h(r24, r112, true);
        String r123 = r27.r();
        Boolean r55 = r52.c().a();
        long r124 = r27.g() & 4294967295L;
        StringBuilder r125 = new StringBuilder();
        r10 = r50;
        r125.append("hago context name : ");
        r125.append(r123);
        r125.append(" mDestroyed:");
        r125.append(r55);
        r125.append(" objectId:");
        r125.append(r124);
        s.f("OOMMonitor_HeapAnalysisService", r125.toString(), new Object[0]);
        if (r54.b() > 45) goto L128;
        this.c.add(Long.valueOf(r27.g()));
        this.d.put(Long.valueOf(r27.g()), "hago context Leak");
        s.f("OOMMonitor", r27.r() + " objectId:" + r27.g(), new Object[0]);
    L128:
        r13 = r29;
        r110 = r28;
        goto L80
    L127:
        r10 = r50;
        goto L128
    L130:
        r10 = r50;
        if (r111 != null) goto L133;
    L135:
        boolean r56 = false;
    L136:
        if (r56 == false) goto L143;
        String r57 = r28;
        h r58 = r27.l(r57, "mWidth");
        h r59 = r27.l(r57, "mHeight");
        Intrinsics.e(r58);
        Integer r60 = r58.c().b();
        Intrinsics.e(r60);
        int r61 = r60.intValue();
        Intrinsics.e(r59);
        Integer r62 = r59.c().b();
        Intrinsics.e(r62);
        int r63 = r62.intValue();
        int r64 = r61 * r63;
        if (r64 < 1049089) goto L142;
        a r126 = h(r24, r112, true);
        s.b("OOMMonitor_HeapAnalysisService", "suspect leak! bitmap name: " + r27.r() + " width: " + r61 + " height:" + r63, new Object[0]);
        if (r126.b() > 45) goto L142;
        this.c.add(Long.valueOf(r27.g()));
        this.d.put(Long.valueOf(r27.g()), "Bitmap Size Over Threshold, " + r61 + "x" + r63);
        s.f("OOMMonitor", r27.r() + " objectId:" + r27.g(), new Object[0]);
        HeapReport.LeakObject r65 = new HeapReport.LeakObject();
        r65.className = r27.r();
        r65.size = String.valueOf(r64);
        r65.extDetail = r61 + " x " + r63;
        r65.objectId = String.valueOf(r27.g() & 4294967295L);
        Unit r66 = Unit.a;
        this.b.leakObjects.add(r65);
    L142:
        r110 = r57;
        r13 = r29;
        goto L80
    L143:
        r57 = r28;
        boolean r127 = true;
        if (r6 != null) goto L146;
    L148:
        boolean r67 = false;
    L149:
        if (r67 == true) goto L162;
        if (r2 != null) goto L152;
    L154:
        boolean r68 = false;
    L155:
        if (r68 == true) goto L162;
        if (r22 != null) goto L158;
    L160:
        r127 = false;
    L161:
        if (r127 == false) goto L142;
    L158:
        if (r22.g() != r30) goto L160;
    L152:
        if (r2.g() != r30) goto L154;
        r68 = true;
    L162:
        h(r24, r112, false);
        goto L142
    L146:
        if (r6.g() != r30) goto L148;
        r67 = true;
        goto L149
    L133:
        if (r111.g() != r30) goto L135;
        r56 = true;
        goto L136
    L118:
        if (r14.g() != r30) goto L120;
        r51 = true;
        goto L121
    L105:
        if (r11.g() != r115) goto L107;
        r45 = true;
        goto L108
    L85:
        if (r16.g() != r30) goto L87;
        r39 = true;
        goto L88
    L65:
        if (r4.g() != r31) goto L67;
        r32 = true;
        goto L68
    L50:
        List r128 = kotlin.sequences.k.C(r27.p().l());
        HeapObject.HeapClass r129 = (HeapObject.HeapClass) r.k0(r128, r128.size() - 2);
        long r310 = 0;
        if (r129 == null) goto L53;
        long r311 = r129.g();
    L54:
        HeapObject.HeapClass r130 = (HeapObject.HeapClass) r.k0(r128, r128.size() - 5);
        if (r130 == null) goto L57;
        long r312 = r130.g();
    L58:
        HeapObject.HeapClass r131 = (HeapObject.HeapClass) r.k0(r128, r128.size() - 7);
        if (r131 == null) goto L61;
        r310 = r131.g();
    L61:
        r114 = new Triple(Long.valueOf(r311), Long.valueOf(r312), Long.valueOf(r310));
        r23.put(Long.valueOf(r112), r114);
        Unit r69 = Unit.a;
        goto L62
    L57:
        r312 = 0;
        goto L58
    L53:
        r311 = 0;
        goto L54
    L46:
        r5 = r5;
        r6 = r6;
        r26 = r26;
        goto L42
    L163:
        Iterator<Map.Entry<Long, a>> r70 = r24.entrySet().iterator();
    L165:
        if (r70.hasNext() == false) goto L174;
        Map.Entry<Long, a> r71 = r70.next();
        long r72 = r71.getKey().longValue();
        a r73 = r71.getValue();
        HeapReport.ClassInfo r74 = new HeapReport.ClassInfo();
        i r75 = this.a;
        if (r75 != null) goto L169;
        Intrinsics.x(r5);
        r75 = null;
    L169:
        HeapObject.HeapClass r76 = r75.j(r72).b();
        if (r76 == null) goto L172;
        String r77 = r76.p();
    L173:
        r74.className = r77;
        String r78 = String.valueOf(r73.a());
        r74.instanceCount = r78;
        s.f("OOMMonitor", "leakClass.className: " + r74.className + " leakClass.objectCount: " + r78, new Object[0]);
        Unit r79 = Unit.a;
        this.b.classInfos.add(r74);
        goto L165
    L172:
        r77 = null;
        goto L173
    L174:
        i r80 = this.a;
        if (r80 != null) goto L177;
        Intrinsics.x(r5);
        r80 = null;
    L177:
        Iterator<HeapObject.b> r81 = r80.i().iterator();
    L179:
        if (r81.hasNext() == false) goto L183;
        HeapObject.b r82 = r81.next();
        int r83 = r82.h();
        if (r83 < 262144) goto L179;
        String r84 = r82.j();
        s.b("OOMMonitor", "uspect leak! primitive arrayName:" + r84 + " size:" + r83 + " typeName:" + r82.k().toString() + ", objectId:" + (r82.g() & 4294967295L) + ", toString:" + r82, new Object[0]);
        this.c.add(Long.valueOf(r82.g()));
        Map<Long, String> r85 = this.d;
        Long r86 = Long.valueOf(r82.g());
        StringBuilder r87 = new StringBuilder();
        r87.append("Primitive Array Size Over Threshold, ");
        r87.append(r83);
        r85.put(r86, r87.toString());
        HeapReport.LeakObject r88 = new HeapReport.LeakObject();
        r88.className = r84;
        r88.size = String.valueOf(r83);
        r88.objectId = String.valueOf(r82.g() & 4294967295L);
        Unit r89 = Unit.a;
        this.b.leakObjects.add(r88);
        goto L179
    L183:
        i r90 = this.a;
        if (r90 != null) goto L186;
        Intrinsics.x(r5);
        i r91 = null;
    L187:
        Iterator<HeapObject.HeapObjectArray> r92 = r91.g().iterator();
    L189:
        if (r92.hasNext() == false) goto L193;
        HeapObject.HeapObjectArray r93 = r92.next();
        int r94 = r93.h();
        if (r94 < 262144) goto L189;
        String r95 = r93.k();
        s.f("OOMMonitor", "object arrayName:" + r95 + " objectId:" + r93.g(), new Object[0]);
        this.c.add(Long.valueOf(r93.g()));
        HeapReport.LeakObject r96 = new HeapReport.LeakObject();
        r96.className = r95;
        r96.size = String.valueOf(r94);
        r96.objectId = String.valueOf(r93.g() & 4294967295L);
        Unit r97 = Unit.a;
        this.b.leakObjects.add(r96);
        goto L189
    L193:
        long r98 = System.currentTimeMillis();
        HeapReport.RunningInfo r99 = this.b.runningInfo;
        if (r99 == null) goto L197;
        r99.filterInstanceTime = String.valueOf((r98 - r1) / 1000);
    L197:
        s.f("OOMMonitor", "filterLeakingObjects time:" + (((r98 - r1) * 1.0f) / 1000), new Object[0]);
        return;
    L186:
        r91 = r90;
        goto L187
    }

    private final void f() {
        long r1 = System.currentTimeMillis();
        HeapAnalyzer r3 = new HeapAnalyzer(new com.duowan.sword.plugin.javaoom.monitor.analysis.b(this));
        i r5 = this.a;
        if (r5 != null) goto L5;
        Intrinsics.x("mHeapGraph");
        r5 = null;
    L5:
        HeapAnalyzer.c r4 = r3.g(new HeapAnalyzer.a(r5, AndroidReferenceMatchers.Companion.b(), false, new ArrayList()), this.c);
        List<ApplicationLeak> r6 = r4.a();
        List<LibraryLeak> r7 = r4.b();
        s.f("OOMMonitor", "---------------------------Application Leak---------------------------------------", new Object[0]);
        s.f("OOMMonitor", "ApplicationLeak size:" + r6.size(), new Object[0]);
        Iterator<ApplicationLeak> r8 = r6.iterator();
    L6:
        String r9 = ", referenceName:";
        long r18 = r1;
        List<LibraryLeak> r20 = r7;
        if (r8.hasNext() == false) goto L21;
        ApplicationLeak r10 = r8.next();
        Iterator<ApplicationLeak> r22 = r8;
        String r23 = ".";
        String r25 = "[";
        s.f("OOMMonitor", "shortDescription:" + r10.getShortDescription() + ", signature:" + r10.getSignature() + " same leak size:" + r10.getLeakTraces().size(), new Object[0]);
        LeakTrace r11 = r10.getLeakTraces().get(0);
        LeakTrace.GcRootType r12 = r11.component1();
        List<LeakTraceReference> r13 = r11.component2();
        LeakTraceObject r14 = r11.component3();
        String r15 = r12.getDescription();
        String r27 = ", referenceGenericName:";
        Object[] r16 = r14.getLabels().toArray(new String[0]);
        if (r16 == null) goto L20;
        r14.setLeakingStatusReason(String.valueOf(this.d.get(Long.valueOf(r14.getObjectId()))));
        String r17 = r14.getClassName();
        String r19 = r14.getTypeName();
        String r21 = Arrays.toString((String[]) r16);
        Intrinsics.checkNotNullExpressionValue(r21, "toString(this)");
        String r28 = ", referenceDisplayName:";
        s.f("OOMMonitor", "GC Root:" + r15 + ", leakObjClazz:" + r17 + ", leakObjType:" + r19 + ", labels:" + r21 + ", leaking reason:" + r14.getLeakingStatusReason() + ", leaking obj:" + (r14.getObjectId() & 4294967295L), new Object[0]);
        HeapReport.GCPath r2 = new HeapReport.GCPath();
        r2.instanceCount = Integer.valueOf(r10.getLeakTraces().size());
        r2.leakReason = r14.getLeakingStatusReason();
        r2.gcRoot = r15;
        r2.signature = r10.getSignature();
        this.b.gcPaths.add(r2);
        Iterator<LeakTraceReference> r24 = r13.iterator();
    L12:
        if (r24.hasNext() == false) goto L18;
        LeakTraceReference r26 = r24.next();
        String r29 = r26.getReferenceName();
        String r30 = r26.getOriginObject().getClassName();
        String r31 = r26.getReferenceDisplayName();
        String r32 = r26.getReferenceGenericName();
        String r110 = r26.getReferenceType().toString();
        String r33 = r26.getOwningClassName();
        StringBuilder r111 = new StringBuilder();
        r111.append("clazz:");
        r111.append(r30);
        r111.append(", referenceName:");
        r111.append(r29);
        String r34 = r28;
        r111.append(r34);
        r111.append(r31);
        String r112 = r27;
        r111.append(r112);
        r111.append(r32);
        r111.append(", referenceType:");
        r111.append(r110);
        r111.append(", declaredClassName:");
        r111.append(r33);
        Iterator<LeakTraceReference> r210 = r24;
        s.f("OOMMonitor", r111.toString(), new Object[0]);
        HeapReport.GCPath.PathItem r35 = new HeapReport.GCPath.PathItem();
        String r113 = r25;
        if (kotlin.text.h.P(r31, r113, false, 2, null) == false) goto L16;
        String r36 = r30;
        String r37 = r23;
    L17:
        r35.reference = r36;
        r35.referenceType = r110;
        r35.declaredClass = r33;
        r2.path.add(r35);
        r28 = r34;
        r23 = r37;
        r27 = r112;
        r25 = r113;
        r24 = r210;
        goto L12
    L16:
        StringBuilder r38 = new StringBuilder();
        r38.append(r30);
        r37 = r23;
        r38.append(r37);
        r38.append(r31);
        r36 = r38.toString();
        goto L17
    L18:
        List<HeapReport.GCPath.PathItem> r39 = r2.path;
        HeapReport.GCPath.PathItem r40 = new HeapReport.GCPath.PathItem();
        r40.reference = r14.getClassName();
        r40.referenceType = r14.getTypeName();
        r39.add(r40);
        r1 = r18;
        r7 = r20;
        r8 = r22;
        goto L6
    L20:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    L21:
        String r211 = ", declaredClassName:";
        String r212 = ", referenceType:";
        String r41 = ", referenceDisplayName:";
        s.f("OOMMonitor", "=======================================================================", new Object[0]);
        s.f("OOMMonitor", "----------------------------Library Leak--------------------------------------", new Object[0]);
        s.f("OOMMonitor", "LibraryLeak size:" + r20.size(), new Object[0]);
        Iterator<LibraryLeak> r114 = r20.iterator();
        if (r114.hasNext() == false) goto L36;
        LibraryLeak r115 = r114.next();
        String r116 = r115.getDescription();
        String r117 = r115.getShortDescription();
        ReferencePattern r42 = r115.getPattern();
        String r213 = ".";
        StringBuilder r43 = new StringBuilder();
        String r214 = "[";
        r43.append("description:");
        r43.append(r116);
        r43.append(", shortDescription:");
        r43.append(r117);
        r43.append(", pattern:");
        r43.append(r42);
        s.f("OOMMonitor", r43.toString(), new Object[0]);
        LeakTrace r44 = r115.getLeakTraces().get(0);
        LeakTrace.GcRootType r118 = r44.component1();
        List<LeakTraceReference> r119 = r44.component2();
        LeakTraceObject r45 = r44.component3();
        String r120 = r118.getDescription();
        Object[] r46 = r45.getLabels().toArray(new String[0]);
        if (r46 == null) goto L35;
        r45.setLeakingStatusReason(String.valueOf(this.d.get(Long.valueOf(r45.getObjectId()))));
        String r121 = r45.getClassName();
        String r47 = Arrays.toString((String[]) r46);
        Intrinsics.checkNotNullExpressionValue(r47, "toString(this)");
        s.f("OOMMonitor", "GC Root:" + r120 + ", leakClazz:" + r121 + ", labels:" + r47 + ", leaking reason:" + r45.getLeakingStatusReason(), new Object[0]);
        HeapReport.GCPath r48 = new HeapReport.GCPath();
        r48.instanceCount = Integer.valueOf(r115.getLeakTraces().size());
        r48.leakReason = r45.getLeakingStatusReason();
        r48.signature = r115.getSignature();
        r48.gcRoot = r120;
        this.b.gcPaths.add(r48);
        Iterator<LeakTraceReference> r49 = r119.iterator();
    L27:
        if (r49.hasNext() == false) goto L33;
        LeakTraceReference r50 = r49.next();
        String r51 = r50.getOriginObject().getClassName();
        String r52 = r50.getReferenceName();
        String r122 = r50.getReferenceDisplayName();
        String r123 = r50.getReferenceGenericName();
        String r124 = r50.getReferenceType().toString();
        String r53 = r50.getOwningClassName();
        StringBuilder r125 = new StringBuilder();
        r125.append("clazz:");
        r125.append(r51);
        r125.append(r9);
        r125.append(r52);
        r125.append(r41);
        r125.append(r122);
        r125.append(", referenceGenericName:");
        r125.append(r123);
        String r126 = r212;
        r125.append(r126);
        r125.append(r124);
        String r127 = r211;
        r125.append(r127);
        r125.append(r53);
        Iterator<LeakTraceReference> r215 = r49;
        String r216 = r41;
        s.f("OOMMonitor", r125.toString(), new Object[0]);
        HeapReport.GCPath.PathItem r54 = new HeapReport.GCPath.PathItem();
        String r128 = r9;
        String r55 = r214;
        if (kotlin.text.h.P(r122, r55, false, 2, null) == false) goto L31;
        String r56 = r51;
        String r57 = r213;
    L32:
        r54.reference = r56;
        r54.referenceType = r124;
        r54.declaredClass = r53;
        r48.path.add(r54);
        r214 = r55;
        r213 = r57;
        r212 = r126;
        r211 = r127;
        r9 = r128;
        r49 = r215;
        r41 = r216;
        goto L27
    L31:
        StringBuilder r58 = new StringBuilder();
        r58.append(r51);
        r57 = r213;
        r58.append(r57);
        r58.append(r122);
        r56 = r58.toString();
        goto L32
    L33:
        List<HeapReport.GCPath.PathItem> r59 = r48.path;
        HeapReport.GCPath.PathItem r60 = new HeapReport.GCPath.PathItem();
        r60.reference = r45.getClassName();
        r60.referenceType = r45.getTypeName();
        r59.add(r60);
        goto L36
    L35:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    L36:
        s.f("OOMMonitor", "=======================================================================", new Object[0]);
        long r61 = System.currentTimeMillis();
        HeapReport.RunningInfo r62 = this.b.runningInfo;
        Intrinsics.e(r62);
        float r63 = (r61 - r18) / 1000;
        r62.findGCPathTime = String.valueOf(r63);
        s.f("OOMMonitor", "findPathsToGcRoot cost time: " + r63, new Object[0]);
    }

    private static final void g(HeapAnalysisService r2, OnAnalysisProgressListener.Step r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "step");
        s.f("OOMMonitor_HeapAnalysisService", "step:" + r3.name() + ", leaking obj size:" + r2.c.size(), new Object[0]);
    }

    private final a h(Map<Long, a> r2, long r3, boolean r5) {
        a r0 = r2.get(Long.valueOf(r3));
        if (r0 != null) goto L5;
        r0 = new a();
        r2.put(Long.valueOf(r3), r0);
    L5:
        r0.c(r0.a() + 1);
        if (r5 == false) goto L8;
        r0.d(r0.b() + 1);
    L8:
        return r0;
    }

    @Override // android.app.IntentService
    protected void onHandleIntent(@Nullable Intent r9) {
        if (r9 == null) goto L5;
        ResultReceiver r1 = (ResultReceiver) r9.getParcelableExtra("RESULT_RECEIVER");
    L6:
        if (r9 == null) goto L8;
        String r2 = r9.getStringExtra("HPROF_FILE");
    L9:
        if (r9 == null) goto L11;
        String r3 = r9.getStringExtra("JSON_FILE");
    L12:
        if (r9 == null) goto L14;
        String r4 = r9.getStringExtra("ROOT_PATH");
    L15:
        OOMFileManager.k(r4);
        Result.a r5 = Result.Companion;     // Catch: Throwable -> L18
        b(r2);     // Catch: Throwable -> L18
        Object r6 = Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L18
    L20:
        Throwable r7 = Result.m829exceptionOrNullimpl(r6);
        if (r7 == null) goto L26;
        s.b("OOMMonitor_Exception", "build index exception " + r7.getMessage(), new Object[]{Boolean.TRUE});
        if (r1 == null) goto L58;
        r1.send(1002, null);
        return;
    L58:
        return;
    L26:
        c(r9);
        e();     // Catch: Throwable -> L29
        Object r10 = Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L29
    L31:
        Throwable r11 = Result.m829exceptionOrNullimpl(r10);
        if (r11 == null) goto L52;
        s.f("OOMMonitor_Exception", "find leak objects exception " + r11.getMessage(), new Object[]{Boolean.TRUE});
        if (r1 == null) goto L59;
        r1.send(1002, null);
        return;
    L59:
        return;
    L52:
        f();     // Catch: Throwable -> L39
        Object r12 = Result.m826constructorimpl(Unit.a);     // Catch: Throwable -> L39
    L41:
        Throwable r13 = Result.m829exceptionOrNullimpl(r12);
        if (r13 == null) goto L47;
        s.f("OOMMonitor_Exception", "find gc path exception " + r13.getMessage(), new Object[]{Boolean.TRUE});
        if (r1 == null) goto L60;
        r1.send(1002, null);
        return;
    L60:
        return;
    L47:
        d(r3);
        if (r1 == null) goto L50;
        r1.send(1001, null);
    L50:
        System.exit(0);
        return;
    L39:
        th = move-exception;
        Result.a r8 = Result.Companion;
        r12 = Result.m826constructorimpl(n.a(th));
    L29:
        th = move-exception;
        Result.a r14 = Result.Companion;
        r10 = Result.m826constructorimpl(n.a(th));
    L18:
        th = move-exception;
        Result.a r15 = Result.Companion;
        r6 = Result.m826constructorimpl(n.a(th));
        goto L20
    L14:
        r4 = null;
        goto L15
    L11:
        r3 = null;
        goto L12
    L8:
        r2 = null;
        goto L9
    L5:
        r1 = null;
        goto L6
    }
}
