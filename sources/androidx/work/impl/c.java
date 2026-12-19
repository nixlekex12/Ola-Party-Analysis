package androidx.work.impl;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.lifecycle.t;
import androidx.work.l;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class c implements l {
    private final t<l.b> c;
    private final androidx.work.impl.utils.futures.a<l.b.c> d;

    public c() {
        this.c = new t();
        this.d = androidx.work.impl.utils.futures.a.s();
        a(l.b);
    }

    public void a(@NonNull l.b r2) {
        this.c.n(r2);
        if ((r2 instanceof l.b.c) == false) goto L6;
        this.d.o((l.b.c) r2);
        return;
    L6:
        if ((r2 instanceof l.b.a) == false) goto L10;
        this.d.p(((l.b.a) r2).a());
        return;
    }
}
