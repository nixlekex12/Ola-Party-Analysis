package androidx.room;

import androidx.annotation.NonNull;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class i0 implements androidx.sqlite.db.k.c {
    private final androidx.sqlite.db.k.c a;
    private final RoomDatabase.e b;
    private final Executor c;

    i0(@NonNull androidx.sqlite.db.k.c r1, @NonNull RoomDatabase.e r2, @NonNull Executor r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @Override // androidx.sqlite.db.k.c
    @NonNull
    public androidx.sqlite.db.k a(@NonNull androidx.sqlite.db.k.b r4) {
        return new h0(this.a.a(r4), this.b, this.c);
    }
}
