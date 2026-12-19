package com.facebook.soloader;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;
import javax.annotation.concurrent.ThreadSafe;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes2.dex */
@ThreadSafe
public class SoLoader {
    static final boolean a = false;

    @Nullable
    static o b;
    private static final ReentrantReadWriteLock c = null;

    @GuardedBy
    @Nullable
    private static volatile p[] d;

    @GuardedBy
    private static final AtomicInteger e = null;

    @GuardedBy
    @Nullable
    private static t[] f;

    @GuardedBy
    @Nullable
    private static c g;

    @GuardedBy
    private static final HashSet<String> h = null;

    @GuardedBy
    private static final Map<String, Object> i = null;
    private static final Set<String> j = null;

    @Nullable
    private static s k;
    private static boolean l;
    private static final String[] m = null;

    @GuardedBy
    private static int n;
    private static int o;

    public static final class WrongAbiError extends UnsatisfiedLinkError {
        WrongAbiError(Throwable r3, String r4) {
            super("APK was built for a different platform. Supported ABIs: " + Arrays.toString(q.k()) + " error: " + r4);
            initCause(r3);
        }
    }

    class a implements o {
        final /* synthetic */ boolean a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ Runtime d;
        final /* synthetic */ Method e;

        a(boolean r1, String r2, String r3, Runtime r4, Method r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
        }

        private String c(String r7) {
            File r0 = new File(r7);     // Catch: NoSuchAlgorithmException -> L17 SecurityException -> L19 Throwable -> L21
            MessageDigest r8 = MessageDigest.getInstance("MD5");     // Catch: NoSuchAlgorithmException -> L17 SecurityException -> L19 Throwable -> L21
            FileInputStream r1 = new FileInputStream(r0);     // Catch: NoSuchAlgorithmException -> L17 SecurityException -> L19 Throwable -> L21
            byte[] r2 = new byte[4096];     // Catch: Throwable -> L11
        L5:
            int r3 = r1.read(r2);     // Catch: Throwable -> L11
            if (r3 <= 0) goto L8;
            r8.update(r2, 0, r3);     // Catch: Throwable -> L11
            goto L5
        L8:
            String r9 = String.format("%32x", new Object[]{new BigInteger(1, r8.digest())});     // Catch: Throwable -> L11
            r1.close();     // Catch: NoSuchAlgorithmException -> L17 SecurityException -> L19 Throwable -> L21
            return r9;
        L11:
            th = move-exception;
            r1.close();     // Catch: Throwable -> L14
        L16:
            throw th;     // Catch: NoSuchAlgorithmException -> L17 SecurityException -> L19 Throwable -> L21
        L14:
            th = move-exception;
            th.addSuppressed(th);     // Catch: NoSuchAlgorithmException -> L17 SecurityException -> L19 Throwable -> L21
        L21:
            e = move-exception;
            return e.toString();
        }

        @Override // com.facebook.soloader.o
        public void a(String r1, f r2, int r3) {
            throw new UnsupportedOperationException();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v2 */
        @Override // com.facebook.soloader.o
        public void b(String r9, int r10) {
            if (this.a == false) goto L47;
            String r1 = 1;
            if ((r10 & 4) != 4) goto L7;
            boolean r11 = true;
        L8:
            if (r11 == false) goto L10;
            String r12 = this.b;
        L52:
            Runtime r3 = this.d;     // Catch: Throwable -> L33 InvocationTargetException -> L35 IllegalArgumentException -> L37 IllegalAccessException -> L39
            monitor-enter(r3);     // Catch: Throwable -> L33 InvocationTargetException -> L35 IllegalArgumentException -> L37 IllegalAccessException -> L39
            String r2 = (String) this.e.invoke(this.d, new Object[]{r9, SoLoader.class.getClassLoader(), r12});     // Catch: Throwable -> L21
            if (r2 != null) goto L20;
            monitor-exit(r3);     // Catch: Throwable -> L31
            if (r2 == null) goto L56;
            Log.e("SoLoader", "Error when loading lib: " + r2 + " lib hash: " + c(r9) + " search path is " + r12);
            return;
        L56:
            return;
        L20:
            throw new UnsatisfiedLinkError(r2);     // Catch: Throwable -> L31
        L21:
            th = move-exception;
            th = th;
        L23:
            monitor-exit(r3);     // Catch: Throwable -> L31
            throw th;     // Catch: InvocationTargetException -> L25 IllegalArgumentException -> L27 IllegalAccessException -> L29 Throwable -> L43
        L29:
            Throwable e = e;
        L42:
            throw new RuntimeException("Error: Cannot load " + r9, e);     // Catch: Throwable -> L43
        L27:
            e = e;
        L25:
            e = e;
            goto L42
        L31:
            th = th;
        L43:
            Throwable th = th;
        L44:
            if (r1 == 0) goto L46;
            Log.e("SoLoader", "Error when loading lib: " + r1 + " lib hash: " + c(r9) + " search path is " + r12);
        L46:
            throw th;
        L39:
            e = e;
        L40:
            e = e;
        L37:
            e = e;
        L35:
            e = e;
        L33:
            th = move-exception;
            r1 = 0;
            th = th;
            goto L44
        L10:
            r12 = this.c;
            goto L52
        L7:
            r11 = false;
            goto L8
        L47:
            System.load(r9);
        }
    }

    static {
        c = new ReentrantReadWriteLock();
        d = null;
        e = new AtomicInteger(0);
        h = new HashSet();
        i = new HashMap();
        j = Collections.newSetFromMap(new ConcurrentHashMap());
        k = null;
        l = true;
        m = new String[]{System.mapLibraryName("breakpad")};
        o = 0;
        a = true;
    }

    public SoLoader() {
    }

    private static void a(Context r5, ArrayList<p> r6, int r7) throws IOException {
        if ((n & 8) == 0) goto L10;
        f = null;
        File r8 = t.r(r5, "lib-main");
        q.c(r8);     // Catch: IOException -> L7
        return;
    L7:
        e = move-exception;
        Log.w("SoLoader", "Failed to delete " + r8.getCanonicalPath(), e);
        return;
    L10:
        File r0 = new File(r5.getApplicationInfo().sourceDir);
        ArrayList r3 = new ArrayList();
        r3.add(new b(r5, r0, "lib-main", r7));
        Log.isLoggable("SoLoader", 3);
        d(r5, r7, r3);
        f = (t[]) r3.toArray(new t[r3.size()]);
        r6.addAll(0, r3);
    }

    private static void b(ArrayList<p> r4, String[] r5) {
        if (q.l() == false) goto L5;
        String r0 = "/system/lib64:/vendor/lib64";
    L6:
        String r1 = System.getenv("LD_LIBRARY_PATH");
        if (r1 != null) goto L9;
    L11:
        Iterator r2 = new HashSet(Arrays.asList(r0.split(":"))).iterator();
    L13:
        if (r2.hasNext() == false) goto L15;
        String r3 = (String) r2.next();
        Log.isLoggable("SoLoader", 3);
        r4.add(new e(new File(r3), 2, r5));
        goto L13
    L15:
        return;
    L9:
        if (r1.equals("") == true) goto L11;
        r0 = r0 + ":" + r1;
        goto L11
    L5:
        r0 = "/system/lib:/vendor/lib";
        goto L6
    }

    private static void c(Context r1, ArrayList<p> r2, int r3) {
        g = new c(r1, r3);
        Log.isLoggable("SoLoader", 3);
        r2.add(0, g);
    }

    private static void d(Context r10, int r11, ArrayList<t> r12) {
        if (r10.getApplicationInfo().splitSourceDirs == null) goto L7;
        Log.isLoggable("SoLoader", 3);
        String[] r2 = r10.getApplicationInfo().splitSourceDirs;
        int r3 = r2.length;
        int r4 = 0;
        int r5 = 0;
    L5:
        if (r4 >= r3) goto L9;
        File r8 = new File(r2[r4]);
        StringBuilder r6 = new StringBuilder();
        r6.append("lib-");
        int r9 = r5 + 1;
        r6.append(r5);
        b r7 = new b(r10, r8, r6.toString(), r11);
        Log.isLoggable("SoLoader", 3);
        r12.add(r7);
        r4 = r4 + 1;
        r5 = r9;
        goto L5
    L9:
        return;
    }

    private static void e(Context r9, ArrayList<p> r10) {
        if (r9.getApplicationInfo().splitSourceDirs == null) goto L10;
        String[] r0 = r9.getApplicationInfo().splitSourceDirs;
        int r4 = r0.length;
        int r5 = 0;
    L5:
        if (r5 >= r4) goto L10;
        d r7 = new d(new File(r0[r5]));
        Log.isLoggable("SoLoader", 3);
        if (r7.g() == false) goto L9;
        r10.add(0, r7);
    L9:
        r5 = r5 + 1;
    L10:
        d r1 = new d(r9);
        Log.isLoggable("SoLoader", 3);
        if (r1.g() == false) goto L17;
        r10.add(0, r1);
        return;
    }

    private static void f() {
        if (q() == false) goto L6;
        return;
    L6:
        throw new IllegalStateException("SoLoader.init() not yet called");
    }

    private static void g(String r12, int r13, @Nullable StrictMode.ThreadPolicy r14) throws UnsatisfiedLinkError {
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
            Method dump skipped, instruction units count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.SoLoader.g(java.lang.String, int, android.os.StrictMode$ThreadPolicy):void");
    }

    private static int h(Context r2, int r3) {
        int r0 = o;
        if (r0 == 0) goto L5;
        return r0;
    L5:
        int r1 = 1;
        if ((r3 & 32) != 0) goto L17;
        if (r2 == null) goto L17;
        int r4 = r2.getApplicationInfo().flags;
        if ((r4 & 1) != 0) goto L13;
    L16:
        Log.isLoggable("SoLoader", 3);
        goto L17
    L13:
        if ((r4 & TJ.FLAG_FORCESSE3) == 0) goto L15;
        r1 = 3;
        goto L16
    L15:
        r1 = 2;
    L17:
        return r1;
    }

    private static int i() {
        int r0 = o;
        if (r0 != 1) goto L5;
        return 0;
    L5:
        if (r0 != 2) goto L7;
    L11:
        return 1;
    L7:
        if (r0 == 3) goto L11;
        throw new RuntimeException("Unsupported app type, we should not reach here");
    }

    @Nullable
    private static Method j() {
        int r1 = Build.VERSION.SDK_INT;
        if (r1 >= 23) goto L5;
    L13:
        return null;
    L5:
        if (r1 > 27) goto L13;
        Method r0 = Runtime.class.getDeclaredMethod("nativeLoad", new Class[]{String.class, ClassLoader.class, String.class});     // Catch: SecurityException -> L9 Throwable -> L11
        r0.setAccessible(true);     // Catch: SecurityException -> L9 Throwable -> L11
        return r0;
    L11:
        e = move-exception;
        Log.w("SoLoader", "Cannot get nativeLoad method", e);
        goto L13
    }

    public static void k(Context r3, int r4, @Nullable o r5, String[] r6) throws IOException {
        if (q() == false) goto L5;
        return;
    L5:
        StrictMode.ThreadPolicy r0 = StrictMode.allowThreadDiskWrites();
        boolean r1 = n(r3);     // Catch: Throwable -> L19
        l = r1;     // Catch: Throwable -> L19
        if (r1 == false) goto L15;
        int r2 = h(r3, r4);     // Catch: Throwable -> L19
        o = r2;     // Catch: Throwable -> L19
        if ((r4 & TJ.FLAG_FORCESSE3) == 0) goto L11;
    L13:
        o(r5);     // Catch: Throwable -> L19
        p(r3, r4, r6);     // Catch: Throwable -> L19
        com.facebook.soloader.nativeloader.b r7 = new n();     // Catch: Throwable -> L19
    L14:
        com.facebook.soloader.nativeloader.a.b(r7);     // Catch: Throwable -> L19
        StrictMode.setThreadPolicy(r0);
        return;
    L11:
        if (q.m(r3, r2) == false) goto L13;
        r4 = r4 | 72;     // Catch: Throwable -> L19
        goto L13
    L15:
        m();     // Catch: Throwable -> L19
        r7 = new com.facebook.soloader.nativeloader.c();     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        StrictMode.setThreadPolicy(r0);
        throw th;
    }

    public static void l(Context r2, boolean r3) {
        if (r3 == false) goto L4;
        int r4 = 1;
    L11:
        k(r2, r4, null, m);     // Catch: IOException -> L8
        return;
    L8:
        e = move-exception;
        throw new RuntimeException(e);
    L4:
        r4 = 0;
        goto L11
    }

    private static void m() {
        if (d == null) goto L5;
        return;
    L5:
        ReentrantReadWriteLock r0 = c;
        r0.writeLock().lock();
    L14:
        th = move-exception;
        c.writeLock().unlock();
        throw th;
    L7:
        if (d == null) goto L11;
        r0.writeLock().unlock();
        return;
    L11:
        d = new p[0];     // Catch: Throwable -> L14
        r0.writeLock().unlock();
    }

    private static boolean n(Context r5) {
        if (Build.VERSION.SDK_INT >= 23) goto L5;
        return true;
    L5:
        Bundle r0 = null;
        String r2 = r5.getPackageName();     // Catch: Exception -> L11
        r0 = r5.getPackageManager().getApplicationInfo(r2, TJ.FLAG_FORCESSE3).metaData;     // Catch: Exception -> L9
    L14:
        if (r0 != null) goto L16;
        return true;
    L16:
        if (r0.getBoolean("com.facebook.soloader.enabled", true) == true) goto L25;
        return false;
    L25:
        return true;
    L9:
        e = e;
    L13:
        Log.w("SoLoader", "Unexpected issue with package manager (" + r2 + ")", e);
    L11:
        e = e;
        r2 = null;
        goto L13
    }

    private static synchronized void o(@Nullable o r7) {
        monitor-enter(SoLoader.class);
        if (r7 == null) goto L27;
    L11:
        if (r7 == null) goto L15;
        b = r7;     // Catch: Throwable -> L9
        monitor-exit(SoLoader.class);
        return;
    L15:
        Runtime r5 = Runtime.getRuntime();     // Catch: Throwable -> L9
        Method r6 = j();     // Catch: Throwable -> L9
        if (r6 == null) goto L18;
        boolean r2 = true;
    L19:
        if (r2 == false) goto L21;
        String r8 = q.a.a();     // Catch: Throwable -> L9
    L22:
        String r3 = r8;
        b = new a(r2, r3, x(r3), r5, r6);     // Catch: Throwable -> L9
        monitor-exit(SoLoader.class);
        return;
    L21:
        r8 = null;
        goto L22
    L18:
        r2 = false;
        goto L19
    L27:
    L9:
        th = move-exception;
        throw th;
    L6:
        if (b == null) goto L11;
        monitor-exit(SoLoader.class);
    }

    private static void p(Context r5, int r6, String[] r7) throws IOException {
        if (d == null) goto L5;
        return;
    L5:
        ReentrantReadWriteLock r0 = c;
        r0.writeLock().lock();
    L33:
        th = move-exception;
        c.writeLock().unlock();
        throw th;
    L7:
        if (d == null) goto L10;
        r0.writeLock().unlock();
        return;
    L10:
        n = r6;     // Catch: Throwable -> L33
        ArrayList r1 = new ArrayList();     // Catch: Throwable -> L33
        b(r1, r7);     // Catch: Throwable -> L33
        if (r5 != null) goto L14;
    L20:
        p[] r8 = (p[]) r1.toArray(new p[r1.size()]);     // Catch: Throwable -> L33
        int r9 = y();     // Catch: Throwable -> L33
        int r2 = r8.length;     // Catch: Throwable -> L33
    L21:
        int r3 = r2 - 1;     // Catch: Throwable -> L33
        if (r2 <= 0) goto L30;
        Log.isLoggable("SoLoader", 3);     // Catch: Throwable -> L33
        boolean r4 = a;     // Catch: Throwable -> L33
        if (r4 == false) goto L26;
        com.facebook.soloader.a.a("SoLoader", "_", r8[r3].getClass().getSimpleName());     // Catch: Throwable -> L33
    L26:
        r8[r3].b(r9);     // Catch: Throwable -> L33
        if (r4 == false) goto L29;
        com.facebook.soloader.a.b();     // Catch: Throwable -> L33
    L29:
        r2 = r3;
        goto L21
    L30:
        d = r8;     // Catch: Throwable -> L33
        e.getAndIncrement();     // Catch: Throwable -> L33
        Log.isLoggable("SoLoader", 3);     // Catch: Throwable -> L33
        c.writeLock().unlock();
        return;
    L14:
        if ((r6 & 1) == 0) goto L17;
        c(r5, r1, i());     // Catch: Throwable -> L33
        f = null;     // Catch: Throwable -> L33
        Log.isLoggable("SoLoader", 3);     // Catch: Throwable -> L33
        r1.add(0, new i(r5, "lib-main"));     // Catch: Throwable -> L33
        goto L20
    L17:
        if ((r6 & 64) == 0) goto L19;
        e(r5, r1);     // Catch: Throwable -> L33
    L19:
        c(r5, r1, i());     // Catch: Throwable -> L33
        a(r5, r1, 1);     // Catch: Throwable -> L33
        goto L20
    }

    public static boolean q() {
        boolean r1 = true;
        if (d == null) goto L5;
        return true;
    L5:
        ReentrantReadWriteLock r0 = c;
        r0.readLock().lock();
        if (d != null) goto L10;
        r1 = false;
    L10:
        r0.readLock().unlock();
        return r1;
    L12:
        th = move-exception;
        c.readLock().unlock();
        throw th;
    }

    public static boolean r(String r1) {
        if (l == false) goto L6;
        return s(r1, 0);
    L6:
        return com.facebook.soloader.nativeloader.a.d(r1);
    }

    public static boolean s(String r3, int r4) throws UnsatisfiedLinkError {
        Boolean r0 = w(r3);
        if (r0 == null) goto L7;
        return r0.booleanValue();
    L7:
        if (l == false) goto L9;
        int r1 = o;
        if (r1 != 2) goto L13;
    L14:
        s r2 = k;
        if (r2 == null) goto L18;
        r2.loadLibrary(r3);
        return true;
    L18:
        String r5 = l.b(r3);
        if (r5 == null) goto L21;
        String r6 = r5;
    L23:
        return u(System.mapLibraryName(r6), r3, r5, r4, null);
    L21:
        r6 = r3;
        goto L23
    L13:
        if (r1 != 3) goto L18;
    L9:
        return com.facebook.soloader.nativeloader.a.d(r3);
    }

    static void t(String r1, int r2, StrictMode.ThreadPolicy r3) {
        v(r1, null, null, r2, r3);
    }

    private static boolean u(String r7, @Nullable String r8, @Nullable String r9, int r10, @Nullable StrictMode.ThreadPolicy r11) {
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
            r0 = 0
            r1 = 0
        L2:
            boolean r1 = v(r7, r8, r9, r10, r11)     // Catch: java.lang.UnsatisfiedLinkError -> L8
            r4 = 0
            goto L58
        L8:
            r2 = move-exception
            java.util.concurrent.atomic.AtomicInteger r3 = com.facebook.soloader.SoLoader.e
            int r3 = r3.get()
            java.util.concurrent.locks.ReentrantReadWriteLock r4 = com.facebook.soloader.SoLoader.c
            java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock r4 = r4.writeLock()
            r4.lock()
            com.facebook.soloader.c r4 = com.facebook.soloader.SoLoader.g     // Catch: java.lang.Throwable -> L5c java.io.IOException -> L5e
            if (r4 == 0) goto L46
            com.facebook.soloader.c r4 = com.facebook.soloader.SoLoader.g     // Catch: java.lang.Throwable -> L5c java.io.IOException -> L5e
            boolean r4 = r4.c()     // Catch: java.lang.Throwable -> L5c java.io.IOException -> L5e
            if (r4 == 0) goto L46
            java.lang.String r4 = "SoLoader"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5c java.io.IOException -> L5e
            r5.<init>()     // Catch: java.lang.Throwable -> L5c java.io.IOException -> L5e
            java.lang.String r6 = "sApplicationSoSource updated during load: "
            r5.append(r6)     // Catch: java.lang.Throwable -> L5c java.io.IOException -> L5e
            r5.append(r7)     // Catch: java.lang.Throwable -> L5c java.io.IOException -> L5e
            java.lang.String r6 = ", attempting load again."
            r5.append(r6)     // Catch: java.lang.Throwable -> L5c java.io.IOException -> L5e
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L5c java.io.IOException -> L5e
            android.util.Log.w(r4, r5)     // Catch: java.lang.Throwable -> L5c java.io.IOException -> L5e
            java.util.concurrent.atomic.AtomicInteger r4 = com.facebook.soloader.SoLoader.e     // Catch: java.lang.Throwable -> L5c java.io.IOException -> L5e
            r4.getAndIncrement()     // Catch: java.lang.Throwable -> L5c java.io.IOException -> L5e
            r4 = 1
            goto L47
        L46:
            r4 = 0
        L47:
            java.util.concurrent.locks.ReentrantReadWriteLock r5 = com.facebook.soloader.SoLoader.c
            java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock r5 = r5.writeLock()
            r5.unlock()
            java.util.concurrent.atomic.AtomicInteger r5 = com.facebook.soloader.SoLoader.e
            int r5 = r5.get()
            if (r5 == r3) goto L5b
        L58:
            if (r4 != 0) goto L2
            return r1
        L5b:
            throw r2
        L5c:
            r7 = move-exception
            goto L65
        L5e:
            r7 = move-exception
            java.lang.RuntimeException r8 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L5c
            r8.<init>(r7)     // Catch: java.lang.Throwable -> L5c
            throw r8     // Catch: java.lang.Throwable -> L5c
        L65:
            java.util.concurrent.locks.ReentrantReadWriteLock r8 = com.facebook.soloader.SoLoader.c
            java.util.concurrent.locks.ReentrantReadWriteLock$WriteLock r8 = r8.writeLock()
            r8.unlock()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.soloader.SoLoader.u(java.lang.String, java.lang.String, java.lang.String, int, android.os.StrictMode$ThreadPolicy):boolean");
    }

    private static boolean v(String r9, @Nullable String r10, @Nullable String r11, int r12, @Nullable StrictMode.ThreadPolicy r13) {
        boolean r2 = false;
        if (TextUtils.isEmpty(r10) == false) goto L5;
    L7:
        monitor-enter(SoLoader.class);
        HashSet<String> r1 = h;     // Catch: Throwable -> L89
        if (r1.contains(r9) == false) goto L14;
        if (r11 != null) goto L13;
        monitor-exit(SoLoader.class);     // Catch: Throwable -> L89
        return false;
    L13:
        boolean r3 = true;
    L15:
        Map<String, Object> r5 = i;     // Catch: Throwable -> L89
        if (r5.containsKey(r9) == false) goto L18;
        Object r6 = r5.get(r9);     // Catch: Throwable -> L89
    L19:
        monitor-exit(SoLoader.class);     // Catch: Throwable -> L89
        ReentrantReadWriteLock r7 = c;
        r7.readLock().lock();
        monitor-enter(r6);     // Catch: Throwable -> L86
        if (r3 == true) goto L56;
        monitor-enter(SoLoader.class);     // Catch: Throwable -> L83
    L52:
        th = move-exception;
        throw th;     // Catch: Throwable -> L83
    L26:
        if (r1.contains(r9) == false) goto L33;
        if (r11 != null) goto L32;
        monitor-exit(SoLoader.class);     // Catch: Throwable -> L52
        monitor-exit(r6);     // Catch: Throwable -> L83
        r7.readLock().unlock();
        return false;
    L32:
        r3 = true;
    L33:
        monitor-exit(SoLoader.class);     // Catch: Throwable -> L52
        if (r3 == true) goto L56;
        Log.isLoggable("SoLoader", 3);     // Catch: UnsatisfiedLinkError -> L44 Throwable -> L83
        g(r9, r12, r13);     // Catch: UnsatisfiedLinkError -> L44 Throwable -> L83
        Log.isLoggable("SoLoader", 3);     // Catch: Throwable -> L83
        monitor-enter(SoLoader.class);     // Catch: Throwable -> L83
        r1.add(r9);     // Catch: Throwable -> L41
        monitor-exit(SoLoader.class);     // Catch: Throwable -> L41
    L41:
        th = move-exception;
        throw th;     // Catch: Throwable -> L83
    L44:
        e = move-exception;
        String r14 = e.getMessage();     // Catch: Throwable -> L83
        if (r14 != null) goto L48;
    L51:
        throw e;     // Catch: Throwable -> L83
    L48:
        if (r14.contains("unexpected e_machine:") == false) goto L51;
        throw new WrongAbiError(e, r14.substring(r14.lastIndexOf("unexpected e_machine:")));     // Catch: Throwable -> L83
    L83:
        th = move-exception;
        throw th;     // Catch: Throwable -> L86
    L56:
        if ((r12 & 16) == 0) goto L58;
    L80:
        monitor-exit(r6);     // Catch: Throwable -> L83
        r7.readLock().unlock();
        return !r3;
    L58:
        if (TextUtils.isEmpty(r10) == false) goto L60;
    L62:
        if (r11 == null) goto L80;
        if (r2 == true) goto L80;
        boolean r15 = a;     // Catch: Throwable -> L83
        if (r15 == false) goto L100;
        com.facebook.soloader.a.a("MergedSoMapping.invokeJniOnload[", r10, "]");     // Catch: Throwable -> L83
    L100:
        Log.isLoggable("SoLoader", 3);     // Catch: Throwable -> L71 UnsatisfiedLinkError -> L73
        l.a(r10);     // Catch: Throwable -> L71 UnsatisfiedLinkError -> L73
        j.add(r10);     // Catch: Throwable -> L71 UnsatisfiedLinkError -> L73
        if (r15 == false) goto L80;
        com.facebook.soloader.a.b();     // Catch: Throwable -> L83
        goto L80
    L73:
        e = move-exception;
        throw new RuntimeException("Failed to call JNI_OnLoad from '" + r10 + "', which has been merged into '" + r9 + "'.  See comment for details.", e);     // Catch: Throwable -> L71
    L71:
        th = move-exception;
        if (a == false) goto L79;
        com.facebook.soloader.a.b();     // Catch: Throwable -> L83
    L79:
        throw th;     // Catch: Throwable -> L83
    L60:
        if (j.contains(r10) == false) goto L62;
        r2 = true;
    L86:
        th = move-exception;
        c.readLock().unlock();
        throw th;
    L18:
        Object r8 = new Object();     // Catch: Throwable -> L89
        r5.put(r9, r8);     // Catch: Throwable -> L89
        r6 = r8;
        goto L19
    L14:
        r3 = false;
    L89:
        th = move-exception;
        throw th;
    L5:
        if (j.contains(r10) == false) goto L7;
        return false;
    }

    @Nullable
    private static Boolean w(String r4) {
        if (d != null) goto L29;
        ReentrantReadWriteLock r0 = c;
        r0.readLock().lock();
    L26:
        th = move-exception;
        c.readLock().unlock();
        throw th;
    L6:
        if (d == null) goto L8;
    L25:
        r0.readLock().unlock();
        return null;
    L8:
        if ("http://www.android.com/".equals(System.getProperty("java.vendor.url")) == false) goto L11;
        f();     // Catch: Throwable -> L26
        goto L25
    L11:
        monitor-enter(SoLoader.class);     // Catch: Throwable -> L26
        boolean r2 = !h.contains(r4);     // Catch: Throwable -> L22
        if (r2 == false) goto L18;
        s r3 = k;     // Catch: Throwable -> L22
        if (r3 == null) goto L17;
        r3.loadLibrary(r4);     // Catch: Throwable -> L22
        goto L18
    L17:
        System.loadLibrary(r4);     // Catch: Throwable -> L22
    L18:
        Boolean r5 = Boolean.valueOf(r2);     // Catch: Throwable -> L22
        monitor-exit(SoLoader.class);     // Catch: Throwable -> L22
        r0.readLock().unlock();
        return r5;
    L22:
        th = move-exception;
        throw th;     // Catch: Throwable -> L26
    L29:
        return null;
    }

    @Nullable
    public static String x(String r6) {
        if (r6 != null) goto L5;
        return null;
    L5:
        String[] r7 = r6.split(":");
        ArrayList r1 = new ArrayList(r7.length);
        int r2 = r7.length;
        int r3 = 0;
    L6:
        if (r3 >= r2) goto L13;
        String r4 = r7[r3];
        if (r4.contains("!") == true) goto L11;
        r1.add(r4);
    L11:
        r3 = r3 + 1;
        goto L6
    L13:
        return TextUtils.join(":", r1);
    }

    private static int y() {
        ReentrantReadWriteLock r0 = c;
        r0.writeLock().lock();
        int r1 = n;     // Catch: Throwable -> L13
        if ((r1 & 2) == 0) goto L7;
        int r2 = 1;
    L9:
        if ((r1 & 256) == 0) goto L11;
        r2 = r2 | 4;
    L11:
        r0.writeLock().unlock();
        return r2;
    L7:
        r2 = 0;
    L13:
        th = move-exception;
        c.writeLock().unlock();
        throw th;
    }
}
