package com.duowan.sword.plugin.trace.core;

import android.os.Build;
import android.os.Looper;
import android.os.MessageQueue;
import android.os.SystemClock;
import android.util.Log;
import android.util.Printer;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import com.apm.insight.b.l;
import com.duowan.sword.plugin.s;
import com.duowan.sword.plugin.trace.listeners.e;
import com.duowan.sword.utils.g;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class a implements MessageQueue.IdleHandler {
    private static final Map<Looper, a> g = null;
    private static final a h = null;
    private static boolean i;

    @Deprecated
    private final HashSet<b> a;
    private final Map<e, C0307a> b;
    private c c;
    private Looper d;
    private long f;

    /* JADX INFO: renamed from: com.duowan.sword.plugin.trace.core.a$a, reason: collision with other inner class name */
    private static final class C0307a {
        private boolean a;
        private long b;
        private final e c;

        C0307a(e r1) {
            this.c = r1;
        }

        public boolean a() {
            return this.c.isValid();
        }

        public void b(String r3) {
            if (this.a == true) goto L6;
            this.a = true;
            this.b = System.nanoTime();
            this.c.c(r3);
            return;
        }

        public void c(String r8) {
            if (this.a == false) goto L6;
            this.a = false;
            this.c.b(r8, this.b, System.nanoTime());
            return;
        }
    }

    @Deprecated
    public static abstract class b {
        boolean a;

        public b() {
        }

        public void a() {
        }

        public void b() {
        }

        public boolean c() {
            return false;
        }

        @CallSuper
        public void d(String r1) {
            if (this.a == false) goto L6;
            this.a = false;
            a();
            return;
        }

        @CallSuper
        public void e(String r1) {
            if (this.a == true) goto L6;
            this.a = true;
            b();
            return;
        }
    }

    class c implements Printer {
        public Printer a;
        boolean b;
        boolean c;
        final /* synthetic */ a d;

        c(a r1, Printer r2) {
            this.d = r1;
            this.a = r2;
        }

        @Override // android.util.Printer
        public void println(String r7) {
            Printer r0 = this.a;
            if (r0 == null) goto L9;
            r0.println(r7);
            if (this.a != this) goto L9;
            throw new RuntimeException("LooperMonitor origin == this");
        L9:
            boolean r2 = true;
            if (this.b == true) goto L22;
            if (r7.charAt(0) != '>') goto L14;
        L17:
            boolean r1 = true;
        L18:
            this.c = r1;
            this.b = true;
            if (r1 == true) goto L22;
            s.b("LooperMonitor", "[println] Printer is inValid! x:%s", new Object[]{r7});
            goto L22
        L14:
            if (r7.charAt(0) == '<') goto L17;
            r1 = false;
        L22:
            if (this.c == false) goto L29;
            a r3 = this.d;
            if (r7.charAt(0) == '>') goto L27;
            r2 = false;
        L27:
            a.a(r3, r2, r7);
            return;
        }
    }

    static {
        g = new ConcurrentHashMap();
        h = f(Looper.getMainLooper());
        i = false;
    }

    private a(Looper r3) {
        this.a = new HashSet();
        this.b = new HashMap();
        this.f = 0;
        Objects.requireNonNull(r3);
        this.d = r3;
        j();
        b(r3);
    }

    static /* bridge */ /* synthetic */ void a(a r0, boolean r1, String r2) {
        r0.e(r1, r2);
    }

    private synchronized void b(Looper r3) {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (Build.VERSION.SDK_INT < 23) goto L16;
        l.a(r3).addIdleHandler(this);     // Catch: Throwable -> L13
    L11:
        monitor-exit(this);
        return;
    L16:
        ((MessageQueue) g.a(r3.getClass(), "mQueue", r3)).addIdleHandler(this);     // Catch: Exception -> L9 Throwable -> L13
    L9:
        e = move-exception;
        Log.e("LooperMonitor", "[removeIdleHandler] %s", e);     // Catch: Throwable -> L13
        goto L11
    }

    private void e(boolean r4, String r5) {
        if (r4 == false) goto L28;
        HashSet<b> r6 = this.a;
        monitor-enter(r6);
        Iterator<b> r0 = this.a.iterator();     // Catch: Throwable -> L25
    L7:
        if (r0.hasNext() == false) goto L11;
        b r1 = r0.next();     // Catch: Throwable -> L25
        if (r1.c() == false) goto L7;
        r1.e(r5);     // Catch: Throwable -> L25
        goto L7
    L11:
        monitor-exit(r6);     // Catch: Throwable -> L25
        Map<e, C0307a> r2 = this.b;
        monitor-enter(r2);
        Iterator<C0307a> r7 = this.b.values().iterator();     // Catch: Throwable -> L22
    L16:
        if (r7.hasNext() == false) goto L20;
        C0307a r3 = r7.next();     // Catch: Throwable -> L22
        if (r3.a() == false) goto L16;
        r3.b(r5);     // Catch: Throwable -> L22
        goto L16
    L20:
        monitor-exit(r2);     // Catch: Throwable -> L22
        return;
    L22:
        th = move-exception;
        throw th;
    L25:
        th = move-exception;
        throw th;
    L28:
        HashSet<b> r8 = this.a;
        monitor-enter(r8);
        Iterator<b> r9 = this.a.iterator();     // Catch: Throwable -> L50
    L32:
        if (r9.hasNext() == false) goto L36;
        b r10 = r9.next();     // Catch: Throwable -> L50
        if (r10.c() == false) goto L32;
        r10.d(r5);     // Catch: Throwable -> L50
        goto L32
    L36:
        monitor-exit(r8);     // Catch: Throwable -> L50
        Map<e, C0307a> r11 = this.b;
        monitor-enter(r11);
        Iterator<C0307a> r12 = this.b.values().iterator();     // Catch: Throwable -> L47
    L41:
        if (r12.hasNext() == false) goto L45;
        C0307a r13 = r12.next();     // Catch: Throwable -> L47
        if (r13.a() == false) goto L41;
        r13.c(r5);     // Catch: Throwable -> L47
        goto L41
    L45:
        monitor-exit(r11);     // Catch: Throwable -> L47
        return;
    L47:
        th = move-exception;
        throw th;
    L50:
        th = move-exception;
        throw th;
    }

    public static a f(@NonNull Looper r2) {
        Map<Looper, a> r0 = g;
        a r1 = r0.get(r2);
        if (r1 != null) goto L6;
        a r3 = new a(r2);
        r0.put(r2, r3);
        return r3;
    L6:
        return r1;
    }

    static void g(b r1) {
        h.c(r1);
    }

    public static void h(e r1) {
        h.d(r1);
    }

    private synchronized void j() {
        monitor-enter(this);
        Printer r1 = null;
    L14:
        th = move-exception;
        throw th;
    L16:
        e = move-exception;
        Printer r2 = null;
        Exception e = e;
    L18:
        i = true;     // Catch: Throwable -> L14
        Log.e("LooperMonitor", "[resetPrinter] %s", e);     // Catch: Throwable -> L14
    L19:
        r1 = r2;
    L21:
        if (this.c == null) goto L23;
        s.i("LooperMonitor", "maybe thread:%s printer[%s] was replace other[%s]!", new Object[]{this.d.getThread().getName(), this.c, r1});     // Catch: Throwable -> L14
    L23:
        Looper r3 = this.d;     // Catch: Throwable -> L14
        c r5 = new c(this, r1);     // Catch: Throwable -> L14
        this.c = r5;     // Catch: Throwable -> L14
        r3.setMessageLogging(r5);     // Catch: Throwable -> L14
        if (r1 == null) goto L26;
        s.f("LooperMonitor", "reset printer, originPrinter[%s] in %s", new Object[]{r1, this.d.getThread().getName()});     // Catch: Throwable -> L14
    L26:
        monitor-exit(this);
        return;
    L5:
        if (i == true) goto L21;
        r2 = (Printer) g.a(this.d.getClass(), "mLogging", this.d);     // Catch: Throwable -> L14 Exception -> L16
        c r4 = this.c;     // Catch: Exception -> L12 Throwable -> L14
        if (r2 != r4) goto L19;
        if (r4 == null) goto L19;
        monitor-exit(this);
        return;
    L12:
        e = e;
        goto L18
    }

    public static void k(e r1) {
        h.i(r1);
    }

    @Deprecated
    public void c(b r3) {
        HashSet<b> r0 = this.a;
        monitor-enter(r0);
        this.a.add(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void d(e r4) {
        Map<e, C0307a> r0 = this.b;
        monitor-enter(r0);
        C0307a r1 = new C0307a(r4);     // Catch: Throwable -> L7
        this.b.put(r4, r1);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void i(e r3) {
        Map<e, C0307a> r0 = this.b;
        monitor-enter(r0);
        this.b.remove(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public boolean queueIdle() {
        if ((SystemClock.uptimeMillis() - this.f) < 60000) goto L7;
        j();
        this.f = SystemClock.uptimeMillis();
        return true;
    L7:
        return true;
    }
}
