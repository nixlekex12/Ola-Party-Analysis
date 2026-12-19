package androidx.sqlite.db.framework;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Build;
import androidx.annotation.RequiresApi;
import androidx.sqlite.db.j;
import androidx.sqlite.db.k;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
class b implements k {
    private final Context a;
    private final String b;
    private final k.a c;
    private final boolean d;
    private final Object f;
    private a g;
    private boolean h;

    static class a extends SQLiteOpenHelper {
        final androidx.sqlite.db.framework.a[] a;
        final k.a b;
        private boolean c;

        /* JADX INFO: renamed from: androidx.sqlite.db.framework.b$a$a, reason: collision with other inner class name */
        class C0089a implements DatabaseErrorHandler {
            final /* synthetic */ k.a a;
            final /* synthetic */ androidx.sqlite.db.framework.a[] b;

            C0089a(k.a r1, androidx.sqlite.db.framework.a[] r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // android.database.DatabaseErrorHandler
            public void onCorruption(SQLiteDatabase r3) {
                this.a.c(a.b(this.b, r3));
            }
        }

        a(Context r7, String r8, androidx.sqlite.db.framework.a[] r9, k.a r10) {
            super(r7, r8, null, r10.a, new C0089a(r10, r9));
            this.b = r10;
            this.a = r9;
        }

        static androidx.sqlite.db.framework.a b(androidx.sqlite.db.framework.a[] r2, SQLiteDatabase r3) {
            androidx.sqlite.db.framework.a r1 = r2[0];
            if (r1 != null) goto L5;
        L6:
            r2[0] = new androidx.sqlite.db.framework.a(r3);
        L8:
            return r2[0];
        L5:
            if (r1.a(r3) == true) goto L8;
            goto L6
        }

        androidx.sqlite.db.framework.a a(SQLiteDatabase r2) {
            return b(this.a, r2);
        }

        synchronized j c() {
            monitor-enter(this);
            this.c = false;     // Catch: Throwable -> L12
            SQLiteDatabase r0 = super.getWritableDatabase();     // Catch: Throwable -> L12
            if (this.c == false) goto L9;
            close();     // Catch: Throwable -> L12
            j r1 = c();     // Catch: Throwable -> L12
            monitor-exit(this);
            return r1;
        L9:
            androidx.sqlite.db.framework.a r2 = a(r0);     // Catch: Throwable -> L12
            monitor-exit(this);
            return r2;
        L12:
            th = move-exception;
            throw th;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
        public synchronized void close() {
            monitor-enter(this);
            super.close();     // Catch: Throwable -> L6
            this.a[0] = null;     // Catch: Throwable -> L6
            monitor-exit(this);
            return;
        L6:
            th = move-exception;
            throw th;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onConfigure(SQLiteDatabase r2) {
            this.b.b(a(r2));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase r2) {
            this.b.d(a(r2));
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase r2, int r3, int r4) {
            this.c = true;
            this.b.e(a(r2), r3, r4);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(SQLiteDatabase r2) {
            if (this.c == true) goto L6;
            this.b.f(a(r2));
            return;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase r2, int r3, int r4) {
            this.c = true;
            this.b.g(a(r2), r3, r4);
        }
    }

    b(Context r1, String r2, k.a r3, boolean r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = new Object();
    }

    private a a() {
        Object r0 = this.f;
        monitor-enter(r0);
    L18:
        th = move-exception;
        throw th;
    L5:
        if (this.g != null) goto L15;
        androidx.sqlite.db.framework.a[] r1 = new androidx.sqlite.db.framework.a[1];     // Catch: Throwable -> L18
        if (Build.VERSION.SDK_INT >= 23) goto L9;
    L13:
        this.g = new a(this.a, this.b, r1, this.c);     // Catch: Throwable -> L18
    L14:
        androidx.sqlite.db.b.d(this.g, this.h);     // Catch: Throwable -> L18
        goto L15
    L9:
        if (this.b == null) goto L13;
        if (this.d == false) goto L13;
        File r2 = new File(androidx.sqlite.db.d.a(this.a), this.b);     // Catch: Throwable -> L18
        this.g = new a(this.a, r2.getAbsolutePath(), r1, this.c);     // Catch: Throwable -> L18
    L15:
        a r3 = this.g;     // Catch: Throwable -> L18
        monitor-exit(r0);     // Catch: Throwable -> L18
        return r3;
    }

    @Override // androidx.sqlite.db.k, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        a().close();
    }

    @Override // androidx.sqlite.db.k
    public String getDatabaseName() {
        return this.b;
    }

    @Override // androidx.sqlite.db.k
    @RequiresApi
    public void setWriteAheadLoggingEnabled(boolean r3) {
        Object r0 = this.f;
        monitor-enter(r0);
        a r1 = this.g;     // Catch: Throwable -> L10
        if (r1 == null) goto L7;
        androidx.sqlite.db.b.d(r1, r3);     // Catch: Throwable -> L10
    L7:
        this.h = r3;     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // androidx.sqlite.db.k
    public j z() {
        return a().c();
    }
}
