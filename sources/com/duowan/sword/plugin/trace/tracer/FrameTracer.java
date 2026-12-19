package com.duowan.sword.plugin.trace.tracer;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.view.Display;
import android.view.FrameMetrics;
import android.view.Window;
import android.view.Window$OnFrameMetricsAvailableListener;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.duowan.sword.plugin.Issue;
import com.duowan.sword.plugin.SwordExecutor;
import com.duowan.sword.plugin.s;
import com.duowan.sword.plugin.t;
import com.duowan.sword.plugin.trace.TracePlugin;
import com.duowan.sword.plugin.trace.config.TraceConfig;
import com.duowan.sword.plugin.trace.core.AppMethodBeat;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.kvo.UserInfoKS;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class FrameTracer extends g implements Application.ActivityLifecycleCallbacks {
    public static final int w = 0;
    public static float x;
    private double b;

    @Deprecated
    private long c;

    @Deprecated
    private final HashSet<com.duowan.sword.plugin.trace.listeners.b> d;

    @Deprecated
    private long f;

    @Deprecated
    private com.duowan.sword.plugin.trace.listeners.g g;

    @Deprecated
    private d h;
    private com.duowan.sword.plugin.trace.listeners.c i;
    private int j;
    private final TraceConfig k;
    private final HashSet<com.duowan.sword.plugin.trace.listeners.d> l;
    private final long m;
    private final long n;
    private final long o;
    private final long p;
    f q;
    private final Map<Integer, Window$OnFrameMetricsAvailableListener> r;
    private final TracePlugin s;
    private final int t;
    private int u;
    private final long v;

    public static final enum DropStatus extends Enum<DropStatus> {
        private static final /* synthetic */ DropStatus[] $VALUES = null;
        public static final DropStatus DROPPED_BEST = null;
        public static final DropStatus DROPPED_FROZEN = null;
        public static final DropStatus DROPPED_HIGH = null;
        public static final DropStatus DROPPED_MIDDLE = null;
        public static final DropStatus DROPPED_NORMAL = null;

        static {
            DropStatus r0 = new DropStatus("DROPPED_BEST", 0);
            DROPPED_BEST = r0;
            DropStatus r1 = new DropStatus("DROPPED_NORMAL", 1);
            DROPPED_NORMAL = r1;
            DropStatus r3 = new DropStatus("DROPPED_MIDDLE", 2);
            DROPPED_MIDDLE = r3;
            DropStatus r5 = new DropStatus("DROPPED_HIGH", 3);
            DROPPED_HIGH = r5;
            DropStatus r7 = new DropStatus("DROPPED_FROZEN", 4);
            DROPPED_FROZEN = r7;
            $VALUES = new DropStatus[]{r0, r1, r3, r5, r7};
        }

        private DropStatus(String r1, int r2) {
            super(r1, r2);
        }

        public static String stringify(int[] r6, int[] r7) {
            StringBuilder r0 = new StringBuilder();
            r0.append('{');
            DropStatus[] r1 = values();
            int r2 = r1.length;
            int r3 = 0;
        L3:
            if (r3 >= r2) goto L5;
            DropStatus r4 = r1[r3];
            r0.append('(');
            r0.append(r4.name());
            r0.append("_LEVEL=");
            r0.append(r6[r4.ordinal()]);
            r0.append(" ");
            r0.append(r4.name());
            r0.append("_SUM=");
            r0.append(r7[r4.ordinal()]);
            r0.append("); ");
            r3 = r3 + 1;
            goto L3
        L5:
            r0.setLength(r0.length() - 2);
            r0.append("}");
            return r0.toString();
        }

        public static DropStatus valueOf(String r1) {
            return (DropStatus) Enum.valueOf(DropStatus.class, r1);
        }

        public static DropStatus[] values() {
            return (DropStatus[]) $VALUES.clone();
        }
    }

    public static final enum FrameDuration extends Enum<FrameDuration> {
        private static final /* synthetic */ FrameDuration[] $VALUES = null;
        public static final FrameDuration ANIMATION_DURATION = null;
        public static final FrameDuration COMMAND_ISSUE_DURATION = null;
        public static final FrameDuration DRAW_DURATION = null;
        public static final FrameDuration GPU_DURATION = null;
        public static final FrameDuration INPUT_HANDLING_DURATION = null;
        public static final FrameDuration LAYOUT_MEASURE_DURATION = null;
        public static final FrameDuration SWAP_BUFFERS_DURATION = null;
        public static final FrameDuration SYNC_DURATION = null;
        public static final FrameDuration TOTAL_DURATION = null;
        public static final FrameDuration UNKNOWN_DELAY_DURATION = null;

        @SuppressLint({"InlinedApi"})
        static final int[] indices = null;

        static {
            FrameDuration r0 = new FrameDuration("UNKNOWN_DELAY_DURATION", 0);
            UNKNOWN_DELAY_DURATION = r0;
            FrameDuration r1 = new FrameDuration("INPUT_HANDLING_DURATION", 1);
            INPUT_HANDLING_DURATION = r1;
            FrameDuration r3 = new FrameDuration("ANIMATION_DURATION", 2);
            ANIMATION_DURATION = r3;
            FrameDuration r5 = new FrameDuration("LAYOUT_MEASURE_DURATION", 3);
            LAYOUT_MEASURE_DURATION = r5;
            FrameDuration r7 = new FrameDuration("DRAW_DURATION", 4);
            DRAW_DURATION = r7;
            FrameDuration r9 = new FrameDuration("SYNC_DURATION", 5);
            SYNC_DURATION = r9;
            FrameDuration r11 = new FrameDuration("COMMAND_ISSUE_DURATION", 6);
            COMMAND_ISSUE_DURATION = r11;
            FrameDuration r13 = new FrameDuration("SWAP_BUFFERS_DURATION", 7);
            SWAP_BUFFERS_DURATION = r13;
            FrameDuration r15 = new FrameDuration("TOTAL_DURATION", 8);
            TOTAL_DURATION = r15;
            FrameDuration r14 = new FrameDuration("GPU_DURATION", 9);
            GPU_DURATION = r14;
            $VALUES = new FrameDuration[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14};
            indices = new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 12};
        }

        private FrameDuration(String r1, int r2) {
            super(r1, r2);
        }

        public static String stringify(long[] r6) {
            StringBuilder r0 = new StringBuilder();
            r0.append('{');
            FrameDuration[] r1 = values();
            int r2 = r1.length;
            int r3 = 0;
        L3:
            if (r3 >= r2) goto L5;
            FrameDuration r4 = r1[r3];
            r0.append(r4.name());
            r0.append('=');
            r0.append(r6[r4.ordinal()]);
            r0.append("; ");
            r3 = r3 + 1;
            goto L3
        L5:
            r0.setLength(r0.length() - 2);
            r0.append("}");
            return r0.toString();
        }

        public static FrameDuration valueOf(String r1) {
            return (FrameDuration) Enum.valueOf(FrameDuration.class, r1);
        }

        public static FrameDuration[] values() {
            return (FrameDuration[]) $VALUES.clone();
        }
    }

    class a extends com.duowan.sword.plugin.trace.listeners.g {
        final /* synthetic */ FrameTracer b;

        /* JADX INFO: renamed from: com.duowan.sword.plugin.trace.tracer.FrameTracer$a$a, reason: collision with other inner class name */
        class RunnableC0310a implements Runnable {
            final /* synthetic */ com.duowan.sword.plugin.trace.listeners.b a;
            final /* synthetic */ String b;
            final /* synthetic */ long c;
            final /* synthetic */ long d;
            final /* synthetic */ int f;
            final /* synthetic */ boolean g;
            final /* synthetic */ long h;
            final /* synthetic */ long i;
            final /* synthetic */ long j;
            final /* synthetic */ long k;
            final /* synthetic */ a l;

            RunnableC0310a(a r4, com.duowan.sword.plugin.trace.listeners.b r5, String r6, long r7, long r9, int r11, boolean r12, long r13, long r15, long r17, long r19) {
                this.l = r4;
                this.a = r5;
                this.b = r6;
                this.c = r7;
                this.d = r9;
                this.f = r11;
                this.g = r12;
                this.h = r13;
                this.i = r15;
                this.j = r17;
                this.k = r19;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.d(this.b, this.c, this.d, this.f, this.g, this.h, this.i, this.j, this.k);
            }
        }

        a(FrameTracer r1) {
            this.b = r1;
        }

        @Deprecated
        private void e(String r41, long r42, long r44, boolean r46, long r47, long r49, long r51, long r53) {
            a r15 = this;
            long r19 = System.currentTimeMillis();
            long r1 = r44 - r47;
            int r11 = (int) (r1 / FrameTracer.n(r15.b));     // Catch: Throwable -> L62
            if (FrameTracer.v(r15.b) != null) goto L6;
        L13:
            FrameTracer r0 = r15.b;     // Catch: Throwable -> L62
            FrameTracer.z(r0, FrameTracer.l(r0) + ((double) r11));     // Catch: Throwable -> L62
            FrameTracer r2 = r15.b;     // Catch: Throwable -> L62
            FrameTracer.A(r2, FrameTracer.m(r2) + Math.max(r1, FrameTracer.n(r15.b)));     // Catch: Throwable -> L62
            HashSet r38 = FrameTracer.w(r15.b);     // Catch: Throwable -> L62
            monitor-enter(r38);     // Catch: Throwable -> L62
            Iterator r3 = FrameTracer.w(r15.b).iterator();     // Catch: Throwable -> L54
        L16:
            if (r3.hasNext() == false) goto L46;
            com.duowan.sword.plugin.trace.listeners.b r12 = (com.duowan.sword.plugin.trace.listeners.b) r3.next();     // Catch: Throwable -> L54
            if (FrameTracer.i(r15.b).isDebug() == false) goto L22;
            r12.b = SystemClock.uptimeMillis();     // Catch: Throwable -> L54
        L22:
            if (r12.h() != null) goto L70;
            int r22 = r11;
            com.duowan.sword.plugin.trace.listeners.b r23 = r12;
            char r24 = 0;
            r23.f(r41, r42, r44, r22, r46, r47, r49, r51, r53);     // Catch: Throwable -> L44
        L34:
            a r4 = this;
        L78:
        L42:
            th = th;
            int r6 = 2;
        L56:
            monitor-exit(r38);     // Catch: Throwable -> L60
            throw th;     // Catch: Throwable -> L58
        L58:
            th = th;
        L64:
            long r5 = System.currentTimeMillis() - r19;
            if (FrameTracer.i(r4.b).isDebug() == true) goto L67;
        L69:
            throw th;
        L67:
            if (r5 <= FrameTracer.n(r4.b)) goto L69;
            Object[] r7 = new Object[r6];
            r7[r24] = Integer.valueOf(FrameTracer.w(r4.b).size());
            r7[1] = Long.valueOf(r5);
            s.i("FrameTracer", "[notifyListener] warm! maybe do heavy work in doFrameSync! size:%s cost:%sms", r7);
            goto L69
        L36:
            if (FrameTracer.i(r4.b).isDebug() == false) goto L41;
            com.duowan.sword.plugin.trace.listeners.b r8 = r23;
            long r9 = SystemClock.uptimeMillis() - r8.b;     // Catch: Throwable -> L42
            r8.b = r9;     // Catch: Throwable -> L42
            r6 = 2;
            Object[] r10 = new Object[2];     // Catch: Throwable -> L60
            r10[r24] = Long.valueOf(r9);     // Catch: Throwable -> L60
            r10[1] = r8;     // Catch: Throwable -> L60
            s.a("FrameTracer", "[notifyListener] cost:%sms listener:%s", r10);     // Catch: Throwable -> L60
        L60:
            th = th;
        L41:
            r15 = r4;
            r3 = r3;
            r11 = r22;
            goto L16
        L70:
        L31:
            th = th;
            r24 = 0;
        L45:
            r6 = 2;
            r4 = this;
            goto L56
        L24:
            if (r12.i() > 0) goto L26;
            r22 = r11;
            r23 = r12;
            r24 = 0;
            r12.h().execute(new RunnableC0310a(this, r12, r41, r42, r44, r11, r46, r47, r49, r51, r53));     // Catch: Throwable -> L44
        L44:
            th = th;
            goto L45
        L26:
            r12.b(r41, r42, r44, r11, r46, r47, r49, r51, r53);     // Catch: Throwable -> L54
            r3 = r3;
            r22 = r11;
            r23 = r12;
            r4 = r15;
            r24 = 0;
            goto L78
        L46:
            a r13 = r15;
            monitor-exit(r38);     // Catch: Throwable -> L60
            long r14 = System.currentTimeMillis() - r19;
            if (FrameTracer.i(r13.b).isDebug() == true) goto L51;
            return;
        L51:
            if (r14 <= FrameTracer.n(r13.b)) goto L89;
            s.i("FrameTracer", "[notifyListener] warm! maybe do heavy work in doFrameSync! size:%s cost:%sms", new Object[]{Integer.valueOf(FrameTracer.w(r13.b).size()), Long.valueOf(r14)});
            return;
        L89:
            return;
        L54:
            th = th;
            r4 = r15;
            r6 = 2;
            r24 = 0;
            goto L56
        L6:
            if (r11 <= FrameTracer.k(r15.b)) goto L13;
        L11:
            e = move-exception;
            s.b("FrameTracer", "dropFrameListener error e:" + e.getMessage(), new Object[0]);     // Catch: Throwable -> L62
            goto L13
        L8:
            if (com.duowan.sword.plugin.trace.util.b.b() == null) goto L13;
            FrameTracer.v(r15.b).a(r11, r1, com.duowan.sword.plugin.trace.util.b.b());     // Catch: Exception -> L11 Throwable -> L62
        L62:
            th = th;
            r4 = r15;
            r6 = 2;
            r24 = 0;
            goto L64
        }

        @Override // com.duowan.sword.plugin.trace.listeners.g
        public void c(String r5, long r6, long r8, boolean r10, long r11, long r13, long r15, long r17) {
            if (this.b.d() == true) goto L5;
            return;
        L5:
            if (FrameTracer.i(this.b).isDebug() == false) goto L7;
            s.a("FrameTracer", "doFrame ", new Object[0]);
        L7:
            e(r5, r6, r8, r10, r11, r13, r15, r17);
        }
    }

    class b implements Window$OnFrameMetricsAvailableListener {
        private float a;
        private float b;
        private int c;
        private int d;
        private WindowManager.LayoutParams e;
        final /* synthetic */ Activity f;
        final /* synthetic */ FrameTracer g;

        b(FrameTracer r1, Activity r2) {
            this.g = r1;
            this.f = r2;
            this.a = FrameTracer.x;
            this.b = (FrameTracer.k(r1) / 60.0f) * this.a;
            this.c = -1;
            this.d = -1;
        }

        private void a(Window r3) {
            if (this.e != null) goto L6;
            this.e = r3.getAttributes();
        L6:
            if (this.e.preferredDisplayModeId == this.c) goto L8;
        L9:
            this.c = this.e.preferredDisplayModeId;
            this.d = FrameTracer.k(this.g);
            this.a = FrameTracer.C(this.g, r3);
            this.b = (FrameTracer.k(this.g) / 60.0f) * this.a;
            return;
        L8:
            if (this.d != FrameTracer.k(this.g)) goto L9;
        }

        @RequiresApi
        public void onFrameMetricsAvailable(Window r7, FrameMetrics r8, int r9) {
            if (FrameTracer.x(this.g).isPluginInvalid() == false) goto L11;
            s.i("FrameTracer", "plugin is destroyed, skip onFrameMetricsAvailable", new Object[0]);
            com.duowan.sword.plugin.trace.tracer.b.a(this.f.getWindow(), (Window$OnFrameMetricsAvailableListener) FrameTracer.o(this.g).remove(Integer.valueOf(this.f.hashCode())));     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            s.b("FrameTracer", "removeOnFrameMetricsAvailableListener onFrameMetricsAvailable error : " + th.getMessage(), new Object[0]);
            return;
        L11:
            if (this.g.d() == false) goto L41;
            int r10 = FrameDuration.UNKNOWN_DELAY_DURATION.ordinal();
        L14:
            if (r10 > FrameDuration.TOTAL_DURATION.ordinal()) goto L22;
            long r1 = com.duowan.sword.plugin.trace.tracer.e.a(r8, FrameDuration.indices[r10]);
            if (r1 < 0) goto L21;
            if (r1 >= 4611686018427387903L) goto L53;
            r10 = r10 + 1;
            goto L14
        L53:
            return;
        L21:
            return;
        L22:
            FrameMetrics r11 = new FrameMetrics(r8);
            a(r7);
            long r12 = com.duowan.sword.plugin.trace.tracer.e.a(r11, 8);
            float r2 = 1.0E9f / this.a;
            float r13 = Math.max(0.0f, (r12 - r2) / r2);
            FrameTracer r14 = this.g;
            FrameTracer.z(r14, FrameTracer.l(r14) + ((double) r13));
            if (FrameTracer.j(this.g) != null) goto L25;
        L27:
            HashSet r15 = FrameTracer.r(this.g);
            monitor-enter(r15);
            Iterator r3 = FrameTracer.r(this.g).iterator();     // Catch: Throwable -> L37
        L31:
            if (r3.hasNext() == false) goto L33;
            ((com.duowan.sword.plugin.trace.listeners.d) r3.next()).a(AppMethodBeat.getVisibleScene(), r11, r13, this.a);     // Catch: Throwable -> L37
            goto L31
        L33:
            monitor-exit(r15);     // Catch: Throwable -> L37
            if (FrameTracer.i(this.g).isDebug() == false) goto L54;
            s.a("FrameTracer", "metricsToString: " + FrameTracer.H(r11), new Object[0]);
            return;
        L54:
            return;
        L37:
            th = move-exception;
            throw th;
        L25:
            if (r13 < this.b) goto L27;
            FrameTracer.j(this.g).a(AppMethodBeat.getVisibleScene(), r11, r13, this.a);
            goto L27
        L41:
            if (FrameTracer.i(this.g).isDebug() == false) goto L56;
            s.a("FrameTracer", "onFrameMetricsAvailable not foreground", new Object[0]);
            return;
        }
    }

    @RequiresApi
    class c implements com.duowan.sword.plugin.trace.listeners.f {
        final /* synthetic */ FrameTracer a;

        c(FrameTracer r1) {
            this.a = r1;
        }

        @Override // com.duowan.sword.plugin.trace.listeners.f
        public int a() {
            return FrameTracer.i(this.a).getDropFrameThreshold();
        }

        @Override // com.duowan.sword.plugin.trace.listeners.f
        public void b(@NonNull String r16, long[] r17, int[] r18, int[] r19, float r20, float r21, float r22) {
            /*  JADX ERROR: Simple mode code generation failed
                java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
                	at java.base/jdk.internal.util.Preconditions.outOfBounds(Unknown Source)
                	at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Unknown Source)
                	at java.base/jdk.internal.util.Preconditions.checkIndex(Unknown Source)
                	at java.base/java.util.Objects.checkIndex(Unknown Source)
                	at java.base/java.util.ArrayList.get(Unknown Source)
                	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:354)
                	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                	at java.base/java.util.ArrayList.forEach(Unknown Source)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                	at jadx.core.codegen.ClassGen.addInnerClass(ClassGen.java:320)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:297)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
                	at java.base/java.util.ArrayList.forEach(Unknown Source)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
                	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
                	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
                	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
                	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
                	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
                	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
                	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
                	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
                	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
                	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
                	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
                	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
                	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
                	at jadx.core.ProcessClass.process(ProcessClass.java:89)
                	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
                	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
                	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
                	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
                */
            /*
                Method dump skipped, instruction units count: 401
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.duowan.sword.plugin.trace.tracer.FrameTracer.c.b(java.lang.String, long[], int[], int[], float, float, float):void");
        }

        @Override // com.duowan.sword.plugin.trace.listeners.f
        public boolean c() {
            return FrameTracer.i(this.a).isSkipFirstFrame();
        }

        @Override // com.duowan.sword.plugin.trace.listeners.f
        public int d() {
            return FrameTracer.i(this.a).getTimeSliceMs();
        }

        @Override // com.duowan.sword.plugin.trace.listeners.f
        public String getName() {
            return null;
        }
    }

    @Deprecated
    public interface d {
        void a(int r1, long r2, String r4);
    }

    @RequiresApi
    private class e {
        private final long[] a;
        private final int[] b;
        private final int[] c;
        private float d;
        private float e;
        private float f;
        private long g;
        private String h;
        private int i;
        com.duowan.sword.plugin.trace.listeners.f j;
        final /* synthetic */ FrameTracer k;

        e(FrameTracer r1, com.duowan.sword.plugin.trace.listeners.f r2) {
            this.k = r1;
            this.a = new long[FrameDuration.values().length];
            this.b = new int[DropStatus.values().length];
            this.c = new int[DropStatus.values().length];
            this.i = 0;
            this.j = r2;
        }

        private void b(int r6) {
            long r0 = r6;
            if (r0 < FrameTracer.p(this.k)) goto L6;
            int[] r1 = this.b;
            DropStatus r2 = DropStatus.DROPPED_FROZEN;
            int r3 = r2.ordinal();
            r1[r3] = r1[r3] + 1;
            int[] r4 = this.c;
            int r5 = r2.ordinal();
            r4[r5] = r4[r5] + r6;
            return;
        L6:
            if (r0 < FrameTracer.q(this.k)) goto L9;
            int[] r7 = this.b;
            DropStatus r8 = DropStatus.DROPPED_HIGH;
            int r9 = r8.ordinal();
            r7[r9] = r7[r9] + 1;
            int[] r10 = this.c;
            int r11 = r8.ordinal();
            r10[r11] = r10[r11] + r6;
            return;
        L9:
            if (r0 < FrameTracer.t(this.k)) goto L11;
            int[] r12 = this.b;
            DropStatus r13 = DropStatus.DROPPED_MIDDLE;
            int r14 = r13.ordinal();
            r12[r14] = r12[r14] + 1;
            int[] r15 = this.c;
            int r16 = r13.ordinal();
            r15[r16] = r15[r16] + r6;
            return;
        L11:
            long r17 = FrameTracer.u(this.k);
            int[] r18 = this.b;
            if (r0 < r17) goto L14;
            DropStatus r19 = DropStatus.DROPPED_NORMAL;
            int r20 = r19.ordinal();
            r18[r20] = r18[r20] + 1;
            int[] r21 = this.c;
            int r22 = r19.ordinal();
            r21[r22] = r21[r22] + r6;
            return;
        L14:
            DropStatus r23 = DropStatus.DROPPED_BEST;
            int r24 = r23.ordinal();
            r18[r24] = r18[r24] + 1;
            int[] r25 = this.c;
            int r26 = r23.ordinal();
            r25[r26] = r25[r26] + Math.max(r6, 0);
        }

        private void c() {
            this.d = 0.0f;
            this.e = 0.0f;
            this.f = 0.0f;
            this.i = 0;
            Arrays.fill(this.a, 0);
            Arrays.fill(this.b, 0);
            Arrays.fill(this.c, 0);
        }

        public void a(String r7, FrameMetrics r8, float r9, float r10) {
            if (this.j.c() == false) goto L7;
            if (com.duowan.sword.plugin.trace.tracer.e.a(r8, 9) != 1) goto L7;
            return;
        L7:
            if (r9 >= ((r10 / 60.0f) * this.j.a())) goto L10;
            return;
        L10:
            if (this.i != 0) goto L12;
            this.g = SystemClock.uptimeMillis();
        L12:
            int r0 = FrameDuration.UNKNOWN_DELAY_DURATION.ordinal();
        L14:
            if (r0 > FrameDuration.TOTAL_DURATION.ordinal()) goto L17;
            long[] r1 = this.a;
            r1[r0] = r1[r0] + com.duowan.sword.plugin.trace.tracer.e.a(r8, FrameDuration.indices[r0]);
            r0 = r0 + 1;
            goto L14
        L17:
            if (FrameTracer.w < 31) goto L19;
            long[] r2 = this.a;
            int r3 = FrameDuration.GPU_DURATION.ordinal();
            r2[r3] = r2[r3] + com.duowan.sword.plugin.trace.tracer.e.a(r8, 12);
        L19:
            this.d += r9;
            b(Math.round(r9));
            this.e += r10;
            this.f += Math.max(com.duowan.sword.plugin.trace.tracer.e.a(r8, 8), 1.0E9f / r10);
            this.i++;
            this.h = r7;
            if ((SystemClock.uptimeMillis() - this.g) < this.j.d()) goto L25;
            d();
            return;
        }

        void d() {
            int r0 = this.i;
            if (r0 <= 20) goto L9;
            this.d /= r0;
            this.e /= r0;
            this.f /= r0;
            int r1 = 0;
        L5:
            long[] r3 = this.a;
            if (r1 >= r3.length) goto L8;
            r3[r1] = r3[r1] / ((long) this.i);
            r1 = r1 + 1;
            goto L5
        L8:
            this.j.b(this.h, r3, this.b, this.c, this.d, this.e, 1.0E9f / this.f);
        L9:
            c();
        }
    }

    @RequiresApi
    private class f implements com.duowan.sword.plugin.trace.listeners.d {
        private final Handler a;
        private final HashMap<String, e> b;
        private final HashMap<com.duowan.sword.plugin.trace.listeners.f, e> c;
        final /* synthetic */ FrameTracer d;

        class a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ FrameMetrics b;
            final /* synthetic */ float c;
            final /* synthetic */ float d;
            final /* synthetic */ f f;

            a(f r1, String r2, FrameMetrics r3, float r4, float r5) {
                this.f = r1;
                this.a = r2;
                this.b = r3;
                this.c = r4;
                this.d = r5;
            }

            @Override // java.lang.Runnable
            public void run() {
                String r0 = this.a.getClass().getName();
                f r1 = this.f;
                monitor-enter(r1);
                e r2 = (e) f.b(this.f).get(r0);     // Catch: Throwable -> L13
                if (r2 == null) goto L7;
                r2.a(this.a, this.b, this.c, this.d);     // Catch: Throwable -> L13
            L7:
                Iterator r3 = f.c(this.f).values().iterator();     // Catch: Throwable -> L13
            L9:
                if (r3.hasNext() == false) goto L11;
                ((e) r3.next()).a(this.a, this.b, this.c, this.d);     // Catch: Throwable -> L13
                goto L9
            L11:
                monitor-exit(r1);     // Catch: Throwable -> L13
                return;
            L13:
                th = move-exception;
                throw th;
            }
        }

        private f(FrameTracer r2) {
            this.d = r2;
            this.a = new Handler(SwordExecutor.a.m().getLooper());
            this.b = new HashMap();
            this.c = new HashMap();
        }

        /* synthetic */ f(FrameTracer r1, com.duowan.sword.plugin.trace.tracer.f r2) {
            this(r1);
        }

        static /* bridge */ /* synthetic */ HashMap b(f r0) {
            return r0.b;
        }

        static /* bridge */ /* synthetic */ HashMap c(f r0) {
            return r0.c;
        }

        @Override // com.duowan.sword.plugin.trace.listeners.d
        public void a(String r9, FrameMetrics r10, float r11, float r12) {
            this.a.post(new a(this, r9, r10, r11, r12));
        }

        public synchronized void d(@NonNull com.duowan.sword.plugin.trace.listeners.f r7) {
            monitor-enter(this);
        L20:
            th = move-exception;
            throw th;
        L4:
            if (r7.d() >= 1) goto L6;
        L17:
            s.b("FrameTracer", "Illegal value, intervalMs=%d, threshold=%d, activity=%s", new Object[]{Integer.valueOf(r7.d()), Integer.valueOf(r7.a()), r7.getClass().getName()});     // Catch: Throwable -> L20
            monitor-exit(this);
            return;
        L6:
            if (r7.a() < 0) goto L17;
            String r0 = r7.getName();     // Catch: Throwable -> L20
            e r1 = new e(this.d, r7);     // Catch: Throwable -> L20
            if (r0 != null) goto L11;
        L14:
            this.c.put(r7, r1);     // Catch: Throwable -> L20
        L15:
            monitor-exit(this);
            return;
        L11:
            if (r0.isEmpty() == true) goto L14;
            this.b.put(r0, r1);     // Catch: Throwable -> L20
            goto L15
        }

        public synchronized void e() {
            monitor-enter(this);
            Iterator<e> r0 = this.c.values().iterator();     // Catch: Throwable -> L14
        L5:
            if (r0.hasNext() == false) goto L7;
            r0.next().d();     // Catch: Throwable -> L14
            goto L5
        L7:
            Iterator<e> r1 = this.b.values().iterator();     // Catch: Throwable -> L14
        L8:
            if (r1.hasNext() == false) goto L12;
            r1.next().d();     // Catch: Throwable -> L14
            goto L8
        L12:
            monitor-exit(this);
            return;
        L14:
            th = move-exception;
            throw th;
        }
    }

    static {
        w = Build.VERSION.SDK_INT;
        x = 60.0f;
    }

    public FrameTracer(TraceConfig r4, TracePlugin r5) {
        this.d = new HashSet();
        this.g = new a(this);
        this.j = 0;
        this.l = new HashSet();
        this.r = new ConcurrentHashMap();
        this.s = r5;
        this.k = r4;
        this.f = com.duowan.sword.plugin.trace.core.b.p().n();
        this.v = r4.getTimeSliceMs();
        this.m = r4.getFrozenThreshold();
        this.n = r4.getHighThreshold();
        this.p = r4.getNormalThreshold();
        this.o = r4.getMiddleThreshold();
        this.t = r4.getMaxSampleThreshold();
        s.f("FrameTracer", "[init] frameIntervalMs:%s isFPSEnable:%s", new Object[]{Long.valueOf(this.f), Boolean.valueOf(r4.isFPSEnable())});
    }

    static /* bridge */ /* synthetic */ void A(FrameTracer r0, long r1) {
        r0.c = r1;
    }

    static /* bridge */ /* synthetic */ void B(FrameTracer r0, int r1) {
        r0.u = r1;
    }

    static /* bridge */ /* synthetic */ float C(FrameTracer r0, Window r1) {
        return r0.G(r1);
    }

    private float G(Window r3) {
        if (w < 30) goto L7;
        Display r4 = com.duowan.sword.plugin.trace.tracer.d.a(r3.getContext());
    L6:
        return r4.getRefreshRate();
    L7:
        r4 = r3.getWindowManager().getDefaultDisplay();
        goto L6
    }

    @RequiresApi
    public static String H(FrameMetrics r3) {
        StringBuilder r0 = new StringBuilder();
        r0.append("{unknown_delay_duration=");
        r0.append(com.duowan.sword.plugin.trace.tracer.e.a(r3, 0));
        r0.append("; input_handling_duration=");
        r0.append(com.duowan.sword.plugin.trace.tracer.e.a(r3, 1));
        r0.append("; animation_duration=");
        r0.append(com.duowan.sword.plugin.trace.tracer.e.a(r3, 2));
        r0.append("; layout_measure_duration=");
        r0.append(com.duowan.sword.plugin.trace.tracer.e.a(r3, 3));
        r0.append("; draw_duration=");
        r0.append(com.duowan.sword.plugin.trace.tracer.e.a(r3, 4));
        r0.append("; sync_duration=");
        r0.append(com.duowan.sword.plugin.trace.tracer.e.a(r3, 5));
        r0.append("; command_issue_duration=");
        r0.append(com.duowan.sword.plugin.trace.tracer.e.a(r3, 6));
        r0.append("; swap_buffers_duration=");
        r0.append(com.duowan.sword.plugin.trace.tracer.e.a(r3, 7));
        r0.append("; total_duration=");
        r0.append(com.duowan.sword.plugin.trace.tracer.e.a(r3, 8));
        r0.append("; first_draw_frame=");
        r0.append(com.duowan.sword.plugin.trace.tracer.e.a(r3, 9));
        if (w < 31) goto L5;
        r0.append("; gpu_duration=");
        r0.append(com.duowan.sword.plugin.trace.tracer.e.a(r3, 12));
    L5:
        r0.append("}");
        return r0.toString();
    }

    static /* bridge */ /* synthetic */ TraceConfig i(FrameTracer r0) {
        return r0.k;
    }

    static /* bridge */ /* synthetic */ com.duowan.sword.plugin.trace.listeners.c j(FrameTracer r0) {
        return r0.i;
    }

    static /* bridge */ /* synthetic */ int k(FrameTracer r0) {
        return r0.j;
    }

    static /* bridge */ /* synthetic */ double l(FrameTracer r2) {
        return r2.b;
    }

    static /* bridge */ /* synthetic */ long m(FrameTracer r2) {
        return r2.c;
    }

    static /* bridge */ /* synthetic */ long n(FrameTracer r2) {
        return r2.f;
    }

    static /* bridge */ /* synthetic */ Map o(FrameTracer r0) {
        return r0.r;
    }

    static /* bridge */ /* synthetic */ long p(FrameTracer r2) {
        return r2.m;
    }

    static /* bridge */ /* synthetic */ long q(FrameTracer r2) {
        return r2.n;
    }

    static /* bridge */ /* synthetic */ HashSet r(FrameTracer r0) {
        return r0.l;
    }

    static /* bridge */ /* synthetic */ int s(FrameTracer r0) {
        return r0.t;
    }

    static /* bridge */ /* synthetic */ long t(FrameTracer r2) {
        return r2.o;
    }

    static /* bridge */ /* synthetic */ long u(FrameTracer r2) {
        return r2.p;
    }

    static /* bridge */ /* synthetic */ d v(FrameTracer r0) {
        return r0.h;
    }

    static /* bridge */ /* synthetic */ HashSet w(FrameTracer r0) {
        return r0.d;
    }

    static /* bridge */ /* synthetic */ TracePlugin x(FrameTracer r0) {
        return r0.s;
    }

    static /* bridge */ /* synthetic */ int y(FrameTracer r0) {
        return r0.u;
    }

    static /* bridge */ /* synthetic */ void z(FrameTracer r0, double r1) {
        r0.b = r1;
    }

    @RequiresApi
    public void D(com.duowan.sword.plugin.trace.listeners.d r3) {
        HashSet<com.duowan.sword.plugin.trace.listeners.d> r0 = this.l;
        monitor-enter(r0);
        this.l.add(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void E() {
        s.f("FrameTracer", "forceDisable", new Object[0]);
        J();
        if (w < 24) goto L7;
        Application r0 = t.b;
        if (r0 == null) goto L7;
        r0.unregisterActivityLifecycleCallbacks(this);
        this.l.clear();
        this.r.clear();
        return;
    L7:
        com.duowan.sword.plugin.trace.core.b.p().u(this.g);
        this.d.clear();
    }

    public void F() {
        s.f("FrameTracer", "forceEnable", new Object[0]);
        if (w < 24) goto L7;
        Application r0 = t.b;
        if (r0 == null) goto L7;
        r0.registerActivityLifecycleCallbacks(this);
        f r1 = new f(this, null);
        this.q = r1;
        D(r1);
        I(new c(this));
        return;
    L7:
        com.duowan.sword.plugin.trace.core.b.p().g(this.g);
    }

    @RequiresApi
    public void I(com.duowan.sword.plugin.trace.listeners.f r2) {
        f r0 = this.q;
        if (r0 == null) goto L6;
        r0.d(r2);
        return;
    }

    public void J() {
        this.h = null;
        this.i = null;
    }

    @Override // com.duowan.sword.plugin.trace.tracer.g
    public void e() {
        super.e();
        if (this.k.isFPSEnable() == false) goto L6;
        F();
        return;
    }

    @Override // com.duowan.sword.plugin.trace.tracer.g
    public void g() {
        super.g();
        if (this.k.isFPSEnable() == false) goto L6;
        E();
        return;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity r1, Bundle r2) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @RequiresApi
    public void onActivityDestroyed(Activity r3) {
        com.duowan.sword.plugin.trace.tracer.b.a(r3.getWindow(), this.r.remove(Integer.valueOf(r3.hashCode())));     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        s.b("FrameTracer", "removeOnFrameMetricsAvailableListener error : " + th.getMessage(), new Object[0]);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @RequiresApi
    public void onActivityPaused(Activity r1) {
        this.q.e();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    @RequiresApi
    public void onActivityResumed(Activity r6) {
        if (this.r.containsKey(Integer.valueOf(r6.hashCode())) == false) goto L5;
        return;
    L5:
        if (this.k.isDebug() == false) goto L7;
    L9:
        float r0 = G(r6.getWindow());
        x = r0;
        s.f("FrameTracer", "default refresh rate is %dHz", new Object[]{Integer.valueOf((int) r0)});
        b r1 = new b(this, r6);
        this.r.put(Integer.valueOf(r6.hashCode()), r1);
        com.duowan.sword.plugin.trace.tracer.c.a(r6.getWindow(), r1, SwordExecutor.a.m());
        s.f("FrameTracer", "onActivityResumed addOnFrameMetricsAvailableListener", new Object[0]);
        return;
    L7:
        if (AppMethodBeat.isVisibleSceneValid() == true) goto L9;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity r1, Bundle r2) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity r1) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity r1) {
    }
}
