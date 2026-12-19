package com.applovin.exoplayer2.common.base;

/* JADX INFO: loaded from: classes.dex */
public final class Ascii {
    private Ascii() {
    }

    public static boolean equalsIgnoreCase(CharSequence r7, CharSequence r8) {
        int r0 = r7.length();
        if (r7 != r8) goto L6;
        return true;
    L6:
        if (r0 == r8.length()) goto L8;
        return false;
    L8:
        int r2 = 0;
    L9:
        if (r2 >= r0) goto L19;
        char r4 = r7.charAt(r2);
        char r5 = r8.charAt(r2);
        if (r4 == r5) goto L17;
        int r6 = getAlphaIndex(r4);
        if (r6 >= 26) goto L18;
        if (r6 == getAlphaIndex(r5)) goto L17;
    L18:
        return false;
    L17:
        r2 = r2 + 1;
        goto L9
    L19:
        return true;
    }

    private static int getAlphaIndex(char r0) {
        return (char) ((r0 | ' ') - 97);
    }

    public static boolean isLowerCase(char r1) {
        if (r1 >= 'a') goto L5;
    L7:
        return false;
    L5:
        if (r1 > 'z') goto L7;
        return true;
    }

    public static boolean isUpperCase(char r1) {
        if (r1 >= 'A') goto L5;
    L7:
        return false;
    L5:
        if (r1 > 'Z') goto L7;
        return true;
    }

    public static char toLowerCase(char r1) {
        if (isUpperCase(r1) == true) goto L5;
        return r1;
    L5:
        return (char) (r1 ^ ' ');
    }

    public static String toLowerCase(CharSequence r4) {
        if ((r4 instanceof String) == true) goto L5;
        int r0 = r4.length();
        char[] r1 = new char[r0];
        int r2 = 0;
    L7:
        if (r2 >= r0) goto L10;
        r1[r2] = toLowerCase(r4.charAt(r2));
        r2 = r2 + 1;
        goto L7
    L10:
        return String.valueOf(r1);
    L5:
        return toLowerCase((String) r4);
    }

    public static String toLowerCase(String r4) {
        int r0 = r4.length();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L15;
        if (isUpperCase(r4.charAt(r1)) == true) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        char[] r5 = r4.toCharArray();
    L7:
        if (r1 >= r0) goto L13;
        char r2 = r5[r1];
        if (isUpperCase(r2) == false) goto L11;
        r5[r1] = (char) (r2 ^ ' ');
    L11:
        r1 = r1 + 1;
        goto L7
    L13:
        return String.valueOf(r5);
    L15:
        return r4;
    }

    public static char toUpperCase(char r1) {
        if (isLowerCase(r1) == true) goto L5;
        return r1;
    L5:
        return (char) (r1 ^ ' ');
    }

    public static String toUpperCase(CharSequence r4) {
        if ((r4 instanceof String) == true) goto L5;
        int r0 = r4.length();
        char[] r1 = new char[r0];
        int r2 = 0;
    L7:
        if (r2 >= r0) goto L10;
        r1[r2] = toUpperCase(r4.charAt(r2));
        r2 = r2 + 1;
        goto L7
    L10:
        return String.valueOf(r1);
    L5:
        return toUpperCase((String) r4);
    }

    public static String toUpperCase(String r4) {
        int r0 = r4.length();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L15;
        if (isLowerCase(r4.charAt(r1)) == true) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        char[] r5 = r4.toCharArray();
    L7:
        if (r1 >= r0) goto L13;
        char r2 = r5[r1];
        if (isLowerCase(r2) == false) goto L11;
        r5[r1] = (char) (r2 ^ ' ');
    L11:
        r1 = r1 + 1;
        goto L7
    L13:
        return String.valueOf(r5);
    L15:
        return r4;
    }

    public static String truncate(CharSequence r5, int r6, String r7) {
        Preconditions.checkNotNull(r5);
        int r0 = r6 - r7.length();
        if (r0 < 0) goto L5;
        boolean r2 = true;
    L6:
        Preconditions.checkArgument(r2, "maxLength (%s) must be >= length of the truncation indicator (%s)", r6, r7.length());
        int r3 = r5.length();
        CharSequence r8 = r5;
        if (r3 > r6) goto L11;
        String r9 = r5.toString();
        int r4 = r9.length();
        r8 = r9;
        if (r4 > r6) goto L11;
        return r9;
    L11:
        StringBuilder r10 = new StringBuilder(r6);
        r10.append(r8, 0, r0);
        r10.append(r7);
        return r10.toString();
    L5:
        r2 = false;
        goto L6
    }
}
