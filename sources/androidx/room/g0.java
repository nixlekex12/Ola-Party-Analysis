package androidx.room;

import android.database.Cursor;
import android.database.SQLException;
import android.os.CancellationSignal;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class g0 implements androidx.sqlite.db.j {
    private final androidx.sqlite.db.j a;
    private final RoomDatabase.e b;
    private final Executor c;

    g0(@NonNull androidx.sqlite.db.j r1, @NonNull RoomDatabase.e r2, @NonNull Executor r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    private /* synthetic */ void B() {
        this.b.a("TRANSACTION SUCCESSFUL", Collections.emptyList());
    }

    public static /* synthetic */ void a(g0 r0) {
        r0.n();
    }

    public static /* synthetic */ void b(g0 r0) {
        r0.m();
    }

    public static /* synthetic */ void c(g0 r0) {
        r0.B();
    }

    public static /* synthetic */ void d(g0 r0, String r1, List r2) {
        r0.s(r1, r2);
    }

    public static /* synthetic */ void e(g0 r0, String r1) {
        r0.p(r1);
    }

    public static /* synthetic */ void g(g0 r0, androidx.sqlite.db.m r1, j0 r2) {
        r0.v(r1, r2);
    }

    public static /* synthetic */ void h(g0 r0, String r1) {
        r0.u(r1);
    }

    public static /* synthetic */ void i(g0 r0, androidx.sqlite.db.m r1, j0 r2) {
        r0.w(r1, r2);
    }

    public static /* synthetic */ void j(g0 r0) {
        r0.k();
    }

    private /* synthetic */ void k() {
        this.b.a("BEGIN EXCLUSIVE TRANSACTION", Collections.emptyList());
    }

    private /* synthetic */ void m() {
        this.b.a("BEGIN DEFERRED TRANSACTION", Collections.emptyList());
    }

    private /* synthetic */ void n() {
        this.b.a("END TRANSACTION", Collections.emptyList());
    }

    private /* synthetic */ void p(String r4) {
        this.b.a(r4, new ArrayList(0));
    }

    private /* synthetic */ void s(String r2, List r3) {
        this.b.a(r2, r3);
    }

    private /* synthetic */ void u(String r3) {
        this.b.a(r3, Collections.emptyList());
    }

    private /* synthetic */ void v(androidx.sqlite.db.m r2, j0 r3) {
        this.b.a(r2.a(), r3.a());
    }

    private /* synthetic */ void w(androidx.sqlite.db.m r2, j0 r3) {
        this.b.a(r2.a(), r3.a());
    }

    @Override // androidx.sqlite.db.j
    @NonNull
    public String D() {
        return this.a.D();
    }

    @Override // androidx.sqlite.db.j
    public void E() {
        this.c.execute(new b0(this));
        this.a.E();
    }

    @Override // androidx.sqlite.db.j
    @NonNull
    public List<Pair<String, String>> F() {
        return this.a.F();
    }

    @Override // androidx.sqlite.db.j
    @NonNull
    public Cursor G(@NonNull final androidx.sqlite.db.m r3, @NonNull CancellationSignal r4) {
        final j0 r5 = new j0();
        r3.b(r5);
        this.c.execute(new y(this, r3, r5));
        return this.a.I(r3);
    }

    @Override // androidx.sqlite.db.j
    public void H() {
        this.c.execute(new x(this));
        this.a.H();
    }

    @Override // androidx.sqlite.db.j
    @NonNull
    public Cursor I(@NonNull final androidx.sqlite.db.m r4) {
        final j0 r0 = new j0();
        r4.b(r0);
        this.c.execute(new a0(this, r4, r0));
        return this.a.I(r4);
    }

    @Override // androidx.sqlite.db.j
    public void J(@NonNull final String r3) throws SQLException {
        this.c.execute(new f0(this, r3));
        this.a.J(r3);
    }

    @Override // androidx.sqlite.db.j
    public void L() {
        this.c.execute(new z(this));
        this.a.L();
    }

    @Override // androidx.sqlite.db.j
    public void M(@NonNull final String r3, @NonNull Object[] r4) throws SQLException {
        final ArrayList r0 = new ArrayList();
        r0.addAll(Arrays.asList(r4));
        this.c.execute(new e0(this, r3, r0));
        this.a.M(r3, r0.toArray());
    }

    @Override // androidx.sqlite.db.j
    public void N() {
        this.c.execute(new d0(this));
        this.a.N();
    }

    @Override // androidx.sqlite.db.j
    @NonNull
    public androidx.sqlite.db.n U(@NonNull String r5) {
        return new m0(this.a.U(r5), this.b, r5, this.c);
    }

    @Override // androidx.sqlite.db.j
    @NonNull
    public Cursor X(@NonNull final String r3) {
        this.c.execute(new c0(this, r3));
        return this.a.X(r3);
    }

    @Override // androidx.sqlite.db.j
    public boolean Y() {
        return this.a.Y();
    }

    @Override // androidx.sqlite.db.j
    @RequiresApi
    public boolean Z() {
        return this.a.Z();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    @Override // androidx.sqlite.db.j
    public boolean isOpen() {
        return this.a.isOpen();
    }
}
