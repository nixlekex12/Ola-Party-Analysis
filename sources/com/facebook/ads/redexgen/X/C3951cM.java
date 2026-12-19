package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3951cM {
    public long A00;
    public EnumC3955cQ A01;
    public final Rect A02;
    public final List<Rect> A03;

    public C3951cM() {
        this.A03 = new ArrayList();
        this.A02 = new Rect();
        this.A01 = EnumC3955cQ.A02;
        this.A00 = 0;
    }

    public static /* synthetic */ Rect A00(C3951cM r0) {
        return r0.A02;
    }

    public static /* synthetic */ EnumC3955cQ A01(C3951cM r0) {
        return r0.A01;
    }

    public static /* synthetic */ EnumC3955cQ A02(C3951cM r0, EnumC3955cQ r1) {
        r0.A01 = r1;
        return r1;
    }

    public static C3951cM A03(long r1) {
        C3951cM viewProperties = new C3951cM();
        viewProperties.A00 = r1;
        return viewProperties;
    }

    public static /* synthetic */ C3951cM A04(long r0) {
        return A03(r0);
    }

    public static /* synthetic */ List A05(C3951cM r0) {
        return r0.A03;
    }
}
