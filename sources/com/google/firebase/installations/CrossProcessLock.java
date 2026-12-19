package com.google.firebase.installations;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;

/* JADX INFO: loaded from: classes2.dex */
class CrossProcessLock {
    private final FileChannel channel;
    private final FileLock lock;

    private CrossProcessLock(FileChannel r1, FileLock r2) {
        this.channel = r1;
        this.lock = r2;
    }

    static CrossProcessLock acquire(Context r4, String r5) {
        FileChannel r6 = new RandomAccessFile(new File(r4.getFilesDir(), r5), "rw").getChannel();     // Catch: OverlappingFileLockException -> L19 Error -> L21 Throwable -> L23
        FileLock r7 = r6.lock();     // Catch: OverlappingFileLockException -> L13 Throwable -> L15 IOException -> L17
        return new CrossProcessLock(r6, r7);
    L11:
        e = e;
    L25:
        Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
        if (r7 != null) goto L36;
    L30:
        if (r6 != null) goto L34;
    L32:
        return null;
    L34:
        r6.close();     // Catch: IOException -> L33
        goto L32
    L36:
        r7.release();     // Catch: IOException -> L29
    L9:
        e = e;
    L7:
        e = e;
    L15:
        e = e;
        r7 = null;
    L23:
        e = e;
        r6 = null;
        r7 = null;
        goto L25
    }

    void releaseAndClose() {
        this.lock.release();     // Catch: IOException -> L4
        this.channel.close();     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e);
    }
}
