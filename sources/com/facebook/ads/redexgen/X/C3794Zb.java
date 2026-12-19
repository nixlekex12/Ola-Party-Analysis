package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3794Zb extends AnonymousClass37 {
    public static String[] A02;
    public final AnonymousClass37 A00;
    public final C3263Eb A01;

    static {
        A02 = new String[]{"kCJseLSqSIrXu4CFjUZgH7qP37OfZeHD", "xEAmwUG5TGVzyoKH1PTTnmgJSds6zi0t", "yfye5wiKddzXjwKpYSAHRZ10SdbOyGIS", "FmBYeFx3U0BhjOzbepjZtX", "pFd99JFbVQiCxR8NKRmLZvqZPwpJ8hMq", "9sA", "zOMSQIOQC2uzgyYA4i3GoXbtL5yC1N4Y", "6JUJmYz6"};
    }

    public C3794Zb(C3263Eb r2) {
        this.A01 = r2;
        this.A00 = new C3795Zc(this);
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass37
    public final void A07(View r2, AccessibilityEvent r3) {
        super.A07(r2, r3);
        r3.setClassName(C3263Eb.class.getName());
        if ((r2 instanceof C3263Eb) == true) goto L5;
        return;
    L5:
        if (A0B() == true) goto L11;
        C3263Eb r4 = (C3263Eb) r2;
        if (r4.getLayoutManager() == null) goto L12;
        r4.getLayoutManager().A1t(r3);
        return;
    L12:
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass37
    public final void A08(View r2, C30253s r3) {
        super.A08(r2, r3);
        r3.A0O(C3263Eb.class.getName());
        if (A0B() == false) goto L5;
        return;
    L5:
        if (this.A01.getLayoutManager() == null) goto L9;
        this.A01.getLayoutManager().A1F(r3);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass37
    public final boolean A09(View r5, int r6, Bundle r7) {
        if (super.A09(r5, r6, r7) == false) goto L11;
        String[] r2 = A02;
        String r1 = r2[2];
        String r3 = r2[0];
        if (r1.charAt(11) != r3.charAt(11)) goto L7;
        A02[4] = "nByhcE3HAON4xHhAaRL71J2smf2uyoDS";
        return true;
    L7:
        throw new RuntimeException();
    L11:
        if (A0B() == false) goto L13;
        return false;
    L13:
        if (this.A01.getLayoutManager() == null) goto L22;
        AbstractC30464o r4 = this.A01.getLayoutManager();
        if (A02[5].length() != 3) goto L17;
        String[] r8 = A02;
        r8[7] = "ZdbAAVtg";
        r8[3] = "rBKlzqXoYmUf6BYv0O8fT1";
        return r4.A1V(r6, r7);
    L17:
        throw new RuntimeException();
    L22:
        return false;
    }

    public final AnonymousClass37 A0A() {
        return this.A00;
    }

    public final boolean A0B() {
        return this.A01.A1p();
    }
}
