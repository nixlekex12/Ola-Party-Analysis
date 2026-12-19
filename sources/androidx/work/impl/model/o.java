package androidx.work.impl.model;

import androidx.room.RoomDatabase;
import androidx.room.v0;

/* JADX INFO: loaded from: classes.dex */
public final class o implements n {
    private final RoomDatabase a;
    private final androidx.room.q<m> b;
    private final v0 c;
    private final v0 d;

    class a extends androidx.room.q<m> {
        final /* synthetic */ o d;

        a(o r1, RoomDatabase r2) {
            this.d = r1;
            super(r2);
        }

        @Override // androidx.room.v0
        public String d() {
            return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
        }

        @Override // androidx.room.q
        public /* bridge */ /* synthetic */ void g(androidx.sqlite.db.n r1, m r2) {
            i(r1, r2);
        }

        public void i(androidx.sqlite.db.n r3, m r4) {
            String r0 = r4.a;
            if (r0 != null) goto L5;
            r3.t(1);
        L6:
            byte[] r5 = androidx.work.d.k(r4.b);
            if (r5 != null) goto L9;
            r3.t(2);
            return;
        L9:
            r3.q(2, r5);
            return;
        L5:
            r3.l(1, r0);
            goto L6
        }
    }

    class b extends v0 {
        final /* synthetic */ o d;

        b(o r1, RoomDatabase r2) {
            this.d = r1;
            super(r2);
        }

        @Override // androidx.room.v0
        public String d() {
            return "DELETE from WorkProgress where work_spec_id=?";
        }
    }

    class c extends v0 {
        final /* synthetic */ o d;

        c(o r1, RoomDatabase r2) {
            this.d = r1;
            super(r2);
        }

        @Override // androidx.room.v0
        public String d() {
            return "DELETE FROM WorkProgress";
        }
    }

    public o(RoomDatabase r2) {
        this.a = r2;
        this.b = new a(this, r2);
        this.c = new b(this, r2);
        this.d = new c(this, r2);
    }

    @Override // androidx.work.impl.model.n
    public void d(String r3) {
        this.a.d();
        androidx.sqlite.db.n r0 = this.c.a();
        if (r3 != null) goto L5;
        r0.t(1);
    L6:
        this.a.e();
        r0.y();     // Catch: Throwable -> L10
        this.a.A();     // Catch: Throwable -> L10
        this.a.i();
        this.c.f(r0);
        return;
    L10:
        th = move-exception;
        this.a.i();
        this.c.f(r0);
        throw th;
    L5:
        r0.l(1, r3);
        goto L6
    }

    @Override // androidx.work.impl.model.n
    public void e() {
        this.a.d();
        androidx.sqlite.db.n r0 = this.d.a();
        this.a.e();
        r0.y();     // Catch: Throwable -> L6
        this.a.A();     // Catch: Throwable -> L6
        this.a.i();
        this.d.f(r0);
        return;
    L6:
        th = move-exception;
        this.a.i();
        this.d.f(r0);
        throw th;
    }

    @Override // androidx.work.impl.model.n
    public void f(m r2) {
        this.a.d();
        this.a.e();
        this.b.h(r2);     // Catch: Throwable -> L6
        this.a.A();     // Catch: Throwable -> L6
        this.a.i();
        return;
    L6:
        th = move-exception;
        this.a.i();
        throw th;
    }
}
