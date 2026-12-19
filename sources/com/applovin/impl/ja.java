package com.applovin.impl;

import android.os.Bundle;
import com.applovin.exoplayer2.common.base.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ja extends gi {
    public static final m2.a d = null;
    private final boolean b;
    private final boolean c;

    static {
        d = new xy();
    }

    public ja() {
        this.b = false;
        this.c = false;
    }

    public ja(boolean r2) {
        this.b = true;
        this.c = r2;
    }

    private static String a(int r1) {
        return Integer.toString(r1, 36);
    }

    private static ja b(Bundle r3) {
        if (r3.getInt(a(0), -1) != 0) goto L5;
        boolean r1 = true;
    L6:
        a1.a(r1);
        if (r3.getBoolean(a(1), false) == false) goto L10;
        return new ja(r3.getBoolean(a(2), false));
    L10:
        return new ja();
    L5:
        r1 = false;
        goto L6
    }

    public static /* synthetic */ ja d(Bundle r0) {
        return b(r0);
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof ja) == true) goto L5;
        return false;
    L5:
        ja r5 = (ja) r4;
        if (this.c == r5.c) goto L8;
        return false;
    L8:
        if (this.b != r5.b) goto L12;
        return true;
    L12:
        return false;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Boolean.valueOf(this.b), Boolean.valueOf(this.c)});
    }
}
