package androidx.room;

import android.content.ContentResolver;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.database.SQLException;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class i implements androidx.sqlite.db.k, o {

    @NonNull
    private final androidx.sqlite.db.k a;

    @NonNull
    private final a b;

    @NonNull
    private final androidx.room.a c;

    static final class a implements androidx.sqlite.db.j {

        @NonNull
        private final androidx.room.a a;

        a(@NonNull androidx.room.a r1) {
            this.a = r1;
        }

        public static /* synthetic */ Object a(String r0, Object[] r1, androidx.sqlite.db.j r2) {
            return g(r0, r1, r2);
        }

        public static /* synthetic */ Object b(String r0, androidx.sqlite.db.j r1) {
            return e(r0, r1);
        }

        public static /* synthetic */ Boolean c(androidx.sqlite.db.j r0) {
            return h(r0);
        }

        public static /* synthetic */ Object d(androidx.sqlite.db.j r0) {
            return i(r0);
        }

        private static /* synthetic */ Object e(String r0, androidx.sqlite.db.j r1) {
            r1.J(r0);
            return null;
        }

        private static /* synthetic */ Object g(String r0, Object[] r1, androidx.sqlite.db.j r2) {
            r2.M(r0, r1);
            return null;
        }

        private static /* synthetic */ Boolean h(androidx.sqlite.db.j r0) {
            return Boolean.valueOf(r0.Z());
        }

        private static /* synthetic */ Object i(androidx.sqlite.db.j r0) {
            return null;
        }

        @Override // androidx.sqlite.db.j
        public String D() {
            return (String) this.a.c(new h());
        }

        @Override // androidx.sqlite.db.j
        public void E() {
            this.a.e().E();     // Catch: Throwable -> L5
            return;
        L5:
            th = move-exception;
            this.a.b();
            throw th;
        }

        @Override // androidx.sqlite.db.j
        public List<Pair<String, String>> F() {
            return (List) this.a.c(new d());
        }

        @Override // androidx.sqlite.db.j
        @RequiresApi
        public Cursor G(androidx.sqlite.db.m r2, CancellationSignal r3) {
            Cursor r4 = this.a.e().G(r2, r3);     // Catch: Throwable -> L5
            return new c(r4, this.a);
        L5:
            th = move-exception;
            this.a.b();
            throw th;
        }

        @Override // androidx.sqlite.db.j
        public void H() {
            this.a.e().H();     // Catch: Throwable -> L5
            return;
        L5:
            th = move-exception;
            this.a.b();
            throw th;
        }

        @Override // androidx.sqlite.db.j
        public Cursor I(androidx.sqlite.db.m r3) {
            Cursor r4 = this.a.e().I(r3);     // Catch: Throwable -> L5
            return new c(r4, this.a);
        L5:
            th = move-exception;
            this.a.b();
            throw th;
        }

        @Override // androidx.sqlite.db.j
        public void J(final String r3) throws SQLException {
            this.a.c(new f(r3));
        }

        @Override // androidx.sqlite.db.j
        public void L() {
            androidx.sqlite.db.j r0 = this.a.d();
            if (r0 == null) goto L7;
            r0.L();
            return;
        L7:
            throw new IllegalStateException("setTransactionSuccessful called but delegateDb is null");
        }

        @Override // androidx.sqlite.db.j
        public void M(final String r3, final Object[] r4) throws SQLException {
            this.a.c(new g(r3, r4));
        }

        @Override // androidx.sqlite.db.j
        public void N() {
            if (this.a.d() == null) goto L11;
            this.a.d().N();     // Catch: Throwable -> L7
            this.a.b();
            return;
        L7:
            th = move-exception;
            this.a.b();
            throw th;
        L11:
            throw new IllegalStateException("End transaction called but delegateDb is null");
        }

        @Override // androidx.sqlite.db.j
        public androidx.sqlite.db.n U(String r3) {
            return new b(r3, this.a);
        }

        @Override // androidx.sqlite.db.j
        public Cursor X(String r3) {
            Cursor r4 = this.a.e().X(r3);     // Catch: Throwable -> L5
            return new c(r4, this.a);
        L5:
            th = move-exception;
            this.a.b();
            throw th;
        }

        @Override // androidx.sqlite.db.j
        public boolean Y() {
            if (this.a.d() != null) goto L7;
            return false;
        L7:
            return ((Boolean) this.a.c(new androidx.room.c())).booleanValue();
        }

        @Override // androidx.sqlite.db.j
        @RequiresApi
        public boolean Z() {
            return ((Boolean) this.a.c(new androidx.room.b())).booleanValue();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.a.a();
        }

        @Override // androidx.sqlite.db.j
        public boolean isOpen() {
            androidx.sqlite.db.j r0 = this.a.d();
            if (r0 != null) goto L7;
            return false;
        L7:
            return r0.isOpen();
        }

        void j() {
            this.a.c(new e());
        }
    }

    private static class b implements androidx.sqlite.db.n {
        private final String a;
        private final ArrayList<Object> b;
        private final androidx.room.a c;

        b(String r2, androidx.room.a r3) {
            this.b = new ArrayList();
            this.a = r2;
            this.c = r3;
        }

        public static /* synthetic */ Object a(b r0, androidx.arch.core.util.a r1, androidx.sqlite.db.j r2) {
            return r0.d(r1, r2);
        }

        private void b(androidx.sqlite.db.n r5) {
            int r0 = 0;
        L4:
            if (r0 >= this.b.size()) goto L21;
            int r1 = r0 + 1;
            Object r2 = this.b.get(r0);
            if (r2 != null) goto L9;
            r5.t(r1);
        L20:
            r0 = r1;
            goto L4
        L9:
            if ((r2 instanceof Long) == false) goto L12;
            r5.o(r1, ((Long) r2).longValue());
            goto L20
        L12:
            if ((r2 instanceof Double) == false) goto L15;
            r5.x(r1, ((Double) r2).doubleValue());
            goto L20
        L15:
            if ((r2 instanceof String) == false) goto L18;
            r5.l(r1, (String) r2);
            goto L20
        L18:
            if ((r2 instanceof byte[]) == false) goto L20;
            r5.q(r1, (byte[]) r2);
            goto L20
        }

        private <T> T c(final androidx.arch.core.util.a<androidx.sqlite.db.n, T> r3) {
            return (T) this.c.c(new l(this, r3));
        }

        private /* synthetic */ Object d(androidx.arch.core.util.a r2, androidx.sqlite.db.j r3) {
            androidx.sqlite.db.n r4 = r3.U(this.a);
            b(r4);
            return r2.apply(r4);
        }

        private void e(int r4, Object r5) {
            int r6 = r4 - 1;
            if (r6 < this.b.size()) goto L7;
            int r0 = this.b.size();
        L5:
            if (r0 > r6) goto L7;
            this.b.add(null);
            r0 = r0 + 1;
        L7:
            this.b.set(r6, r5);
        }

        @Override // androidx.sqlite.db.n
        public long S() {
            return ((Long) c(new k())).longValue();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        @Override // androidx.sqlite.db.l
        public void l(int r1, String r2) {
            e(r1, r2);
        }

        @Override // androidx.sqlite.db.l
        public void o(int r1, long r2) {
            e(r1, Long.valueOf(r2));
        }

        @Override // androidx.sqlite.db.l
        public void q(int r1, byte[] r2) {
            e(r1, r2);
        }

        @Override // androidx.sqlite.db.l
        public void t(int r2) {
            e(r2, null);
        }

        @Override // androidx.sqlite.db.l
        public void x(int r1, double r2) {
            e(r1, Double.valueOf(r2));
        }

        @Override // androidx.sqlite.db.n
        public int y() {
            return ((Integer) c(new j())).intValue();
        }
    }

    private static final class c implements Cursor {
        private final Cursor a;
        private final androidx.room.a b;

        c(Cursor r1, androidx.room.a r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.a.close();
            this.b.b();
        }

        @Override // android.database.Cursor
        public void copyStringToBuffer(int r2, CharArrayBuffer r3) {
            this.a.copyStringToBuffer(r2, r3);
        }

        @Override // android.database.Cursor
        @Deprecated
        public void deactivate() {
            this.a.deactivate();
        }

        @Override // android.database.Cursor
        public byte[] getBlob(int r2) {
            return this.a.getBlob(r2);
        }

        @Override // android.database.Cursor
        public int getColumnCount() {
            return this.a.getColumnCount();
        }

        @Override // android.database.Cursor
        public int getColumnIndex(String r2) {
            return this.a.getColumnIndex(r2);
        }

        @Override // android.database.Cursor
        public int getColumnIndexOrThrow(String r2) throws IllegalArgumentException {
            return this.a.getColumnIndexOrThrow(r2);
        }

        @Override // android.database.Cursor
        public String getColumnName(int r2) {
            return this.a.getColumnName(r2);
        }

        @Override // android.database.Cursor
        public String[] getColumnNames() {
            return this.a.getColumnNames();
        }

        @Override // android.database.Cursor
        public int getCount() {
            return this.a.getCount();
        }

        @Override // android.database.Cursor
        public double getDouble(int r3) {
            return this.a.getDouble(r3);
        }

        @Override // android.database.Cursor
        public Bundle getExtras() {
            return this.a.getExtras();
        }

        @Override // android.database.Cursor
        public float getFloat(int r2) {
            return this.a.getFloat(r2);
        }

        @Override // android.database.Cursor
        public int getInt(int r2) {
            return this.a.getInt(r2);
        }

        @Override // android.database.Cursor
        public long getLong(int r3) {
            return this.a.getLong(r3);
        }

        @Override // android.database.Cursor
        @RequiresApi
        public Uri getNotificationUri() {
            return androidx.sqlite.db.c.a(this.a);
        }

        @Override // android.database.Cursor
        @Nullable
        @RequiresApi
        public List<Uri> getNotificationUris() {
            return androidx.sqlite.db.i.a(this.a);
        }

        @Override // android.database.Cursor
        public int getPosition() {
            return this.a.getPosition();
        }

        @Override // android.database.Cursor
        public short getShort(int r2) {
            return this.a.getShort(r2);
        }

        @Override // android.database.Cursor
        public String getString(int r2) {
            return this.a.getString(r2);
        }

        @Override // android.database.Cursor
        public int getType(int r2) {
            return this.a.getType(r2);
        }

        @Override // android.database.Cursor
        public boolean getWantsAllOnMoveCalls() {
            return this.a.getWantsAllOnMoveCalls();
        }

        @Override // android.database.Cursor
        public boolean isAfterLast() {
            return this.a.isAfterLast();
        }

        @Override // android.database.Cursor
        public boolean isBeforeFirst() {
            return this.a.isBeforeFirst();
        }

        @Override // android.database.Cursor
        public boolean isClosed() {
            return this.a.isClosed();
        }

        @Override // android.database.Cursor
        public boolean isFirst() {
            return this.a.isFirst();
        }

        @Override // android.database.Cursor
        public boolean isLast() {
            return this.a.isLast();
        }

        @Override // android.database.Cursor
        public boolean isNull(int r2) {
            return this.a.isNull(r2);
        }

        @Override // android.database.Cursor
        public boolean move(int r2) {
            return this.a.move(r2);
        }

        @Override // android.database.Cursor
        public boolean moveToFirst() {
            return this.a.moveToFirst();
        }

        @Override // android.database.Cursor
        public boolean moveToLast() {
            return this.a.moveToLast();
        }

        @Override // android.database.Cursor
        public boolean moveToNext() {
            return this.a.moveToNext();
        }

        @Override // android.database.Cursor
        public boolean moveToPosition(int r2) {
            return this.a.moveToPosition(r2);
        }

        @Override // android.database.Cursor
        public boolean moveToPrevious() {
            return this.a.moveToPrevious();
        }

        @Override // android.database.Cursor
        public void registerContentObserver(ContentObserver r2) {
            this.a.registerContentObserver(r2);
        }

        @Override // android.database.Cursor
        public void registerDataSetObserver(DataSetObserver r2) {
            this.a.registerDataSetObserver(r2);
        }

        @Override // android.database.Cursor
        @Deprecated
        public boolean requery() {
            return this.a.requery();
        }

        @Override // android.database.Cursor
        public Bundle respond(Bundle r2) {
            return this.a.respond(r2);
        }

        @Override // android.database.Cursor
        @RequiresApi
        public void setExtras(Bundle r2) {
            androidx.sqlite.db.f.a(this.a, r2);
        }

        @Override // android.database.Cursor
        public void setNotificationUri(ContentResolver r2, Uri r3) {
            this.a.setNotificationUri(r2, r3);
        }

        @Override // android.database.Cursor
        @RequiresApi
        public void setNotificationUris(@NonNull ContentResolver r2, @NonNull List<Uri> r3) {
            androidx.sqlite.db.i.b(this.a, r2, r3);
        }

        @Override // android.database.Cursor
        public void unregisterContentObserver(ContentObserver r2) {
            this.a.unregisterContentObserver(r2);
        }

        @Override // android.database.Cursor
        public void unregisterDataSetObserver(DataSetObserver r2) {
            this.a.unregisterDataSetObserver(r2);
        }
    }

    i(@NonNull androidx.sqlite.db.k r1, @NonNull androidx.room.a r2) {
        this.a = r1;
        this.c = r2;
        r2.f(r1);
        this.b = new a(r2);
    }

    @NonNull
    androidx.room.a a() {
        return this.c;
    }

    @Override // androidx.sqlite.db.k, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.b.close();     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        androidx.room.util.e.a(e);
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
    @NonNull
    @RequiresApi
    public androidx.sqlite.db.j z() {
        this.b.j();
        return this.b;
    }
}
