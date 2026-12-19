package androidx.fragment.app;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
class j {

    @NonNull
    private final CopyOnWriteArrayList<a> a;

    @NonNull
    private final FragmentManager b;

    private static final class a {
        final boolean a;

        a(@NonNull FragmentManager.m r1, boolean r2) {
            this.a = r2;
        }
    }

    j(@NonNull FragmentManager r2) {
        this.a = new CopyOnWriteArrayList();
        this.b = r2;
    }

    void a(@NonNull Fragment r3, @Nullable Bundle r4, boolean r5) {
        Fragment r0 = this.b.getParent();
        if (r0 == null) goto L5;
        r0.getParentFragmentManager().getLifecycleCallbacksDispatcher().a(r3, r4, true);
    L5:
        Iterator<a> r6 = this.a.iterator();
    L7:
        if (r6.hasNext() == false) goto L15;
        a r7 = r6.next();
        if (r5 == false) goto L13;
        if (r7.a == false) goto L7;
    L13:
        r7.getClass();
        throw null;
    }

    void b(@NonNull Fragment r3, boolean r4) {
        this.b.getHost().getContext();
        Fragment r0 = this.b.getParent();
        if (r0 == null) goto L5;
        r0.getParentFragmentManager().getLifecycleCallbacksDispatcher().b(r3, true);
    L5:
        Iterator<a> r5 = this.a.iterator();
    L7:
        if (r5.hasNext() == false) goto L15;
        a r1 = r5.next();
        if (r4 == false) goto L13;
        if (r1.a == false) goto L7;
    L13:
        r1.getClass();
        throw null;
    }

    void c(@NonNull Fragment r3, @Nullable Bundle r4, boolean r5) {
        Fragment r0 = this.b.getParent();
        if (r0 == null) goto L5;
        r0.getParentFragmentManager().getLifecycleCallbacksDispatcher().c(r3, r4, true);
    L5:
        Iterator<a> r6 = this.a.iterator();
    L7:
        if (r6.hasNext() == false) goto L15;
        a r7 = r6.next();
        if (r5 == false) goto L13;
        if (r7.a == false) goto L7;
    L13:
        r7.getClass();
        throw null;
    }

    void d(@NonNull Fragment r3, boolean r4) {
        Fragment r0 = this.b.getParent();
        if (r0 == null) goto L5;
        r0.getParentFragmentManager().getLifecycleCallbacksDispatcher().d(r3, true);
    L5:
        Iterator<a> r5 = this.a.iterator();
    L7:
        if (r5.hasNext() == false) goto L15;
        a r1 = r5.next();
        if (r4 == false) goto L13;
        if (r1.a == false) goto L7;
    L13:
        r1.getClass();
        throw null;
    }

    void e(@NonNull Fragment r3, boolean r4) {
        Fragment r0 = this.b.getParent();
        if (r0 == null) goto L5;
        r0.getParentFragmentManager().getLifecycleCallbacksDispatcher().e(r3, true);
    L5:
        Iterator<a> r5 = this.a.iterator();
    L7:
        if (r5.hasNext() == false) goto L15;
        a r1 = r5.next();
        if (r4 == false) goto L13;
        if (r1.a == false) goto L7;
    L13:
        r1.getClass();
        throw null;
    }

    void f(@NonNull Fragment r3, boolean r4) {
        Fragment r0 = this.b.getParent();
        if (r0 == null) goto L5;
        r0.getParentFragmentManager().getLifecycleCallbacksDispatcher().f(r3, true);
    L5:
        Iterator<a> r5 = this.a.iterator();
    L7:
        if (r5.hasNext() == false) goto L15;
        a r1 = r5.next();
        if (r4 == false) goto L13;
        if (r1.a == false) goto L7;
    L13:
        r1.getClass();
        throw null;
    }

    void g(@NonNull Fragment r3, boolean r4) {
        this.b.getHost().getContext();
        Fragment r0 = this.b.getParent();
        if (r0 == null) goto L5;
        r0.getParentFragmentManager().getLifecycleCallbacksDispatcher().g(r3, true);
    L5:
        Iterator<a> r5 = this.a.iterator();
    L7:
        if (r5.hasNext() == false) goto L15;
        a r1 = r5.next();
        if (r4 == false) goto L13;
        if (r1.a == false) goto L7;
    L13:
        r1.getClass();
        throw null;
    }

    void h(@NonNull Fragment r3, @Nullable Bundle r4, boolean r5) {
        Fragment r0 = this.b.getParent();
        if (r0 == null) goto L5;
        r0.getParentFragmentManager().getLifecycleCallbacksDispatcher().h(r3, r4, true);
    L5:
        Iterator<a> r6 = this.a.iterator();
    L7:
        if (r6.hasNext() == false) goto L15;
        a r7 = r6.next();
        if (r5 == false) goto L13;
        if (r7.a == false) goto L7;
    L13:
        r7.getClass();
        throw null;
    }

    void i(@NonNull Fragment r3, boolean r4) {
        Fragment r0 = this.b.getParent();
        if (r0 == null) goto L5;
        r0.getParentFragmentManager().getLifecycleCallbacksDispatcher().i(r3, true);
    L5:
        Iterator<a> r5 = this.a.iterator();
    L7:
        if (r5.hasNext() == false) goto L15;
        a r1 = r5.next();
        if (r4 == false) goto L13;
        if (r1.a == false) goto L7;
    L13:
        r1.getClass();
        throw null;
    }

    void j(@NonNull Fragment r3, @NonNull Bundle r4, boolean r5) {
        Fragment r0 = this.b.getParent();
        if (r0 == null) goto L5;
        r0.getParentFragmentManager().getLifecycleCallbacksDispatcher().j(r3, r4, true);
    L5:
        Iterator<a> r6 = this.a.iterator();
    L7:
        if (r6.hasNext() == false) goto L15;
        a r7 = r6.next();
        if (r5 == false) goto L13;
        if (r7.a == false) goto L7;
    L13:
        r7.getClass();
        throw null;
    }

    void k(@NonNull Fragment r3, boolean r4) {
        Fragment r0 = this.b.getParent();
        if (r0 == null) goto L5;
        r0.getParentFragmentManager().getLifecycleCallbacksDispatcher().k(r3, true);
    L5:
        Iterator<a> r5 = this.a.iterator();
    L7:
        if (r5.hasNext() == false) goto L15;
        a r1 = r5.next();
        if (r4 == false) goto L13;
        if (r1.a == false) goto L7;
    L13:
        r1.getClass();
        throw null;
    }

    void l(@NonNull Fragment r3, boolean r4) {
        Fragment r0 = this.b.getParent();
        if (r0 == null) goto L5;
        r0.getParentFragmentManager().getLifecycleCallbacksDispatcher().l(r3, true);
    L5:
        Iterator<a> r5 = this.a.iterator();
    L7:
        if (r5.hasNext() == false) goto L15;
        a r1 = r5.next();
        if (r4 == false) goto L13;
        if (r1.a == false) goto L7;
    L13:
        r1.getClass();
        throw null;
    }

    void m(@NonNull Fragment r3, @NonNull View r4, @Nullable Bundle r5, boolean r6) {
        Fragment r0 = this.b.getParent();
        if (r0 == null) goto L5;
        r0.getParentFragmentManager().getLifecycleCallbacksDispatcher().m(r3, r4, r5, true);
    L5:
        Iterator<a> r7 = this.a.iterator();
    L7:
        if (r7.hasNext() == false) goto L15;
        a r8 = r7.next();
        if (r6 == false) goto L13;
        if (r8.a == false) goto L7;
    L13:
        r8.getClass();
        throw null;
    }

    void n(@NonNull Fragment r3, boolean r4) {
        Fragment r0 = this.b.getParent();
        if (r0 == null) goto L5;
        r0.getParentFragmentManager().getLifecycleCallbacksDispatcher().n(r3, true);
    L5:
        Iterator<a> r5 = this.a.iterator();
    L7:
        if (r5.hasNext() == false) goto L15;
        a r1 = r5.next();
        if (r4 == false) goto L13;
        if (r1.a == false) goto L7;
    L13:
        r1.getClass();
        throw null;
    }

    public void o(@NonNull FragmentManager.m r3, boolean r4) {
        this.a.add(new a(r3, r4));
    }

    public void p(@NonNull FragmentManager.m r3) {
        CopyOnWriteArrayList<a> r4 = this.a;
        monitor-enter(r4);
    L10:
        th = move-exception;
        throw th;
    L6:
        if (this.a.size() <= 0) goto L8;
        this.a.get(0).getClass();     // Catch: Throwable -> L10
        this.a.remove(0);     // Catch: Throwable -> L10
    L8:
        monitor-exit(r4);     // Catch: Throwable -> L10
    }
}
