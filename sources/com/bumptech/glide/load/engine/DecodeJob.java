package com.bumptech.glide.load.engine;

import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.Registry;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
class DecodeJob<R> implements com.bumptech.glide.load.engine.e.a, Runnable, Comparable<DecodeJob<?>>, com.bumptech.glide.util.pool.a.f {
    private Thread A;
    private com.bumptech.glide.load.c B;
    private com.bumptech.glide.load.c C;
    private Object D;
    private DataSource E;
    private com.bumptech.glide.load.data.d<?> F;
    private volatile com.bumptech.glide.load.engine.e G;
    private volatile boolean H;
    private volatile boolean I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f835J;
    private final com.bumptech.glide.load.engine.f<R> a;
    private final List<Throwable> b;
    private final com.bumptech.glide.util.pool.c c;
    private final f d;
    private final androidx.core.util.e<DecodeJob<?>> f;
    private final e<?> g;
    private final g h;
    private com.bumptech.glide.e i;
    private com.bumptech.glide.load.c j;
    private Priority k;
    private l l;
    private int m;
    private int n;
    private h o;
    private com.bumptech.glide.load.f p;
    private b<R> q;
    private int r;
    private Stage s;
    private RunReason t;
    private long u;
    private double v;
    private double w;
    private ImageHeaderParser.ImageType x;
    private boolean y;
    private Object z;

    private static final enum RunReason extends Enum<RunReason> {
        private static final /* synthetic */ RunReason[] $VALUES = null;
        public static final RunReason DECODE_DATA = null;
        public static final RunReason INITIALIZE = null;
        public static final RunReason SWITCH_TO_SOURCE_SERVICE = null;

        static {
            RunReason r0 = new RunReason("INITIALIZE", 0);
            INITIALIZE = r0;
            RunReason r1 = new RunReason("SWITCH_TO_SOURCE_SERVICE", 1);
            SWITCH_TO_SOURCE_SERVICE = r1;
            RunReason r3 = new RunReason("DECODE_DATA", 2);
            DECODE_DATA = r3;
            $VALUES = new RunReason[]{r0, r1, r3};
        }

        private RunReason(String r1, int r2) {
            super(r1, r2);
        }

        public static RunReason valueOf(String r1) {
            return (RunReason) Enum.valueOf(RunReason.class, r1);
        }

        public static RunReason[] values() {
            return (RunReason[]) $VALUES.clone();
        }
    }

    private static final enum Stage extends Enum<Stage> {
        private static final /* synthetic */ Stage[] $VALUES = null;
        public static final Stage DATA_CACHE = null;
        public static final Stage ENCODE = null;
        public static final Stage FINISHED = null;
        public static final Stage INITIALIZE = null;
        public static final Stage RESOURCE_CACHE = null;
        public static final Stage SOURCE = null;

        static {
            Stage r0 = new Stage("INITIALIZE", 0);
            INITIALIZE = r0;
            Stage r1 = new Stage("RESOURCE_CACHE", 1);
            RESOURCE_CACHE = r1;
            Stage r3 = new Stage("DATA_CACHE", 2);
            DATA_CACHE = r3;
            Stage r5 = new Stage("SOURCE", 3);
            SOURCE = r5;
            Stage r7 = new Stage("ENCODE", 4);
            ENCODE = r7;
            Stage r9 = new Stage("FINISHED", 5);
            FINISHED = r9;
            $VALUES = new Stage[]{r0, r1, r3, r5, r7, r9};
        }

        private Stage(String r1, int r2) {
            super(r1, r2);
        }

        public static Stage valueOf(String r1) {
            return (Stage) Enum.valueOf(Stage.class, r1);
        }

        public static Stage[] values() {
            return (Stage[]) $VALUES.clone();
        }
    }

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;
        static final /* synthetic */ int[] b = null;
        static final /* synthetic */ int[] c = null;

        static {
            int[] r0 = new int[EncodeStrategy.values().length];
            c = r0;
            r0[EncodeStrategy.SOURCE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L18
        L28:
            c[EncodeStrategy.TRANSFORMED.ordinal()] = 2;     // Catch: NoSuchFieldError -> L19
        L6:
            int[] r2 = new int[Stage.values().length];
            b = r2;
            r2[Stage.RESOURCE_CACHE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L20
        L36:
            b[Stage.DATA_CACHE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L21
        L46:
            b[Stage.SOURCE.ordinal()] = 3;     // Catch: NoSuchFieldError -> L22
        L32:
            b[Stage.FINISHED.ordinal()] = 4;     // Catch: NoSuchFieldError -> L23
        L38:
            b[Stage.INITIALIZE.ordinal()] = 5;     // Catch: NoSuchFieldError -> L24
        L13:
            int[] r3 = new int[RunReason.values().length];
            a = r3;
            r3[RunReason.INITIALIZE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L25
        L42:
            a[RunReason.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L26
        L30:
            a[RunReason.DECODE_DATA.ordinal()] = 3;     // Catch: NoSuchFieldError -> L27
            return;
        }
    }

    interface b<R> {
        void c(GlideException r1);

        void d(t<R> r1, DataSource r2, boolean r3, s r4);

        void e(DecodeJob<?> r1);
    }

    private final class c<Z> implements com.bumptech.glide.load.engine.g.a<Z> {
        private final DataSource a;
        final /* synthetic */ DecodeJob b;

        c(DecodeJob r1, DataSource r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.bumptech.glide.load.engine.g.a
        @NonNull
        public t<Z> a(@NonNull t<Z> r3) {
            return this.b.A(this.a, r3);
        }
    }

    private final class d implements com.bumptech.glide.load.engine.g.b {
        final /* synthetic */ DecodeJob a;

        private d(DecodeJob r1) {
            this.a = r1;
        }

        /* synthetic */ d(DecodeJob r1, a r2) {
            this(r1);
        }

        @Override // com.bumptech.glide.load.engine.g.b
        public void a(ImageHeaderParser.ImageType r2) {
            DecodeJob.a(this.a, r2);
        }
    }

    private static class e<Z> {
        private com.bumptech.glide.load.c a;
        private com.bumptech.glide.load.h<Z> b;
        private r<Z> c;

        e() {
        }

        void a() {
            this.a = null;
            this.b = null;
            this.c = null;
        }

        void b(f r5, com.bumptech.glide.load.f r6) {
            com.bumptech.glide.util.pool.b.a("DecodeJob.encode");
            r5.a().a(this.a, new com.bumptech.glide.load.engine.d(this.b, this.c, r6));     // Catch: Throwable -> L6
            this.c.g();
            com.bumptech.glide.util.pool.b.e();
            return;
        L6:
            th = move-exception;
            this.c.g();
            com.bumptech.glide.util.pool.b.e();
            throw th;
        }

        boolean c() {
            if (this.c == null) goto L5;
            return true;
        L5:
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        <X> void d(com.bumptech.glide.load.c r1, com.bumptech.glide.load.h<X> r2, r<X> r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }
    }

    interface f {
        com.bumptech.glide.load.engine.cache.a a();
    }

    private static class g {
        private boolean a;
        private boolean b;
        private boolean c;

        g() {
        }

        private boolean a(boolean r2) {
            if (this.c == true) goto L8;
            if (r2 == true) goto L8;
            if (this.b == true) goto L8;
        L10:
            return false;
        L8:
            if (this.a == false) goto L10;
            return true;
        }

        synchronized boolean b() {
            monitor-enter(this);
            this.b = true;     // Catch: Throwable -> L7
            boolean r0 = a(false);     // Catch: Throwable -> L7
            monitor-exit(this);
            return r0;
        L7:
            th = move-exception;
            throw th;
        }

        synchronized boolean c() {
            monitor-enter(this);
            this.c = true;     // Catch: Throwable -> L7
            boolean r0 = a(false);     // Catch: Throwable -> L7
            monitor-exit(this);
            return r0;
        L7:
            th = move-exception;
            throw th;
        }

        synchronized boolean d(boolean r2) {
            monitor-enter(this);
            this.a = true;     // Catch: Throwable -> L7
            boolean r3 = a(r2);     // Catch: Throwable -> L7
            monitor-exit(this);
            return r3;
        L7:
            th = move-exception;
            throw th;
        }

        synchronized void e() {
            monitor-enter(this);
            this.b = false;     // Catch: Throwable -> L7
            this.a = false;     // Catch: Throwable -> L7
            this.c = false;     // Catch: Throwable -> L7
            monitor-exit(this);
            return;
        L7:
            th = move-exception;
            throw th;
        }
    }

    DecodeJob(f r2, androidx.core.util.e<DecodeJob<?>> r3) {
        this.a = new com.bumptech.glide.load.engine.f();
        this.b = new ArrayList();
        this.c = com.bumptech.glide.util.pool.c.a();
        this.g = new e();
        this.h = new g();
        this.d = r2;
        this.f = r3;
    }

    private void C() {
        this.h.e();
        this.g.a();
        this.a.a();
        this.H = false;
        this.i = null;
        this.j = null;
        this.p = null;
        this.k = null;
        this.l = null;
        this.q = null;
        this.s = null;
        this.G = null;
        this.A = null;
        this.B = null;
        this.D = null;
        this.E = null;
        this.F = null;
        this.u = 0;
        this.v = 0.0d;
        this.x = null;
        this.w = 0.0d;
        this.I = false;
        this.z = null;
        this.b.clear();
        this.f.b(this);
    }

    private void D() {
        this.A = Thread.currentThread();
        this.u = com.bumptech.glide.util.g.b();
        boolean r0 = false;
    L4:
        if (this.I == true) goto L14;
        if (this.G == null) goto L14;
        r0 = this.G.a();
        if (r0 == true) goto L14;
        this.s = p(this.s);
        this.G = o();
        if (this.s != Stage.SOURCE) goto L4;
        c();
        return;
    L14:
        if (this.s != Stage.FINISHED) goto L16;
    L17:
        if (r0 == true) goto L26;
        x();
        return;
    L26:
        return;
    L16:
        if (this.I == true) goto L17;
    }

    private <Data, ResourceType> t<R> E(Data r8, DataSource r9, q<Data, ResourceType, R> r10) throws GlideException {
        com.bumptech.glide.load.f r2 = q(r9);
        com.bumptech.glide.load.data.e<Data> r11 = this.i.i().l(r8);
        t<R> r12 = r10.a(r11, r2, this.m, this.n, new c(this, r9), new d(this, null));     // Catch: Throwable -> L6
        r11.b();
        return r12;
    L6:
        th = move-exception;
        r11.b();
        throw th;
    }

    private void F() {
        int r0 = a.a[this.t.ordinal()];
        if (r0 != 1) goto L5;
        this.s = p(Stage.INITIALIZE);
        this.G = o();
    L12:
        D();
        return;
    L5:
        if (r0 == 2) goto L12;
        if (r0 != 3) goto L10;
        i();
        return;
    L10:
        throw new IllegalStateException("Unrecognized run reason: " + this.t);
    }

    private void G() {
        this.c.c();
        if (this.H == true) goto L5;
        this.H = true;
        return;
    L5:
        if (this.b.isEmpty() == false) goto L7;
        Throwable r0 = null;
    L9:
        throw new IllegalStateException("Already notified", r0);
    L7:
        List<Throwable> r1 = this.b;
        r0 = r1.get(r1.size() - 1);
        goto L9
    }

    static /* synthetic */ ImageHeaderParser.ImageType a(DecodeJob r0, ImageHeaderParser.ImageType r1) {
        r0.x = r1;
        return r1;
    }

    private <Data> t<R> g(com.bumptech.glide.load.data.d<?> r5, Data r6, DataSource r7) throws GlideException {
        if (r6 != null) goto L13;
        r5.b();
        return null;
    L13:
        long r0 = com.bumptech.glide.util.g.b();     // Catch: Throwable -> L10
        t<R> r8 = h(r6, r7);     // Catch: Throwable -> L10
        this.w = com.bumptech.glide.util.g.a(r0);     // Catch: Throwable -> L10
        if (com.bumptech.glide.util.m.u("DecodeJob", 2) == false) goto L8;
        t("Decoded result " + r8, r0);     // Catch: Throwable -> L10
    L8:
        r5.b();
        return r8;
    L10:
        th = move-exception;
        r5.b();
        throw th;
    }

    private <Data> t<R> h(Data r3, DataSource r4) throws GlideException {
        return E(r3, r4, this.a.h(r3.getClass()));
    }

    private void i() {
        if (com.bumptech.glide.util.m.u("DecodeJob", 2) == false) goto L5;
        u("Retrieved data", this.u, "data: " + this.D + ", cache key: " + this.B + ", fetcher: " + this.F);
    L5:
        this.v = com.bumptech.glide.util.g.a(this.u);
        t<R> r0 = null;
        r0 = g(this.F, this.D, this.E);     // Catch: GlideException -> L8
    L10:
        if (r0 == null) goto L12;
        w(r0, this.E, this.f835J);
        return;
    L12:
        D();
        return;
    L8:
        e = move-exception;
        e.setLoggingDetails(this.C, this.E);
        this.b.add(e);
        goto L10
    }

    private com.bumptech.glide.load.engine.e o() {
        int r0 = a.b[this.s.ordinal()];
        if (r0 == 1) goto L19;
        if (r0 == 2) goto L17;
        if (r0 == 3) goto L15;
        if (r0 != 4) goto L13;
        return null;
    L13:
        throw new IllegalStateException("Unrecognized stage: " + this.s);
    L15:
        return new x(this.a, this);
    L17:
        return new com.bumptech.glide.load.engine.b(this.a, this);
    L19:
        return new u(this.a, this);
    }

    private Stage p(Stage r4) {
        int r0 = a.b[r4.ordinal()];
        if (r0 == 1) goto L27;
        if (r0 == 2) goto L22;
        if (r0 == 3) goto L20;
        if (r0 == 4) goto L20;
        if (r0 != 5) goto L18;
        if (this.o.b() == false) goto L16;
        return Stage.RESOURCE_CACHE;
    L16:
        return p(Stage.RESOURCE_CACHE);
    L18:
        throw new IllegalArgumentException("Unrecognized stage: " + r4);
    L20:
        return Stage.FINISHED;
    L22:
        if (this.y == false) goto L25;
        return Stage.FINISHED;
    L25:
        return Stage.SOURCE;
    L27:
        if (this.o.a() == false) goto L30;
        return Stage.DATA_CACHE;
    L30:
        return p(Stage.DATA_CACHE);
    }

    @NonNull
    private com.bumptech.glide.load.f q(DataSource r4) {
        com.bumptech.glide.load.f r0 = this.p;
        if (Build.VERSION.SDK_INT >= 26) goto L6;
        return r0;
    L6:
        if (r4 != DataSource.RESOURCE_DISK_CACHE) goto L8;
    L11:
        boolean r5 = true;
    L12:
        com.bumptech.glide.load.e<Boolean> r1 = com.bumptech.glide.load.resource.bitmap.l.j;
        Boolean r2 = (Boolean) r0.c(r1);
        if (r2 != null) goto L15;
    L18:
        com.bumptech.glide.load.f r3 = new com.bumptech.glide.load.f();
        r3.d(this.p);
        r3.e(r1, Boolean.valueOf(r5));
        return r3;
    L15:
        if (r2.booleanValue() == false) goto L17;
        if (r5 == false) goto L18;
    L17:
        return r0;
    L8:
        if (this.a.x() == true) goto L11;
        r5 = false;
        goto L12
    }

    private int r() {
        return this.k.ordinal();
    }

    private void t(String r2, long r3) {
        u(r2, r3, null);
    }

    private void u(String r2, long r3, String r5) {
        StringBuilder r0 = new StringBuilder();
        r0.append(r2);
        r0.append(" in ");
        r0.append(com.bumptech.glide.util.g.a(r3));
        r0.append(", load key: ");
        r0.append(this.l);
        if (r5 == null) goto L5;
        String r4 = ", " + r5;
    L6:
        r0.append(r4);
        r0.append(", thread: ");
        r0.append(Thread.currentThread().getName());
        Log.v("DecodeJob", r0.toString());
        return;
    L5:
        r4 = "";
        goto L6
    }

    private void v(t<R> r9, DataSource r10, boolean r11) {
        G();
        this.q.d(r9, r10, r11, new s(this.w, this.v, this.x));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void w(t<R> r3, DataSource r4, boolean r5) {
        com.bumptech.glide.util.pool.b.a("DecodeJob.notifyEncodeAndRelease");
    L22:
        th = move-exception;
        com.bumptech.glide.util.pool.b.e();
        throw th;
    L4:
        if ((r3 instanceof o) == false) goto L6;
        ((o) r3).initialize();     // Catch: Throwable -> L22
    L6:
        r r0 = 0;
        if (this.g.c() == false) goto L9;
        r3 = r.d(r3);     // Catch: Throwable -> L22
        r0 = r3;
    L9:
        v(r3, r4, r5);     // Catch: Throwable -> L22
        this.s = Stage.ENCODE;     // Catch: Throwable -> L22
    L18:
        th = move-exception;
        if (r0 == 0) goto L21;
        r0.g();     // Catch: Throwable -> L22
    L21:
        throw th;     // Catch: Throwable -> L22
    L11:
        if (this.g.c() == false) goto L13;
        this.g.b(this.d, this.p);     // Catch: Throwable -> L18
    L13:
        if (r0 == 0) goto L15;
        r0.g();     // Catch: Throwable -> L22
    L15:
        y();     // Catch: Throwable -> L22
        com.bumptech.glide.util.pool.b.e();
    }

    private void x() {
        G();
        GlideException r0 = new GlideException("Failed to load resource", new ArrayList(this.b));
        this.q.c(r0);
        z();
    }

    private void y() {
        if (this.h.b() == false) goto L6;
        C();
        return;
    }

    private void z() {
        if (this.h.c() == false) goto L6;
        C();
        return;
    }

    @NonNull
    <Z> t<Z> A(DataSource r12, @NonNull t<Z> r13) {
        Class<?> r8 = r13.get().getClass();
        com.bumptech.glide.load.h<Z> r1 = null;
        if (r12 == DataSource.RESOURCE_DISK_CACHE) goto L5;
        com.bumptech.glide.load.i<Z> r0 = this.a.s(r8);
        com.bumptech.glide.load.i<Z> r7 = r0;
        t<Z> r2 = r0.a(this.i, r13, this.m, this.n);
    L7:
        if (r13.equals(r2) == true) goto L10;
        r13.a();
    L10:
        if (this.a.w(r2) == false) goto L12;
        r1 = this.a.n(r2);
        EncodeStrategy r14 = r1.b(this.p);
    L13:
        com.bumptech.glide.load.h r10 = r1;
        if (this.o.d(!this.a.y(this.B), r12, r14) == false) goto L27;
        if (r10 == null) goto L26;
        int r15 = a.c[r14.ordinal()];
        if (r15 != 1) goto L19;
        com.bumptech.glide.load.c r16 = new com.bumptech.glide.load.engine.c(this.B, this.j);
    L24:
        r r3 = r.d(r2);
        this.g.d(r16, r10, r3);
        return r3;
    L19:
        if (r15 != 2) goto L22;
        r16 = new v(this.a.b(), this.B, this.j, this.m, this.n, r7, r8, this.p);
        goto L24
    L22:
        throw new IllegalArgumentException("Unknown strategy: " + r14);
    L26:
        throw new Registry.NoResultEncoderAvailableException(r2.get().getClass());
    L27:
        return r2;
    L12:
        r14 = EncodeStrategy.NONE;
        goto L13
    L5:
        r2 = r13;
        r7 = null;
        goto L7
    }

    void B(boolean r2) {
        if (this.h.d(r2) == false) goto L6;
        C();
        return;
    }

    boolean H() {
        Stage r0 = p(Stage.INITIALIZE);
        if (r0 != Stage.RESOURCE_CACHE) goto L5;
    L8:
        return true;
    L5:
        if (r0 == Stage.DATA_CACHE) goto L8;
        return false;
    }

    @Override // com.bumptech.glide.load.engine.e.a
    public void b(com.bumptech.glide.load.c r3, Exception r4, com.bumptech.glide.load.data.d<?> r5, DataSource r6) {
        r5.b();
        GlideException r0 = new GlideException("Fetching data failed", r4);
        r0.setLoggingDetails(r3, r6, r5.a());
        this.b.add(r0);
        if (Thread.currentThread() == this.A) goto L5;
        this.t = RunReason.SWITCH_TO_SOURCE_SERVICE;
        this.q.e(this);
        return;
    L5:
        D();
    }

    @Override // com.bumptech.glide.load.engine.e.a
    public void c() {
        this.t = RunReason.SWITCH_TO_SOURCE_SERVICE;
        this.q.e(this);
    }

    public void cancel() {
        this.I = true;
        com.bumptech.glide.load.engine.e r0 = this.G;
        if (r0 == null) goto L6;
        r0.cancel();
        return;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(@NonNull DecodeJob<?> r1) {
        return e(r1);
    }

    @Override // com.bumptech.glide.load.engine.e.a
    public void d(com.bumptech.glide.load.c r1, Object r2, com.bumptech.glide.load.data.d<?> r3, DataSource r4, com.bumptech.glide.load.c r5) {
        this.B = r1;
        this.D = r2;
        this.F = r3;
        this.E = r4;
        this.C = r5;
        boolean r6 = false;
        if (r1 == this.a.c().get(0)) goto L5;
        r6 = true;
    L5:
        this.f835J = r6;
        if (Thread.currentThread() == this.A) goto L8;
        this.t = RunReason.DECODE_DATA;
        this.q.e(this);
        return;
    L8:
        com.bumptech.glide.util.pool.b.a("DecodeJob.decodeFromRetrievedData");
        i();     // Catch: Throwable -> L12
        com.bumptech.glide.util.pool.b.e();
        return;
    L12:
        th = move-exception;
        com.bumptech.glide.util.pool.b.e();
        throw th;
    }

    public int e(@NonNull DecodeJob<?> r3) {
        int r0 = r() - r3.r();
        if (r0 == 0) goto L5;
        return r0;
    L5:
        return this.r - r3.r;
    }

    @Override // com.bumptech.glide.util.pool.a.f
    @NonNull
    public com.bumptech.glide.util.pool.c f() {
        return this.c;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.bumptech.glide.util.pool.b.c("DecodeJob#run(reason=%s, model=%s)", this.t, this.z);
        com.bumptech.glide.load.data.d<?> r0 = this.F;
    L25:
        th = move-exception;
        if (r0 == null) goto L28;
        r0.b();
    L28:
        com.bumptech.glide.util.pool.b.e();
        throw th;
    L23:
        e = move-exception;
        throw e;     // Catch: Throwable -> L25
    L15:
        th = move-exception;
        com.bumptech.glide.util.m.u("DecodeJob", 3);     // Catch: Throwable -> L25
        if (this.s == Stage.ENCODE) goto L20;
        this.b.add(th);     // Catch: Throwable -> L25
        x();     // Catch: Throwable -> L25
    L20:
        if (this.I == true) goto L22;
        throw th;     // Catch: Throwable -> L25
    L22:
        throw th;     // Catch: Throwable -> L25
    L4:
        if (this.I == false) goto L10;
        x();     // Catch: Throwable -> L15 CallbackException -> L23
        if (r0 == null) goto L8;
        r0.b();
    L8:
        com.bumptech.glide.util.pool.b.e();
        return;
    L10:
        F();     // Catch: Throwable -> L15 CallbackException -> L23
        if (r0 == null) goto L13;
        r0.b();
    L13:
        com.bumptech.glide.util.pool.b.e();
    }

    DecodeJob<R> s(com.bumptech.glide.e r17, Object r18, l r19, com.bumptech.glide.load.c r20, int r21, int r22, Class<?> r23, Class<R> r24, Priority r25, h r26, Map<Class<?>, com.bumptech.glide.load.i<?>> r27, boolean r28, boolean r29, boolean r30, com.bumptech.glide.load.f r31, b<R> r32, int r33) {
        this.a.v(r17, r18, r20, r21, r22, r26, r23, r24, r25, r31, r27, r28, r29, this.d);
        this.i = r17;
        this.j = r20;
        this.k = r25;
        this.l = r19;
        this.m = r21;
        this.n = r22;
        this.o = r26;
        this.y = r30;
        this.p = r31;
        this.q = r32;
        this.r = r33;
        this.t = RunReason.INITIALIZE;
        this.z = r18;
        return this;
    }
}
