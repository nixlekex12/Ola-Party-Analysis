package com.android.volley.toolbox;

import androidx.annotation.Nullable;
import com.huawei.hms.framework.common.ContainerUtils;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes.dex */
public class e {
    static List<com.android.volley.e> a(List<com.android.volley.e> r4, com.android.volley.a.C0104a r5) {
        TreeSet r0 = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        if (r4.isEmpty() == true) goto L8;
        Iterator<com.android.volley.e> r1 = r4.iterator();
    L6:
        if (r1.hasNext() == false) goto L8;
        r0.add(r1.next().a());
    L8:
        ArrayList r2 = new ArrayList(r4);
        List<com.android.volley.e> r6 = r5.h;
        if (r6 == null) goto L19;
        if (r6.isEmpty() == true) goto L26;
        Iterator<com.android.volley.e> r7 = r5.h.iterator();
    L14:
        if (r7.hasNext() == false) goto L26;
        com.android.volley.e r8 = r7.next();
        if (r0.contains(r8.a()) == true) goto L14;
        r2.add(r8);
    L26:
        return r2;
    L19:
        if (r5.g.isEmpty() == true) goto L26;
        Iterator<Map.Entry<String, String>> r9 = r5.g.entrySet().iterator();
    L22:
        if (r9.hasNext() == false) goto L26;
        Map.Entry<String, String> r10 = r9.next();
        if (r0.contains(r10.getKey()) == true) goto L22;
        r2.add(new com.android.volley.e(r10.getKey(), r10.getValue()));
        goto L22
    }

    static String b(long r2) {
        return d("EEE, dd MMM yyyy HH:mm:ss 'GMT'").format(new Date(r2));
    }

    static Map<String, String> c(com.android.volley.a.C0104a r5) {
        if (r5 == null) goto L4;
        HashMap r0 = new HashMap();
        String r1 = r5.b;
        if (r1 == null) goto L8;
        r0.put("If-None-Match", r1);
    L8:
        long r2 = r5.d;
        if (r2 <= 0) goto L11;
        r0.put("If-Modified-Since", b(r2));
    L11:
        return r0;
    L4:
        return Collections.emptyMap();
    }

    private static SimpleDateFormat d(String r2) {
        SimpleDateFormat r0 = new SimpleDateFormat(r2, Locale.US);
        r0.setTimeZone(TimeZone.getTimeZone("GMT"));
        return r0;
    }

    @Nullable
    public static com.android.volley.a.C0104a e(com.android.volley.h r17) {
        long r1 = System.currentTimeMillis();
        Map<String, String> r3 = r17.c;
        if (r3 != null) goto L5;
        return null;
    L5:
        String r5 = r3.get("Date");
        if (r5 == null) goto L8;
        long r8 = h(r5);
    L9:
        String r6 = r3.get("Cache-Control");
        int r11 = 0;
        if (r6 == null) goto L37;
        String[] r7 = r6.split(",", 0);
        int r12 = 0;
        long r13 = 0;
        long r15 = 0;
    L13:
        if (r11 >= r7.length) goto L36;
        String r10 = r7[r11].trim();
        if (r10.equals("no-cache") == true) goto L35;
        if (r10.equals("no-store") == true) goto L35;
        if (r10.startsWith("max-age=") == false) goto L25;
        r13 = Long.parseLong(r10.substring(8));     // Catch: Exception -> L61
    L34:
        r11 = r11 + 1;
        goto L13
    L25:
        if (r10.startsWith("stale-while-revalidate=") == false) goto L30;
        r15 = Long.parseLong(r10.substring(23));     // Catch: Exception -> L61
        goto L34
    L30:
        if (r10.equals("must-revalidate") == false) goto L32;
    L33:
        r12 = 1;
        goto L34
    L32:
        if (r10.equals("proxy-revalidate") == false) goto L34;
    L35:
        return null;
    L36:
        r11 = r12;
        boolean r14 = true;
    L38:
        String r4 = r3.get("Expires");
        if (r4 == null) goto L41;
        long r9 = h(r4);
    L42:
        String r16 = r3.get("Last-Modified");
        if (r16 == null) goto L45;
        long r18 = h(r16);
    L46:
        String r19 = r3.get("ETag");
        if (r14 == false) goto L53;
        long r2 = r1 + (r13 * 1000);
        if (r11 == 0) goto L51;
        long r110 = r2;
    L52:
        long r111 = r110;
    L59:
        com.android.volley.a.C0104a r20 = new com.android.volley.a.C0104a();
        r20.a = r17.b;
        r20.b = r19;
        r20.f = r2;
        r20.e = r111;
        r20.c = r8;
        r20.d = r18;
        r20.g = r3;
        r20.h = r17.d;
        return r20;
    L51:
        Long.signum(r15);
        r110 = (r15 * 1000) + r2;
        goto L52
    L53:
        r111 = 0;
        if (r8 > 0) goto L56;
    L58:
        r2 = 0;
        goto L59
    L56:
        if (r9 < r8) goto L58;
        r2 = r1 + (r9 - r8);
        r111 = r2;
        goto L59
    L45:
        r18 = 0;
        goto L46
    L41:
        r9 = 0;
        goto L42
    L37:
        r14 = false;
        r13 = 0;
        r15 = 0;
        goto L38
    L8:
        r8 = 0;
        goto L9
    }

    public static String f(@Nullable Map<String, String> r1) {
        return g(r1, "ISO-8859-1");
    }

    public static String g(@Nullable Map<String, String> r6, String r7) {
        if (r6 != null) goto L4;
        return r7;
    L4:
        String r8 = r6.get("Content-Type");
        if (r8 == null) goto L16;
        String[] r9 = r8.split(";", 0);
        int r2 = 1;
    L8:
        if (r2 >= r9.length) goto L16;
        String[] r3 = r9[r2].trim().split(ContainerUtils.KEY_VALUE_DELIMITER, 0);
        if (r3.length != 2) goto L15;
        if (r3[0].equals("charset") == false) goto L15;
        return r3[1];
    L15:
        r2 = r2 + 1;
    L16:
        return r7;
    }

    public static long h(String r5) {
        return d("EEE, dd MMM yyyy HH:mm:ss zzz").parse(r5).getTime();
    L4:
        e = move-exception;
        if ("0".equals(r5) == false) goto L8;
    L11:
        com.android.volley.l.e("Unable to parse dateStr: %s, falling back to 0", new Object[]{r5});
        return 0;
    L8:
        if ("-1".equals(r5) == true) goto L11;
        com.android.volley.l.d(e, "Unable to parse dateStr: %s, falling back to 0", new Object[]{r5});
        return 0;
    }

    static List<com.android.volley.e> i(Map<String, String> r4) {
        ArrayList r0 = new ArrayList(r4.size());
        Iterator<Map.Entry<String, String>> r5 = r4.entrySet().iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        Map.Entry<String, String> r1 = r5.next();
        r0.add(new com.android.volley.e(r1.getKey(), r1.getValue()));
        goto L4
    L6:
        return r0;
    }

    static Map<String, String> j(List<com.android.volley.e> r3) {
        TreeMap r0 = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        Iterator<com.android.volley.e> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        com.android.volley.e r1 = r4.next();
        r0.put(r1.a(), r1.b());
        goto L4
    L6:
        return r0;
    }
}
