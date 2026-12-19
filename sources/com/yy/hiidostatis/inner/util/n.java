package com.yy.hiidostatis.inner.util;

import com.huawei.hms.framework.common.ContainerUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class n {
    private static volatile Locale a;
    private static ThreadLocal<Map<String, SimpleDateFormat>> b;

    static class a extends ThreadLocal<Map<String, SimpleDateFormat>> {
        a() {
        }

        protected Map<String, SimpleDateFormat> a() {
            return new HashMap();
        }

        @Override // java.lang.ThreadLocal
        protected /* bridge */ /* synthetic */ Map<String, SimpleDateFormat> initialValue() {
            return a();
        }
    }

    static {
        if ("1234567890".equals(String.format("%d", new Object[]{1234567890})) == true) goto L5;
        a = Locale.ENGLISH;     // Catch: Throwable -> L7
        System.out.println("locale=" + a);     // Catch: Throwable -> L7
    L5:
        b = new a();
    }

    public static String a(String r0) {
        if (r0 != null) goto L5;
        return "";
    L5:
        return r0;
    }

    public static int b(long r3, long r5) {
        long r6 = r5 - r3;
        long r0 = r6 / 86400000;
        if ((r6 % 86400000) == 0) goto L6;
        r0 = r0 + 1;
    L6:
        return Integer.parseInt(String.valueOf(r0));
    }

    public static boolean c(String r0) {
        if (r0 != null) goto L4;
    L7:
        return true;
    L4:
        if (r0.length() == 0) goto L7;
        return false;
    }

    public static boolean d(Collection<?> r0) {
        if (r0 != null) goto L4;
    L7:
        return true;
    L4:
        if (r0.size() == 0) goto L7;
        return false;
    }

    public static <T> boolean e(T... r0) {
        if (r0 != null) goto L4;
    L7:
        return true;
    L4:
        if (r0.length == 0) goto L7;
        return false;
    }

    public static String f(String r0, long r1) {
        return h(r0).format(Long.valueOf(r1));
    }

    public static String g(String r1, Object... r2) {
        if (r2 != null) goto L4;
        return r1;
    L4:
        if (r2.length != 0) goto L7;
        return r1;
    L7:
        if (a != null) goto L11;
        return String.format(r1, r2);
    L11:
        return String.format(a, r1, r2);
    }

    private static SimpleDateFormat h(String r3) {
        Map<String, SimpleDateFormat> r0 = b.get();
        SimpleDateFormat r1 = r0.get(r3);
        if (r1 == null) goto L5;
    L9:
        return r1;
    L5:
        if (a != null) goto L7;
        r1 = new SimpleDateFormat(r3);
    L8:
        r0.put(r3, r1);
        goto L9
    L7:
        r1 = new SimpleDateFormat(r3, a);
        goto L8
    }

    public static boolean i(String r2) {
    L9:
        return false;
    L4:
        if (c(r2) == false) goto L6;
        return false;
    L6:
        Class.forName(r2);     // Catch: Throwable -> L9
        return true;
    }

    public static long j(long r2) {
        return r2 / 1000;
    }

    public static Date k(String r0, String r1) throws ParseException {
        return h(r0).parse(r1);
    }

    public static String l(String r6, String r7) {
        String[] r8 = r6.split(ContainerUtils.FIELD_DELIMITER);     // Catch: Throwable -> L10
        int r2 = r8.length;     // Catch: Throwable -> L10
        int r3 = 0;
    L4:
        if (r3 >= r2) goto L12;
        String[] r4 = r8[r3].split(ContainerUtils.KEY_VALUE_DELIMITER);     // Catch: Throwable -> L10
        if (r7.equals(r4[0]) == true) goto L7;
        r3 = r3 + 1;
        goto L4
    L7:
        return r4[1];
    L12:
        return "";
    L10:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c("", th.getMessage(), new Object[0]);
        goto L12
    }

    public static Map<String, String> m(String r7) {
        HashMap r0 = new HashMap();
        String[] r8 = r7.split(ContainerUtils.FIELD_DELIMITER);     // Catch: Throwable -> L7
        int r2 = r8.length;     // Catch: Throwable -> L7
        int r3 = 0;
    L4:
        if (r3 >= r2) goto L9;
        String[] r4 = r8[r3].split(ContainerUtils.KEY_VALUE_DELIMITER, -1);     // Catch: Throwable -> L7
        r0.put(r4[0], r4[1]);     // Catch: Throwable -> L7
        r3 = r3 + 1;
    L9:
        return r0;
    L7:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c("", th.getMessage(), new Object[0]);
        goto L9
    }

    public static byte[] n(InputStream r4) throws IOException {
        byte[] r0 = new byte[5120];
        ByteArrayOutputStream r1 = new ByteArrayOutputStream();
    L3:
        int r2 = r4.read(r0);
        if (r2 < 0) goto L7;
        r1.write(r0, 0, r2);
        goto L3
    L7:
        return r1.toByteArray();
    }

    public static String o(String r1, String r2) {
        if (c(r1) == false) goto L8;
        return r1;
    L8:
        return r1.replace(r2, URLEncoder.encode(r2, "UTF-8"));
    L10:
        return r1;
    }

    public static long p() {
        return System.currentTimeMillis();
    }

    public static long q() {
        return j(p());
    }
}
