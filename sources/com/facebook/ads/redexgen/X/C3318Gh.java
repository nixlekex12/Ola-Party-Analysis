package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Gh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3318Gh {
    public int A00;
    public final int A01;
    public final InterfaceC3317Gg[] A02;

    public C3318Gh(InterfaceC3317Gg... r2) {
        this.A02 = r2;
        this.A01 = r2.length;
    }

    public final InterfaceC3317Gg A00(int r2) {
        return this.A02[r2];
    }

    public final InterfaceC3317Gg[] A01() {
        return (InterfaceC3317Gg[]) this.A02.clone();
    }

    public final boolean equals(Object r3) {
        if (this != r3) goto L5;
        return true;
    L5:
        if (r3 != null) goto L7;
        return false;
    L7:
        if (getClass() == r3.getClass()) goto L11;
        return false;
    L11:
        return Arrays.equals(this.A02, ((C3318Gh) r3).A02);
    }

    public final int hashCode() {
        if (this.A00 != 0) goto L6;
        int result = Arrays.hashCode(this.A02);
        this.A00 = (17 * 31) + result;
    L6:
        return this.A00;
    }
}
