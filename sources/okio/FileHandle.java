package okio;

import java.io.Closeable;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public abstract class FileHandle implements Closeable {
    private boolean closed;
    private int openStreamCount;
    private final boolean readWrite;

    @Metadata
    private static final class FileHandleSink implements Sink {
        private boolean closed;

        @NotNull
        private final FileHandle fileHandle;
        private long position;

        public FileHandleSink(@NotNull FileHandle r2, long r3) {
            Intrinsics.checkNotNullParameter(r2, "fileHandle");
            this.fileHandle = r2;
            this.position = r3;
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.closed == false) goto L5;
            return;
        L5:
            this.closed = true;
            FileHandle r0 = this.fileHandle;
            monitor-enter(r0);
            FileHandle r1 = this.fileHandle;     // Catch: Throwable -> L18
            FileHandle.access$setOpenStreamCount$p(r1, FileHandle.access$getOpenStreamCount$p(r1) - 1);     // Catch: Throwable -> L18
            if (FileHandle.access$getOpenStreamCount$p(this.fileHandle) == 0) goto L10;
        L16:
            monitor-exit(r0);
            return;
        L10:
            if (FileHandle.access$getClosed$p(this.fileHandle) == false) goto L16;
            Unit r2 = Unit.a;     // Catch: Throwable -> L18
            monitor-exit(r0);
            this.fileHandle.protectedClose();
            return;
        L18:
            th = move-exception;
            throw th;
        }

        @Override // okio.Sink, java.io.Flushable
        public void flush() {
            if ((!this.closed) == false) goto L7;
            this.fileHandle.protectedFlush();
            return;
        L7:
            throw new IllegalStateException("closed".toString());
        }

        public final boolean getClosed() {
            return this.closed;
        }

        @NotNull
        public final FileHandle getFileHandle() {
            return this.fileHandle;
        }

        public final long getPosition() {
            return this.position;
        }

        public final void setClosed(boolean r1) {
            this.closed = r1;
        }

        public final void setPosition(long r1) {
            this.position = r1;
        }

        @Override // okio.Sink
        @NotNull
        public Timeout timeout() {
            return Timeout.NONE;
        }

        @Override // okio.Sink
        public void write(@NotNull Buffer r8, long r9) {
            Intrinsics.checkNotNullParameter(r8, "source");
            if ((!this.closed) == false) goto L7;
            FileHandle.access$writeNoCloseCheck(this.fileHandle, this.position, r8, r9);
            this.position += r9;
            return;
        L7:
            throw new IllegalStateException("closed".toString());
        }
    }

    @Metadata
    private static final class FileHandleSource implements Source {
        private boolean closed;

        @NotNull
        private final FileHandle fileHandle;
        private long position;

        public FileHandleSource(@NotNull FileHandle r2, long r3) {
            Intrinsics.checkNotNullParameter(r2, "fileHandle");
            this.fileHandle = r2;
            this.position = r3;
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.closed == false) goto L5;
            return;
        L5:
            this.closed = true;
            FileHandle r0 = this.fileHandle;
            monitor-enter(r0);
            FileHandle r1 = this.fileHandle;     // Catch: Throwable -> L18
            FileHandle.access$setOpenStreamCount$p(r1, FileHandle.access$getOpenStreamCount$p(r1) - 1);     // Catch: Throwable -> L18
            if (FileHandle.access$getOpenStreamCount$p(this.fileHandle) == 0) goto L10;
        L16:
            monitor-exit(r0);
            return;
        L10:
            if (FileHandle.access$getClosed$p(this.fileHandle) == false) goto L16;
            Unit r2 = Unit.a;     // Catch: Throwable -> L18
            monitor-exit(r0);
            this.fileHandle.protectedClose();
            return;
        L18:
            th = move-exception;
            throw th;
        }

        public final boolean getClosed() {
            return this.closed;
        }

        @NotNull
        public final FileHandle getFileHandle() {
            return this.fileHandle;
        }

        public final long getPosition() {
            return this.position;
        }

        @Override // okio.Source
        public long read(@NotNull Buffer r8, long r9) {
            Intrinsics.checkNotNullParameter(r8, "sink");
            if ((!this.closed) == false) goto L9;
            long r10 = FileHandle.access$readNoCloseCheck(this.fileHandle, this.position, r8, r9);
            if (r10 == (-1)) goto L7;
            this.position += r10;
        L7:
            return r10;
        L9:
            throw new IllegalStateException("closed".toString());
        }

        public final void setClosed(boolean r1) {
            this.closed = r1;
        }

        public final void setPosition(long r1) {
            this.position = r1;
        }

        @Override // okio.Source
        @NotNull
        public Timeout timeout() {
            return Timeout.NONE;
        }
    }

    public FileHandle(boolean r1) {
        this.readWrite = r1;
    }

    public static final /* synthetic */ boolean access$getClosed$p(FileHandle r0) {
        return r0.closed;
    }

    public static final /* synthetic */ int access$getOpenStreamCount$p(FileHandle r0) {
        return r0.openStreamCount;
    }

    public static final /* synthetic */ long access$readNoCloseCheck(FileHandle r0, long r1, Buffer r3, long r4) {
        return r0.readNoCloseCheck(r1, r3, r4);
    }

    public static final /* synthetic */ void access$setOpenStreamCount$p(FileHandle r0, int r1) {
        r0.openStreamCount = r1;
    }

    public static final /* synthetic */ void access$writeNoCloseCheck(FileHandle r0, long r1, Buffer r3, long r4) {
        r0.writeNoCloseCheck(r1, r3, r4);
    }

    private final long readNoCloseCheck(long r16, Buffer r18, long r19) {
        if (r19 < 0) goto L5;
        boolean r4 = true;
    L6:
        if (r4 == false) goto L23;
        long r1 = r16 + r19;
        long r10 = r16;
    L9:
        if (r10 >= r1) goto L21;
        Segment r12 = r18.writableSegment$okio(1);
        byte[] r7 = r12.data;
        int r8 = r12.limit;
        int r5 = protectedRead(r10, r7, r8, (int) Math.min(r1 - r10, 8192 - r8));
        if (r5 == (-1)) goto L13;
        r12.limit += r5;
        long r6 = r5;
        r10 = r10 + r6;
        r18.setSize$okio(r18.size() + r6);
        goto L9
    L13:
        if (r12.pos != r12.limit) goto L16;
        r18.head = r12.pop();
        SegmentPool.recycle(r12);
    L16:
        if (r16 != r10) goto L21;
        return -1;
    L21:
        return r10 - r16;
    L23:
        throw new IllegalArgumentException(("byteCount < 0: " + r19).toString());
    L5:
        r4 = false;
        goto L6
    }

    public static /* synthetic */ Sink sink$default(FileHandle r0, long r1, int r3, Object r4) throws IOException {
        if (r4 != null) goto L9;
        if ((r3 & 1) == 0) goto L7;
        r1 = 0;
    L7:
        return r0.sink(r1);
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sink");
    }

    public static /* synthetic */ Source source$default(FileHandle r0, long r1, int r3, Object r4) throws IOException {
        if (r4 != null) goto L9;
        if ((r3 & 1) == 0) goto L7;
        r1 = 0;
    L7:
        return r0.source(r1);
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: source");
    }

    private final void writeNoCloseCheck(long r9, Buffer r11, long r12) {
        _UtilKt.checkOffsetAndCount(r11.size(), 0, r12);
        long r13 = r12 + r9;
    L4:
        if (r9 >= r13) goto L8;
        Segment r6 = r11.head;
        Intrinsics.e(r6);
        int r7 = (int) Math.min(r13 - r9, r6.limit - r6.pos);
        protectedWrite(r9, r6.data, r6.pos, r7);
        r6.pos += r7;
        long r0 = r7;
        r9 = r9 + r0;
        r11.setSize$okio(r11.size() - r0);
        if (r6.pos != r6.limit) goto L4;
        r11.head = r6.pop();
        SegmentPool.recycle(r6);
        goto L4
    }

    @NotNull
    public final Sink appendingSink() throws IOException {
        return sink(size());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L4:
        if (this.closed == false) goto L8;
        monitor-exit(this);
        return;
    L8:
        this.closed = true;     // Catch: Throwable -> L16
        if (this.openStreamCount == 0) goto L12;
        monitor-exit(this);
        return;
    L12:
        Unit r0 = Unit.a;     // Catch: Throwable -> L16
        monitor-exit(this);
        protectedClose();
    }

    public final void flush() throws IOException {
        if (this.readWrite == false) goto L17;
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L6:
        if ((!this.closed) == false) goto L12;
        Unit r0 = Unit.a;     // Catch: Throwable -> L13
        monitor-exit(this);
        protectedFlush();
        return;
    L12:
        throw new IllegalStateException("closed".toString());     // Catch: Throwable -> L13
    L17:
        throw new IllegalStateException("file handle is read-only".toString());
    }

    public final boolean getReadWrite() {
        return this.readWrite;
    }

    public final long position(@NotNull Sink r5) throws IOException {
        Intrinsics.checkNotNullParameter(r5, "sink");
        if ((r5 instanceof RealBufferedSink) == false) goto L5;
        RealBufferedSink r6 = (RealBufferedSink) r5;
        long r0 = r6.bufferField.size();
        r5 = r6.sink;
    L7:
        if ((r5 instanceof FileHandleSink) == true) goto L9;
    L11:
        boolean r2 = false;
    L12:
        if (r2 == false) goto L20;
        FileHandleSink r7 = (FileHandleSink) r5;
        if ((!r7.getClosed()) == false) goto L18;
        return r7.getPosition() + r0;
    L18:
        throw new IllegalStateException("closed".toString());
    L20:
        throw new IllegalArgumentException("sink was not created by this FileHandle".toString());
    L9:
        if (((FileHandleSink) r5).getFileHandle() != this) goto L11;
        r2 = true;
        goto L12
    L5:
        r0 = 0;
        goto L7
    }

    public final long position(@NotNull Source r5) throws IOException {
        Intrinsics.checkNotNullParameter(r5, "source");
        if ((r5 instanceof RealBufferedSource) == false) goto L5;
        RealBufferedSource r6 = (RealBufferedSource) r5;
        long r0 = r6.bufferField.size();
        r5 = r6.source;
    L7:
        if ((r5 instanceof FileHandleSource) == true) goto L9;
    L11:
        boolean r2 = false;
    L12:
        if (r2 == false) goto L20;
        FileHandleSource r7 = (FileHandleSource) r5;
        if ((!r7.getClosed()) == false) goto L18;
        return r7.getPosition() - r0;
    L18:
        throw new IllegalStateException("closed".toString());
    L20:
        throw new IllegalArgumentException("source was not created by this FileHandle".toString());
    L9:
        if (((FileHandleSource) r5).getFileHandle() != this) goto L11;
        r2 = true;
        goto L12
    L5:
        r0 = 0;
        goto L7
    }

    protected abstract void protectedClose() throws IOException;

    protected abstract void protectedFlush() throws IOException;

    protected abstract int protectedRead(long r1, @NotNull byte[] r3, int r4, int r5) throws IOException;

    protected abstract void protectedResize(long r1) throws IOException;

    protected abstract long protectedSize() throws IOException;

    protected abstract void protectedWrite(long r1, @NotNull byte[] r3, int r4, int r5) throws IOException;

    public final int read(long r2, @NotNull byte[] r4, int r5, int r6) throws IOException {
        Intrinsics.checkNotNullParameter(r4, "array");
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L5:
        if ((!this.closed) == false) goto L11;
        Unit r0 = Unit.a;     // Catch: Throwable -> L12
        monitor-exit(this);
        return protectedRead(r2, r4, r5, r6);
    L11:
        throw new IllegalStateException("closed".toString());     // Catch: Throwable -> L12
    }

    public final long read(long r2, @NotNull Buffer r4, long r5) throws IOException {
        Intrinsics.checkNotNullParameter(r4, "sink");
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L5:
        if ((!this.closed) == false) goto L11;
        Unit r0 = Unit.a;     // Catch: Throwable -> L12
        monitor-exit(this);
        return readNoCloseCheck(r2, r4, r5);
    L11:
        throw new IllegalStateException("closed".toString());     // Catch: Throwable -> L12
    }

    public final void reposition(@NotNull Sink r7, long r8) throws IOException {
        Intrinsics.checkNotNullParameter(r7, "sink");
        boolean r3 = false;
        if ((r7 instanceof RealBufferedSink) == false) goto L18;
        RealBufferedSink r9 = (RealBufferedSink) r7;
        Sink r0 = r9.sink;
        if ((r0 instanceof FileHandleSink) == true) goto L7;
    L9:
        if (r3 == false) goto L16;
        FileHandleSink r1 = (FileHandleSink) r0;
        if ((!r1.getClosed()) == false) goto L14;
        r9.emit();
        r1.setPosition(r8);
        return;
    L14:
        throw new IllegalStateException("closed".toString());
    L16:
        throw new IllegalArgumentException("sink was not created by this FileHandle".toString());
    L7:
        if (((FileHandleSink) r0).getFileHandle() != this) goto L9;
        r3 = true;
        goto L9
    L18:
        if ((r7 instanceof FileHandleSink) == true) goto L20;
    L22:
        if (r3 == false) goto L30;
        FileHandleSink r10 = (FileHandleSink) r7;
        if ((!r10.getClosed()) == false) goto L28;
        r10.setPosition(r8);
        return;
    L28:
        throw new IllegalStateException("closed".toString());
    L30:
        throw new IllegalArgumentException("sink was not created by this FileHandle".toString());
    L20:
        if (((FileHandleSink) r7).getFileHandle() != this) goto L22;
        r3 = true;
        goto L22
    }

    public final void reposition(@NotNull Source r11, long r12) throws IOException {
        Intrinsics.checkNotNullParameter(r11, "source");
        boolean r3 = false;
        if ((r11 instanceof RealBufferedSource) == false) goto L26;
        RealBufferedSource r13 = (RealBufferedSource) r11;
        Source r0 = r13.source;
        if ((r0 instanceof FileHandleSource) == true) goto L7;
    L9:
        boolean r5 = false;
    L10:
        if (r5 == false) goto L24;
        FileHandleSource r1 = (FileHandleSource) r0;
        if ((!r1.getClosed()) == false) goto L22;
        long r2 = r13.bufferField.size();
        long r6 = r12 - (r1.getPosition() - r2);
        if (0 <= r6) goto L16;
    L18:
        if (r3 == false) goto L20;
        r13.skip(r6);
        return;
    L20:
        r13.bufferField.clear();
        r1.setPosition(r12);
        return;
    L16:
        if (r6 >= r2) goto L18;
        r3 = true;
        goto L18
    L22:
        throw new IllegalStateException("closed".toString());
    L24:
        throw new IllegalArgumentException("source was not created by this FileHandle".toString());
    L7:
        if (((FileHandleSource) r0).getFileHandle() != this) goto L9;
        r5 = true;
        goto L10
    L26:
        if ((r11 instanceof FileHandleSource) == true) goto L28;
    L30:
        if (r3 == false) goto L38;
        FileHandleSource r14 = (FileHandleSource) r11;
        if ((!r14.getClosed()) == false) goto L36;
        r14.setPosition(r12);
        return;
    L36:
        throw new IllegalStateException("closed".toString());
    L38:
        throw new IllegalArgumentException("source was not created by this FileHandle".toString());
    L28:
        if (((FileHandleSource) r11).getFileHandle() != this) goto L30;
        r3 = true;
        goto L30
    }

    public final void resize(long r2) throws IOException {
        if (this.readWrite == false) goto L17;
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L6:
        if ((!this.closed) == false) goto L12;
        Unit r0 = Unit.a;     // Catch: Throwable -> L13
        monitor-exit(this);
        protectedResize(r2);
        return;
    L12:
        throw new IllegalStateException("closed".toString());     // Catch: Throwable -> L13
    L17:
        throw new IllegalStateException("file handle is read-only".toString());
    }

    @NotNull
    public final Sink sink(long r2) throws IOException {
        if (this.readWrite == false) goto L17;
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L6:
        if ((!this.closed) == false) goto L12;
        this.openStreamCount++;     // Catch: Throwable -> L13
        monitor-exit(this);
        return new FileHandleSink(this, r2);
    L12:
        throw new IllegalStateException("closed".toString());     // Catch: Throwable -> L13
    L17:
        throw new IllegalStateException("file handle is read-only".toString());
    }

    public final long size() throws IOException {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if ((!this.closed) == false) goto L10;
        Unit r0 = Unit.a;     // Catch: Throwable -> L11
        monitor-exit(this);
        return protectedSize();
    L10:
        throw new IllegalStateException("closed".toString());     // Catch: Throwable -> L11
    }

    @NotNull
    public final Source source(long r2) throws IOException {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if ((!this.closed) == false) goto L10;
        this.openStreamCount++;     // Catch: Throwable -> L11
        monitor-exit(this);
        return new FileHandleSource(this, r2);
    L10:
        throw new IllegalStateException("closed".toString());     // Catch: Throwable -> L11
    }

    public final void write(long r2, @NotNull Buffer r4, long r5) throws IOException {
        Intrinsics.checkNotNullParameter(r4, "source");
        if (this.readWrite == false) goto L17;
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L6:
        if ((!this.closed) == false) goto L12;
        Unit r0 = Unit.a;     // Catch: Throwable -> L13
        monitor-exit(this);
        writeNoCloseCheck(r2, r4, r5);
        return;
    L12:
        throw new IllegalStateException("closed".toString());     // Catch: Throwable -> L13
    L17:
        throw new IllegalStateException("file handle is read-only".toString());
    }

    public final void write(long r2, @NotNull byte[] r4, int r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "array");
        if (this.readWrite == false) goto L17;
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L6:
        if ((!this.closed) == false) goto L12;
        Unit r0 = Unit.a;     // Catch: Throwable -> L13
        monitor-exit(this);
        protectedWrite(r2, r4, r5, r6);
        return;
    L12:
        throw new IllegalStateException("closed".toString());     // Catch: Throwable -> L13
    L17:
        throw new IllegalStateException("file handle is read-only".toString());
    }
}
