package com.duowan.sword.plugin.trace.core;

import android.app.Activity;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import com.duowan.sword.plugin.SwordExecutor;
import com.duowan.sword.plugin.s;
import com.duowan.sword.plugin.t;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class AppMethodBeat {
    private static boolean assertIn;
    private static Runnable checkStartExpiredRunnable;
    public static boolean isDev;
    private static volatile boolean isPauseUpdateTime;
    private static final HashSet<com.duowan.sword.plugin.trace.listeners.a> listeners = null;
    private static com.duowan.sword.plugin.trace.listeners.e looperMonitorListener;
    private static long[] sBuffer;
    private static volatile long sCurrentDiffTime;
    private static volatile long sDiffTime;
    private static Set<String> sFocusActivitySet;
    private static Handler sHandler;
    private static int sIndex;
    private static d sIndexRecordHead;
    private static AppMethodBeat sInstance;
    private static int sLastIndex;
    private static long sMainThreadId;
    public static e sMethodEnterListener;
    private static HandlerThread sTimerUpdateThread;
    private static Runnable sUpdateDiffTimeRunnable;
    private static volatile int status;
    private static final Object statusLock = null;
    private static final Object updateTimeLock = null;

    class a implements com.duowan.sword.plugin.trace.listeners.e {
        a() {
        }

        @Override // com.duowan.sword.plugin.trace.listeners.e
        public void b(String r1, long r2, long r4) {
            AppMethodBeat.l();
        }

        @Override // com.duowan.sword.plugin.trace.listeners.e
        public void c(String r1) {
            AppMethodBeat.k();
        }

        @Override // com.duowan.sword.plugin.trace.listeners.e
        public boolean isValid() {
            if (AppMethodBeat.d() >= 1) goto L7;
            return false;
        L7:
            return true;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
        L18:
        L15:
            e = move-exception;
            s.b("AppMethodBeat", "" + e.toString(), new Object[0]);
            return;
        L3:
            if (AppMethodBeat.a() == true) goto L7;
            if (AppMethodBeat.d() <= (-1)) goto L7;
            AppMethodBeat.g(SystemClock.uptimeMillis() - AppMethodBeat.b());     // Catch: Exception -> L15
            SystemClock.sleep(5);     // Catch: Exception -> L15
        L7:
            Object r0 = AppMethodBeat.f();     // Catch: Exception -> L15
            monitor-enter(r0);     // Catch: Exception -> L15
            AppMethodBeat.f().wait();     // Catch: Throwable -> L12
            monitor-exit(r0);     // Catch: Throwable -> L12
        L12:
            th = move-exception;
            throw th;     // Catch: Exception -> L15
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Object r0 = AppMethodBeat.e();
            monitor-enter(r0);
            s.f("AppMethodBeat", String.format("[startExpired] timestamp:%s status:%s", new Object[]{Long.valueOf(System.currentTimeMillis()), Integer.valueOf(AppMethodBeat.d())}), new Object[0]);     // Catch: Throwable -> L11
            if (AppMethodBeat.d() != Integer.MAX_VALUE) goto L7;
        L8:
            AppMethodBeat.j(-2);     // Catch: Throwable -> L11
        L9:
            monitor-exit(r0);     // Catch: Throwable -> L11
            return;
        L7:
            if (AppMethodBeat.d() != 1) goto L9;
        L11:
            th = move-exception;
            throw th;
        }
    }

    public static final class d {
        public int a;
        private d b;
        public boolean c;
        public String d;

        public d(int r2) {
            this.c = true;
            this.a = r2;
        }

        static /* bridge */ /* synthetic */ d a(d r0) {
            return r0.b;
        }

        static /* bridge */ /* synthetic */ void b(d r0, d r1) {
            r0.b = r1;
        }

        public void c() {
            this.c = false;
            d r0 = AppMethodBeat.c();
            d r2 = null;
        L3:
            if (r0 == null) goto L13;
            if (r0 == this) goto L5;
            r2 = r0;
            r0 = r0.b;
            goto L3
        L5:
            if (r2 == null) goto L7;
            r2.b = r0.b;
        L8:
            r0.b = null;
            return;
        L7:
            AppMethodBeat.h(r0.b);
            goto L8
        }

        public String toString() {
            return "index:" + this.a + ",\tisValid:" + this.c + " source:" + this.d;
        }
    }

    public interface e {
        void a(int r1, long r2);
    }

    static {
        sInstance = new AppMethodBeat();
        status = Integer.MAX_VALUE;
        statusLock = new Object();
        sBuffer = new long[1000000];
        sIndex = 0;
        sLastIndex = -1;
        assertIn = false;
        sCurrentDiffTime = SystemClock.uptimeMillis();
        sDiffTime = sCurrentDiffTime;
        sMainThreadId = Looper.getMainLooper().getThread().getId();
        sTimerUpdateThread = SwordExecutor.a.o("sword_time_update_thread", 10);
        sHandler = new Handler(sTimerUpdateThread.getLooper());
        sFocusActivitySet = new HashSet();
        listeners = new HashSet();
        updateTimeLock = new Object();
        isPauseUpdateTime = false;
        checkStartExpiredRunnable = null;
        looperMonitorListener = new a();
        sUpdateDiffTimeRunnable = new b();
        sIndexRecordHead = null;
    }

    public AppMethodBeat() {
    }

    static /* bridge */ /* synthetic */ boolean a() {
        return isPauseUpdateTime;
    }

    public static void at(Activity r5, boolean r6) {
        String r0 = r5.getClass().getName();
        if (r6 == false) goto L18;
        if (sFocusActivitySet.add(r0) == false) goto L24;
        HashSet<com.duowan.sword.plugin.trace.listeners.a> r7 = listeners;
        monitor-enter(r7);
        Iterator<com.duowan.sword.plugin.trace.listeners.a> r1 = r7.iterator();     // Catch: Throwable -> L14
    L10:
        if (r1.hasNext() == false) goto L12;
        r1.next().a(r5);     // Catch: Throwable -> L14
        goto L10
    L12:
        monitor-exit(r7);     // Catch: Throwable -> L14
        s.f("AppMethodBeat", String.format("[at] visibleScene[%s] has %s focus!", new Object[]{getVisibleScene(), "attach"}), new Object[0]);
        return;
    L14:
        th = move-exception;
        throw th;
    L24:
        return;
    L18:
        if (sFocusActivitySet.remove(r0) == false) goto L26;
        s.f("AppMethodBeat", String.format("[at] visibleScene[%s] has %s focus!", new Object[]{getVisibleScene(), "detach"}), new Object[0]);
        return;
    }

    static /* bridge */ /* synthetic */ long b() {
        return sDiffTime;
    }

    static /* bridge */ /* synthetic */ d c() {
        return sIndexRecordHead;
    }

    private static void checkPileup(int r4) {
        d r0 = sIndexRecordHead;
    L3:
        if (r0 == null) goto L11;
        int r1 = r0.a;
        if (r1 == r4) goto L10;
        if (r1 != (-1)) goto L17;
        if (sLastIndex == 999999) goto L10;
        return;
    L17:
        return;
    L10:
        r0.c = false;
        s.i("AppMethodBeat", String.format("[checkPileup] %s", new Object[]{r0.toString()}), new Object[0]);
        r0 = d.a(r0);
        sIndexRecordHead = r0;
        goto L3
    }

    private long[] copyData(d r17, d r18) {
        long r5 = System.currentTimeMillis();
        long[] r8 = new long[0];
    L16:
        th = move-exception;
        s.b("AppMethodBeat", th.toString(), new Object[0]);     // Catch: Throwable -> L20
        s.f("AppMethodBeat", String.format("[copyData] [%s:%s] length:%s cost:%sms", new Object[]{Integer.valueOf(Math.max(0, r17.a)), Integer.valueOf(r18.a), Integer.valueOf(r8.length), Long.valueOf(System.currentTimeMillis() - r5)}), new Object[0]);
        return r8;
    L20:
        th = move-exception;
        s.f("AppMethodBeat", String.format("[copyData] [%s:%s] length:%s cost:%sms", new Object[]{Integer.valueOf(Math.max(0, r17.a)), Integer.valueOf(r18.a), Integer.valueOf(r8.length), Long.valueOf(System.currentTimeMillis() - r5)}), new Object[0]);
        throw th;
    L4:
        if (r17.c == true) goto L6;
    L14:
        s.f("AppMethodBeat", String.format("[copyData] [%s:%s] length:%s cost:%sms", new Object[]{Integer.valueOf(Math.max(0, r17.a)), Integer.valueOf(r18.a), 0, Long.valueOf(System.currentTimeMillis() - r5)}), new Object[0]);
        return r8;
    L6:
        if (r18.c == false) goto L14;
        int r0 = Math.max(0, r17.a);     // Catch: Throwable -> L16
        int r13 = Math.max(0, r18.a);     // Catch: Throwable -> L16
        if (r13 <= r0) goto L10;
        int r14 = (r13 - r0) + 1;     // Catch: Throwable -> L16
        r8 = new long[r14];     // Catch: Throwable -> L16
        System.arraycopy(sBuffer, r0, r8, 0, r14);     // Catch: Throwable -> L16
    L12:
        s.f("AppMethodBeat", String.format("[copyData] [%s:%s] length:%s cost:%sms", new Object[]{Integer.valueOf(Math.max(0, r17.a)), Integer.valueOf(r18.a), Integer.valueOf(r8.length), Long.valueOf(System.currentTimeMillis() - r5)}), new Object[0]);
        return r8;
    L10:
        if (r13 >= r0) goto L12;
        int r15 = r13 + 1;     // Catch: Throwable -> L16
        long[] r16 = sBuffer;     // Catch: Throwable -> L16
        r8 = new long[(r16.length - r0) + r15];     // Catch: Throwable -> L16
        System.arraycopy(r16, r0, r8, 0, r16.length - r0);     // Catch: Throwable -> L16
        long[] r19 = sBuffer;     // Catch: Throwable -> L16
        System.arraycopy(r19, 0, r8, r19.length - r0, r15);     // Catch: Throwable -> L16
        goto L12
    }

    static /* bridge */ /* synthetic */ int d() {
        return status;
    }

    private static void dispatchBegin() {
        sCurrentDiffTime = SystemClock.uptimeMillis() - sDiffTime;
        isPauseUpdateTime = false;
        Object r0 = updateTimeLock;
        monitor-enter(r0);
        r0.notify();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private static void dispatchEnd() {
        isPauseUpdateTime = true;
    }

    static /* bridge */ /* synthetic */ Object e() {
        return statusLock;
    }

    static /* bridge */ /* synthetic */ Object f() {
        return updateTimeLock;
    }

    static /* bridge */ /* synthetic */ void g(long r0) {
        sCurrentDiffTime = r0;
    }

    public static long getDiffTime() {
        return sDiffTime;
    }

    public static AppMethodBeat getInstance() {
        return sInstance;
    }

    public static String getVisibleScene() {
        com.duowan.sword.plugin.d r0 = t.f;
        if (r0 != null) goto L5;
        return "default";
    L5:
        return r0.a();
    }

    static /* bridge */ /* synthetic */ void h(d r0) {
        sIndexRecordHead = r0;
    }

    public static void i(int r6) {
        if (status > (-1)) goto L6;
        return;
    L6:
        if (r6 < 1048575) goto L9;
        return;
    L9:
        if (status != Integer.MAX_VALUE) goto L20;
        Object r0 = statusLock;     // Catch: Throwable -> L37
        monitor-enter(r0);     // Catch: Throwable -> L37
    L17:
        th = move-exception;
        throw th;     // Catch: Throwable -> L37
    L13:
        if (status != Integer.MAX_VALUE) goto L15;
        realExecute();     // Catch: Throwable -> L17
        status = 1;     // Catch: Throwable -> L17
    L15:
        monitor-exit(r0);     // Catch: Throwable -> L17
    L20:
        long r1 = Thread.currentThread().getId();     // Catch: Throwable -> L37
        e r3 = sMethodEnterListener;     // Catch: Throwable -> L37
        if (r3 == null) goto L24;
        r3.a(r6, r1);     // Catch: Throwable -> L37
    L24:
        if (r1 == sMainThreadId) goto L26;
        return;
    L26:
        if (assertIn == true) goto L28;
        assertIn = true;     // Catch: Throwable -> L37
        int r2 = sIndex;     // Catch: Throwable -> L37
        if (r2 >= 1000000) goto L34;
        mergeData(r6, r2, true);     // Catch: Throwable -> L37
    L35:
        sIndex++;     // Catch: Throwable -> L37
        assertIn = false;     // Catch: Throwable -> L37
        return;
    L34:
        sIndex = 0;     // Catch: Throwable -> L37
        mergeData(r6, 0, true);     // Catch: Throwable -> L37
        goto L35
    L28:
        if (isDev == false) goto L41;
        s.b("AppMethodBeat", "ERROR!!! AppMethodBeat.i Recursive calls!!!", new Object[0]);     // Catch: Throwable -> L37
        return;
    L41:
        return;
    }

    public static boolean isRealTrace() {
        if (status >= 1) goto L7;
        return false;
    L7:
        return true;
    }

    public static boolean isVisibleSceneValid() {
        if (t.n != null) goto L5;
    L8:
        return true;
    L5:
        if (getVisibleScene().startsWith(t.n) == true) goto L8;
        return false;
    }

    static /* bridge */ /* synthetic */ void j(int r0) {
        status = r0;
    }

    static /* bridge */ /* synthetic */ void k() {
        dispatchBegin();
    }

    static /* bridge */ /* synthetic */ void l() {
        dispatchEnd();
    }

    private static void mergeData(int r6, int r7, boolean r8) {
        if (r6 != 1048574) goto L5;
        sCurrentDiffTime = SystemClock.uptimeMillis() - sDiffTime;
    L5:
        long r0 = 0;
        if (r8 == false) goto L8;
        r0 = Long.MIN_VALUE;
    L8:
        long r1 = r0 | (((long) r6) << 43);
        long r2 = r1 | (sCurrentDiffTime & 8796093022207L);     // Catch: Throwable -> L11
        sBuffer[r7] = r2;     // Catch: Throwable -> L11
        checkPileup(r7);     // Catch: Throwable -> L11
        sLastIndex = r7;     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        s.b("AppMethodBeat", th.getMessage(), new Object[0]);
    }

    public static void o(int r5) {
        if (status > (-1)) goto L6;
        return;
    L6:
        if (r5 < 1048575) goto L9;
        return;
    L9:
        if (Thread.currentThread().getId() != sMainThreadId) goto L19;
        int r0 = sIndex;     // Catch: Throwable -> L16
        if (r0 >= 1000000) goto L13;
        mergeData(r5, r0, false);     // Catch: Throwable -> L16
    L14:
        sIndex++;     // Catch: Throwable -> L16
        return;
    L13:
        sIndex = 0;     // Catch: Throwable -> L16
        mergeData(r5, 0, false);     // Catch: Throwable -> L16
        goto L14
    L19:
        return;
    }

    private static void realExecute() {
        s.f("AppMethodBeat", String.format("[realExecute] timestamp:%s", new Object[]{Long.valueOf(System.currentTimeMillis())}), new Object[0]);
        sCurrentDiffTime = SystemClock.uptimeMillis() - sDiffTime;
        sHandler.removeCallbacksAndMessages(null);
        sHandler.postDelayed(sUpdateDiffTimeRunnable, 5);
        Handler r0 = sHandler;
        c r1 = new c();
        checkStartExpiredRunnable = r1;
        r0.postDelayed(r1, 15000);
        com.duowan.sword.plugin.trace.core.a.h(looperMonitorListener);
    }

    private static void realRelease() {
        Object r0 = statusLock;
        monitor-enter(r0);
        s.f("AppMethodBeat", "[realRelease] timestamp:%s", new Object[]{Long.valueOf(System.currentTimeMillis())});     // Catch: Throwable -> L7
        sHandler.removeCallbacksAndMessages(null);     // Catch: Throwable -> L7
        com.duowan.sword.plugin.trace.core.a.k(looperMonitorListener);     // Catch: Throwable -> L7
        sTimerUpdateThread.quit();     // Catch: Throwable -> L7
        sBuffer = null;     // Catch: Throwable -> L7
        status = -3;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void addListener(com.duowan.sword.plugin.trace.listeners.a r2) {
        HashSet<com.duowan.sword.plugin.trace.listeners.a> r0 = listeners;
        monitor-enter(r0);
        r0.add(r2);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public long[] copyData(d r3) {
        return copyData(r3, new d(sIndex - 1));
    }

    public void forceStop() {
        Object r0 = statusLock;
        monitor-enter(r0);
        realRelease();     // Catch: Throwable -> L7
        status = -1;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public boolean isAlive() {
        if (status < 2) goto L5;
        return true;
    L5:
        return false;
    }

    public d maskIndex(String r6) {
        if (sIndexRecordHead != null) goto L6;
        d r0 = new d(sIndex - 1);
        sIndexRecordHead = r0;
        r0.d = r6;
        return r0;
    L6:
        d r1 = new d(sIndex - 1);
        r1.d = r6;
        d r7 = sIndexRecordHead;
        d r2 = null;
    L7:
        if (r7 == null) goto L16;
        if (r1.a <= r7.a) goto L10;
        r2 = r7;
        r7 = d.a(r7);
        goto L7
    L10:
        if (r2 != null) goto L12;
        d r8 = sIndexRecordHead;
        sIndexRecordHead = r1;
    L13:
        d.b(r1, r8);
        return r1;
    L12:
        r8 = d.a(r2);
        d.b(r2, r1);
        goto L13
    L16:
        d.b(r2, r1);
        return r1;
    }

    public void onStart() {
        Object r0 = statusLock;
        monitor-enter(r0);
    L16:
        th = move-exception;
        throw th;
    L5:
        if (status < 2) goto L7;
    L13:
        s.i("AppMethodBeat", String.format("[onStart] current status:%s", new Object[]{Integer.valueOf(status)}), new Object[0]);     // Catch: Throwable -> L16
    L14:
        monitor-exit(r0);     // Catch: Throwable -> L16
        return;
    L7:
        if (status < (-2)) goto L13;
        sHandler.removeCallbacks(checkStartExpiredRunnable);     // Catch: Throwable -> L16
        if (sBuffer == null) goto L12;
        s.a("AppMethodBeat", String.format("[onStart] preStatus:%s", new Object[]{Integer.valueOf(status)}), new Object[0]);     // Catch: Throwable -> L16
        status = 2;     // Catch: Throwable -> L16
        goto L14
    L12:
        throw new RuntimeException("AppMethodBeat sBuffer == null");     // Catch: Throwable -> L16
    }

    public void onStop() {
        Object r0 = statusLock;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (status != 2) goto L7;
        status = -1;     // Catch: Throwable -> L10
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L7:
        s.i("AppMethodBeat", String.format("[onStop] current status:%s", new Object[]{Integer.valueOf(status)}), new Object[0]);     // Catch: Throwable -> L10
        goto L8
    }

    public void printIndexRecord() {
        StringBuilder r0 = new StringBuilder(" \n");
        d r1 = sIndexRecordHead;
    L3:
        if (r1 == null) goto L5;
        r0.append(r1);
        r0.append("\n");
        r1 = d.a(r1);
        goto L3
    L5:
        s.f("AppMethodBeat", String.format("[printIndexRecord] %s", new Object[]{r0.toString()}), new Object[0]);
    }

    public void removeListener(com.duowan.sword.plugin.trace.listeners.a r2) {
        HashSet<com.duowan.sword.plugin.trace.listeners.a> r0 = listeners;
        monitor-enter(r0);
        r0.remove(r2);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
