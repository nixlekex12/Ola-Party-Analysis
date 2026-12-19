package androidx.room;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes.dex */
public abstract class RoomDatabase {

    @Deprecated
    protected volatile androidx.sqlite.db.j a;
    private Executor b;
    private Executor c;
    private androidx.sqlite.db.k d;
    private final v e;
    private boolean f;
    boolean g;

    @Nullable
    @RestrictTo
    @Deprecated
    protected List<b> h;

    @NonNull
    @RestrictTo
    protected Map<Class<? extends androidx.room.migration.a>, androidx.room.migration.a> i;
    private final ReentrantReadWriteLock j;

    @Nullable
    private androidx.room.a k;
    private final ThreadLocal<Integer> l;
    private final Map<String, Object> m;
    private final Map<Class<?>, Object> n;

    public static final enum JournalMode extends Enum<JournalMode> {
        private static final /* synthetic */ JournalMode[] $VALUES = null;
        public static final JournalMode AUTOMATIC = null;
        public static final JournalMode TRUNCATE = null;

        @RequiresApi
        public static final JournalMode WRITE_AHEAD_LOGGING = null;

        static {
            JournalMode r0 = new JournalMode("AUTOMATIC", 0);
            AUTOMATIC = r0;
            JournalMode r1 = new JournalMode("TRUNCATE", 1);
            TRUNCATE = r1;
            JournalMode r3 = new JournalMode("WRITE_AHEAD_LOGGING", 2);
            WRITE_AHEAD_LOGGING = r3;
            $VALUES = new JournalMode[]{r0, r1, r3};
        }

        private JournalMode(String r1, int r2) {
            super(r1, r2);
        }

        private static boolean isLowRamDevice(@NonNull ActivityManager r0) {
            return androidx.sqlite.db.c.b(r0);
        }

        public static JournalMode valueOf(String r1) {
            return (JournalMode) Enum.valueOf(JournalMode.class, r1);
        }

        public static JournalMode[] values() {
            return (JournalMode[]) $VALUES.clone();
        }

        JournalMode resolve(Context r2) {
            if (this == AUTOMATIC) goto L5;
            return this;
        L5:
            ActivityManager r3 = (ActivityManager) r2.getSystemService("activity");
            if (r3 == null) goto L12;
            if (isLowRamDevice(r3) == true) goto L12;
            return WRITE_AHEAD_LOGGING;
        L12:
            return TRUNCATE;
        }
    }

    public static class a<T extends RoomDatabase> {
        private final Class<T> a;
        private final String b;
        private final Context c;
        private ArrayList<b> d;
        private e e;
        private Executor f;
        private List<Object> g;
        private List<androidx.room.migration.a> h;
        private Executor i;
        private Executor j;
        private androidx.sqlite.db.k.c k;
        private boolean l;
        private JournalMode m;
        private Intent n;
        private boolean o;
        private boolean p;
        private long q;
        private TimeUnit r;
        private final c s;
        private Set<Integer> t;
        private Set<Integer> u;
        private String v;
        private File w;
        private Callable<InputStream> x;

        a(@NonNull Context r3, @NonNull Class<T> r4, @Nullable String r5) {
            this.q = -1;
            this.c = r3;
            this.a = r4;
            this.b = r5;
            this.m = JournalMode.AUTOMATIC;
            this.o = true;
            this.s = new c();
        }

        @NonNull
        public a<T> a(@NonNull b r2) {
            if (this.d != null) goto L5;
            this.d = new ArrayList();
        L5:
            this.d.add(r2);
            return this;
        }

        @NonNull
        public a<T> b(@NonNull androidx.room.migration.b... r6) {
            if (this.u != null) goto L5;
            this.u = new HashSet();
        L5:
            int r0 = r6.length;
            int r1 = 0;
        L6:
            if (r1 >= r0) goto L8;
            androidx.room.migration.b r2 = r6[r1];
            this.u.add(Integer.valueOf(r2.a));
            this.u.add(Integer.valueOf(r2.b));
            r1 = r1 + 1;
            goto L6
        L8:
            this.s.b(r6);
            return this;
        }

        @NonNull
        public a<T> c() {
            this.l = true;
            return this;
        }

        @NonNull
        @SuppressLint({"RestrictedApi"})
        public T d() {
            if (this.c == null) goto L78;
            if (this.a == null) goto L76;
            Executor r1 = this.i;
            if (r1 == null) goto L9;
        L12:
            if (r1 != null) goto L14;
        L16:
            if (r1 != null) goto L20;
            Executor r2 = this.j;
            if (r2 == null) goto L20;
        L11:
            this.i = r2;
        L20:
            Set<Integer> r3 = this.u;
            if (r3 != null) goto L23;
        L32:
            androidx.sqlite.db.k.c r4 = this.k;
            if (r4 != null) goto L35;
            r4 = new androidx.sqlite.db.framework.c();
        L35:
            long r5 = this.q;
            if (r5 > 0) goto L38;
        L42:
            String r6 = this.v;
            if (r6 != null) goto L49;
            if (this.w != null) goto L49;
            if (this.x != null) goto L49;
        L65:
            e r7 = this.e;
            if (r7 == null) goto L68;
            androidx.sqlite.db.k.c r8 = new i0(r4, r7, this.f);
        L69:
            Context r9 = this.c;
            n r10 = new n(r9, this.b, r8, this.s, this.d, this.l, this.m.resolve(r9), this.i, this.j, this.n, this.o, this.p, this.t, this.v, this.w, this.x, null, this.g, this.h);
            T r11 = (T) n0.b(this.a, "_Impl");
            r11.q(r10);
            return r11;
        L68:
            r8 = r4;
        L49:
            if (this.b == null) goto L74;
            int r12 = 0;
            if (r6 != null) goto L53;
            int r13 = 0;
        L54:
            File r14 = this.w;
            if (r14 != null) goto L57;
            int r15 = 0;
        L58:
            int r16 = r13 + r15;
            Callable<InputStream> r17 = this.x;
            if (r17 == null) goto L63;
            r12 = 1;
        L63:
            if ((r16 + r12) != 1) goto L72;
            r4 = new u0(r6, r14, r17, r4);
            goto L65
        L72:
            throw new IllegalArgumentException("More than one of createFromAsset(), createFromInputStream(), and createFromFile() were called on this Builder, but the database can only be created using one of the three configurations.");
        L57:
            r15 = 1;
            goto L58
        L53:
            r13 = 1;
            goto L54
        L74:
            throw new IllegalArgumentException("Cannot create from asset or file for an in-memory database.");
        L38:
            if (this.b == null) goto L41;
            r4 = new m(r4, new androidx.room.a(r5, this.r, this.j));
            goto L42
        L41:
            throw new IllegalArgumentException("Cannot create auto-closing database for an in-memory database.");
        L23:
            if (this.t == null) goto L32;
            Iterator<Integer> r18 = r3.iterator();
        L26:
            if (r18.hasNext() == false) goto L32;
            Integer r19 = r18.next();
            if (this.t.contains(r19) == false) goto L26;
            throw new IllegalArgumentException("Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: " + r19);
        L14:
            if (this.j != null) goto L16;
            this.j = r1;
            goto L20
        L9:
            if (this.j != null) goto L12;
            r2 = androidx.arch.core.executor.a.d();
            this.j = r2;
            goto L11
        L76:
            throw new IllegalArgumentException("Must provide an abstract class that extends RoomDatabase");
        L78:
            throw new IllegalArgumentException("Cannot provide null context for the database.");
        }

        @NonNull
        public a<T> e() {
            this.o = false;
            this.p = true;
            return this;
        }

        @NonNull
        public a<T> f(@Nullable androidx.sqlite.db.k.c r1) {
            this.k = r1;
            return this;
        }

        @NonNull
        public a<T> g(@NonNull Executor r1) {
            this.i = r1;
            return this;
        }
    }

    public static abstract class b {
        public b() {
        }

        public void a(@NonNull androidx.sqlite.db.j r1) {
        }

        public void b(@NonNull androidx.sqlite.db.j r1) {
        }

        public void c(@NonNull androidx.sqlite.db.j r1) {
        }
    }

    public static class c {
        private HashMap<Integer, TreeMap<Integer, androidx.room.migration.b>> a;

        public c() {
            this.a = new HashMap();
        }

        private void a(androidx.room.migration.b r6) {
            int r0 = r6.a;
            int r1 = r6.b;
            TreeMap<Integer, androidx.room.migration.b> r2 = this.a.get(Integer.valueOf(r0));
            if (r2 != null) goto L5;
            r2 = new TreeMap();
            this.a.put(Integer.valueOf(r0), r2);
        L5:
            androidx.room.migration.b r3 = r2.get(Integer.valueOf(r1));
            if (r3 == null) goto L8;
            Log.w("ROOM", "Overriding migration " + r3 + " with " + r6);
        L8:
            r2.put(Integer.valueOf(r1), r6);
        }

        private List<androidx.room.migration.b> d(List<androidx.room.migration.b> r7, boolean r8, int r9, int r10) {
        L2:
            if (r8 == false) goto L5;
            if (r9 >= r10) goto L28;
        L6:
            TreeMap<Integer, androidx.room.migration.b> r0 = this.a.get(Integer.valueOf(r9));
            if (r0 == null) goto L8;
            if (r8 == false) goto L11;
            Set<Integer> r2 = r0.descendingKeySet();
        L12:
            Iterator<Integer> r3 = r2.iterator();
        L13:
            boolean r4 = true;
            boolean r5 = false;
            if (r3.hasNext() == false) goto L25;
            int r6 = r3.next().intValue();
            if (r8 == false) goto L20;
            if (r6 > r10) goto L23;
            if (r6 <= r9) goto L23;
        L19:
            r5 = true;
        L23:
            if (r5 == false) goto L13;
            r7.add(r0.get(Integer.valueOf(r6)));
            r9 = r6;
        L26:
            if (r4 == true) goto L2;
            return null;
        L20:
            if (r6 < r10) goto L23;
            if (r6 >= r9) goto L23;
        L25:
            r4 = false;
            goto L26
        L11:
            r2 = r0.keySet();
            goto L12
        L8:
            return null;
        L28:
            return r7;
        L5:
            if (r9 <= r10) goto L28;
            goto L6
        }

        public void b(@NonNull androidx.room.migration.b... r4) {
            int r0 = r4.length;
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L5;
            a(r4[r1]);
            r1 = r1 + 1;
            goto L3
        }

        @Nullable
        public List<androidx.room.migration.b> c(int r3, int r4) {
            if (r3 == r4) goto L4;
            if (r4 <= r3) goto L7;
            boolean r0 = true;
        L9:
            return d(new ArrayList(), r0, r3, r4);
        L7:
            r0 = false;
            goto L9
        L4:
            return Collections.emptyList();
        }

        @NonNull
        public Map<Integer, Map<Integer, androidx.room.migration.b>> e() {
            return Collections.unmodifiableMap(this.a);
        }
    }

    public static abstract class d {
    }

    public interface e {
        void a(@NonNull String r1, @NonNull List<Object> r2);
    }

    public RoomDatabase() {
        this.j = new ReentrantReadWriteLock();
        this.l = new ThreadLocal();
        this.m = Collections.synchronizedMap(new HashMap());
        this.e = g();
        this.n = new HashMap();
        this.i = new HashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    private <T> T B(Class<T> r2, androidx.sqlite.db.k r3) {
        if (r2.isInstance(r3) == false) goto L6;
        return r3;
    L6:
        if ((r3 instanceof o) == true) goto L8;
        return null;
    L8:
        return (T) B(r2, ((o) r3).getDelegate());
    }

    public static /* synthetic */ Object a(RoomDatabase r0, androidx.sqlite.db.j r1) {
        return r0.w(r1);
    }

    public static /* synthetic */ Object b(RoomDatabase r0, androidx.sqlite.db.j r1) {
        return r0.x(r1);
    }

    private void r() {
        c();
        androidx.sqlite.db.j r0 = this.d.z();
        this.e.p(r0);
        if (r0.Z() == false) goto L5;
        r0.H();
        return;
    L5:
        r0.E();
    }

    private void s() {
        this.d.z().N();
        if (p() == true) goto L6;
        this.e.h();
        return;
    }

    private static boolean u() {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) goto L5;
        return true;
    L5:
        return false;
    }

    private /* synthetic */ Object w(androidx.sqlite.db.j r1) {
        r();
        return null;
    }

    private /* synthetic */ Object x(androidx.sqlite.db.j r1) {
        s();
        return null;
    }

    @Deprecated
    public void A() {
        this.d.z().L();
    }

    @RestrictTo
    public void c() {
        if (this.f == false) goto L6;
        return;
    L6:
        if (u() == true) goto L9;
        return;
    L9:
        throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
    }

    @RestrictTo
    public void d() {
        if (p() == false) goto L5;
        return;
    L5:
        if (this.l.get() != null) goto L8;
        return;
    L8:
        throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.");
    }

    @Deprecated
    public void e() {
        c();
        androidx.room.a r0 = this.k;
        if (r0 != null) goto L5;
        r();
        return;
    L5:
        r0.c(new o0(this));
    }

    public androidx.sqlite.db.n f(@NonNull String r2) {
        c();
        d();
        return this.d.z().U(r2);
    }

    @NonNull
    protected abstract v g();

    @NonNull
    protected abstract androidx.sqlite.db.k h(n r1);

    @Deprecated
    public void i() {
        androidx.room.a r0 = this.k;
        if (r0 != null) goto L5;
        s();
        return;
    L5:
        r0.c(new p0(this));
    }

    @NonNull
    @RestrictTo
    public List<androidx.room.migration.b> j(@NonNull Map<Class<? extends androidx.room.migration.a>, androidx.room.migration.a> r1) {
        return Collections.emptyList();
    }

    Lock k() {
        return this.j.readLock();
    }

    @NonNull
    public androidx.sqlite.db.k l() {
        return this.d;
    }

    @NonNull
    public Executor m() {
        return this.b;
    }

    @NonNull
    @RestrictTo
    public Set<Class<? extends androidx.room.migration.a>> n() {
        return Collections.emptySet();
    }

    @NonNull
    @RestrictTo
    protected Map<Class<?>, List<Class<?>>> o() {
        return Collections.emptyMap();
    }

    public boolean p() {
        return this.d.z().Y();
    }

    @CallSuper
    public void q(@NonNull n r11) {
        this.d = h(r11);
        Set<Class<? extends androidx.room.migration.a>> r0 = n();
        BitSet r1 = new BitSet();
        Iterator<Class<? extends androidx.room.migration.a>> r2 = r0.iterator();
    L3:
        int r3 = -1;
        if (r2.hasNext() == false) goto L15;
        Class<? extends androidx.room.migration.a> r4 = r2.next();
        int r5 = r11.g.size() - 1;
    L6:
        if (r5 < 0) goto L11;
        if (r4.isAssignableFrom(r11.g.get(r5).getClass()) == true) goto L9;
        r5 = r5 - 1;
        goto L6
    L9:
        r1.set(r5);
        r3 = r5;
    L11:
        if (r3 < 0) goto L14;
        this.i.put(r4, r11.g.get(r3));
        goto L3
    L14:
        throw new IllegalArgumentException("A required auto migration spec (" + r4.getCanonicalName() + ") is missing in the database configuration.");
    L15:
        int r6 = r11.g.size() - 1;
    L16:
        if (r6 < 0) goto L22;
        if (r1.get(r6) == false) goto L21;
        r6 = r6 - 1;
        goto L16
    L21:
        throw new IllegalArgumentException("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
    L22:
        Iterator<androidx.room.migration.b> r7 = j(this.i).iterator();
    L23:
        boolean r8 = false;
        if (r7.hasNext() == false) goto L28;
        androidx.room.migration.b r9 = r7.next();
        if (r11.d.e().containsKey(Integer.valueOf(r9.a)) == true) goto L23;
        r11.d.b(new androidx.room.migration.b[]{r9});
        goto L23
    L28:
        t0 r10 = (t0) B(t0.class, this.d);
        if (r10 == null) goto L31;
        r10.c(r11);
    L31:
        i r12 = (i) B(i.class, this.d);
        if (r12 == null) goto L35;
        androidx.room.a r13 = r12.a();
        this.k = r13;
        this.e.k(r13);
    L35:
        if (r11.i != JournalMode.WRITE_AHEAD_LOGGING) goto L37;
        r8 = true;
    L37:
        this.d.setWriteAheadLoggingEnabled(r8);
        this.h = r11.e;
        this.b = r11.j;
        this.c = new w0(r11.k);
        this.f = r11.h;
        this.g = r8;
        Intent r14 = r11.m;
        if (r14 == null) goto L40;
        this.e.l(r11.b, r11.c, r14);
    L40:
        Map<Class<?>, List<Class<?>>> r15 = o();
        BitSet r16 = new BitSet();
        Iterator<Map.Entry<Class<?>, List<Class<?>>>> r17 = r15.entrySet().iterator();
    L42:
        if (r17.hasNext() == false) goto L57;
        Map.Entry<Class<?>, List<Class<?>>> r18 = r17.next();
        Class<?> r19 = r18.getKey();
        Iterator<Class<?>> r20 = r18.getValue().iterator();
    L45:
        if (r20.hasNext() == false) goto L42;
        Class<?> r21 = r20.next();
        int r22 = r11.f.size() - 1;
    L47:
        if (r22 < 0) goto L52;
        if (r21.isAssignableFrom(r11.f.get(r22).getClass()) == true) goto L50;
        r22 = r22 - 1;
        goto L47
    L50:
        r16.set(r22);
    L53:
        if (r22 < 0) goto L56;
        this.n.put(r21, r11.f.get(r22));
        goto L45
    L56:
        throw new IllegalArgumentException("A required type converter (" + r21 + ") for " + r19.getCanonicalName() + " is missing in the database configuration.");
    L52:
        r22 = -1;
        goto L53
    L57:
        int r23 = r11.f.size() - 1;
    L58:
        if (r23 < 0) goto L64;
        if (r16.get(r23) == false) goto L63;
        r23 = r23 - 1;
        goto L58
    L63:
        throw new IllegalArgumentException("Unexpected type converter " + r11.f.get(r23) + ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.");
    }

    protected void t(@NonNull androidx.sqlite.db.j r2) {
        this.e.e(r2);
    }

    public boolean v() {
        androidx.room.a r0 = this.k;
        if (r0 != null) goto L5;
        androidx.sqlite.db.j r1 = this.a;
        if (r1 != null) goto L9;
    L11:
        return false;
    L9:
        if (r1.isOpen() == false) goto L11;
        return true;
    L5:
        return r0.g();
    }

    @NonNull
    public Cursor y(@NonNull androidx.sqlite.db.m r2) {
        return z(r2, null);
    }

    @NonNull
    public Cursor z(@NonNull androidx.sqlite.db.m r2, @Nullable CancellationSignal r3) {
        c();
        d();
        if (r3 == null) goto L7;
        return this.d.z().G(r2, r3);
    L7:
        return this.d.z().I(r2);
    }
}
