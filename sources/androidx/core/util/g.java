package androidx.core.util;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class g<T> extends f<T> {
    private final Object c;

    public g(int r1) {
        super(r1);
        this.c = new Object();
    }

    @Override // androidx.core.util.f, androidx.core.util.e
    public T a() {
        Object r0 = this.c;
        monitor-enter(r0);
        T r1 = (T) super.a();
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // androidx.core.util.f, androidx.core.util.e
    public boolean b(@NonNull T r2) {
        Object r0 = this.c;
        monitor-enter(r0);
        boolean r3 = super.b(r2);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r3;
    L7:
        th = move-exception;
        throw th;
    }
}
