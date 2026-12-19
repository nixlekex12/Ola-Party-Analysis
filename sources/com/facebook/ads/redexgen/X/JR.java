package com.facebook.ads.redexgen.X;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.widget.TextView;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.internal.api.NativeAdViewAttributesApi;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class JR implements NativeAdViewAttributesApi {
    public static final int A07 = 0;
    public static final int A08 = 0;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public Typeface A06;

    static {
        A08 = (int) (LD.A02 * 4.0f);
        A07 = (int) (LD.A02 * 1.0f);
    }

    public JR() {
        this.A06 = Typeface.create(Typeface.SANS_SERIF, 0);
        this.A00 = -1;
        this.A04 = -14868183;
        this.A05 = -10393744;
        this.A01 = -1;
        this.A03 = -12420889;
        this.A02 = -12420889;
    }

    public final int A00() {
        return this.A00;
    }

    public final int A01() {
        return this.A01;
    }

    public final int A02() {
        return this.A02;
    }

    public final int A03() {
        return this.A03;
    }

    public final int A04(float r5) {
        int r3 = this.A01;
        return AbstractC29962p.A02(((-16777216) & r3) | ((r3 ^ (-1)) & 16777215), r3, r5);
    }

    public final void A05(TextView r8) {
        r8.setTextSize(2, 14.0f);
        r8.setTypeface(this.A06, 1);
        r8.setGravity(17);
        GradientDrawable buttonBackgroundPressed = new GradientDrawable();
        buttonBackgroundPressed.setColor(this.A01);
        int r3 = A08;
        buttonBackgroundPressed.setCornerRadius(r3);
        int r2 = A07;
        buttonBackgroundPressed.setStroke(r2, this.A02);
        GradientDrawable r1 = new GradientDrawable();
        r1.setColor(this.A03);
        r1.setCornerRadius(r3);
        r1.setStroke(r2, this.A02);
        StateListDrawable r4 = new StateListDrawable();
        r4.addState(new int[]{R.attr.state_pressed}, r1);
        r4.addState(new int[0], buttonBackgroundPressed);
        AbstractC3447Lo.A0S(r8, r4);
        r8.setTextColor(new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}, new int[0]}, new int[]{this.A01, this.A03}));
    }

    public final void A06(TextView r2) {
        r2.setTextColor(this.A05);
        r2.setTextSize(14.0f);
        r2.setTypeface(this.A06);
        r2.setEllipsize(TextUtils.TruncateAt.END);
    }

    public final void A07(TextView r3) {
        r3.setTextColor(this.A04);
        r3.setTextSize(16.0f);
        r3.setTypeface(this.A06, 1);
        r3.setEllipsize(TextUtils.TruncateAt.END);
    }

    public final void A08(TextView r3) {
        r3.setTextColor(this.A04);
        r3.setTextSize(16.0f);
        r3.setTypeface(this.A06, 1);
        r3.setEllipsize(TextUtils.TruncateAt.END);
    }

    public final void A09(AdOptionsView r2, int r3) {
        r2.setIconColor(this.A04);
        r2.setIconSizeDp(r3);
    }

    @Override // com.facebook.ads.internal.api.NativeAdViewAttributesApi
    public final void setBackgroundColor(int r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.internal.api.NativeAdViewAttributesApi
    public final void setCTABackgroundColor(int r1) {
        this.A01 = r1;
    }

    @Override // com.facebook.ads.internal.api.NativeAdViewAttributesApi
    public final void setCTABorderColor(int r1) {
        this.A02 = r1;
    }

    @Override // com.facebook.ads.internal.api.NativeAdViewAttributesApi
    public final void setCTATextColor(int r1) {
        this.A03 = r1;
    }

    @Override // com.facebook.ads.internal.api.NativeAdViewAttributesApi
    public final void setPrimaryTextColor(int r1) {
        this.A04 = r1;
    }

    @Override // com.facebook.ads.internal.api.NativeAdViewAttributesApi
    public final void setSecondaryTextColor(int r1) {
        this.A05 = r1;
    }

    @Override // com.facebook.ads.internal.api.NativeAdViewAttributesApi
    public final void setTypeface(Typeface r1) {
        this.A06 = r1;
    }
}
