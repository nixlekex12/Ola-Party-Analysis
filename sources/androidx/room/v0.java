package androidx.room;

import androidx.annotation.RestrictTo;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public abstract class v0 {
    private final AtomicBoolean a;
    private final RoomDatabase b;
    private volatile androidx.sqlite.db.n c;

    public v0(RoomDatabase r3) {
        this.a = new AtomicBoolean(false);
        this.b = r3;
    }

    private androidx.sqlite.db.n c() {
        String r0 = d();
        return this.b.f(r0);
    }

    private androidx.sqlite.db.n e(boolean r1) {
        if (r1 == false) goto L8;
        if (this.c != null) goto L9;
        this.c = c();
    L9:
        return this.c;
    L8:
        return c();
    }

    public androidx.sqlite.db.n a() {
        b();
        return e(this.a.compareAndSet(false, true));
    }

    protected void b() {
        this.b.c();
    }

    protected abstract String d();

    public void f(androidx.sqlite.db.n r2) {
        if (r2 != this.c) goto L6;
        this.a.set(false);
        return;
    }
}
