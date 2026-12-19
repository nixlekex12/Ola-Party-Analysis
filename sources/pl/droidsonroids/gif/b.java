package pl.droidsonroids.gif;

/* JADX INFO: loaded from: classes12.dex */
class b {
    private volatile boolean a;

    b() {
    }

    synchronized void a() throws InterruptedException {
        monitor-enter(this);
    L12:
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.a == true) goto L7;
        wait();     // Catch: Throwable -> L9
        goto L12
    L7:
        monitor-exit(this);
    }

    synchronized void b() {
        monitor-enter(this);
        this.a = false;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    synchronized void c() {
        monitor-enter(this);
        boolean r0 = this.a;     // Catch: Throwable -> L8
        this.a = true;     // Catch: Throwable -> L8
        if (r0 == true) goto L6;
        notify();     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    synchronized void d(boolean r1) {
        monitor-enter(this);
        if (r1 == false) goto L5;
        c();     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L5:
        b();     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    }
}
