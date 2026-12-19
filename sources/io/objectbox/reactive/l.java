package io.objectbox.reactive;

import io.objectbox.annotation.apihint.Internal;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes10.dex */
@Internal
public class l<T> implements a<T>, g {
    private final WeakReference<a<T>> a;
    private d b;

    l(a<T> r2) {
        this.a = new WeakReference(r2);
    }

    @Override // io.objectbox.reactive.a
    public void a(T r2) {
        a<T> r0 = this.a.get();
        if (r0 == null) goto L5;
        r0.a(r2);
        return;
    L5:
        this.b.cancel();
    }

    @Override // io.objectbox.reactive.g
    public a<T> b() {
        return this.a.get();
    }

    public void c(d r1) {
        this.b = r1;
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof l) == false) goto L12;
        a<T> r0 = this.a.get();
        if (r0 == null) goto L11;
        if (r0 != ((l) r3).a.get()) goto L11;
        return true;
    L11:
        return super.equals(r3);
    L12:
        return false;
    }

    public int hashCode() {
        a<T> r0 = this.a.get();
        if (r0 == null) goto L7;
        return r0.hashCode();
    L7:
        return super.hashCode();
    }
}
