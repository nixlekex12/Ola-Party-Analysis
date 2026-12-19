package okhttp3.internal.ws;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.h;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.Task;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.connection.Exchange;
import okhttp3.internal.connection.RealCall;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class RealWebSocket implements WebSocket, WebSocketReader.FrameCallback {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private static final List<Protocol> ONLY_HTTP1 = null;
    private boolean awaitingPong;

    @Nullable
    private Call call;
    private boolean enqueuedClose;

    @Nullable
    private WebSocketExtensions extensions;
    private boolean failed;

    @NotNull
    private final String key;

    @NotNull
    private final WebSocketListener listener;

    @NotNull
    private final ArrayDeque<Object> messageAndCloseQueue;
    private long minimumDeflateSize;

    @Nullable
    private String name;

    @NotNull
    private final Request originalRequest;
    private final long pingIntervalMillis;

    @NotNull
    private final ArrayDeque<ByteString> pongQueue;
    private long queueSize;

    @NotNull
    private final Random random;

    @Nullable
    private WebSocketReader reader;
    private int receivedCloseCode;

    @Nullable
    private String receivedCloseReason;
    private int receivedPingCount;
    private int receivedPongCount;
    private int sentPingCount;

    @Nullable
    private Streams streams;

    @NotNull
    private TaskQueue taskQueue;

    @Nullable
    private WebSocketWriter writer;

    @Nullable
    private Task writerTask;

    @Metadata
    public static final class Close {
        private final long cancelAfterCloseMillis;
        private final int code;

        @Nullable
        private final ByteString reason;

        public Close(int r1, @Nullable ByteString r2, long r3) {
            this.code = r1;
            this.reason = r2;
            this.cancelAfterCloseMillis = r3;
        }

        public final long getCancelAfterCloseMillis() {
            return this.cancelAfterCloseMillis;
        }

        public final int getCode() {
            return this.code;
        }

        @Nullable
        public final ByteString getReason() {
            return this.reason;
        }
    }

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public static final class Message {

        @NotNull
        private final ByteString data;
        private final int formatOpcode;

        public Message(int r2, @NotNull ByteString r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
            this.formatOpcode = r2;
            this.data = r3;
        }

        @NotNull
        public final ByteString getData() {
            return this.data;
        }

        public final int getFormatOpcode() {
            return this.formatOpcode;
        }
    }

    @Metadata
    public static abstract class Streams implements Closeable {
        private final boolean client;

        @NotNull
        private final BufferedSink sink;

        @NotNull
        private final BufferedSource source;

        public Streams(boolean r2, @NotNull BufferedSource r3, @NotNull BufferedSink r4) {
            Intrinsics.checkNotNullParameter(r3, "source");
            Intrinsics.checkNotNullParameter(r4, "sink");
            this.client = r2;
            this.source = r3;
            this.sink = r4;
        }

        public final boolean getClient() {
            return this.client;
        }

        @NotNull
        public final BufferedSink getSink() {
            return this.sink;
        }

        @NotNull
        public final BufferedSource getSource() {
            return this.source;
        }
    }

    @Metadata
    private final class WriterTask extends Task {
        final /* synthetic */ RealWebSocket this$0;

        public WriterTask(RealWebSocket r4) {
            Intrinsics.checkNotNullParameter(r4, "this$0");
            this.this$0 = r4;
            super(Intrinsics.o(RealWebSocket.access$getName$p(r4), " writer"), false, 2, null);
        }

        @Override // okhttp3.internal.concurrent.Task
        public long runOnce() {
            if (this.this$0.writeOneFrame$okhttp() == false) goto L12;
            return 0;
        L12:
            return -1;
        L6:
            e = move-exception;
            this.this$0.failWebSocket(e, null);
            return -1;
        }
    }

    static {
        Companion = new Companion(null);
        ONLY_HTTP1 = r.e(Protocol.HTTP_1_1);
    }

    public RealWebSocket(@NotNull TaskRunner r2, @NotNull Request r3, @NotNull WebSocketListener r4, @NotNull Random r5, long r6, @Nullable WebSocketExtensions r8, long r9) {
        Intrinsics.checkNotNullParameter(r2, "taskRunner");
        Intrinsics.checkNotNullParameter(r3, "originalRequest");
        Intrinsics.checkNotNullParameter(r4, "listener");
        Intrinsics.checkNotNullParameter(r5, "random");
        this.originalRequest = r3;
        this.listener = r4;
        this.random = r5;
        this.pingIntervalMillis = r6;
        this.extensions = r8;
        this.minimumDeflateSize = r9;
        this.taskQueue = r2.newQueue();
        this.pongQueue = new ArrayDeque();
        this.messageAndCloseQueue = new ArrayDeque();
        this.receivedCloseCode = -1;
        if (Intrinsics.c("GET", r3.method()) == false) goto L7;
        ByteString.Companion r7 = ByteString.Companion;
        byte[] r10 = new byte[16];
        r5.nextBytes(r10);
        Unit r11 = Unit.a;
        this.key = ByteString.Companion.of$default(r7, r10, 0, 0, 3, null).base64();
        return;
    L7:
        throw new IllegalArgumentException(Intrinsics.o("Request must be GET: ", r3.method()).toString());
    }

    public static final /* synthetic */ ArrayDeque access$getMessageAndCloseQueue$p(RealWebSocket r0) {
        return r0.messageAndCloseQueue;
    }

    public static final /* synthetic */ String access$getName$p(RealWebSocket r0) {
        return r0.name;
    }

    public static final /* synthetic */ boolean access$isValid(RealWebSocket r0, WebSocketExtensions r1) {
        return r0.isValid(r1);
    }

    public static final /* synthetic */ void access$setExtensions$p(RealWebSocket r0, WebSocketExtensions r1) {
        r0.extensions = r1;
    }

    private final boolean isValid(WebSocketExtensions r5) {
        if (r5.unknownValues == false) goto L6;
        return false;
    L6:
        if (r5.clientMaxWindowBits == null) goto L9;
        return false;
    L9:
        if (r5.serverMaxWindowBits != null) goto L11;
        return true;
    L11:
        if (new IntRange(8, 15).i(r5.serverMaxWindowBits.intValue()) == true) goto L15;
        return false;
    L15:
        return true;
    }

    private final void runWriter() {
        if (Util.assertionsEnabled == true) goto L5;
    L9:
        Task r3 = this.writerTask;
        if (r3 == null) goto L13;
        TaskQueue.schedule$default(this.taskQueue, r3, 0, 2, null);
        return;
    L13:
        return;
    L5:
        if (Thread.holdsLock(this) == true) goto L9;
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + this);
    }

    private final synchronized boolean send(ByteString r7, int r8) {
        monitor-enter(this);
    L19:
        th = move-exception;
        throw th;
    L4:
        if (this.failed == false) goto L6;
    L17:
        monitor-exit(this);
        return false;
    L6:
        if (this.enqueuedClose == true) goto L17;
        if ((this.queueSize + ((long) r7.size())) <= 16777216) goto L13;
        close(1001, null);     // Catch: Throwable -> L19
        monitor-exit(this);
        return false;
    L13:
        this.queueSize += (long) r7.size();     // Catch: Throwable -> L19
        this.messageAndCloseQueue.add(new Message(r8, r7));     // Catch: Throwable -> L19
        runWriter();     // Catch: Throwable -> L19
        monitor-exit(this);
        return true;
    }

    public final void awaitTermination(long r2, @NotNull TimeUnit r4) throws InterruptedException {
        Intrinsics.checkNotNullParameter(r4, "timeUnit");
        this.taskQueue.idleLatch().await(r2, r4);
    }

    @Override // okhttp3.WebSocket
    public void cancel() {
        Call r0 = this.call;
        Intrinsics.e(r0);
        r0.cancel();
    }

    public final void checkUpgradeSuccess$okhttp(@NotNull Response r8, @Nullable Exchange r9) throws IOException {
        Intrinsics.checkNotNullParameter(r8, "response");
        if (r8.code() != 101) goto L21;
        String r0 = Response.header$default(r8, "Connection", null, 2, null);
        if (h.z("Upgrade", r0, true) == false) goto L19;
        String r1 = Response.header$default(r8, "Upgrade", null, 2, null);
        if (h.z("websocket", r1, true) == false) goto L17;
        String r10 = Response.header$default(r8, "Sec-WebSocket-Accept", null, 2, null);
        String r2 = ByteString.Companion.encodeUtf8(Intrinsics.o(this.key, "258EAFA5-E914-47DA-95CA-C5AB0DC85B11")).sha1().base64();
        if (Intrinsics.c(r2, r10) == false) goto L15;
        if (r9 == null) goto L13;
        return;
    L13:
        throw new ProtocolException("Web Socket exchange missing: bad interceptor?");
    L15:
        throw new ProtocolException("Expected 'Sec-WebSocket-Accept' header value '" + r2 + "' but was '" + r10 + '\'');
    L17:
        throw new ProtocolException("Expected 'Upgrade' header value 'websocket' but was '" + r1 + '\'');
    L19:
        throw new ProtocolException("Expected 'Connection' header value 'Upgrade' but was '" + r0 + '\'');
    L21:
        throw new ProtocolException("Expected HTTP 101 response but was '" + r8.code() + ' ' + r8.message() + '\'');
    }

    @Override // okhttp3.WebSocket
    public boolean close(int r3, @Nullable String r4) {
        return close(r3, r4, 60000);
    }

    public final synchronized boolean close(int r9, @Nullable String r10, long r11) {
        monitor-enter(this);
        WebSocketProtocol.INSTANCE.validateCloseCode(r9);     // Catch: Throwable -> L23
        ByteString r0 = null;
        if (r10 == null) goto L14;
        r0 = ByteString.Companion.encodeUtf8(r10);     // Catch: Throwable -> L23
        if (r0.size() > 123) goto L8;
        boolean r3 = true;
    L9:
        if (r3 == true) goto L14;
        throw new IllegalArgumentException(Intrinsics.o("reason.size() > 123: ", r10).toString());     // Catch: Throwable -> L23
    L8:
        r3 = false;
    L14:
        if (this.failed == false) goto L16;
    L21:
        monitor-exit(this);
        return false;
    L16:
        if (this.enqueuedClose == true) goto L21;
        this.enqueuedClose = true;     // Catch: Throwable -> L23
        this.messageAndCloseQueue.add(new Close(r9, r0, r11));     // Catch: Throwable -> L23
        runWriter();     // Catch: Throwable -> L23
        monitor-exit(this);
        return true;
    L23:
        th = move-exception;
        throw th;
    }

    public final void connect(@NotNull OkHttpClient r5) {
        Intrinsics.checkNotNullParameter(r5, "client");
        if (this.originalRequest.header("Sec-WebSocket-Extensions") == null) goto L6;
        failWebSocket(new ProtocolException("Request header not permitted: 'Sec-WebSocket-Extensions'"), null);
        return;
    L6:
        OkHttpClient r6 = r5.newBuilder().eventListener(EventListener.NONE).protocols(ONLY_HTTP1).build();
        final Request r0 = this.originalRequest.newBuilder().header("Upgrade", "websocket").header("Connection", "Upgrade").header("Sec-WebSocket-Key", this.key).header("Sec-WebSocket-Version", "13").header("Sec-WebSocket-Extensions", "permessage-deflate").build();
        RealCall r1 = new RealCall(r6, r0, true);
        this.call = r1;
        Intrinsics.e(r1);
        r1.enqueue(new AnonymousClass1(this, r0));
    }

    public final void failWebSocket(@NotNull Exception r5, @Nullable Response r6) {
        Intrinsics.checkNotNullParameter(r5, "e");
        monitor-enter(this);
    L33:
        th = move-exception;
        throw th;
    L5:
        if (this.failed == false) goto L9;
        monitor-exit(this);
        return;
    L9:
        this.failed = true;     // Catch: Throwable -> L33
        Streams r0 = this.streams;     // Catch: Throwable -> L33
        this.streams = null;     // Catch: Throwable -> L33
        WebSocketReader r2 = this.reader;     // Catch: Throwable -> L33
        this.reader = null;     // Catch: Throwable -> L33
        WebSocketWriter r3 = this.writer;     // Catch: Throwable -> L33
        this.writer = null;     // Catch: Throwable -> L33
        this.taskQueue.shutdown();     // Catch: Throwable -> L33
        Unit r1 = Unit.a;     // Catch: Throwable -> L33
        monitor-exit(this);
        this.listener.onFailure(this, r5, r6);     // Catch: Throwable -> L22
        if (r0 == null) goto L15;
        Util.closeQuietly(r0);
    L15:
        if (r2 == null) goto L18;
        Util.closeQuietly(r2);
    L18:
        if (r3 == null) goto L40;
        Util.closeQuietly(r3);
        return;
    L40:
        return;
    L22:
        th = move-exception;
        if (r0 == null) goto L26;
        Util.closeQuietly(r0);
    L26:
        if (r2 == null) goto L29;
        Util.closeQuietly(r2);
    L29:
        if (r3 == null) goto L32;
        Util.closeQuietly(r3);
    L32:
        throw th;
    }

    @NotNull
    public final WebSocketListener getListener$okhttp() {
        return this.listener;
    }

    public final void initReaderAndWriter(@NotNull String r11, @NotNull Streams r12) throws IOException {
        Intrinsics.checkNotNullParameter(r11, "name");
        Intrinsics.checkNotNullParameter(r12, "streams");
        WebSocketExtensions r0 = this.extensions;
        Intrinsics.e(r0);
        monitor-enter(this);
        this.name = r11;     // Catch: Throwable -> L14
        this.streams = r12;     // Catch: Throwable -> L14
        this.writer = new WebSocketWriter(r12.getClient(), r12.getSink(), this.random, r0.perMessageDeflate, r0.noContextTakeover(r12.getClient()), this.minimumDeflateSize);     // Catch: Throwable -> L14
        this.writerTask = new WriterTask(this);     // Catch: Throwable -> L14
        long r1 = this.pingIntervalMillis;     // Catch: Throwable -> L14
        if (r1 == 0) goto L8;
        final long r2 = TimeUnit.MILLISECONDS.toNanos(r1);     // Catch: Throwable -> L14
        TaskQueue r3 = this.taskQueue;     // Catch: Throwable -> L14
        final String r13 = Intrinsics.o(r11, " ping");     // Catch: Throwable -> L14
        r3.schedule(new RealWebSocket$initReaderAndWriter$lambda3$$inlined$schedule$1(r13, this, r2), r2);     // Catch: Throwable -> L14
    L8:
        if ((!this.messageAndCloseQueue.isEmpty()) == false) goto L10;
        runWriter();     // Catch: Throwable -> L14
    L10:
        Unit r14 = Unit.a;     // Catch: Throwable -> L14
        monitor-exit(this);
        this.reader = new WebSocketReader(r12.getClient(), r12.getSource(), this, r0.perMessageDeflate, r0.noContextTakeover(!r12.getClient()));
        return;
    L14:
        th = move-exception;
        throw th;
    }

    public final void loopReader() throws IOException {
    L3:
        if (this.receivedCloseCode != (-1)) goto L5;
        WebSocketReader r0 = this.reader;
        Intrinsics.e(r0);
        r0.processNextFrame();
        goto L3
    }

    @Override // okhttp3.internal.ws.WebSocketReader.FrameCallback
    public void onReadClose(int r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "reason");
        boolean r0 = true;
        if (r5 == (-1)) goto L5;
        boolean r3 = true;
    L6:
        if (r3 == false) goto L51;
        monitor-enter(this);
    L47:
        th = move-exception;
        throw th;
    L9:
        if (this.receivedCloseCode == (-1)) goto L12;
        r0 = false;
    L12:
        if (r0 == false) goto L46;
        this.receivedCloseCode = r5;     // Catch: Throwable -> L47
        this.receivedCloseReason = r6;     // Catch: Throwable -> L47
        Streams r1 = null;
        if (this.enqueuedClose == true) goto L16;
    L18:
        WebSocketReader r2 = null;
        WebSocketWriter r4 = null;
    L19:
        Unit r7 = Unit.a;     // Catch: Throwable -> L47
        monitor-exit(this);
        this.listener.onClosing(this, r5, r6);     // Catch: Throwable -> L34
        if (r1 == null) goto L24;
        this.listener.onClosed(this, r5, r6);     // Catch: Throwable -> L34
    L24:
        if (r1 == null) goto L27;
        Util.closeQuietly(r1);
    L27:
        if (r2 == null) goto L30;
        Util.closeQuietly(r2);
    L30:
        if (r4 == null) goto L55;
        Util.closeQuietly(r4);
        return;
    L55:
        return;
    L34:
        th = move-exception;
        if (r1 == null) goto L38;
        Util.closeQuietly(r1);
    L38:
        if (r2 == null) goto L41;
        Util.closeQuietly(r2);
    L41:
        if (r4 == null) goto L44;
        Util.closeQuietly(r4);
    L44:
        throw th;
    L16:
        if (this.messageAndCloseQueue.isEmpty() == false) goto L18;
        Streams r8 = this.streams;     // Catch: Throwable -> L47
        this.streams = null;     // Catch: Throwable -> L47
        r2 = this.reader;     // Catch: Throwable -> L47
        this.reader = null;     // Catch: Throwable -> L47
        r4 = this.writer;     // Catch: Throwable -> L47
        this.writer = null;     // Catch: Throwable -> L47
        this.taskQueue.shutdown();     // Catch: Throwable -> L47
        r1 = r8;
        goto L19
    L46:
        throw new IllegalStateException("already closed".toString());     // Catch: Throwable -> L47
    L51:
        throw new IllegalArgumentException("Failed requirement.".toString());
    L5:
        r3 = false;
        goto L6
    }

    @Override // okhttp3.internal.ws.WebSocketReader.FrameCallback
    public void onReadMessage(@NotNull String r2) throws IOException {
        Intrinsics.checkNotNullParameter(r2, "text");
        this.listener.onMessage(this, r2);
    }

    @Override // okhttp3.internal.ws.WebSocketReader.FrameCallback
    public void onReadMessage(@NotNull ByteString r2) throws IOException {
        Intrinsics.checkNotNullParameter(r2, "bytes");
        this.listener.onMessage(this, r2);
    }

    @Override // okhttp3.internal.ws.WebSocketReader.FrameCallback
    public synchronized void onReadPing(@NotNull ByteString r2) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r2, "payload");     // Catch: Throwable -> L15
        if (this.failed == false) goto L6;
    L13:
        monitor-exit(this);
        return;
    L6:
        if (this.enqueuedClose == true) goto L8;
    L10:
        this.pongQueue.add(r2);     // Catch: Throwable -> L15
        runWriter();     // Catch: Throwable -> L15
        this.receivedPingCount++;     // Catch: Throwable -> L15
        monitor-exit(this);
        return;
    L8:
        if (this.messageAndCloseQueue.isEmpty() == false) goto L10;
    L15:
        th = move-exception;
        throw th;
    }

    @Override // okhttp3.internal.ws.WebSocketReader.FrameCallback
    public synchronized void onReadPong(@NotNull ByteString r2) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r2, "payload");     // Catch: Throwable -> L6
        this.receivedPongCount++;     // Catch: Throwable -> L6
        this.awaitingPong = false;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized boolean pong(@NotNull ByteString r2) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r2, "payload");     // Catch: Throwable -> L15
        if (this.failed == false) goto L6;
    L14:
        boolean r3 = false;
    L12:
        monitor-exit(this);
        return r3;
    L6:
        if (this.enqueuedClose == true) goto L8;
    L10:
        this.pongQueue.add(r2);     // Catch: Throwable -> L15
        runWriter();     // Catch: Throwable -> L15
        r3 = true;
        goto L12
    L8:
        if (this.messageAndCloseQueue.isEmpty() == false) goto L10;
    L15:
        th = move-exception;
        throw th;
    }

    public final boolean processNextFrame() throws IOException {
        WebSocketReader r1 = this.reader;     // Catch: Exception -> L7
        Intrinsics.e(r1);     // Catch: Exception -> L7
        r1.processNextFrame();     // Catch: Exception -> L7
        if (this.receivedCloseCode != (-1)) goto L12;
        return true;
    L12:
        return false;
    L7:
        e = move-exception;
        failWebSocket(e, null);
        return false;
    }

    @Override // okhttp3.WebSocket
    public synchronized long queueSize() {
        monitor-enter(this);
        long r0 = this.queueSize;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized int receivedPingCount() {
        monitor-enter(this);
        int r0 = this.receivedPingCount;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized int receivedPongCount() {
        monitor-enter(this);
        int r0 = this.receivedPongCount;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // okhttp3.WebSocket
    @NotNull
    public Request request() {
        return this.originalRequest;
    }

    @Override // okhttp3.WebSocket
    public boolean send(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "text");
        return send(ByteString.Companion.encodeUtf8(r2), 1);
    }

    @Override // okhttp3.WebSocket
    public boolean send(@NotNull ByteString r2) {
        Intrinsics.checkNotNullParameter(r2, "bytes");
        return send(r2, 2);
    }

    public final synchronized int sentPingCount() {
        monitor-enter(this);
        int r0 = this.sentPingCount;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final void tearDown() throws InterruptedException {
        this.taskQueue.shutdown();
        this.taskQueue.idleLatch().await(10, TimeUnit.SECONDS);
    }

    public final boolean writeOneFrame$okhttp() throws IOException {
        monitor-enter(this);
    L65:
        th = move-exception;
        throw th;
    L5:
        if (this.failed == false) goto L8;
        monitor-exit(this);
        return false;
    L8:
        WebSocketWriter r0 = this.writer;     // Catch: Throwable -> L65
        ByteString r2 = this.pongQueue.poll();     // Catch: Throwable -> L65
        final boolean r3 = true;
        int r4 = -1;
        Object r5 = null;
        if (r2 != null) goto L22;
        Object r6 = this.messageAndCloseQueue.poll();     // Catch: Throwable -> L65
        if ((r6 instanceof Close) == false) goto L17;
        int r1 = this.receivedCloseCode;     // Catch: Throwable -> L65
        String r7 = this.receivedCloseReason;     // Catch: Throwable -> L65
        if (r1 == (-1)) goto L15;
        Streams r8 = this.streams;     // Catch: Throwable -> L65
        this.streams = null;     // Catch: Throwable -> L65
        WebSocketReader r9 = this.reader;     // Catch: Throwable -> L65
        this.reader = null;     // Catch: Throwable -> L65
        Closeable r10 = this.writer;     // Catch: Throwable -> L65
        this.writer = null;     // Catch: Throwable -> L65
        this.taskQueue.shutdown();     // Catch: Throwable -> L65
        r5 = r6;
        r4 = r1;
        Streams r11 = r8;
    L23:
        Unit r12 = Unit.a;     // Catch: Throwable -> L65
        monitor-exit(this);
        if (r2 == null) goto L28;
        Intrinsics.e(r0);     // Catch: Throwable -> L54
        r0.writePong(r2);     // Catch: Throwable -> L54
    L42:
        if (r11 == null) goto L45;
        Util.closeQuietly(r11);
    L45:
        if (r9 == null) goto L48;
        Util.closeQuietly(r9);
    L48:
        if (r10 == null) goto L51;
        Util.closeQuietly(r10);
    L51:
        return true;
    L28:
        if ((r5 instanceof Message) == false) goto L38;
        Message r13 = (Message) r5;     // Catch: Throwable -> L54
        Intrinsics.e(r0);     // Catch: Throwable -> L54
        r0.writeMessageFrame(r13.getFormatOpcode(), r13.getData());     // Catch: Throwable -> L54
        monitor-enter(this);     // Catch: Throwable -> L54
        this.queueSize -= (long) r13.getData().size();     // Catch: Throwable -> L34
        monitor-exit(this);     // Catch: Throwable -> L54
        goto L42
    L34:
        th = move-exception;
        throw th;     // Catch: Throwable -> L54
    L38:
        if ((r5 instanceof Close) == false) goto L53;
        Close r14 = (Close) r5;     // Catch: Throwable -> L54
        Intrinsics.e(r0);     // Catch: Throwable -> L54
        r0.writeClose(r14.getCode(), r14.getReason());     // Catch: Throwable -> L54
        if (r11 == null) goto L42;
        WebSocketListener r15 = this.listener;     // Catch: Throwable -> L54
        Intrinsics.e(r7);     // Catch: Throwable -> L54
        r15.onClosed(this, r4, r7);     // Catch: Throwable -> L54
        goto L42
    L53:
        throw new AssertionError();     // Catch: Throwable -> L54
    L54:
        th = move-exception;
        if (r11 == null) goto L58;
        Util.closeQuietly(r11);
    L58:
        if (r9 == null) goto L61;
        Util.closeQuietly(r9);
    L61:
        if (r10 == null) goto L64;
        Util.closeQuietly(r10);
    L64:
        throw th;
    L15:
        long r16 = ((Close) r6).getCancelAfterCloseMillis();     // Catch: Throwable -> L65
        TaskQueue r17 = this.taskQueue;     // Catch: Throwable -> L65
        final String r18 = Intrinsics.o(this.name, " cancel");     // Catch: Throwable -> L65
        r17.schedule(new RealWebSocket$writeOneFrame$lambda8$$inlined$execute$default$1(r18, r3, this), TimeUnit.MILLISECONDS.toNanos(r16));     // Catch: Throwable -> L65
        r4 = r1;
        r11 = null;
        r9 = null;
    L21:
        r10 = r9;
        r5 = r6;
        goto L23
    L17:
        if (r6 != null) goto L20;
        monitor-exit(this);
        return false;
    L20:
        r11 = null;
        r7 = null;
        r9 = null;
        goto L21
    L22:
        r11 = null;
        r7 = null;
        r9 = null;
        r10 = null;
        goto L23
    }

    public final void writePingFrame$okhttp() {
        monitor-enter(this);
    L26:
        th = move-exception;
        throw th;
    L4:
        if (this.failed == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        WebSocketWriter r0 = this.writer;     // Catch: Throwable -> L26
        if (r0 != null) goto L12;
        monitor-exit(this);
        return;
    L12:
        if (this.awaitingPong == false) goto L14;
        int r1 = this.sentPingCount;     // Catch: Throwable -> L26
    L15:
        this.sentPingCount++;     // Catch: Throwable -> L26
        this.awaitingPong = true;     // Catch: Throwable -> L26
        Unit r3 = Unit.a;     // Catch: Throwable -> L26
        monitor-exit(this);
        if (r1 == (-1)) goto L29;
        failWebSocket(new SocketTimeoutException("sent ping but didn't receive pong within " + this.pingIntervalMillis + "ms (after " + (r1 - 1) + " successful ping/pongs)"), null);
        return;
    L29:
        r0.writePing(ByteString.EMPTY);     // Catch: IOException -> L23
        return;
    L23:
        e = move-exception;
        failWebSocket(e, null);
        return;
    L14:
        r1 = -1;
        goto L15
    }
}
