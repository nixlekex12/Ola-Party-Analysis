package androidx.core.util;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class f<T> implements e<T> {
    private final Object[] a;
    private int b;

    public f(int r2) {
        if (r2 <= 0) goto L7;
        this.a = new Object[r2];
        return;
    L7:
        throw new IllegalArgumentException("The max pool size must be > 0");
    }

    private boolean c(@NonNull T r4) {
        int r1 = 0;
    L4:
        if (r1 >= this.b) goto L10;
        if (this.a[r1] == r4) goto L7;
        r1 = r1 + 1;
        goto L4
    L7:
        return true;
    L10:
        return false;
    }

    @Override // androidx.core.util.e
    public T a() {
        int r0 = this.b;
        if (r0 <= 0) goto L6;
        int r2 = r0 - 1;
        Object[] r3 = this.a;
        T r4 = (T) r3[r2];
        r3[r2] = null;
        this.b = r0 - 1;
        return r4;
    L6:
        return null;
    }

    @Override // androidx.core.util.e
    public boolean b(@NonNull T r4) {
        if (c(r4) == true) goto L11;
        int r0 = this.b;
        Object[] r1 = this.a;
        if (r0 >= r1.length) goto L8;
        r1[r0] = r4;
        this.b = r0 + 1;
        return true;
    L8:
        return false;
    L11:
        throw new IllegalStateException("Already in the pool!");
    }
}
