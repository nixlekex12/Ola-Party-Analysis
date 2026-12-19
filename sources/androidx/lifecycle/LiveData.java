package androidx.lifecycle;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class LiveData<T> {
    static final Object k = null;
    final Object a;
    private androidx.arch.core.internal.b<u<? super T>, LiveData<T>.c> b;
    int c;
    private boolean d;
    private volatile Object e;
    volatile Object f;
    private int g;
    private boolean h;
    private boolean i;
    private final Runnable j;

    class LifecycleBoundObserver extends LiveData<T>.c implements l {

        @NonNull
        final n f;
        final /* synthetic */ LiveData g;

        LifecycleBoundObserver(@NonNull LiveData r1, n r2, u<? super T> r3) {
            this.g = r1;
            super(r1, r3);
            this.f = r2;
        }

        @Override // androidx.lifecycle.LiveData.c
        void b() {
            this.f.getLifecycle().c(this);
        }

        @Override // androidx.lifecycle.LiveData.c
        boolean c(n r2) {
            if (this.f != r2) goto L5;
            return true;
        L5:
            return false;
        }

        @Override // androidx.lifecycle.LiveData.c
        boolean d() {
            return this.f.getLifecycle().b().isAtLeast(Lifecycle.State.STARTED);
        }

        @Override // androidx.lifecycle.l
        public void onStateChanged(@NonNull n r2, @NonNull Lifecycle.Event r3) {
            Lifecycle.State r4 = this.f.getLifecycle().b();
            if (r4 != Lifecycle.State.DESTROYED) goto L6;
            this.g.o(this.a);
            return;
        L6:
            Lifecycle.State r5 = null;
        L7:
            if (r5 == r4) goto L9;
            a(d());
            Lifecycle.State r6 = this.f.getLifecycle().b();
            r5 = r4;
            r4 = r6;
            goto L7
        }
    }

    class a implements Runnable {
        final /* synthetic */ LiveData a;

        a(LiveData r1) {
            this.a = r1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            Object r0 = this.a.a;
            monitor-enter(r0);
            Object r1 = this.a.f;     // Catch: Throwable -> L8
            LiveData r2 = this.a;     // Catch: Throwable -> L8
            r2.f = LiveData.k;     // Catch: Throwable -> L8
            monitor-exit(r0);     // Catch: Throwable -> L8
            this.a.q(r1);
            return;
        L8:
            th = move-exception;
            throw th;
        }
    }

    private class b extends LiveData<T>.c {
        final /* synthetic */ LiveData f;

        b(LiveData r1, u<? super T> r2) {
            this.f = r1;
            super(r1, r2);
        }

        @Override // androidx.lifecycle.LiveData.c
        boolean d() {
            return true;
        }
    }

    private abstract class c {
        final u<? super T> a;
        boolean b;
        int c;
        final /* synthetic */ LiveData d;

        c(LiveData r1, u<? super T> r2) {
            this.d = r1;
            this.c = -1;
            this.a = r2;
        }

        void a(boolean r2) {
            if (r2 != this.b) goto L5;
            return;
        L5:
            this.b = r2;
            LiveData r0 = this.d;
            if (r2 == false) goto L8;
            int r3 = 1;
        L9:
            r0.c(r3);
            if (this.b == false) goto L13;
            this.d.e(this);
            return;
        L13:
            return;
        L8:
            r3 = -1;
            goto L9
        }

        void b() {
        }

        boolean c(n r1) {
            return false;
        }

        abstract boolean d();
    }

    static {
        k = new Object();
    }

    public LiveData() {
        this.a = new Object();
        this.b = new androidx.arch.core.internal.b();
        this.c = 0;
        Object r0 = k;
        this.f = r0;
        this.j = new a(this);
        this.e = r0;
        this.g = -1;
    }

    public LiveData(T r3) {
        this.a = new Object();
        this.b = new androidx.arch.core.internal.b();
        this.c = 0;
        this.f = k;
        this.j = new a(this);
        this.e = r3;
        this.g = 0;
    }

    static void b(String r3) {
        if (androidx.arch.core.executor.a.e().b() == false) goto L6;
        return;
    L6:
        throw new IllegalStateException("Cannot invoke " + r3 + " on a background thread");
    }

    private void d(LiveData<T>.c r3) {
        if (r3.b == true) goto L6;
        return;
    L6:
        if (r3.d() == true) goto L9;
        r3.a(false);
        return;
    L9:
        int r0 = r3.c;
        int r1 = this.g;
        if (r0 < r1) goto L12;
        return;
    L12:
        r3.c = r1;
        r3.a.onChanged((Object) this.e);
    }

    @MainThread
    void c(int r5) {
        int r0 = this.c;
        this.c = r5 + r0;
        if (this.d == false) goto L5;
        return;
    L5:
        this.d = true;
    L27:
        int r2 = this.c;     // Catch: Throwable -> L24
        if (r0 == r2) goto L22;
        if (r0 != 0) goto L12;
        if (r2 <= 0) goto L12;
        boolean r3 = true;
    L13:
        if (r0 <= 0) goto L16;
        if (r2 != 0) goto L16;
        boolean r1 = true;
    L17:
        if (r3 == false) goto L19;
        l();     // Catch: Throwable -> L24
    L21:
        r0 = r2;
        goto L27
    L19:
        if (r1 == false) goto L21;
        m();     // Catch: Throwable -> L24
    L16:
        r1 = false;
    L12:
        r3 = false;
        goto L13
    L22:
        this.d = false;
        return;
    L24:
        th = move-exception;
        this.d = false;
        throw th;
    }

    void e(@Nullable LiveData<T>.c r4) {
        if (this.h == false) goto L6;
        this.i = true;
        return;
    L6:
        this.h = true;
    L7:
        this.i = false;
        if (r4 == null) goto L10;
        d(r4);
        r4 = null;
    L16:
        if (this.i == true) goto L7;
        this.h = false;
        return;
    L10:
        androidx.arch.core.internal.b<u<? super T>, LiveData<T>.c>.d r1 = this.b.c();
    L12:
        if (r1.hasNext() == false) goto L16;
        d((c) r1.next().getValue());
        if (this.i == false) goto L12;
        goto L16
    }

    @Nullable
    public T f() {
        T r0 = (T) this.e;
        if (r0 == k) goto L5;
        return r0;
    L5:
        return null;
    }

    int g() {
        return this.g;
    }

    public boolean h() {
        if (this.c <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean i() {
        if (this.b.size() <= 0) goto L5;
        return true;
    L5:
        return false;
    }

    @MainThread
    public void j(@NonNull n r3, @NonNull u<? super T> r4) {
        b("observe");
        if (r3.getLifecycle().b() != Lifecycle.State.DESTROYED) goto L5;
        return;
    L5:
        LifecycleBoundObserver r0 = new LifecycleBoundObserver(this, r3, r4);
        LiveData<T>.c r5 = this.b.f(r4, r0);
        if (r5 != null) goto L8;
    L12:
        if (r5 == null) goto L14;
        return;
    L14:
        r3.getLifecycle().a(r0);
        return;
    L8:
        if (r5.c(r3) == true) goto L12;
        throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
    }

    @MainThread
    public void k(@NonNull u<? super T> r3) {
        b("observeForever");
        b r0 = new b(this, r3);
        LiveData<T>.c r4 = this.b.f(r3, r0);
        if ((r4 instanceof LifecycleBoundObserver) == true) goto L9;
        if (r4 == null) goto L6;
        return;
    L6:
        r0.a(true);
        return;
    L9:
        throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
    }

    protected void l() {
    }

    protected void m() {
    }

    protected void n(T r4) {
        Object r0 = this.a;
        monitor-enter(r0);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (this.f != k) goto L7;
        boolean r1 = true;
    L8:
        this.f = r4;     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
        if (r1 == true) goto L12;
        return;
    L12:
        androidx.arch.core.executor.a.e().c(this.j);
        return;
    L7:
        r1 = false;
        goto L8
    }

    @MainThread
    public void o(@NonNull u<? super T> r2) {
        b("removeObserver");
        LiveData<T>.c r3 = this.b.g(r2);
        if (r3 != null) goto L5;
        return;
    L5:
        r3.b();
        r3.a(false);
    }

    @MainThread
    public void p(@NonNull n r4) {
        b("removeObservers");
        Iterator<Map.Entry<u<? super T>, LiveData<T>.c>> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Map.Entry<u<? super T>, LiveData<T>.c> r1 = r0.next();
        if (r1.getValue().c(r4) == false) goto L4;
        o(r1.getKey());
        goto L4
    }

    @MainThread
    protected void q(T r2) {
        b("setValue");
        this.g++;
        this.e = r2;
        e(null);
    }
}
