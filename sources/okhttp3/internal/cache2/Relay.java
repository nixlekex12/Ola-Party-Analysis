package okhttp3.internal.cache2;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.ByteString;
import okio.Source;
import okio.Timeout;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class Relay {

    @NotNull
    public static final Companion Companion = null;

    @JvmField
    @NotNull
    public static final ByteString PREFIX_CLEAN = null;

    @JvmField
    @NotNull
    public static final ByteString PREFIX_DIRTY = null;

    @NotNull
    private final Buffer buffer;
    private final long bufferMaxSize;
    private boolean complete;

    @Nullable
    private RandomAccessFile file;

    @NotNull
    private final ByteString metadata;
    private int sourceCount;

    @Nullable
    private Source upstream;

    @NotNull
    private final Buffer upstreamBuffer;
    private long upstreamPos;

    @Nullable
    private Thread upstreamReader;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final Relay edit(@NotNull File r11, @NotNull Source r12, @NotNull ByteString r13, long r14) throws IOException {
            Intrinsics.checkNotNullParameter(r11, "file");
            Intrinsics.checkNotNullParameter(r12, "upstream");
            Intrinsics.checkNotNullParameter(r13, "metadata");
            RandomAccessFile r0 = new RandomAccessFile(r11, "rw");
            Relay r15 = new Relay(r0, r12, 0, r13, r14, null);
            r0.setLength(0);
            Relay.access$writeHeader(r15, Relay.PREFIX_DIRTY, -1, -1);
            return r15;
        }

        @NotNull
        public final Relay read(@NotNull File r12) throws IOException {
            Intrinsics.checkNotNullParameter(r12, "file");
            RandomAccessFile r2 = new RandomAccessFile(r12, "rw");
            FileChannel r0 = r2.getChannel();
            Intrinsics.checkNotNullExpressionValue(r0, "randomAccessFile.channel");
            FileOperator r13 = new FileOperator(r0);
            Buffer r1 = new Buffer();
            r13.read(0, r1, 32);
            ByteString r3 = Relay.PREFIX_CLEAN;
            if (Intrinsics.c(r1.readByteString(r3.size()), r3) == false) goto L7;
            long r9 = r1.readLong();
            long r7 = r1.readLong();
            Buffer r4 = new Buffer();
            r13.read(r9 + 32, r4, r7);
            return new Relay(r2, null, r9, r4.readByteString(), 0, null);
        L7:
            throw new IOException("unreadable cache file");
        }
    }

    @Metadata
    public final class RelaySource implements Source {

        @Nullable
        private FileOperator fileOperator;
        private long sourcePos;
        final /* synthetic */ Relay this$0;

        @NotNull
        private final Timeout timeout;

        public RelaySource(Relay r3) {
            Intrinsics.checkNotNullParameter(r3, "this$0");
            this.this$0 = r3;
            this.timeout = new Timeout();
            RandomAccessFile r4 = r3.getFile();
            Intrinsics.e(r4);
            FileChannel r5 = r4.getChannel();
            Intrinsics.checkNotNullExpressionValue(r5, "file!!.channel");
            this.fileOperator = new FileOperator(r5);
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.fileOperator != null) goto L5;
            return;
        L5:
            RandomAccessFile r0 = null;
            this.fileOperator = null;
            Relay r1 = this.this$0;
            monitor-enter(r1);
            r1.setSourceCount(r1.getSourceCount() - 1);     // Catch: Throwable -> L16
            if (r1.getSourceCount() != 0) goto L10;
            RandomAccessFile r2 = r1.getFile();     // Catch: Throwable -> L16
            r1.setFile(null);     // Catch: Throwable -> L16
            r0 = r2;
        L10:
            Unit r3 = Unit.a;     // Catch: Throwable -> L16
            monitor-exit(r1);
            if (r0 == null) goto L21;
            Util.closeQuietly(r0);
            return;
        L21:
            return;
        L16:
            th = move-exception;
            throw th;
        }

        @Override // okio.Source
        public long read(@NotNull Buffer r20, long r21) throws IOException {
            Intrinsics.checkNotNullParameter(r20, "sink");
            char r4 = 1;
            if (this.fileOperator == null) goto L5;
            boolean r0 = true;
        L6:
            if (r0 == false) goto L73;
            Relay r8 = this.this$0;
            monitor-enter(r8);
        L83:
        L69:
            th = move-exception;
            throw th;
        L10:
            if (this.sourcePos != r8.getUpstreamPos()) goto L11;
            if (r8.getComplete() == true) goto L19;
            if (r8.getUpstreamReader() == null) goto L24;
            this.timeout.waitUntilNotified(r8);     // Catch: Throwable -> L69
            goto L83
        L24:
            r8.setUpstreamReader(Thread.currentThread());     // Catch: Throwable -> L69
        L25:
            monitor-exit(r8);
            if (r4 != 2) goto L82;
            long r10 = Math.min(r21, this.this$0.getUpstreamPos() - this.sourcePos);
            FileOperator r2 = this.fileOperator;
            Intrinsics.e(r2);
            r2.read(this.sourcePos + 32, r20, r10);
            this.sourcePos += r10;
            return r10;
        L82:
            Source r1 = this.this$0.getUpstream();     // Catch: Throwable -> L60
            Intrinsics.e(r1);     // Catch: Throwable -> L60
            long r14 = r1.read(this.this$0.getUpstreamBuffer(), this.this$0.getBufferMaxSize());     // Catch: Throwable -> L60
            if (r14 != (-1)) goto L42;
            Relay r3 = this.this$0;     // Catch: Throwable -> L60
            r3.commit(r3.getUpstreamPos());     // Catch: Throwable -> L60
            Relay r5 = this.this$0;
            monitor-enter(r5);
            r5.setUpstreamReader(null);     // Catch: Throwable -> L39
            r5.notifyAll();     // Catch: Throwable -> L39
            Unit r6 = Unit.a;     // Catch: Throwable -> L39
            monitor-exit(r5);
            return -1;
        L39:
            th = move-exception;
            throw th;
        L42:
            long r11 = Math.min(r14, r21);     // Catch: Throwable -> L60
            this.this$0.getUpstreamBuffer().copyTo(r20, 0, r11);     // Catch: Throwable -> L60
            this.sourcePos += r11;     // Catch: Throwable -> L60
            FileOperator r13 = this.fileOperator;     // Catch: Throwable -> L60
            Intrinsics.e(r13);     // Catch: Throwable -> L60
            r13.write(this.this$0.getUpstreamPos() + 32, this.this$0.getUpstreamBuffer().m979clone(), r14);     // Catch: Throwable -> L60
            Relay r7 = this.this$0;     // Catch: Throwable -> L60
            monitor-enter(r7);     // Catch: Throwable -> L60
            r7.getBuffer().write(r7.getUpstreamBuffer(), r14);     // Catch: Throwable -> L57
            if (r7.getBuffer().size() <= r7.getBufferMaxSize()) goto L47;
            r7.getBuffer().skip(r7.getBuffer().size() - r7.getBufferMaxSize());     // Catch: Throwable -> L57
        L47:
            r7.setUpstreamPos(r7.getUpstreamPos() + r14);     // Catch: Throwable -> L57
            Unit r9 = Unit.a;     // Catch: Throwable -> L57
            monitor-exit(r7);     // Catch: Throwable -> L60
            Relay r12 = this.this$0;
            monitor-enter(r12);
            r12.setUpstreamReader(null);     // Catch: Throwable -> L54
            r12.notifyAll();     // Catch: Throwable -> L54
            monitor-exit(r12);
            return r11;
        L54:
            th = move-exception;
            throw th;
        L57:
            th = move-exception;
            throw th;     // Catch: Throwable -> L60
        L60:
            th = move-exception;
            Relay r15 = this.this$0;
            monitor-enter(r15);
            r15.setUpstreamReader(null);     // Catch: Throwable -> L66
            r15.notifyAll();     // Catch: Throwable -> L66
            Unit r16 = Unit.a;     // Catch: Throwable -> L66
            throw th;
        L66:
            th = move-exception;
            throw th;
        L19:
            monitor-exit(r8);
            return -1;
        L11:
            long r17 = r8.getUpstreamPos() - r8.getBuffer().size();     // Catch: Throwable -> L69
            if (this.sourcePos >= r17) goto L14;
            r4 = 2;
            goto L25
        L14:
            long r18 = Math.min(r21, r8.getUpstreamPos() - this.sourcePos);     // Catch: Throwable -> L69
            r8.getBuffer().copyTo(r20, this.sourcePos - r17, r18);     // Catch: Throwable -> L69
            this.sourcePos += r18;     // Catch: Throwable -> L69
            monitor-exit(r8);
            return r18;
        L73:
            throw new IllegalStateException("Check failed.".toString());
        L5:
            r0 = false;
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
        ByteString.Companion r0 = ByteString.Companion;
        PREFIX_CLEAN = r0.encodeUtf8("OkHttp cache v1\n");
        PREFIX_DIRTY = r0.encodeUtf8("OkHttp DIRTY :(\n");
    }

    private Relay(RandomAccessFile r1, Source r2, long r3, ByteString r5, long r6) {
        this.file = r1;
        this.upstream = r2;
        this.upstreamPos = r3;
        this.metadata = r5;
        this.bufferMaxSize = r6;
        this.upstreamBuffer = new Buffer();
        if (this.upstream != null) goto L5;
        boolean r4 = true;
    L6:
        this.complete = r4;
        this.buffer = new Buffer();
        return;
    L5:
        r4 = false;
        goto L6
    }

    public /* synthetic */ Relay(RandomAccessFile r1, Source r2, long r3, ByteString r5, long r6, DefaultConstructorMarker r8) {
        this(r1, r2, r3, r5, r6);
    }

    public static final /* synthetic */ void access$writeHeader(Relay r0, ByteString r1, long r2, long r4) {
        r0.writeHeader(r1, r2, r4);
    }

    private final void writeHeader(ByteString r7, long r8, long r10) throws IOException {
        Buffer r3 = new Buffer();
        r3.write(r7);
        r3.writeLong(r8);
        r3.writeLong(r10);
        if (r3.size() != 32) goto L5;
        boolean r9 = true;
    L6:
        if (r9 == false) goto L10;
        RandomAccessFile r11 = this.file;
        Intrinsics.e(r11);
        FileChannel r12 = r11.getChannel();
        Intrinsics.checkNotNullExpressionValue(r12, "file!!.channel");
        new FileOperator(r12).write(0, r3, 32);
        return;
    L10:
        throw new IllegalArgumentException("Failed requirement.".toString());
    L5:
        r9 = false;
        goto L6
    }

    private final void writeMetadata(long r7) throws IOException {
        Buffer r3 = new Buffer();
        r3.write(this.metadata);
        RandomAccessFile r1 = this.file;
        Intrinsics.e(r1);
        FileChannel r2 = r1.getChannel();
        Intrinsics.checkNotNullExpressionValue(r2, "file!!.channel");
        new FileOperator(r2).write(32 + r7, r3, this.metadata.size());
    }

    public final void commit(long r9) throws IOException {
        writeMetadata(r9);
        RandomAccessFile r0 = this.file;
        Intrinsics.e(r0);
        r0.getChannel().force(false);
        writeHeader(PREFIX_CLEAN, r9, this.metadata.size());
        RandomAccessFile r10 = this.file;
        Intrinsics.e(r10);
        r10.getChannel().force(false);
        monitor-enter(this);
        setComplete(true);     // Catch: Throwable -> L13
        Unit r11 = Unit.a;     // Catch: Throwable -> L13
        monitor-exit(this);
        Source r12 = this.upstream;
        if (r12 == null) goto L11;
        Util.closeQuietly(r12);
    L11:
        this.upstream = null;
        return;
    L13:
        th = move-exception;
        throw th;
    }

    @NotNull
    public final Buffer getBuffer() {
        return this.buffer;
    }

    public final long getBufferMaxSize() {
        return this.bufferMaxSize;
    }

    public final boolean getComplete() {
        return this.complete;
    }

    @Nullable
    public final RandomAccessFile getFile() {
        return this.file;
    }

    public final int getSourceCount() {
        return this.sourceCount;
    }

    @Nullable
    public final Source getUpstream() {
        return this.upstream;
    }

    @NotNull
    public final Buffer getUpstreamBuffer() {
        return this.upstreamBuffer;
    }

    public final long getUpstreamPos() {
        return this.upstreamPos;
    }

    @Nullable
    public final Thread getUpstreamReader() {
        return this.upstreamReader;
    }

    public final boolean isClosed() {
        if (this.file != null) goto L5;
        return true;
    L5:
        return false;
    }

    @NotNull
    public final ByteString metadata() {
        return this.metadata;
    }

    @Nullable
    public final Source newSource() {
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L4:
        if (getFile() == null) goto L6;
        setSourceCount(getSourceCount() + 1);     // Catch: Throwable -> L12
        monitor-exit(this);
        return new RelaySource(this);
    L6:
        monitor-exit(this);
        return null;
    }

    public final void setComplete(boolean r1) {
        this.complete = r1;
    }

    public final void setFile(@Nullable RandomAccessFile r1) {
        this.file = r1;
    }

    public final void setSourceCount(int r1) {
        this.sourceCount = r1;
    }

    public final void setUpstream(@Nullable Source r1) {
        this.upstream = r1;
    }

    public final void setUpstreamPos(long r1) {
        this.upstreamPos = r1;
    }

    public final void setUpstreamReader(@Nullable Thread r1) {
        this.upstreamReader = r1;
    }
}
