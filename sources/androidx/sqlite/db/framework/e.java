package androidx.sqlite.db.framework;

import android.database.sqlite.SQLiteStatement;
import androidx.sqlite.db.n;

/* JADX INFO: loaded from: classes.dex */
class e extends d implements n {
    private final SQLiteStatement b;

    e(SQLiteStatement r1) {
        super(r1);
        this.b = r1;
    }

    @Override // androidx.sqlite.db.n
    public long S() {
        return this.b.executeInsert();
    }

    @Override // androidx.sqlite.db.n
    public int y() {
        return this.b.executeUpdateDelete();
    }
}
