package com.yy.sdk.crashreport.anr;

import android.os.Handler;
import android.os.Looper;
import android.util.Printer;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.reflect.Field;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes10.dex */
abstract class e implements i {
    private static final b h = null;
    private final int a;
    private final AtomicBoolean b;
    private long c;

    @Nullable
    private c d;
    private boolean e;
    private final Runnable f;
    private final Runnable g;

    class a implements Runnable {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.h();
            if (e.d(this.a).get() == false) goto L6;
            e.g().a().postDelayed(e.e(this.a), e.f(this.a));
            return;
        }
    }

    private static class b {
        private final Handler a;

        b(String r4) {
            com.yy.base.taskexecutor.hook.b r0 = new com.yy.base.taskexecutor.hook.b("AnrChecker-" + r4, "\u200bcom.yy.sdk.crashreport.anr.AbstractSampler$HandlerThreadWrapper", "com.yy.sdk.crashreport.anr.AbstractSampler$HandlerThreadWrapper#<init>");
            com.yy.base.taskexecutor.hook.f.h(r0, "\u200bcom.yy.sdk.crashreport.anr.AbstractSampler$HandlerThreadWrapper").start();
            this.a = new Handler(r0.getLooper());
        }

        public Handler a() {
            return this.a;
        }
    }

    private static class c implements Printer {
        private final Printer a;
        private boolean b;
        private boolean c;
        private final i d;
        private volatile boolean f;

        c(@Nullable Printer r1, @NonNull i r2) {
            this.a = r1;
            this.d = r2;
        }

        static /* synthetic */ Printer a(c r0) {
            return r0.a;
        }

        private void b(boolean r1) {
            if (r1 == false) goto L4;
            this.d.b();
            return;
        L4:
            this.d.a();
        }

        public void c() {
            this.f = true;
        }

        @Override // android.util.Printer
        public void println(String r7) {
            Printer r0 = this.a;
            if (r0 == null) goto L10;
            r0.println(r7);
            if (this.a != this) goto L10;
            throw new RuntimeException("CrashReport.Sampler origin == this");
        L10:
            if (this.f == false) goto L12;
            return;
        L12:
            boolean r2 = true;
            if (this.b == true) goto L25;
            if (r7.charAt(0) != '>') goto L17;
        L20:
            boolean r1 = true;
        L21:
            this.c = r1;
            this.b = true;
            if (r1 == true) goto L25;
            g.a().b().e("CrashReport.Sampler", "[println] Printer is inValid! x:" + r7);
            goto L25
        L17:
            if (r7.charAt(0) == '<') goto L20;
            r1 = false;
        L25:
            if (this.c == true) goto L27;
            return;
        L27:
            if (r7.charAt(0) == '>') goto L30;
            r2 = false;
        L30:
            b(r2);
        }
    }

    static {
        h = new b("loop");
    }

    e() {
        this.a = 1000;
        this.b = new AtomicBoolean(false);
        this.c = 1000;
        this.e = false;
        this.f = new a(this);
        this.g = new d(this);
    }

    public static /* synthetic */ void c(e r0) {
        r0.j();
    }

    static /* synthetic */ AtomicBoolean d(e r0) {
        return r0.b;
    }

    static /* synthetic */ Runnable e(e r0) {
        return r0.f;
    }

    static /* synthetic */ long f(e r2) {
        return r2.c;
    }

    static /* synthetic */ b g() {
        return h;
    }

    @Nullable
    private Printer i(@NonNull Looper r3) throws NoSuchFieldException, IllegalAccessException {
        Field r0 = r3.getClass().getDeclaredField("mLogging");
        r0.setAccessible(true);
        return (Printer) r0.get(r3);
    }

    private /* synthetic */ void j() {
        g.a().b().i("CrashReport.Sampler", "happens lag");
        h();
    }

    private void k() {
        Looper r1 = Looper.getMainLooper();
        Printer r2 = null;
    L15:
        e = move-exception;
        this.e = true;
        g.a().b().e("CrashReport.Sampler", "[replacePrinter] exception", e);
    L17:
        c r3 = new c(r2, this);
        this.d = r3;
        r1.setMessageLogging(r3);
        g.a().b().i("CrashReport.Sampler", "replace printer, originPrinter: " + r2);
        return;
    L4:
        if (this.e == true) goto L17;
        r2 = i(r1);     // Catch: Exception -> L15
        Printer r4 = this.d;     // Catch: Exception -> L15
        if (r2 != r4) goto L9;
        if (r4 == null) goto L9;
        return;
    L9:
        if (r2 == null) goto L17;
        if (r4 == null) goto L17;
        if (r2.getClass().getName().equals(this.d.getClass().getName()) == false) goto L17;
        g.a().b().i("CrashReport.Sampler", "LooperPrinter might be loaded by different classloader, my = " + this.d.getClass().getClassLoader() + ", other = " + r2.getClass().getClassLoader());     // Catch: Exception -> L15
    }

    private void l() {
        if (this.d != null) goto L5;
        return;
    L5:
        Looper r1 = Looper.getMainLooper();
    L13:
        e = move-exception;
        g.a().b().e("CrashReport.Sampler", "[resetPrinter] exception", e);
        return;
    L7:
        if (this.e == true) goto L18;
        Printer r2 = i(r1);     // Catch: Exception -> L13
        c r3 = this.d;     // Catch: Exception -> L13
        if (r2 != r3) goto L11;
        r1.setMessageLogging(c.a(r3));     // Catch: Exception -> L13
    L11:
        this.d.c();     // Catch: Exception -> L13
        this.d = null;     // Catch: Exception -> L13
        g.a().b().i("CrashReport.Sampler", "reset printer, originPrinter: " + r2);     // Catch: Exception -> L13
        return;
    }

    @Override // com.yy.sdk.crashreport.anr.i
    public void a() {
        h.a().removeCallbacks(this.g);
    }

    @Override // com.yy.sdk.crashreport.anr.i
    public void b() {
        b r0 = h;
        r0.a().removeCallbacks(this.g);
        r0.a().postDelayed(this.g, 2000);
    }

    abstract void h();

    public void m(long r3, boolean r5) {
        this.c = Math.max(1000, r3);
        if (this.b.compareAndSet(false, true) == false) goto L8;
        b r4 = h;
        r4.a().removeCallbacks(this.f);
        r4.a().post(this.f);
        if (r5 == false) goto L9;
        k();
        return;
    L9:
        return;
    }

    public void n() {
        if (this.b.compareAndSet(true, false) == false) goto L6;
        h.a().removeCallbacks(this.f);
        l();
        return;
    }
}
