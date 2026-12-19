package org.jsoup.internal;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Stack;
import okio.Segment;

/* JADX INFO: loaded from: classes12.dex */
public final class b {
    static final String[] a = null;
    private static final Stack<StringBuilder> b = null;

    static {
        a = new String[]{"", " ", "  ", "   ", "    ", "     ", "      ", "       ", "        ", "         ", "          ", "           ", "            ", "             ", "              ", "               ", "                ", "                 ", "                  ", "                   ", "                    "};
        b = new Stack();
    }

    public static void a(StringBuilder r8, String r9, boolean r10) {
        int r0 = r9.length();
        int r2 = 0;
        boolean r3 = false;
        boolean r4 = false;
    L3:
        if (r2 >= r0) goto L15;
        int r5 = r9.codePointAt(r2);
        if (e(r5) == false) goto L12;
        if (r10 == false) goto L8;
        if (r3 == true) goto L8;
    L14:
        r2 = r2 + Character.charCount(r5);
    L8:
        if (r4 == true) goto L14;
        r8.append(' ');
        r4 = true;
        goto L14
    L12:
        if (g(r5) == true) goto L14;
        r8.appendCodePoint(r5);
        r3 = true;
        r4 = false;
        goto L14
    }

    public static StringBuilder b() {
        Stack<StringBuilder> r0 = b;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (r0.empty() == false) goto L7;
        StringBuilder r1 = new StringBuilder(Segment.SIZE);     // Catch: Throwable -> L10
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1;
    L7:
        r1 = r0.pop();     // Catch: Throwable -> L10
        goto L8
    }

    public static boolean c(String r4, String... r5) {
        int r0 = r5.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L9;
        if (r5[r2].equals(r4) == true) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    public static boolean d(String r0, String[] r1) {
        if (Arrays.binarySearch(r1, r0) < 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean e(int r1) {
        if (r1 != 32) goto L5;
    L16:
        return true;
    L5:
        if (r1 == 9) goto L16;
        if (r1 == 10) goto L16;
        if (r1 == 12) goto L16;
        if (r1 == 13) goto L16;
        if (r1 == 160) goto L16;
        return false;
    }

    public static boolean f(String r5) {
        if (r5 != null) goto L5;
    L13:
        return true;
    L5:
        if (r5.length() == 0) goto L13;
        int r1 = r5.length();
        int r3 = 0;
    L8:
        if (r3 >= r1) goto L13;
        if (i(r5.codePointAt(r3)) == false) goto L11;
        r3 = r3 + 1;
        goto L8
    L11:
        return false;
    }

    public static boolean g(int r1) {
        if (r1 != 8203) goto L5;
    L8:
        return true;
    L5:
        if (r1 == 173) goto L8;
        return false;
    }

    public static boolean h(String r4) {
        if (r4 != null) goto L5;
    L15:
        return false;
    L5:
        if (r4.length() == 0) goto L15;
        int r1 = r4.length();
        int r2 = 0;
    L8:
        if (r2 >= r1) goto L13;
        if (Character.isDigit(r4.codePointAt(r2)) == false) goto L11;
        r2 = r2 + 1;
        goto L8
    L11:
        return false;
    L13:
        return true;
    }

    public static boolean i(int r1) {
        if (r1 != 32) goto L5;
    L14:
        return true;
    L5:
        if (r1 == 9) goto L14;
        if (r1 == 10) goto L14;
        if (r1 == 12) goto L14;
        if (r1 == 13) goto L14;
        return false;
    }

    public static String j(Collection r0, String r1) {
        return k(r0.iterator(), r1);
    }

    public static String k(Iterator r2, String r3) {
        if (r2.hasNext() == true) goto L6;
        return "";
    L6:
        String r0 = r2.next().toString();
        if (r2.hasNext() == true) goto L9;
        return r0;
    L9:
        StringBuilder r1 = b();
        r1.append(r0);
    L11:
        if (r2.hasNext() == false) goto L14;
        r1.append(r3);
        r1.append(r2.next());
        goto L11
    L14:
        return m(r1);
    }

    public static String l(int r3) {
        if (r3 < 0) goto L13;
        String[] r0 = a;
        if (r3 < r0.length) goto L6;
        char[] r1 = new char[r3];
        int r2 = 0;
    L8:
        if (r2 >= r3) goto L11;
        r1[r2] = ' ';
        r2 = r2 + 1;
        goto L8
    L11:
        return String.valueOf(r1);
    L6:
        return r0[r3];
    L13:
        throw new IllegalArgumentException("width must be > 0");
    }

    public static String m(StringBuilder r4) {
        org.jsoup.helper.a.i(r4);
        String r0 = r4.toString();
        if (r4.length() <= 8192) goto L5;
        r4 = new StringBuilder(Segment.SIZE);
    L6:
        Stack<StringBuilder> r1 = b;
        monitor-enter(r1);
        r1.push(r4);     // Catch: Throwable -> L14
    L9:
        Stack<StringBuilder> r5 = b;     // Catch: Throwable -> L14
        if (r5.size() <= 8) goto L12;
        r5.pop();     // Catch: Throwable -> L14
        goto L9
    L12:
        monitor-exit(r1);     // Catch: Throwable -> L14
        return r0;
    L14:
        th = move-exception;
        throw th;
    L5:
        r4.delete(0, r4.length());
        goto L6
    }

    public static String n(String r1, String r2) {
        goto L6
    L4:
        return o(new URL(r1), r2).toExternalForm();
    L7:
        return "";
    L6:
        return new URL(r2).toExternalForm();
    }

    public static URL o(URL r6, String r7) throws MalformedURLException {
        if (r7.startsWith("?") == false) goto L6;
        r7 = r6.getPath() + r7;
    L6:
        if (r7.indexOf(46) != 0) goto L11;
        if (r6.getFile().indexOf(47) == 0) goto L11;
        r6 = new URL(r6.getProtocol(), r6.getHost(), r6.getPort(), "/" + r6.getFile());
    L11:
        return new URL(r6, r7);
    }
}
