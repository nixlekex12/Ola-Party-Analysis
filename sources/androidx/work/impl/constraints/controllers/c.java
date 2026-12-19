package androidx.work.impl.constraints.controllers;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.work.impl.model.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class c<T> implements androidx.work.impl.constraints.a<T> {
    private final List<String> a;
    private T b;
    private androidx.work.impl.constraints.trackers.d<T> c;
    private a d;

    public interface a {
        void a(@NonNull List<String> r1);

        void b(@NonNull List<String> r1);
    }

    c(androidx.work.impl.constraints.trackers.d<T> r2) {
        this.a = new ArrayList();
        this.c = r2;
    }

    private void h(@Nullable a r2, @Nullable T r3) {
        if (this.a.isEmpty() == true) goto L13;
        if (r2 == null) goto L15;
        if (r3 != null) goto L8;
    L11:
        r2.b(this.a);
        return;
    L8:
        if (c(r3) == true) goto L11;
        r2.a(this.a);
        return;
    L15:
        return;
    }

    @Override // androidx.work.impl.constraints.a
    public void a(@Nullable T r2) {
        this.b = r2;
        h(this.d, r2);
    }

    abstract boolean b(@NonNull p r1);

    abstract boolean c(@NonNull T r1);

    public boolean d(@NonNull String r2) {
        T r0 = this.b;
        if (r0 != null) goto L5;
    L9:
        return false;
    L5:
        if (c(r0) == false) goto L9;
        if (this.a.contains(r2) == false) goto L9;
        return true;
    }

    public void e(@NonNull Iterable<p> r3) {
        this.a.clear();
        Iterator<p> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L9;
        p r0 = r4.next();
        if (b(r0) == false) goto L4;
        this.a.add(r0.a);
        goto L4
    L9:
        if (this.a.isEmpty() == false) goto L11;
        this.c.c(this);
    L12:
        h(this.d, this.b);
        return;
    L11:
        this.c.a(this);
        goto L12
    }

    public void f() {
        if (this.a.isEmpty() == true) goto L6;
        this.a.clear();
        this.c.c(this);
        return;
    }

    public void g(@Nullable a r2) {
        if (this.d == r2) goto L6;
        this.d = r2;
        h(r2, this.b);
        return;
    }
}
