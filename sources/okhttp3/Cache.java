package okhttp3;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.TreeSet;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.collections.s0;
import kotlin.io.b;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import kotlin.text.h;
import okhttp3.internal.Util;
import okhttp3.internal.cache.CacheRequest;
import okhttp3.internal.cache.CacheStrategy;
import okhttp3.internal.cache.DiskLruCache;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.http.HttpMethod;
import okhttp3.internal.http.StatusLine;
import okhttp3.internal.io.FileSystem;
import okhttp3.internal.platform.Platform;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;
import okio.Sink;
import okio.Source;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class Cache implements Closeable, Flushable {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private final DiskLruCache cache;
    private int hitCount;
    private int networkCount;
    private int requestCount;
    private int writeAbortCount;
    private int writeSuccessCount;

    @Metadata
    private static final class CacheResponseBody extends ResponseBody {

        @NotNull
        private final BufferedSource bodySource;

        @Nullable
        private final String contentLength;

        @Nullable
        private final String contentType;

        @NotNull
        private final DiskLruCache.Snapshot snapshot;

        public CacheResponseBody(@NotNull DiskLruCache.Snapshot r2, @Nullable String r3, @Nullable String r4) {
            Intrinsics.checkNotNullParameter(r2, "snapshot");
            this.snapshot = r2;
            this.contentType = r3;
            this.contentLength = r4;
            final Source r5 = r2.getSource(1);
            this.bodySource = Okio.buffer(new AnonymousClass1(r5, this));
        }

        @Override // okhttp3.ResponseBody
        public long contentLength() {
            String r0 = this.contentLength;
            if (r0 != null) goto L6;
            return -1;
        L6:
            return Util.toLongOrDefault(r0, -1);
        }

        @Override // okhttp3.ResponseBody
        @Nullable
        public MediaType contentType() {
            String r0 = this.contentType;
            if (r0 != null) goto L6;
            return null;
        L6:
            return MediaType.Companion.parse(r0);
        }

        @NotNull
        public final DiskLruCache.Snapshot getSnapshot() {
            return this.snapshot;
        }

        @Override // okhttp3.ResponseBody
        @NotNull
        public BufferedSource source() {
            return this.bodySource;
        }
    }

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        private final Set<String> varyFields(Headers r15) {
            int r0 = r15.size();
            TreeSet r2 = null;
            int r3 = 0;
        L3:
            if (r3 >= r0) goto L14;
            int r4 = r3 + 1;
            if (h.z("Vary", r15.name(r3), true) == false) goto L6;
            String r8 = r15.value(r3);
            if (r2 != null) goto L10;
            r2 = new TreeSet(h.B(d0.a));
        L10:
            Iterator r5 = h.I0(r8, new char[]{','}, false, 0, 6, null).iterator();
        L12:
            if (r5.hasNext() == false) goto L6;
            r2.add(h.f1((String) r5.next()).toString());
        L6:
            r3 = r4;
            goto L3
        L14:
            if (r2 == null) goto L16;
            return r2;
        L16:
            return s0.d();
        }

        private final Headers varyHeaders(Headers r7, Headers r8) {
            Set<String> r9 = varyFields(r8);
            if (r9.isEmpty() == true) goto L5;
            Headers.Builder r0 = new Headers.Builder();
            int r1 = 0;
            int r2 = r7.size();
        L7:
            if (r1 >= r2) goto L13;
            int r3 = r1 + 1;
            String r4 = r7.name(r1);
            if (r9.contains(r4) == false) goto L11;
            r0.add(r4, r7.value(r1));
        L11:
            r1 = r3;
            goto L7
        L13:
            return r0.build();
        L5:
            return Util.EMPTY_HEADERS;
        }

        public final boolean hasVaryAll(@NotNull Response r2) {
            Intrinsics.checkNotNullParameter(r2, "<this>");
            return varyFields(r2.headers()).contains("*");
        }

        @JvmStatic
        @NotNull
        public final String key(@NotNull HttpUrl r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
            return ByteString.Companion.encodeUtf8(r2.toString()).md5().hex();
        }

        public final int readInt$okhttp(@NotNull BufferedSource r6) throws IOException {
            Intrinsics.checkNotNullParameter(r6, "source");
            long r0 = r6.readDecimalLong();     // Catch: NumberFormatException -> L16
            String r7 = r6.readUtf8LineStrict();     // Catch: NumberFormatException -> L16
            if (r0 < 0) goto L15;
            if (r0 > 2147483647L) goto L15;
            if (r7.length() <= 0) goto L10;
            boolean r2 = true;
        L11:
            if (r2 == true) goto L15;
            return (int) r0;
        L10:
            r2 = false;
        L15:
            throw new IOException("expected an int but was \"" + r0 + r7 + '\"');     // Catch: NumberFormatException -> L16
        L16:
            e = move-exception;
            throw new IOException(e.getMessage());
        }

        @NotNull
        public final Headers varyHeaders(@NotNull Response r2) {
            Intrinsics.checkNotNullParameter(r2, "<this>");
            Response r0 = r2.networkResponse();
            Intrinsics.e(r0);
            return varyHeaders(r0.request().headers(), r2.headers());
        }

        public final boolean varyMatches(@NotNull Response r4, @NotNull Headers r5, @NotNull Request r6) {
            Intrinsics.checkNotNullParameter(r4, "cachedResponse");
            Intrinsics.checkNotNullParameter(r5, "cachedRequest");
            Intrinsics.checkNotNullParameter(r6, "newRequest");
            Set<String> r7 = varyFields(r4.headers());
            if ((r7 instanceof Collection) == true) goto L5;
        L7:
            Iterator<T> r8 = r7.iterator();
        L9:
            if (r8.hasNext() == false) goto L18;
            String r0 = (String) r8.next();
            if ((!Intrinsics.c(r5.values(r0), r6.headers(r0))) == false) goto L9;
            return false;
        L18:
            return true;
        L5:
            if (r7.isEmpty() == false) goto L7;
            return true;
        }
    }

    @Metadata
    private static final class Entry {

        @NotNull
        public static final Companion Companion = null;

        @NotNull
        private static final String RECEIVED_MILLIS = null;

        @NotNull
        private static final String SENT_MILLIS = null;
        private final int code;

        @Nullable
        private final Handshake handshake;

        @NotNull
        private final String message;

        @NotNull
        private final Protocol protocol;
        private final long receivedResponseMillis;

        @NotNull
        private final String requestMethod;

        @NotNull
        private final Headers responseHeaders;
        private final long sentRequestMillis;

        @NotNull
        private final HttpUrl url;

        @NotNull
        private final Headers varyHeaders;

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
            Platform.Companion r0 = Platform.Companion;
            SENT_MILLIS = Intrinsics.o(r0.get().getPrefix(), "-Sent-Millis");
            RECEIVED_MILLIS = Intrinsics.o(r0.get().getPrefix(), "-Received-Millis");
        }

        public Entry(@NotNull Response r3) {
            Intrinsics.checkNotNullParameter(r3, "response");
            this.url = r3.request().url();
            this.varyHeaders = Cache.Companion.varyHeaders(r3);
            this.requestMethod = r3.request().method();
            this.protocol = r3.protocol();
            this.code = r3.code();
            this.message = r3.message();
            this.responseHeaders = r3.headers();
            this.handshake = r3.handshake();
            this.sentRequestMillis = r3.sentRequestAtMillis();
            this.receivedResponseMillis = r3.receivedResponseAtMillis();
        }

        public Entry(@NotNull Source r10) throws IOException {
            Intrinsics.checkNotNullParameter(r10, "rawSource");
            BufferedSource r0 = Okio.buffer(r10);     // Catch: Throwable -> L38
            String r1 = r0.readUtf8LineStrict();     // Catch: Throwable -> L38
            HttpUrl r2 = HttpUrl.Companion.parse(r1);     // Catch: Throwable -> L38
            if (r2 == null) goto L36;
            this.url = r2;     // Catch: Throwable -> L38
            this.requestMethod = r0.readUtf8LineStrict();     // Catch: Throwable -> L38
            Headers.Builder r3 = new Headers.Builder();     // Catch: Throwable -> L38
            int r4 = Cache.Companion.readInt$okhttp(r0);     // Catch: Throwable -> L38
            boolean r5 = false;
            int r6 = 0;
        L6:
            if (r6 >= r4) goto L8;
            r6 = r6 + 1;     // Catch: Throwable -> L38
            r3.addLenient$okhttp(r0.readUtf8LineStrict());     // Catch: Throwable -> L38
            goto L6
        L8:
            this.varyHeaders = r3.build();     // Catch: Throwable -> L38
            StatusLine r7 = StatusLine.Companion.parse(r0.readUtf8LineStrict());     // Catch: Throwable -> L38
            this.protocol = r7.protocol;     // Catch: Throwable -> L38
            this.code = r7.code;     // Catch: Throwable -> L38
            this.message = r7.message;     // Catch: Throwable -> L38
            Headers.Builder r8 = new Headers.Builder();     // Catch: Throwable -> L38
            int r9 = Cache.Companion.readInt$okhttp(r0);     // Catch: Throwable -> L38
            int r11 = 0;
        L9:
            if (r11 >= r9) goto L11;
            r11 = r11 + 1;     // Catch: Throwable -> L38
            r8.addLenient$okhttp(r0.readUtf8LineStrict());     // Catch: Throwable -> L38
            goto L9
        L11:
            String r12 = SENT_MILLIS;     // Catch: Throwable -> L38
            String r13 = r8.get(r12);     // Catch: Throwable -> L38
            String r14 = RECEIVED_MILLIS;     // Catch: Throwable -> L38
            String r15 = r8.get(r14);     // Catch: Throwable -> L38
            r8.removeAll(r12);     // Catch: Throwable -> L38
            r8.removeAll(r14);     // Catch: Throwable -> L38
            long r16 = 0;
            if (r13 != null) goto L14;
            long r17 = 0;
        L15:
            this.sentRequestMillis = r17;     // Catch: Throwable -> L38
            if (r15 == null) goto L19;
            r16 = Long.parseLong(r15);     // Catch: Throwable -> L38
        L19:
            this.receivedResponseMillis = r16;     // Catch: Throwable -> L38
            this.responseHeaders = r8.build();     // Catch: Throwable -> L38
            if (isHttps() == false) goto L32;
            String r18 = r0.readUtf8LineStrict();     // Catch: Throwable -> L38
            if (r18.length() <= 0) goto L24;
            r5 = true;
        L24:
            if (r5 == true) goto L31;
            CipherSuite r19 = CipherSuite.Companion.forJavaName(r0.readUtf8LineStrict());     // Catch: Throwable -> L38
            List<Certificate> r20 = readCertificateList(r0);     // Catch: Throwable -> L38
            List<Certificate> r21 = readCertificateList(r0);     // Catch: Throwable -> L38
            if (r0.exhausted() == true) goto L28;
            TlsVersion r22 = TlsVersion.Companion.forJavaName(r0.readUtf8LineStrict());     // Catch: Throwable -> L38
        L29:
            this.handshake = Handshake.Companion.get(r22, r19, r20, r21);     // Catch: Throwable -> L38
        L33:
            Unit r23 = Unit.a;     // Catch: Throwable -> L38
            b.a(r10, null);
            return;
        L28:
            r22 = TlsVersion.SSL_3_0;     // Catch: Throwable -> L38
            goto L29
        L31:
            throw new IOException("expected \"\" but was \"" + r18 + '\"');     // Catch: Throwable -> L38
        L32:
            this.handshake = null;     // Catch: Throwable -> L38
            goto L33
        L14:
            r17 = Long.parseLong(r13);     // Catch: Throwable -> L38
            goto L15
        L36:
            IOException r24 = new IOException(Intrinsics.o("Cache corruption for ", r1));     // Catch: Throwable -> L38
            Platform.Companion.get().log("cache corruption", 5, r24);     // Catch: Throwable -> L38
            throw r24;     // Catch: Throwable -> L38
        L38:
            th = move-exception;
            throw th;     // Catch: Throwable -> L40
        L40:
            th = move-exception;
            b.a(r10, th);
            throw th;
        }

        private final boolean isHttps() {
            return Intrinsics.c(this.url.scheme(), "https");
        }

        private final List<Certificate> readCertificateList(BufferedSource r8) throws IOException {
            int r0 = Cache.Companion.readInt$okhttp(r8);
            if (r0 == (-1)) goto L5;
            CertificateFactory r1 = CertificateFactory.getInstance("X.509");     // Catch: CertificateException -> L11
            ArrayList r2 = new ArrayList(r0);     // Catch: CertificateException -> L11
            int r3 = 0;
        L7:
            if (r3 >= r0) goto L10;
            r3 = r3 + 1;     // Catch: CertificateException -> L11
            String r4 = r8.readUtf8LineStrict();     // Catch: CertificateException -> L11
            Buffer r5 = new Buffer();     // Catch: CertificateException -> L11
            ByteString r6 = ByteString.Companion.decodeBase64(r4);     // Catch: CertificateException -> L11
            Intrinsics.e(r6);     // Catch: CertificateException -> L11
            r5.write(r6);     // Catch: CertificateException -> L11
            r2.add(r1.generateCertificate(r5.inputStream()));     // Catch: CertificateException -> L11
            goto L7
        L10:
            return r2;
        L11:
            e = move-exception;
            throw new IOException(e.getMessage());
        L5:
            return r.m();
        }

        private final void writeCertList(BufferedSink r9, List<? extends Certificate> r10) throws IOException {
            r9.writeDecimalLong(r10.size()).writeByte(10);     // Catch: CertificateEncodingException -> L8
            Iterator<? extends Certificate> r11 = r10.iterator();     // Catch: CertificateEncodingException -> L8
        L4:
            if (r11.hasNext() == false) goto L7;
            byte[] r3 = r11.next().getEncoded();     // Catch: CertificateEncodingException -> L8
            ByteString.Companion r2 = ByteString.Companion;     // Catch: CertificateEncodingException -> L8
            Intrinsics.checkNotNullExpressionValue(r3, "bytes");     // Catch: CertificateEncodingException -> L8
            r9.writeUtf8(ByteString.Companion.of$default(r2, r3, 0, 0, 3, null).base64()).writeByte(10);     // Catch: CertificateEncodingException -> L8
            goto L4
        L7:
            return;
        L8:
            e = move-exception;
            throw new IOException(e.getMessage());
        }

        public final boolean matches(@NotNull Request r3, @NotNull Response r4) {
            Intrinsics.checkNotNullParameter(r3, "request");
            Intrinsics.checkNotNullParameter(r4, "response");
            if (Intrinsics.c(this.url, r3.url()) == true) goto L5;
        L9:
            return false;
        L5:
            if (Intrinsics.c(this.requestMethod, r3.method()) == false) goto L9;
            if (Cache.Companion.varyMatches(r4, this.varyHeaders, r3) == false) goto L9;
            return true;
        }

        @NotNull
        public final Response response(@NotNull DiskLruCache.Snapshot r6) {
            Intrinsics.checkNotNullParameter(r6, "snapshot");
            String r0 = this.responseHeaders.get("Content-Type");
            String r1 = this.responseHeaders.get("Content-Length");
            Request r2 = new Request.Builder().url(this.url).method(this.requestMethod, null).headers(this.varyHeaders).build();
            return new Response.Builder().request(r2).protocol(this.protocol).code(this.code).message(this.message).headers(this.responseHeaders).body(new CacheResponseBody(r6, r0, r1)).handshake(this.handshake).sentRequestAtMillis(this.sentRequestMillis).receivedResponseAtMillis(this.receivedResponseMillis).build();
        }

        public final void writeTo(@NotNull DiskLruCache.Editor r8) throws IOException {
            Intrinsics.checkNotNullParameter(r8, "editor");
            int r0 = 0;
            BufferedSink r9 = Okio.buffer(r8.newSink(0));
            r9.writeUtf8(this.url.toString()).writeByte(10);     // Catch: Throwable -> L18
            r9.writeUtf8(this.requestMethod).writeByte(10);     // Catch: Throwable -> L18
            r9.writeDecimalLong(this.varyHeaders.size()).writeByte(10);     // Catch: Throwable -> L18
            int r1 = this.varyHeaders.size();     // Catch: Throwable -> L18
            int r3 = 0;
        L6:
            if (r3 >= r1) goto L9;
            int r5 = r3 + 1;
            r9.writeUtf8(this.varyHeaders.name(r3)).writeUtf8(": ").writeUtf8(this.varyHeaders.value(r3)).writeByte(10);     // Catch: Throwable -> L18
            r3 = r5;
            goto L6
        L9:
            r9.writeUtf8(new StatusLine(this.protocol, this.code, this.message).toString()).writeByte(10);     // Catch: Throwable -> L18
            r9.writeDecimalLong(this.responseHeaders.size() + 2).writeByte(10);     // Catch: Throwable -> L18
            int r2 = this.responseHeaders.size();     // Catch: Throwable -> L18
        L10:
            if (r0 >= r2) goto L12;
            r9.writeUtf8(this.responseHeaders.name(r0)).writeUtf8(": ").writeUtf8(this.responseHeaders.value(r0)).writeByte(10);     // Catch: Throwable -> L18
            r0 = r0 + 1;     // Catch: Throwable -> L18
            goto L10
        L12:
            r9.writeUtf8(SENT_MILLIS).writeUtf8(": ").writeDecimalLong(this.sentRequestMillis).writeByte(10);     // Catch: Throwable -> L18
            r9.writeUtf8(RECEIVED_MILLIS).writeUtf8(": ").writeDecimalLong(this.receivedResponseMillis).writeByte(10);     // Catch: Throwable -> L18
            if (isHttps() == false) goto L15;
            r9.writeByte(10);     // Catch: Throwable -> L18
            Handshake r4 = this.handshake;     // Catch: Throwable -> L18
            Intrinsics.e(r4);     // Catch: Throwable -> L18
            r9.writeUtf8(r4.cipherSuite().javaName()).writeByte(10);     // Catch: Throwable -> L18
            writeCertList(r9, this.handshake.peerCertificates());     // Catch: Throwable -> L18
            writeCertList(r9, this.handshake.localCertificates());     // Catch: Throwable -> L18
            r9.writeUtf8(this.handshake.tlsVersion().javaName()).writeByte(10);     // Catch: Throwable -> L18
        L15:
            Unit r6 = Unit.a;     // Catch: Throwable -> L18
            b.a(r9, null);
            return;
        L18:
            th = move-exception;
            throw th;     // Catch: Throwable -> L20
        L20:
            th = move-exception;
            b.a(r9, th);
            throw th;
        }
    }

    @Metadata
    private final class RealCacheRequest implements CacheRequest {

        @NotNull
        private final Sink body;

        @NotNull
        private final Sink cacheOut;
        private boolean done;

        @NotNull
        private final DiskLruCache.Editor editor;
        final /* synthetic */ Cache this$0;

        public RealCacheRequest(@NotNull final Cache r2, DiskLruCache.Editor r3) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            Intrinsics.checkNotNullParameter(r3, "editor");
            this.this$0 = r2;
            this.editor = r3;
            final Sink r4 = r3.newSink(1);
            this.cacheOut = r4;
            this.body = new AnonymousClass1(r2, this, r4);
        }

        public static final /* synthetic */ DiskLruCache.Editor access$getEditor$p(RealCacheRequest r0) {
            return r0.editor;
        }

        @Override // okhttp3.internal.cache.CacheRequest
        public void abort() {
            Cache r0 = this.this$0;
            monitor-enter(r0);
        L14:
            th = move-exception;
            throw th;
        L5:
            if (getDone() == false) goto L9;
            monitor-exit(r0);
            return;
        L9:
            setDone(true);     // Catch: Throwable -> L14
            r0.setWriteAbortCount$okhttp(r0.getWriteAbortCount$okhttp() + 1);     // Catch: Throwable -> L14
            monitor-exit(r0);
            Util.closeQuietly(this.cacheOut);
            this.editor.abort();     // Catch: IOException -> L17
            return;
        }

        @Override // okhttp3.internal.cache.CacheRequest
        @NotNull
        public Sink body() {
            return this.body;
        }

        public final boolean getDone() {
            return this.done;
        }

        public final void setDone(boolean r1) {
            this.done = r1;
        }
    }

    /* JADX INFO: renamed from: okhttp3.Cache$urls$1, reason: invalid class name */
    @Metadata
    public static final class AnonymousClass1 implements Iterator<String>, kotlin.jvm.internal.markers.a {
        private boolean canRemove;

        @NotNull
        private final Iterator<DiskLruCache.Snapshot> delegate;

        @Nullable
        private String nextUrl;
        final /* synthetic */ Cache this$0;

        AnonymousClass1(Cache r1) {
            this.this$0 = r1;
            this.delegate = r1.getCache$okhttp().snapshots();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.nextUrl == null) goto L5;
            return true;
        L5:
            this.canRemove = false;
        L7:
            if (this.delegate.hasNext() == false) goto L19;
            DiskLruCache.Snapshot r2 = this.delegate.next();     // Catch: IOException -> L18
            this.nextUrl = Okio.buffer(r2.getSource(0)).readUtf8LineStrict();     // Catch: Throwable -> L13
            goto L7
        L11:
            b.a(r2, null);     // Catch: IOException -> L18
            return true;
        L13:
            th = move-exception;
            throw th;     // Catch: Throwable -> L15
        L15:
            th = move-exception;
            b.a(r2, th);     // Catch: IOException -> L18
            throw th;     // Catch: IOException -> L18
        L19:
            return false;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ String next() {
            return next2();
        }

        @Override // java.util.Iterator
        @NotNull
        /* JADX INFO: renamed from: next, reason: avoid collision after fix types in other method */
        public String next2() {
            if (hasNext() == false) goto L7;
            String r0 = this.nextUrl;
            Intrinsics.e(r0);
            this.nextUrl = null;
            this.canRemove = true;
            return r0;
        L7:
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.canRemove == false) goto L7;
            this.delegate.remove();
            return;
        L7:
            throw new IllegalStateException("remove() before next()".toString());
        }
    }

    static {
        Companion = new Companion(null);
    }

    public Cache(@NotNull File r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, "directory");
        this(r2, r3, FileSystem.SYSTEM);
    }

    public Cache(@NotNull File r10, long r11, @NotNull FileSystem r13) {
        Intrinsics.checkNotNullParameter(r10, "directory");
        Intrinsics.checkNotNullParameter(r13, "fileSystem");
        this.cache = new DiskLruCache(r13, r10, 201105, 2, r11, TaskRunner.INSTANCE);
    }

    private final void abortQuietly(DiskLruCache.Editor r1) {
        if (r1 == null) goto L9;
        r1.abort();     // Catch: IOException -> L6
        return;
    L10:
        return;
    }

    @JvmStatic
    @NotNull
    public static final String key(@NotNull HttpUrl r1) {
        return Companion.key(r1);
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_directory, reason: not valid java name */
    public final File m852deprecated_directory() {
        return this.cache.getDirectory();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.cache.close();
    }

    public final void delete() throws IOException {
        this.cache.delete();
    }

    @JvmName
    @NotNull
    public final File directory() {
        return this.cache.getDirectory();
    }

    public final void evictAll() throws IOException {
        this.cache.evictAll();
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        this.cache.flush();
    }

    @Nullable
    public final Response get$okhttp(@NotNull Request r5) {
        Intrinsics.checkNotNullParameter(r5, "request");
        String r0 = Companion.key(r5.url());
        DiskLruCache.Snapshot r1 = this.cache.get(r0);     // Catch: IOException -> L17
        if (r1 != null) goto L18;
        return null;
    L18:
        Entry r2 = new Entry(r1.getSource(0));     // Catch: IOException -> L15
        Response r3 = r2.response(r1);
        if (r2.matches(r5, r3) == true) goto L14;
        ResponseBody r6 = r3.body();
        if (r6 == null) goto L13;
        Util.closeQuietly(r6);
    L13:
        return null;
    L14:
        return r3;
    L15:
        Util.closeQuietly(r1);
    L16:
        return null;
    }

    @NotNull
    public final DiskLruCache getCache$okhttp() {
        return this.cache;
    }

    public final int getWriteAbortCount$okhttp() {
        return this.writeAbortCount;
    }

    public final int getWriteSuccessCount$okhttp() {
        return this.writeSuccessCount;
    }

    public final synchronized int hitCount() {
        monitor-enter(this);
        int r0 = this.hitCount;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final void initialize() throws IOException {
        this.cache.initialize();
    }

    public final boolean isClosed() {
        return this.cache.isClosed();
    }

    public final long maxSize() {
        return this.cache.getMaxSize();
    }

    public final synchronized int networkCount() {
        monitor-enter(this);
        int r0 = this.networkCount;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Nullable
    public final CacheRequest put$okhttp(@NotNull Response r10) {
        Intrinsics.checkNotNullParameter(r10, "response");
        String r0 = r10.request().method();
        if (HttpMethod.INSTANCE.invalidatesCache(r10.request().method()) == false) goto L7;
        remove$okhttp(r10.request());     // Catch: IOException -> L22
    L5:
        return null;
    L7:
        if (Intrinsics.c(r0, "GET") == true) goto L9;
        return null;
    L9:
        Companion r1 = Companion;
        if (r1.hasVaryAll(r10) == false) goto L12;
        return null;
    L12:
        Entry r2 = new Entry(r10);
        DiskLruCache.Editor r11 = DiskLruCache.edit$default(this.cache, r1.key(r10.request().url()), 0, 2, null);     // Catch: IOException -> L18
        if (r11 != null) goto L27;
        return null;
    L27:
        r2.writeTo(r11);     // Catch: IOException -> L21
        return new RealCacheRequest(this, r11);
    L19:
        abortQuietly(r11);
        return null;
    L18:
        r11 = null;
        goto L19
    }

    public final void remove$okhttp(@NotNull Request r3) throws IOException {
        Intrinsics.checkNotNullParameter(r3, "request");
        this.cache.remove(Companion.key(r3.url()));
    }

    public final synchronized int requestCount() {
        monitor-enter(this);
        int r0 = this.requestCount;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final void setWriteAbortCount$okhttp(int r1) {
        this.writeAbortCount = r1;
    }

    public final void setWriteSuccessCount$okhttp(int r1) {
        this.writeSuccessCount = r1;
    }

    public final long size() throws IOException {
        return this.cache.size();
    }

    public final synchronized void trackConditionalCacheHit$okhttp() {
        monitor-enter(this);
        this.hitCount++;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void trackResponse$okhttp(@NotNull CacheStrategy r2) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r2, "cacheStrategy");     // Catch: Throwable -> L11
        this.requestCount++;     // Catch: Throwable -> L11
        if (r2.getNetworkRequest() == null) goto L7;
        this.networkCount++;     // Catch: Throwable -> L11
    L9:
        monitor-exit(this);
        return;
    L7:
        if (r2.getCacheResponse() == null) goto L9;
        this.hitCount++;     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    public final void update$okhttp(@NotNull Response r2, @NotNull Response r3) {
        Intrinsics.checkNotNullParameter(r2, "cached");
        Intrinsics.checkNotNullParameter(r3, "network");
        Entry r0 = new Entry(r3);
        ResponseBody r4 = r2.body();
        if (r4 == null) goto L13;
        DiskLruCache.Editor r5 = null;
        r5 = ((CacheResponseBody) r4).getSnapshot().edit();     // Catch: IOException -> L10
        if (r5 != null) goto L8;
        return;
    L8:
        r0.writeTo(r5);     // Catch: IOException -> L10
        r5.commit();     // Catch: IOException -> L10
        return;
    L10:
        abortQuietly(r5);
        return;
    L13:
        throw new NullPointerException("null cannot be cast to non-null type okhttp3.Cache.CacheResponseBody");
    }

    @NotNull
    public final Iterator<String> urls() throws IOException {
        return new AnonymousClass1(this);
    }

    public final synchronized int writeAbortCount() {
        monitor-enter(this);
        int r0 = this.writeAbortCount;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized int writeSuccessCount() {
        monitor-enter(this);
        int r0 = this.writeSuccessCount;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }
}
