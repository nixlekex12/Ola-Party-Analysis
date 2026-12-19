package androidx.room;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public abstract class q<T> extends v0 {
    public q(RoomDatabase r1) {
        super(r1);
    }

    protected abstract void g(androidx.sqlite.db.n r1, T r2);

    public final void h(T r2) {
        androidx.sqlite.db.n r0 = a();
        g(r0, r2);     // Catch: Throwable -> L6
        r0.S();     // Catch: Throwable -> L6
        f(r0);
        return;
    L6:
        th = move-exception;
        f(r0);
        throw th;
    }
}
