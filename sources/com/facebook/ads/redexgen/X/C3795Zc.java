package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3795Zc extends AnonymousClass37 {
    public static String[] A01;
    public final C3794Zb A00;

    static {
        A01 = new String[]{"Aypyv0FACfsPQTq8B8UFxLSJIGYFzsCC", "O7nTze5knL3NcSr2rovnk7vqxWhLtUKF", "w8KDuB7m9FBYOy6hiJzio9ilRX5MSLSp", "Kqe5H6YPSeJrA9PRZ2BXFN4qonyjjTB9", "VPpNE9vsyh3HxU94PoFE47DnBqUfoC5Y", "VSW3ZMLcugYKNhiURlJ0g5uJ7Smp29SS", "AB", "JpT6Sbfy0irMNtnKFHDBnJ8tZotKHb"};
    }

    public C3795Zc(C3794Zb r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass37
    public final void A08(View r2, C30253s r3) {
        super.A08(r2, r3);
        if (this.A00.A0B() == false) goto L5;
        return;
    L5:
        if (this.A00.A01.getLayoutManager() == null) goto L9;
        this.A00.A01.getLayoutManager().A1C(r2, r3);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass37
    public final boolean A09(View r5, int r6, Bundle r7) {
        if (super.A09(r5, r6, r7) == false) goto L11;
        if (A01[2].charAt(3) == 'j') goto L9;
        A01[6] = "SRS22nAnXgHfwC2qheyHP9Kgc2YZ";
        return true;
    L9:
        throw new RuntimeException();
    L11:
        if (this.A00.A0B() == false) goto L13;
        return false;
    L13:
        if (this.A00.A01.getLayoutManager() != null) goto L15;
        return false;
    L15:
        return this.A00.A01.getLayoutManager().A1X(r5, r6, r7);
    }
}
