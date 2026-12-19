package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdBase;
import com.facebook.ads.VideoAutoplayBehavior;
import com.facebook.ads.internal.api.NativeAdApi;
import com.facebook.ads.internal.api.NativeAdBaseApi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5i, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C30655i implements NativeAdApi {
    public static String[] A02;
    public final NativeAd A00;
    public final NativeAdBaseApi A01;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.internal.api.NativeAdApi
    public final void registerViewForInteraction(View r2, MediaView r3, List<View> r4) {
        registerViewForInteraction(r2, r3, null, r4);
    }

    static {
        A02 = new String[]{"mRGpAzErj1xKeHc9WkF3Ujy7h38joZC8", "9wVKpObP8FA1o7oyYWhkpjh48o8VAcWp", "pz3BbJjT9xlHe4B2EghGg76rolJKqfV", "txN8wQ5fkL3IFh565s3Q1NMKA4RH7CNr", "KrzK51p50C2Qp4g1XOaXdDfTUeF", "0wnkiGzVks6qBKMatIgqU8hY2PaKlPy", "GWxCKnjCJrIvVlnjjEtvZJVKWYpK", "UfKYcBFUD7Ap"};
    }

    public C30655i(NativeAd r3, NativeAdBaseApi r4) {
        this.A00 = r3;
        this.A01 = r4;
        V2.A0L(r4).A1Y(EnumC3390Jg.A05);
    }

    public C30655i(NativeAdBase r1, NativeAd r2, NativeAdBaseApi r3) {
        this.A00 = r2;
        this.A01 = r3;
    }

    private V2 A00() {
        return V2.A0L(this.A01);
    }

    public final String A01() {
        return A00().A1F();
    }

    public final String A02() {
        return A00().A1G();
    }

    public final List<NativeAd> A03() {
        if (A00().A1H() != null) goto L6;
        return null;
    L6:
        ArrayList r4 = new ArrayList();
        Iterator<V2> r3 = A00().A1H().iterator();
    L8:
        if (r3.hasNext() == false) goto L10;
        V2 internalNativeAd = r3.next();
        r4.add(new NativeAd(internalNativeAd.A11(), internalNativeAd));
        goto L8
    L10:
        return r4;
    }

    @Override // com.facebook.ads.internal.api.NativeAdApi
    public final NativeAd.AdCreativeType getAdCreativeType() {
        if (TextUtils.isEmpty(A00().A1G()) == true) goto L7;
        return NativeAd.AdCreativeType.VIDEO;
    L7:
        if (A00().A1H() == null) goto L13;
        if (A00().A1H().isEmpty() == true) goto L13;
        return NativeAd.AdCreativeType.CAROUSEL;
    L13:
        if (A00().A13() == null) goto L23;
        if (TextUtils.isEmpty(A00().A13().getUrl()) == true) goto L23;
        NativeAd.AdCreativeType r3 = NativeAd.AdCreativeType.IMAGE;
        String[] r2 = A02;
        String r1 = r2[7];
        String r0 = r2[6];
        if (r1.length() == r0.length()) goto L21;
        String[] r4 = A02;
        r4[7] = "AqlRmswAejgv";
        r4[6] = "RNgsy314kOszGsZ2llWC7eCbS6WS";
        return r3;
    L21:
        throw new RuntimeException();
    L23:
        return NativeAd.AdCreativeType.UNKNOWN;
    }

    @Override // com.facebook.ads.internal.api.NativeAdApi
    public final VideoAutoplayBehavior getVideoAutoplayBehavior() {
        return JU.A00(A00().A18());
    }

    @Override // com.facebook.ads.internal.api.NativeAdApi
    public final void registerViewForInteraction(View r2, MediaView r3) {
        registerViewForInteraction(r2, r3, null);
    }

    @Override // com.facebook.ads.internal.api.NativeAdApi
    public final void registerViewForInteraction(View r2, MediaView r3, ImageView r4) {
        registerViewForInteraction(r2, r3, r4, null);
    }

    @Override // com.facebook.ads.internal.api.NativeAdApi
    public final void registerViewForInteraction(View r4, MediaView r5, ImageView r6, List<View> clickableViews) {
        if (r6 == null) goto L4;
        C3780Yn r2 = A00().A11();
        C3780Yn downloadContext = C30595c.A03(r6.getContext());
        downloadContext.A0K(r2);
        V2.A0j(A00().A14(), r6, downloadContext);
    L4:
        registerViewForInteraction(r4, r5, null, clickableViews);
    }

    @Override // com.facebook.ads.internal.api.NativeAdApi
    public final void registerViewForInteraction(View r2, MediaView r3, MediaView r4) {
        registerViewForInteraction(r2, r3, r4, null);
    }

    @Override // com.facebook.ads.internal.api.NativeAdApi
    public final void registerViewForInteraction(View r5, MediaView r6, MediaView r7, List<View> r8) {
        if (r6 == null) goto L4;
        ((ZH) r6.getMediaViewApi()).A0L(this.A00);
    L4:
        if (r7 == null) goto L6;
        ((ZH) r7.getMediaViewApi()).A0M(this.A01, false);
    L6:
        if (r8 == null) goto L9;
        A00().A1O(r5, r6, r8);
        return;
    L9:
        V2 r3 = A00();
        if (A02[4].length() == 7) goto L13;
        A02[1] = "MBrHnoNt0t7c904xRN41qBo9Q6s9Di6J";
        r3.A1N(r5, r6);
        return;
    L13:
        throw new RuntimeException();
    }
}
