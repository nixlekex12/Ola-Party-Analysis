package androidx.work.impl.model;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.s0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c implements b {
    private final RoomDatabase a;
    private final androidx.room.q<androidx.work.impl.model.a> b;

    class a extends androidx.room.q<androidx.work.impl.model.a> {
        final /* synthetic */ c d;

        a(c r1, RoomDatabase r2) {
            this.d = r1;
            super(r2);
        }

        @Override // androidx.room.v0
        public String d() {
            return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
        }

        @Override // androidx.room.q
        public /* bridge */ /* synthetic */ void g(androidx.sqlite.db.n r1, androidx.work.impl.model.a r2) {
            i(r1, r2);
        }

        public void i(androidx.sqlite.db.n r3, androidx.work.impl.model.a r4) {
            String r0 = r4.a;
            if (r0 != null) goto L5;
            r3.t(1);
        L6:
            String r5 = r4.b;
            if (r5 != null) goto L9;
            r3.t(2);
            return;
        L9:
            r3.l(2, r5);
            return;
        L5:
            r3.l(1, r0);
            goto L6
        }
    }

    public c(RoomDatabase r2) {
        this.a = r2;
        this.b = new a(this, r2);
    }

    @Override // androidx.work.impl.model.b
    public void a(androidx.work.impl.model.a r2) {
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

    @Override // androidx.work.impl.model.b
    public List<String> b(String r5) {
        s0 r0 = s0.c("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?", 1);
        if (r5 != null) goto L5;
        r0.t(1);
    L6:
        this.a.d();
        Cursor r6 = androidx.room.util.c.b(this.a, r0, false, null);
        ArrayList r1 = new ArrayList(r6.getCount());     // Catch: Throwable -> L14
    L9:
        if (r6.moveToNext() == false) goto L12;
        r1.add(r6.getString(0));     // Catch: Throwable -> L14
        goto L9
    L12:
        r6.close();
        r0.release();
        return r1;
    L14:
        th = move-exception;
        r6.close();
        r0.release();
        throw th;
    L5:
        r0.l(1, r5);
        goto L6
    }

    @Override // androidx.work.impl.model.b
    public boolean c(String r5) {
        boolean r1 = true;
        s0 r0 = s0.c("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)", 1);
        if (r5 != null) goto L5;
        r0.t(1);
    L6:
        this.a.d();
        boolean r3 = false;
        Cursor r6 = androidx.room.util.c.b(this.a, r0, false, null);
    L16:
        th = move-exception;
        r6.close();
        r0.release();
        throw th;
    L8:
        if (r6.moveToFirst() == false) goto L14;
        if (r6.getInt(0) != 0) goto L13;
        r1 = false;
    L13:
        r3 = r1;
    L14:
        r6.close();
        r0.release();
        return r3;
    L5:
        r0.l(1, r5);
        goto L6
    }

    @Override // androidx.work.impl.model.b
    public boolean d(String r5) {
        boolean r1 = true;
        s0 r0 = s0.c("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?", 1);
        if (r5 != null) goto L5;
        r0.t(1);
    L6:
        this.a.d();
        boolean r3 = false;
        Cursor r6 = androidx.room.util.c.b(this.a, r0, false, null);
    L16:
        th = move-exception;
        r6.close();
        r0.release();
        throw th;
    L8:
        if (r6.moveToFirst() == false) goto L14;
        if (r6.getInt(0) != 0) goto L13;
        r1 = false;
    L13:
        r3 = r1;
    L14:
        r6.close();
        r0.release();
        return r3;
    L5:
        r0.l(1, r5);
        goto L6
    }
}
