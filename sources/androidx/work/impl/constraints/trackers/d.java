package androidx.work.impl.constraints.trackers;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public abstract class d<T> {
    private static final String f = null;
    protected final androidx.work.impl.utils.taskexecutor.a a;
    protected final Context b;
    private final Object c;
    private final Set<androidx.work.impl.constraints.a<T>> d;
    T e;

    class a implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ d b;

        a(d r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator r0 = this.a.iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((androidx.work.impl.constraints.a) r0.next()).a(this.b.e);
            goto L4
        }
    }

    static {
        f = j.f("ConstraintTracker");
    }

    d(@NonNull Context r2, @NonNull androidx.work.impl.utils.taskexecutor.a r3) {
        this.c = new Object();
        this.d = new LinkedHashSet();
        this.b = r2.getApplicationContext();
        this.a = r3;
    }

    public void a(androidx.work.impl.constraints.a<T> r9) {
        Object r0 = this.c;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (this.d.add(r9) == true) goto L7;
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L7:
        if (this.d.size() != 1) goto L9;
        this.e = b();     // Catch: Throwable -> L12
        j.c().a(f, String.format("%s: initial state = %s", new Object[]{getClass().getSimpleName(), this.e}), new Throwable[0]);     // Catch: Throwable -> L12
        e();     // Catch: Throwable -> L12
    L9:
        r9.a(this.e);     // Catch: Throwable -> L12
        goto L10
    }

    public abstract T b();

    public void c(androidx.work.impl.constraints.a<T> r3) {
        Object r0 = this.c;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (this.d.remove(r3) == true) goto L7;
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L7:
        if (this.d.isEmpty() == false) goto L9;
        f();     // Catch: Throwable -> L11
        goto L9
    }

    public void d(T r4) {
        Object r0 = this.c;
        monitor-enter(r0);
        T r1 = this.e;     // Catch: Throwable -> L15
        if (r1 == r4) goto L13;
        if (r1 != null) goto L8;
    L10:
        this.e = r4;     // Catch: Throwable -> L15
        ArrayList r5 = new ArrayList(this.d);     // Catch: Throwable -> L15
        this.a.a().execute(new a(this, r5));     // Catch: Throwable -> L15
        monitor-exit(r0);     // Catch: Throwable -> L15
        return;
    L8:
        if (r1.equals(r4) == false) goto L10;
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        throw th;
    }

    public abstract void e();

    public abstract void f();
}
