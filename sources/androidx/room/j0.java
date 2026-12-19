package androidx.room;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class j0 implements androidx.sqlite.db.l {
    private List<Object> a;

    j0() {
        this.a = new ArrayList();
    }

    private void b(int r4, Object r5) {
        int r6 = r4 - 1;
        if (r6 < this.a.size()) goto L7;
        int r0 = this.a.size();
    L5:
        if (r0 > r6) goto L7;
        this.a.add(null);
        r0 = r0 + 1;
    L7:
        this.a.set(r6, r5);
    }

    List<Object> a() {
        return this.a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // androidx.sqlite.db.l
    public void l(int r1, String r2) {
        b(r1, r2);
    }

    @Override // androidx.sqlite.db.l
    public void o(int r1, long r2) {
        b(r1, Long.valueOf(r2));
    }

    @Override // androidx.sqlite.db.l
    public void q(int r1, byte[] r2) {
        b(r1, r2);
    }

    @Override // androidx.sqlite.db.l
    public void t(int r2) {
        b(r2, null);
    }

    @Override // androidx.sqlite.db.l
    public void x(int r1, double r2) {
        b(r1, Double.valueOf(r2));
    }
}
