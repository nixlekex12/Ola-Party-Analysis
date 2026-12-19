package androidx.sqlite.db.framework;

import android.database.sqlite.SQLiteProgram;
import androidx.sqlite.db.l;

/* JADX INFO: loaded from: classes.dex */
class d implements l {
    private final SQLiteProgram a;

    d(SQLiteProgram r1) {
        this.a = r1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }

    @Override // androidx.sqlite.db.l
    public void l(int r2, String r3) {
        this.a.bindString(r2, r3);
    }

    @Override // androidx.sqlite.db.l
    public void o(int r2, long r3) {
        this.a.bindLong(r2, r3);
    }

    @Override // androidx.sqlite.db.l
    public void q(int r2, byte[] r3) {
        this.a.bindBlob(r2, r3);
    }

    @Override // androidx.sqlite.db.l
    public void t(int r2) {
        this.a.bindNull(r2);
    }

    @Override // androidx.sqlite.db.l
    public void x(int r2, double r3) {
        this.a.bindDouble(r2, r3);
    }
}
