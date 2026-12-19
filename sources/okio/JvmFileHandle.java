package okio;

import java.io.RandomAccessFile;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class JvmFileHandle extends FileHandle {

    @NotNull
    private final RandomAccessFile randomAccessFile;

    public JvmFileHandle(boolean r2, @NotNull RandomAccessFile r3) {
        Intrinsics.checkNotNullParameter(r3, "randomAccessFile");
        super(r2);
        this.randomAccessFile = r3;
    }

    @Override // okio.FileHandle
    protected synchronized void protectedClose() {
        monitor-enter(this);
        this.randomAccessFile.close();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // okio.FileHandle
    protected synchronized void protectedFlush() {
        monitor-enter(this);
        this.randomAccessFile.getFD().sync();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // okio.FileHandle
    protected synchronized int protectedRead(long r2, @NotNull byte[] r4, int r5, int r6) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r4, "array");     // Catch: Throwable -> L14
        this.randomAccessFile.seek(r2);     // Catch: Throwable -> L14
        int r3 = 0;
    L4:
        if (r3 >= r6) goto L12;
        int r7 = this.randomAccessFile.read(r4, r5, r6 - r3);     // Catch: Throwable -> L14
        if (r7 == (-1)) goto L8;
        r3 = r3 + r7;
        goto L4
    L8:
        if (r3 != 0) goto L12;
        monitor-exit(this);
        return -1;
    L12:
        monitor-exit(this);
        return r3;
    L14:
        th = move-exception;
        throw th;
    }

    @Override // okio.FileHandle
    protected synchronized void protectedResize(long r8) {
        monitor-enter(this);
        long r1 = size();     // Catch: Throwable -> L9
        long r3 = r8 - r1;     // Catch: Throwable -> L9
        if (r3 <= 0) goto L6;
        int r5 = (int) r3;     // Catch: Throwable -> L9
        protectedWrite(r1, new byte[r5], 0, r5);     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);
        return;
    L6:
        this.randomAccessFile.setLength(r8);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    @Override // okio.FileHandle
    protected synchronized long protectedSize() {
        monitor-enter(this);
        long r0 = this.randomAccessFile.length();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // okio.FileHandle
    protected synchronized void protectedWrite(long r2, @NotNull byte[] r4, int r5, int r6) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r4, "array");     // Catch: Throwable -> L6
        this.randomAccessFile.seek(r2);     // Catch: Throwable -> L6
        this.randomAccessFile.write(r4, r5, r6);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
