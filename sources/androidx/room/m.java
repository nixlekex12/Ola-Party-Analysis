package androidx.room;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
final class m implements androidx.sqlite.db.k.c {

    @NonNull
    private final androidx.sqlite.db.k.c a;

    @NonNull
    private final a b;

    m(@NonNull androidx.sqlite.db.k.c r1, @NonNull a r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // androidx.sqlite.db.k.c
    @NonNull
    public /* bridge */ /* synthetic */ androidx.sqlite.db.k a(@NonNull androidx.sqlite.db.k.b r1) {
        return b(r1);
    }

    @NonNull
    public i b(@NonNull androidx.sqlite.db.k.b r3) {
        return new i(this.a.a(r3), this.b);
    }
}
