package com.facebook.soloader;

import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements Closeable {
    private FileOutputStream a;

    @Nullable
    private FileLock b;

    private k(File r1, boolean r2) throws IOException {
        a(r1, r2);
    }

    private void a(File r2, boolean r3) throws IOException {
        FileOutputStream r0 = new FileOutputStream(r2);
        this.a = r0;
        if (r3 == true) goto L18;
        FileLock r4 = r0.getChannel().lock();     // Catch: Throwable -> L12
    L15:
    L8:
        if (r4 != null) goto L10;
        this.a.close();
    L10:
        this.b = r4;
        return;
    L18:
        r4 = r0.getChannel().tryLock();     // Catch: IOException -> L6 Throwable -> L12
    L6:
        r4 = null;
    L12:
        th = move-exception;
        this.a.close();
        throw th;
    }

    public static k b(File r2) throws IOException {
        return new k(r2, false);
    }

    @Nullable
    public static k c(File r2) throws IOException {
        k r0 = new k(r2, true);
        if (r0.b != null) goto L6;
        r0.close();
        return null;
    L6:
        return r0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        FileLock r0 = this.b;     // Catch: Throwable -> L7
        if (r0 == null) goto L5;
        r0.release();     // Catch: Throwable -> L7
    L5:
        this.a.close();
        return;
    L7:
        th = move-exception;
        this.a.close();
        throw th;
    }
}
