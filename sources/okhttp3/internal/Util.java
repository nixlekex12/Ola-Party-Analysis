package okhttp3.internal;

import com.yy.base.taskexecutor.hook.f;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.reflect.Field;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketTimeoutException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.g0;
import kotlin.collections.j;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.e;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.u;
import kotlin.ranges.IntRange;
import kotlin.ranges.l;
import kotlin.text.Regex;
import kotlin.text.h;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.http2.Header;
import okhttp3.internal.io.FileSystem;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.Options;
import okio.Sink;
import okio.Source;
import okio.Timeout;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@JvmName
public final class Util {

    @JvmField
    @NotNull
    public static final byte[] EMPTY_BYTE_ARRAY = null;

    @JvmField
    @NotNull
    public static final Headers EMPTY_HEADERS = null;

    @JvmField
    @NotNull
    public static final RequestBody EMPTY_REQUEST = null;

    @JvmField
    @NotNull
    public static final ResponseBody EMPTY_RESPONSE = null;

    @NotNull
    private static final Options UNICODE_BOMS = null;

    @JvmField
    @NotNull
    public static final TimeZone UTC = null;

    @NotNull
    private static final Regex VERIFY_AS_IP_ADDRESS = null;

    @JvmField
    public static final boolean assertionsEnabled = false;

    @JvmField
    @NotNull
    public static final String okHttpName = null;

    static {
        byte[] r2 = new byte[0];
        EMPTY_BYTE_ARRAY = r2;
        EMPTY_HEADERS = Headers.Companion.of(new String[0]);
        EMPTY_RESPONSE = ResponseBody.Companion.create$default(ResponseBody.Companion, r2, null, 1, null);
        EMPTY_REQUEST = RequestBody.Companion.create$default(RequestBody.Companion, r2, null, 0, 0, 7, null);
        Options.Companion r1 = Options.Companion;
        ByteString.Companion r3 = ByteString.Companion;
        UNICODE_BOMS = r1.of(new ByteString[]{r3.decodeHex("efbbbf"), r3.decodeHex("feff"), r3.decodeHex("fffe"), r3.decodeHex("0000ffff"), r3.decodeHex("ffff0000")});
        TimeZone r4 = TimeZone.getTimeZone("GMT");
        Intrinsics.e(r4);
        UTC = r4;
        VERIFY_AS_IP_ADDRESS = new Regex("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        assertionsEnabled = false;
        String r0 = OkHttpClient.class.getName();
        Intrinsics.checkNotNullExpressionValue(r0, "OkHttpClient::class.java.name");
        okHttpName = h.A0(h.y0(r0, "okhttp3."), "Client");
    }

    public static /* synthetic */ Thread a(String r0, boolean r1, Runnable r2) {
        return m976threadFactory$lambda1(r0, r1, r2);
    }

    public static final <E> void addIfAbsent(@NotNull List<E> r1, E r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (r1.contains(r2) == true) goto L6;
        r1.add(r2);
        return;
    }

    public static final int and(byte r0, int r1) {
        return r0 & r1;
    }

    public static final int and(short r0, int r1) {
        return r0 & r1;
    }

    public static final long and(int r2, long r3) {
        return ((long) r2) & r3;
    }

    @NotNull
    public static final EventListener.Factory asFactory(@NotNull final EventListener r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return new b(r1);
    }

    /* JADX INFO: renamed from: asFactory$lambda-8, reason: not valid java name */
    private static final EventListener m975asFactory$lambda8(EventListener r1, Call r2) {
        Intrinsics.checkNotNullParameter(r1, "$this_asFactory");
        Intrinsics.checkNotNullParameter(r2, "it");
        return r1;
    }

    public static final void assertThreadDoesntHoldLock(@NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        if (assertionsEnabled == true) goto L5;
        return;
    L5:
        if (Thread.holdsLock(r3) == true) goto L8;
        return;
    L8:
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + r3);
    }

    public static final void assertThreadHoldsLock(@NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        if (assertionsEnabled == true) goto L5;
        return;
    L5:
        if (Thread.holdsLock(r3) == false) goto L8;
        return;
    L8:
        throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + r3);
    }

    public static /* synthetic */ EventListener b(EventListener r0, Call r1) {
        return m975asFactory$lambda8(r0, r1);
    }

    public static final boolean canParseAsIpAddress(@NotNull String r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return VERIFY_AS_IP_ADDRESS.matches(r1);
    }

    public static final boolean canReuseConnectionFor(@NotNull HttpUrl r2, @NotNull HttpUrl r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "other");
        if (Intrinsics.c(r2.host(), r3.host()) == true) goto L5;
    L9:
        return false;
    L5:
        if (r2.port() != r3.port()) goto L9;
        if (Intrinsics.c(r2.scheme(), r3.scheme()) == false) goto L9;
        return true;
    }

    public static final int checkDuration(@NotNull String r7, long r8, @Nullable TimeUnit r10) {
        Intrinsics.checkNotNullParameter(r7, "name");
        boolean r2 = true;
        if (r8 < 0) goto L5;
        boolean r5 = true;
    L6:
        if (r5 == false) goto L31;
        if (r10 == null) goto L9;
        boolean r6 = true;
    L10:
        if (r6 == false) goto L29;
        long r9 = r10.toMillis(r8);
        if (r9 > 2147483647L) goto L14;
        boolean r11 = true;
    L15:
        if (r11 == false) goto L27;
        if (r9 != 0) goto L21;
        if (r8 <= 0) goto L21;
        r2 = false;
    L21:
        if (r2 == false) goto L25;
        return (int) r9;
    L25:
        throw new IllegalArgumentException(Intrinsics.o(r7, " too small.").toString());
    L27:
        throw new IllegalArgumentException(Intrinsics.o(r7, " too large.").toString());
    L14:
        r11 = false;
        goto L15
    L29:
        throw new IllegalStateException("unit == null".toString());
    L9:
        r6 = false;
        goto L10
    L31:
        throw new IllegalStateException(Intrinsics.o(r7, " < 0").toString());
    L5:
        r5 = false;
        goto L6
    }

    public static final void checkOffsetAndCount(long r5, long r7, long r9) {
        if ((r7 | r9) < 0) goto L10;
        if (r7 > r5) goto L10;
        if ((r5 - r7) < r9) goto L10;
        return;
    L10:
        throw new ArrayIndexOutOfBoundsException();
    }

    public static final void closeQuietly(@NotNull Closeable r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        r1.close();     // Catch: Exception -> L7 RuntimeException -> L5
        return;
    L5:
        e = move-exception;
        throw e;
    }

    public static final void closeQuietly(@NotNull ServerSocket r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        r1.close();     // Catch: Exception -> L7 RuntimeException -> L5
        return;
    L5:
        e = move-exception;
        throw e;
    }

    public static final void closeQuietly(@NotNull Socket r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        r2.close();     // Catch: Exception -> L12 RuntimeException -> L5 AssertionError -> L10
        return;
    L10:
        e = move-exception;
        throw e;
    L5:
        e = move-exception;
        if (Intrinsics.c(e.getMessage(), "bio == null") == false) goto L9;
        return;
    L9:
        throw e;
    }

    @NotNull
    public static final String[] concat(@NotNull String[] r1, @NotNull String r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "value");
        Object[] r3 = Arrays.copyOf(r1, r1.length + 1);
        Intrinsics.checkNotNullExpressionValue(r3, "copyOf(this, newSize)");
        String[] r4 = (String[]) r3;
        r4[j.K(r4)] = r2;
        return r4;
    }

    public static final int delimiterOffset(@NotNull String r2, char r3, int r4, int r5) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
    L3:
        if (r4 >= r5) goto L8;
        int r0 = r4 + 1;
        if (r2.charAt(r4) == r3) goto L6;
        r4 = r0;
        goto L3
    L6:
        return r4;
    L8:
        return r5;
    }

    public static final int delimiterOffset(@NotNull String r5, @NotNull String r6, int r7, int r8) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        Intrinsics.checkNotNullParameter(r6, "delimiters");
    L3:
        if (r7 >= r8) goto L8;
        int r0 = r7 + 1;
        if (h.T(r6, r5.charAt(r7), false, 2, null) == true) goto L6;
        r7 = r0;
        goto L3
    L6:
        return r7;
    L8:
        return r8;
    }

    public static /* synthetic */ int delimiterOffset$default(String r0, char r1, int r2, int r3, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = 0;
    L6:
        if ((r4 & 4) == 0) goto L9;
        r3 = r0.length();
    L9:
        return delimiterOffset(r0, r1, r2, r3);
    }

    public static /* synthetic */ int delimiterOffset$default(String r0, String r1, int r2, int r3, int r4, Object r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = 0;
    L6:
        if ((r4 & 4) == 0) goto L9;
        r3 = r0.length();
    L9:
        return delimiterOffset(r0, r1, r2, r3);
    }

    public static final boolean discard(@NotNull Source r1, int r2, @NotNull TimeUnit r3) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r3, "timeUnit");
        return skipAll(r1, r2, r3);
    L5:
        return false;
    }

    @NotNull
    public static final <T> List<T> filterList(@NotNull Iterable<? extends T> r3, @NotNull Function1<? super T, Boolean> r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "predicate");
        List<T> r0 = r.m();
        Iterator<? extends T> r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L11;
        T r1 = r5.next();
        if (r4.invoke(r1).booleanValue() == false) goto L4;
        if (r0.isEmpty() == false) goto L10;
        r0 = new ArrayList();
    L10:
        e0.c(r0).add(r1);
        goto L4
    L11:
        return r0;
    }

    @NotNull
    public static final String format(@NotNull String r2, @NotNull Object... r3) {
        Intrinsics.checkNotNullParameter(r2, "format");
        Intrinsics.checkNotNullParameter(r3, "args");
        d0 r0 = d0.a;
        Locale r1 = Locale.US;
        Object[] r4 = Arrays.copyOf(r3, r3.length);
        String r5 = String.format(r1, r2, Arrays.copyOf(r4, r4.length));
        Intrinsics.checkNotNullExpressionValue(r5, "format(locale, format, *args)");
        return r5;
    }

    public static final boolean hasIntersection(@NotNull String[] r7, @Nullable String[] r8, @NotNull Comparator<? super String> r9) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        Intrinsics.checkNotNullParameter(r9, "comparator");
        if (r7.length != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L22;
        if (r8 == null) goto L22;
        if (r8.length != 0) goto L11;
        boolean r1 = true;
    L12:
        if (r1 == true) goto L22;
        int r2 = r7.length;
        int r3 = 0;
    L15:
        if (r3 >= r2) goto L22;
        String r4 = r7[r3];
        r3 = r3 + 1;
        Iterator r5 = kotlin.jvm.internal.h.a(r8);
    L18:
        if (r5.hasNext() == false) goto L15;
        if (r9.compare(r4, (String) r5.next()) != 0) goto L18;
        return true;
    L11:
        r1 = false;
    L22:
        return false;
    L5:
        r0 = false;
        goto L6
    }

    public static final long headersContentLength(@NotNull Response r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        String r3 = r2.headers().get("Content-Length");
        if (r3 != null) goto L6;
        return -1;
    L6:
        return toLongOrDefault(r3, -1);
    }

    public static final void ignoreIoExceptions(@NotNull Function0<Unit> r1) {
        Intrinsics.checkNotNullParameter(r1, "block");
        r1.invoke();     // Catch: IOException -> L5
        return;
    }

    @SafeVarargs
    @NotNull
    public static final <T> List<T> immutableListOf(@NotNull T... r1) {
        Intrinsics.checkNotNullParameter(r1, "elements");
        Object[] r2 = (Object[]) r1.clone();
        List<T> r3 = Collections.unmodifiableList(r.p(Arrays.copyOf(r2, r2.length)));
        Intrinsics.checkNotNullExpressionValue(r3, "unmodifiableList(listOf(*elements.clone()))");
        return r3;
    }

    public static final int indexOf(@NotNull String[] r4, @NotNull String r5, @NotNull Comparator<String> r6) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        Intrinsics.checkNotNullParameter(r5, "value");
        Intrinsics.checkNotNullParameter(r6, "comparator");
        int r0 = r4.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L11;
        if (r6.compare(r4[r2], r5) != 0) goto L7;
        boolean r3 = true;
    L8:
        if (r3 == true) goto L15;
        r2 = r2 + 1;
        goto L3
    L15:
        return r2;
    L7:
        r3 = false;
        goto L8
    L11:
        return -1;
    }

    public static final int indexOfControlOrNonAscii(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        int r0 = r5.length();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L11;
        int r2 = r1 + 1;
        char r3 = r5.charAt(r1);
        if (Intrinsics.h(r3, 31) <= 0) goto L10;
        if (Intrinsics.h(r3, 127) >= 0) goto L10;
        r1 = r2;
    L10:
        return r1;
    L11:
        return -1;
    }

    public static final int indexOfFirstNonAsciiWhitespace(@NotNull String r5, int r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
    L3:
        if (r6 >= r7) goto L31;
        int r0 = r6 + 1;
        char r1 = r5.charAt(r6);
        boolean r3 = false;
        if (r1 != '\t') goto L8;
    L6:
        boolean r2 = true;
    L11:
        if (r2 == false) goto L14;
    L12:
        boolean r4 = true;
    L17:
        if (r4 == false) goto L20;
    L18:
        boolean r8 = true;
    L23:
        if (r8 == false) goto L26;
    L24:
        r3 = true;
    L28:
        if (r3 == false) goto L30;
        r6 = r0;
        goto L3
    L30:
        return r6;
    L26:
        if (r1 != ' ') goto L28;
    L20:
        if (r1 == '\r') goto L18;
        r8 = false;
        goto L23
    L14:
        if (r1 == '\f') goto L12;
        r4 = false;
        goto L17
    L8:
        if (r1 == '\n') goto L6;
        r2 = false;
        goto L11
    L31:
        return r7;
    }

    public static /* synthetic */ int indexOfFirstNonAsciiWhitespace$default(String r0, int r1, int r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = 0;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.length();
    L9:
        return indexOfFirstNonAsciiWhitespace(r0, r1, r2);
    }

    public static final int indexOfLastNonAsciiWhitespace(@NotNull String r5, int r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        int r8 = r7 - 1;
        if (r6 > r8) goto L34;
    L4:
        int r1 = r8 - 1;
        char r2 = r5.charAt(r8);
        boolean r4 = false;
        if (r2 != '\t') goto L8;
    L6:
        boolean r3 = true;
    L11:
        if (r3 == false) goto L14;
    L12:
        boolean r9 = true;
    L17:
        if (r9 == false) goto L20;
    L18:
        boolean r10 = true;
    L23:
        if (r10 == false) goto L26;
    L24:
        r4 = true;
    L28:
        if (r4 == false) goto L33;
        if (r8 == r6) goto L34;
        r8 = r1;
        goto L4
    L33:
        return r8 + 1;
    L26:
        if (r2 != ' ') goto L28;
    L20:
        if (r2 == '\r') goto L18;
        r10 = false;
        goto L23
    L14:
        if (r2 == '\f') goto L12;
        r9 = false;
        goto L17
    L8:
        if (r2 == '\n') goto L6;
        r3 = false;
    L34:
        return r6;
    }

    public static /* synthetic */ int indexOfLastNonAsciiWhitespace$default(String r0, int r1, int r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = 0;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.length();
    L9:
        return indexOfLastNonAsciiWhitespace(r0, r1, r2);
    }

    public static final int indexOfNonWhitespace(@NotNull String r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "<this>");
        int r0 = r4.length();
    L3:
        if (r5 >= r0) goto L11;
        int r1 = r5 + 1;
        char r2 = r4.charAt(r5);
        if (r2 == ' ') goto L9;
        if (r2 == '\t') goto L9;
        return r5;
    L9:
        r5 = r1;
        goto L3
    L11:
        return r4.length();
    }

    public static /* synthetic */ int indexOfNonWhitespace$default(String r0, int r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = 0;
    L6:
        return indexOfNonWhitespace(r0, r1);
    }

    @NotNull
    public static final String[] intersect(@NotNull String[] r8, @NotNull String[] r9, @NotNull Comparator<? super String> r10) {
        Intrinsics.checkNotNullParameter(r8, "<this>");
        Intrinsics.checkNotNullParameter(r9, "other");
        Intrinsics.checkNotNullParameter(r10, "comparator");
        ArrayList r0 = new ArrayList();
        int r1 = r8.length;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L9;
        String r4 = r8[r3];
        r3 = r3 + 1;
        int r5 = r9.length;
        int r6 = 0;
    L5:
        if (r6 >= r5) goto L3;
        String r7 = r9[r6];
        r6 = r6 + 1;
        if (r10.compare(r4, r7) != 0) goto L5;
        r0.add(r4);
        goto L3
    L9:
        Object[] r11 = r0.toArray(new String[0]);
        if (r11 == null) goto L14;
        return (String[]) r11;
    L14:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }

    public static final boolean isCivilized(@NotNull FileSystem r3, @NotNull File r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Intrinsics.checkNotNullParameter(r4, "file");
        Sink r0 = r3.sink(r4);
        r3.delete(r4);     // Catch: Throwable -> L6 IOException -> L8
        kotlin.io.b.a(r0, null);
        return true;
    L8:
        Unit r2 = Unit.a;     // Catch: Throwable -> L6
        kotlin.io.b.a(r0, null);
        r3.delete(r4);
        return false;
    L6:
        th = move-exception;
        throw th;     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        kotlin.io.b.a(r0, th);
        throw th;
    }

    public static final boolean isHealthy(@NotNull Socket r2, @NotNull BufferedSource r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "source");
        int r1 = r2.getSoTimeout();     // Catch: IOException -> L10 SocketTimeoutException -> L12
        r2.setSoTimeout(1);     // Catch: Throwable -> L7
        boolean r4 = !r3.exhausted();
        r2.setSoTimeout(r1);     // Catch: IOException -> L10 SocketTimeoutException -> L12
        return r4;
    L7:
        th = move-exception;
        r2.setSoTimeout(r1);     // Catch: IOException -> L10 SocketTimeoutException -> L12
        throw th;     // Catch: IOException -> L10 SocketTimeoutException -> L12
    L10:
        return false;
    L17:
        return true;
    }

    public static final boolean isSensitiveHeader(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "name");
        if (h.z(r2, "Authorization", true) == false) goto L5;
        return true;
    L5:
        if (h.z(r2, "Cookie", true) == false) goto L7;
        return true;
    L7:
        if (h.z(r2, "Proxy-Authorization", true) == false) goto L9;
        return true;
    L9:
        if (h.z(r2, "Set-Cookie", true) == true) goto L16;
        return false;
    L16:
        return true;
    }

    public static final void notify(@NotNull Object r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        r1.notify();
    }

    public static final void notifyAll(@NotNull Object r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        r1.notifyAll();
    }

    public static final int parseHexDigit(char r4) {
        boolean r1 = true;
        if ('0' <= r4) goto L5;
    L7:
        boolean r3 = false;
    L8:
        if (r3 == true) goto L28;
        char r0 = 'a';
        if ('a' <= r4) goto L13;
    L15:
        boolean r5 = false;
    L16:
        if (r5 == true) goto L29;
        r0 = 'A';
        if ('A' <= r4) goto L21;
    L23:
        r1 = false;
    L24:
        if (r1 == true) goto L29;
        return -1;
    L21:
        if (r4 >= 'G') goto L23;
    L29:
        return (r4 - r0) + 10;
    L13:
        if (r4 >= 'g') goto L15;
        r5 = true;
        goto L16
    L28:
        return r4 - '0';
    L5:
        if (r4 >= ':') goto L7;
        r3 = true;
        goto L8
    }

    @NotNull
    public static final String peerName(@NotNull Socket r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        SocketAddress r2 = r1.getRemoteSocketAddress();
        if ((r2 instanceof InetSocketAddress) == false) goto L6;
        String r3 = ((InetSocketAddress) r2).getHostName();
        Intrinsics.checkNotNullExpressionValue(r3, "address.hostName");
        return r3;
    L6:
        return r2.toString();
    }

    @NotNull
    public static final Charset readBomAsCharset(@NotNull BufferedSource r1, @NotNull Charset r2) throws IOException {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "default");
        int r3 = r1.select(UNICODE_BOMS);
        if (r3 == (-1)) goto L22;
        if (r3 != 0) goto L6;
        Charset r4 = StandardCharsets.UTF_8;
        String r5 = "UTF_8";
    L20:
        Intrinsics.checkNotNullExpressionValue(r4, r5);
        return r4;
    L6:
        if (r3 != 1) goto L8;
        r4 = StandardCharsets.UTF_16BE;
        r5 = "UTF_16BE";
        goto L20
    L8:
        if (r3 != 2) goto L10;
        r4 = StandardCharsets.UTF_16LE;
        r5 = "UTF_16LE";
        goto L20
    L10:
        if (r3 == 3) goto L24;
        if (r3 != 4) goto L15;
        return kotlin.text.b.a.b();
    L15:
        throw new AssertionError();
    L24:
        return kotlin.text.b.a.a();
    L22:
        return r2;
    }

    @Nullable
    public static final <T> T readFieldOrNull(@NotNull Object r5, @NotNull Class<T> r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r5, "instance");
        Intrinsics.checkNotNullParameter(r6, "fieldType");
        Intrinsics.checkNotNullParameter(r7, "fieldName");
        Class<?> r1 = r5.getClass();
    L3:
        T r3 = null;
        if (Intrinsics.c(r1, Object.class) == true) goto L12;
        Field r2 = r1.getDeclaredField(r7);     // Catch: NoSuchFieldException -> L10
        r2.setAccessible(true);     // Catch: NoSuchFieldException -> L10
        Object r4 = r2.get(r5);     // Catch: NoSuchFieldException -> L10
        if (r6.isInstance(r4) == false) goto L9;
        r3 = r6.cast(r4);     // Catch: NoSuchFieldException -> L10
    L9:
        return r3;
    L10:
        r1 = r1.getSuperclass();
        Intrinsics.checkNotNullExpressionValue(r1, "c.superclass");
        goto L3
    L12:
        if (Intrinsics.c(r7, "delegate") == true) goto L17;
        Object r8 = readFieldOrNull(r5, Object.class, "delegate");
        if (r8 == null) goto L17;
        return (T) readFieldOrNull(r8, r6, r7);
    L17:
        return null;
    }

    public static final int readMedium(@NotNull BufferedSource r3) throws IOException {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        int r0 = (and(r3.readByte(), 255) << 16) | (and(r3.readByte(), 255) << 8);
        return and(r3.readByte(), 255) | r0;
    }

    public static final int skipAll(@NotNull Buffer r3, byte r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        int r0 = 0;
    L4:
        if (r3.exhausted() == true) goto L8;
        if (r3.getByte(0) != r4) goto L8;
        r0 = r0 + 1;
        r3.readByte();
    L8:
        return r0;
    }

    public static final boolean skipAll(@NotNull Source r11, int r12, @NotNull TimeUnit r13) throws IOException {
        Intrinsics.checkNotNullParameter(r11, "<this>");
        Intrinsics.checkNotNullParameter(r13, "timeUnit");
        long r0 = System.nanoTime();
        if (r11.timeout().hasDeadline() == false) goto L5;
        long r5 = r11.timeout().deadlineNanoTime() - r0;
    L6:
        r11.timeout().deadlineNanoTime(Math.min(r5, r13.toNanos(r12)) + r0);
        Buffer r14 = new Buffer();     // Catch: Throwable -> L16 InterruptedIOException -> L22
    L9:
        if (r11.read(r14, 8192) == (-1)) goto L12;
        r14.clear();     // Catch: Throwable -> L16 InterruptedIOException -> L22
    L12:
        boolean r15 = true;
        if (r5 != Long.MAX_VALUE) goto L15;
    L14:
        r11.timeout().clearDeadline();
    L25:
        return r15;
    L15:
        r11.timeout().deadlineNanoTime(r0 + r5);
    L22:
        r15 = false;
        if (r5 != Long.MAX_VALUE) goto L15;
    L16:
        th = move-exception;
        Timeout r16 = r11.timeout();
        if (r5 != Long.MAX_VALUE) goto L20;
        r16.clearDeadline();
    L21:
        throw th;
    L20:
        r16.deadlineNanoTime(r0 + r5);
        goto L21
    L5:
        r5 = Long.MAX_VALUE;
        goto L6
    }

    @NotNull
    public static final ThreadFactory threadFactory(@NotNull final String r1, final boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "name");
        return new a(r1, r2);
    }

    /* JADX INFO: renamed from: threadFactory$lambda-1, reason: not valid java name */
    private static final Thread m976threadFactory$lambda1(String r3, boolean r4, Runnable r5) {
        Intrinsics.checkNotNullParameter(r3, "$name");
        f r0 = new f(r5, r3, "\u200bokhttp3.internal.Util", "okhttp3.internal.Util#threadFactory$lambda-1");
        r0.setDaemon(r4);
        return r0;
    }

    public static final void threadName(@NotNull String r3, @NotNull Function0<Unit> r4) {
        Intrinsics.checkNotNullParameter(r3, "name");
        Intrinsics.checkNotNullParameter(r4, "block");
        Thread r0 = Thread.currentThread();
        String r1 = r0.getName();
        r0.setName(f.f(r3, "\u200bokhttp3.internal.Util"));
        r4.invoke();     // Catch: Throwable -> L6
        u.b(1);
        r0.setName(f.f(r1, "\u200bokhttp3.internal.Util"));
        u.a(1);
        return;
    L6:
        th = move-exception;
        u.b(1);
        r0.setName(f.f(r1, "\u200bokhttp3.internal.Util"));
        u.a(1);
        throw th;
    }

    @NotNull
    public static final List<Header> toHeaderList(@NotNull Headers r5) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        IntRange r0 = l.o(0, r5.size());
        ArrayList r1 = new ArrayList(r.w(r0, 10));
        Iterator<Integer> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        int r3 = ((g0) r2).nextInt();
        r1.add(new Header(r5.name(r3), r5.value(r3)));
        goto L4
    L6:
        return r1;
    }

    @NotNull
    public static final Headers toHeaders(@NotNull List<Header> r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        Headers.Builder r0 = new Headers.Builder();
        Iterator<Header> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L7;
        Header r1 = r4.next();
        ByteString r2 = r1.component1();
        ByteString r5 = r1.component2();
        r0.addLenient$okhttp(r2.utf8(), r5.utf8());
        goto L4
    L7:
        return r0.build();
    }

    @NotNull
    public static final String toHexString(int r1) {
        String r2 = Integer.toHexString(r1);
        Intrinsics.checkNotNullExpressionValue(r2, "toHexString(this)");
        return r2;
    }

    @NotNull
    public static final String toHexString(long r0) {
        String r1 = Long.toHexString(r0);
        Intrinsics.checkNotNullExpressionValue(r1, "toHexString(this)");
        return r1;
    }

    @NotNull
    public static final String toHostHeader(@NotNull HttpUrl r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r5, "<this>");
        if (h.U(r5.host(), ":", false, 2, null) == false) goto L5;
        String r0 = '[' + r5.host() + ']';
    L6:
        if (r6 == true) goto L10;
        if (r5.port() != HttpUrl.Companion.defaultPort(r5.scheme())) goto L10;
        return r0;
    L10:
        return r0 + ':' + r5.port();
    L5:
        r0 = r5.host();
        goto L6
    }

    public static /* synthetic */ String toHostHeader$default(HttpUrl r0, boolean r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = false;
    L6:
        return toHostHeader(r0, r1);
    }

    @NotNull
    public static final <T> List<T> toImmutableList(@NotNull List<? extends T> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        List<T> r2 = Collections.unmodifiableList(r.X0(r1));
        Intrinsics.checkNotNullExpressionValue(r2, "unmodifiableList(toMutableList())");
        return r2;
    }

    @NotNull
    public static final <K, V> Map<K, V> toImmutableMap(@NotNull Map<K, ? extends V> r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        if (r1.isEmpty() == true) goto L7;
        Map<K, V> r2 = Collections.unmodifiableMap(new LinkedHashMap(r1));
        Intrinsics.checkNotNullExpressionValue(r2, "{\n    Collections.unmodi…(LinkedHashMap(this))\n  }");
        return r2;
    L7:
        return j0.h();
    }

    public static final long toLongOrDefault(@NotNull String r1, long r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return Long.parseLong(r1);
    L8:
        return r2;
    }

    public static final int toNonNegativeInt(@Nullable String r3, int r4) {
        if (r3 != null) goto L17;
        Long r5 = null;
    L5:
        if (r5 != null) goto L7;
        return r4;
    L7:
        long r6 = r5.longValue();     // Catch: NumberFormatException -> L16
        if (r6 <= 2147483647L) goto L12;
        return Integer.MAX_VALUE;
    L12:
        if (r6 >= 0) goto L15;
        return 0;
    L15:
        return (int) r6;
    L16:
        return r4;
    L17:
        r5 = Long.valueOf(Long.parseLong(r3));     // Catch: NumberFormatException -> L16
        goto L5
    }

    @NotNull
    public static final String trimSubstring(@NotNull String r1, int r2, int r3) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        int r4 = indexOfFirstNonAsciiWhitespace(r1, r2, r3);
        String r5 = r1.substring(r4, indexOfLastNonAsciiWhitespace(r1, r4, r3));
        Intrinsics.checkNotNullExpressionValue(r5, "this as java.lang.String…ing(startIndex, endIndex)");
        return r5;
    }

    public static /* synthetic */ String trimSubstring$default(String r0, int r1, int r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = 0;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.length();
    L9:
        return trimSubstring(r0, r1, r2);
    }

    public static final void wait(@NotNull Object r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        r1.wait();
    }

    @NotNull
    public static final Throwable withSuppressed(@NotNull Exception r2, @NotNull List<? extends Exception> r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "suppressed");
        if (r3.size() <= 1) goto L5;
        System.out.println(r3);
    L5:
        Iterator<? extends Exception> r4 = r3.iterator();
    L7:
        if (r4.hasNext() == false) goto L9;
        e.a(r2, r4.next());
        goto L7
    L9:
        return r2;
    }

    public static final void writeMedium(@NotNull BufferedSink r1, int r2) throws IOException {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        r1.writeByte((r2 >>> 16) & 255);
        r1.writeByte((r2 >>> 8) & 255);
        r1.writeByte(r2 & 255);
    }
}
