package androidx.room;

import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public abstract class p<T> extends v0 {
    public p(RoomDatabase r1) {
        super(r1);
    }

    protected abstract void g(androidx.sqlite.db.n r1, T r2);

    public final int h(T[] r6) {
        androidx.sqlite.db.n r0 = a();
        int r1 = r6.length;     // Catch: Throwable -> L9
        int r2 = 0;
        int r3 = 0;
    L4:
        if (r2 >= r1) goto L7;
        g(r0, r6[r2]);     // Catch: Throwable -> L9
        r3 = r3 + r0.y();
        r2 = r2 + 1;
        goto L4
    L7:
        f(r0);
        return r3;
    L9:
        th = move-exception;
        f(r0);
        throw th;
    }
}
