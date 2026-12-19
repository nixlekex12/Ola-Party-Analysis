package okhttp3.logging;

import java.io.EOFException;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.TimeUnit;
import okhttp3.Connection;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.http.HttpHeaders;
import okio.Buffer;
import okio.BufferedSource;
import okio.GzipSource;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpLoggingInterceptor implements Interceptor {
    private static final Charset UTF8 = null;
    private volatile Set<String> headersToRedact;
    private volatile Level level;
    private final Logger logger;

    public static final enum Level extends Enum<Level> {
        private static final /* synthetic */ Level[] $VALUES = null;
        public static final Level BASIC = null;
        public static final Level BODY = null;
        public static final Level HEADERS = null;
        public static final Level NONE = null;

        static {
            Level r0 = new Level("NONE", 0);
            NONE = r0;
            Level r1 = new Level("BASIC", 1);
            BASIC = r1;
            Level r3 = new Level("HEADERS", 2);
            HEADERS = r3;
            Level r5 = new Level("BODY", 3);
            BODY = r5;
            $VALUES = new Level[]{r0, r1, r3, r5};
        }

        private Level(String r1, int r2) {
            super(r1, r2);
        }

        public static Level valueOf(String r1) {
            return (Level) Enum.valueOf(Level.class, r1);
        }

        public static Level[] values() {
            return (Level[]) $VALUES.clone();
        }
    }

    public interface Logger {
        public static final Logger DEFAULT = null;

        static {
            DEFAULT = new AnonymousClass1();
        }

        void log(String r1);
    }

    static {
        UTF8 = Charset.forName("UTF-8");
    }

    public HttpLoggingInterceptor() {
        this(Logger.DEFAULT);
    }

    public HttpLoggingInterceptor(Logger r2) {
        this.headersToRedact = Collections.emptySet();
        this.level = Level.NONE;
        this.logger = r2;
    }

    private static boolean bodyHasUnknownEncoding(Headers r1) {
        String r2 = r1.get("Content-Encoding");
        if (r2 != null) goto L5;
    L9:
        return false;
    L5:
        if (r2.equalsIgnoreCase("identity") == true) goto L9;
        if (r2.equalsIgnoreCase("gzip") == true) goto L9;
        return true;
    }

    static boolean isPlaintext(Buffer r8) {
        Buffer r7 = new Buffer();     // Catch: EOFException -> L21
        if (r8.size() >= 64) goto L6;
        long r5 = r8.size();     // Catch: EOFException -> L21
    L7:
        r8.copyTo(r7, 0, r5);     // Catch: EOFException -> L21
        int r9 = 0;
    L9:
        if (r9 >= 16) goto L29;
        if (r7.exhausted() == true) goto L19;
        int r1 = r7.readUtf8CodePoint();     // Catch: EOFException -> L21
        if (Character.isISOControl(r1) == false) goto L18;
        if (Character.isWhitespace(r1) == true) goto L18;
        return false;
    L18:
        r9 = r9 + 1;
        goto L9
    L19:
        return true;
    L29:
        return true;
    L6:
        r5 = 64;
    L21:
        return false;
    }

    private void logHeader(Headers r4, int r5) {
        if (this.headersToRedact.contains(r4.name(r5)) == false) goto L5;
        String r0 = "██";
    L6:
        this.logger.log(r4.name(r5) + ": " + r0);
        return;
    L5:
        r0 = r4.value(r5);
        goto L6
    }

    public Level getLevel() {
        return this.level;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain r20) throws IOException {
        Level r2 = this.level;
        Request r3 = r20.request();
        if (r2 == Level.NONE) goto L5;
        boolean r5 = true;
        if (r2 != Level.BODY) goto L9;
        boolean r4 = true;
    L10:
        if (r4 == false) goto L12;
    L15:
        boolean r6 = true;
    L16:
        RequestBody r7 = r3.body();
        if (r7 != null) goto L20;
        r5 = false;
    L20:
        Connection r8 = r20.connection();
        StringBuilder r9 = new StringBuilder();
        r9.append("--> ");
        r9.append(r3.method());
        r9.append(' ');
        r9.append(r3.url());
        if (r8 == null) goto L23;
        String r10 = " " + r8.protocol();
    L24:
        r9.append(r10);
        String r11 = r9.toString();
        if (r6 == true) goto L28;
        if (r5 == false) goto L28;
        r11 = r11 + " (" + r7.contentLength() + "-byte body)";
    L28:
        this.logger.log(r11);
        if (r6 == false) goto L63;
        if (r5 == true) goto L32;
    L37:
        Headers r12 = r3.headers();
        int r13 = r12.size();
        int r14 = 0;
    L38:
        if (r14 >= r13) goto L46;
        String r15 = r12.name(r14);
        if ("Content-Type".equalsIgnoreCase(r15) == true) goto L44;
        if ("Content-Length".equalsIgnoreCase(r15) == true) goto L44;
        logHeader(r12, r14);
    L44:
        r14 = r14 + 1;
        goto L38
    L46:
        if (r4 == false) goto L60;
        if (r5 == false) goto L60;
        if (bodyHasUnknownEncoding(r3.headers()) == false) goto L52;
        Logger r16 = this.logger;
        StringBuilder r17 = new StringBuilder();
        r17.append("--> END ");
        r17.append(r3.method());
        String r18 = " (encoded body omitted)";
    L61:
        r17.append(r18);
        String r19 = r17.toString();
    L62:
        r16.log(r19);
        goto L63
    L52:
        Buffer r21 = new Buffer();
        r7.writeTo(r21);
        Charset r110 = UTF8;
        MediaType r111 = r7.contentType();
        if (r111 == null) goto L55;
        r110 = r111.charset(r110);
    L55:
        this.logger.log("");
        if (isPlaintext(r21) == false) goto L58;
        this.logger.log(r21.readString(r110));
        r16 = this.logger;
        StringBuilder r112 = new StringBuilder();
        r112.append("--> END ");
        r112.append(r3.method());
        r112.append(" (");
        r112.append(r7.contentLength());
        r112.append("-byte body)");
    L59:
        r19 = r112.toString();
        goto L62
    L58:
        r16 = this.logger;
        r112 = new StringBuilder();
        r112.append("--> END ");
        r112.append(r3.method());
        r112.append(" (binary ");
        r112.append(r7.contentLength());
        r112.append("-byte body omitted)");
    L60:
        r16 = this.logger;
        r17 = new StringBuilder();
        r17.append("--> END ");
        r18 = r3.method();
        goto L61
    L32:
        if (r7.contentType() == null) goto L35;
        this.logger.log("Content-Type: " + r7.contentType());
    L35:
        if (r7.contentLength() == (-1)) goto L37;
        this.logger.log("Content-Length: " + r7.contentLength());
    L63:
        long r22 = System.nanoTime();
        Response r0 = r20.proceed(r3);     // Catch: Exception -> L119
        long r23 = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - r22);
        ResponseBody r24 = r0.body();
        long r113 = r24.contentLength();
        if (r113 == (-1)) goto L68;
        String r25 = r113 + "-byte";
    L69:
        Logger r114 = this.logger;
        StringBuilder r115 = new StringBuilder();
        r115.append("<-- ");
        r115.append(r0.code());
        if (r0.message().isEmpty() == false) goto L72;
        String r26 = "";
        char r116 = ' ';
    L73:
        r115.append(r26);
        r115.append(r116);
        r115.append(r0.request().url());
        r115.append(" (");
        r115.append(r23);
        r115.append("ms");
        if (r6 == true) goto L76;
        String r27 = ", " + r25 + " body";
    L77:
        r115.append(r27);
        r115.append(')');
        r114.log(r115.toString());
        if (r6 == false) goto L118;
        Headers r28 = r0.headers();
        int r29 = r28.size();
        int r30 = 0;
    L80:
        if (r30 >= r29) goto L82;
        logHeader(r28, r30);
        r30 = r30 + 1;
        goto L80
    L82:
        if (r4 == true) goto L84;
    L116:
        Logger r31 = this.logger;
        String r32 = "<-- END HTTP";
    L117:
        r31.log(r32);
        goto L118
    L84:
        if (HttpHeaders.hasBody(r0) == false) goto L116;
        if (bodyHasUnknownEncoding(r0.headers()) == false) goto L89;
        r31 = this.logger;
        r32 = "<-- END HTTP (encoded body omitted)";
        goto L117
    L89:
        BufferedSource r33 = r24.source();
        r33.request(Long.MAX_VALUE);
        Buffer r34 = r33.buffer();
        Long r35 = null;
        GzipSource r36 = null;
        if ("gzip".equalsIgnoreCase(r28.get("Content-Encoding")) == false) goto L101;
        Long r37 = Long.valueOf(r34.size());
        GzipSource r38 = new GzipSource(r34.m979clone());     // Catch: Throwable -> L97
        r34 = new Buffer();     // Catch: Throwable -> L95
        r34.writeAll(r38);     // Catch: Throwable -> L95
        r38.close();
        r35 = r37;
    L95:
        th = th;
        r36 = r38;
    L98:
        if (r36 == null) goto L100;
        r36.close();
    L100:
        throw th;
    L97:
        th = th;
    L101:
        Charset r39 = UTF8;
        MediaType r40 = r24.contentType();
        if (r40 == null) goto L105;
        r39 = r40.charset(r39);
    L105:
        if (isPlaintext(r34) == true) goto L109;
        this.logger.log("");
        this.logger.log("<-- END HTTP (binary " + r34.size() + "-byte body omitted)");
        return r0;
    L109:
        if (r113 == 0) goto L111;
        this.logger.log("");
        this.logger.log(r34.m979clone().readString(r39));
    L111:
        Logger r41 = this.logger;
        if (r35 == null) goto L114;
        String r42 = "<-- END HTTP (" + r34.size() + "-byte, " + r35 + "-gzipped-byte body)";
    L115:
        r41.log(r42);
        goto L118
    L114:
        r42 = "<-- END HTTP (" + r34.size() + "-byte body)";
    L118:
        return r0;
    L76:
        r27 = "";
        goto L77
    L72:
        StringBuilder r43 = new StringBuilder();
        r116 = ' ';
        r43.append(' ');
        r43.append(r0.message());
        r26 = r43.toString();
        goto L73
    L68:
        r25 = "unknown-length";
    L119:
        e = move-exception;
        this.logger.log("<-- HTTP FAILED: " + e);
        throw e;
    L23:
        r10 = "";
        goto L24
    L12:
        if (r2 == Level.HEADERS) goto L15;
        r6 = false;
        goto L16
    L9:
        r4 = false;
        goto L10
    L5:
        return r20.proceed(r3);
    }

    public void redactHeader(String r3) {
        TreeSet r0 = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        r0.addAll(this.headersToRedact);
        r0.add(r3);
        this.headersToRedact = r0;
    }

    public HttpLoggingInterceptor setLevel(Level r2) {
        if (r2 == null) goto L6;
        this.level = r2;
        return this;
    L6:
        throw new NullPointerException("level == null. Use Level.NONE instead.");
    }
}
