package androidx.room;

import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class s0 implements androidx.sqlite.db.m, androidx.sqlite.db.l {

    @VisibleForTesting
    static final TreeMap<Integer, s0> j = null;
    private volatile String a;

    @VisibleForTesting
    final long[] b;

    @VisibleForTesting
    final double[] c;

    @VisibleForTesting
    final String[] d;

    @VisibleForTesting
    final byte[][] f;
    private final int[] g;

    @VisibleForTesting
    final int h;

    @VisibleForTesting
    int i;

    static {
        j = new TreeMap();
    }

    private s0(int r2) {
        this.h = r2;
        int r3 = r2 + 1;
        this.g = new int[r3];
        this.b = new long[r3];
        this.c = new double[r3];
        this.d = new String[r3];
        this.f = new byte[r3][];
    }

    public static s0 c(String r3, int r4) {
        TreeMap<Integer, s0> r0 = j;
        monitor-enter(r0);
        Map.Entry<Integer, s0> r1 = r0.ceilingEntry(Integer.valueOf(r4));     // Catch: Throwable -> L12
        if (r1 == null) goto L9;
        r0.remove(r1.getKey());     // Catch: Throwable -> L12
        s0 r2 = r1.getValue();     // Catch: Throwable -> L12
        r2.d(r3, r4);     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r2;
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L12
        s0 r5 = new s0(r4);
        r5.d(r3, r4);
        return r5;
    L12:
        th = move-exception;
        throw th;
    }

    private static void e() {
        TreeMap<Integer, s0> r0 = j;
        if (r0.size() <= 15) goto L8;
        int r1 = r0.size() - 10;
        Iterator<Integer> r2 = r0.descendingKeySet().iterator();
    L5:
        int r3 = r1 - 1;
        if (r1 <= 0) goto L10;
        r2.next();
        r2.remove();
        r1 = r3;
        goto L5
    L10:
        return;
    }

    @Override // androidx.sqlite.db.m
    public String a() {
        return this.a;
    }

    @Override // androidx.sqlite.db.m
    public void b(androidx.sqlite.db.l r6) {
        int r1 = 1;
    L4:
        if (r1 > this.i) goto L22;
        int r2 = this.g[r1];
        if (r2 != 1) goto L8;
        r6.t(r1);
    L21:
        r1 = r1 + 1;
        goto L4
    L8:
        if (r2 != 2) goto L10;
        r6.o(r1, this.b[r1]);
        goto L21
    L10:
        if (r2 != 3) goto L12;
        r6.x(r1, this.c[r1]);
        goto L21
    L12:
        if (r2 != 4) goto L14;
        r6.l(r1, this.d[r1]);
        goto L21
    L14:
        if (r2 != 5) goto L21;
        r6.q(r1, this.f[r1]);
        goto L21
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    void d(String r1, int r2) {
        this.a = r1;
        this.i = r2;
    }

    @Override // androidx.sqlite.db.l
    public void l(int r3, String r4) {
        this.g[r3] = 4;
        this.d[r3] = r4;
    }

    @Override // androidx.sqlite.db.l
    public void o(int r3, long r4) {
        this.g[r3] = 2;
        this.b[r3] = r4;
    }

    @Override // androidx.sqlite.db.l
    public void q(int r3, byte[] r4) {
        this.g[r3] = 5;
        this.f[r3] = r4;
    }

    public void release() {
        TreeMap<Integer, s0> r0 = j;
        monitor-enter(r0);
        r0.put(Integer.valueOf(this.h), this);     // Catch: Throwable -> L7
        e();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // androidx.sqlite.db.l
    public void t(int r3) {
        this.g[r3] = 1;
    }

    @Override // androidx.sqlite.db.l
    public void x(int r3, double r4) {
        this.g[r3] = 3;
        this.c[r3] = r4;
    }
}
