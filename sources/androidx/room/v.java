package androidx.room;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes.dex */
public class v {
    private static final String[] n = null;

    @NonNull
    final HashMap<String, Integer> a;
    final String[] b;

    @NonNull
    private Map<String, Set<String>> c;

    @Nullable
    androidx.room.a d;
    final RoomDatabase e;
    AtomicBoolean f;
    private volatile boolean g;
    volatile androidx.sqlite.db.n h;
    private b i;
    private final t j;

    @SuppressLint({"RestrictedApi"})
    @VisibleForTesting
    final androidx.arch.core.internal.b<c, d> k;
    private w l;

    @VisibleForTesting
    Runnable m;

    class a implements Runnable {
        final /* synthetic */ v a;

        a(v r1) {
            this.a = r1;
        }

        private Set<Integer> a() {
            HashSet r0 = new HashSet();
            Cursor r1 = this.a.e.y(new androidx.sqlite.db.a("SELECT * FROM room_table_modification_log WHERE invalidated = 1;"));
        L14:
        L11:
            th = move-exception;
            r1.close();
            throw th;
        L4:
            if (r1.moveToNext() == false) goto L7;
            r0.add(Integer.valueOf(r1.getInt(0)));     // Catch: Throwable -> L11
            goto L14
        L7:
            r1.close();
            if (r0.isEmpty() == true) goto L10;
            this.a.h.y();
        L10:
            return r0;
        }

        @Override // java.lang.Runnable
        public void run() {
            Lock r0 = this.a.e.k();
            r0.lock();
            Set<Integer> r1 = null;
        L30:
            th = move-exception;
            r0.unlock();
            androidx.room.a r2 = this.a.d;
            if (r2 == null) goto L57;
            r2.b();
        L57:
            throw th;
        L34:
            e = move-exception;
            Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e);     // Catch: Throwable -> L30
            r0.unlock();
            androidx.room.a r3 = this.a.d;
            if (r3 != null) goto L26;
        L39:
            if (r1 != null) goto L41;
            return;
        L41:
            if (r1.isEmpty() == true) goto L67;
            androidx.arch.core.internal.b<c, d> r4 = this.a.k;
            monitor-enter(r4);
            Iterator<Map.Entry<c, d>> r5 = this.a.k.iterator();     // Catch: Throwable -> L50
        L46:
            if (r5.hasNext() == false) goto L48;
            r5.next().getValue().a(r1);     // Catch: Throwable -> L50
            goto L46
        L48:
            monitor-exit(r4);     // Catch: Throwable -> L50
            return;
        L50:
            th = move-exception;
            throw th;
        L67:
            return;
        L26:
            r3.b();
            goto L39
        L4:
            if (this.a.d() == true) goto L10;
            r0.unlock();
            androidx.room.a r6 = this.a.d;
            if (r6 == null) goto L64;
            r6.b();
            return;
        L64:
            return;
        L10:
            if (this.a.f.compareAndSet(true, false) == true) goto L16;
            r0.unlock();
            androidx.room.a r7 = this.a.d;
            if (r7 == null) goto L65;
            r7.b();
            return;
        L65:
            return;
        L16:
            if (this.a.e.p() == false) goto L21;
            r0.unlock();
            androidx.room.a r8 = this.a.d;
            if (r8 == null) goto L66;
            r8.b();
            return;
        L66:
            return;
        L21:
            androidx.sqlite.db.j r9 = this.a.e.l().z();     // Catch: Throwable -> L30 SQLiteException -> L32 Throwable -> L34
            r9.H();     // Catch: Throwable -> L30 SQLiteException -> L32 Throwable -> L34
            r1 = a();     // Catch: Throwable -> L27
            r9.L();     // Catch: Throwable -> L27
            r9.N();     // Catch: Throwable -> L30 SQLiteException -> L32 Throwable -> L34
            r0.unlock();
            r3 = this.a.d;
            if (r3 == null) goto L39;
        L27:
            th = move-exception;
            r9.N();     // Catch: Throwable -> L30 SQLiteException -> L32 Throwable -> L34
            throw th;     // Catch: Throwable -> L30 SQLiteException -> L32 Throwable -> L34
        }
    }

    static class b {
        final long[] a;
        final boolean[] b;
        final int[] c;
        boolean d;
        boolean e;

        b(int r5) {
            long[] r0 = new long[r5];
            this.a = r0;
            boolean[] r1 = new boolean[r5];
            this.b = r1;
            this.c = new int[r5];
            Arrays.fill(r0, 0);
            Arrays.fill(r1, false);
        }

        @Nullable
        int[] a() {
            monitor-enter(this);
        L30:
            th = move-exception;
            throw th;
        L4:
            if (this.d == false) goto L28;
            if (this.e == true) goto L28;
            int r0 = this.a.length;     // Catch: Throwable -> L30
            int r2 = 0;
        L9:
            int r3 = 1;
            if (r2 >= r0) goto L24;
            if (this.a[r2] <= 0) goto L14;
            boolean r4 = true;
        L15:
            boolean[] r5 = this.b;     // Catch: Throwable -> L30
            if (r4 == r5[r2]) goto L22;
            int[] r6 = this.c;     // Catch: Throwable -> L30
            if (r4 == true) goto L21;
            r3 = 2;
        L21:
            r6[r2] = r3;     // Catch: Throwable -> L30
        L23:
            r5[r2] = r4;     // Catch: Throwable -> L30
            r2 = r2 + 1;     // Catch: Throwable -> L30
            goto L9
        L22:
            this.c[r2] = 0;     // Catch: Throwable -> L30
            goto L23
        L14:
            r4 = false;
            goto L15
        L24:
            this.e = true;     // Catch: Throwable -> L30
            this.d = false;     // Catch: Throwable -> L30
            int[] r1 = this.c;     // Catch: Throwable -> L30
            monitor-exit(this);     // Catch: Throwable -> L30
            return r1;
        L28:
            monitor-exit(this);     // Catch: Throwable -> L30
            return null;
        }

        boolean b(int... r10) {
            monitor-enter(this);
            int r0 = r10.length;     // Catch: Throwable -> L11
            int r1 = 0;
            boolean r2 = false;
        L4:
            if (r1 >= r0) goto L9;
            int r3 = r10[r1];     // Catch: Throwable -> L11
            long[] r4 = this.a;     // Catch: Throwable -> L11
            long r5 = r4[r3];     // Catch: Throwable -> L11
            r4[r3] = 1 + r5;     // Catch: Throwable -> L11
            if (r5 != 0) goto L8;
            this.d = true;     // Catch: Throwable -> L11
            r2 = true;
        L8:
            r1 = r1 + 1;     // Catch: Throwable -> L11
            goto L4
        L9:
            monitor-exit(this);     // Catch: Throwable -> L11
            return r2;
        L11:
            th = move-exception;
            throw th;
        }

        boolean c(int... r12) {
            monitor-enter(this);
            int r0 = r12.length;     // Catch: Throwable -> L11
            int r1 = 0;
            boolean r2 = false;
        L4:
            if (r1 >= r0) goto L9;
            int r3 = r12[r1];     // Catch: Throwable -> L11
            long[] r4 = this.a;     // Catch: Throwable -> L11
            long r5 = r4[r3];     // Catch: Throwable -> L11
            r4[r3] = r5 - 1;     // Catch: Throwable -> L11
            if (r5 != 1) goto L8;
            this.d = true;     // Catch: Throwable -> L11
            r2 = true;
        L8:
            r1 = r1 + 1;     // Catch: Throwable -> L11
            goto L4
        L9:
            monitor-exit(this);     // Catch: Throwable -> L11
            return r2;
        L11:
            th = move-exception;
            throw th;
        }

        void d() {
            monitor-enter(this);
            this.e = false;     // Catch: Throwable -> L7
            monitor-exit(this);     // Catch: Throwable -> L7
            return;
        L7:
            th = move-exception;
            throw th;
        }

        void e() {
            monitor-enter(this);
            Arrays.fill(this.b, false);     // Catch: Throwable -> L6
            this.d = true;     // Catch: Throwable -> L6
            monitor-exit(this);     // Catch: Throwable -> L6
            return;
        L6:
            th = move-exception;
            throw th;
        }
    }

    public static abstract class c {
        final String[] a;

        public c(@NonNull String[] r2) {
            this.a = (String[]) Arrays.copyOf(r2, r2.length);
        }

        boolean a() {
            return false;
        }

        public abstract void b(@NonNull Set<String> r1);
    }

    static class d {
        final int[] a;
        private final String[] b;
        final c c;
        private final Set<String> d;

        d(c r1, int[] r2, String[] r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
            if (r2.length != 1) goto L5;
            HashSet r4 = new HashSet();
            r4.add(r3[0]);
            Set<String> r5 = Collections.unmodifiableSet(r4);
        L6:
            this.d = r5;
            return;
        L5:
            r5 = null;
            goto L6
        }

        void a(Set<Integer> r5) {
            int r0 = this.a.length;
            Set<String> r1 = null;
            int r2 = 0;
        L3:
            if (r2 >= r0) goto L13;
            if (r5.contains(Integer.valueOf(this.a[r2])) == false) goto L12;
            if (r0 != 1) goto L9;
            r1 = this.d;
            goto L12
        L9:
            if (r1 != null) goto L11;
            r1 = new HashSet(r0);
        L11:
            r1.add(this.b[r2]);
        L12:
            r2 = r2 + 1;
            goto L3
        L13:
            if (r1 == null) goto L20;
            this.c.b(r1);
            return;
        }

        void b(String[] r12) {
            Set<String> r3 = null;
            if (this.b.length != 1) goto L10;
            int r0 = r12.length;
            int r2 = 0;
        L5:
            if (r2 >= r0) goto L22;
            if (r12[r2].equalsIgnoreCase(this.b[0]) == true) goto L8;
            r2 = r2 + 1;
            goto L5
        L8:
            r3 = this.d;
        L22:
            if (r3 == null) goto L31;
            this.c.b(r3);
            return;
        L31:
            return;
        L10:
            HashSet r1 = new HashSet();
            int r4 = r12.length;
            int r5 = 0;
        L11:
            if (r5 >= r4) goto L20;
            String r6 = r12[r5];
            String[] r7 = this.b;
            int r8 = r7.length;
            int r9 = 0;
        L13:
            if (r9 >= r8) goto L18;
            String r10 = r7[r9];
            if (r10.equalsIgnoreCase(r6) == true) goto L16;
            r9 = r9 + 1;
            goto L13
        L16:
            r1.add(r10);
        L18:
            r5 = r5 + 1;
            goto L11
        L20:
            if (r1.size() <= 0) goto L22;
            r3 = r1;
            goto L22
        }
    }

    static {
        n = new String[]{"UPDATE", "DELETE", "INSERT"};
    }

    @RestrictTo
    public v(RoomDatabase r5, Map<String, String> r6, Map<String, Set<String>> r7, String... r8) {
        int r1 = 0;
        this.f = new AtomicBoolean(false);
        this.g = false;
        this.k = new androidx.arch.core.internal.b();
        this.m = new a(this);
        this.e = r5;
        this.i = new b(r8.length);
        this.a = new HashMap();
        this.c = r7;
        this.j = new t(r5);
        int r9 = r8.length;
        this.b = new String[r9];
    L3:
        if (r1 >= r9) goto L9;
        String r10 = r8[r1];
        Locale r0 = Locale.US;
        String r11 = r10.toLowerCase(r0);
        this.a.put(r11, Integer.valueOf(r1));
        String r2 = r6.get(r8[r1]);
        if (r2 == null) goto L7;
        this.b[r1] = r2.toLowerCase(r0);
    L8:
        r1 = r1 + 1;
        goto L3
    L7:
        this.b[r1] = r11;
        goto L8
    L9:
        Iterator<Map.Entry<String, String>> r12 = r6.entrySet().iterator();
    L11:
        if (r12.hasNext() == false) goto L15;
        Map.Entry<String, String> r13 = r12.next();
        String r14 = r13.getValue();
        Locale r15 = Locale.US;
        String r16 = r14.toLowerCase(r15);
        if (this.a.containsKey(r16) == false) goto L11;
        String r17 = r13.getKey().toLowerCase(r15);
        HashMap<String, Integer> r18 = this.a;
        r18.put(r17, r18.get(r16));
        goto L11
    }

    private static void b(StringBuilder r2, String r3, String r4) {
        r2.append("`");
        r2.append("room_table_modification_trigger_");
        r2.append(r3);
        r2.append("_");
        r2.append(r4);
        r2.append("`");
    }

    private static void c(androidx.sqlite.db.j r1) {
        if (r1.Z() == false) goto L5;
        r1.H();
        return;
    L5:
        r1.E();
    }

    private String[] j(String[] r7) {
        HashSet r0 = new HashSet();
        int r1 = r7.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L10;
        String r3 = r7[r2];
        String r4 = r3.toLowerCase(Locale.US);
        if (this.c.containsKey(r4) == false) goto L7;
        r0.addAll(this.c.get(r4));
    L8:
        r2 = r2 + 1;
        goto L3
    L7:
        r0.add(r3);
        goto L8
    L10:
        return (String[]) r0.toArray(new String[r0.size()]);
    }

    private void m(androidx.sqlite.db.j r9, int r10) {
        r9.J("INSERT OR IGNORE INTO room_table_modification_log VALUES(" + r10 + ", 0)");
        String r0 = this.b[r10];
        StringBuilder r1 = new StringBuilder();
        String[] r2 = n;
        int r3 = r2.length;
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L5;
        String r6 = r2[r5];
        r1.setLength(0);
        r1.append("CREATE TEMP TRIGGER IF NOT EXISTS ");
        b(r1, r0, r6);
        r1.append(" AFTER ");
        r1.append(r6);
        r1.append(" ON `");
        r1.append(r0);
        r1.append("` BEGIN UPDATE ");
        r1.append("room_table_modification_log");
        r1.append(" SET ");
        r1.append("invalidated");
        r1.append(" = 1");
        r1.append(" WHERE ");
        r1.append("table_id");
        r1.append(" = ");
        r1.append(r10);
        r1.append(" AND ");
        r1.append("invalidated");
        r1.append(" = 0");
        r1.append("; END");
        r9.J(r1.toString());
        r5 = r5 + 1;
        goto L3
    }

    private void n(androidx.sqlite.db.j r8, int r9) {
        String r10 = this.b[r9];
        StringBuilder r0 = new StringBuilder();
        String[] r1 = n;
        int r2 = r1.length;
        int r4 = 0;
    L3:
        if (r4 >= r2) goto L5;
        String r5 = r1[r4];
        r0.setLength(0);
        r0.append("DROP TRIGGER IF EXISTS ");
        b(r0, r10, r5);
        r8.J(r0.toString());
        r4 = r4 + 1;
        goto L3
    }

    @SuppressLint({"RestrictedApi"})
    @WorkerThread
    public void a(@NonNull c r8) {
        String[] r0 = j(r8.a);
        int[] r1 = new int[r0.length];
        int r2 = r0.length;
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L9;
        Integer r4 = this.a.get(r0[r3].toLowerCase(Locale.US));
        if (r4 == null) goto L8;
        r1[r3] = r4.intValue();
        r3 = r3 + 1;
        goto L3
    L8:
        throw new IllegalArgumentException("There is no table with name " + r0[r3]);
    L9:
        d r5 = new d(r8, r1, r0);
        androidx.arch.core.internal.b<c, d> r6 = this.k;
        monitor-enter(r6);
        d r9 = this.k.f(r8, r5);     // Catch: Throwable -> L18
        monitor-exit(r6);     // Catch: Throwable -> L18
        if (r9 == null) goto L15;
        return;
    L15:
        if (this.i.b(r1) == false) goto L26;
        o();
        return;
    L26:
        return;
    L18:
        th = move-exception;
        throw th;
    }

    boolean d() {
        if (this.e.v() == true) goto L6;
        return false;
    L6:
        if (this.g == true) goto L9;
        this.e.l().z();
    L9:
        if (this.g == true) goto L12;
        Log.e("ROOM", "database is not initialized even though it is open");
        return false;
    L12:
        return true;
    }

    void e(androidx.sqlite.db.j r2) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.g == false) goto L8;
        Log.e("ROOM", "Invalidation tracker is initialized twice :/.");     // Catch: Throwable -> L11
        monitor-exit(this);     // Catch: Throwable -> L11
        return;
    L8:
        r2.J("PRAGMA temp_store = MEMORY;");     // Catch: Throwable -> L11
        r2.J("PRAGMA recursive_triggers='ON';");     // Catch: Throwable -> L11
        r2.J("CREATE TEMP TABLE room_table_modification_log(table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");     // Catch: Throwable -> L11
        p(r2);     // Catch: Throwable -> L11
        this.h = r2.U("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1 ");     // Catch: Throwable -> L11
        this.g = true;     // Catch: Throwable -> L11
        monitor-exit(this);     // Catch: Throwable -> L11
    }

    @RestrictTo
    @VisibleForTesting
    public void f(String... r5) {
        androidx.arch.core.internal.b<c, d> r0 = this.k;
        monitor-enter(r0);
        Iterator<Map.Entry<c, d>> r1 = this.k.iterator();     // Catch: Throwable -> L12
    L6:
        if (r1.hasNext() == false) goto L10;
        Map.Entry<c, d> r2 = r1.next();     // Catch: Throwable -> L12
        if (r2.getKey().a() == true) goto L6;
        r2.getValue().b(r5);     // Catch: Throwable -> L12
        goto L6
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    }

    void g() {
        monitor-enter(this);
        this.g = false;     // Catch: Throwable -> L7
        this.i.e();     // Catch: Throwable -> L7
        monitor-exit(this);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public void h() {
        if (this.f.compareAndSet(false, true) == false) goto L9;
        androidx.room.a r0 = this.d;
        if (r0 == null) goto L7;
        r0.e();
    L7:
        this.e.m().execute(this.m);
        return;
    }

    @SuppressLint({"RestrictedApi"})
    @WorkerThread
    public void i(@NonNull c r3) {
        androidx.arch.core.internal.b<c, d> r0 = this.k;
        monitor-enter(r0);
        d r4 = this.k.g(r3);     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        if (r4 != null) goto L8;
        return;
    L8:
        if (this.i.c(r4.a) == false) goto L17;
        o();
        return;
    L17:
        return;
    L11:
        th = move-exception;
        throw th;
    }

    void k(androidx.room.a r2) {
        this.d = r2;
        r2.h(new u(this));
    }

    void l(Context r8, String r9, Intent r10) {
        this.l = new w(r8, r9, r10, this, this.e.m());
    }

    void o() {
        if (this.e.v() == true) goto L5;
        return;
    L5:
        p(this.e.l().z());
    }

    void p(androidx.sqlite.db.j r7) {
        if (r7.Y() == false) goto L40;
        return;
    L40:
        Lock r0 = this.e.k();     // Catch: SQLiteException -> L31 Throwable -> L33
        r0.lock();     // Catch: SQLiteException -> L31 Throwable -> L33
        int[] r1 = this.i.a();     // Catch: Throwable -> L28
        if (r1 == null) goto L8;
        int r2 = r1.length;     // Catch: Throwable -> L28
        c(r7);     // Catch: Throwable -> L28
        int r3 = 0;
    L12:
        if (r3 >= r2) goto L21;
        int r4 = r1[r3];     // Catch: Throwable -> L25
        if (r4 != 1) goto L16;
        m(r7, r3);     // Catch: Throwable -> L25
    L20:
        r3 = r3 + 1;     // Catch: Throwable -> L25
        goto L12
    L16:
        if (r4 != 2) goto L20;
        n(r7, r3);     // Catch: Throwable -> L25
        goto L20
    L25:
        th = move-exception;
        r7.N();     // Catch: Throwable -> L28
        throw th;     // Catch: Throwable -> L28
    L21:
        r7.L();     // Catch: Throwable -> L25
        r7.N();     // Catch: Throwable -> L28
        this.i.d();     // Catch: Throwable -> L28
        r0.unlock();     // Catch: SQLiteException -> L31 Throwable -> L33
        goto L40
    L8:
        r0.unlock();     // Catch: SQLiteException -> L31 Throwable -> L33
        return;
    L28:
        th = move-exception;
        r0.unlock();     // Catch: SQLiteException -> L31 Throwable -> L33
        throw th;     // Catch: SQLiteException -> L31 Throwable -> L33
    L33:
        e = move-exception;
        Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e);
    }
}
