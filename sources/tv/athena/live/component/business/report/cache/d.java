package tv.athena.live.component.business.report.cache;

import java.util.LinkedList;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes12.dex */
public class d {
    private int a;
    private LinkedList<b> b;
    private long c;

    public d() {
        this.b = new LinkedList();
    }

    private synchronized void c() {
        monitor-enter(this);
        b r0 = this.b.removeFirst();     // Catch: Throwable -> L11
        if (r0 == null) goto L9;
        byte[] r1 = r0.a;     // Catch: Throwable -> L11
        if (r1 == null) goto L8;
        this.a -= r1.length;     // Catch: Throwable -> L11
        a.b -= (long) r1.length;     // Catch: Throwable -> L11
    L8:
        this.c -= r0.c;     // Catch: Throwable -> L11
        r0.c();     // Catch: Throwable -> L11
    L9:
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public synchronized void a(byte[] r2, long r3, long r5) {
        monitor-enter(this);
        if (r2 != null) goto L13;
    L11:
        monitor-exit(this);
        return;
    L13:
    L8:
        th = move-exception;
        throw th;
    L5:
        if (r2.length <= 0) goto L11;
        this.b.addLast(b.b(r2, r3, r5));     // Catch: Throwable -> L8
        this.a += r2.length;     // Catch: Throwable -> L8
        this.c += r5;     // Catch: Throwable -> L8
        a.b += (long) r2.length;     // Catch: Throwable -> L8
        goto L11
    }

    public synchronized void b(long r4) {
        monitor-enter(this);
    L17:
        b r0 = this.b.peekFirst();     // Catch: Throwable -> L14
        if (r0 == null) goto L5;
        if (r0.b > r4) goto L10;
        c();     // Catch: Throwable -> L14
        goto L17
    L10:
        monitor-exit(this);
        return;
    L5:
        monitor-exit(this);
        return;
    L14:
        th = move-exception;
        throw th;
    }

    public synchronized byte[] d(long r11) {
        monitor-enter(this);
    L38:
        th = move-exception;
        throw th;
    L4:
        if (this.b.isEmpty() == false) goto L6;
    L36:
        monitor-exit(this);
        return null;
    L6:
        if (this.c < 1000) goto L36;
        int r0 = this.a;     // Catch: Throwable -> L38
        if (r0 <= 1048576) goto L11;
        r0 = 1048576;
    L11:
        byte[] r2 = new byte[r0];     // Catch: Throwable -> L38
        ListIterator<b> r3 = this.b.listIterator();     // Catch: Throwable -> L38
        int r5 = 0;
    L13:
        if (r3.hasNext() == false) goto L27;
        b r6 = r3.next();     // Catch: Throwable -> L38
        if (r6 == null) goto L13;
        if (r6.b <= r11) goto L13;
        byte[] r7 = r6.a;     // Catch: Throwable -> L38
        if (r7 == null) goto L13;
        if (r7.length <= 0) goto L13;
        if ((r0 - r5) < r7.length) goto L27;
        System.arraycopy(r7, 0, r2, r5, r7.length);     // Catch: Throwable -> L38
        r5 = r5 + r7.length;
    L27:
        if (r5 != 0) goto L30;
        monitor-exit(this);
        return null;
    L30:
        if (r5 >= r0) goto L34;
        byte[] r12 = new byte[r5];     // Catch: Throwable -> L38
        System.arraycopy(r2, 0, r12, 0, r5);     // Catch: Throwable -> L38
        monitor-exit(this);
        return r12;
    L34:
        monitor-exit(this);
        return r2;
    }
}
