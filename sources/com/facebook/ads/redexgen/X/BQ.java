package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class BQ extends C3616Sb {
    public static String[] A00;

    static {
        A00 = new String[]{"4DJOkXe9rib7uWc4nLa4kcuSPdxs7gf4", "Dyxr4XzeXsq4jjw5BU630cyoQdL32ISv", "MScpZjpz", "3XC0FNsyX3k6WX9dbHhU9IwCEOagJZ1X", "JEKgPGdFYfe9RoD8dW0t8x0Mvi1GtEmi", "N5tdloXdcly7PUtxD1ZshZXdUDk2Lr2A", "5elKCHWntj6O1Wqi1faAvLWvEV4yzp2T", "JBMx9492vmjOwkRP6"};
    }

    public BQ(C30243r r2, int r3, List<C3552Pp> r4, RE r5, Bundle r6) {
        super(r2, r3, r4, r5, r6);
        r2.A1f(this);
        this.A03 = new U0(this);
    }

    private void A00() {
        int r1 = this.A0C.A23();
        if (this.A05 != null) goto L5;
        return;
    L5:
        if (r1 == (-1)) goto L11;
        int curPos = this.A05.size();
        if (r1 >= (curPos - 1)) goto L12;
        int curPos2 = r1 + 1;
        A0U(curPos2);
        return;
    L12:
        return;
    }

    private void A01(int r4) {
        int visibleItem = this.A0C.A24();
        int lastVisibleItem = this.A0C.A25();
        int firstVisibleItem = this.A0C.A23();
        if (firstVisibleItem == visibleItem) goto L5;
        A0S(visibleItem);
    L5:
        if (firstVisibleItem == lastVisibleItem) goto L7;
        A0S(lastVisibleItem);
    L7:
        A0T(firstVisibleItem);
        A0V(visibleItem, lastVisibleItem, r4);
    }

    public static /* synthetic */ void A02(BQ r0) {
        r0.A00();
    }

    @Override // com.facebook.ads.redexgen.X.C3616Sb, com.facebook.ads.redexgen.X.AbstractC30514t
    public final void A0L(C3263Eb r1, int r2) {
    }

    @Override // com.facebook.ads.redexgen.X.C3616Sb, com.facebook.ads.redexgen.X.AbstractC30514t
    public final void A0M(C3263Eb r5, int r6, int r7) {
        if (this.A0C.A23() == (-1)) goto L17;
        int r1 = this.A0C.A23();
        TS r3 = (TS) this.A0C.A1m(r1);
        if (A00[2].length() == 4) goto L16;
        String[] r2 = A00;
        r2[3] = "IxYVUA16uQkbjXwNztolao4gyOA0tKzF";
        r2[6] = "jcO9EzcXxFOxyF2BSjZiD0vteRj0mA5y";
        if (r3 != null) goto L9;
    L13:
        A01(r6);
        return;
    L9:
        if (r3.A18() == false) goto L13;
        if (r3.A17() == true) goto L13;
        r3.A15();
        goto L13
    L16:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.C3616Sb
    public final void A0X(View r2, boolean r3) {
        if (r3 == false) goto L6;
        float r0 = 1.0f;
    L4:
        r2.setAlpha(r0);
        return;
    L6:
        r0 = 0.8f;
        goto L4
    }

    @Override // com.facebook.ads.redexgen.X.C3616Sb
    public final void A0Z(TS r2, boolean r3) {
        A0X(r2, r3);
        if (r3 == false) goto L5;
        return;
    L5:
        if (r2.A17() == false) goto L9;
        r2.A14();
        return;
    }

    @Override // com.facebook.ads.redexgen.X.C3616Sb
    public final boolean A0a(View r3) {
        Rect rect = new Rect();
        r3.getGlobalVisibleRect(rect);
        if ((rect.width() / r3.getWidth()) < 0.75f) goto L6;
        return true;
    L6:
        return false;
    }

    public final RE A0b() {
        return this.A04;
    }

    public final void A0c(RE r1) {
        this.A04 = r1;
    }

    public final void A0d(List<C3552Pp> r1) {
        this.A05 = r1;
    }
}
