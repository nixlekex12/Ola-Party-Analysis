package com.applovin.impl;

import android.os.Bundle;
import com.applovin.exoplayer2.common.base.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class zk extends gi {
    public static final m2.a d = null;
    private final int b;
    private final float c;

    static {
        d = new rb0();
    }

    public zk(int r3) {
        if (r3 <= 0) goto L5;
        boolean r0 = true;
    L6:
        a1.a(r0, "maxStars must be a positive integer");
        this.b = r3;
        this.c = -1.0f;
        return;
    L5:
        r0 = false;
        goto L6
    }

    public zk(int r5, float r6) {
        boolean r0 = true;
        if (r5 <= 0) goto L5;
        boolean r2 = true;
    L6:
        a1.a(r2, "maxStars must be a positive integer");
        if (r6 >= 0.0f) goto L9;
    L11:
        r0 = false;
    L12:
        a1.a(r0, "starRating is out of range [0, maxStars]");
        this.b = r5;
        this.c = r6;
        return;
    L9:
        if (r6 > r5) goto L11;
    L5:
        r2 = false;
        goto L6
    }

    private static String a(int r1) {
        return Integer.toString(r1, 36);
    }

    private static zk b(Bundle r4) {
        boolean r0 = false;
        if (r4.getInt(a(0), -1) != 2) goto L5;
        r0 = true;
    L5:
        a1.a(r0);
        int r1 = r4.getInt(a(1), 5);
        float r5 = r4.getFloat(a(2), -1.0f);
        if (r5 != (-1.0f)) goto L9;
        return new zk(r1);
    L9:
        return new zk(r1, r5);
    }

    public static /* synthetic */ zk d(Bundle r0) {
        return b(r0);
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof zk) == true) goto L5;
        return false;
    L5:
        zk r5 = (zk) r4;
        if (this.b == r5.b) goto L8;
        return false;
    L8:
        if (this.c != r5.c) goto L12;
        return true;
    L12:
        return false;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Integer.valueOf(this.b), Float.valueOf(this.c)});
    }
}
