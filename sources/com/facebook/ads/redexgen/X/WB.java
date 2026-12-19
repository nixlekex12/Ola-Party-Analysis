package com.facebook.ads.redexgen.X;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class WB implements InterfaceC3300Fo {
    public static String[] A01;
    public final List<C3299Fn> A00;

    static {
        A01 = new String[]{"HW2qPt5u", "AwGYl2mpYTTxi9jMk2ztyBHwHH9P0uOm", "ziApCMCdbQMQdjd0mTARuvEC3B", "RZTttmRl2v5Rh0lD63G6fj8mov5GfzUW", "CAabTzRSjKw", "MBUj6", "1ELfNFRtAis", "0tjH0VZdGvNSLcI7F3HjH1zffCsfPrCD"};
    }

    public WB(List<C3299Fn> r2) {
        this.A00 = Collections.unmodifiableList(r2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3300Fo
    public final List<C3299Fn> A6Z(long r4) {
        if (r4 < 0) goto L7;
        return this.A00;
    L7:
        return Collections.emptyList();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3300Fo
    public final long A70(int r4) {
        if (r4 != 0) goto L8;
        boolean r0 = true;
    L4:
        AbstractC3336Ha.A03(r0);
        if (A01[2].length() == 12) goto L10;
        A01[2] = "5DVkB5gcIO90TUIp";
        return 0;
    L10:
        throw new RuntimeException();
    L8:
        r0 = false;
        goto L4
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3300Fo
    public final int A71() {
        return 1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3300Fo
    public final int A7T(long r4) {
        if (r4 >= 0) goto L6;
        return 0;
    L6:
        return -1;
    }
}
