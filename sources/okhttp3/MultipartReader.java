package okhttp3;

import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http1.HeadersReader;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;
import okio.Options;
import okio.Source;
import okio.Timeout;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class MultipartReader implements Closeable {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private static final Options afterBoundaryOptions = null;

    @NotNull
    private final String boundary;
    private boolean closed;

    @NotNull
    private final ByteString crlfDashDashBoundary;

    @Nullable
    private PartSource currentPart;

    @NotNull
    private final ByteString dashDashBoundary;
    private boolean noMoreParts;
    private int partCount;

    @NotNull
    private final BufferedSource source;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final Options getAfterBoundaryOptions() {
            return MultipartReader.access$getAfterBoundaryOptions$cp();
        }
    }

    @Metadata
    public static final class Part implements Closeable {

        @NotNull
        private final BufferedSource body;

        @NotNull
        private final Headers headers;

        public Part(@NotNull Headers r2, @NotNull BufferedSource r3) {
            Intrinsics.checkNotNullParameter(r2, "headers");
            Intrinsics.checkNotNullParameter(r3, "body");
            this.headers = r2;
            this.body = r3;
        }

        @JvmName
        @NotNull
        public final BufferedSource body() {
            return this.body;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.body.close();
        }

        @JvmName
        @NotNull
        public final Headers headers() {
            return this.headers;
        }
    }

    @Metadata
    private final class PartSource implements Source {
        final /* synthetic */ MultipartReader this$0;

        @NotNull
        private final Timeout timeout;

        public PartSource(MultipartReader r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            this.this$0 = r2;
            this.timeout = new Timeout();
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (Intrinsics.c(MultipartReader.access$getCurrentPart$p(this.this$0), this) == false) goto L6;
            MultipartReader.access$setCurrentPart$p(this.this$0, null);
            return;
        }

        @Override // okio.Source
        public long read(@NotNull Buffer r18, long r19) {
            Intrinsics.checkNotNullParameter(r18, "sink");
            if (r19 < 0) goto L5;
            boolean r6 = true;
        L6:
            if (r6 == false) goto L46;
            if (Intrinsics.c(MultipartReader.access$getCurrentPart$p(this.this$0), this) == false) goto L44;
            Timeout r7 = MultipartReader.access$getSource$p(this.this$0).timeout();
            Timeout r8 = this.timeout;
            MultipartReader r9 = this.this$0;
            long r10 = r7.timeoutNanos();
            long r11 = Timeout.Companion.minTimeout(r8.timeoutNanos(), r7.timeoutNanos());
            TimeUnit r13 = TimeUnit.NANOSECONDS;
            r7.timeout(r11, r13);
            if (r7.hasDeadline() == false) goto L28;
            long r12 = r7.deadlineNanoTime();
            if (r8.hasDeadline() == false) goto L49;
            r7.deadlineNanoTime(Math.min(r7.deadlineNanoTime(), r8.deadlineNanoTime()));
        L49:
            long r2 = MultipartReader.access$currentPartBytesRemaining(r9, r19);     // Catch: Throwable -> L22
            if (r2 != 0) goto L17;
            long r14 = -1;
        L18:
            r7.timeout(r10, r13);
            if (r8.hasDeadline() == false) goto L21;
            r7.deadlineNanoTime(r12);
        L21:
            return r14;
        L17:
            r14 = MultipartReader.access$getSource$p(r9).read(r18, r2);     // Catch: Throwable -> L22
        L22:
            th = move-exception;
            r7.timeout(r10, TimeUnit.NANOSECONDS);
            if (r8.hasDeadline() == false) goto L26;
            r7.deadlineNanoTime(r12);
        L26:
            throw th;
        L28:
            if (r8.hasDeadline() == false) goto L47;
            r7.deadlineNanoTime(r8.deadlineNanoTime());
        L47:
            long r3 = MultipartReader.access$currentPartBytesRemaining(r9, r19);     // Catch: Throwable -> L38
            if (r3 != 0) goto L33;
            long r15 = -1;
        L34:
            r7.timeout(r10, r13);
            if (r8.hasDeadline() == false) goto L37;
            r7.clearDeadline();
        L37:
            return r15;
        L33:
            r15 = MultipartReader.access$getSource$p(r9).read(r18, r3);     // Catch: Throwable -> L38
        L38:
            th = move-exception;
            r7.timeout(r10, TimeUnit.NANOSECONDS);
            if (r8.hasDeadline() == false) goto L42;
            r7.clearDeadline();
        L42:
            throw th;
        L44:
            throw new IllegalStateException("closed".toString());
        L46:
            throw new IllegalArgumentException(Intrinsics.o("byteCount < 0: ", Long.valueOf(r19)).toString());
        L5:
            r6 = false;
            goto L6
        }

        @Override // okio.Source
        @NotNull
        public Timeout timeout() {
            return this.timeout;
        }
    }

    static {
        Companion = new Companion(null);
        Options.Companion r0 = Options.Companion;
        ByteString.Companion r2 = ByteString.Companion;
        afterBoundaryOptions = r0.of(new ByteString[]{r2.encodeUtf8("\r\n"), r2.encodeUtf8("--"), r2.encodeUtf8(" "), r2.encodeUtf8("\t")});
    }

    public MultipartReader(@NotNull ResponseBody r3) throws IOException {
        Intrinsics.checkNotNullParameter(r3, "response");
        BufferedSource r0 = r3.source();
        MediaType r4 = r3.contentType();
        if (r4 != null) goto L5;
        String r5 = null;
    L6:
        if (r5 == null) goto L10;
        this(r0, r5);
        return;
    L10:
        throw new ProtocolException("expected the Content-Type to have a boundary parameter");
    L5:
        r5 = r4.parameter("boundary");
        goto L6
    }

    public MultipartReader(@NotNull BufferedSource r2, @NotNull String r3) throws IOException {
        Intrinsics.checkNotNullParameter(r2, "source");
        Intrinsics.checkNotNullParameter(r3, "boundary");
        this.source = r2;
        this.boundary = r3;
        this.dashDashBoundary = new Buffer().writeUtf8("--").writeUtf8(r3).readByteString();
        this.crlfDashDashBoundary = new Buffer().writeUtf8("\r\n--").writeUtf8(r3).readByteString();
    }

    public static final /* synthetic */ long access$currentPartBytesRemaining(MultipartReader r0, long r1) {
        return r0.currentPartBytesRemaining(r1);
    }

    public static final /* synthetic */ Options access$getAfterBoundaryOptions$cp() {
        return afterBoundaryOptions;
    }

    public static final /* synthetic */ PartSource access$getCurrentPart$p(MultipartReader r0) {
        return r0.currentPart;
    }

    public static final /* synthetic */ BufferedSource access$getSource$p(MultipartReader r0) {
        return r0.source;
    }

    public static final /* synthetic */ void access$setCurrentPart$p(MultipartReader r0, PartSource r1) {
        r0.currentPart = r1;
    }

    private final long currentPartBytesRemaining(long r6) {
        this.source.require(this.crlfDashDashBoundary.size());
        long r0 = this.source.getBuffer().indexOf(this.crlfDashDashBoundary);
        if (r0 != (-1)) goto L6;
        r0 = (this.source.getBuffer().size() - ((long) this.crlfDashDashBoundary.size())) + 1;
    L6:
        return Math.min(r6, r0);
    }

    @JvmName
    @NotNull
    public final String boundary() {
        return this.boundary;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.closed == false) goto L5;
        return;
    L5:
        this.closed = true;
        this.currentPart = null;
        this.source.close();
    }

    @Nullable
    public final Part nextPart() throws IOException {
        if ((!this.closed) == false) goto L42;
        if (this.noMoreParts == false) goto L8;
        return null;
    L8:
        if (this.partCount != 0) goto L13;
        if (this.source.rangeEquals(0, this.dashDashBoundary) == false) goto L13;
        BufferedSource r0 = this.source;
        ByteString r3 = this.dashDashBoundary;
    L12:
        r0.skip(r3.size());
        boolean r1 = false;
    L17:
        int r4 = this.source.select(afterBoundaryOptions);
        if (r4 == (-1)) goto L39;
        if (r4 == 0) goto L36;
        if (r4 == 1) goto L27;
        if (r4 == 2) goto L26;
        if (r4 != 3) goto L17;
    L26:
        r1 = true;
        goto L17
    L27:
        if (r1 == true) goto L35;
        if (this.partCount == 0) goto L33;
        this.noMoreParts = true;
        return null;
    L33:
        throw new ProtocolException("expected at least 1 part");
    L35:
        throw new ProtocolException("unexpected characters after boundary");
    L36:
        this.partCount++;
        Headers r2 = new HeadersReader(this.source).readHeaders();
        PartSource r5 = new PartSource(this);
        this.currentPart = r5;
        return new Part(r2, Okio.buffer(r5));
    L39:
        throw new ProtocolException("unexpected characters after boundary");
    L13:
        long r6 = currentPartBytesRemaining(8192);
        if (r6 == 0) goto L15;
        this.source.skip(r6);
        goto L13
    L15:
        r0 = this.source;
        r3 = this.crlfDashDashBoundary;
        goto L12
    L42:
        throw new IllegalStateException("closed".toString());
    }
}
