package androidx.room;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.File;
import java.io.InputStream;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
class u0 implements androidx.sqlite.db.k.c {

    @Nullable
    private final String a;

    @Nullable
    private final File b;

    @Nullable
    private final Callable<InputStream> c;

    @NonNull
    private final androidx.sqlite.db.k.c d;

    u0(@Nullable String r1, @Nullable File r2, @Nullable Callable<InputStream> r3, @NonNull androidx.sqlite.db.k.c r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @Override // androidx.sqlite.db.k.c
    @NonNull
    public androidx.sqlite.db.k a(androidx.sqlite.db.k.b r9) {
        return new t0(r9.a, this.a, this.b, this.c, r9.c.a, this.d.a(r9));
    }
}
