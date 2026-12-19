package com.applovin.impl;

import android.os.Bundle;
import com.applovin.exoplayer2.common.base.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class dh extends gi {
    public static final m2.a c = null;
    private final float b;

    static {
        c = new gw();
    }

    public dh() {
        this.b = -1.0f;
    }

    public dh(float r3) {
        if (r3 >= 0.0f) goto L5;
    L7:
        boolean r0 = false;
    L8:
        a1.a(r0, "percent must be in the range of [0, 100]");
        this.b = r3;
        return;
    L5:
        if (r3 > 100.0f) goto L7;
        r0 = true;
        goto L8
    }

    private static String a(int r1) {
        return Integer.toString(r1, 36);
    }

    private static dh b(Bundle r3) {
        boolean r0 = false;
        if (r3.getInt(a(0), -1) != 1) goto L5;
        r0 = true;
    L5:
        a1.a(r0);
        float r4 = r3.getFloat(a(1), -1.0f);
        if (r4 != (-1.0f)) goto L9;
        return new dh();
    L9:
        return new dh(r4);
    }

    public static /* synthetic */ dh d(Bundle r0) {
        return b(r0);
    }

    public boolean equals(Object r3) {
        if ((r3 instanceof dh) == true) goto L6;
        return false;
    L6:
        if (this.b != ((dh) r3).b) goto L9;
        return true;
    L9:
        return false;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Float.valueOf(this.b)});
    }
}
