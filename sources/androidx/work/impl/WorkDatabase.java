package androidx.work.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.room.Database;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;
import androidx.room.n0;
import androidx.work.impl.model.n;
import androidx.work.impl.model.q;
import androidx.work.impl.model.t;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
@TypeConverters
@Database
@RestrictTo
public abstract class WorkDatabase extends RoomDatabase {
    private static final long o = 0;

    class a implements androidx.sqlite.db.k.c {
        final /* synthetic */ Context a;

        a(Context r1) {
            this.a = r1;
        }

        @Override // androidx.sqlite.db.k.c
        @NonNull
        public androidx.sqlite.db.k a(@NonNull androidx.sqlite.db.k.b r3) {
            androidx.sqlite.db.k.b.a r0 = androidx.sqlite.db.k.b.a(this.a);
            r0.c(r3.b).b(r3.c).d(true);
            return new androidx.sqlite.db.framework.c().a(r0.a());
        }
    }

    class b extends RoomDatabase.b {
        b() {
        }

        @Override // androidx.room.RoomDatabase.b
        public void c(@NonNull androidx.sqlite.db.j r2) {
            super.c(r2);
            r2.E();
            r2.J(WorkDatabase.G());     // Catch: Throwable -> L6
            r2.L();     // Catch: Throwable -> L6
            r2.N();
            return;
        L6:
            th = move-exception;
            r2.N();
            throw th;
        }
    }

    static {
        o = TimeUnit.DAYS.toMillis(1);
    }

    public WorkDatabase() {
    }

    @NonNull
    public static WorkDatabase C(@NonNull Context r5, @NonNull Executor r6, boolean r7) {
        if (r7 == false) goto L5;
        RoomDatabase.a r8 = n0.c(r5, WorkDatabase.class).c();
    L7:
        return (WorkDatabase) r8.g(r6).a(E()).b(new androidx.room.migration.b[]{h.a}).b(new androidx.room.migration.b[]{new h.C0100h(r5, 2, 3)}).b(new androidx.room.migration.b[]{h.b}).b(new androidx.room.migration.b[]{h.c}).b(new androidx.room.migration.b[]{new h.C0100h(r5, 5, 6)}).b(new androidx.room.migration.b[]{h.d}).b(new androidx.room.migration.b[]{h.e}).b(new androidx.room.migration.b[]{h.f}).b(new androidx.room.migration.b[]{new h.i(r5)}).b(new androidx.room.migration.b[]{new h.C0100h(r5, 10, 11)}).b(new androidx.room.migration.b[]{h.g}).e().d();
    L5:
        r8 = n0.a(r5, WorkDatabase.class, i.d());
        r8.f(new a(r5));
        goto L7
    }

    static RoomDatabase.b E() {
        return new b();
    }

    static long F() {
        return System.currentTimeMillis() - o;
    }

    @NonNull
    static String G() {
        return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (period_start_time + minimum_retention_duration) < " + F() + " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
    }

    @NonNull
    public abstract androidx.work.impl.model.b D();

    @NonNull
    public abstract androidx.work.impl.model.e H();

    @NonNull
    public abstract androidx.work.impl.model.h I();

    @NonNull
    public abstract androidx.work.impl.model.k J();

    @NonNull
    public abstract n K();

    @NonNull
    public abstract q L();

    @NonNull
    public abstract t M();
}
