package androidx.room;

import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
class t0 implements androidx.sqlite.db.k, o {

    @NonNull
    private final Context a;

    @Nullable
    private final String b;

    @Nullable
    private final File c;

    @Nullable
    private final Callable<InputStream> d;
    private final int f;

    @NonNull
    private final androidx.sqlite.db.k g;

    @Nullable
    private n h;
    private boolean i;

    t0(@NonNull Context r1, @Nullable String r2, @Nullable File r3, @Nullable Callable<InputStream> r4, int r5, @NonNull androidx.sqlite.db.k r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    private void a(File r5, boolean r6) throws IOException {
        if (this.b == null) goto L7;
        InputStream r0 = this.a.getAssets().open(this.b);
    L5:
        ReadableByteChannel r1 = Channels.newChannel(r0);
    L13:
        File r2 = File.createTempFile("room-copy-helper", ".tmp", this.a.getCacheDir());
        r2.deleteOnExit();
        androidx.room.util.d.a(r1, new FileOutputStream(r2).getChannel());
        File r3 = r5.getParentFile();
        if (r3 != null) goto L16;
    L22:
        b(r2, r6);
        if (r2.renameTo(r5) == false) goto L26;
        return;
    L26:
        throw new IOException("Failed to move intermediate file (" + r2.getAbsolutePath() + ") to destination (" + r5.getAbsolutePath() + ").");
    L16:
        if (r3.exists() == true) goto L22;
        if (r3.mkdirs() == true) goto L22;
        throw new IOException("Failed to create directories for " + r5.getAbsolutePath());
    L7:
        if (this.c == null) goto L9;
        r1 = new FileInputStream(this.c).getChannel();
        goto L13
    L9:
        Callable<InputStream> r4 = this.d;
        if (r4 == null) goto L31;
        r0 = r4.call();     // Catch: Exception -> L27
    L27:
        e = move-exception;
        throw new IOException("inputStreamCallable exception on call", e);
    L31:
        throw new IllegalStateException("copyFromAssetPath, copyFromFile and copyFromInputStream are all null!");
    }

    private void b(File r1, boolean r2) {
        n r3 = this.h;
        if (r3 == null) goto L6;
        r3.getClass();
        return;
    }

    private void d(boolean r9) {
        String r1 = getDatabaseName();
        File r2 = this.a.getDatabasePath(r1);
        n r3 = this.h;
        if (r3 != null) goto L5;
    L8:
        boolean r4 = true;
    L9:
        androidx.room.util.a r5 = new androidx.room.util.a(r1, this.a.getFilesDir(), r4);
        r5.b();     // Catch: Throwable -> L45
        if (r2.exists() == true) goto L20;
        a(r2, r9);     // Catch: IOException -> L16 Throwable -> L45
        r5.c();
        return;
    L16:
        e = move-exception;
        throw new RuntimeException("Unable to copy database file.", e);     // Catch: Throwable -> L45
    L20:
        if (this.h != null) goto L48;
        r5.c();
        return;
    L48:
        int r6 = androidx.room.util.c.c(r2);     // Catch: IOException -> L41 Throwable -> L45
        int r7 = this.f;     // Catch: Throwable -> L45
        if (r6 != r7) goto L29;
        r5.c();
        return;
    L29:
        if (this.h.a(r6, r7) == false) goto L33;
        r5.c();
        return;
    L33:
        if (this.a.deleteDatabase(r1) == true) goto L50;
        Log.w("ROOM", "Failed to delete database file (" + r1 + ") for a copy destructive migration.");     // Catch: Throwable -> L45
    L39:
        r5.c();
        return;
    L50:
        a(r2, r9);     // Catch: IOException -> L36 Throwable -> L45
    L36:
        e = move-exception;
        Log.w("ROOM", "Unable to copy database file.", e);     // Catch: Throwable -> L45
        goto L39
    L41:
        e = move-exception;
        Log.w("ROOM", "Unable to read database version.", e);     // Catch: Throwable -> L45
        r5.c();
        return;
    L45:
        th = move-exception;
        r5.c();
        throw th;
    L5:
        if (r3.l == true) goto L8;
        r4 = false;
        goto L9
    }

    void c(@Nullable n r1) {
        this.h = r1;
    }

    @Override // androidx.sqlite.db.k, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        monitor-enter(this);
        this.g.close();     // Catch: Throwable -> L6
        this.i = false;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // androidx.sqlite.db.k
    public String getDatabaseName() {
        return this.g.getDatabaseName();
    }

    @Override // androidx.room.o
    @NonNull
    public androidx.sqlite.db.k getDelegate() {
        return this.g;
    }

    @Override // androidx.sqlite.db.k
    @RequiresApi
    public void setWriteAheadLoggingEnabled(boolean r2) {
        this.g.setWriteAheadLoggingEnabled(r2);
    }

    @Override // androidx.sqlite.db.k
    public synchronized androidx.sqlite.db.j z() {
        monitor-enter(this);
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.i == true) goto L6;
        d(true);     // Catch: Throwable -> L9
        this.i = true;     // Catch: Throwable -> L9
    L6:
        androidx.sqlite.db.j r0 = this.g.z();     // Catch: Throwable -> L9
        monitor-exit(this);
        return r0;
    }
}
