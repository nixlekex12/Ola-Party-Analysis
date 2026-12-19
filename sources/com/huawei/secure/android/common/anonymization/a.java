package com.huawei.secure.android.common.anonymization;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    public a() {
    }

    public static int a(String r2, char r3, int r4) {
        int r0 = r2.length() - 1;
    L3:
        if (r0 < 0) goto L10;
        if (r2.charAt(r0) != r3) goto L9;
        r4 = r4 - 1;
        if (r4 <= 0) goto L10;
    L9:
        r0 = r0 - 1;
    L10:
        return r0;
    }

    public static String a(String r2, char r3) {
        if (r2 != null) goto L4;
        return "";
    L4:
        if (r2.length() <= 0) goto L14;
        int r4 = r2.length();
        char[] r0 = new char[r4];
        int r1 = 0;
    L7:
        if (r1 >= r4) goto L10;
        r0[r1] = r3;
        r1 = r1 + 1;
        goto L7
    L10:
        return new String(r0);
    L14:
        return "";
    }

    public static String a(String r5, String r6, String r7) {
        if (r5 != null) goto L4;
    L24:
        return r5;
    L4:
        if (r5.length() <= 0) goto L24;
        if (r6.length() <= 0) goto L24;
        if (r7.length() <= 0) goto L24;
        char[] r0 = r5.toCharArray();
        char[] r8 = new char[r5.length()];
        char r1 = r7.charAt(r7.length() - 1);
        int r2 = 0;
    L12:
        if (r2 >= r0.length) goto L23;
        char r3 = r0[r2];
        int r4 = r6.lastIndexOf(r3);
        if (r4 >= 0) goto L17;
        r8[r2] = r3;
    L21:
        r2 = r2 + 1;
        goto L12
    L17:
        if (r4 < r7.length()) goto L19;
        char r9 = r1;
    L20:
        r8[r2] = r9;
        goto L21
    L19:
        r9 = r7.charAt(r4);
        goto L20
    L23:
        return new String(r8);
    }

    public static String a(String r3, String... r4) {
        if (r4 != null) goto L4;
        return "";
    L4:
        if (r4.length <= 0) goto L20;
        StringBuilder r0 = new StringBuilder(r4[0]);
        int r1 = 1;
    L8:
        if (r1 >= r4.length) goto L14;
        if (r4[r1] == null) goto L12;
        r0.append(r3);
        r0.append(r4[r1]);
    L12:
        r1 = r1 + 1;
        goto L8
    L14:
        return r0.toString();
    L20:
        return "";
    }

    public static String a(String[] r2, int r3) {
        if (r2 != null) goto L5;
    L13:
        return "";
    L5:
        if (r2.length <= 0) goto L13;
        if (r3 < 0) goto L13;
        if (r3 >= r2.length) goto L13;
        return r2[r3];
    }

    public static String[] a(String r5, int r6) {
        if (r5 != null) goto L7;
        return new String[]{"", ""};
    L7:
        if (r6 < 0) goto L14;
        if (r6 > r5.length()) goto L14;
        return new String[]{r5.substring(0, r6), r5.substring(r6)};
    L14:
        return new String[]{r5, ""};
    }

    public static String[] a(String r2, int r3, int r4) {
        String[] r5 = a(r2, r3);
        return b(a(r5, 0), a(a(r5, 1), r4 - r3));
    }

    public static String[] a(String r2, int r3, int r4, int r5) {
        String[] r6 = a(r2, r3);
        return b(a(r6, 0), a(a(r6, 1), r4 - r3, r5 - r3));
    }

    public static String[] a(String r8, int... r9) {
        if (r8 != null) goto L6;
        return new String[]{""};
    L6:
        if (r8.length() <= 1) goto L20;
        if (r9.length <= 0) goto L20;
        if (r9.length <= 1) goto L13;
        int r0 = r9[0];
        int r3 = r9.length - 1;
        int[] r4 = new int[r3];
        int r5 = 0;
    L15:
        if (r5 >= r3) goto L17;
        int r6 = r5 + 1;
        r4[r5] = r9[r6] - r0;
        r5 = r6;
        goto L15
    L17:
        String[] r10 = a(r8, r0);
        return b(a(r10, 0), a(a(r10, 1), r4));
    L13:
        return a(r8, r9[0]);
    L20:
        return new String[]{r8};
    }

    public static String[] a(String[] r2, String r3) {
        return a(r2, new String[]{r3});
    }

    public static String[] a(String[] r3, String[] r4) {
        if (r3.length > 0) goto L10;
        if (r4.length <= 0) goto L7;
        return r4;
    L7:
        return new String[0];
    L10:
        if (r4.length > 0) goto L12;
        return r3;
    L12:
        String[] r0 = new String[r3.length + r4.length];
        System.arraycopy(r3, 0, r0, 0, r3.length);
        System.arraycopy(r4, 0, r0, r3.length, r4.length);
        return r0;
    }

    public static String[] b(String r8, char r9) {
        if (r8 != null) goto L7;
        return new String[0];
    L7:
        if (r8.length() <= 0) goto L9;
        int r1 = 0;
        int r3 = 1;
    L12:
        if (r1 >= r8.length()) goto L17;
        if (r8.charAt(r1) != r9) goto L16;
        r3 = r3 + 1;
    L16:
        r1 = r1 + 1;
        goto L12
    L17:
        if (r3 <= 1) goto L19;
        String[] r2 = new String[r3];
        StringBuilder r4 = new StringBuilder(r8.length());
        int r5 = 0;
        int r6 = 0;
    L22:
        if (r5 >= r8.length()) goto L29;
        if (r6 >= r3) goto L29;
        char r7 = r8.charAt(r5);
        if (r7 != r9) goto L27;
        r2[r6] = r4.toString();
        r4.setLength(0);
        r6 = r6 + 1;
    L28:
        r5 = r5 + 1;
        goto L22
    L27:
        r4.append(r7);
    L29:
        r2[r6] = r4.toString();
        return r2;
    L19:
        return new String[]{r8};
    L9:
        return new String[]{r8};
    }

    public static String[] b(String r2, String[] r3) {
        return a(new String[]{r2}, r3);
    }
}
