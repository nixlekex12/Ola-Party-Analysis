package org.chromium.base;

import android.os.Handler;
import android.os.HandlerThread;
import org.chromium.base.annotations.CalledByNative;
import org.chromium.base.annotations.JNINamespace;
import org.chromium.base.annotations.MainDex;

/* JADX INFO: loaded from: classes10.dex */
@JNINamespace
@MainDex
public class JavaHandlerThread {
    private final HandlerThread a;
    private Throwable b;

    class a implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ long b;
        final /* synthetic */ JavaHandlerThread c;

        a(JavaHandlerThread r1, long r2, long r4) {
            this.c = r1;
            this.a = r2;
            this.b = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            f.c().a(this.a, this.b);
        }
    }

    class b implements Runnable {
        final /* synthetic */ long a;
        final /* synthetic */ JavaHandlerThread b;

        b(JavaHandlerThread r1, long r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            JavaHandlerThread.a(this.b).quit();
            f.c().b(this.a);
        }
    }

    class c implements Thread.UncaughtExceptionHandler {
        final /* synthetic */ JavaHandlerThread a;

        c(JavaHandlerThread r1) {
            this.a = r1;
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread r1, Throwable r2) {
            JavaHandlerThread.b(this.a, r2);
        }
    }

    interface d {
        void a(long r1, long r3);

        void b(long r1);
    }

    static {
    }

    public JavaHandlerThread(String r4, int r5) {
        this.a = new com.yy.base.taskexecutor.hook.b(r4, r5, "\u200borg.chromium.base.JavaHandlerThread", "org.chromium.base.JavaHandlerThread#<init>");
    }

    static /* synthetic */ HandlerThread a(JavaHandlerThread r0) {
        return r0.a;
    }

    static /* synthetic */ Throwable b(JavaHandlerThread r0, Throwable r1) {
        r0.b = r1;
        return r1;
    }

    private boolean c() {
        if (this.a.getState() == Thread.State.NEW) goto L5;
        return true;
    L5:
        return false;
    }

    @CalledByNative
    private static JavaHandlerThread create(String r1, int r2) {
        return new JavaHandlerThread(r1, r2);
    }

    @CalledByNative
    private Throwable getUncaughtExceptionIfAny() {
        return this.b;
    }

    @CalledByNative
    private boolean isAlive() {
        return this.a.isAlive();
    }

    @CalledByNative
    private void joinThread() {
        boolean r0 = false;
    L3:
        if (r0 == true) goto L7;
        this.a.join();     // Catch: InterruptedException -> L6
        r0 = true;
        goto L3
    }

    @CalledByNative
    private void listenForUncaughtExceptionsForTesting() {
        this.a.setUncaughtExceptionHandler(new c(this));
    }

    @CalledByNative
    private void quitThreadSafely(long r3) {
        new Handler(this.a.getLooper()).post(new b(this, r3));
        this.a.getLooper().quitSafely();
    }

    @CalledByNative
    private void startAndInitialize(long r9, long r11) {
        d();
        new Handler(this.a.getLooper()).post(new a(this, r9, r11));
    }

    public void d() {
        if (c() == false) goto L5;
        return;
    L5:
        com.yy.base.taskexecutor.hook.f.h(this.a, "\u200borg.chromium.base.JavaHandlerThread").start();
    }
}
