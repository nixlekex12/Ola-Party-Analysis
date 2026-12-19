package okhttp3;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;
import kotlin.text.b;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public abstract class ResponseBody implements Closeable {

    @NotNull
    public static final Companion Companion = null;

    @Nullable
    private Reader reader;

    @Metadata
    public static final class BomAwareReader extends Reader {

        @NotNull
        private final Charset charset;
        private boolean closed;

        @Nullable
        private Reader delegate;

        @NotNull
        private final BufferedSource source;

        public BomAwareReader(@NotNull BufferedSource r2, @NotNull Charset r3) {
            Intrinsics.checkNotNullParameter(r2, "source");
            Intrinsics.checkNotNullParameter(r3, "charset");
            this.source = r2;
            this.charset = r3;
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.closed = true;
            Reader r0 = this.delegate;
            if (r0 != null) goto L5;
            Unit r1 = null;
        L6:
            if (r1 != null) goto L9;
            this.source.close();
            return;
        L9:
            return;
        L5:
            r0.close();
            r1 = Unit.a;
            goto L6
        }

        @Override // java.io.Reader
        public int read(@NotNull char[] r5, int r6, int r7) throws IOException {
            Intrinsics.checkNotNullParameter(r5, "cbuf");
            if (this.closed == true) goto L10;
            Reader r0 = this.delegate;
            if (r0 != null) goto L8;
            r0 = new InputStreamReader(this.source.inputStream(), Util.readBomAsCharset(this.source, this.charset));
            this.delegate = r0;
        L8:
            return r0.read(r5, r6, r7);
        L10:
            throw new IOException("Stream closed");
        }
    }

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        public static /* synthetic */ ResponseBody create$default(Companion r0, String r1, MediaType r2, int r3, Object r4) {
            if ((r3 & 1) == 0) goto L6;
            r2 = null;
        L6:
            return r0.create(r1, r2);
        }

        public static /* synthetic */ ResponseBody create$default(Companion r0, BufferedSource r1, MediaType r2, long r3, int r5, Object r6) {
            if ((r5 & 1) == 0) goto L6;
            r2 = null;
        L6:
            if ((r5 & 2) == 0) goto L9;
            r3 = -1;
        L9:
            return r0.create(r1, r2, r3);
        }

        public static /* synthetic */ ResponseBody create$default(Companion r0, ByteString r1, MediaType r2, int r3, Object r4) {
            if ((r3 & 1) == 0) goto L6;
            r2 = null;
        L6:
            return r0.create(r1, r2);
        }

        public static /* synthetic */ ResponseBody create$default(Companion r0, byte[] r1, MediaType r2, int r3, Object r4) {
            if ((r3 & 1) == 0) goto L6;
            r2 = null;
        L6:
            return r0.create(r1, r2);
        }

        @JvmStatic
        @JvmName
        @NotNull
        public final ResponseBody create(@NotNull String r4, @Nullable MediaType r5) {
            Intrinsics.checkNotNullParameter(r4, "<this>");
            Charset r0 = b.b;
            if (r5 == null) goto L8;
            Charset r1 = MediaType.charset$default(r5, null, 1, null);
            if (r1 != null) goto L7;
            r5 = MediaType.Companion.parse(r5 + "; charset=utf-8");
            goto L8
        L7:
            r0 = r1;
        L8:
            Buffer r6 = new Buffer().writeString(r4, r0);
            return create(r6, r5, r6.size());
        }

        @Deprecated
        @JvmStatic
        @NotNull
        public final ResponseBody create(@Nullable MediaType r2, long r3, @NotNull BufferedSource r5) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.CONTENT);
            return create(r5, r2, r3);
        }

        @Deprecated
        @JvmStatic
        @NotNull
        public final ResponseBody create(@Nullable MediaType r2, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CONTENT);
            return create(r3, r2);
        }

        @Deprecated
        @JvmStatic
        @NotNull
        public final ResponseBody create(@Nullable MediaType r2, @NotNull ByteString r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CONTENT);
            return create(r3, r2);
        }

        @Deprecated
        @JvmStatic
        @NotNull
        public final ResponseBody create(@Nullable MediaType r2, @NotNull byte[] r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CONTENT);
            return create(r3, r2);
        }

        @JvmStatic
        @JvmName
        @NotNull
        public final ResponseBody create(@NotNull final BufferedSource r2, @Nullable final MediaType r3, final long r4) {
            Intrinsics.checkNotNullParameter(r2, "<this>");
            return new ResponseBody$Companion$asResponseBody$1(r3, r4, r2);
        }

        @JvmStatic
        @JvmName
        @NotNull
        public final ResponseBody create(@NotNull ByteString r4, @Nullable MediaType r5) {
            Intrinsics.checkNotNullParameter(r4, "<this>");
            return create(new Buffer().write(r4), r5, r4.size());
        }

        @JvmStatic
        @JvmName
        @NotNull
        public final ResponseBody create(@NotNull byte[] r4, @Nullable MediaType r5) {
            Intrinsics.checkNotNullParameter(r4, "<this>");
            return create(new Buffer().write(r4), r5, r4.length);
        }
    }

    static {
        Companion = new Companion(null);
    }

    public ResponseBody() {
    }

    private final Charset charset() {
        MediaType r0 = contentType();
        if (r0 != null) goto L5;
        Charset r1 = null;
    L6:
        if (r1 == null) goto L8;
        return r1;
    L8:
        return b.b;
    L5:
        r1 = r0.charset(b.b);
        goto L6
    }

    /* JADX WARN: Type inference failed for: r6v3, types: [T, java.lang.Object] */
    private final <T> T consumeSource(Function1<? super BufferedSource, ? extends T> r6, Function1<? super T, Integer> r7) {
        long r0 = contentLength();
        if (r0 > 2147483647L) goto L20;
        BufferedSource r2 = source();
        T r8 = r6.invoke(r2);     // Catch: Throwable -> L14
        u.b(1);
        kotlin.io.b.a(r2, null);
        u.a(1);
        int r9 = r7.invoke(r8).intValue();
        if (r0 != (-1)) goto L9;
    L13:
        return r8;
    L9:
        if (r0 == r9) goto L13;
        throw new IOException("Content-Length (" + r0 + ") and stream length (" + r9 + ") disagree");
    L14:
        th = move-exception;
        throw th;     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        u.b(1);
        kotlin.io.b.a(r2, th);
        u.a(1);
        throw th;
    L20:
        throw new IOException(Intrinsics.o("Cannot buffer entire body for content length: ", Long.valueOf(r0)));
    }

    @JvmStatic
    @JvmName
    @NotNull
    public static final ResponseBody create(@NotNull String r1, @Nullable MediaType r2) {
        return Companion.create(r1, r2);
    }

    @Deprecated
    @JvmStatic
    @NotNull
    public static final ResponseBody create(@Nullable MediaType r1, long r2, @NotNull BufferedSource r4) {
        return Companion.create(r1, r2, r4);
    }

    @Deprecated
    @JvmStatic
    @NotNull
    public static final ResponseBody create(@Nullable MediaType r1, @NotNull String r2) {
        return Companion.create(r1, r2);
    }

    @Deprecated
    @JvmStatic
    @NotNull
    public static final ResponseBody create(@Nullable MediaType r1, @NotNull ByteString r2) {
        return Companion.create(r1, r2);
    }

    @Deprecated
    @JvmStatic
    @NotNull
    public static final ResponseBody create(@Nullable MediaType r1, @NotNull byte[] r2) {
        return Companion.create(r1, r2);
    }

    @JvmStatic
    @JvmName
    @NotNull
    public static final ResponseBody create(@NotNull BufferedSource r1, @Nullable MediaType r2, long r3) {
        return Companion.create(r1, r2, r3);
    }

    @JvmStatic
    @JvmName
    @NotNull
    public static final ResponseBody create(@NotNull ByteString r1, @Nullable MediaType r2) {
        return Companion.create(r1, r2);
    }

    @JvmStatic
    @JvmName
    @NotNull
    public static final ResponseBody create(@NotNull byte[] r1, @Nullable MediaType r2) {
        return Companion.create(r1, r2);
    }

    @NotNull
    public final InputStream byteStream() {
        return source().inputStream();
    }

    @NotNull
    public final ByteString byteString() throws IOException {
        long r0 = contentLength();
        if (r0 > 2147483647L) goto L20;
        BufferedSource r2 = source();
        ByteString r4 = r2.readByteString();     // Catch: Throwable -> L14
        kotlin.io.b.a(r2, null);
        int r3 = r4.size();
        if (r0 != (-1)) goto L9;
    L13:
        return r4;
    L9:
        if (r0 == r3) goto L13;
        throw new IOException("Content-Length (" + r0 + ") and stream length (" + r3 + ") disagree");
    L14:
        th = move-exception;
        throw th;     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        kotlin.io.b.a(r2, th);
        throw th;
    L20:
        throw new IOException(Intrinsics.o("Cannot buffer entire body for content length: ", Long.valueOf(r0)));
    }

    @NotNull
    public final byte[] bytes() throws IOException {
        long r0 = contentLength();
        if (r0 > 2147483647L) goto L20;
        BufferedSource r2 = source();
        byte[] r4 = r2.readByteArray();     // Catch: Throwable -> L14
        kotlin.io.b.a(r2, null);
        int r3 = r4.length;
        if (r0 != (-1)) goto L9;
    L13:
        return r4;
    L9:
        if (r0 == r3) goto L13;
        throw new IOException("Content-Length (" + r0 + ") and stream length (" + r3 + ") disagree");
    L14:
        th = move-exception;
        throw th;     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        kotlin.io.b.a(r2, th);
        throw th;
    L20:
        throw new IOException(Intrinsics.o("Cannot buffer entire body for content length: ", Long.valueOf(r0)));
    }

    @NotNull
    public final Reader charStream() {
        Reader r0 = this.reader;
        if (r0 != null) goto L6;
        BomAwareReader r1 = new BomAwareReader(source(), charset());
        this.reader = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Util.closeQuietly(source());
    }

    public abstract long contentLength();

    @Nullable
    public abstract MediaType contentType();

    @NotNull
    public abstract BufferedSource source();

    @NotNull
    public final String string() throws IOException {
        BufferedSource r0 = source();
        String r1 = r0.readString(Util.readBomAsCharset(r0, charset()));     // Catch: Throwable -> L6
        kotlin.io.b.a(r0, null);
        return r1;
    L6:
        th = move-exception;
        throw th;     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        kotlin.io.b.a(r0, th);
        throw th;
    }
}
