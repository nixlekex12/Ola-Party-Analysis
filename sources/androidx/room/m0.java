package androidx.room;

import androidx.annotation.NonNull;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class m0 implements androidx.sqlite.db.n {
    private final androidx.sqlite.db.n a;
    private final RoomDatabase.e b;
    private final String c;
    private final List<Object> d;
    private final Executor f;

    m0(@NonNull androidx.sqlite.db.n r2, @NonNull RoomDatabase.e r3, String r4, @NonNull Executor r5) {
        this.d = new ArrayList();
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.f = r5;
    }

    public static /* synthetic */ void a(m0 r0) {
        r0.c();
    }

    public static /* synthetic */ void b(m0 r0) {
        r0.d();
    }

    private /* synthetic */ void c() {
        this.b.a(this.c, this.d);
    }

    private /* synthetic */ void d() {
        this.b.a(this.c, this.d);
    }

    private void e(int r4, Object r5) {
        int r6 = r4 - 1;
        if (r6 < this.d.size()) goto L7;
        int r0 = this.d.size();
    L5:
        if (r0 > r6) goto L7;
        this.d.add(null);
        r0 = r0 + 1;
    L7:
        this.d.set(r6, r5);
    }

    @Override // androidx.sqlite.db.n
    public long S() {
        this.f.execute(new l0(this));
        return this.a.S();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    @Override // androidx.sqlite.db.l
    public void l(int r2, String r3) {
        e(r2, r3);
        this.a.l(r2, r3);
    }

    @Override // androidx.sqlite.db.l
    public void o(int r2, long r3) {
        e(r2, Long.valueOf(r3));
        this.a.o(r2, r3);
    }

    @Override // androidx.sqlite.db.l
    public void q(int r2, byte[] r3) {
        e(r2, r3);
        this.a.q(r2, r3);
    }

    @Override // androidx.sqlite.db.l
    public void t(int r2) {
        e(r2, this.d.toArray());
        this.a.t(r2);
    }

    @Override // androidx.sqlite.db.l
    public void x(int r2, double r3) {
        e(r2, Double.valueOf(r3));
        this.a.x(r2, r3);
    }

    @Override // androidx.sqlite.db.n
    public int y() {
        this.f.execute(new k0(this));
        return this.a.y();
    }
}
