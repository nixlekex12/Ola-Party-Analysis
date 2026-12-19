package org.apache.commons.lang3;

/* JADX INFO: loaded from: classes10.dex */
public class b {
    static boolean a(CharSequence r7, boolean r8, int r9, CharSequence r10, int r11, int r12) {
        if ((r7 instanceof String) == false) goto L8;
        if ((r10 instanceof String) == false) goto L8;
        return ((String) r7).regionMatches(r8, r9, (String) r10, r11, r12);
    L8:
        int r0 = r12 - 1;
        if (r12 <= 0) goto L22;
        int r13 = r9 + 1;
        char r14 = r7.charAt(r9);
        int r1 = r11 + 1;
        char r15 = r10.charAt(r11);
        if (r14 == r15) goto L21;
        if (r8 == false) goto L15;
        if (Character.toUpperCase(r14) == Character.toUpperCase(r15)) goto L21;
        if (Character.toLowerCase(r14) == Character.toLowerCase(r15)) goto L21;
        return false;
    L15:
        return false;
    L21:
        r9 = r13;
        r12 = r0;
        r11 = r1;
        goto L8
    L22:
        return true;
    }
}
