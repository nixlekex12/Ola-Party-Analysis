package androidx.work.impl.model;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.s0;

/* JADX INFO: loaded from: classes.dex */
public final class f implements e {
    private final RoomDatabase a;
    private final androidx.room.q<d> b;

    class a extends androidx.room.q<d> {
        final /* synthetic */ f d;

        a(f r1, RoomDatabase r2) {
            this.d = r1;
            super(r2);
        }

        @Override // androidx.room.v0
        public String d() {
            return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
        }

        @Override // androidx.room.q
        public /* bridge */ /* synthetic */ void g(androidx.sqlite.db.n r1, d r2) {
            i(r1, r2);
        }

        public void i(androidx.sqlite.db.n r4, d r5) {
            String r0 = r5.a;
            if (r0 != null) goto L5;
            r4.t(1);
        L6:
            Long r6 = r5.b;
            if (r6 != null) goto L9;
            r4.t(2);
            return;
        L9:
            r4.o(2, r6.longValue());
            return;
        L5:
            r4.l(1, r0);
            goto L6
        }
    }

    public f(RoomDatabase r2) {
        this.a = r2;
        this.b = new a(this, r2);
    }

    @Override // androidx.work.impl.model.e
    public void a(d r2) {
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

    @Override // androidx.work.impl.model.e
    public Long b(String r5) {
        s0 r0 = s0.c("SELECT long_value FROM Preference where `key`=?", 1);
        if (r5 != null) goto L5;
        r0.t(1);
    L6:
        this.a.d();
        Long r2 = null;
        Cursor r6 = androidx.room.util.c.b(this.a, r0, false, null);
    L15:
        th = move-exception;
        r6.close();
        r0.release();
        throw th;
    L8:
        if (r6.moveToFirst() == true) goto L10;
    L13:
        r6.close();
        r0.release();
        return r2;
    L10:
        if (r6.isNull(0) == true) goto L13;
        r2 = Long.valueOf(r6.getLong(0));     // Catch: Throwable -> L15
        goto L13
    L5:
        r0.l(1, r5);
        goto L6
    }
}
