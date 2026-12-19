package androidx.room;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class r0 extends androidx.sqlite.db.k.a {

    @Nullable
    private n b;

    @NonNull
    private final a c;

    @NonNull
    private final String d;

    @NonNull
    private final String e;

    @RestrictTo
    public static abstract class a {
        public final int a;

        public a(int r1) {
            this.a = r1;
        }

        protected abstract void a(androidx.sqlite.db.j r1);

        protected abstract void b(androidx.sqlite.db.j r1);

        protected abstract void c(androidx.sqlite.db.j r1);

        protected abstract void d(androidx.sqlite.db.j r1);

        protected abstract void e(androidx.sqlite.db.j r1);

        protected abstract void f(androidx.sqlite.db.j r1);

        @NonNull
        protected abstract b g(@NonNull androidx.sqlite.db.j r1);
    }

    @RestrictTo
    public static class b {
        public final boolean a;

        @Nullable
        public final String b;

        public b(boolean r1, @Nullable String r2) {
            this.a = r1;
            this.b = r2;
        }
    }

    public r0(@NonNull n r2, @NonNull a r3, @NonNull String r4, @NonNull String r5) {
        super(r3.a);
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.e = r5;
    }

    private void h(androidx.sqlite.db.j r4) {
        if (k(r4) == false) goto L18;
        String r0 = null;
        Cursor r5 = r4.I(new androidx.sqlite.db.a("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
    L15:
        th = move-exception;
        r5.close();
        throw th;
    L6:
        if (r5.moveToFirst() == false) goto L8;
        r0 = r5.getString(0);     // Catch: Throwable -> L15
    L8:
        r5.close();
        if (this.d.equals(r0) == false) goto L11;
        return;
    L11:
        if (this.e.equals(r0) == false) goto L14;
        return;
    L14:
        throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number.");
    L18:
        b r1 = this.c.g(r4);
        if (r1.a == false) goto L23;
        this.c.e(r4);
        l(r4);
        return;
    L23:
        throw new IllegalStateException("Pre-packaged database has an invalid schema: " + r1.b);
    }

    private void i(androidx.sqlite.db.j r2) {
        r2.J("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
    }

    private static boolean j(androidx.sqlite.db.j r2) {
        Cursor r3 = r2.X("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        boolean r1 = false;
        if (r3.moveToFirst() == false) goto L8;
        if (r3.getInt(0) != 0) goto L8;
        r1 = true;
    L8:
        r3.close();
        return r1;
    L10:
        th = move-exception;
        r3.close();
        throw th;
    }

    private static boolean k(androidx.sqlite.db.j r2) {
        Cursor r3 = r2.X("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
        boolean r1 = false;
        if (r3.moveToFirst() == false) goto L8;
        if (r3.getInt(0) == 0) goto L8;
        r1 = true;
    L8:
        r3.close();
        return r1;
    L10:
        th = move-exception;
        r3.close();
        throw th;
    }

    private void l(androidx.sqlite.db.j r2) {
        i(r2);
        r2.J(q0.a(this.d));
    }

    @Override // androidx.sqlite.db.k.a
    public void b(androidx.sqlite.db.j r1) {
        super.b(r1);
    }

    @Override // androidx.sqlite.db.k.a
    public void d(androidx.sqlite.db.j r4) {
        boolean r0 = j(r4);
        this.c.a(r4);
        if (r0 == true) goto L9;
        b r1 = this.c.g(r4);
        if (r1.a == true) goto L9;
        throw new IllegalStateException("Pre-packaged database has an invalid schema: " + r1.b);
    L9:
        l(r4);
        this.c.c(r4);
    }

    @Override // androidx.sqlite.db.k.a
    public void e(androidx.sqlite.db.j r1, int r2, int r3) {
        g(r1, r2, r3);
    }

    @Override // androidx.sqlite.db.k.a
    public void f(androidx.sqlite.db.j r2) {
        super.f(r2);
        h(r2);
        this.c.d(r2);
        this.b = null;
    }

    @Override // androidx.sqlite.db.k.a
    public void g(androidx.sqlite.db.j r3, int r4, int r5) {
        n r0 = this.b;
        if (r0 == null) goto L15;
        List<androidx.room.migration.b> r1 = r0.d.c(r4, r5);
        if (r1 == null) goto L15;
        this.c.f(r3);
        Iterator<androidx.room.migration.b> r2 = r1.iterator();
    L8:
        if (r2.hasNext() == false) goto L10;
        r2.next().a(r3);
        goto L8
    L10:
        b r6 = this.c.g(r3);
        if (r6.a == false) goto L14;
        this.c.e(r3);
        l(r3);
        boolean r7 = true;
    L16:
        if (r7 == true) goto L24;
        n r8 = this.b;
        if (r8 == null) goto L23;
        if (r8.a(r4, r5) == true) goto L23;
        this.c.b(r3);
        this.c.a(r3);
        return;
    L23:
        throw new IllegalStateException("A migration from " + r4 + " to " + r5 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
    L24:
        return;
    L14:
        throw new IllegalStateException("Migration didn't properly handle: " + r6.b);
    L15:
        r7 = false;
        goto L16
    }
}
