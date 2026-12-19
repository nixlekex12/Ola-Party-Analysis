package androidx.databinding;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.u;
import com.huawei.hms.api.ConnectionResult;
import com.live.party.R;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class ViewDataBinding extends androidx.databinding.a implements androidx.viewbinding.a {
    static int q = 0;
    private static final int r = 8;
    private static final boolean s = false;
    private static final androidx.databinding.d t = null;
    private static final androidx.databinding.d u = null;
    private static final androidx.databinding.d v = null;
    private static final androidx.databinding.d w = null;
    private static final androidx.databinding.c.a<n, ViewDataBinding, Void> x = null;
    private static final ReferenceQueue<ViewDataBinding> y = null;
    private static final View.OnAttachStateChangeListener z = null;
    private final Runnable a;
    private boolean b;
    private boolean c;
    private q[] d;
    private final View f;
    private androidx.databinding.c<n, ViewDataBinding, Void> g;
    private boolean h;
    private Choreographer i;
    private final Choreographer.FrameCallback j;
    private Handler k;
    protected final androidx.databinding.f l;
    private ViewDataBinding m;
    private androidx.lifecycle.n n;
    private boolean o;

    @RestrictTo
    protected boolean p;

    static class OnStartListener implements androidx.lifecycle.m {
        final WeakReference<ViewDataBinding> a;

        @OnLifecycleEvent(Lifecycle.Event.ON_START)
        public void onStart() {
            ViewDataBinding r0 = this.a.get();
            if (r0 == null) goto L6;
            r0.p();
            return;
        }
    }

    class a implements androidx.databinding.d {
        a() {
        }

        @Override // androidx.databinding.d
        public q a(ViewDataBinding r2, int r3, ReferenceQueue<ViewDataBinding> r4) {
            return new m(r2, r3, r4).f();
        }
    }

    class b implements androidx.databinding.d {
        b() {
        }

        @Override // androidx.databinding.d
        public q a(ViewDataBinding r2, int r3, ReferenceQueue<ViewDataBinding> r4) {
            return new k(r2, r3, r4).j();
        }
    }

    class c implements androidx.databinding.d {
        c() {
        }

        @Override // androidx.databinding.d
        public q a(ViewDataBinding r2, int r3, ReferenceQueue<ViewDataBinding> r4) {
            return new l(r2, r3, r4).e();
        }
    }

    class d implements androidx.databinding.d {
        d() {
        }

        @Override // androidx.databinding.d
        public q a(ViewDataBinding r2, int r3, ReferenceQueue<ViewDataBinding> r4) {
            return new j(r2, r3, r4).f();
        }
    }

    class e extends androidx.databinding.c.a<n, ViewDataBinding, Void> {
        e() {
        }

        @Override // androidx.databinding.c.a
        public /* bridge */ /* synthetic */ void a(n r1, ViewDataBinding r2, int r3, Void r4) {
            b(r1, r2, r3, r4);
        }

        public void b(n r1, ViewDataBinding r2, int r3, Void r4) {
            if (r3 == 1) goto L12;
            if (r3 != 2) goto L7;
            r1.b(r2);
            return;
        L7:
            if (r3 != 3) goto L18;
            r1.a(r2);
            return;
        L18:
            return;
        L12:
            if (r1.c(r2) == true) goto L17;
            ViewDataBinding.a(r2, true);
            return;
        }
    }

    class f implements View.OnAttachStateChangeListener {
        f() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        @TargetApi(ConnectionResult.SERVICE_MISSING_PERMISSION)
        public void onViewAttachedToWindow(View r2) {
            ViewDataBinding.b(ViewDataBinding.s(r2)).run();
            r2.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View r1) {
        }
    }

    class g implements Runnable {
        final /* synthetic */ ViewDataBinding a;

        g(ViewDataBinding r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            monitor-enter(this);
            ViewDataBinding.h(this.a, false);     // Catch: Throwable -> L11
            monitor-exit(this);     // Catch: Throwable -> L11
            ViewDataBinding.i();
            if (ViewDataBinding.j(this.a).isAttachedToWindow() == true) goto L9;
            ViewDataBinding.j(this.a).removeOnAttachStateChangeListener(ViewDataBinding.k());
            ViewDataBinding.j(this.a).addOnAttachStateChangeListener(ViewDataBinding.k());
            return;
        L9:
            this.a.p();
            return;
        L11:
            th = move-exception;
            throw th;
        }
    }

    class h implements Choreographer.FrameCallback {
        final /* synthetic */ ViewDataBinding a;

        h(ViewDataBinding r1) {
            this.a = r1;
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long r1) {
            ViewDataBinding.b(this.a).run();
        }
    }

    protected static class i {
        public final String[][] a;
        public final int[][] b;
        public final int[][] c;

        public i(int r2) {
            this.a = new String[r2][];
            this.b = new int[r2][];
            this.c = new int[r2][];
        }

        public void a(int r2, String[] r3, int[] r4, int[] r5) {
            this.a[r2] = r3;
            this.b[r2] = r4;
            this.c[r2] = r5;
        }
    }

    private static class j implements u, androidx.databinding.m<LiveData<?>> {
        final q<LiveData<?>> a;

        @Nullable
        WeakReference<androidx.lifecycle.n> b;

        public j(ViewDataBinding r2, int r3, ReferenceQueue<ViewDataBinding> r4) {
            this.a = new q(r2, r3, this, r4);
        }

        @Nullable
        private androidx.lifecycle.n e() {
            WeakReference<androidx.lifecycle.n> r0 = this.b;
            if (r0 != null) goto L7;
            return null;
        L7:
            return r0.get();
        }

        public void a(LiveData<?> r2) {
            androidx.lifecycle.n r0 = e();
            if (r0 == null) goto L6;
            r2.j(r0, this);
            return;
        }

        @Override // androidx.databinding.m
        public void b(@Nullable androidx.lifecycle.n r3) {
            androidx.lifecycle.n r0 = e();
            LiveData<?> r1 = this.a.b();
            if (r1 == null) goto L8;
            if (r0 == null) goto L6;
            r1.o(this);
        L6:
            if (r3 == null) goto L8;
            r1.j(r3, this);
        L8:
            if (r3 == null) goto L11;
            this.b = new WeakReference(r3);
            return;
        }

        @Override // androidx.databinding.m
        public /* bridge */ /* synthetic */ void c(LiveData<?> r1) {
            g(r1);
        }

        @Override // androidx.databinding.m
        public /* bridge */ /* synthetic */ void d(LiveData<?> r1) {
            a(r1);
        }

        public q<LiveData<?>> f() {
            return this.a;
        }

        public void g(LiveData<?> r1) {
            r1.o(this);
        }

        @Override // androidx.lifecycle.u
        public void onChanged(@Nullable Object r4) {
            ViewDataBinding r5 = this.a.a();
            if (r5 == null) goto L6;
            q<LiveData<?>> r0 = this.a;
            r5.t(r0.b, r0.b(), 0);
            return;
        }
    }

    private static class k extends androidx.databinding.k.a implements androidx.databinding.m<androidx.databinding.k> {
        final q<androidx.databinding.k> a;

        public k(ViewDataBinding r2, int r3, ReferenceQueue<ViewDataBinding> r4) {
            this.a = new q(r2, r3, this, r4);
        }

        @Override // androidx.databinding.k.a
        public void a(androidx.databinding.k r4) {
            ViewDataBinding r0 = this.a.a();
            if (r0 != null) goto L5;
            return;
        L5:
            androidx.databinding.k r1 = this.a.b();
            if (r1 == r4) goto L8;
            return;
        L8:
            r0.t(this.a.b, r1, 0);
        }

        @Override // androidx.databinding.m
        public void b(androidx.lifecycle.n r1) {
        }

        @Override // androidx.databinding.m
        public /* bridge */ /* synthetic */ void c(androidx.databinding.k r1) {
            k(r1);
        }

        @Override // androidx.databinding.m
        public /* bridge */ /* synthetic */ void d(androidx.databinding.k r1) {
            i(r1);
        }

        @Override // androidx.databinding.k.a
        public void e(androidx.databinding.k r1, int r2, int r3) {
            a(r1);
        }

        @Override // androidx.databinding.k.a
        public void f(androidx.databinding.k r1, int r2, int r3) {
            a(r1);
        }

        @Override // androidx.databinding.k.a
        public void g(androidx.databinding.k r1, int r2, int r3, int r4) {
            a(r1);
        }

        @Override // androidx.databinding.k.a
        public void h(androidx.databinding.k r1, int r2, int r3) {
            a(r1);
        }

        public void i(androidx.databinding.k r1) {
            r1.addOnListChangedCallback(this);
        }

        public q<androidx.databinding.k> j() {
            return this.a;
        }

        public void k(androidx.databinding.k r1) {
            r1.removeOnListChangedCallback(this);
        }
    }

    private static class l extends androidx.databinding.l.a implements androidx.databinding.m<androidx.databinding.l> {
        final q<androidx.databinding.l> a;

        public l(ViewDataBinding r2, int r3, ReferenceQueue<ViewDataBinding> r4) {
            this.a = new q(r2, r3, this, r4);
        }

        public void a(androidx.databinding.l r1) {
            r1.b(this);
        }

        @Override // androidx.databinding.m
        public void b(androidx.lifecycle.n r1) {
        }

        @Override // androidx.databinding.m
        public /* bridge */ /* synthetic */ void c(androidx.databinding.l r1) {
            f(r1);
        }

        @Override // androidx.databinding.m
        public /* bridge */ /* synthetic */ void d(androidx.databinding.l r1) {
            a(r1);
        }

        public q<androidx.databinding.l> e() {
            return this.a;
        }

        public void f(androidx.databinding.l r1) {
            r1.e(this);
        }
    }

    private static class m extends androidx.databinding.j.a implements androidx.databinding.m<androidx.databinding.j> {
        final q<androidx.databinding.j> a;

        public m(ViewDataBinding r2, int r3, ReferenceQueue<ViewDataBinding> r4) {
            this.a = new q(r2, r3, this, r4);
        }

        @Override // androidx.databinding.j.a
        public void a(androidx.databinding.j r3, int r4) {
            ViewDataBinding r0 = this.a.a();
            if (r0 != null) goto L6;
            return;
        L6:
            if (this.a.b() == r3) goto L8;
            return;
        L8:
            r0.t(this.a.b, r3, r4);
        }

        @Override // androidx.databinding.m
        public void b(androidx.lifecycle.n r1) {
        }

        @Override // androidx.databinding.m
        public /* bridge */ /* synthetic */ void c(androidx.databinding.j r1) {
            g(r1);
        }

        @Override // androidx.databinding.m
        public /* bridge */ /* synthetic */ void d(androidx.databinding.j r1) {
            e(r1);
        }

        public void e(androidx.databinding.j r1) {
            r1.addOnPropertyChangedCallback(this);
        }

        public q<androidx.databinding.j> f() {
            return this.a;
        }

        public void g(androidx.databinding.j r1) {
            r1.removeOnPropertyChangedCallback(this);
        }
    }

    static {
        q = Build.VERSION.SDK_INT;
        s = true;
        t = new a();
        u = new b();
        v = new c();
        w = new d();
        x = new e();
        y = new ReferenceQueue();
        z = new f();
    }

    protected ViewDataBinding(androidx.databinding.f r2, View r3, int r4) {
        this.a = new g(this);
        this.b = false;
        this.c = false;
        this.l = r2;
        this.d = new q[r4];
        this.f = r3;
        if (Looper.myLooper() == null) goto L10;
        if (s == false) goto L7;
        this.i = Choreographer.getInstance();
        this.j = new h(this);
        return;
    L7:
        this.j = null;
        this.k = new Handler(Looper.myLooper());
        return;
    L10:
        throw new IllegalStateException("DataBinding must be created in view's UI Thread");
    }

    protected ViewDataBinding(Object r1, View r2, int r3) {
        this(l(r1), r2, r3);
    }

    private static int A(String r3, int r4) {
        int r0 = r3.length();
        int r1 = 0;
    L3:
        if (r4 >= r0) goto L5;
        r1 = (r1 * 10) + (r3.charAt(r4) - '0');
        r4 = r4 + 1;
        goto L3
    L5:
        return r1;
    }

    private static void B() {
    L2:
        Reference<? extends ViewDataBinding> r0 = y.poll();
        if (r0 == null) goto L7;
        if ((r0 instanceof q) == false) goto L2;
        ((q) r0).e();
        goto L2
    }

    protected static int E(Integer r0) {
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.intValue();
    }

    protected static boolean F(Boolean r0) {
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.booleanValue();
    }

    static /* synthetic */ boolean a(ViewDataBinding r0, boolean r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ Runnable b(ViewDataBinding r0) {
        return r0.a;
    }

    static /* synthetic */ boolean h(ViewDataBinding r0, boolean r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ void i() {
        B();
    }

    static /* synthetic */ View j(ViewDataBinding r0) {
        return r0.f;
    }

    static /* synthetic */ View.OnAttachStateChangeListener k() {
        return z;
    }

    private static androidx.databinding.f l(Object r1) {
        if (r1 != null) goto L6;
        return null;
    L6:
        if ((r1 instanceof androidx.databinding.f) == false) goto L10;
        return (androidx.databinding.f) r1;
    L10:
        throw new IllegalArgumentException("The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent");
    }

    private void n() {
        if (this.h == false) goto L7;
        D();
        return;
    L7:
        if (u() == true) goto L9;
        return;
    L9:
        this.h = true;
        this.c = false;
        androidx.databinding.c<n, ViewDataBinding, Void> r2 = this.g;
        if (r2 == null) goto L15;
        r2.f(this, 1, null);
        if (this.c == false) goto L15;
        this.g.f(this, 2, null);
    L15:
        if (this.c == true) goto L19;
        m();
        androidx.databinding.c<n, ViewDataBinding, Void> r0 = this.g;
        if (r0 == null) goto L19;
        r0.f(this, 3, null);
    L19:
        this.h = false;
    }

    protected static void o(ViewDataBinding r0) {
        r0.n();
    }

    private static int q(String r2, int r3, i r4, int r5) {
        CharSequence r6 = r2.subSequence(r2.indexOf(47) + 1, r2.length() - 2);
        String[] r7 = r4.a[r5];
        int r8 = r7.length;
    L3:
        if (r3 >= r8) goto L8;
        if (TextUtils.equals(r6, r7[r3]) == true) goto L6;
        r3 = r3 + 1;
        goto L3
    L6:
        return r3;
    L8:
        return -1;
    }

    private static int r(ViewGroup r8, int r9) {
        String r0 = (String) r8.getChildAt(r9).getTag();
        String r1 = r0.substring(0, r0.length() - 1);
        int r2 = r1.length();
        int r3 = r8.getChildCount();
        int r4 = r9 + 1;
    L3:
        if (r4 >= r3) goto L20;
        View r5 = r8.getChildAt(r4);
        if ((r5.getTag() instanceof String) == false) goto L7;
        String r6 = (String) r5.getTag();
    L8:
        if (r6 == null) goto L19;
        if (r6.startsWith(r1) == false) goto L19;
        if (r6.length() != r0.length()) goto L17;
        if (r6.charAt(r6.length() - 1) != '0') goto L17;
        return r9;
    L17:
        if (w(r6, r2) == false) goto L19;
        r9 = r4;
    L19:
        r4 = r4 + 1;
        goto L3
    L7:
        r6 = null;
        goto L8
    L20:
        return r9;
    }

    static ViewDataBinding s(View r1) {
        if (r1 != null) goto L4;
        return null;
    L4:
        return (ViewDataBinding) r1.getTag(R.id.dataBinding);
    }

    private static boolean w(String r3, int r4) {
        int r0 = r3.length();
        if (r0 != r4) goto L5;
        return false;
    L5:
        if (r4 >= r0) goto L10;
        if (Character.isDigit(r3.charAt(r4)) == false) goto L8;
        r4 = r4 + 1;
        goto L5
    L8:
        return false;
    L10:
        return true;
    }

    private static void x(androidx.databinding.f r16, View r17, Object[] r18, i r19, SparseIntArray r20, boolean r21) {
        if (s(r17) == null) goto L5;
        return;
    L5:
        Object r1 = r17.getTag();
        if ((r1 instanceof String) == false) goto L8;
        String r2 = (String) r1;
    L9:
        int r11 = 1;
        if (r21 == false) goto L26;
        if (r2 == null) goto L26;
        if (r2.startsWith("layout") == false) goto L26;
        int r3 = r2.lastIndexOf(95);
        if (r3 <= 0) goto L24;
        int r4 = r3 + 1;
        if (w(r2, r4) == false) goto L24;
        int r5 = A(r2, r4);
        if (r18[r5] != null) goto L21;
        r18[r5] = r17;
    L21:
        if (r19 != null) goto L23;
        r5 = -1;
    L23:
        boolean r6 = true;
    L25:
        int r12 = r5;
    L36:
        if (r6 == true) goto L46;
        int r7 = r17.getId();
        if (r7 <= 0) goto L46;
        if (r20 == null) goto L46;
        int r8 = r20.get(r7, -1);
        if (r8 < 0) goto L46;
        if (r18[r8] != null) goto L46;
        r18[r8] = r17;
    L46:
        if ((r17 instanceof ViewGroup) == false) goto L73;
        ViewGroup r13 = (ViewGroup) r17;
        int r14 = r13.getChildCount();
        int r0 = 0;
        int r9 = 0;
    L48:
        if (r0 >= r14) goto L78;
        View r10 = r13.getChildAt(r0);
        if (r12 >= 0) goto L52;
    L69:
        int r15 = r0;
        int r110 = r9;
        boolean r22 = false;
    L70:
        if (r22 == true) goto L72;
        x(r16, r10, r18, r19, r20, false);
    L72:
        r0 = r15 + 1;
        r9 = r110;
        r11 = 1;
        goto L48
    L52:
        if ((r10.getTag() instanceof String) == false) goto L69;
        String r23 = (String) r10.getTag();
        if (r23.endsWith("_0") == false) goto L69;
        if (r23.startsWith("layout") == false) goto L69;
        if (r23.indexOf(47) <= 0) goto L69;
        int r24 = q(r23, r9, r19, r12);
        if (r24 < 0) goto L69;
        int r25 = r24 + 1;
        int r26 = r19.b[r12][r24];
        int r27 = r19.c[r12][r24];
        int r28 = r(r13, r0);
        if (r28 != r0) goto L65;
        r18[r26] = androidx.databinding.g.a(r16, r10, r27);
    L64:
        r15 = r0;
        r110 = r25;
        r22 = true;
        goto L70
    L65:
        int r29 = (r28 - r0) + r11;
        View[] r111 = new View[r29];
        int r112 = 0;
    L66:
        if (r112 >= r29) goto L68;
        r111[r112] = r13.getChildAt(r0 + r112);
        r112 = r112 + 1;
        goto L66
    L68:
        r18[r26] = androidx.databinding.g.b(r16, r111, r27);
        r0 = r0 + (r29 - 1);
        goto L64
    L78:
        return;
    L73:
        return;
    L24:
        r5 = -1;
        r6 = false;
    L26:
        if (r2 != null) goto L28;
    L35:
        r6 = false;
        r12 = -1;
        goto L36
    L28:
        if (r2.startsWith("binding_") == false) goto L35;
        int r30 = A(r2, r);
        if (r18[r30] != null) goto L32;
        r18[r30] = r17;
    L32:
        if (r19 != null) goto L34;
        r30 = -1;
    L34:
        r12 = r30;
        r6 = true;
        goto L36
    L8:
        r2 = null;
        goto L9
    }

    protected static Object[] y(androidx.databinding.f r6, View r7, int r8, i r9, SparseIntArray r10) {
        Object[] r11 = new Object[r8];
        x(r6, r7, r11, r9, r10, true);
        return r11;
    }

    protected void C(int r2, Object r3, androidx.databinding.d r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        q r0 = this.d[r2];
        if (r0 != null) goto L9;
        r0 = r4.a(this, r2, y);
        this.d[r2] = r0;
        androidx.lifecycle.n r5 = this.n;
        if (r5 == null) goto L9;
        r0.c(r5);
    L9:
        r0.d(r3);
    }

    protected void D() {
        ViewDataBinding r0 = this.m;
        if (r0 == null) goto L5;
        r0.D();
        return;
    L5:
        androidx.lifecycle.n r1 = this.n;
        if (r1 != null) goto L8;
    L10:
        monitor-enter(this);
    L22:
        th = move-exception;
        throw th;
    L12:
        if (this.b == false) goto L15;
        monitor-exit(this);     // Catch: Throwable -> L22
        return;
    L15:
        this.b = true;     // Catch: Throwable -> L22
        monitor-exit(this);     // Catch: Throwable -> L22
        if (s == false) goto L20;
        this.i.postFrameCallback(this.j);
        return;
    L20:
        this.k.post(this.a);
        return;
    L8:
        if (r1.getLifecycle().b().isAtLeast(Lifecycle.State.STARTED) == true) goto L10;
    }

    protected void G(ViewDataBinding r1) {
        if (r1 == null) goto L5;
        r1.m = this;
        return;
    }

    protected void H(View r2) {
        r2.setTag(R.id.dataBinding, this);
    }

    public abstract boolean I(int r1, @Nullable Object r2);

    protected boolean J(int r2) {
        q r3 = this.d[r2];
        if (r3 != null) goto L5;
        return false;
    L5:
        return r3.e();
    }

    protected boolean K(int r2, androidx.databinding.j r3) {
        return L(r2, r3, t);
    }

    @RestrictTo
    protected boolean L(int r3, Object r4, androidx.databinding.d r5) {
        if (r4 == null) goto L4;
        q r0 = this.d[r3];
        if (r0 != null) goto L10;
        C(r3, r4, r5);
        return true;
    L10:
        if (r0.b() != r4) goto L13;
        return false;
    L13:
        J(r3);
        C(r3, r4, r5);
        return true;
    L4:
        return J(r3);
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public View getRoot() {
        return this.f;
    }

    protected abstract void m();

    public void p() {
        ViewDataBinding r0 = this.m;
        if (r0 != null) goto L5;
        n();
        return;
    L5:
        r0.p();
    }

    @RestrictTo
    protected void t(int r2, Object r3, int r4) {
        if (this.o == false) goto L5;
        return;
    L5:
        if (this.p == false) goto L8;
        return;
    L8:
        if (z(r2, r3, r4) == false) goto L12;
        D();
        return;
    }

    public abstract boolean u();

    public abstract void v();

    protected abstract boolean z(int r1, Object r2, int r3);
}
