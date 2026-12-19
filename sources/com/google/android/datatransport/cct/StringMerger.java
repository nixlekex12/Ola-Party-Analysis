package com.google.android.datatransport.cct;

/* JADX INFO: loaded from: classes2.dex */
public final class StringMerger {
    public StringMerger() {
    }

    static String mergeStrings(String r3, String r4) {
        int r0 = r3.length() - r4.length();
        if (r0 < 0) goto L16;
        if (r0 > 1) goto L16;
        StringBuilder r1 = new StringBuilder(r3.length() + r4.length());
        int r2 = 0;
    L8:
        if (r2 >= r3.length()) goto L14;
        r1.append(r3.charAt(r2));
        if (r4.length() <= r2) goto L12;
        r1.append(r4.charAt(r2));
    L12:
        r2 = r2 + 1;
        goto L8
    L14:
        return r1.toString();
    L16:
        throw new IllegalArgumentException("Invalid input received");
    }
}
