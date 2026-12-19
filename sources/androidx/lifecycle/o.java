package androidx.lifecycle;

import android.annotation.SuppressLint;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class o extends Lifecycle {
    private androidx.arch.core.internal.a<m, a> b;
    private Lifecycle.State c;
    private final WeakReference<n> d;
    private int e;
    private boolean f;
    private boolean g;
    private ArrayList<Lifecycle.State> h;
    private final boolean i;

    static class a {
        Lifecycle.State a;
        l b;

        a(m r1, Lifecycle.State r2) {
            this.b = q.f(r1);
            this.a = r2;
        }

        void a(n r3, Lifecycle.Event r4) {
            Lifecycle.State r0 = r4.getTargetState();
            this.a = o.k(this.a, r0);
            this.b.onStateChanged(r3, r4);
            this.a = r0;
        }
    }

    public o(@NonNull n r2) {
        this(r2, true);
    }

    private o(@NonNull n r2, boolean r3) {
        this.b = new androidx.arch.core.internal.a();
        this.e = 0;
        this.f = false;
        this.g = false;
        this.h = new ArrayList();
        this.d = new WeakReference(r2);
        this.c = Lifecycle.State.INITIALIZED;
        this.i = r3;
    }

    private void d(n r6) {
        Iterator<Map.Entry<m, a>> r0 = this.b.descendingIterator();
    L4:
        if (r0.hasNext() == false) goto L19;
        if (this.g == true) goto L27;
        Map.Entry<m, a> r1 = r0.next();
        a r2 = r1.getValue();
    L9:
        if (r2.a.compareTo(this.c) <= 0) goto L4;
        if (this.g == true) goto L4;
        if (this.b.contains(r1.getKey()) == false) goto L4;
        Lifecycle.Event r3 = Lifecycle.Event.downFrom(r2.a);
        if (r3 == null) goto L18;
        n(r3.getTargetState());
        r2.a(r6, r3);
        m();
        goto L9
    L18:
        throw new IllegalStateException("no event down from " + r2.a);
    L27:
        return;
    }

    private Lifecycle.State e(m r3) {
        Map.Entry<m, a> r4 = this.b.h(r3);
        Lifecycle.State r0 = null;
        if (r4 == null) goto L5;
        Lifecycle.State r5 = r4.getValue().a;
    L7:
        if (this.h.isEmpty() == true) goto L10;
        ArrayList<Lifecycle.State> r1 = this.h;
        r0 = r1.get(r1.size() - 1);
    L10:
        return k(k(this.c, r5), r0);
    L5:
        r5 = null;
        goto L7
    }

    @SuppressLint({"RestrictedApi"})
    private void f(String r4) {
        if (this.i == true) goto L5;
        return;
    L5:
        if (androidx.arch.core.executor.a.e().b() == false) goto L8;
        return;
    L8:
        throw new IllegalStateException("Method " + r4 + " must be called on the main thread");
    }

    private void g(n r6) {
        androidx.arch.core.internal.b<m, a>.d r0 = this.b.c();
    L4:
        if (r0.hasNext() == false) goto L19;
        if (this.g == true) goto L27;
        Map.Entry r1 = r0.next();
        a r2 = (a) r1.getValue();
    L9:
        if (r2.a.compareTo(this.c) >= 0) goto L4;
        if (this.g == true) goto L4;
        if (this.b.contains((m) r1.getKey()) == false) goto L4;
        n(r2.a);
        Lifecycle.Event r3 = Lifecycle.Event.upFrom(r2.a);
        if (r3 == null) goto L18;
        r2.a(r6, r3);
        m();
        goto L9
    L18:
        throw new IllegalStateException("no event up from " + r2.a);
    L27:
        return;
    }

    private boolean i() {
        if (this.b.size() != 0) goto L5;
        return true;
    L5:
        Lifecycle.State r0 = this.b.a().getValue().a;
        Lifecycle.State r2 = this.b.d().getValue().a;
        if (r0 == r2) goto L8;
    L10:
        return false;
    L8:
        if (this.c != r2) goto L10;
        return true;
    }

    static Lifecycle.State k(@NonNull Lifecycle.State r1, @Nullable Lifecycle.State r2) {
        if (r2 != null) goto L4;
        return r1;
    L4:
        if (r2.compareTo(r1) < 0) goto L6;
        return r1;
    L6:
        return r2;
    }

    private void l(Lifecycle.State r2) {
        if (this.c != r2) goto L5;
        return;
    L5:
        this.c = r2;
        if (this.f == false) goto L8;
    L12:
        this.g = true;
        return;
    L8:
        if (this.e != 0) goto L12;
        this.f = true;
        p();
        this.f = false;
    }

    private void m() {
        ArrayList<Lifecycle.State> r0 = this.h;
        r0.remove(r0.size() - 1);
    }

    private void n(Lifecycle.State r2) {
        this.h.add(r2);
    }

    private void p() {
        n r0 = this.d.get();
        if (r0 == null) goto L17;
    L4:
        boolean r1 = i();
        this.g = false;
        if (r1 == true) goto L15;
        if (this.c.compareTo(this.b.a().getValue().a) >= 0) goto L9;
        d(r0);
    L9:
        Map.Entry<m, a> r2 = this.b.d();
        if (this.g == true) goto L4;
        if (r2 == null) goto L4;
        if (this.c.compareTo(r2.getValue().a) <= 0) goto L4;
        g(r0);
        goto L4
    L15:
        return;
    L17:
        throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is alreadygarbage collected. It is too late to change lifecycle state.");
    }

    @Override // androidx.lifecycle.Lifecycle
    public void a(@NonNull m r7) {
        f("addObserver");
        Lifecycle.State r0 = this.c;
        Lifecycle.State r1 = Lifecycle.State.DESTROYED;
        if (r0 == r1) goto L6;
        r1 = Lifecycle.State.INITIALIZED;
    L6:
        a r2 = new a(r7, r1);
        if (this.b.f(r7, r2) == null) goto L9;
        return;
    L9:
        n r3 = this.d.get();
        if (r3 != null) goto L13;
        return;
    L13:
        if (this.e == 0) goto L15;
    L18:
        boolean r4 = true;
    L19:
        Lifecycle.State r5 = e(r7);
        this.e++;
    L21:
        if (r2.a.compareTo(r5) >= 0) goto L29;
        if (this.b.contains(r7) == false) goto L29;
        n(r2.a);
        Lifecycle.Event r6 = Lifecycle.Event.upFrom(r2.a);
        if (r6 == null) goto L28;
        r2.a(r3, r6);
        m();
        r5 = e(r7);
        goto L21
    L28:
        throw new IllegalStateException("no event up from " + r2.a);
    L29:
        if (r4 == true) goto L31;
        p();
    L31:
        this.e--;
        return;
    L15:
        if (this.f == true) goto L18;
        r4 = false;
        goto L19
    }

    @Override // androidx.lifecycle.Lifecycle
    @NonNull
    public Lifecycle.State b() {
        return this.c;
    }

    @Override // androidx.lifecycle.Lifecycle
    public void c(@NonNull m r2) {
        f("removeObserver");
        this.b.g(r2);
    }

    public void h(@NonNull Lifecycle.Event r2) {
        f("handleLifecycleEvent");
        l(r2.getTargetState());
    }

    @MainThread
    @Deprecated
    public void j(@NonNull Lifecycle.State r2) {
        f("markState");
        o(r2);
    }

    @MainThread
    public void o(@NonNull Lifecycle.State r2) {
        f("setCurrentState");
        l(r2);
    }
}
