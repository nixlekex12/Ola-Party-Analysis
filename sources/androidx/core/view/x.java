package androidx.core.view;

import android.annotation.SuppressLint;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class x {
    private final Runnable a;
    private final CopyOnWriteArrayList<m0> b;
    private final Map<m0, a> c;

    private static class a {
        final Lifecycle a;
        private androidx.lifecycle.l b;

        a(@NonNull Lifecycle r1, @NonNull androidx.lifecycle.l r2) {
            this.a = r1;
            this.b = r2;
            r1.a(r2);
        }

        void a() {
            this.a.c(this.b);
            this.b = null;
        }
    }

    public x(@NonNull Runnable r2) {
        this.b = new CopyOnWriteArrayList();
        this.c = new HashMap();
        this.a = r2;
    }

    public static /* synthetic */ void a(x r0, Lifecycle.State r1, m0 r2, androidx.lifecycle.n r3, Lifecycle.Event r4) {
        r0.g(r1, r2, r3, r4);
    }

    public static /* synthetic */ void b(x r0, m0 r1, androidx.lifecycle.n r2, Lifecycle.Event r3) {
        r0.f(r1, r2, r3);
    }

    private /* synthetic */ void f(m0 r1, androidx.lifecycle.n r2, Lifecycle.Event r3) {
        if (r3 != Lifecycle.Event.ON_DESTROY) goto L6;
        j(r1);
        return;
    }

    private /* synthetic */ void g(Lifecycle.State r1, m0 r2, androidx.lifecycle.n r3, Lifecycle.Event r4) {
        if (r4 != Lifecycle.Event.upTo(r1)) goto L6;
        c(r2);
        return;
    L6:
        if (r4 != Lifecycle.Event.ON_DESTROY) goto L9;
        j(r2);
        return;
    L9:
        if (r4 != Lifecycle.Event.downFrom(r1)) goto L14;
        this.b.remove(r2);
        this.a.run();
        return;
    }

    public void c(@NonNull m0 r2) {
        this.b.add(r2);
        this.a.run();
    }

    public void d(@NonNull final m0 r4, @NonNull androidx.lifecycle.n r5) {
        c(r4);
        Lifecycle r6 = r5.getLifecycle();
        a r0 = this.c.remove(r4);
        if (r0 == null) goto L5;
        r0.a();
    L5:
        androidx.lifecycle.l r1 = new v(this, r4);
        this.c.put(r4, new a(r6, r1));
    }

    @SuppressLint({"LambdaLast"})
    public void e(@NonNull final m0 r3, @NonNull androidx.lifecycle.n r4, @NonNull final Lifecycle.State r5) {
        Lifecycle r6 = r4.getLifecycle();
        a r0 = this.c.remove(r3);
        if (r0 == null) goto L5;
        r0.a();
    L5:
        androidx.lifecycle.l r1 = new w(this, r5, r3);
        this.c.put(r3, new a(r6, r1));
    }

    public void h(@NonNull Menu r3, @NonNull MenuInflater r4) {
        Iterator<m0> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().a(r3, r4);
        goto L4
    }

    public boolean i(@NonNull MenuItem r3) {
        Iterator<m0> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        if (r0.next().b(r3) == false) goto L4;
        return true;
    L9:
        return false;
    }

    public void j(@NonNull m0 r2) {
        this.b.remove(r2);
        a r3 = this.c.remove(r2);
        if (r3 == null) goto L5;
        r3.a();
    L5:
        this.a.run();
    }
}
