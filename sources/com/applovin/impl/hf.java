package com.applovin.impl;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class hf {
    public final long a;
    public final List b;

    public static final class a {
        public final String a;
        public final String b;
        public final long c;
        public final long d;

        public a(String r1, String r2, long r3, long r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r5;
        }
    }

    public hf(long r1, List r3) {
        this.a = r1;
        this.b = r3;
    }

    public Cif a(long r24) {
        if (this.b.size() >= 2) goto L5;
        return null;
    L5:
        int r1 = this.b.size() - 1;
        long r6 = r24;
        long r9 = -1;
        long r11 = -1;
        long r15 = -1;
        long r17 = -1;
        boolean r8 = false;
    L6:
        if (r1 < 0) goto L20;
        a r13 = (a) this.b.get(r1);
        boolean r3 = "video/mp4".equals(r13.a) | r8;
        if (r1 != 0) goto L10;
        long r14 = r6 - r13.d;
        r6 = 0;
    L11:
        if (r3 == true) goto L13;
    L15:
        r8 = r3;
    L16:
        if (r1 != 0) goto L18;
        r9 = r6;
        r11 = r14;
    L18:
        r1 = r1 - 1;
        goto L6
    L13:
        if (r6 == r14) goto L15;
        r17 = r14 - r6;
        r15 = r6;
        r8 = false;
        goto L16
    L10:
        long r21 = r6;
        r6 = r6 - r13.c;
        r14 = r21;
        goto L11
    L20:
        if (r15 != (-1)) goto L22;
    L30:
        return null;
    L22:
        if (r17 == (-1)) goto L30;
        if (r9 == (-1)) goto L30;
        if (r11 == (-1)) goto L30;
        return new Cif(r9, r11, this.a, r15, r17);
    }
}
