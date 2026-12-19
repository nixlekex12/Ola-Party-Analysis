package pl.droidsonroids.gif;

/* JADX INFO: loaded from: classes12.dex */
abstract class n implements Runnable {
    final c a;

    n(c r1) {
        this.a = r1;
    }

    abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
    L6:
        th = move-exception;
        Thread.UncaughtExceptionHandler r1 = Thread.getDefaultUncaughtExceptionHandler();
        if (r1 == null) goto L10;
        r1.uncaughtException(Thread.currentThread(), th);
    L10:
        throw th;
    L3:
        if (this.a.h() == true) goto L13;
        a();     // Catch: Throwable -> L6
        return;
    }
}
