package androidx.work.impl.model;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.s0;
import androidx.room.v0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i implements h {
    private final RoomDatabase a;
    private final androidx.room.q<g> b;
    private final v0 c;

    class a extends androidx.room.q<g> {
        final /* synthetic */ i d;

        a(i r1, RoomDatabase r2) {
            this.d = r1;
            super(r2);
        }

        @Override // androidx.room.v0
        public String d() {
            return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`system_id`) VALUES (?,?)";
        }

        @Override // androidx.room.q
        public /* bridge */ /* synthetic */ void g(androidx.sqlite.db.n r1, g r2) {
            i(r1, r2);
        }

        public void i(androidx.sqlite.db.n r4, g r5) {
            String r0 = r5.a;
            if (r0 != null) goto L5;
            r4.t(1);
        L6:
            r4.o(2, r5.b);
            return;
        L5:
            r4.l(1, r0);
            goto L6
        }
    }

    class b extends v0 {
        final /* synthetic */ i d;

        b(i r1, RoomDatabase r2) {
            this.d = r1;
            super(r2);
        }

        @Override // androidx.room.v0
        public String d() {
            return "DELETE FROM SystemIdInfo where work_spec_id=?";
        }
    }

    public i(RoomDatabase r2) {
        this.a = r2;
        this.b = new a(this, r2);
        this.c = new b(this, r2);
    }

    @Override // androidx.work.impl.model.h
    public void a(g r2) {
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

    @Override // androidx.work.impl.model.h
    public g b(String r6) {
        s0 r0 = s0.c("SELECT `SystemIdInfo`.`work_spec_id` AS `work_spec_id`, `SystemIdInfo`.`system_id` AS `system_id` FROM SystemIdInfo WHERE work_spec_id=?", 1);
        if (r6 != null) goto L5;
        r0.t(1);
    L6:
        this.a.d();
        g r2 = null;
        Cursor r7 = androidx.room.util.c.b(this.a, r0, false, null);
        int r1 = androidx.room.util.b.e(r7, "work_spec_id");     // Catch: Throwable -> L13
        int r3 = androidx.room.util.b.e(r7, "system_id");     // Catch: Throwable -> L13
        if (r7.moveToFirst() == false) goto L11;
        r2 = new g(r7.getString(r1), r7.getInt(r3));     // Catch: Throwable -> L13
    L11:
        r7.close();
        r0.release();
        return r2;
    L13:
        th = move-exception;
        r7.close();
        r0.release();
        throw th;
    L5:
        r0.l(1, r6);
        goto L6
    }

    @Override // androidx.work.impl.model.h
    public List<String> c() {
        s0 r0 = s0.c("SELECT DISTINCT work_spec_id FROM SystemIdInfo", 0);
        this.a.d();
        Cursor r2 = androidx.room.util.c.b(this.a, r0, false, null);
        ArrayList r3 = new ArrayList(r2.getCount());     // Catch: Throwable -> L10
    L5:
        if (r2.moveToNext() == false) goto L8;
        r3.add(r2.getString(0));     // Catch: Throwable -> L10
        goto L5
    L8:
        r2.close();
        r0.release();
        return r3;
    L10:
        th = move-exception;
        r2.close();
        r0.release();
        throw th;
    }

    @Override // androidx.work.impl.model.h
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
}
