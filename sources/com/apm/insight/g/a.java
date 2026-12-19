package com.apm.insight.g;

import android.os.Looper;
import android.os.SystemClock;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.ICrashFilter;
import com.apm.insight.IOOMCallback;
import com.apm.insight.i;
import com.apm.insight.l.f;
import com.apm.insight.l.k;
import com.apm.insight.l.o;
import com.apm.insight.l.q;
import com.apm.insight.l.r;
import com.apm.insight.l.v;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.p;
import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import okio.Segment;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public class a implements Thread.UncaughtExceptionHandler {
    private static a a;
    private static volatile boolean i;
    private static volatile ThreadLocal<Boolean> j;
    private static ArrayList<b> l;
    private Thread.UncaughtExceptionHandler b;
    private c c;
    private c d;
    private volatile int e;
    private volatile int f;
    private ConcurrentHashMap<String, Object> g;
    private ConcurrentHashMap<String, Object> h;
    private JSONArray k;

    static {
        j = new ThreadLocal();
        l = new ArrayList();
    }

    private a() {
        this.g = new ConcurrentHashMap();
        this.h = new ConcurrentHashMap();
        d();
    }

    private static int a(Throwable r5, Thread r6) {
        int r0 = 0;
        int r1 = 0;
    L4:
        if (r0 >= l.size()) goto L11;
        r1 = r1 | l.get(r0).a(r5, r6);
    L10:
        r0 = r0 + 1;
    L8:
        th = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", th);
    L11:
        return r1;
    }

    public static a a() {
        if (a != null) goto L6;
        a = new a();
    L6:
        return a;
    }

    private String a(File r3, boolean r4, Throwable r5, String r6, Thread r7, boolean r8) {
        String r9 = r3.getAbsolutePath();
        this.h.put(r3.getName(), r3);
        r3.getParentFile().mkdirs();     // Catch: Throwable -> L5
        r3.createNewFile();     // Catch: Throwable -> L5
        NativeImpl.c(r9);     // Catch: Throwable -> L5
    L6:
        String r0 = null;
        if (r8 == false) goto L58;
        int r10 = NativeImpl.h(r9);
        if (r10 > 0) goto L61;
    L44:
        return r0;
    L61:
        NativeImpl.a(r10, com.apm.insight.l.a.c(i.g()));     // Catch: Throwable -> L45
        NativeImpl.a(r10, "\n");     // Catch: Throwable -> L45
        NativeImpl.a(r10, r5.getMessage());     // Catch: Throwable -> L45
        NativeImpl.a(r10, "\n");     // Catch: Throwable -> L45
        NativeImpl.a(r10, r5.getClass().getName());     // Catch: Throwable -> L45
        if (r5.getMessage() == null) goto L13;
        NativeImpl.a(r10, ": ");     // Catch: Throwable -> L45
        NativeImpl.a(r10, r5.getMessage());     // Catch: Throwable -> L45
    L13:
        NativeImpl.a(r10, "\n");     // Catch: Throwable -> L45
        NativeImpl.a(r10, r7.getName());     // Catch: Throwable -> L45
        NativeImpl.a(r10, "\n");     // Catch: Throwable -> L45
    L51:
        NativeImpl.a(r10, "stack:");     // Catch: Throwable -> L46
        NativeImpl.a(r10, "\n");     // Catch: Throwable -> L46
    L15:
        v.a(r5, r10);
        NativeImpl.b(r10);
        goto L44
    L58:
        FileOutputStream r11 = new FileOutputStream(r3, true);     // Catch: Throwable -> L50
        if (r.a(32768) == true) goto L22;
        r11.write((com.apm.insight.l.a.c(i.g()) + "\n").getBytes());     // Catch: Throwable -> L47
        r11.write((r5.getMessage() + "\n").getBytes());     // Catch: Throwable -> L47
        r11.write((r5 + "\n").getBytes());     // Catch: Throwable -> L47
        r11.write((r7.getName() + "\n").getBytes());     // Catch: Throwable -> L47
        goto L53
    L22:
        throw new RuntimeException("test exception before write stack");     // Catch: Throwable -> L47
    L53:
        r11.write("stack:\n".getBytes());     // Catch: Throwable -> L48
    L57:
    L34:
        th = move-exception;
    L41:
        th = move-exception;
        r11.write("err:\n".getBytes());     // Catch: Throwable -> L49
        r11.write((th + "\n").getBytes());     // Catch: Throwable -> L49
        r11.write((th + "\n").getBytes());     // Catch: Throwable -> L49
    L43:
        k.a(r11);
        goto L44
    L37:
        if (r.a(16384) == true) goto L40;
        r5.printStackTrace(new PrintStream(r11));     // Catch: Throwable -> L41
        goto L43
    L40:
        throw new RuntimeException("test exception system write stack");     // Catch: Throwable -> L41
    L26:
        if (r.a(Segment.SIZE) == true) goto L33;
        PrintStream r12 = new PrintStream(r11);     // Catch: Throwable -> L34
        if (Looper.getMainLooper() != Looper.myLooper()) goto L30;
        com.apm.insight.l.e.a r13 = new AnonymousClass1(this);     // Catch: Throwable -> L34
    L31:
        r0 = v.a(r5, r7, r12, r13);     // Catch: Throwable -> L34
        k.a(r11);     // Catch: Throwable -> L34
        goto L43
    L30:
        r13 = new com.apm.insight.l.e.a();     // Catch: Throwable -> L34
        goto L31
    L33:
        throw new RuntimeException("test exception npth write stack");     // Catch: Throwable -> L34
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [int] */
    /* JADX WARN: Type inference failed for: r0v16, types: [int] */
    /* JADX WARN: Type inference failed for: r0v20, types: [int] */
    /* JADX WARN: Type inference failed for: r0v22, types: [int] */
    /* JADX WARN: Type inference failed for: r0v35, types: [int] */
    /* JADX WARN: Type inference failed for: r0v37, types: [int] */
    /* JADX WARN: Type inference failed for: r1v23, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v11, types: [com.apm.insight.a.a] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19, types: [int] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Thread] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private Throwable a(Thread r23, Throwable r24) {
        Thread r1 = r23;
        if (this.e >= 3) goto L5;
    L7:
        this.e++;
        this.f++;
        if (i == false) goto L10;
        j.set(Boolean.TRUE);
    L10:
        i = true;
        long r10 = System.currentTimeMillis();
        boolean r12 = a(r10);
        boolean r0 = v.c(r24);     // Catch: Throwable -> L19
        if (r0 == true) goto L154;
    L17:
        boolean r2 = false;
    L18:
        boolean r19 = r2;
    L156:
        if (r12 == false) goto L23;
        CrashType r3 = CrashType.LAUNCH;     // Catch: Throwable -> L107
    L24:
        String r7 = i.a(r10, r3, r0, false);     // Catch: Throwable -> L107
        File r6 = new File(o.a(i.g()), r7);     // Catch: Throwable -> L107
        File r5 = new File(r6, "logEventStack");     // Catch: Throwable -> L107
        Throwable r4 = r24;
        File r16 = r5;
        String r8 = r7;
        String r9 = a(r5, r0, r4, r8, r23, r19);     // Catch: Throwable -> L107
        if ((a(r24, r1) & 1) != 0) goto L31;
        if (r9 == null) goto L30;
        if (i.i().isCrashIgnored(r9) == true) goto L31;
    L30:
        boolean r21 = false;
    L146:
        JSONArray r11 = com.apm.insight.entity.b.a(r24, r1, r6);     // Catch: Throwable -> L105
        this.k = r11;     // Catch: Throwable -> L105
        if (r11 != null) goto L35;
        boolean r13 = true;
    L36:
        if (r13 == true) goto L40;
        if (r21 == true) goto L40;
        String r14 = r7;
    L44:
        f.a();     // Catch: Throwable -> L105
        com.apm.insight.k.b.a().b();     // Catch: Throwable -> L105
        boolean r20 = g();     // Catch: Throwable -> L105
        boolean r15 = r4;
        r15 = r4;
        long r17 = r8;
        r17 = r8;
        if (r19 == false) goto L50;
        if (r20 == false) goto L50;
        boolean r18 = r12;
        long r22 = r10;
        a(r23, r24, r18, r22);     // Catch: Throwable -> L103
        r15 = r18;
        r17 = r22;
    L103:
        th = th;
        long r25 = r10;
        boolean r26 = r12;
        ?? r27 = r24;
        ?? r28 = r1;
        ?? r29 = 1;
    L152:
    L128:
        th = move-exception;
        if (r21 == true) goto L136;
        if (r19 == false) goto L134;
        if (r20 == true) goto L134;
        a(r23, r24, r26, r25);     // Catch: Throwable -> L145
    L135:
        throw th;
    L134:
        f();     // Catch: Throwable -> L145
        e();     // Catch: Throwable -> L145
        c(r23, r24);     // Catch: Throwable -> L145
        goto L135
    L136:
        monitor-enter(this);
        this.f -= r29;     // Catch: Throwable -> L141
        this.e -= r29;     // Catch: Throwable -> L141
        return b(r27, r28);
    L141:
        th = move-exception;
        throw th;
    L110:
        if (v.c(th) == true) goto L112;
        q.a(th);     // Catch: Throwable -> L128
    L112:
        if (r21 == true) goto L120;
        if (r19 == false) goto L117;
        if (r20 == true) goto L117;
        a(r23, r24, r26, r25);     // Catch: Throwable -> L144
    L117:
        f();     // Catch: Throwable -> L144
    L92:
        e();     // Catch: Throwable -> L144
        c(r23, r24);     // Catch: Throwable -> L144
        goto L119
    L120:
        monitor-enter(this);
        this.f -= r29;     // Catch: Throwable -> L125
        this.e -= r29;     // Catch: Throwable -> L125
        monitor-exit(this);     // Catch: Throwable -> L125
        return b(r27, r28);
    L125:
        th = move-exception;
        throw th;
    L50:
        if (r.a(1) == false) goto L52;
        this.h.clear();     // Catch: Throwable -> L103
    L52:
        if (r12 == false) goto L54;
        CrashType r30 = CrashType.LAUNCH;     // Catch: Throwable -> L103
    L55:
        StringBuilder r31 = new StringBuilder();     // Catch: Throwable -> L103
        Object r32 = "[uncaughtException] isLaunchCrash=";
        r31.append("[uncaughtException] isLaunchCrash=");     // Catch: Throwable -> L103
        r31.append(r12);     // Catch: Throwable -> L103
        q.a(r31.toString());     // Catch: Throwable -> L103
        ?? r33 = com.apm.insight.a.a.a();     // Catch: Throwable -> L103
        r33.a(r30, r10, r14);     // Catch: Throwable -> L103
        r1 = b(r23, r24);     // Catch: Throwable -> L103
        if (r1 != 0) goto L169;
    L70:
        long r34 = r10;
        boolean r35 = r12;
        Throwable r36 = r24;
        boolean r37 = true;
        ?? r38 = 1;
        r33 = 1;
        if (r1 != 0) goto L148;
    L84:
        Thread r39 = r1;
        Object r40 = r36;
        boolean r41 = r35;
        long r42 = r34;
    L85:
        if (r21 == true) goto L94;
        if (r19 == false) goto L91;
        if (r20 == true) goto L91;
        a(r23, r24, r41, r42);     // Catch: Throwable -> L144
    L91:
        f();     // Catch: Throwable -> L144
        goto L92
    L94:
        Thread r43 = r39;
        ?? r44 = r40;
        monitor-enter(this);
        this.f -= r38;     // Catch: Throwable -> L100
        this.e -= r38;     // Catch: Throwable -> L100
        monitor-exit(this);     // Catch: Throwable -> L100
        return b(r44, r43);
    L100:
        th = move-exception;
        throw th;
    L148:
        c r45 = this.d;     // Catch: Throwable -> L82
        if (r45 == null) goto L84;
        if (r45.a(r36) == false) goto L84;
        this.d.a(r34, r23, r24, r14, r16, r9, r21);     // Catch: Throwable -> L80
        String r46 = "[uncaughtException] mLaunchCrashDisposer " + r24.toString();     // Catch: Throwable -> L80
        r32 = r36;
        r15 = r35;
        r17 = r34;
    L65:
        q.a(r46);     // Catch: Throwable -> L80
        r39 = r1;
        r38 = r33;
        r40 = r32;
        r41 = r15;
        r42 = r17;
    L82:
        th = th;
        Throwable r47 = r36;
        boolean r48 = r35;
        long r49 = r34;
    L69:
        r28 = r1;
        r29 = r37;
        r26 = r48;
        r25 = r49;
        r27 = r47;
        goto L152
    L169:
        c r50 = this.c;     // Catch: Throwable -> L67
        if (r50 == null) goto L70;
        if (r12 == false) goto L70;
        if (r50.a(r24) == false) goto L70;
        r17 = r10;
        r15 = r12;
        r33 = 1;
        r32 = r24;
        this.c.a(r10, r23, r24, r14, r16, r9, r21);     // Catch: Throwable -> L80
        r46 = "[uncaughtException] mLaunchCrashDisposer " + r24.toString();     // Catch: Throwable -> L80
    L67:
        th = th;
        r49 = r10;
        r48 = r12;
        r37 = true;
        r47 = r24;
    L80:
        th = th;
        r28 = r1;
        r27 = r32;
        r29 = r33;
        r26 = r15;
        r25 = r17;
        goto L152
    L54:
        r30 = CrashType.JAVA;     // Catch: Throwable -> L103
    L40:
        if (r12 == false) goto L42;
        CrashType r51 = CrashType.LAUNCH;     // Catch: Throwable -> L105
    L43:
        r14 = i.a(r10, r51, r0, true);     // Catch: Throwable -> L105
        File r52 = new File(o.a(i.g()), r14);     // Catch: Throwable -> L105
        r6.renameTo(r52);     // Catch: Throwable -> L105
        r16 = new File(r52, "logEventStack");     // Catch: Throwable -> L105
        goto L44
    L42:
        r51 = CrashType.JAVA;     // Catch: Throwable -> L105
        goto L43
    L35:
        r13 = false;
    L105:
        th = th;
        r25 = r10;
        r26 = r12;
        r27 = r24;
        r28 = r1;
        r29 = 1;
        r20 = false;
    L31:
        r21 = true;
        goto L146
    L23:
        r3 = CrashType.JAVA;     // Catch: Throwable -> L107
    L107:
        th = th;
        r25 = r10;
        r26 = r12;
        r27 = r24;
        r28 = r1;
        r29 = 1;
        r20 = false;
        r21 = false;
    L119:
        return null;
    L154:
        if (v.d(r24) == false) goto L17;
        r2 = true;
    L20:
        r19 = false;
    L19:
        r0 = false;
        goto L20
    L5:
        if (r.a(65536) == true) goto L7;
        return null;
    }

    private void a(Thread r9, Throwable r10, boolean r11, long r12) {
        List<IOOMCallback> r0 = com.apm.insight.runtime.o.a().a();
        if (r11 == false) goto L5;
        CrashType r13 = CrashType.LAUNCH;
    L6:
        Iterator<IOOMCallback> r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L17;
        IOOMCallback r2 = r1.next();
        if ((r2 instanceof com.apm.insight.b) == true) goto L12;
        r2.onCrash(r13, r10, r9, r12);     // Catch: Throwable -> L15
        goto L8
    L12:
        CrashType r3 = r13;
        ((com.apm.insight.b) r2).a(r3, r10, r9, r12, this.k);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        q.b(th);
        goto L8
    L17:
        return;
    L5:
        r13 = CrashType.JAVA;
        goto L6
    }

    public static void a(final Throwable r2) {
        if (r2 != null) goto L7;
        return;
    L7:
        p.b().a(new AnonymousClass2(r2));     // Catch: Throwable -> L6
        return;
    }

    public static boolean a(long r0) {
        return e.a(r0);
    }

    private static Throwable b(Throwable r2, Thread r3) {
        int r0 = 0;
    L4:
        if (r0 >= l.size()) goto L12;
        l.get(r0).b(r2, r3);     // Catch: Throwable -> L8
        r0 = r0 + 1;
    L8:
        th = move-exception;
        return th;
    L12:
        if (Looper.getMainLooper() == Looper.myLooper()) goto L21;
        return null;
    L21:
        Looper.loop();     // Catch: Throwable -> L15
        return null;
    L15:
        th = move-exception;
        return th;
    }

    public static boolean b() {
        return i;
    }

    private boolean b(Thread r3, Throwable r4) {
        ICrashFilter r0 = i.b().b();
        if (r0 == null) goto L12;
        if (r0.onJavaCrashFilter(r4, r3) == true) goto L13;
        return false;
    L13:
        return true;
    L14:
        return true;
    L12:
        return true;
    }

    public static void c(final String r2) {
        if (r2 != null) goto L7;
        return;
    L7:
        p.b().a(new AnonymousClass3(r2));     // Catch: Throwable -> L6
        return;
    }

    private void c(Thread r2, Throwable r3) {
        Thread.UncaughtExceptionHandler r0 = this.b;
        if (r0 == null) goto L10;
        if (r0 != this) goto L6;
        return;
    L6:
        if (r.a(512) == false) goto L8;
        return;
    L8:
        this.b.uncaughtException(r2, r3);
        return;
    }

    public static boolean c() {
        Boolean r0 = j.get();
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.booleanValue() == false) goto L7;
        return true;
    }

    private void d() {
        Thread.UncaughtExceptionHandler r0 = Thread.getDefaultUncaughtExceptionHandler();
        if (r0 == this) goto L6;
        this.b = r0;
        Thread.setDefaultUncaughtExceptionHandler(this);
        return;
    }

    private void e() {
        monitor-enter(this);
        this.f--;     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        long r4 = SystemClock.uptimeMillis();
    L7:
        if (this.f == 0) goto L11;
        if ((SystemClock.uptimeMillis() - r4) >= 10000) goto L19;
        SystemClock.sleep(50);
        goto L7
    L19:
        return;
    L11:
        return;
    L12:
        th = move-exception;
        throw th;
    }

    private void f() {
        File r0 = o.a(i.g());
        File r1 = o.a();
        if (com.apm.insight.l.i.b(r0) == true) goto L5;
    L7:
        long r4 = SystemClock.uptimeMillis();
    L9:
        if (com.apm.insight.k.i.a() == true) goto L15;
        if ((SystemClock.uptimeMillis() - r4) >= 10000) goto L23;
        SystemClock.sleep(500);     // Catch: Throwable -> L14
        goto L9
    L23:
        return;
    L15:
        return;
    L5:
        if (com.apm.insight.l.i.b(r1) == false) goto L7;
    }

    private boolean g() {
        if (com.apm.insight.runtime.a.a(new String[]{"exception_modules", "oom_callback"}) == 1) goto L7;
        return false;
    L7:
        return true;
    }

    public void a(c r1) {
        this.c = r1;
    }

    public void a(String r3) {
        this.g.put(r3, new Object());
    }

    public void a(Thread r8, Throwable r9, boolean r10, com.apm.insight.entity.a r11) {
        if (r10 == false) goto L4;
        List<ICrashCallback> r12 = com.apm.insight.runtime.o.a().b();
        CrashType r0 = CrashType.LAUNCH;
    L5:
        Iterator<ICrashCallback> r13 = r12.iterator();
    L7:
        if (r13.hasNext() == false) goto L17;
        ICrashCallback r1 = r13.next();
        long r2 = SystemClock.uptimeMillis();
        if ((r1 instanceof com.apm.insight.b) == false) goto L12;
        ((com.apm.insight.b) r1).a(r0, v.a(r9), r8, this.k);     // Catch: Throwable -> L15
    L13:
        r11.b("callback_cost_" + r1.getClass().getName(), String.valueOf(SystemClock.uptimeMillis() - r2));     // Catch: Throwable -> L15
        goto L7
    L12:
        r1.onCrash(r0, v.a(r9), r8);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        q.b(th);
        r11.b("callback_err_" + r1.getClass().getName(), String.valueOf(SystemClock.uptimeMillis() - r2));
        goto L7
    L17:
        return;
    L4:
        r12 = com.apm.insight.runtime.o.a().c();
        r0 = CrashType.JAVA;
        goto L5
    }

    public void b(c r1) {
        this.d = r1;
    }

    public boolean b(String r2) {
        return this.g.containsKey(r2);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread r1, Throwable r2) {
    L2:
        r2 = a(r1, r2);
        if (r2 != null) goto L2;
    }
}
