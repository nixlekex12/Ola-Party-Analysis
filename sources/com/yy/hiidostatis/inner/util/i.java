package com.yy.hiidostatis.inner.util;

/* JADX INFO: loaded from: classes5.dex */
public class i {
    private boolean a;

    class a implements Runnable {
        private j a;
        private long b;
        final /* synthetic */ i c;

        public a(i r1, j r2, long r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (i.a(this.c) == false) goto L24;
            return;
        L24:
            Object r0 = this.a.a;     // Catch: Throwable -> L17
            monitor-enter(r0);     // Catch: Throwable -> L17
            j r1 = this.a;     // Catch: Throwable -> L14
            if (r1.b != 3) goto L11;
            monitor-exit(r0);     // Catch: Throwable -> L14
            return;
        L11:
            r1.d = System.currentTimeMillis() + this.b;     // Catch: Throwable -> L14
            this.a.run();     // Catch: Throwable -> L14
            j r2 = this.a;     // Catch: Throwable -> L14
            r2.d = System.currentTimeMillis() + this.b;     // Catch: Throwable -> L14
            monitor-exit(r0);     // Catch: Throwable -> L14
        L20:
            if (this.b <= 0) goto L25;
            l.d().b(this, this.b);
            return;
        L25:
            return;
        L14:
            th = move-exception;
            throw th;     // Catch: Throwable -> L17
        L17:
            th = move-exception;
            com.yy.hiidostatis.inner.util.log.c.c(this, th.getMessage(), new Object[0]);
            goto L20
        }
    }

    public i() {
    }

    static /* synthetic */ boolean a(i r0) {
        return r0.a;
    }

    private void b(j r5, long r6, long r8) {
        a r0 = new a(this, r5, r8);
        Object r1 = r5.a;
        monitor-enter(r1);
        r5.d = System.currentTimeMillis() + r6;     // Catch: Throwable -> L8
        r5.c = r8;     // Catch: Throwable -> L8
        monitor-exit(r1);     // Catch: Throwable -> L8
        l.d().b(r0, r6);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public void c(j r4, long r5, long r7) {
        if (r5 < 0) goto L11;
        if (r7 <= 0) goto L9;
        b(r4, r5, r7);
        return;
    L9:
        throw new IllegalArgumentException("Non-positive period.");
    L11:
        throw new IllegalArgumentException("Negative delay.");
    }
}
