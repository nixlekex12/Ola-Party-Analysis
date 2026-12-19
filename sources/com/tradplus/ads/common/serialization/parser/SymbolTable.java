package com.tradplus.ads.common.serialization.parser;

import com.tradplus.ads.common.serialization.JSON;

/* JADX INFO: loaded from: classes4.dex */
public class SymbolTable {
    private final int indexMask;
    private final String[] symbols;

    public SymbolTable(int r4) {
        this.indexMask = r4 - 1;
        this.symbols = new String[r4];
        addSymbol("$ref", 0, 4, 1185263);
        String r5 = JSON.DEFAULT_TYPE_KEY;
        addSymbol(r5, 0, r5.length(), JSON.DEFAULT_TYPE_KEY.hashCode());
    }

    public static int hash(char[] r3, int r4, int r5) {
        int r0 = 0;
        int r1 = 0;
    L3:
        if (r0 >= r5) goto L5;
        int r2 = r4 + 1;
        r1 = (r1 * 31) + r3[r4];
        r0 = r0 + 1;
        r4 = r2;
        goto L3
    L5:
        return r1;
    }

    private static String subString(String r2, int r3, int r4) {
        char[] r0 = new char[r4];
        r2.getChars(r3, r4 + r3, r0, 0);
        return new String(r0);
    }

    public String addSymbol(String r7, int r8, int r9, int r10) {
        return addSymbol(r7, r8, r9, r10, false);
    }

    public String addSymbol(String r4, int r5, int r6, int r7, boolean r8) {
        int r0 = this.indexMask & r7;
        String r1 = this.symbols[r0];
        if (r1 == null) goto L16;
        if (r7 == r1.hashCode()) goto L7;
    L11:
        String r9 = subString(r4, r5, r6);
        if (r8 == false) goto L14;
        this.symbols[r0] = r9;
    L14:
        return r9;
    L7:
        if (r6 != r1.length()) goto L11;
        if (r4.startsWith(r1, r5) == false) goto L11;
        return r1;
    L16:
        if (r6 == r4.length()) goto L19;
        r4 = subString(r4, r5, r6);
    L19:
        String r10 = r4.intern();
        this.symbols[r0] = r10;
        return r10;
    }

    public String addSymbol(char[] r2, int r3, int r4) {
        return addSymbol(r2, r3, r4, hash(r2, r3, r4));
    }

    public String addSymbol(char[] r5, int r6, int r7, int r8) {
        int r0 = this.indexMask & r8;
        String r1 = this.symbols[r0];
        if (r1 == null) goto L19;
        boolean r2 = false;
        if (r8 == r1.hashCode()) goto L7;
    L15:
        if (r2 == false) goto L18;
        return r1;
    L18:
        return new String(r5, r6, r7);
    L7:
        if (r7 != r1.length()) goto L15;
        int r9 = 0;
    L9:
        if (r9 >= r7) goto L14;
        if (r5[r6 + r9] != r1.charAt(r9)) goto L15;
        r9 = r9 + 1;
        goto L9
    L14:
        r2 = true;
        goto L15
    L19:
        String r10 = new String(r5, r6, r7).intern();
        this.symbols[r0] = r10;
        return r10;
    }
}
