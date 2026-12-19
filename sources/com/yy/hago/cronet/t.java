package com.yy.hago.cronet;

import java.io.Closeable;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
final class t {
    public static final byte[] a = null;
    public static final String[] b = null;
    public static final s c = null;
    public static final o d = null;
    private static final ByteString e = null;
    private static final ByteString f = null;
    private static final ByteString g = null;
    private static final ByteString h = null;
    private static final ByteString i = null;
    public static final Charset j = null;
    public static final Charset k = null;
    private static final Charset l = null;
    private static final Charset m = null;
    private static final Charset n = null;
    private static final Charset o = null;
    public static final TimeZone p = null;
    public static final Comparator<String> q = null;
    private static final Method r = null;
    private static final Pattern s = null;

    static class a implements Comparator<String> {
        a() {
        }

        public int a(String r1, String r2) {
            return r1.compareTo(r2);
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(String r1, String r2) {
            return a(r1, r2);
        }
    }

    static {
        byte[] r1 = new byte[0];
        a = r1;
        b = new String[0];
        Method r2 = null;
        c = s.d(null, r1);
        d = o.d(null, r1);
        e = ByteString.decodeHex("efbbbf");
        f = ByteString.decodeHex("feff");
        g = ByteString.decodeHex("fffe");
        h = ByteString.decodeHex("0000ffff");
        i = ByteString.decodeHex("ffff0000");
        j = StandardCharsets.UTF_8;
        k = StandardCharsets.ISO_8859_1;
        l = StandardCharsets.UTF_16BE;
        m = StandardCharsets.UTF_16LE;
        n = Charset.forName("UTF-32BE");
        o = Charset.forName("UTF-32LE");
        p = TimeZone.getTimeZone("GMT");
        q = new a();
        r2 = Throwable.class.getDeclaredMethod("addSuppressed", new Class[]{Throwable.class});     // Catch: Exception -> L6
    L4:
        r = r2;
        s = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
    }

    public static int a(String r5, long r6, TimeUnit r8) {
        if (r6 < 0) goto L20;
        if (r8 == null) goto L18;
        long r7 = r8.toMillis(r6);
        if (r7 > 2147483647L) goto L16;
        if (r7 != 0) goto L14;
        if (r6 <= 0) goto L14;
        throw new IllegalArgumentException(r5 + " too small.");
    L14:
        return (int) r7;
    L16:
        throw new IllegalArgumentException(r5 + " too large.");
    L18:
        throw new NullPointerException("unit == null");
    L20:
        throw new IllegalArgumentException(r5 + " < 0");
    }

    public static void b(Closeable r0) {
        if (r0 != null) goto L9;
        return;
    L9:
        r0.close();     // Catch: RuntimeException -> L5 Exception -> L8
        goto L12
    L11:
        return;
    L5:
        e = move-exception;
        throw e;
    }

    public static String c(String r1, Object... r2) {
        return String.format(Locale.US, r1, r2);
    }

    public static <K, V> Map<K, V> d(Map<K, V> r1) {
        if (r1.isEmpty() == false) goto L6;
        return Collections.emptyMap();
    L6:
        return Collections.unmodifiableMap(new LinkedHashMap(r1));
    }
}
