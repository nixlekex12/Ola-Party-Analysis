package androidx.databinding;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
class q<T> extends WeakReference<ViewDataBinding> {
    private final m<T> a;
    protected final int b;
    private T c;

    public q(ViewDataBinding r1, int r2, m<T> r3, ReferenceQueue<ViewDataBinding> r4) {
        super(r1, r4);
        this.b = r2;
        this.a = r3;
    }

    @Nullable
    protected ViewDataBinding a() {
        ViewDataBinding r0 = (ViewDataBinding) get();
        if (r0 != null) goto L5;
        e();
    L5:
        return r0;
    }

    public T b() {
        return this.c;
    }

    public void c(androidx.lifecycle.n r2) {
        this.a.b(r2);
    }

    public void d(T r2) {
        e();
        this.c = r2;
        if (r2 == null) goto L6;
        this.a.d(r2);
        return;
    }

    public boolean e() {
        T r0 = this.c;
        if (r0 == null) goto L5;
        this.a.c(r0);
        boolean r1 = true;
    L6:
        this.c = null;
        return r1;
    L5:
        r1 = false;
        goto L6
    }
}
