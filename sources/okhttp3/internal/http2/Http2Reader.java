package okhttp3.internal.http2;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.g;
import kotlin.ranges.l;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Source;
import okio.Timeout;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class Http2Reader implements Closeable {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private static final Logger logger = null;
    private final boolean client;

    @NotNull
    private final ContinuationSource continuation;

    @NotNull
    private final Hpack.Reader hpackReader;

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
        public final Logger getLogger() {
            return Http2Reader.access$getLogger$cp();
        }

        public final int lengthWithoutPadding(int r3, int r4, int r5) throws IOException {
            if ((r4 & 8) == 0) goto L5;
            r3 = r3 - 1;
        L5:
            if (r5 > r3) goto L9;
            return r3 - r5;
        L9:
            throw new IOException("PROTOCOL_ERROR padding " + r5 + " > remaining length " + r3);
        }
    }

    @Metadata
    public static final class ContinuationSource implements Source {
        private int flags;
        private int left;
        private int length;
        private int padding;

        @NotNull
        private final BufferedSource source;
        private int streamId;

        public ContinuationSource(@NotNull BufferedSource r2) {
            Intrinsics.checkNotNullParameter(r2, "source");
            this.source = r2;
        }

        private final void readContinuationHeader() throws IOException {
            int r0 = this.streamId;
            int r1 = Util.readMedium(this.source);
            this.left = r1;
            this.length = r1;
            int r2 = Util.and(this.source.readByte(), 255);
            this.flags = Util.and(this.source.readByte(), 255);
            Companion r3 = Http2Reader.Companion;
            if (r3.getLogger().isLoggable(Level.FINE) == false) goto L5;
            r3.getLogger().fine(Http2.INSTANCE.frameLog(true, this.streamId, this.length, r2, this.flags));
        L5:
            int r4 = this.source.readInt() & Integer.MAX_VALUE;
            this.streamId = r4;
            if (r2 != 9) goto L12;
            if (r4 != r0) goto L10;
            return;
        L10:
            throw new IOException("TYPE_CONTINUATION streamId changed");
        L12:
            throw new IOException(r2 + " != TYPE_CONTINUATION");
        }

        @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        public final int getFlags() {
            return this.flags;
        }

        public final int getLeft() {
            return this.left;
        }

        public final int getLength() {
            return this.length;
        }

        public final int getPadding() {
            return this.padding;
        }

        public final int getStreamId() {
            return this.streamId;
        }

        @Override // okio.Source
        public long read(@NotNull Buffer r7, long r8) throws IOException {
            Intrinsics.checkNotNullParameter(r7, "sink");
        L3:
            int r0 = this.left;
            if (r0 != 0) goto L9;
            this.source.skip(this.padding);
            this.padding = 0;
            if ((this.flags & 4) != 0) goto L7;
            readContinuationHeader();
            goto L3
        L7:
            return -1;
        L9:
            long r9 = this.source.read(r7, Math.min(r8, r0));
            if (r9 != (-1)) goto L12;
            return -1;
        L12:
            this.left -= (int) r9;
            return r9;
        }

        public final void setFlags(int r1) {
            this.flags = r1;
        }

        public final void setLeft(int r1) {
            this.left = r1;
        }

        public final void setLength(int r1) {
            this.length = r1;
        }

        public final void setPadding(int r1) {
            this.padding = r1;
        }

        public final void setStreamId(int r1) {
            this.streamId = r1;
        }

        @Override // okio.Source
        @NotNull
        public Timeout timeout() {
            return this.source.timeout();
        }
    }

    @Metadata
    public interface Handler {
        void ackSettings();

        void alternateService(int r1, @NotNull String r2, @NotNull ByteString r3, @NotNull String r4, int r5, long r6);

        void data(boolean r1, int r2, @NotNull BufferedSource r3, int r4) throws IOException;

        void goAway(int r1, @NotNull ErrorCode r2, @NotNull ByteString r3);

        void headers(boolean r1, int r2, int r3, @NotNull List<Header> r4);

        void ping(boolean r1, int r2, int r3);

        void priority(int r1, int r2, int r3, boolean r4);

        void pushPromise(int r1, int r2, @NotNull List<Header> r3) throws IOException;

        void rstStream(int r1, @NotNull ErrorCode r2);

        void settings(boolean r1, @NotNull Settings r2);

        void windowUpdate(int r1, long r2);
    }

    static {
        Companion = new Companion(null);
        Logger r0 = Logger.getLogger(Http2.class.getName());
        Intrinsics.checkNotNullExpressionValue(r0, "getLogger(Http2::class.java.name)");
        logger = r0;
    }

    public Http2Reader(@NotNull BufferedSource r8, boolean r9) {
        Intrinsics.checkNotNullParameter(r8, "source");
        this.source = r8;
        this.client = r9;
        ContinuationSource r2 = new ContinuationSource(r8);
        this.continuation = r2;
        this.hpackReader = new Hpack.Reader(r2, 4096, 0, 4, null);
    }

    public static final /* synthetic */ Logger access$getLogger$cp() {
        return logger;
    }

    private final void readData(Handler r5, int r6, int r7, int r8) throws IOException {
        if (r8 == 0) goto L20;
        int r1 = 0;
        boolean r2 = true;
        if ((r7 & 1) == 0) goto L6;
        boolean r0 = true;
    L8:
        if ((r7 & 32) != 0) goto L11;
        r2 = false;
    L11:
        if (r2 == true) goto L18;
        if ((r7 & 8) == 0) goto L15;
        r1 = Util.and(this.source.readByte(), 255);
    L15:
        r5.data(r0, r8, this.source, Companion.lengthWithoutPadding(r6, r7, r1));
        this.source.skip(r1);
        return;
    L18:
        throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
    L6:
        r0 = false;
        goto L8
    L20:
        throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
    }

    private final void readGoAway(Handler r4, int r5, int r6, int r7) throws IOException {
        if (r5 < 8) goto L17;
        if (r7 != 0) goto L15;
        int r8 = this.source.readInt();
        int r0 = this.source.readInt();
        int r9 = r5 - 8;
        ErrorCode r10 = ErrorCode.Companion.fromHttp2(r0);
        if (r10 == null) goto L13;
        ByteString r1 = ByteString.EMPTY;
        if (r9 <= 0) goto L10;
        r1 = this.source.readByteString(r9);
    L10:
        r4.goAway(r8, r10, r1);
        return;
    L13:
        throw new IOException(Intrinsics.o("TYPE_GOAWAY unexpected error code: ", Integer.valueOf(r0)));
    L15:
        throw new IOException("TYPE_GOAWAY streamId != 0");
    L17:
        throw new IOException(Intrinsics.o("TYPE_GOAWAY length < 8: ", Integer.valueOf(r5)));
    }

    private final List<Header> readHeaderBlock(int r2, int r3, int r4, int r5) throws IOException {
        this.continuation.setLeft(r2);
        ContinuationSource r6 = this.continuation;
        r6.setLength(r6.getLeft());
        this.continuation.setPadding(r3);
        this.continuation.setFlags(r4);
        this.continuation.setStreamId(r5);
        this.hpackReader.readHeaders();
        return this.hpackReader.getAndResetHeaderList();
    }

    private final void readHeaders(Handler r4, int r5, int r6, int r7) throws IOException {
        if (r7 == 0) goto L16;
        int r1 = 0;
        if ((r6 & 1) == 0) goto L6;
        boolean r0 = true;
    L8:
        if ((r6 & 8) == 0) goto L11;
        r1 = Util.and(this.source.readByte(), 255);
    L11:
        if ((r6 & 32) == 0) goto L13;
        readPriority(r4, r7);
        r5 = r5 - 5;
    L13:
        r4.headers(r0, r7, -1, readHeaderBlock(Companion.lengthWithoutPadding(r5, r6, r1), r1, r6, r7));
        return;
    L6:
        r0 = false;
        goto L8
    L16:
        throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
    }

    private final void readPing(Handler r2, int r3, int r4, int r5) throws IOException {
        if (r3 != 8) goto L14;
        if (r5 != 0) goto L12;
        int r6 = this.source.readInt();
        int r7 = this.source.readInt();
        boolean r0 = true;
        if ((r4 & 1) != 0) goto L9;
        r0 = false;
    L9:
        r2.ping(r0, r6, r7);
        return;
    L12:
        throw new IOException("TYPE_PING streamId != 0");
    L14:
        throw new IOException(Intrinsics.o("TYPE_PING length != 8: ", Integer.valueOf(r3)));
    }

    private final void readPriority(Handler r6, int r7) throws IOException {
        int r0 = this.source.readInt();
        if ((Integer.MIN_VALUE & r0) == 0) goto L5;
        boolean r1 = true;
    L6:
        r6.priority(r7, r0 & Integer.MAX_VALUE, Util.and(this.source.readByte(), 255) + 1, r1);
        return;
    L5:
        r1 = false;
        goto L6
    }

    private final void readPriority(Handler r1, int r2, int r3, int r4) throws IOException {
        if (r2 != 5) goto L10;
        if (r4 == 0) goto L8;
        readPriority(r1, r4);
        return;
    L8:
        throw new IOException("TYPE_PRIORITY streamId == 0");
    L10:
        throw new IOException("TYPE_PRIORITY length: " + r2 + " != 5");
    }

    private final void readPushPromise(Handler r4, int r5, int r6, int r7) throws IOException {
        if (r7 == 0) goto L10;
        if ((r6 & 8) == 0) goto L6;
        int r0 = Util.and(this.source.readByte(), 255);
    L7:
        r4.pushPromise(r7, this.source.readInt() & Integer.MAX_VALUE, readHeaderBlock(Companion.lengthWithoutPadding(r5 - 4, r6, r0), r0, r6, r7));
        return;
    L6:
        r0 = 0;
        goto L7
    L10:
        throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
    }

    private final void readRstStream(Handler r1, int r2, int r3, int r4) throws IOException {
        if (r2 != 4) goto L14;
        if (r4 == 0) goto L12;
        int r5 = this.source.readInt();
        ErrorCode r6 = ErrorCode.Companion.fromHttp2(r5);
        if (r6 == null) goto L10;
        r1.rstStream(r4, r6);
        return;
    L10:
        throw new IOException(Intrinsics.o("TYPE_RST_STREAM unexpected error code: ", Integer.valueOf(r5)));
    L12:
        throw new IOException("TYPE_RST_STREAM streamId == 0");
    L14:
        throw new IOException("TYPE_RST_STREAM length: " + r2 + " != 4");
    }

    private final void readSettings(Handler r9, int r10, int r11, int r12) throws IOException {
        if (r12 != 0) goto L52;
        if ((r11 & 1) == 0) goto L11;
        if (r10 != 0) goto L9;
        r9.ackSettings();
        return;
    L9:
        throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
    L11:
        if ((r10 % 6) != 0) goto L50;
        Settings r13 = new Settings();
        g r14 = l.n(l.o(0, r10), 6);
        int r1 = r14.d();
        int r2 = r14.e();
        int r15 = r14.f();
        if (r15 <= 0) goto L15;
        if (r1 > r2) goto L15;
    L17:
        int r3 = r1 + r15;
        int r4 = Util.and(this.source.readShort(), 65535);
        int r5 = this.source.readInt();
        if (r4 != 2) goto L20;
        if (r5 == 0) goto L43;
        if (r5 == 1) goto L43;
        throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
    L43:
        r13.set(r4, r5);
        if (r1 == r2) goto L47;
        r1 = r3;
    L47:
        r9.settings(false, r13);
        return;
    L20:
        if (r4 == 3) goto L37;
        if (r4 != 4) goto L23;
        r4 = 7;
        if (r5 >= 0) goto L43;
        throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
    L23:
        if (r4 != 5) goto L43;
        if (r5 < 16384) goto L31;
        if (r5 <= 16777215) goto L43;
    L31:
        throw new IOException(Intrinsics.o("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: ", Integer.valueOf(r5)));
    L37:
        r4 = 4;
    L15:
        if (r15 >= 0) goto L47;
        if (r2 > r1) goto L47;
    L50:
        throw new IOException(Intrinsics.o("TYPE_SETTINGS length % 6 != 0: ", Integer.valueOf(r10)));
    L52:
        throw new IOException("TYPE_SETTINGS streamId != 0");
    }

    private final void readWindowUpdate(Handler r4, int r5, int r6, int r7) throws IOException {
        if (r5 != 4) goto L11;
        long r8 = Util.and(this.source.readInt(), 2147483647L);
        if (r8 == 0) goto L9;
        r4.windowUpdate(r7, r8);
        return;
    L9:
        throw new IOException("windowSizeIncrement was 0");
    L11:
        throw new IOException(Intrinsics.o("TYPE_WINDOW_UPDATE length !=4: ", Integer.valueOf(r5)));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.source.close();
    }

    public final boolean nextFrame(boolean r12, @NotNull Handler r13) throws IOException {
        Intrinsics.checkNotNullParameter(r13, "handler");
        this.source.require(9);     // Catch: EOFException -> L30
        int r0 = Util.readMedium(this.source);
        if (r0 > 16384) goto L29;
        int r7 = Util.and(this.source.readByte(), 255);
        int r8 = Util.and(this.source.readByte(), 255);
        int r9 = this.source.readInt() & Integer.MAX_VALUE;
        Logger r10 = logger;
        if (r10.isLoggable(Level.FINE) == false) goto L9;
        r10.fine(Http2.INSTANCE.frameLog(true, r9, r0, r7, r8));
    L9:
        if (r12 == true) goto L11;
    L15:
        switch(r7) {
            case 0: goto L25;
            case 1: goto L24;
            case 2: goto L23;
            case 3: goto L22;
            case 4: goto L21;
            case 5: goto L20;
            case 6: goto L19;
            case 7: goto L18;
            case 8: goto L17;
            default: goto L16;
        };
    L16:
        this.source.skip(r0);
        return true;
    L17:
        readWindowUpdate(r13, r0, r8, r9);
        return true;
    L18:
        readGoAway(r13, r0, r8, r9);
        return true;
    L19:
        readPing(r13, r0, r8, r9);
        return true;
    L20:
        readPushPromise(r13, r0, r8, r9);
        return true;
    L21:
        readSettings(r13, r0, r8, r9);
        return true;
    L22:
        readRstStream(r13, r0, r8, r9);
        return true;
    L23:
        readPriority(r13, r0, r8, r9);
        return true;
    L24:
        readHeaders(r13, r0, r8, r9);
        return true;
    L25:
        readData(r13, r0, r8, r9);
        return true;
    L11:
        if (r7 == 4) goto L15;
        throw new IOException(Intrinsics.o("Expected a SETTINGS frame but was ", Http2.INSTANCE.formattedType$okhttp(r7)));
    L29:
        throw new IOException(Intrinsics.o("FRAME_SIZE_ERROR: ", Integer.valueOf(r0)));
    L30:
        return false;
    }

    public final void readConnectionPreface(@NotNull Handler r5) throws IOException {
        Intrinsics.checkNotNullParameter(r5, "handler");
        if (this.client == true) goto L5;
        BufferedSource r6 = this.source;
        ByteString r0 = Http2.CONNECTION_PREFACE;
        ByteString r7 = r6.readByteString(r0.size());
        Logger r1 = logger;
        if (r1.isLoggable(Level.FINE) == false) goto L13;
        r1.fine(Util.format(Intrinsics.o("<< CONNECTION ", r7.hex()), new Object[0]));
    L13:
        if (Intrinsics.c(r0, r7) == false) goto L16;
        return;
    L16:
        throw new IOException(Intrinsics.o("Expected a connection header but was ", r7.utf8()));
    L5:
        if (nextFrame(true, r5) == false) goto L8;
        return;
    L8:
        throw new IOException("Required SETTINGS preface not received");
    }
}
