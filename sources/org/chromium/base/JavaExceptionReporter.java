package org.chromium.base;

import org.chromium.base.annotations.CalledByNative;
import org.chromium.base.annotations.JNINamespace;
import org.chromium.base.annotations.MainDex;

/* JADX INFO: loaded from: classes10.dex */
@JNINamespace
@MainDex
public class JavaExceptionReporter implements Thread.UncaughtExceptionHandler {
    private final Thread.UncaughtExceptionHandler a;
    private final boolean b;
    private boolean c;

    interface a {
        void a(boolean r1, Throwable r2);
    }

    static {
    }

    private JavaExceptionReporter(Thread.UncaughtExceptionHandler r1, boolean r2) {
        this.a = r1;
        this.b = r2;
    }

    @CalledByNative
    private static void installHandler(boolean r2) {
        Thread.setDefaultUncaughtExceptionHandler(new JavaExceptionReporter(Thread.getDefaultUncaughtExceptionHandler(), r2));
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread r3, Throwable r4) {
        if (this.c == true) goto L5;
        this.c = true;
        e.b().a(this.b, r4);
    L5:
        Thread.UncaughtExceptionHandler r0 = this.a;
        if (r0 == null) goto L9;
        r0.uncaughtException(r3, r4);
        return;
    }
}
