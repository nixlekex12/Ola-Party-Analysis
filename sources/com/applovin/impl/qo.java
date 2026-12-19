package com.applovin.impl;

import android.os.Bundle;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class qo implements m2 {
    public static final qo d = null;
    public static final m2.a f = null;
    public final int a;
    private final po[] b;
    private int c;

    static {
        d = new qo(new po[0]);
        f = new x30();
    }

    public qo(po... r1) {
        this.b = r1;
        this.a = r1.length;
    }

    private static /* synthetic */ qo a(Bundle r3) {
        return new qo((po[]) n2.a(po.d, r3.getParcelableArrayList(b(0)), ab.h()).toArray(new po[0]));
    }

    public static /* synthetic */ qo b(Bundle r0) {
        return a(r0);
    }

    private static String b(int r1) {
        return Integer.toString(r1, 36);
    }

    public int a(po r3) {
        int r0 = 0;
    L4:
        if (r0 >= this.a) goto L9;
        if (this.b[r0] == r3) goto L7;
        r0 = r0 + 1;
        goto L4
    L7:
        return r0;
    L9:
        return -1;
    }

    public po a(int r2) {
        return this.b[r2];
    }

    public boolean a() {
        if (this.a != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L17:
        return false;
    L8:
        if (qo.class != r5.getClass()) goto L17;
        qo r6 = (qo) r5;
        if (this.a == r6.a) goto L13;
    L15:
        return false;
    L13:
        if (Arrays.equals(this.b, r6.b) == false) goto L15;
        return true;
    }

    public int hashCode() {
        if (this.c != 0) goto L6;
        this.c = Arrays.hashCode(this.b);
    L6:
        return this.c;
    }
}
