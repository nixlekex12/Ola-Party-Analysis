package com.yy.base.utils;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class t1 {
    public static volatile a a;

    public interface a {
        boolean a(String r1);

        String b(String r1, String r2);

        String c(String r1);

        List<String> d();

        String e(String r1);

        String f(String r1, String r2);

        String g(String r1);

        boolean isOurHost(String r1);

        String replaceUrl(String r1);
    }

    static {
    }

    public static String a(String r1, String r2, String r3) {
        Uri.Builder r0 = Uri.parse(r1).buildUpon();     // Catch: Exception -> L4
        r0.appendQueryParameter(r2, r3);     // Catch: Exception -> L4
        return r0.toString();
    L4:
        e = move-exception;
        com.yy.base.a.d("URLUtils", e);
        return r1;
    }

    public static String b(String r3, Map<String, String> r4) {
        if (r.g(r4) == false) goto L14;
        return r3;
    L14:
        Uri.Builder r0 = Uri.parse(r3).buildUpon();     // Catch: Exception -> L11
        Iterator<Map.Entry<String, String>> r5 = r4.entrySet().iterator();     // Catch: Exception -> L11
    L7:
        if (r5.hasNext() == false) goto L9;
        Map.Entry<String, String> r1 = r5.next();     // Catch: Exception -> L11
        r0.appendQueryParameter(r1.getKey(), r1.getValue());     // Catch: Exception -> L11
        goto L7
    L9:
        return r0.toString();
    L11:
        e = move-exception;
        com.yy.base.a.d("URLUtils", e);
        return r3;
    }

    public static String c(String r0) {
        return Uri.encode(r0);
    }

    public static String d(@Nullable String r2) {
        int r0 = r2.indexOf("?");     // Catch: URISyntaxException -> L7
        if (r0 <= 0) goto L5;
        r2 = r2.substring(0, r0);     // Catch: URISyntaxException -> L7
    L5:
        URI r1 = new URI(r2);     // Catch: URISyntaxException -> L7
    L9:
        if (r1 != null) goto L11;
        return "";
    L11:
        if (r1.getHost() != null) goto L13;
        return "";
    L13:
        return r1.getHost();
    L7:
        e = move-exception;
        e.printStackTrace();
        r1 = null;
        goto L9
    }

    public static List<String> e() {
        if (a == null) goto L7;
        return a.d();
    L7:
        return new ArrayList();
    }

    public static boolean f(String r2) {
        if (p1.E(r2) == false) goto L5;
        return false;
    L5:
        Uri r3 = Uri.parse(r2);
        if (r3 != null) goto L8;
        return false;
    L8:
        if (p1.n(r3.getScheme(), "http") == false) goto L12;
        return true;
    L12:
        return false;
    }

    public static boolean g(String r2) {
        if (p1.E(r2) == false) goto L5;
        return false;
    L5:
        Uri r3 = Uri.parse(r2);
        if (r3 != null) goto L8;
        return false;
    L8:
        if (p1.n(r3.getScheme(), "https") == false) goto L12;
        return true;
    L12:
        return false;
    }

    public static boolean h(String r2) {
        if (p1.E(r2) == false) goto L5;
        return false;
    L5:
        a r0 = a;
        if (r0 != null) goto L9;
        return false;
    L9:
        return r0.isOurHost(r2);
    }

    public static boolean i(String r1) {
        if (a != null) goto L5;
        return true;
    L5:
        return a.a(r1);
    }

    public static String j(String r1) {
        if (a != null) goto L5;
        return r1;
    L5:
        return a.g(r1);
    }

    public static String k(String r1) {
        if (a != null) goto L5;
        return r1;
    L5:
        return a.e(r1);
    }

    public static String l(String r1) {
        if (a != null) goto L5;
        return r1;
    L5:
        return a.c(r1);
    }

    public static String m(String r1, String r2) {
        if (a != null) goto L5;
        return r1;
    L5:
        return a.b(r1, r2);
    }

    public static String n(String r2) {
        if (p1.G(r2) == true) goto L5;
        return r2;
    L5:
        return r2.replaceFirst("http://", "https://");
    }

    public static String o(String r2) {
        if (p1.G(r2) == true) goto L5;
        return r2;
    L5:
        return r2.replaceFirst("https://", "http://");
    }

    public static String p(String r1) {
        if (a != null) goto L5;
        return r1;
    L5:
        return a.replaceUrl(r1);
    }

    public static String q(String r1, String r2) {
        if (a != null) goto L5;
        return r1;
    L5:
        return a.f(r1, r2);
    }

    public static void r(a r0) {
        a = r0;
    }

    public static String s(String r3) {
        return URLDecoder.decode(r3, "UTF-8");
    L4:
        e = move-exception;
        com.yy.base.a.c("URLUtils", "urlEncoderEncode", new Object[]{e});
        return r3;
    }

    public static String t(String r3) {
        return URLEncoder.encode(r3, "UTF-8");
    L4:
        e = move-exception;
        com.yy.base.a.c("URLUtils", "urlEncoderEncode", new Object[]{e});
        return r3;
    }
}
