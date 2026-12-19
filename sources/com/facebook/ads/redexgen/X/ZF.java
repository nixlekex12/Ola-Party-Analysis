package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdScrollView;
import com.facebook.ads.NativeAdView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class ZF extends C3E {
    public static String[] A02;
    public List<NativeAd> A00;
    public final /* synthetic */ C30665j A01;

    static {
        A02 = new String[]{"f2MNSWDlL1YMuTPGOAjONPZtO", "cmMTh0pUaJ1RDNo0mFNR3IJYAK2Mf6gB", "4dFqjoT4qnH4w96CQtkjoCAuJyqtgp11", "6XB3g70NG5Gd02gyy8Ab40YcxuzvQEqb", "wwGHlt0jZwPrQfekoFOvLm8zPwbBrmxC", "1Rqxvwj8Vs8GuK5", "NKSqZWGd9qA279w", "7JvmemziLS26U2JKZlqSRSAl5nA0imSt"};
    }

    public ZF(C30665j r2) {
        this.A01 = r2;
        this.A00 = new ArrayList();
    }

    @Override // com.facebook.ads.redexgen.X.C3E
    public final int A01() {
        return this.A00.size();
    }

    @Override // com.facebook.ads.redexgen.X.C3E
    public final int A02(Object r2) {
        int index = this.A00.indexOf(r2);
        if (index < 0) goto L5;
        return index;
    L5:
        return -2;
    }

    @Override // com.facebook.ads.redexgen.X.C3E
    public final Object A04(ViewGroup r6, int r7) {
        if (C30665j.A01(this.A01) == null) goto L10;
        NativeAdScrollView.AdViewProvider r3 = C30665j.A01(this.A01);
        List<NativeAd> r4 = this.A00;
        String[] r2 = A02;
        String r1 = r2[7];
        String r5 = r2[4];
        if (r1.charAt(19) == r5.charAt(19)) goto L14;
        A02[2] = "d9x9bMDlXKa90r8XaToMTFuUxNqAoP43";
        View adView = r3.createView(r4.get(r7), r7);
    L7:
        r6.addView(adView);
        return adView;
    L14:
        throw new RuntimeException();
    L10:
        if (C30665j.A02(this.A01) == null) goto L12;
        adView = NativeAdView.render(C30665j.A05(this.A01), this.A00.get(r7), C30665j.A02(this.A01), C30665j.A03(this.A01));
        goto L7
    L12:
        adView = NativeAdView.render(C30665j.A05(this.A01), this.A00.get(r7), C30665j.A03(this.A01));
        goto L7
    }

    @Override // com.facebook.ads.redexgen.X.C3E
    public final void A07(ViewGroup r5, int r6, Object r7) {
        if (r6 < this.A00.size()) goto L5;
    L7:
        r5.removeView((View) r7);
        return;
    L5:
        if (C30665j.A01(this.A01) == null) goto L9;
        C30665j.A01(this.A01).destroyView(this.A00.get(r6), (View) r7);
        goto L7
    L9:
        List<NativeAd> r3 = this.A00;
        if (A02[0].length() != 25) goto L12;
        A02[0] = "BErMlyrXrYPfhoDWoAGZwiXdk";
        r3.get(r6).unregisterView();
        goto L7
    L12:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.C3E
    public final boolean A08(View r2, Object r3) {
        if (r2 != r3) goto L5;
        return true;
    L5:
        return false;
    }

    public final void A09() {
        this.A00.clear();
        int r4 = Math.min(C30665j.A00(this.A01), C30665j.A04(this.A01).getUniqueNativeAdCount());
        int r3 = 0;
    L3:
        if (r3 >= r4) goto L5;
        NativeAd ad = C30665j.A04(this.A01).nextNativeAd();
        V2.A0L(ad.getInternalNativeAd()).A1a(true);
        this.A00.add(ad);
        r3 = r3 + 1;
        goto L3
    L5:
        A05();
    }
}
