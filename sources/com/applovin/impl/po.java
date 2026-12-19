package com.applovin.impl;

import android.os.Bundle;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class po implements m2 {
    public static final m2.a d = null;
    public final int a;
    private final d9[] b;
    private int c;

    static {
        d = new r20();
    }

    public po(d9... r2) {
        if (r2.length <= 0) goto L5;
        boolean r0 = true;
    L6:
        a1.a(r0);
        this.b = r2;
        this.a = r2.length;
        a();
        return;
    L5:
        r0 = false;
        goto L6
    }

    private static /* synthetic */ po a(Bundle r3) {
        return new po((d9[]) n2.a(d9.I, r3.getParcelableArrayList(b(0)), ab.h()).toArray(new d9[0]));
    }

    private static String a(String r1) {
        if (r1 != null) goto L4;
    L5:
        return "";
    L4:
        if (r1.equals("und") == true) goto L5;
        return r1;
    }

    private void a() {
        String r0 = a(this.b[0].c);
        int r2 = c(this.b[0].f);
        int r3 = 1;
    L3:
        d9[] r4 = this.b;
        if (r3 >= r4.length) goto L14;
        if (r0.equals(a(r4[r3].c)) == false) goto L7;
        if (r2 != c(this.b[r3].f)) goto L11;
        r3 = r3 + 1;
        goto L3
    L11:
        a("role flags", Integer.toBinaryString(this.b[0].f), Integer.toBinaryString(this.b[r3].f), r3);
        return;
    L7:
        d9[] r1 = this.b;
        a("languages", r1[0].c, r1[r3].c, r3);
        return;
    }

    private static void a(String r3, String r4, String r5, int r6) {
        kc.a("TrackGroup", "", new IllegalStateException("Different " + r3 + " combined in one TrackGroup: '" + r4 + "' (track 0) and '" + r5 + "' (track " + r6 + ")"));
    }

    public static /* synthetic */ po b(Bundle r0) {
        return a(r0);
    }

    private static String b(int r1) {
        return Integer.toString(r1, 36);
    }

    private static int c(int r0) {
        return r0 | 16384;
    }

    public int a(d9 r4) {
        int r0 = 0;
    L3:
        d9[] r1 = this.b;
        if (r0 >= r1.length) goto L9;
        if (r4 == r1[r0]) goto L7;
        r0 = r0 + 1;
        goto L3
    L7:
        return r0;
    L9:
        return -1;
    }

    public d9 a(int r2) {
        return this.b[r2];
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L17:
        return false;
    L8:
        if (po.class != r5.getClass()) goto L17;
        po r6 = (po) r5;
        if (this.a == r6.a) goto L13;
    L15:
        return false;
    L13:
        if (Arrays.equals(this.b, r6.b) == false) goto L15;
        return true;
    }

    public int hashCode() {
        if (this.c != 0) goto L6;
        this.c = Arrays.hashCode(this.b) + 527;
    L6:
        return this.c;
    }
}
