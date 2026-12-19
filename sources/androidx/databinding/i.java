package androidx.databinding;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class i extends c<k.a, k, b> {
    private static final androidx.core.util.g<b> g = null;
    private static final c.a<k.a, k, b> h = null;

    class a extends c.a<k.a, k, b> {
        a() {
        }

        @Override // androidx.databinding.c.a
        public /* bridge */ /* synthetic */ void a(k.a r1, k r2, int r3, b r4) {
            b(r1, r2, r3, r4);
        }

        public void b(k.a r2, k r3, int r4, b r5) {
            if (r4 != 1) goto L5;
            r2.e(r3, r5.a, r5.b);
            return;
        L5:
            if (r4 != 2) goto L7;
            r2.f(r3, r5.a, r5.b);
            return;
        L7:
            if (r4 != 3) goto L9;
            r2.g(r3, r5.a, r5.c, r5.b);
            return;
        L9:
            if (r4 == 4) goto L11;
            r2.a(r3);
            return;
        L11:
            r2.h(r3, r5.a, r5.b);
        }
    }

    static class b {
        public int a;
        public int b;
        public int c;

        b() {
        }
    }

    static {
        g = new androidx.core.util.g(10);
        h = new a();
    }

    public i() {
        super(h);
    }

    private static b n(int r1, int r2, int r3) {
        b r0 = g.a();
        if (r0 != null) goto L5;
        r0 = new b();
    L5:
        r0.a = r1;
        r0.c = r2;
        r0.b = r3;
        return r0;
    }

    @Override // androidx.databinding.c
    public /* bridge */ /* synthetic */ void f(@NonNull k r1, int r2, b r3) {
        o(r1, r2, r3);
    }

    public synchronized void o(@NonNull k r1, int r2, b r3) {
        monitor-enter(this);
        super.f(r1, r2, r3);     // Catch: Throwable -> L8
        if (r3 == null) goto L6;
        g.b(r3);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public void p(@NonNull k r2, int r3, int r4) {
        o(r2, 1, n(r3, 0, r4));
    }

    public void q(@NonNull k r2, int r3, int r4) {
        o(r2, 2, n(r3, 0, r4));
    }

    public void r(@NonNull k r2, int r3, int r4) {
        o(r2, 4, n(r3, 0, r4));
    }
}
