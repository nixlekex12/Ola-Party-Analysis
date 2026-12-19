package com.vungle.ads.internal.network;

import com.vungle.ads.internal.util.o;
import java.io.IOException;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import okio.Okio;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class c<T> implements com.vungle.ads.internal.network.a<T> {

    @NotNull
    public static final a Companion = null;
    private volatile boolean canceled;

    @NotNull
    private final Call rawCall;

    @NotNull
    private final com.vungle.ads.internal.network.converters.a<ResponseBody, T> responseConverter;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ void access$throwIfFatal(a r0, Throwable r1) {
            r0.throwIfFatal(r1);
        }

        private final void throwIfFatal(Throwable r2) {
            if ((r2 instanceof VirtualMachineError) == false) goto L5;
            throw r2;
        L5:
            if ((r2 instanceof ThreadDeath) == false) goto L7;
            throw r2;
        L7:
            if ((r2 instanceof LinkageError) == true) goto L9;
            return;
        L9:
            throw r2;
        }
    }

    @Metadata
    public static final class b extends ResponseBody {

        @NotNull
        private final ResponseBody delegate;

        @NotNull
        private final BufferedSource delegateSource;

        @Nullable
        private IOException thrownException;

        @Metadata
        public static final class a extends ForwardingSource {
            final /* synthetic */ b this$0;

            a(b r1, BufferedSource r2) {
                this.this$0 = r1;
                super(r2);
            }

            @Override // okio.ForwardingSource, okio.Source
            public long read(@NotNull Buffer r2, long r3) throws IOException {
                Intrinsics.checkNotNullParameter(r2, "sink");
                return super.read(r2, r3);
            L5:
                e = move-exception;
                this.this$0.setThrownException(e);
                throw e;
            }
        }

        public b(@NotNull ResponseBody r2) {
            Intrinsics.checkNotNullParameter(r2, "delegate");
            this.delegate = r2;
            this.delegateSource = Okio.buffer(new a(this, r2.source()));
        }

        @Override // okhttp3.ResponseBody, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.delegate.close();
        }

        @Override // okhttp3.ResponseBody
        public long contentLength() {
            return this.delegate.contentLength();
        }

        @Override // okhttp3.ResponseBody
        @Nullable
        public MediaType contentType() {
            return this.delegate.contentType();
        }

        @Nullable
        public final IOException getThrownException() {
            return this.thrownException;
        }

        public final void setThrownException(@Nullable IOException r1) {
            this.thrownException = r1;
        }

        @Override // okhttp3.ResponseBody
        @NotNull
        public BufferedSource source() {
            return this.delegateSource;
        }

        public final void throwIfCaught() throws IOException {
            IOException r0 = this.thrownException;
            if (r0 != null) goto L5;
            return;
        L5:
            throw r0;
        }
    }

    /* JADX INFO: renamed from: com.vungle.ads.internal.network.c$c, reason: collision with other inner class name */
    @Metadata
    public static final class C0695c extends ResponseBody {
        private final long contentLength;

        @Nullable
        private final MediaType contentType;

        public C0695c(@Nullable MediaType r1, long r2) {
            this.contentType = r1;
            this.contentLength = r2;
        }

        @Override // okhttp3.ResponseBody
        public long contentLength() {
            return this.contentLength;
        }

        @Override // okhttp3.ResponseBody
        @Nullable
        public MediaType contentType() {
            return this.contentType;
        }

        @Override // okhttp3.ResponseBody
        @NotNull
        public BufferedSource source() {
            throw new IllegalStateException("Cannot read raw response body of a converted body.");
        }
    }

    @Metadata
    public static final class d implements Callback {
        final /* synthetic */ com.vungle.ads.internal.network.b<T> $callback;
        final /* synthetic */ c<T> this$0;

        d(c<T> r1, com.vungle.ads.internal.network.b<T> r2) {
            this.this$0 = r1;
            this.$callback = r2;
        }

        private final void callFailure(Throwable r4) {
            this.$callback.onFailure(this.this$0, r4);     // Catch: Throwable -> L4
            return;
        L4:
            th = move-exception;
            a.access$throwIfFatal(c.Companion, th);
            o.Companion.e("OkHttpCall", "Cannot pass failure to callback", th);
        }

        @Override // okhttp3.Callback
        public void onFailure(@NotNull Call r2, @NotNull IOException r3) {
            Intrinsics.checkNotNullParameter(r2, "call");
            Intrinsics.checkNotNullParameter(r3, "e");
            callFailure(r3);
        }

        @Override // okhttp3.Callback
        public void onResponse(@NotNull Call r3, @NotNull Response r4) {
            Intrinsics.checkNotNullParameter(r3, "call");
            Intrinsics.checkNotNullParameter(r4, "response");
            com.vungle.ads.internal.network.d<T> r5 = this.this$0.parseResponse(r4);     // Catch: Throwable -> L9
            this.$callback.onResponse(this.this$0, r5);     // Catch: Throwable -> L6
            return;
        L6:
            th = move-exception;
            a.access$throwIfFatal(c.Companion, th);
            o.Companion.e("OkHttpCall", "Cannot pass response to callback", th);
            return;
        L9:
            th = move-exception;
            a.access$throwIfFatal(c.Companion, th);
            callFailure(th);
        }
    }

    static {
        Companion = new a(null);
    }

    public c(@NotNull Call r2, @NotNull com.vungle.ads.internal.network.converters.a<ResponseBody, T> r3) {
        Intrinsics.checkNotNullParameter(r2, "rawCall");
        Intrinsics.checkNotNullParameter(r3, "responseConverter");
        this.rawCall = r2;
        this.responseConverter = r3;
    }

    private final ResponseBody buffer(ResponseBody r6) throws IOException {
        Buffer r0 = new Buffer();
        r6.source().readAll(r0);
        return ResponseBody.Companion.create(r0, r6.contentType(), r6.contentLength());
    }

    @Override // com.vungle.ads.internal.network.a
    public void cancel() {
        this.canceled = true;
        monitor-enter(this);
        Call r0 = this.rawCall;     // Catch: Throwable -> L8
        Unit r1 = Unit.a;     // Catch: Throwable -> L8
        monitor-exit(this);
        r0.cancel();
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.vungle.ads.internal.network.a
    public void enqueue(@NotNull com.vungle.ads.internal.network.b<T> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        Objects.requireNonNull(r3, "callback == null");
        monitor-enter(this);
        Call r0 = this.rawCall;     // Catch: Throwable -> L11
        Unit r1 = Unit.a;     // Catch: Throwable -> L11
        monitor-exit(this);
        if (this.canceled == false) goto L9;
        r0.cancel();
    L9:
        r0.enqueue(new d(this, r3));
        return;
    L11:
        th = move-exception;
        throw th;
    }

    @Override // com.vungle.ads.internal.network.a
    @Nullable
    public com.vungle.ads.internal.network.d<T> execute() throws IOException {
        monitor-enter(this);
        Call r0 = this.rawCall;     // Catch: Throwable -> L10
        Unit r1 = Unit.a;     // Catch: Throwable -> L10
        monitor-exit(this);
        if (this.canceled == false) goto L9;
        r0.cancel();
    L9:
        return parseResponse(r0.execute());
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.vungle.ads.internal.network.a
    public boolean isCanceled() {
        if (this.canceled == false) goto L6;
        return true;
    L6:
        monitor-enter(this);
        boolean r0 = this.rawCall.isCanceled();     // Catch: Throwable -> L10
        monitor-exit(this);
        return r0;
    L10:
        th = move-exception;
        throw th;
    }

    @Nullable
    public final com.vungle.ads.internal.network.d<T> parseResponse(@NotNull Response r7) throws IOException {
        Intrinsics.checkNotNullParameter(r7, "rawResp");
        ResponseBody r0 = r7.body();
        if (r0 != null) goto L5;
        return null;
    L5:
        Response r8 = r7.newBuilder().body(new C0695c(r0.contentType(), r0.contentLength())).build();
        int r2 = r8.code();
        if (r2 >= 200) goto L8;
    L32:
        ResponseBody r3 = buffer(r0);     // Catch: Throwable -> L25
        com.vungle.ads.internal.network.d<T> r9 = com.vungle.ads.internal.network.d.Companion.error(r3, r8);     // Catch: Throwable -> L25
        kotlin.io.b.a(r0, null);
        return r9;
    L25:
        th = move-exception;
        throw th;     // Catch: Throwable -> L27
    L27:
        th = move-exception;
        kotlin.io.b.a(r0, th);
        throw th;
    L8:
        if (r2 >= 300) goto L32;
        if (r2 != 204) goto L13;
    L20:
        r0.close();
        return com.vungle.ads.internal.network.d.Companion.success(null, r8);
    L13:
        if (r2 == 205) goto L20;
        b r1 = new b(r0);
        T r4 = this.responseConverter.convert(r1);     // Catch: RuntimeException -> L17
        return com.vungle.ads.internal.network.d.Companion.success(r4, r8);
    L17:
        e = move-exception;
        r1.throwIfCaught();
        throw e;
    }
}
