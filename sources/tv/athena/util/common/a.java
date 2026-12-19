package tv.athena.util.common;

import java.io.File;

/* JADX INFO: loaded from: classes12.dex */
public final class a {
    private static final String a = null;
    private static final char[] b = null;

    static {
        a = System.getProperty("line.separator");
        b = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    }

    public static boolean a(File r1) {
        if (r1 != null) goto L4;
    L11:
        return false;
    L4:
        if (r1.exists() == false) goto L9;
        if (r1.isDirectory() == false) goto L11;
    L10:
        return true;
    L9:
        if (r1.mkdirs() == false) goto L11;
        goto L10
    }

    public static boolean b(String r0) {
        return a(g(r0));
    }

    public static boolean c(File r1) {
        if (r1 != null) goto L6;
        return false;
    L6:
        if (r1.isDirectory() == false) goto L10;
        return e(r1);
    L10:
        return f(r1);
    }

    public static boolean d(String r0) {
        return c(g(r0));
    }

    public static boolean e(File r6) {
        if (r6 != null) goto L6;
        return false;
    L6:
        if (r6.exists() == true) goto L10;
        return true;
    L10:
        if (r6.isDirectory() == true) goto L12;
        return false;
    L12:
        File[] r1 = r6.listFiles();
        if (r1 == null) goto L30;
        if (r1.length == 0) goto L30;
        int r2 = r1.length;
        int r3 = 0;
    L17:
        if (r3 >= r2) goto L30;
        File r4 = r1[r3];
        if (r4.isFile() == false) goto L24;
        if (r4.delete() == true) goto L28;
        return false;
    L28:
        r3 = r3 + 1;
        goto L17
    L24:
        if (r4.isDirectory() == false) goto L28;
        if (e(r4) == true) goto L28;
        return false;
    L30:
        return r6.delete();
    }

    public static boolean f(File r1) {
        if (r1 != null) goto L4;
    L10:
        return false;
    L4:
        if (r1.exists() == true) goto L6;
    L9:
        return true;
    L6:
        if (r1.isFile() == false) goto L10;
        if (r1.delete() == false) goto L10;
        goto L9
    }

    public static File g(String r1) {
        if (j(r1) == false) goto L6;
        return null;
    L6:
        return new File(r1);
    }

    public static boolean h(File r0) {
        if (r0 != null) goto L4;
    L6:
        return false;
    L4:
        if (r0.exists() == false) goto L6;
        return true;
    }

    public static boolean i(String r0) {
        return h(g(r0));
    }

    private static boolean j(String r5) {
        if (r5 != null) goto L5;
        return true;
    L5:
        int r1 = r5.length();
        int r3 = 0;
    L6:
        if (r3 >= r1) goto L11;
        if (Character.isWhitespace(r5.charAt(r3)) == false) goto L9;
        r3 = r3 + 1;
        goto L6
    L9:
        return false;
    L11:
        return true;
    }
}
