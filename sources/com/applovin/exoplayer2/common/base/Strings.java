package com.applovin.exoplayer2.common.base;

import java.util.logging.Level;
import java.util.logging.Logger;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
public final class Strings {
    private Strings() {
    }

    public static String commonPrefix(CharSequence r5, CharSequence r6) {
        Preconditions.checkNotNull(r5);
        Preconditions.checkNotNull(r6);
        int r0 = Math.min(r5.length(), r6.length());
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L7;
        if (r5.charAt(r2) != r6.charAt(r2)) goto L7;
        r2 = r2 + 1;
    L7:
        int r1 = r2 - 1;
        if (validSurrogatePairAt(r5, r1) == false) goto L10;
    L11:
        r2 = r2 - 1;
    L13:
        return r5.subSequence(0, r2).toString();
    L10:
        if (validSurrogatePairAt(r6, r1) == false) goto L13;
        goto L11
    }

    public static String commonSuffix(CharSequence r4, CharSequence r5) {
        Preconditions.checkNotNull(r4);
        Preconditions.checkNotNull(r5);
        int r0 = Math.min(r4.length(), r5.length());
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L8;
        if (r4.charAt((r4.length() - r1) - 1) != r5.charAt((r5.length() - r1) - 1)) goto L8;
        r1 = r1 + 1;
    L8:
        if (validSurrogatePairAt(r4, (r4.length() - r1) - 1) == false) goto L10;
    L11:
        r1 = r1 - 1;
    L13:
        return r4.subSequence(r4.length() - r1, r4.length()).toString();
    L10:
        if (validSurrogatePairAt(r5, (r5.length() - r1) - 1) == false) goto L13;
        goto L11
    }

    public static String lenientFormat(@NullableDecl String r6, @NullableDecl Object... r7) {
        String r8 = String.valueOf(r6);
        int r0 = 0;
        if (r7 != null) goto L5;
        r7 = new Object[]{"(Object[])null"};
    L9:
        StringBuilder r1 = new StringBuilder(r8.length() + (r7.length * 16));
        int r2 = 0;
    L11:
        if (r0 >= r7.length) goto L16;
        int r3 = r8.indexOf("%s", r2);
        if (r3 == (-1)) goto L16;
        r1.append(r8, r2, r3);
        r1.append(r7[r0]);
        r2 = r3 + 2;
        r0 = r0 + 1;
    L16:
        r1.append(r8, r2, r8.length());
        if (r0 >= r7.length) goto L24;
        r1.append(" [");
        int r9 = r0 + 1;
        r1.append(r7[r0]);
    L20:
        if (r9 >= r7.length) goto L22;
        r1.append(", ");
        r1.append(r7[r9]);
        r9 = r9 + 1;
        goto L20
    L22:
        r1.append(']');
    L24:
        return r1.toString();
    L5:
        int r4 = 0;
    L7:
        if (r4 >= r7.length) goto L9;
        r7[r4] = lenientToString(r7[r4]);
        r4 = r4 + 1;
        goto L7
    }

    private static String lenientToString(@NullableDecl Object r5) {
        return String.valueOf(r5);
    L4:
        e = move-exception;
        String r6 = r5.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(r5));
        Logger.getLogger("com.applovin.exoplayer2.common.base.Strings").log(Level.WARNING, "Exception during lenientFormat for " + r6, e);
        return "<" + r6 + " threw " + e.getClass().getName() + ">";
    }

    public static String padEnd(String r1, int r2, char r3) {
        Preconditions.checkNotNull(r1);
        if (r1.length() < r2) goto L5;
        return r1;
    L5:
        StringBuilder r0 = new StringBuilder(r2);
        r0.append(r1);
        int r4 = r1.length();
    L6:
        if (r4 >= r2) goto L9;
        r0.append(r3);
        r4 = r4 + 1;
        goto L6
    L9:
        return r0.toString();
    }

    public static String padStart(String r2, int r3, char r4) {
        Preconditions.checkNotNull(r2);
        if (r2.length() < r3) goto L5;
        return r2;
    L5:
        StringBuilder r0 = new StringBuilder(r3);
        int r1 = r2.length();
    L6:
        if (r1 >= r3) goto L8;
        r0.append(r4);
        r1 = r1 + 1;
        goto L6
    L8:
        r0.append(r2);
        return r0.toString();
    }

    public static String repeat(String r7, int r8) {
        Preconditions.checkNotNull(r7);
        boolean r0 = true;
        if (r8 > 1) goto L11;
        if (r8 >= 0) goto L7;
        r0 = false;
    L7:
        Preconditions.checkArgument(r0, "invalid count: %s", r8);
        if (r8 != 0) goto L22;
        return "";
    L22:
        return r7;
    L11:
        int r1 = r7.length();
        long r2 = ((long) r1) * ((long) r8);
        int r9 = (int) r2;
        if (r9 != r2) goto L20;
        char[] r3 = new char[r9];
        r7.getChars(0, r1, r3, 0);
    L14:
        int r10 = r9 - r1;
        if (r1 >= r10) goto L17;
        System.arraycopy(r3, 0, r3, r1, r1);
        r1 = r1 << 1;
        goto L14
    L17:
        System.arraycopy(r3, 0, r3, r1, r10);
        return new String(r3);
    L20:
        throw new ArrayIndexOutOfBoundsException("Required array size too large: " + r2);
    }

    static boolean validSurrogatePairAt(CharSequence r2, int r3) {
        if (r3 >= 0) goto L5;
    L11:
        return false;
    L5:
        if (r3 > (r2.length() - 2)) goto L11;
        if (Character.isHighSurrogate(r2.charAt(r3)) == false) goto L11;
        if (Character.isLowSurrogate(r2.charAt(r3 + 1)) == false) goto L11;
        return true;
    }
}
