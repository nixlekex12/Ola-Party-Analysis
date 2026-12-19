package com.bykv.vk.openvk.preload.a.b;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    private static final int a = 0;

    static {
        String r0 = System.getProperty("java.version");
        int r1 = a(r0);
        if (r1 != (-1)) goto L5;
        r1 = b(r0);
    L5:
        if (r1 != (-1)) goto L7;
        r1 = 6;
    L7:
        a = r1;
    }

    public static int a() {
        return a;
    }

    private static int a(String r3) {
        String[] r4 = r3.split("[._]");     // Catch: NumberFormatException -> L9
        int r0 = Integer.parseInt(r4[0]);     // Catch: NumberFormatException -> L9
        if (r0 == 1) goto L5;
    L8:
        return r0;
    L5:
        if (r4.length <= 1) goto L8;
        return Integer.parseInt(r4[1]);
    L9:
        return -1;
    }

    private static int b(String r4) {
        StringBuilder r0 = new StringBuilder();     // Catch: NumberFormatException -> L10
        int r1 = 0;
    L4:
        if (r1 >= r4.length()) goto L8;
        char r2 = r4.charAt(r1);     // Catch: NumberFormatException -> L10
        if (Character.isDigit(r2) == false) goto L8;
        r0.append(r2);     // Catch: NumberFormatException -> L10
        r1 = r1 + 1;     // Catch: NumberFormatException -> L10
    L8:
        return Integer.parseInt(r0.toString());
    L10:
        return -1;
    }

    public static boolean b() {
        if (a < 9) goto L6;
        return true;
    L6:
        return false;
    }
}
