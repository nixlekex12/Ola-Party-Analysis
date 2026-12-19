package io.objectbox;

import io.objectbox.annotation.apihint.Experimental;
import io.objectbox.annotation.apihint.Internal;
import io.objectbox.converter.PropertyConverter;
import io.objectbox.exception.DbException;
import io.objectbox.exception.DbExceptionListener;
import io.objectbox.exception.DbSchemaException;
import io.objectbox.internal.NativeLibraryLoader;
import io.objectbox.reactive.k;
import java.io.Closeable;
import java.io.File;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes10.dex */
@ThreadSafe
public class BoxStore implements Closeable {
    private static final Set<String> A = null;
    private static volatile Thread B;

    @Nullable
    private static Object y;

    @Nullable
    private static Object z;
    private final File a;
    private final String b;
    private final long c;
    private final Map<Class<?>, String> d;
    private final Map<Class<?>, Integer> f;
    private final Map<Class<?>, EntityInfo<?>> g;
    private final org.greenrobot.essentials.collections.b<Class<?>> h;
    private final int[] i;
    private final Map<Class<?>, a<?>> j;
    private final Set<Transaction> k;
    private final ExecutorService l;
    private final g m;
    final boolean n;
    final boolean o;
    final boolean p;
    final ThreadLocal<Transaction> q;
    private volatile boolean r;
    final Object s;
    volatile int t;
    private int u;
    private final int v;
    private final h<?> w;

    @Nullable
    private io.objectbox.sync.a x;

    static {
        A = new HashSet();
    }

    BoxStore(c r19) {
        this.d = new HashMap();
        this.f = new HashMap();
        this.g = new HashMap();
        this.h = new org.greenrobot.essentials.collections.b();
        this.j = new ConcurrentHashMap();
        this.k = Collections.newSetFromMap(new WeakHashMap());
        this.l = new io.objectbox.internal.d(this);
        this.q = new ThreadLocal();
        this.s = new Object();
        y = r19.g;
        z = r19.h;
        NativeLibraryLoader.ensureLoaded();
        File r2 = r19.b;
        this.a = r2;
        String r3 = u(r2);
        this.b = r3;
        m0(r3);
        long r4 = nativeCreateWithFlatOptions(r19.b(r3), r19.a);     // Catch: RuntimeException -> L41
        this.c = r4;     // Catch: RuntimeException -> L41
        if (r4 == 0) goto L40;
        int r5 = r19.i;     // Catch: RuntimeException -> L41
        int r6 = 0;
        if (r5 != 0) goto L8;
        this.o = false;     // Catch: RuntimeException -> L41
        this.n = false;     // Catch: RuntimeException -> L41
    L17:
        this.p = r19.k;     // Catch: RuntimeException -> L41
        Iterator<EntityInfo<?>> r7 = r19.v.iterator();     // Catch: RuntimeException -> L41
    L19:
        if (r7.hasNext() == false) goto L34;
        EntityInfo<?> r8 = r7.next();     // Catch: RuntimeException -> L41
        this.d.put(r8.getEntityClass(), r8.getDbName());     // Catch: RuntimeException -> L31
        int r9 = nativeRegisterEntityClass(this.c, r8.getDbName(), r8.getEntityClass());     // Catch: RuntimeException -> L31
        this.f.put(r8.getEntityClass(), Integer.valueOf(r9));     // Catch: RuntimeException -> L31
        this.h.c(r9, r8.getEntityClass());     // Catch: RuntimeException -> L31
        this.g.put(r8.getEntityClass(), r8);     // Catch: RuntimeException -> L31
        Property<?>[] r10 = r8.getAllProperties();     // Catch: RuntimeException -> L31
        int r11 = r10.length;     // Catch: RuntimeException -> L31
        int r12 = 0;
    L22:
        if (r12 >= r11) goto L19;
        Property<?> r13 = r10[r12];     // Catch: RuntimeException -> L31
        Class<?> r15 = r13.customType;     // Catch: RuntimeException -> L31
        if (r15 == null) goto L30;
        Class<? extends PropertyConverter> r14 = r13.converterClass;     // Catch: RuntimeException -> L31
        if (r14 == null) goto L29;
        nativeRegisterCustomType(this.c, r9, 0, r13.dbName, r14, r15);     // Catch: RuntimeException -> L31
        goto L30
    L29:
        throw new RuntimeException("No converter class for custom type of " + r13);     // Catch: RuntimeException -> L31
    L30:
        r12 = r12 + 1;
    L31:
        e = move-exception;
        throw new RuntimeException("Could not setup up entity " + r8.getEntityClass(), e);     // Catch: RuntimeException -> L41
    L34:
        int r16 = this.h.e();     // Catch: RuntimeException -> L41
        this.i = new int[r16];     // Catch: RuntimeException -> L41
        long[] r17 = this.h.b();     // Catch: RuntimeException -> L41
    L35:
        if (r6 >= r16) goto L37;
        this.i[r6] = (int) r17[r6];     // Catch: RuntimeException -> L41
        r6 = r6 + 1;     // Catch: RuntimeException -> L41
        goto L35
    L37:
        this.m = new g(this);     // Catch: RuntimeException -> L41
        this.w = r19.u;     // Catch: RuntimeException -> L41
        this.v = Math.max(r19.o, 1);     // Catch: RuntimeException -> L41
        return;
    L8:
        if ((r5 & 1) == 0) goto L10;
        boolean r18 = true;
    L11:
        this.n = r18;     // Catch: RuntimeException -> L41
        if ((r5 & 2) == 0) goto L14;
        boolean r20 = true;
    L15:
        this.o = r20;     // Catch: RuntimeException -> L41
        goto L17
    L14:
        r20 = false;
        goto L15
    L10:
        r18 = false;
        goto L11
    L40:
        throw new DbException("Could not create native store");     // Catch: RuntimeException -> L41
    L41:
        e = move-exception;
        close();
        throw e;
    }

    @Internal
    @Nullable
    public static synchronized Object O() {
        monitor-enter(BoxStore.class);
        Object r1 = z;     // Catch: Throwable -> L7
        monitor-exit(BoxStore.class);
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public static String R() {
        return "3.6.0-2023-05-16";
    }

    public static String V() {
        NativeLibraryLoader.ensureLoaded();
        return nativeGetVersion();
    }

    public static /* synthetic */ void a(String r0) {
        f0(r0);
    }

    static boolean d0(final String r4) {
        Set<String> r0 = A;
        monitor-enter(r0);
    L29:
        th = move-exception;
        throw th;
    L5:
        if (r0.contains(r4) == true) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L29
        return false;
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L29
        Thread r1 = B;
        if (r1 != null) goto L12;
    L16:
        com.yy.base.taskexecutor.hook.f r2 = new com.yy.base.taskexecutor.hook.f(new b(r4), "\u200bio.objectbox.BoxStore", "io.objectbox.BoxStore#isFileOpen");
        r2.setDaemon(true);
        B = r2;
        com.yy.base.taskexecutor.hook.f.h(r2, "\u200bio.objectbox.BoxStore").start();
        r2.join(500);     // Catch: InterruptedException -> L19
    L21:
        Set<String> r3 = A;
        monitor-enter(r3);
        boolean r5 = r3.contains(r4);     // Catch: Throwable -> L26
        monitor-exit(r3);     // Catch: Throwable -> L26
        return r5;
    L26:
        th = move-exception;
        throw th;
    L19:
        e = move-exception;
        e.printStackTrace();
        goto L21
    L12:
        if (r1.isAlive() == false) goto L16;
        return e0(r4, false);
    }

    static boolean e0(String r5, boolean r6) {
        Set<String> r0 = A;
        monitor-enter(r0);
        int r1 = 0;
    L6:
        if (r1 >= 5) goto L21;
        Set<String> r2 = A;     // Catch: Throwable -> L24
        if (r2.contains(r5) == false) goto L21;
        r1 = r1 + 1;     // Catch: Throwable -> L24
        System.gc();     // Catch: Throwable -> L24
        if (r6 == false) goto L13;
        if (r1 <= 1) goto L13;
        System.runFinalization();     // Catch: Throwable -> L24
    L13:
        System.gc();     // Catch: Throwable -> L24
        if (r6 == false) goto L29;
        if (r1 <= 1) goto L29;
        System.runFinalization();     // Catch: Throwable -> L24
    L29:
        r2.wait(100);     // Catch: InterruptedException -> L20 Throwable -> L24
    L24:
        th = move-exception;
        throw th;
    L21:
        boolean r7 = A.contains(r5);     // Catch: Throwable -> L24
        monitor-exit(r0);     // Catch: Throwable -> L24
        return r7;
    }

    private static /* synthetic */ void f0(String r1) {
        e0(r1, true);
        B = null;
    }

    private void h() {
        if (this.r == true) goto L6;
        return;
    L6:
        throw new IllegalStateException("Store is closed");
    }

    private void i() {
    L8:
        e = move-exception;
        e.printStackTrace();
        return;
    L3:
        if (this.l.awaitTermination(1, TimeUnit.SECONDS) == true) goto L14;
        int r0 = Thread.activeCount();     // Catch: InterruptedException -> L8
        System.err.println("Thread pool not terminated in time; printing stack traces...");     // Catch: InterruptedException -> L8
        Thread[] r1 = new Thread[r0 + 2];     // Catch: InterruptedException -> L8
        int r2 = Thread.enumerate(r1);     // Catch: InterruptedException -> L8
        int r3 = 0;
    L5:
        if (r3 >= r2) goto L15;
        System.err.println("Thread: " + r1[r3].getName());     // Catch: InterruptedException -> L8
        Thread.dumpStack();     // Catch: InterruptedException -> L8
        r3 = r3 + 1;
        goto L5
    L15:
        return;
    }

    static void m0(String r4) {
        Set<String> r0 = A;
        monitor-enter(r0);
        d0(r4);     // Catch: Throwable -> L10
        if (r0.add(r4) == false) goto L9;
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L9:
        throw new DbException("Another BoxStore is still open for this directory: " + r4 + ". Hint: for most apps it's recommended to keep a BoxStore for the app's life time.");     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    public static boolean n(File r6) {
        if (r6.exists() == true) goto L7;
        return true;
    L7:
        if (d0(u(r6)) == true) goto L22;
        File[] r0 = r6.listFiles();
        if (r0 != null) goto L11;
        return false;
    L11:
        int r2 = r0.length;
        int r3 = 0;
    L12:
        if (r3 >= r2) goto L20;
        File r4 = r0[r3];
        if (r4.delete() == true) goto L18;
        if (r4.exists() == false) goto L18;
        return false;
    L18:
        r3 = r3 + 1;
        goto L12
    L20:
        return r6.delete();
    L22:
        throw new IllegalStateException("Cannot delete files: store is still open");
    }

    static native long nativeBeginReadTx(long r0);

    static native long nativeBeginTx(long r0);

    static native int nativeCleanStaleReadTransactions(long r0);

    static native long nativeCreateWithFlatOptions(byte[] r0, byte[] r1);

    static native void nativeDelete(long r0);

    static native String nativeDiagnose(long r0);

    static native void nativeDropAllData(long r0);

    static native String nativeGetVersion();

    @Internal
    static native long nativeGloballyActiveEntityTypes();

    private static native boolean nativeHasFeature(int r0);

    static native boolean nativeIsObjectBrowserAvailable();

    static native boolean nativeIsReadOnly(long r0);

    static native void nativeRegisterCustomType(long r0, int r2, int r3, String r4, Class<? extends PropertyConverter> r5, Class<?> r6);

    static native int nativeRegisterEntityClass(long r0, String r2, Class<?> r3);

    static native void nativeSetDbExceptionListener(long r0, @Nullable DbExceptionListener r2);

    static native void nativeSetDebugFlags(long r0, int r2);

    private native String nativeStartObjectBrowser(long r1, @Nullable String r3, int r4);

    private native boolean nativeStopObjectBrowser(long r1);

    static native long nativeSysProcMeminfoKb(String r0);

    static native long nativeSysProcStatusKb(String r0);

    static String u(File r3) {
        if (r3.exists() == false) goto L10;
        if (r3.isDirectory() == false) goto L8;
    L18:
        return r3.getCanonicalPath();
    L13:
        e = move-exception;
        throw new DbException("Could not verify dir", e);
    L8:
        throw new DbException("Is not a directory: " + r3.getAbsolutePath());
    L10:
        if (r3.mkdirs() == true) goto L18;
        throw new DbException("Could not create directory: " + r3.getAbsolutePath());
    }

    @Internal
    @Nullable
    public static synchronized Object v() {
        monitor-enter(BoxStore.class);
        Object r1 = y;     // Catch: Throwable -> L7
        monitor-exit(BoxStore.class);
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Internal
    Class<?> B(int r4) {
        Class<?> r0 = this.h.a(r4);
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new DbSchemaException("No entity registered for type ID " + r4);
    }

    @Internal
    <T> EntityInfo<T> C(Class<T> r2) {
        return (EntityInfo) this.g.get(r2);
    }

    @Internal
    public int K(Class<?> r4) {
        Integer r0 = this.f.get(r4);
        if (r0 == null) goto L7;
        return r0.intValue();
    L7:
        throw new DbSchemaException("No entity registered for " + r4);
    }

    @Nullable
    public io.objectbox.sync.a Q() {
        return this.x;
    }

    @Internal
    long W() {
        return this.c;
    }

    @Internal
    public int a0() {
        return this.v;
    }

    @Internal
    public Transaction b() {
        h();
        int r0 = this.t;
        if (this.n == false) goto L5;
        System.out.println("Begin read TX with commit count " + r0);
    L5:
        long r1 = nativeBeginReadTx(this.c);
        if (r1 == 0) goto L16;
        Transaction r3 = new Transaction(this, r1, r0);
        Set<Transaction> r2 = this.k;
        monitor-enter(r2);
        this.k.add(r3);     // Catch: Throwable -> L12
        monitor-exit(r2);     // Catch: Throwable -> L12
        return r3;
    L12:
        th = move-exception;
        throw th;
    L16:
        throw new DbException("Could not create native read transaction");
    }

    @Internal
    public Future<?> b0(Runnable r2) {
        return this.l.submit(r2);
    }

    @Internal
    public Transaction c() {
        h();
        int r0 = this.t;
        if (this.o == false) goto L5;
        System.out.println("Begin TX with commit count " + r0);
    L5:
        long r1 = nativeBeginTx(this.c);
        if (r1 == 0) goto L16;
        Transaction r3 = new Transaction(this, r1, r0);
        Set<Transaction> r2 = this.k;
        monitor-enter(r2);
        this.k.add(r3);     // Catch: Throwable -> L12
        monitor-exit(r2);     // Catch: Throwable -> L12
        return r3;
    L12:
        th = move-exception;
        throw th;
    L16:
        throw new DbException("Could not create native transaction");
    }

    @Internal
    public boolean c0() {
        return this.p;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        monitor-enter(this);
        boolean r0 = this.r;     // Catch: Throwable -> L36
        if (this.r == false) goto L6;
    L25:
        monitor-exit(this);     // Catch: Throwable -> L36
        if (r0 == true) goto L35;
        Set<String> r1 = A;
        monitor-enter(r1);
        r1.remove(this.b);     // Catch: Throwable -> L32
        r1.notifyAll();     // Catch: Throwable -> L32
        monitor-exit(r1);     // Catch: Throwable -> L32
        return;
    L32:
        th = move-exception;
        throw th;
    L35:
        return;
    L6:
        if (this.u == 0) goto L9;
        i0();     // Catch: Throwable -> L39
    L9:
        this.r = true;     // Catch: Throwable -> L36
        Set<Transaction> r2 = this.k;     // Catch: Throwable -> L36
        monitor-enter(r2);     // Catch: Throwable -> L36
        ArrayList r3 = new ArrayList(this.k);     // Catch: Throwable -> L22
        monitor-exit(r2);     // Catch: Throwable -> L22
        Iterator r4 = r3.iterator();     // Catch: Throwable -> L36
    L15:
        if (r4.hasNext() == false) goto L17;
        ((Transaction) r4.next()).close();     // Catch: Throwable -> L36
        goto L15
    L17:
        long r5 = this.c;     // Catch: Throwable -> L36
        if (r5 == 0) goto L20;
        nativeDelete(r5);     // Catch: Throwable -> L36
    L20:
        this.l.shutdown();     // Catch: Throwable -> L36
        i();     // Catch: Throwable -> L36
        goto L25
    L22:
        th = move-exception;
        throw th;     // Catch: Throwable -> L36
    L36:
        th = move-exception;
        throw th;
    }

    public <T> a<T> d(Class<T> r4) {
        a<T> r0 = (a) this.j.get(r4);
        if (r0 == null) goto L5;
        return r0;
    L5:
        if (this.d.containsKey(r4) == false) goto L17;
        Map<Class<?>, a<?>> r1 = this.j;
        monitor-enter(r1);
        a<?> r2 = this.j.get(r4);     // Catch: Throwable -> L13
        if (r2 != null) goto L11;
        r2 = new a(this, r4);     // Catch: Throwable -> L13
        this.j.put(r4, r2);     // Catch: Throwable -> L13
    L11:
        monitor-exit(r1);     // Catch: Throwable -> L13
        return (a<T>) r2;
    L13:
        th = move-exception;
        throw th;
    L17:
        throw new IllegalArgumentException(r4 + " is not a known entity. Please add it and trigger generation again.");
    }

    public <T> T e(Callable<T> r4) {
        if (this.q.get() != null) goto L30;
        Transaction r0 = b();
        this.q.set(r0);
        T r5 = r4.call();     // Catch: Throwable -> L12 Exception -> L14 RuntimeException -> L17
        this.q.remove();
        Iterator<a<?>> r1 = this.j.values().iterator();
    L8:
        if (r1.hasNext() == false) goto L10;
        r1.next().r(r0);
        goto L8
    L10:
        r0.close();
        return r5;
    L12:
        th = move-exception;
        this.q.remove();
        Iterator<a<?>> r2 = this.j.values().iterator();
    L21:
        if (r2.hasNext() == false) goto L23;
        r2.next().r(r0);
        goto L21
    L23:
        r0.close();
        throw th;
    L17:
        e = move-exception;
        throw e;     // Catch: Throwable -> L12
    L14:
        e = move-exception;
        throw new RuntimeException("Callable threw exception", e);     // Catch: Throwable -> L12
    L30:
        return r4.call();
    L27:
        e = move-exception;
        throw new RuntimeException("Callable threw exception", e);
    }

    protected void finalize() throws Throwable {
        if (this.c <= 0) goto L5;
        close();
    L5:
        super.finalize();
    }

    @Experimental
    public <T> T g(Callable<T> r10, int r11, int r12, boolean r13) {
        int r0 = 1;
        if (r11 == 1) goto L5;
        if (r11 < 1) goto L25;
        long r1 = r12;
        DbException e = null;
    L8:
        if (r0 > r11) goto L23;
        return (T) e(r10);
    L11:
        e = e;
        String r4 = p();
        String r5 = r0 + " of " + r11 + " attempts of calling a read TX failed:";
        if (r13 == false) goto L15;
        System.err.println(r5);
        e.printStackTrace();
        System.err.println(r4);
        System.err.flush();
        System.gc();
        System.runFinalization();
        j();
    L15:
        h<?> r6 = this.w;
        if (r6 == null) goto L28;
        r6.a(null, new DbException(r5 + " \n" + r4, e));
    L28:
        Thread.sleep(r1);     // Catch: InterruptedException -> L20
        r1 = r1 * 2;
        r0 = r0 + 1;
    L20:
        e = move-exception;
        e.printStackTrace();
        throw e;
    L23:
        throw e;
    L25:
        throw new IllegalArgumentException("Illegal value of attempts: " + r11);
    L5:
        return (T) e(r10);
    }

    public void g0(Runnable r3) {
        Transaction r0 = this.q.get();
        if (r0 != null) goto L11;
        Transaction r1 = c();
        this.q.set(r1);
        r3.run();     // Catch: Throwable -> L7
        r1.commit();     // Catch: Throwable -> L7
        this.q.remove();
        r1.close();
        return;
    L7:
        th = move-exception;
        this.q.remove();
        r1.close();
        throw th;
    L11:
        if (r0.isReadOnly() == true) goto L15;
        r3.run();
        return;
    L15:
        throw new IllegalStateException("Cannot start a transaction while a read only transaction is active");
    }

    void h0(@Nullable io.objectbox.sync.a r1) {
        this.x = r1;
    }

    @Experimental
    public synchronized boolean i0() {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.u == 0) goto L9;
        this.u = 0;     // Catch: Throwable -> L10
        h();     // Catch: Throwable -> L10
        boolean r0 = nativeStopObjectBrowser(this.c);     // Catch: Throwable -> L10
        monitor-exit(this);
        return r0;
    L9:
        throw new IllegalStateException("ObjectBrowser has not been started before");     // Catch: Throwable -> L10
    }

    public boolean isClosed() {
        return this.r;
    }

    public int j() {
        h();
        return nativeCleanStaleReadTransactions(this.c);
    }

    public <T> k<Class<T>> j0(Class<T> r3) {
        h();
        return new k(this.m, r3);
    }

    public void k() {
        Iterator<a<?>> r0 = this.j.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().a();
        goto L4
    }

    void k0(Transaction r5, @Nullable int[] r6) {
        Object r0 = this.s;
        monitor-enter(r0);
        this.t++;     // Catch: Throwable -> L19
        if (this.o == false) goto L11;
        PrintStream r1 = System.out;     // Catch: Throwable -> L19
        StringBuilder r2 = new StringBuilder();     // Catch: Throwable -> L19
        r2.append("TX committed. New commit count: ");     // Catch: Throwable -> L19
        r2.append(this.t);     // Catch: Throwable -> L19
        r2.append(", entity types affected: ");     // Catch: Throwable -> L19
        if (r6 == null) goto L9;
        int r3 = r6.length;     // Catch: Throwable -> L19
    L10:
        r2.append(r3);     // Catch: Throwable -> L19
        r1.println(r2.toString());     // Catch: Throwable -> L19
        goto L11
    L9:
        r3 = 0;
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L19
        Iterator<a<?>> r4 = this.j.values().iterator();
    L14:
        if (r4.hasNext() == false) goto L16;
        r4.next().z(r5);
        goto L14
    L16:
        if (r6 == null) goto L25;
        this.m.e(r6);
        return;
    L25:
        return;
    L19:
        th = move-exception;
        throw th;
    }

    @Internal
    public void l0(Transaction r3) {
        Set<Transaction> r0 = this.k;
        monitor-enter(r0);
        this.k.remove(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public boolean m() {
        if (this.r == false) goto L7;
        return n(this.a);
    L7:
        throw new IllegalStateException("Store must be closed");
    }

    native long nativePanicModeRemoveAllObjects(long r1, int r3);

    native long nativeSizeOnDisk(long r1);

    native long nativeValidate(long r1, long r3, boolean r5);

    public String p() {
        h();
        return nativeDiagnose(this.c);
    }

    @Internal
    int[] s() {
        return this.i;
    }

    String w(Class<?> r2) {
        return this.d.get(r2);
    }
}
