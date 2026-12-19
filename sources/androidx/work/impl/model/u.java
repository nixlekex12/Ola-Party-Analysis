package androidx.work.impl.model;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.s0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class u implements t {
    private final RoomDatabase a;
    private final androidx.room.q<s> b;

    class a extends androidx.room.q<s> {
        final /* synthetic */ u d;

        a(u r1, RoomDatabase r2) {
            this.d = r1;
            super(r2);
        }

        @Override // androidx.room.v0
        public String d() {
            return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }

        @Override // androidx.room.q
        public /* bridge */ /* synthetic */ void g(androidx.sqlite.db.n r1, s r2) {
            i(r1, r2);
        }

        public void i(androidx.sqlite.db.n r3, s r4) {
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

    public u(RoomDatabase r2) {
        this.a = r2;
        this.b = new a(this, r2);
    }

    @Override // androidx.work.impl.model.t
    public List<String> a(String r5) {
        s0 r0 = s0.c("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?", 1);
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

    @Override // androidx.work.impl.model.t
    public void b(s r2) {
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
