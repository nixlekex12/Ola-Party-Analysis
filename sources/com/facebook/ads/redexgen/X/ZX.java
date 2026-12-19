package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdLayout;
import com.facebook.ads.internal.api.AdComponentViewApi;
import com.facebook.ads.internal.api.AdOptionsViewApi;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class ZX extends C30575a implements AdOptionsViewApi {
    public static byte[] A03;
    public static final int A04 = 0;
    public static final int A05 = 0;
    public final ImageView A00;
    public final ImageView A01;
    public final AdOptionsView A02;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A03, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 125);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A03 = new byte[]{91, 108, 121, 102, 123, 125, 41, 72, 109};
    }

    static {
        A02();
        A04 = (int) (LD.A02 * 23.0f);
        A05 = (int) (LD.A02 * 4.0f);
    }

    public ZX(final Context r7, NativeAdBase r8, NativeAdLayout r9, AdOptionsView.Orientation r10, int r11, AdOptionsView r12) {
        this.A02 = r12;
        final LinearLayout r3 = new LinearLayout(r7);
        r12.addView(r3);
        if (r10 != AdOptionsView.Orientation.HORIZONTAL) goto L13;
        int r0 = 0;
    L5:
        r3.setOrientation(r0);
        ImageView r5 = A00(EnumC3455Lw.A0H);
        this.A01 = r5;
        ImageView r4 = A00(EnumC3455Lw.A07);
        this.A00 = r4;
        r4.setContentDescription(A01(0, 9, 116));
        r3.addView(r5);
        r3.addView(r4);
        setIconSizeDp(r11);
        setIconColor(-10459280);
        final V2 r2 = V2.A0L(r8.getInternalNativeAd());
        r2.A1S(r9);
        r2.A1U(this);
        C3898bK r1 = r2.A0y();
        if (r1 != null) goto L8;
    L14:
        r3.setOnClickListener(new C5N(this, r2, r7, r3));
        LI.A04(r12, LI.A0B);
        return;
    L8:
        if (r1.A0R() == false) goto L14;
        if (r1.A0P() == true) goto L14;
        r3.setVisibility(8);
        return;
    L13:
        r0 = 1;
        goto L5
    }

    public ZX(Context r8, NativeAdBase r9, NativeAdLayout r10, AdOptionsView r11) {
        this(r8, r9, r10, AdOptionsView.Orientation.HORIZONTAL, 23, r11);
    }

    private ImageView A00(EnumC3455Lw r3) {
        ImageView r1 = new ImageView(this.A02.getContext());
        r1.setScaleType(ImageView.ScaleType.FIT_CENTER);
        int r0 = A05;
        r1.setPadding(r0, r0, r0, r0);
        r1.setImageBitmap(AbstractC3456Lx.A01(r3));
        return r1;
    }

    public final void A03(EnumC3455Lw r3) {
        this.A01.setImageBitmap(AbstractC3456Lx.A01(r3));
    }

    @Override // com.facebook.ads.internal.api.AdComponentViewApiProvider
    public final AdComponentViewApi getAdComponentViewApi() {
        return this;
    }

    @Override // com.facebook.ads.internal.api.AdOptionsViewApi
    public final void setIconColor(int r2) {
        this.A01.setColorFilter(r2);
        this.A00.setColorFilter(r2);
    }

    @Override // com.facebook.ads.internal.api.AdOptionsViewApi
    public final void setIconSizeDp(int r4) {
        int iconSize = Math.max(A04, (int) (LD.A02 * r4));
        LinearLayout.LayoutParams iconParams = new LinearLayout.LayoutParams(iconSize, iconSize);
        this.A01.setLayoutParams(iconParams);
        this.A00.setLayoutParams(iconParams);
    }

    @Override // com.facebook.ads.redexgen.X.C30575a, com.facebook.ads.internal.api.AdComponentView
    public final void setLayoutParams(ViewGroup.LayoutParams r2) {
        r2.width = -2;
        r2.height = -2;
        super.setLayoutParams(r2);
    }

    @Override // com.facebook.ads.internal.api.AdOptionsViewApi
    public final void setSingleIcon(boolean r3) {
        ImageView r1 = this.A01;
        if (r3 == false) goto L7;
        int r0 = 8;
    L5:
        AbstractC3447Lo.A0N(r1, r0);
        return;
    L7:
        r0 = 0;
        goto L5
    }
}
