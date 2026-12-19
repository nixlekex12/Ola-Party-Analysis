package com.iab.omid.library.bytedance2;

import com.iab.omid.library.bytedance2.utils.g;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
class c {
    private static final Pattern a = null;
    private static final Pattern b = null;
    private static final Pattern c = null;
    private static final Pattern d = null;
    private static final Pattern e = null;
    private static final Pattern f = null;
    private static final Pattern g = null;

    static {
        a = Pattern.compile("<(head)( [^>]*)?>", 2);
        b = Pattern.compile("<(head)( [^>]*)?/>", 2);
        c = Pattern.compile("<(body)( [^>]*?)?>", 2);
        d = Pattern.compile("<(body)( [^>]*?)?/>", 2);
        e = Pattern.compile("<(html)( [^>]*?)?>", 2);
        f = Pattern.compile("<(html)( [^>]*?)?/>", 2);
        g = Pattern.compile("<!DOCTYPE [^>]*>", 2);
    }

    static String a(String r3, String r4) {
        g.a(r3, "HTML is null or empty");
        int[][] r0 = a(r3);
        StringBuilder r2 = new StringBuilder((r3.length() + r4.length()) + 16);
        if (b(r3, r2, b, r4, r0) == false) goto L7;
        return r2.toString();
    L7:
        if (a(r3, r2, a, r4, r0) == false) goto L11;
        return r2.toString();
    L11:
        if (b(r3, r2, d, r4, r0) == false) goto L15;
        return r2.toString();
    L15:
        if (a(r3, r2, c, r4, r0) == false) goto L19;
        return r2.toString();
    L19:
        if (b(r3, r2, f, r4, r0) == false) goto L23;
        return r2.toString();
    L23:
        if (a(r3, r2, e, r4, r0) == false) goto L27;
        return r2.toString();
    L27:
        if (a(r3, r2, g, r4, r0) == false) goto L31;
        return r2.toString();
    L31:
        return r4 + r3;
    }

    private static boolean a(int r5, int[][] r6) {
        if (r6 == null) goto L12;
        int r1 = r6.length;
        int r2 = 0;
    L5:
        if (r2 >= r1) goto L12;
        int[] r3 = r6[r2];
        if (r5 < r3[0]) goto L11;
        if (r5 > r3[1]) goto L11;
        return true;
    L11:
        r2 = r2 + 1;
    L12:
        return false;
    }

    private static boolean a(String r3, StringBuilder r4, Pattern r5, String r6, int[][] r7) {
        Matcher r8 = r5.matcher(r3);
        int r1 = 0;
    L4:
        if (r8.find(r1) == false) goto L10;
        int r2 = r8.start();
        int r9 = r8.end();
        if (a(r2, r7) == false) goto L7;
        r1 = r9;
        goto L4
    L7:
        r4.append(r3.substring(0, r8.end()));
        r4.append(r6);
        r4.append(r3.substring(r8.end()));
        return true;
    L10:
        return false;
    }

    private static int[][] a(String r7) {
        ArrayList r0 = new ArrayList();
        int r1 = r7.length();
        int r3 = 0;
    L4:
        if (r3 >= r1) goto L12;
        int r4 = r7.indexOf("<!--", r3);
        if (r4 < 0) goto L11;
        int r5 = r7.indexOf("-->", r4);
        int[] r6 = new int[2];
        if (r5 >= 0) goto L9;
        r6[0] = r4;
        r6[1] = r1;
        r0.add(r6);
        goto L11
    L9:
        r6[0] = r4;
        r6[1] = r5;
        r0.add(r6);
        r3 = r5 + 3;
    L11:
        r3 = r1;
        goto L4
    L12:
        Class r2 = Integer.TYPE;
        return (int[][]) r0.toArray((int[][]) Array.newInstance(r2, new int[]{0, 2}));
    }

    static String b(String r2, String r3) {
        return a(r3, "<script type=\"text/javascript\">" + r2 + "</script>");
    }

    private static boolean b(String r3, StringBuilder r4, Pattern r5, String r6, int[][] r7) {
        Matcher r8 = r5.matcher(r3);
        int r1 = 0;
    L4:
        if (r8.find(r1) == false) goto L10;
        int r2 = r8.start();
        int r9 = r8.end();
        if (a(r2, r7) == false) goto L7;
        r1 = r9;
        goto L4
    L7:
        r4.append(r3.substring(0, r8.end() - 2));
        r4.append(">");
        r4.append(r6);
        r4.append("</");
        r4.append(r8.group(1));
        r4.append(">");
        r4.append(r3.substring(r8.end()));
        return true;
    L10:
        return false;
    }
}
