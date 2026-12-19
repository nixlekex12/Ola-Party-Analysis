package okhttp3.internal.http2;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import okhttp3.internal.Util;
import okhttp3.internal.concurrent.TaskQueue;
import okhttp3.internal.concurrent.TaskRunner;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class Http2Connection implements Closeable {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private static final Settings DEFAULT_SETTINGS = null;
    private long awaitPingsSent;
    private long awaitPongsReceived;
    private final boolean client;

    @NotNull
    private final String connectionName;

    @NotNull
    private final Set<Integer> currentPushRequests;
    private long degradedPingsSent;
    private long degradedPongDeadlineNs;
    private long degradedPongsReceived;
    private long intervalPingsSent;
    private long intervalPongsReceived;
    private boolean isShutdown;
    private int lastGoodStreamId;

    @NotNull
    private final Listener listener;
    private int nextStreamId;

    @NotNull
    private final Settings okHttpSettings;

    @NotNull
    private Settings peerSettings;

    @NotNull
    private final PushObserver pushObserver;

    @NotNull
    private final TaskQueue pushQueue;
    private long readBytesAcknowledged;
    private long readBytesTotal;

    @NotNull
    private final ReaderRunnable readerRunnable;

    @NotNull
    private final TaskQueue settingsListenerQueue;

    @NotNull
    private final Socket socket;

    @NotNull
    private final Map<Integer, Http2Stream> streams;

    @NotNull
    private final TaskRunner taskRunner;
    private long writeBytesMaximum;
    private long writeBytesTotal;

    @NotNull
    private final Http2Writer writer;

    @NotNull
    private final TaskQueue writerQueue;

    @Metadata
    public static final class Builder {
        private boolean client;
        public String connectionName;

        @NotNull
        private Listener listener;
        private int pingIntervalMillis;

        @NotNull
        private PushObserver pushObserver;
        public BufferedSink sink;
        public Socket socket;
        public BufferedSource source;

        @NotNull
        private final TaskRunner taskRunner;

        public Builder(boolean r2, @NotNull TaskRunner r3) {
            Intrinsics.checkNotNullParameter(r3, "taskRunner");
            this.client = r2;
            this.taskRunner = r3;
            this.listener = Listener.REFUSE_INCOMING_STREAMS;
            this.pushObserver = PushObserver.CANCEL;
        }

        public static /* synthetic */ Builder socket$default(Builder r0, Socket r1, String r2, BufferedSource r3, BufferedSink r4, int r5, Object r6) throws IOException {
            if ((r5 & 2) == 0) goto L6;
            r2 = Util.peerName(r1);
        L6:
            if ((r5 & 4) == 0) goto L9;
            r3 = Okio.buffer(Okio.source(r1));
        L9:
            if ((r5 & 8) == 0) goto L12;
            r4 = Okio.buffer(Okio.sink(r1));
        L12:
            return r0.socket(r1, r2, r3, r4);
        }

        @NotNull
        public final Http2Connection build() {
            return new Http2Connection(this);
        }

        public final boolean getClient$okhttp() {
            return this.client;
        }

        @NotNull
        public final String getConnectionName$okhttp() {
            String r0 = this.connectionName;
            if (r0 == null) goto L5;
            return r0;
        L5:
            Intrinsics.x("connectionName");
            return null;
        }

        @NotNull
        public final Listener getListener$okhttp() {
            return this.listener;
        }

        public final int getPingIntervalMillis$okhttp() {
            return this.pingIntervalMillis;
        }

        @NotNull
        public final PushObserver getPushObserver$okhttp() {
            return this.pushObserver;
        }

        @NotNull
        public final BufferedSink getSink$okhttp() {
            BufferedSink r0 = this.sink;
            if (r0 == null) goto L5;
            return r0;
        L5:
            Intrinsics.x("sink");
            return null;
        }

        @NotNull
        public final Socket getSocket$okhttp() {
            Socket r0 = this.socket;
            if (r0 == null) goto L5;
            return r0;
        L5:
            Intrinsics.x("socket");
            return null;
        }

        @NotNull
        public final BufferedSource getSource$okhttp() {
            BufferedSource r0 = this.source;
            if (r0 == null) goto L5;
            return r0;
        L5:
            Intrinsics.x("source");
            return null;
        }

        @NotNull
        public final TaskRunner getTaskRunner$okhttp() {
            return this.taskRunner;
        }

        @NotNull
        public final Builder listener(@NotNull Listener r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            setListener$okhttp(r2);
            return this;
        }

        @NotNull
        public final Builder pingIntervalMillis(int r1) {
            setPingIntervalMillis$okhttp(r1);
            return this;
        }

        @NotNull
        public final Builder pushObserver(@NotNull PushObserver r2) {
            Intrinsics.checkNotNullParameter(r2, "pushObserver");
            setPushObserver$okhttp(r2);
            return this;
        }

        public final void setClient$okhttp(boolean r1) {
            this.client = r1;
        }

        public final void setConnectionName$okhttp(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.connectionName = r2;
        }

        public final void setListener$okhttp(@NotNull Listener r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.listener = r2;
        }

        public final void setPingIntervalMillis$okhttp(int r1) {
            this.pingIntervalMillis = r1;
        }

        public final void setPushObserver$okhttp(@NotNull PushObserver r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.pushObserver = r2;
        }

        public final void setSink$okhttp(@NotNull BufferedSink r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.sink = r2;
        }

        public final void setSocket$okhttp(@NotNull Socket r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.socket = r2;
        }

        public final void setSource$okhttp(@NotNull BufferedSource r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.source = r2;
        }

        @JvmOverloads
        @NotNull
        public final Builder socket(@NotNull Socket r9) throws IOException {
            Intrinsics.checkNotNullParameter(r9, "socket");
            return socket$default(this, r9, null, null, null, 14, null);
        }

        @JvmOverloads
        @NotNull
        public final Builder socket(@NotNull Socket r9, @NotNull String r10) throws IOException {
            Intrinsics.checkNotNullParameter(r9, "socket");
            Intrinsics.checkNotNullParameter(r10, "peerName");
            return socket$default(this, r9, r10, null, null, 12, null);
        }

        @JvmOverloads
        @NotNull
        public final Builder socket(@NotNull Socket r9, @NotNull String r10, @NotNull BufferedSource r11) throws IOException {
            Intrinsics.checkNotNullParameter(r9, "socket");
            Intrinsics.checkNotNullParameter(r10, "peerName");
            Intrinsics.checkNotNullParameter(r11, "source");
            return socket$default(this, r9, r10, r11, null, 8, null);
        }

        @JvmOverloads
        @NotNull
        public final Builder socket(@NotNull Socket r2, @NotNull String r3, @NotNull BufferedSource r4, @NotNull BufferedSink r5) throws IOException {
            Intrinsics.checkNotNullParameter(r2, "socket");
            Intrinsics.checkNotNullParameter(r3, "peerName");
            Intrinsics.checkNotNullParameter(r4, "source");
            Intrinsics.checkNotNullParameter(r5, "sink");
            setSocket$okhttp(r2);
            if (getClient$okhttp() == false) goto L5;
            String r6 = Util.okHttpName + ' ' + r3;
        L6:
            setConnectionName$okhttp(r6);
            setSource$okhttp(r4);
            setSink$okhttp(r5);
            return this;
        L5:
            r6 = Intrinsics.o("MockWebServer ", r3);
            goto L6
        }
    }

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final Settings getDEFAULT_SETTINGS() {
            return Http2Connection.access$getDEFAULT_SETTINGS$cp();
        }
    }

    @Metadata
    public static abstract class Listener {

        @NotNull
        public static final Companion Companion = null;

        @JvmField
        @NotNull
        public static final Listener REFUSE_INCOMING_STREAMS = null;

        @Metadata
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker r1) {
                this();
            }
        }

        static {
            Companion = new Companion(null);
            REFUSE_INCOMING_STREAMS = new Http2Connection$Listener$Companion$REFUSE_INCOMING_STREAMS$1();
        }

        public Listener() {
        }

        public void onSettings(@NotNull Http2Connection r2, @NotNull Settings r3) {
            Intrinsics.checkNotNullParameter(r2, "connection");
            Intrinsics.checkNotNullParameter(r3, "settings");
        }

        public abstract void onStream(@NotNull Http2Stream r1) throws IOException;
    }

    @Metadata
    public final class ReaderRunnable implements Http2Reader.Handler, Function0<Unit> {

        @NotNull
        private final Http2Reader reader;
        final /* synthetic */ Http2Connection this$0;

        public ReaderRunnable(@NotNull Http2Connection r2, Http2Reader r3) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            Intrinsics.checkNotNullParameter(r3, "reader");
            this.this$0 = r2;
            this.reader = r3;
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        public void ackSettings() {
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        public void alternateService(int r1, @NotNull String r2, @NotNull ByteString r3, @NotNull String r4, int r5, long r6) {
            Intrinsics.checkNotNullParameter(r2, "origin");
            Intrinsics.checkNotNullParameter(r3, "protocol");
            Intrinsics.checkNotNullParameter(r4, "host");
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r13v1 */
        /* JADX WARN: Type inference failed for: r13v2, types: [T, okhttp3.internal.http2.Settings] */
        /* JADX WARN: Type inference failed for: r13v3 */
        public final void applyAndAckSettings(boolean r12, @NotNull Settings r13) {
            Intrinsics.checkNotNullParameter(r13, "settings");
            final Ref$ObjectRef r0 = new Ref$ObjectRef();
            Http2Writer r1 = this.this$0.getWriter();
            final Http2Connection r2 = this.this$0;
            monitor-enter(r1);
            monitor-enter(r2);     // Catch: Throwable -> L43
            Settings r3 = r2.getPeerSettings();     // Catch: Throwable -> L40
            if (r12 == false) goto L8;
            ?? r14 = r13;
        L9:
            r0.element = r14;     // Catch: Throwable -> L40
            long r15 = ((long) r14.getInitialWindowSize()) - ((long) r3.getInitialWindowSize());     // Catch: Throwable -> L40
            int r4 = 0;
            if (r15 != 0) goto L12;
        L19:
            Http2Stream[] r6 = null;
        L20:
            r2.setPeerSettings((Settings) r0.element);     // Catch: Throwable -> L40
            TaskQueue r7 = Http2Connection.access$getSettingsListenerQueue$p(r2);     // Catch: Throwable -> L40
            final String r8 = Intrinsics.o(r2.getConnectionName$okhttp(), " onSettings");     // Catch: Throwable -> L40
            final boolean r10 = true;
            r7.schedule(new Http2Connection$ReaderRunnable$applyAndAckSettings$lambda7$lambda6$$inlined$execute$default$1(r8, r10, r2, r0), 0);     // Catch: Throwable -> L40
            Unit r5 = Unit.a;     // Catch: Throwable -> L40
            monitor-exit(r2);     // Catch: Throwable -> L43
            r2.getWriter().applyAndAckSettings((Settings) r0.element);     // Catch: IOException -> L24 Throwable -> L43
        L26:
            Unit r9 = Unit.a;     // Catch: Throwable -> L43
            monitor-exit(r1);
            if (r6 == null) goto L39;
            int r11 = r6.length;
        L30:
            if (r4 >= r11) goto L53;
            Http2Stream r16 = r6[r4];
            r4 = r4 + 1;
            monitor-enter(r16);
            r16.addBytesToWriteWindow(r15);     // Catch: Throwable -> L36
            Unit r17 = Unit.a;     // Catch: Throwable -> L36
            monitor-exit(r16);
        L36:
            th = move-exception;
            throw th;
        L53:
            return;
        L39:
            return;
        L24:
            e = move-exception;
            Http2Connection.access$failConnection(r2, e);     // Catch: Throwable -> L43
            goto L26
        L12:
            if (r2.getStreams$okhttp().isEmpty() == true) goto L19;
            Object[] r18 = r2.getStreams$okhttp().values().toArray(new Http2Stream[0]);     // Catch: Throwable -> L40
            if (r18 == null) goto L18;
            r6 = (Http2Stream[]) r18;     // Catch: Throwable -> L40
            goto L20
        L18:
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");     // Catch: Throwable -> L40
        L8:
            Settings r19 = new Settings();     // Catch: Throwable -> L40
            r19.merge(r3);     // Catch: Throwable -> L40
            r19.merge(r13);     // Catch: Throwable -> L40
            r14 = r19;
        L40:
            th = move-exception;
            throw th;     // Catch: Throwable -> L43
        L43:
            th = move-exception;
            throw th;
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        public void data(boolean r3, int r4, @NotNull BufferedSource r5, int r6) throws IOException {
            Intrinsics.checkNotNullParameter(r5, "source");
            if (this.this$0.pushedStream$okhttp(r4) == false) goto L6;
            this.this$0.pushDataLater$okhttp(r4, r5, r6, r3);
            return;
        L6:
            Http2Stream r0 = this.this$0.getStream(r4);
            if (r0 != null) goto L10;
            this.this$0.writeSynResetLater$okhttp(r4, ErrorCode.PROTOCOL_ERROR);
            long r1 = r6;
            this.this$0.updateConnectionFlowControl$okhttp(r1);
            r5.skip(r1);
            return;
        L10:
            r0.receiveData(r5, r6);
            if (r3 == false) goto L14;
            r0.receiveHeaders(Util.EMPTY_HEADERS, true);
            return;
        }

        @NotNull
        public final Http2Reader getReader$okhttp() {
            return this.reader;
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        public void goAway(int r4, @NotNull ErrorCode r5, @NotNull ByteString r6) {
            Intrinsics.checkNotNullParameter(r5, "errorCode");
            Intrinsics.checkNotNullParameter(r6, "debugData");
            r6.size();
            Http2Connection r7 = this.this$0;
            monitor-enter(r7);
            int r0 = 0;
            Object[] r8 = r7.getStreams$okhttp().values().toArray(new Http2Stream[0]);     // Catch: Throwable -> L18
            if (r8 == null) goto L17;
            Http2Connection.access$setShutdown$p(r7, true);     // Catch: Throwable -> L18
            Unit r1 = Unit.a;     // Catch: Throwable -> L18
            monitor-exit(r7);
            Http2Stream[] r9 = (Http2Stream[]) r8;
            int r10 = r9.length;
        L9:
            if (r0 >= r10) goto L15;
            Http2Stream r2 = r9[r0];
            r0 = r0 + 1;
            if (r2.getId() <= r4) goto L9;
            if (r2.isLocallyInitiated() == false) goto L9;
            r2.receiveRstStream(ErrorCode.REFUSED_STREAM);
            this.this$0.removeStream$okhttp(r2.getId());
            goto L9
        L15:
            return;
        L17:
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");     // Catch: Throwable -> L18
        L18:
            th = move-exception;
            throw th;
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        public void headers(boolean r7, int r8, int r9, @NotNull List<Header> r10) {
            Intrinsics.checkNotNullParameter(r10, "headerBlock");
            if (this.this$0.pushedStream$okhttp(r8) == false) goto L6;
            this.this$0.pushHeadersLater$okhttp(r8, r10, r7);
            return;
        L6:
            final Http2Connection r11 = this.this$0;
            monitor-enter(r11);
            Http2Stream r0 = r11.getStream(r8);     // Catch: Throwable -> L29
            if (r0 == null) goto L11;
            Unit r12 = Unit.a;     // Catch: Throwable -> L29
            monitor-exit(r11);
            r0.receiveHeaders(Util.toHeaders(r10), r7);
            return;
        L11:
            if (Http2Connection.access$isShutdown$p(r11) == false) goto L15;
            monitor-exit(r11);
            return;
        L15:
            if (r8 > r11.getLastGoodStreamId$okhttp()) goto L19;
            monitor-exit(r11);
            return;
        L19:
            if ((r8 % 2) != (r11.getNextStreamId$okhttp() % 2)) goto L22;
            monitor-exit(r11);
            return;
        L22:
            final Http2Stream r13 = new Http2Stream(r8, r11, false, r7, Util.toHeaders(r10));     // Catch: Throwable -> L29
            r11.setLastGoodStreamId$okhttp(r8);     // Catch: Throwable -> L29
            r11.getStreams$okhttp().put(Integer.valueOf(r8), r13);     // Catch: Throwable -> L29
            TaskQueue r14 = Http2Connection.access$getTaskRunner$p(r11).newQueue();     // Catch: Throwable -> L29
            final String r15 = r11.getConnectionName$okhttp() + '[' + r8 + "] onStream";     // Catch: Throwable -> L29
            final boolean r2 = true;
            r14.schedule(new Http2Connection$ReaderRunnable$headers$lambda2$$inlined$execute$default$1(r15, r2, r11, r13), 0);     // Catch: Throwable -> L29
            monitor-exit(r11);
            return;
        L29:
            th = move-exception;
            throw th;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [okhttp3.internal.http2.ErrorCode] */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v5, types: [java.io.Closeable, okhttp3.internal.http2.Http2Reader] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public void invoke2() {
            ErrorCode r0 = ErrorCode.INTERNAL_ERROR;
            IOException e = null;
            this.reader.readConnectionPreface(this);     // Catch: Throwable -> L12 IOException -> L14
        L5:
            if (this.reader.nextFrame(false, this) == true) goto L5;
            ErrorCode r2 = ErrorCode.NO_ERROR;     // Catch: Throwable -> L12 IOException -> L14
            ErrorCode r1 = ErrorCode.CANCEL;     // Catch: IOException -> L10 Throwable -> L20
            this.this$0.close$okhttp(r2, r1, null);
            ErrorCode r3 = r2;
        L18:
            r0 = this.reader;
            Util.closeQuietly(r0);
            return;
        L10:
            e = e;
        L16:
            ErrorCode r4 = ErrorCode.PROTOCOL_ERROR;     // Catch: Throwable -> L20
            Http2Connection r5 = this.this$0;
            r5.close$okhttp(r4, r4, e);
            r3 = r5;
            goto L18
        L20:
            th = th;
        L21:
            this.this$0.close$okhttp(r3, r0, e);
            Util.closeQuietly(this.reader);
            throw th;
        L14:
            e = e;
        L12:
            th = th;
            r3 = r0;
            goto L21
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        public void ping(boolean r10, final int r11, final int r12) {
            if (r10 == false) goto L20;
            Http2Connection r13 = this.this$0;
            monitor-enter(r13);
            if (r11 != 1) goto L8;
            Http2Connection.access$setIntervalPongsReceived$p(r13, Http2Connection.access$getIntervalPongsReceived$p(r13) + 1);     // Catch: Throwable -> L17
        L15:
            monitor-exit(r13);
            return;
        L8:
            if (r11 != 2) goto L10;
            Http2Connection.access$setDegradedPongsReceived$p(r13, Http2Connection.access$getDegradedPongsReceived$p(r13) + 1);     // Catch: Throwable -> L17
            goto L15
        L10:
            if (r11 == 3) goto L12;
        L11:
            Unit r14 = Unit.a;     // Catch: Throwable -> L17
            goto L15
        L12:
            Http2Connection.access$setAwaitPongsReceived$p(r13, Http2Connection.access$getAwaitPongsReceived$p(r13) + 1);     // Catch: Throwable -> L17
            r13.notifyAll();     // Catch: Throwable -> L17
        L17:
            th = move-exception;
            throw th;
        L20:
            TaskQueue r15 = Http2Connection.access$getWriterQueue$p(this.this$0);
            final String r3 = Intrinsics.o(this.this$0.getConnectionName$okhttp(), " ping");
            final Http2Connection r5 = this.this$0;
            final boolean r4 = true;
            r15.schedule(new Http2Connection$ReaderRunnable$ping$$inlined$execute$default$1(r3, r4, r5, r11, r12), 0);
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        public void priority(int r1, int r2, int r3, boolean r4) {
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        public void pushPromise(int r1, int r2, @NotNull List<Header> r3) {
            Intrinsics.checkNotNullParameter(r3, "requestHeaders");
            this.this$0.pushRequestLater$okhttp(r2, r3);
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        public void rstStream(int r2, @NotNull ErrorCode r3) {
            Intrinsics.checkNotNullParameter(r3, "errorCode");
            if (this.this$0.pushedStream$okhttp(r2) == false) goto L6;
            this.this$0.pushResetLater$okhttp(r2, r3);
            return;
        L6:
            Http2Stream r4 = this.this$0.removeStream$okhttp(r2);
            if (r4 == null) goto L11;
            r4.receiveRstStream(r3);
            return;
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        public void settings(final boolean r10, @NotNull final Settings r11) {
            Intrinsics.checkNotNullParameter(r11, "settings");
            TaskQueue r0 = Http2Connection.access$getWriterQueue$p(this.this$0);
            final String r4 = Intrinsics.o(this.this$0.getConnectionName$okhttp(), " applyAndAckSettings");
            final boolean r5 = true;
            r0.schedule(new Http2Connection$ReaderRunnable$settings$$inlined$execute$default$1(r4, r5, this, r10, r11), 0);
        }

        @Override // okhttp3.internal.http2.Http2Reader.Handler
        public void windowUpdate(int r3, long r4) {
            if (r3 != 0) goto L10;
            Http2Connection r5 = this.this$0;
            monitor-enter(r5);
            Http2Connection.access$setWriteBytesMaximum$p(r5, r5.getWriteBytesMaximum() + r4);     // Catch: Throwable -> L7
            r5.notifyAll();     // Catch: Throwable -> L7
            Unit r6 = Unit.a;     // Catch: Throwable -> L7
            Object r7 = r5;
        L14:
            monitor-exit(r7);
            return;
        L7:
            th = move-exception;
            throw th;
        L10:
            Http2Stream r8 = this.this$0.getStream(r3);
            if (r8 == null) goto L19;
            monitor-enter(r8);
            r8.addBytesToWriteWindow(r4);     // Catch: Throwable -> L16
            Unit r9 = Unit.a;     // Catch: Throwable -> L16
            r7 = r8;
        L16:
            th = move-exception;
            throw th;
        }
    }

    static {
        Companion = new Companion(null);
        Settings r0 = new Settings();
        r0.set(7, 65535);
        r0.set(5, 16384);
        DEFAULT_SETTINGS = r0;
    }

    public Http2Connection(@NotNull Builder r7) {
        Intrinsics.checkNotNullParameter(r7, "builder");
        boolean r0 = r7.getClient$okhttp();
        this.client = r0;
        this.listener = r7.getListener$okhttp();
        this.streams = new LinkedHashMap();
        String r1 = r7.getConnectionName$okhttp();
        this.connectionName = r1;
        if (r7.getClient$okhttp() == false) goto L5;
        int r2 = 3;
    L6:
        this.nextStreamId = r2;
        TaskRunner r3 = r7.getTaskRunner$okhttp();
        this.taskRunner = r3;
        TaskQueue r4 = r3.newQueue();
        this.writerQueue = r4;
        this.pushQueue = r3.newQueue();
        this.settingsListenerQueue = r3.newQueue();
        this.pushObserver = r7.getPushObserver$okhttp();
        Settings r5 = new Settings();
        if (r7.getClient$okhttp() == false) goto L9;
        r5.set(7, 16777216);
    L9:
        this.okHttpSettings = r5;
        Settings r6 = DEFAULT_SETTINGS;
        this.peerSettings = r6;
        this.writeBytesMaximum = r6.getInitialWindowSize();
        this.socket = r7.getSocket$okhttp();
        this.writer = new Http2Writer(r7.getSink$okhttp(), r0);
        this.readerRunnable = new ReaderRunnable(this, new Http2Reader(r7.getSource$okhttp(), r0));
        this.currentPushRequests = new LinkedHashSet();
        if (r7.getPingIntervalMillis$okhttp() == 0) goto L13;
        final long r8 = TimeUnit.MILLISECONDS.toNanos(r7.getPingIntervalMillis$okhttp());
        final String r9 = Intrinsics.o(r1, " ping");
        r4.schedule(new Http2Connection$special$$inlined$schedule$1(r9, this, r8), r8);
        return;
    L13:
        return;
    L5:
        r2 = 2;
        goto L6
    }

    public static final /* synthetic */ void access$failConnection(Http2Connection r0, IOException r1) {
        r0.failConnection(r1);
    }

    public static final /* synthetic */ long access$getAwaitPongsReceived$p(Http2Connection r2) {
        return r2.awaitPongsReceived;
    }

    public static final /* synthetic */ Set access$getCurrentPushRequests$p(Http2Connection r0) {
        return r0.currentPushRequests;
    }

    public static final /* synthetic */ Settings access$getDEFAULT_SETTINGS$cp() {
        return DEFAULT_SETTINGS;
    }

    public static final /* synthetic */ long access$getDegradedPongsReceived$p(Http2Connection r2) {
        return r2.degradedPongsReceived;
    }

    public static final /* synthetic */ long access$getIntervalPingsSent$p(Http2Connection r2) {
        return r2.intervalPingsSent;
    }

    public static final /* synthetic */ long access$getIntervalPongsReceived$p(Http2Connection r2) {
        return r2.intervalPongsReceived;
    }

    public static final /* synthetic */ PushObserver access$getPushObserver$p(Http2Connection r0) {
        return r0.pushObserver;
    }

    public static final /* synthetic */ TaskQueue access$getSettingsListenerQueue$p(Http2Connection r0) {
        return r0.settingsListenerQueue;
    }

    public static final /* synthetic */ TaskRunner access$getTaskRunner$p(Http2Connection r0) {
        return r0.taskRunner;
    }

    public static final /* synthetic */ TaskQueue access$getWriterQueue$p(Http2Connection r0) {
        return r0.writerQueue;
    }

    public static final /* synthetic */ boolean access$isShutdown$p(Http2Connection r0) {
        return r0.isShutdown;
    }

    public static final /* synthetic */ void access$setAwaitPongsReceived$p(Http2Connection r0, long r1) {
        r0.awaitPongsReceived = r1;
    }

    public static final /* synthetic */ void access$setDegradedPongsReceived$p(Http2Connection r0, long r1) {
        r0.degradedPongsReceived = r1;
    }

    public static final /* synthetic */ void access$setIntervalPingsSent$p(Http2Connection r0, long r1) {
        r0.intervalPingsSent = r1;
    }

    public static final /* synthetic */ void access$setIntervalPongsReceived$p(Http2Connection r0, long r1) {
        r0.intervalPongsReceived = r1;
    }

    public static final /* synthetic */ void access$setShutdown$p(Http2Connection r0, boolean r1) {
        r0.isShutdown = r1;
    }

    public static final /* synthetic */ void access$setWriteBytesMaximum$p(Http2Connection r0, long r1) {
        r0.writeBytesMaximum = r1;
    }

    private final void failConnection(IOException r2) {
        ErrorCode r0 = ErrorCode.PROTOCOL_ERROR;
        close$okhttp(r0, r0, r2);
    }

    private final Http2Stream newStream(int r11, List<Header> r12, boolean r13) throws IOException {
        boolean r6 = !r13;
        Http2Writer r7 = this.writer;
        monitor-enter(r7);
        monitor-enter(this);     // Catch: Throwable -> L40
    L37:
        th = move-exception;
        throw th;     // Catch: Throwable -> L40
    L6:
        if (getNextStreamId$okhttp() <= 1073741823) goto L9;
        shutdown(ErrorCode.REFUSED_STREAM);     // Catch: Throwable -> L37
    L9:
        if (this.isShutdown == true) goto L36;
        int r8 = getNextStreamId$okhttp();     // Catch: Throwable -> L37
        setNextStreamId$okhttp(getNextStreamId$okhttp() + 2);     // Catch: Throwable -> L37
        Http2Stream r9 = new Http2Stream(r8, this, r6, false, null);     // Catch: Throwable -> L37
        if (r13 == true) goto L13;
    L18:
        boolean r14 = true;
    L20:
        if (r9.isOpen() == false) goto L22;
        getStreams$okhttp().put(Integer.valueOf(r8), r9);     // Catch: Throwable -> L37
    L22:
        Unit r1 = Unit.a;     // Catch: Throwable -> L37
        monitor-exit(this);     // Catch: Throwable -> L40
        if (r11 != 0) goto L27;
        getWriter().headers(r6, r8, r12);     // Catch: Throwable -> L40
    L29:
        monitor-exit(r7);
        if (r14 == false) goto L32;
        this.writer.flush();
    L32:
        return r9;
    L27:
        if ((true ^ getClient$okhttp()) == false) goto L34;
        getWriter().pushPromise(r11, r8, r12);     // Catch: Throwable -> L40
        goto L29
    L34:
        throw new IllegalArgumentException("client streams shouldn't have associated stream IDs".toString());     // Catch: Throwable -> L40
    L13:
        if (getWriteBytesTotal() >= getWriteBytesMaximum()) goto L18;
        if (r9.getWriteBytesTotal() >= r9.getWriteBytesMaximum()) goto L18;
        r14 = false;
        goto L20
    L36:
        throw new ConnectionShutdownException();     // Catch: Throwable -> L37
    L40:
        th = move-exception;
        throw th;
    }

    public static /* synthetic */ void start$default(Http2Connection r0, boolean r1, TaskRunner r2, int r3, Object r4) throws IOException {
        if ((r3 & 1) == 0) goto L6;
        r1 = true;
    L6:
        if ((r3 & 2) == 0) goto L8;
        r2 = TaskRunner.INSTANCE;
    L8:
        r0.start(r1, r2);
    }

    public final synchronized void awaitPong() throws InterruptedException {
        monitor-enter(this);
    L12:
    L9:
        th = move-exception;
        throw th;
    L4:
        if (this.awaitPongsReceived >= this.awaitPingsSent) goto L7;
        wait();     // Catch: Throwable -> L9
        goto L12
    L7:
        monitor-exit(this);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        close$okhttp(ErrorCode.NO_ERROR, ErrorCode.CANCEL, null);
    }

    public final void close$okhttp(@NotNull ErrorCode r4, @NotNull ErrorCode r5, @Nullable IOException r6) {
        Intrinsics.checkNotNullParameter(r4, "connectionCode");
        Intrinsics.checkNotNullParameter(r5, "streamCode");
        if (Util.assertionsEnabled == true) goto L5;
    L44:
        shutdown(r4);     // Catch: IOException -> L36
    L10:
        Object[] r7 = null;
        monitor-enter(this);
        int r1 = 0;
        if ((!getStreams$okhttp().isEmpty()) == false) goto L19;
        r7 = getStreams$okhttp().values().toArray(new Http2Stream[0]);     // Catch: Throwable -> L33
        if (r7 == null) goto L18;
        getStreams$okhttp().clear();     // Catch: Throwable -> L33
        goto L19
    L18:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");     // Catch: Throwable -> L33
    L19:
        Unit r0 = Unit.a;     // Catch: Throwable -> L33
        monitor-exit(this);
        Http2Stream[] r8 = (Http2Stream[]) r7;
        if (r8 == null) goto L40;
        int r2 = r8.length;
    L25:
        if (r1 >= r2) goto L40;
        r8[r1].close(r5, r6);     // Catch: IOException -> L37
    L28:
        r1 = r1 + 1;
    L40:
        getWriter().close();     // Catch: IOException -> L38
    L42:
        getSocket$okhttp().close();     // Catch: IOException -> L39
    L31:
        this.writerQueue.shutdown();
        this.pushQueue.shutdown();
        this.settingsListenerQueue.shutdown();
        return;
    L33:
        th = move-exception;
        throw th;
    L5:
        if (Thread.holdsLock(this) == false) goto L44;
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + this);
    }

    public final void flush() throws IOException {
        this.writer.flush();
    }

    public final boolean getClient$okhttp() {
        return this.client;
    }

    @NotNull
    public final String getConnectionName$okhttp() {
        return this.connectionName;
    }

    public final int getLastGoodStreamId$okhttp() {
        return this.lastGoodStreamId;
    }

    @NotNull
    public final Listener getListener$okhttp() {
        return this.listener;
    }

    public final int getNextStreamId$okhttp() {
        return this.nextStreamId;
    }

    @NotNull
    public final Settings getOkHttpSettings() {
        return this.okHttpSettings;
    }

    @NotNull
    public final Settings getPeerSettings() {
        return this.peerSettings;
    }

    public final long getReadBytesAcknowledged() {
        return this.readBytesAcknowledged;
    }

    public final long getReadBytesTotal() {
        return this.readBytesTotal;
    }

    @NotNull
    public final ReaderRunnable getReaderRunnable() {
        return this.readerRunnable;
    }

    @NotNull
    public final Socket getSocket$okhttp() {
        return this.socket;
    }

    @Nullable
    public final synchronized Http2Stream getStream(int r2) {
        monitor-enter(this);
        Http2Stream r3 = this.streams.get(Integer.valueOf(r2));     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    @NotNull
    public final Map<Integer, Http2Stream> getStreams$okhttp() {
        return this.streams;
    }

    public final long getWriteBytesMaximum() {
        return this.writeBytesMaximum;
    }

    public final long getWriteBytesTotal() {
        return this.writeBytesTotal;
    }

    @NotNull
    public final Http2Writer getWriter() {
        return this.writer;
    }

    public final synchronized boolean isHealthy(long r7) {
        monitor-enter(this);
    L18:
        th = move-exception;
        throw th;
    L5:
        if (this.isShutdown == false) goto L9;
        monitor-exit(this);
        return false;
    L9:
        if (this.degradedPongsReceived >= this.degradedPingsSent) goto L16;
        if (r7 < this.degradedPongDeadlineNs) goto L16;
        monitor-exit(this);
        return false;
    L16:
        monitor-exit(this);
        return true;
    }

    @NotNull
    public final Http2Stream newStream(@NotNull List<Header> r2, boolean r3) throws IOException {
        Intrinsics.checkNotNullParameter(r2, "requestHeaders");
        return newStream(0, r2, r3);
    }

    public final synchronized int openStreamCount() {
        monitor-enter(this);
        int r0 = this.streams.size();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final void pushDataLater$okhttp(final int r10, @NotNull BufferedSource r11, final int r12, final boolean r13) throws IOException {
        Intrinsics.checkNotNullParameter(r11, "source");
        final Buffer r6 = new Buffer();
        long r0 = r12;
        r11.require(r0);
        r11.read(r6, r0);
        TaskQueue r14 = this.pushQueue;
        final String r2 = this.connectionName + '[' + r10 + "] onData";
        final boolean r3 = true;
        r14.schedule(new Http2Connection$pushDataLater$$inlined$execute$default$1(r2, r3, this, r10, r6, r12, r13), 0);
    }

    public final void pushHeadersLater$okhttp(final int r11, @NotNull final List<Header> r12, final boolean r13) {
        Intrinsics.checkNotNullParameter(r12, "requestHeaders");
        TaskQueue r0 = this.pushQueue;
        final String r4 = this.connectionName + '[' + r11 + "] onHeaders";
        final boolean r5 = true;
        r0.schedule(new Http2Connection$pushHeadersLater$$inlined$execute$default$1(r4, r5, this, r11, r12, r13), 0);
    }

    public final void pushRequestLater$okhttp(final int r11, @NotNull final List<Header> r12) {
        Intrinsics.checkNotNullParameter(r12, "requestHeaders");
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (this.currentPushRequests.contains(Integer.valueOf(r11)) == false) goto L9;
        writeSynResetLater$okhttp(r11, ErrorCode.PROTOCOL_ERROR);     // Catch: Throwable -> L13
        monitor-exit(this);
        return;
    L9:
        this.currentPushRequests.add(Integer.valueOf(r11));     // Catch: Throwable -> L13
        monitor-exit(this);
        TaskQueue r0 = this.pushQueue;
        final String r4 = this.connectionName + '[' + r11 + "] onRequest";
        final boolean r5 = true;
        r0.schedule(new Http2Connection$pushRequestLater$$inlined$execute$default$1(r4, r5, this, r11, r12), 0);
    }

    public final void pushResetLater$okhttp(final int r10, @NotNull final ErrorCode r11) {
        Intrinsics.checkNotNullParameter(r11, "errorCode");
        TaskQueue r0 = this.pushQueue;
        final String r4 = this.connectionName + '[' + r10 + "] onReset";
        final boolean r5 = true;
        r0.schedule(new Http2Connection$pushResetLater$$inlined$execute$default$1(r4, r5, this, r10, r11), 0);
    }

    @NotNull
    public final Http2Stream pushStream(int r2, @NotNull List<Header> r3, boolean r4) throws IOException {
        Intrinsics.checkNotNullParameter(r3, "requestHeaders");
        if ((!this.client) == false) goto L7;
        return newStream(r2, r3, r4);
    L7:
        throw new IllegalStateException("Client cannot push requests.".toString());
    }

    public final boolean pushedStream$okhttp(int r2) {
        if (r2 != 0) goto L5;
    L7:
        return false;
    L5:
        if ((r2 & 1) != 0) goto L7;
        return true;
    }

    @Nullable
    public final synchronized Http2Stream removeStream$okhttp(int r2) {
        monitor-enter(this);
        Http2Stream r3 = this.streams.remove(Integer.valueOf(r2));     // Catch: Throwable -> L6
        notifyAll();     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public final void sendDegradedPingLater$okhttp() {
        monitor-enter(this);
        long r0 = this.degradedPongsReceived;     // Catch: Throwable -> L13
        long r2 = this.degradedPingsSent;     // Catch: Throwable -> L13
        if (r0 >= r2) goto L9;
        monitor-exit(this);
        return;
    L9:
        this.degradedPingsSent = r2 + 1;     // Catch: Throwable -> L13
        this.degradedPongDeadlineNs = System.nanoTime() + ((long) 1000000000);     // Catch: Throwable -> L13
        Unit r1 = Unit.a;     // Catch: Throwable -> L13
        monitor-exit(this);
        TaskQueue r3 = this.writerQueue;
        final String r4 = Intrinsics.o(this.connectionName, " ping");
        final boolean r5 = true;
        r3.schedule(new Http2Connection$sendDegradedPingLater$$inlined$execute$default$1(r4, r5, this), 0);
        return;
    L13:
        th = move-exception;
        throw th;
    }

    public final void setLastGoodStreamId$okhttp(int r1) {
        this.lastGoodStreamId = r1;
    }

    public final void setNextStreamId$okhttp(int r1) {
        this.nextStreamId = r1;
    }

    public final void setPeerSettings(@NotNull Settings r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.peerSettings = r2;
    }

    public final void setSettings(@NotNull Settings r3) throws IOException {
        Intrinsics.checkNotNullParameter(r3, "settings");
        Http2Writer r0 = this.writer;
        monitor-enter(r0);
        monitor-enter(this);     // Catch: Throwable -> L17
    L14:
        th = move-exception;
        throw th;     // Catch: Throwable -> L17
    L6:
        if (this.isShutdown == true) goto L13;
        getOkHttpSettings().merge(r3);     // Catch: Throwable -> L14
        Unit r1 = Unit.a;     // Catch: Throwable -> L14
        monitor-exit(this);     // Catch: Throwable -> L17
        getWriter().settings(r3);     // Catch: Throwable -> L17
        monitor-exit(r0);
        return;
    L13:
        throw new ConnectionShutdownException();     // Catch: Throwable -> L14
    L17:
        th = move-exception;
        throw th;
    }

    public final void shutdown(@NotNull ErrorCode r5) throws IOException {
        Intrinsics.checkNotNullParameter(r5, HiAnalyticsConstant.HaKey.BI_KEY_RESULT);
        Http2Writer r0 = this.writer;
        monitor-enter(r0);
        Ref$IntRef r1 = new Ref$IntRef();     // Catch: Throwable -> L20
        monitor-enter(this);     // Catch: Throwable -> L20
    L17:
        th = move-exception;
        throw th;     // Catch: Throwable -> L20
    L7:
        if (this.isShutdown == false) goto L12;
        monitor-exit(this);     // Catch: Throwable -> L20
        monitor-exit(r0);
        return;
    L12:
        this.isShutdown = true;     // Catch: Throwable -> L17
        r1.element = getLastGoodStreamId$okhttp();     // Catch: Throwable -> L17
        Unit r2 = Unit.a;     // Catch: Throwable -> L17
        monitor-exit(this);     // Catch: Throwable -> L20
        getWriter().goAway(r1.element, r5, Util.EMPTY_BYTE_ARRAY);     // Catch: Throwable -> L20
        monitor-exit(r0);
        return;
    L20:
        th = move-exception;
        throw th;
    }

    @JvmOverloads
    public final void start() throws IOException {
        start$default(this, false, null, 3, null);
    }

    @JvmOverloads
    public final void start(boolean r3) throws IOException {
        start$default(this, r3, null, 2, null);
    }

    @JvmOverloads
    public final void start(boolean r6, @NotNull TaskRunner r7) throws IOException {
        Intrinsics.checkNotNullParameter(r7, "taskRunner");
        if (r6 == false) goto L7;
        this.writer.connectionPreface();
        this.writer.settings(this.okHttpSettings);
        int r8 = this.okHttpSettings.getInitialWindowSize();
        if (r8 == 65535) goto L7;
        this.writer.windowUpdate(0, r8 - 65535);
    L7:
        r7.newQueue().schedule(new TaskQueue.AnonymousClass1(this.connectionName, true, this.readerRunnable), 0);
    }

    public final synchronized void updateConnectionFlowControl$okhttp(long r4) {
        monitor-enter(this);
        long r0 = this.readBytesTotal + r4;     // Catch: Throwable -> L8
        this.readBytesTotal = r0;     // Catch: Throwable -> L8
        long r1 = r0 - this.readBytesAcknowledged;     // Catch: Throwable -> L8
        if (r1 < (this.okHttpSettings.getInitialWindowSize() / 2)) goto L6;
        writeWindowUpdateLater$okhttp(0, r1);     // Catch: Throwable -> L8
        this.readBytesAcknowledged += r1;     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public final void writeData(int r9, boolean r10, @Nullable Buffer r11, long r12) throws IOException {
        if (r12 != 0) goto L7;
        this.writer.data(r10, r9, r11, 0);
        return;
    L7:
        if (r12 <= 0) goto L31;
        monitor-enter(this);
    L32:
    L27:
        Thread.currentThread().interrupt();     // Catch: Throwable -> L25
        throw new InterruptedIOException();     // Catch: Throwable -> L25
    L25:
        th = move-exception;
        throw th;
    L10:
        if (getWriteBytesTotal() < getWriteBytesMaximum()) goto L16;
        if (getStreams$okhttp().containsKey(Integer.valueOf(r9)) == false) goto L15;
        wait();     // Catch: Throwable -> L25 InterruptedException -> L27
        goto L32
    L15:
        throw new IOException("stream closed");     // Catch: Throwable -> L25 InterruptedException -> L27
    L16:
        int r3 = Math.min((int) Math.min(r12, getWriteBytesMaximum() - getWriteBytesTotal()), getWriter().maxDataLength());     // Catch: Throwable -> L25
        long r6 = r3;
        this.writeBytesTotal = getWriteBytesTotal() + r6;     // Catch: Throwable -> L25
        Unit r4 = Unit.a;     // Catch: Throwable -> L25
        monitor-exit(this);
        r12 = r12 - r6;
        Http2Writer r5 = this.writer;
        if (r10 == true) goto L21;
    L23:
        boolean r7 = false;
    L24:
        r5.data(r7, r9, r11, r3);
        goto L7
    L21:
        if (r12 != 0) goto L23;
        r7 = true;
        goto L24
    }

    public final void writeHeaders$okhttp(int r2, boolean r3, @NotNull List<Header> r4) throws IOException {
        Intrinsics.checkNotNullParameter(r4, "alternating");
        this.writer.headers(r3, r2, r4);
    }

    public final void writePing() throws InterruptedException {
        monitor-enter(this);
        this.awaitPingsSent++;     // Catch: Throwable -> L7
        monitor-exit(this);
        writePing(false, 3, 1330343787);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final void writePing(boolean r2, int r3, int r4) {
        this.writer.ping(r2, r3, r4);     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        failConnection(e);
    }

    public final void writePingAndAwaitPong() throws InterruptedException {
        writePing();
        awaitPong();
    }

    public final void writeSynReset$okhttp(int r2, @NotNull ErrorCode r3) throws IOException {
        Intrinsics.checkNotNullParameter(r3, HiAnalyticsConstant.HaKey.BI_KEY_RESULT);
        this.writer.rstStream(r2, r3);
    }

    public final void writeSynResetLater$okhttp(final int r10, @NotNull final ErrorCode r11) {
        Intrinsics.checkNotNullParameter(r11, "errorCode");
        TaskQueue r0 = this.writerQueue;
        final String r4 = this.connectionName + '[' + r10 + "] writeSynReset";
        final boolean r5 = true;
        r0.schedule(new Http2Connection$writeSynResetLater$$inlined$execute$default$1(r4, r5, this, r10, r11), 0);
    }

    public final void writeWindowUpdateLater$okhttp(final int r11, final long r12) {
        TaskQueue r0 = this.writerQueue;
        final String r4 = this.connectionName + '[' + r11 + "] windowUpdate";
        final boolean r5 = true;
        r0.schedule(new Http2Connection$writeWindowUpdateLater$$inlined$execute$default$1(r4, r5, this, r11, r12), 0);
    }
}
