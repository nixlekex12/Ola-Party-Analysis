package androidx.sqlite.db.framework;

import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.os.CancellationSignal;
import android.util.Pair;
import androidx.annotation.RequiresApi;
import androidx.sqlite.db.j;
import androidx.sqlite.db.m;
import androidx.sqlite.db.n;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class a implements j {
    private static final String[] b = null;
    private static final String[] c = null;
    private final SQLiteDatabase a;

    /* JADX INFO: renamed from: androidx.sqlite.db.framework.a$a, reason: collision with other inner class name */
    class C0088a implements SQLiteDatabase.CursorFactory {
        final /* synthetic */ m a;
        final /* synthetic */ a b;

        C0088a(a r1, m r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
        public Cursor newCursor(SQLiteDatabase r2, SQLiteCursorDriver r3, String r4, SQLiteQuery r5) {
            this.a.b(new d(r5));
            return new SQLiteCursor(r3, r4, r5);
        }
    }

    class b implements SQLiteDatabase.CursorFactory {
        final /* synthetic */ m a;
        final /* synthetic */ a b;

        b(a r1, m r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
        public Cursor newCursor(SQLiteDatabase r2, SQLiteCursorDriver r3, String r4, SQLiteQuery r5) {
            this.a.b(new d(r5));
            return new SQLiteCursor(r3, r4, r5);
        }
    }

    static {
        b = new String[]{"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};
        c = new String[0];
    }

    a(SQLiteDatabase r1) {
        this.a = r1;
    }

    @Override // androidx.sqlite.db.j
    public String D() {
        return this.a.getPath();
    }

    @Override // androidx.sqlite.db.j
    public void E() {
        this.a.beginTransaction();
    }

    @Override // androidx.sqlite.db.j
    public List<Pair<String, String>> F() {
        return this.a.getAttachedDbs();
    }

    @Override // androidx.sqlite.db.j
    @RequiresApi
    public Cursor G(m r7, CancellationSignal r8) {
        return androidx.sqlite.db.b.c(this.a, r7.a(), c, null, r8, new b(this, r7));
    }

    @Override // androidx.sqlite.db.j
    public void H() {
        this.a.beginTransactionNonExclusive();
    }

    @Override // androidx.sqlite.db.j
    public Cursor I(m r5) {
        return this.a.rawQueryWithFactory(new C0088a(this, r5), r5.a(), c, null);
    }

    @Override // androidx.sqlite.db.j
    public void J(String r2) throws SQLException {
        this.a.execSQL(r2);
    }

    @Override // androidx.sqlite.db.j
    public void L() {
        this.a.setTransactionSuccessful();
    }

    @Override // androidx.sqlite.db.j
    public void M(String r2, Object[] r3) throws SQLException {
        this.a.execSQL(r2, r3);
    }

    @Override // androidx.sqlite.db.j
    public void N() {
        this.a.endTransaction();
    }

    @Override // androidx.sqlite.db.j
    public n U(String r3) {
        return new e(this.a.compileStatement(r3));
    }

    @Override // androidx.sqlite.db.j
    public Cursor X(String r2) {
        return I(new androidx.sqlite.db.a(r2));
    }

    @Override // androidx.sqlite.db.j
    public boolean Y() {
        return this.a.inTransaction();
    }

    @Override // androidx.sqlite.db.j
    @RequiresApi
    public boolean Z() {
        return androidx.sqlite.db.b.b(this.a);
    }

    boolean a(SQLiteDatabase r2) {
        if (this.a != r2) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    @Override // androidx.sqlite.db.j
    public boolean isOpen() {
        return this.a.isOpen();
    }
}
