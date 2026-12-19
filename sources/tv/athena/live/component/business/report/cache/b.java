package tv.athena.live.component.business.report.cache;

/* JADX INFO: loaded from: classes12.dex */
public class b {
    private static final Object e = null;
    private static b f;
    private static int g;
    public byte[] a;
    public long b;
    public long c;
    private b d;

    static {
        e = new Object();
    }

    public b() {
    }

    public static b a() {
        Object r0 = e;
        monitor-enter(r0);
        b r1 = f;     // Catch: Throwable -> L12
        if (r1 == null) goto L9;
        f = r1.d;     // Catch: Throwable -> L12
        r1.d = null;     // Catch: Throwable -> L12
        g--;     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r1;
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return new b();
    L12:
        th = move-exception;
        throw th;
    }

    public static b b(byte[] r1, long r2, long r4) {
        b r0 = a();
        r0.a = r1;
        r0.b = r2;
        r0.c = r4;
        return r0;
    }

    public void c() {
        this.a = null;
        this.b = 0;
        this.c = 0;
        Object r0 = e;
        monitor-enter(r0);
        int r1 = g;     // Catch: Throwable -> L9
        if (r1 >= 10) goto L7;
        this.d = f;     // Catch: Throwable -> L9
        f = this;     // Catch: Throwable -> L9
        g = r1 + 1;     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
