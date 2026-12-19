package okhttp3.internal.http2;

import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Headers;
import okhttp3.internal.Util;
import okio.AsyncTimeout;
import okio.Buffer;
import okio.BufferedSource;
import okio.Sink;
import okio.Source;
import okio.Timeout;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class Http2Stream {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private final Http2Connection connection;

    @Nullable
    private ErrorCode errorCode;

    @Nullable
    private IOException errorException;
    private boolean hasResponseHeaders;

    @NotNull
    private final ArrayDeque<Headers> headersQueue;
    private final int id;
    private long readBytesAcknowledged;
    private long readBytesTotal;

    @NotNull
    private final StreamTimeout readTimeout;

    @NotNull
    private final FramingSink sink;

    @NotNull
    private final FramingSource source;
    private long writeBytesMaximum;
    private long writeBytesTotal;

    @NotNull
    private final StreamTimeout writeTimeout;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public final class FramingSink implements Sink {
        private boolean closed;
        private boolean finished;

        @NotNull
        private final Buffer sendBuffer;
        final /* synthetic */ Http2Stream this$0;

        @Nullable
        private Headers trailers;

        public FramingSink(Http2Stream r2, boolean r3) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            this.this$0 = r2;
            this.finished = r3;
            this.sendBuffer = new Buffer();
        }

        public /* synthetic */ FramingSink(Http2Stream r1, boolean r2, int r3, DefaultConstructorMarker r4) {
            this.this$0 = r1;
            if ((r3 & 1) == 0) goto L5;
            r2 = false;
        L5:
            this(r1, r2);
        }

        private final void emitFrame(boolean r12) throws IOException {
            Http2Stream r0 = this.this$0;
            monitor-enter(r0);
            r0.getWriteTimeout$okhttp().enter();     // Catch: Throwable -> L33
        L36:
        L30:
            th = move-exception;
            r0.getWriteTimeout$okhttp().exitAndThrowIfTimedOut();     // Catch: Throwable -> L33
            throw th;     // Catch: Throwable -> L33
        L6:
            if (r0.getWriteBytesTotal() < r0.getWriteBytesMaximum()) goto L15;
            if (getFinished() == true) goto L15;
            if (getClosed() == true) goto L15;
            if (r0.getErrorCode$okhttp() != null) goto L15;
            r0.waitForIo$okhttp();     // Catch: Throwable -> L30
        L15:
            r0.getWriteTimeout$okhttp().exitAndThrowIfTimedOut();     // Catch: Throwable -> L33
            r0.checkOutNotClosed$okhttp();     // Catch: Throwable -> L33
            long r9 = Math.min(r0.getWriteBytesMaximum() - r0.getWriteBytesTotal(), this.sendBuffer.size());     // Catch: Throwable -> L33
            r0.setWriteBytesTotal$okhttp(r0.getWriteBytesTotal() + r9);     // Catch: Throwable -> L33
            if (r12 == true) goto L18;
        L20:
            boolean r7 = false;
        L21:
            Unit r13 = Unit.a;     // Catch: Throwable -> L33
            monitor-exit(r0);
            this.this$0.getWriteTimeout$okhttp().enter();
            this.this$0.getConnection().writeData(this.this$0.getId(), r7, this.sendBuffer, r9);     // Catch: Throwable -> L27
            this.this$0.getWriteTimeout$okhttp().exitAndThrowIfTimedOut();
            return;
        L27:
            th = move-exception;
            this.this$0.getWriteTimeout$okhttp().exitAndThrowIfTimedOut();
            throw th;
        L18:
            if (r9 != this.sendBuffer.size()) goto L20;
            r7 = true;
        L33:
            th = move-exception;
            throw th;
        }

        @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            Http2Stream r0 = this.this$0;
            if (Util.assertionsEnabled == true) goto L5;
        L9:
            Http2Stream r1 = this.this$0;
            monitor-enter(r1);
        L51:
            th = move-exception;
            throw th;
        L12:
            if (getClosed() == false) goto L16;
            monitor-exit(r1);
            return;
        L16:
            if (r1.getErrorCode$okhttp() != null) goto L18;
            boolean r2 = true;
        L19:
            Unit r4 = Unit.a;     // Catch: Throwable -> L51
            monitor-exit(r1);
            if (this.this$0.getSink$okhttp().finished == false) goto L24;
        L42:
            Http2Stream r3 = this.this$0;
            monitor-enter(r3);
            setClosed(true);     // Catch: Throwable -> L48
            Unit r5 = Unit.a;     // Catch: Throwable -> L48
            monitor-exit(r3);
            this.this$0.getConnection().flush();
            this.this$0.cancelStreamIfNecessary$okhttp();
            return;
        L48:
            th = move-exception;
            throw th;
        L24:
            if (this.sendBuffer.size() <= 0) goto L26;
            boolean r6 = true;
        L28:
            if (this.trailers == null) goto L30;
            boolean r7 = true;
        L31:
            if (r7 == true) goto L33;
            if (r6 == true) goto L38;
            if (r2 == false) goto L42;
            this.this$0.getConnection().writeData(this.this$0.getId(), true, null, 0);
        L38:
            if (this.sendBuffer.size() <= 0) goto L42;
            emitFrame(true);
        L33:
            if (this.sendBuffer.size() <= 0) goto L35;
            emitFrame(false);
            goto L33
        L35:
            Http2Connection r8 = this.this$0.getConnection();
            int r9 = this.this$0.getId();
            Headers r10 = this.trailers;
            Intrinsics.e(r10);
            r8.writeHeaders$okhttp(r9, r2, Util.toHeaderList(r10));
            goto L42
        L30:
            r7 = false;
            goto L31
        L26:
            r6 = false;
            goto L28
        L18:
            r2 = false;
            goto L19
        L5:
            if (Thread.holdsLock(r0) == false) goto L9;
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + r0);
        }

        @Override // okio.Sink, java.io.Flushable
        public void flush() throws IOException {
            Http2Stream r0 = this.this$0;
            if (Util.assertionsEnabled == true) goto L5;
        L9:
            Http2Stream r1 = this.this$0;
            monitor-enter(r1);
            r1.checkOutNotClosed$okhttp();     // Catch: Throwable -> L17
            Unit r2 = Unit.a;     // Catch: Throwable -> L17
            monitor-exit(r1);
        L14:
            if (this.sendBuffer.size() <= 0) goto L16;
            emitFrame(false);
            this.this$0.getConnection().flush();
            goto L14
        L16:
            return;
        L17:
            th = move-exception;
            throw th;
        L5:
            if (Thread.holdsLock(r0) == false) goto L9;
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + r0);
        }

        public final boolean getClosed() {
            return this.closed;
        }

        public final boolean getFinished() {
            return this.finished;
        }

        @Nullable
        public final Headers getTrailers() {
            return this.trailers;
        }

        public final void setClosed(boolean r1) {
            this.closed = r1;
        }

        public final void setFinished(boolean r1) {
            this.finished = r1;
        }

        public final void setTrailers(@Nullable Headers r1) {
            this.trailers = r1;
        }

        @Override // okio.Sink
        @NotNull
        public Timeout timeout() {
            return this.this$0.getWriteTimeout$okhttp();
        }

        @Override // okio.Sink
        public void write(@NotNull Buffer r3, long r4) throws IOException {
            Intrinsics.checkNotNullParameter(r3, "source");
            Http2Stream r0 = this.this$0;
            if (Util.assertionsEnabled == true) goto L5;
        L9:
            this.sendBuffer.write(r3, r4);
        L11:
            if (this.sendBuffer.size() < 16384) goto L13;
            emitFrame(false);
            goto L11
        L13:
            return;
        L5:
            if (Thread.holdsLock(r0) == false) goto L9;
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + r0);
        }
    }

    @Metadata
    public final class FramingSource implements Source {
        private boolean closed;
        private boolean finished;
        private final long maxByteCount;

        @NotNull
        private final Buffer readBuffer;

        @NotNull
        private final Buffer receiveBuffer;
        final /* synthetic */ Http2Stream this$0;

        @Nullable
        private Headers trailers;

        public FramingSource(Http2Stream r2, long r3, boolean r5) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            this.this$0 = r2;
            this.maxByteCount = r3;
            this.finished = r5;
            this.receiveBuffer = new Buffer();
            this.readBuffer = new Buffer();
        }

        private final void updateConnectionFlowControl(long r3) {
            Http2Stream r0 = this.this$0;
            if (Util.assertionsEnabled == true) goto L5;
        L9:
            this.this$0.getConnection().updateConnectionFlowControl$okhttp(r3);
            return;
        L5:
            if (Thread.holdsLock(r0) == false) goto L9;
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + r0);
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            Http2Stream r0 = this.this$0;
            monitor-enter(r0);
            setClosed$okhttp(true);     // Catch: Throwable -> L12
            long r1 = getReadBuffer().size();     // Catch: Throwable -> L12
            getReadBuffer().clear();     // Catch: Throwable -> L12
            r0.notifyAll();     // Catch: Throwable -> L12
            Unit r3 = Unit.a;     // Catch: Throwable -> L12
            monitor-exit(r0);
            if (r1 <= 0) goto L10;
            updateConnectionFlowControl(r1);
        L10:
            this.this$0.cancelStreamIfNecessary$okhttp();
            return;
        L12:
            th = move-exception;
            throw th;
        }

        public final boolean getClosed$okhttp() {
            return this.closed;
        }

        public final boolean getFinished$okhttp() {
            return this.finished;
        }

        @NotNull
        public final Buffer getReadBuffer() {
            return this.readBuffer;
        }

        @NotNull
        public final Buffer getReceiveBuffer() {
            return this.receiveBuffer;
        }

        @Nullable
        public final Headers getTrailers() {
            return this.trailers;
        }

        @Override // okio.Source
        public long read(@NotNull Buffer r19, long r20) throws IOException {
            Intrinsics.checkNotNullParameter(r19, "sink");
            long r6 = 0;
            if (r20 < 0) goto L5;
            boolean r8 = true;
        L6:
            if (r8 == false) goto L53;
        L7:
            IOException r9 = null;
            Http2Stream r10 = this.this$0;
            monitor-enter(r10);
            r10.getReadTimeout$okhttp().enter();     // Catch: Throwable -> L49
        L46:
            th = move-exception;
            r10.getReadTimeout$okhttp().exitAndThrowIfTimedOut();     // Catch: Throwable -> L49
            throw th;     // Catch: Throwable -> L49
        L11:
            if (r10.getErrorCode$okhttp() == null) goto L18;
            if (getFinished$okhttp() == true) goto L18;
            r9 = r10.getErrorException$okhttp();     // Catch: Throwable -> L46
            if (r9 != null) goto L18;
            ErrorCode r11 = r10.getErrorCode$okhttp();     // Catch: Throwable -> L46
            Intrinsics.e(r11);     // Catch: Throwable -> L46
            r9 = new StreamResetException(r11);     // Catch: Throwable -> L46
        L18:
            if (getClosed$okhttp() == true) goto L45;
            if (getReadBuffer().size() <= r6) goto L27;
            long r12 = getReadBuffer().read(r19, Math.min(r20, getReadBuffer().size()));     // Catch: Throwable -> L46
            r10.setReadBytesTotal$okhttp(r10.getReadBytesTotal() + r12);     // Catch: Throwable -> L46
            long r14 = r10.getReadBytesTotal() - r10.getReadBytesAcknowledged();     // Catch: Throwable -> L46
            if (r9 == null) goto L24;
        L32:
            boolean r4 = false;
        L33:
            r10.getReadTimeout$okhttp().exitAndThrowIfTimedOut();     // Catch: Throwable -> L49
            Unit r5 = Unit.a;     // Catch: Throwable -> L49
            monitor-exit(r10);
            if (r4 == false) goto L38;
            r6 = 0;
            goto L7
        L38:
            if (r12 == (-1)) goto L41;
            updateConnectionFlowControl(r12);
            return r12;
        L41:
            if (r9 != null) goto L43;
            return -1;
        L43:
            throw r9;
        L24:
            if (r14 < (r10.getConnection().getOkHttpSettings().getInitialWindowSize() / 2)) goto L32;
            r10.getConnection().writeWindowUpdateLater$okhttp(r10.getId(), r14);     // Catch: Throwable -> L46
            r10.setReadBytesAcknowledged$okhttp(r10.getReadBytesTotal());     // Catch: Throwable -> L46
            goto L32
        L27:
            if (getFinished$okhttp() == true) goto L31;
            if (r9 != null) goto L31;
            r10.waitForIo$okhttp();     // Catch: Throwable -> L46
            r12 = -1;
            r4 = true;
        L31:
            r12 = -1;
            goto L32
        L45:
            throw new IOException("stream closed");     // Catch: Throwable -> L46
        L49:
            th = move-exception;
            throw th;
        L53:
            throw new IllegalArgumentException(Intrinsics.o("byteCount < 0: ", Long.valueOf(r20)).toString());
        L5:
            r8 = false;
            goto L6
        }

        public final void receive$okhttp(@NotNull BufferedSource r12, long r13) throws IOException {
            Intrinsics.checkNotNullParameter(r12, "source");
            Http2Stream r0 = this.this$0;
            if (Util.assertionsEnabled == false) goto L10;
            if (Thread.holdsLock(r0) == false) goto L10;
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + r0);
        L10:
            if (r13 <= 0) goto L52;
            Http2Stream r2 = this.this$0;
            monitor-enter(r2);
            boolean r3 = getFinished$okhttp();     // Catch: Throwable -> L49
            boolean r8 = true;
            if ((getReadBuffer().size() + r13) <= this.maxByteCount) goto L16;
            boolean r4 = true;
        L17:
            Unit r5 = Unit.a;     // Catch: Throwable -> L49
            monitor-exit(r2);
            if (r4 == true) goto L20;
            if (r3 == true) goto L23;
            long r6 = r12.read(this.receiveBuffer, r13);
            if (r6 == (-1)) goto L48;
            r13 = r13 - r6;
            Http2Stream r7 = this.this$0;
            monitor-enter(r7);
            if (getClosed$okhttp() == false) goto L33;
            long r9 = getReceiveBuffer().size();     // Catch: Throwable -> L44
            getReceiveBuffer().clear();     // Catch: Throwable -> L44
        L40:
            monitor-exit(r7);
            if (r9 <= 0) goto L10;
            updateConnectionFlowControl(r9);
            goto L10
        L33:
            if (getReadBuffer().size() == 0) goto L36;
            r8 = false;
        L36:
            getReadBuffer().writeAll(getReceiveBuffer());     // Catch: Throwable -> L44
            if (r8 == false) goto L39;
            r7.notifyAll();     // Catch: Throwable -> L44
        L39:
            r9 = 0;
        L44:
            th = move-exception;
            throw th;
        L48:
            throw new EOFException();
        L23:
            r12.skip(r13);
            return;
        L20:
            r12.skip(r13);
            this.this$0.closeLater(ErrorCode.FLOW_CONTROL_ERROR);
            return;
        L16:
            r4 = false;
        L49:
            th = move-exception;
            throw th;
        }

        public final void setClosed$okhttp(boolean r1) {
            this.closed = r1;
        }

        public final void setFinished$okhttp(boolean r1) {
            this.finished = r1;
        }

        public final void setTrailers(@Nullable Headers r1) {
            this.trailers = r1;
        }

        @Override // okio.Source
        @NotNull
        public Timeout timeout() {
            return this.this$0.getReadTimeout$okhttp();
        }
    }

    @Metadata
    public final class StreamTimeout extends AsyncTimeout {
        final /* synthetic */ Http2Stream this$0;

        public StreamTimeout(Http2Stream r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            this.this$0 = r2;
        }

        public final void exitAndThrowIfTimedOut() throws IOException {
            if (exit() == true) goto L6;
            return;
        L6:
            throw newTimeoutException(null);
        }

        @Override // okio.AsyncTimeout
        @NotNull
        protected IOException newTimeoutException(@Nullable IOException r3) {
            SocketTimeoutException r0 = new SocketTimeoutException("timeout");
            if (r3 == null) goto L5;
            r0.initCause(r3);
        L5:
            return r0;
        }

        @Override // okio.AsyncTimeout
        protected void timedOut() {
            this.this$0.closeLater(ErrorCode.CANCEL);
            this.this$0.getConnection().sendDegradedPingLater$okhttp();
        }
    }

    static {
        Companion = new Companion(null);
    }

    public Http2Stream(int r4, @NotNull Http2Connection r5, boolean r6, boolean r7, @Nullable Headers r8) {
        Intrinsics.checkNotNullParameter(r5, "connection");
        this.id = r4;
        this.connection = r5;
        this.writeBytesMaximum = r5.getPeerSettings().getInitialWindowSize();
        ArrayDeque<Headers> r9 = new ArrayDeque();
        this.headersQueue = r9;
        this.source = new FramingSource(this, r5.getOkHttpSettings().getInitialWindowSize(), r7);
        this.sink = new FramingSink(this, r6);
        this.readTimeout = new StreamTimeout(this);
        this.writeTimeout = new StreamTimeout(this);
        if (r8 == null) goto L10;
        if ((!isLocallyInitiated()) == false) goto L8;
        r9.add(r8);
        return;
    L8:
        throw new IllegalStateException("locally-initiated streams shouldn't have headers yet".toString());
    L10:
        if (isLocallyInitiated() == false) goto L13;
        return;
    L13:
        throw new IllegalStateException("remotely-initiated streams should have headers".toString());
    }

    private final boolean closeInternal(ErrorCode r3, IOException r4) {
        if (Util.assertionsEnabled == true) goto L5;
    L9:
        monitor-enter(this);
    L25:
        th = move-exception;
        throw th;
    L12:
        if (getErrorCode$okhttp() == null) goto L16;
        monitor-exit(this);
        return false;
    L16:
        if (getSource$okhttp().getFinished$okhttp() == true) goto L18;
    L21:
        setErrorCode$okhttp(r3);     // Catch: Throwable -> L25
        setErrorException$okhttp(r4);     // Catch: Throwable -> L25
        notifyAll();     // Catch: Throwable -> L25
        Unit r5 = Unit.a;     // Catch: Throwable -> L25
        monitor-exit(this);
        this.connection.removeStream$okhttp(this.id);
        return true;
    L18:
        if (getSink$okhttp().getFinished() == false) goto L21;
        monitor-exit(this);
        return false;
    L5:
        if (Thread.holdsLock(this) == false) goto L9;
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
    }

    public final void addBytesToWriteWindow(long r4) {
        this.writeBytesMaximum += r4;
        if (r4 <= 0) goto L6;
        notifyAll();
        return;
    }

    public final void cancelStreamIfNecessary$okhttp() throws IOException {
        if (Util.assertionsEnabled == true) goto L5;
    L9:
        monitor-enter(this);
    L27:
        th = move-exception;
        throw th;
    L11:
        if (getSource$okhttp().getFinished$okhttp() == false) goto L13;
    L19:
        boolean r0 = false;
    L20:
        boolean r1 = isOpen();     // Catch: Throwable -> L27
        Unit r2 = Unit.a;     // Catch: Throwable -> L27
        monitor-exit(this);
        if (r0 == false) goto L24;
        close(ErrorCode.CANCEL, null);
        return;
    L24:
        if (r1 == true) goto L33;
        this.connection.removeStream$okhttp(this.id);
        return;
    L33:
        return;
    L13:
        if (getSource$okhttp().getClosed$okhttp() == false) goto L19;
        if (getSink$okhttp().getFinished() == false) goto L17;
    L18:
        r0 = true;
        goto L20
    L17:
        if (getSink$okhttp().getClosed() == false) goto L19;
    L5:
        if (Thread.holdsLock(this) == false) goto L9;
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
    }

    public final void checkOutNotClosed$okhttp() throws IOException {
        if (this.sink.getClosed() == true) goto L16;
        if (this.sink.getFinished() == true) goto L14;
        if (this.errorCode == null) goto L12;
        IOException r0 = this.errorException;
        if (r0 != null) goto L17;
        ErrorCode r1 = this.errorCode;
        Intrinsics.e(r1);
        throw new StreamResetException(r1);
    L17:
        throw r0;
    L12:
        return;
    L14:
        throw new IOException("stream finished");
    L16:
        throw new IOException("stream closed");
    }

    public final void close(@NotNull ErrorCode r2, @Nullable IOException r3) throws IOException {
        Intrinsics.checkNotNullParameter(r2, "rstStatusCode");
        if (closeInternal(r2, r3) == true) goto L5;
        return;
    L5:
        this.connection.writeSynReset$okhttp(this.id, r2);
    }

    public final void closeLater(@NotNull ErrorCode r3) {
        Intrinsics.checkNotNullParameter(r3, "errorCode");
        if (closeInternal(r3, null) == true) goto L5;
        return;
    L5:
        this.connection.writeSynResetLater$okhttp(this.id, r3);
    }

    public final void enqueueTrailers(@NotNull Headers r3) {
        Intrinsics.checkNotNullParameter(r3, "trailers");
        monitor-enter(this);
        boolean r1 = true;
        if ((!getSink$okhttp().getFinished()) == false) goto L17;
        if (r3.size() != 0) goto L10;
        r1 = false;
    L10:
        if (r1 == false) goto L15;
        getSink$okhttp().setTrailers(r3);     // Catch: Throwable -> L18
        Unit r4 = Unit.a;     // Catch: Throwable -> L18
        monitor-exit(this);
        return;
    L15:
        throw new IllegalArgumentException("trailers.size() == 0".toString());     // Catch: Throwable -> L18
    L17:
        throw new IllegalStateException("already finished".toString());     // Catch: Throwable -> L18
    L18:
        th = move-exception;
        throw th;
    }

    @NotNull
    public final Http2Connection getConnection() {
        return this.connection;
    }

    @Nullable
    public final synchronized ErrorCode getErrorCode$okhttp() {
        monitor-enter(this);
        ErrorCode r0 = this.errorCode;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Nullable
    public final IOException getErrorException$okhttp() {
        return this.errorException;
    }

    public final int getId() {
        return this.id;
    }

    public final long getReadBytesAcknowledged() {
        return this.readBytesAcknowledged;
    }

    public final long getReadBytesTotal() {
        return this.readBytesTotal;
    }

    @NotNull
    public final StreamTimeout getReadTimeout$okhttp() {
        return this.readTimeout;
    }

    @NotNull
    public final Sink getSink() {
        monitor-enter(this);
    L17:
        th = move-exception;
        throw th;
    L4:
        if (this.hasResponseHeaders == false) goto L6;
    L9:
        boolean r0 = true;
    L10:
        if (r0 == false) goto L16;
        Unit r1 = Unit.a;     // Catch: Throwable -> L17
        monitor-exit(this);
        return this.sink;
    L16:
        throw new IllegalStateException("reply before requesting the sink".toString());     // Catch: Throwable -> L17
    L6:
        if (isLocallyInitiated() == true) goto L9;
        r0 = false;
        goto L10
    }

    @NotNull
    public final FramingSink getSink$okhttp() {
        return this.sink;
    }

    @NotNull
    public final Source getSource() {
        return this.source;
    }

    @NotNull
    public final FramingSource getSource$okhttp() {
        return this.source;
    }

    public final long getWriteBytesMaximum() {
        return this.writeBytesMaximum;
    }

    public final long getWriteBytesTotal() {
        return this.writeBytesTotal;
    }

    @NotNull
    public final StreamTimeout getWriteTimeout$okhttp() {
        return this.writeTimeout;
    }

    public final boolean isLocallyInitiated() {
        if ((this.id & 1) != 1) goto L5;
        boolean r0 = true;
    L7:
        if (this.connection.getClient$okhttp() == r0) goto L11;
        return false;
    L11:
        return true;
    L5:
        r0 = false;
        goto L7
    }

    public final synchronized boolean isOpen() {
        monitor-enter(this);
    L23:
        th = move-exception;
        throw th;
    L5:
        if (this.errorCode == null) goto L9;
        monitor-exit(this);
        return false;
    L9:
        if (this.source.getFinished$okhttp() == true) goto L13;
        if (this.source.getClosed$okhttp() == true) goto L13;
    L21:
        monitor-exit(this);
        return true;
    L13:
        if (this.sink.getFinished() == false) goto L15;
    L16:
        if (this.hasResponseHeaders == false) goto L21;
        monitor-exit(this);
        return false;
    L15:
        if (this.sink.getClosed() == false) goto L21;
        goto L16
    }

    @NotNull
    public final Timeout readTimeout() {
        return this.readTimeout;
    }

    public final void receiveData(@NotNull BufferedSource r4, int r5) throws IOException {
        Intrinsics.checkNotNullParameter(r4, "source");
        if (Util.assertionsEnabled == true) goto L5;
    L9:
        this.source.receive$okhttp(r4, r5);
        return;
    L5:
        if (Thread.holdsLock(this) == false) goto L9;
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
    }

    public final void receiveHeaders(@NotNull Headers r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "headers");
        if (Util.assertionsEnabled == true) goto L5;
    L9:
        monitor-enter(this);
    L23:
        th = move-exception;
        throw th;
    L11:
        if (this.hasResponseHeaders == false) goto L15;
        if (r4 == false) goto L15;
        getSource$okhttp().setTrailers(r3);     // Catch: Throwable -> L23
    L16:
        if (r4 == false) goto L18;
        getSource$okhttp().setFinished$okhttp(true);     // Catch: Throwable -> L23
    L18:
        boolean r5 = isOpen();     // Catch: Throwable -> L23
        notifyAll();     // Catch: Throwable -> L23
        Unit r6 = Unit.a;     // Catch: Throwable -> L23
        monitor-exit(this);
        if (r5 == true) goto L28;
        this.connection.removeStream$okhttp(this.id);
        return;
    L28:
        return;
    L15:
        this.hasResponseHeaders = true;     // Catch: Throwable -> L23
        this.headersQueue.add(r3);     // Catch: Throwable -> L23
        goto L16
    L5:
        if (Thread.holdsLock(this) == false) goto L9;
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
    }

    public final synchronized void receiveRstStream(@NotNull ErrorCode r2) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r2, "errorCode");     // Catch: Throwable -> L8
        if (this.errorCode != null) goto L6;
        this.errorCode = r2;     // Catch: Throwable -> L8
        notifyAll();     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public final void setErrorCode$okhttp(@Nullable ErrorCode r1) {
        this.errorCode = r1;
    }

    public final void setErrorException$okhttp(@Nullable IOException r1) {
        this.errorException = r1;
    }

    public final void setReadBytesAcknowledged$okhttp(long r1) {
        this.readBytesAcknowledged = r1;
    }

    public final void setReadBytesTotal$okhttp(long r1) {
        this.readBytesTotal = r1;
    }

    public final void setWriteBytesMaximum$okhttp(long r1) {
        this.writeBytesMaximum = r1;
    }

    public final void setWriteBytesTotal$okhttp(long r1) {
        this.writeBytesTotal = r1;
    }

    @NotNull
    public final synchronized Headers takeHeaders() throws IOException {
        monitor-enter(this);
        this.readTimeout.enter();     // Catch: Throwable -> L22
    L25:
    L19:
        th = move-exception;
        this.readTimeout.exitAndThrowIfTimedOut();     // Catch: Throwable -> L22
        throw th;     // Catch: Throwable -> L22
    L5:
        if (this.headersQueue.isEmpty() == false) goto L10;
        if (this.errorCode != null) goto L10;
        waitForIo$okhttp();     // Catch: Throwable -> L19
    L10:
        this.readTimeout.exitAndThrowIfTimedOut();     // Catch: Throwable -> L22
        if ((!this.headersQueue.isEmpty()) == false) goto L15;
        Headers r0 = this.headersQueue.removeFirst();     // Catch: Throwable -> L22
        Intrinsics.checkNotNullExpressionValue(r0, "headersQueue.removeFirst()");     // Catch: Throwable -> L22
        Headers r1 = r0;     // Catch: Throwable -> L22
        monitor-exit(this);
        return r1;
    L15:
        IOException r2 = this.errorException;     // Catch: Throwable -> L22
        if (r2 != null) goto L31;
        ErrorCode r3 = this.errorCode;     // Catch: Throwable -> L22
        Intrinsics.e(r3);     // Catch: Throwable -> L22
        throw new StreamResetException(r3);     // Catch: Throwable -> L22
    L31:
        throw r2;     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        throw th;
    }

    @NotNull
    public final synchronized Headers trailers() throws IOException {
        monitor-enter(this);
    L22:
        th = move-exception;
        throw th;
    L4:
        if (this.source.getFinished$okhttp() == false) goto L15;
        if (this.source.getReceiveBuffer().exhausted() == false) goto L15;
        if (this.source.getReadBuffer().exhausted() == false) goto L15;
        Headers r0 = this.source.getTrailers();     // Catch: Throwable -> L22
        if (r0 != null) goto L12;
        r0 = Util.EMPTY_HEADERS;     // Catch: Throwable -> L22
    L12:
        monitor-exit(this);
        return r0;
    L15:
        if (this.errorCode == null) goto L21;
        IOException r1 = this.errorException;     // Catch: Throwable -> L22
        if (r1 != null) goto L26;
        ErrorCode r2 = this.errorCode;     // Catch: Throwable -> L22
        Intrinsics.e(r2);     // Catch: Throwable -> L22
        throw new StreamResetException(r2);     // Catch: Throwable -> L22
    L26:
        throw r1;     // Catch: Throwable -> L22
    L21:
        throw new IllegalStateException("too early; can't read the trailers yet");     // Catch: Throwable -> L22
    }

    public final void waitForIo$okhttp() throws InterruptedIOException {
        wait();     // Catch: InterruptedException -> L4
        return;
    L4:
        Thread.currentThread().interrupt();
        throw new InterruptedIOException();
    }

    public final void writeHeaders(@NotNull List<Header> r7, boolean r8, boolean r9) throws IOException {
        Intrinsics.checkNotNullParameter(r7, "responseHeaders");
        if (Util.assertionsEnabled == true) goto L5;
    L9:
        monitor-enter(this);
        boolean r0 = true;
        this.hasResponseHeaders = true;     // Catch: Throwable -> L33
        if (r8 == false) goto L14;
        getSink$okhttp().setFinished(true);     // Catch: Throwable -> L33
    L14:
        Unit r1 = Unit.a;     // Catch: Throwable -> L33
        monitor-exit(this);
        if (r9 == true) goto L29;
        Http2Connection r10 = this.connection;
        monitor-enter(r10);
        if (getConnection().getWriteBytesTotal() >= getConnection().getWriteBytesMaximum()) goto L24;
        r0 = false;
    L24:
        monitor-exit(r10);
        r9 = r0;
    L26:
        th = move-exception;
        throw th;
    L29:
        this.connection.writeHeaders$okhttp(this.id, r8, r7);
        if (r9 == false) goto L40;
        this.connection.flush();
        return;
    L40:
        return;
    L33:
        th = move-exception;
        throw th;
    L5:
        if (Thread.holdsLock(this) == false) goto L9;
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
    }

    @NotNull
    public final Timeout writeTimeout() {
        return this.writeTimeout;
    }
}
