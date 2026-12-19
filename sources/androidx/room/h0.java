package androidx.room;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class h0 implements androidx.sqlite.db.k, o {
    private final androidx.sqlite.db.k a;
    private final RoomDatabase.e b;
    private final Executor c;

    h0(@NonNull androidx.sqlite.db.k r1, @NonNull RoomDatabase.e r2, @NonNull Executor r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @Override // androidx.sqlite.db.k, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }

    @Override // androidx.sqlite.db.k
    @Nullable
    public String getDatabaseName() {
        return this.a.getDatabaseName();
    }

    @Override // androidx.room.o
    @NonNull
    public androidx.sqlite.db.k getDelegate() {
        return this.a;
    }

    @Override // androidx.sqlite.db.k
    @RequiresApi
    public void setWriteAheadLoggingEnabled(boolean r2) {
        this.a.setWriteAheadLoggingEnabled(r2);
    }

    @Override // androidx.sqlite.db.k
    public androidx.sqlite.db.j z() {
        return new g0(this.a.z(), this.b, this.c);
    }
}
