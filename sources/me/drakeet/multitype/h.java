package me.drakeet.multitype;

import androidx.annotation.CheckResult;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes10.dex */
class h<T> implements j<T>, i<T> {

    @NonNull
    private final f a;

    @NonNull
    private final Class<? extends T> b;
    private d<T, ?>[] c;

    h(@NonNull f r1, @NonNull Class<? extends T> r2) {
        this.b = r2;
        this.a = r1;
    }

    private void d(@NonNull e<T> r7) {
        d<T, ?>[] r0 = this.c;
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        d<T, ?> r3 = r0[r2];
        this.a.x(this.b, r3, r7);
        r2 = r2 + 1;
        goto L3
    }

    @Override // me.drakeet.multitype.i
    public void a(@NonNull e<T> r1) {
        k.a(r1);
        d(r1);
    }

    @Override // me.drakeet.multitype.i
    public void b(@NonNull a<T> r2) {
        k.a(r2);
        d(b.b(r2, this.c));
    }

    @Override // me.drakeet.multitype.j
    @NonNull
    @SafeVarargs
    @CheckResult
    public final i<T> c(@NonNull d<T, ?>... r1) {
        k.a(r1);
        this.c = r1;
        return this;
    }
}
