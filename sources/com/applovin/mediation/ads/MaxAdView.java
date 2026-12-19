package com.applovin.mediation.ads;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.applovin.impl.ar;
import com.applovin.impl.e0;
import com.applovin.impl.mediation.ads.MaxAdViewImpl;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdRequestListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdReviewListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.sdk.AppLovinSdk;

/* JADX INFO: loaded from: classes.dex */
public class MaxAdView extends RelativeLayout {
    private MaxAdViewImpl a;
    private View b;
    private int c;

    public MaxAdView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public MaxAdView(Context r8, AttributeSet r9, int r10) {
        super(r8, r9, r10);
        String r2 = e0.a(r8, r9, "http://schemas.applovin.com/android/1.0", "adUnitId");
        String r11 = e0.a(r8, r9, "http://schemas.applovin.com/android/1.0", "adFormat");
        if (StringUtils.isValidString(r11) == false) goto L5;
        MaxAdFormat r12 = MaxAdFormat.formatFromString(r11);
    L6:
        MaxAdFormat r3 = r12;
        int r4 = r9.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 49);
        if (r2 == null) goto L18;
        if (TextUtils.isEmpty(r2) == true) goto L16;
        if (isInEditMode() == false) goto L13;
        a(r8);
        return;
    L13:
        a(r2, r3, r4, AppLovinSdk.getInstance(r8), r8);
        return;
    L16:
        throw new IllegalArgumentException("Empty ad unit ID specified");
    L18:
        throw new IllegalArgumentException("No ad unit ID specified");
    L5:
        r12 = e0.a(r8);
        goto L6
    }

    public MaxAdView(String r2, Context r3) {
        this(r2, AppLovinSdk.getInstance(r3), r3);
    }

    public MaxAdView(String r2, MaxAdFormat r3, Context r4) {
        this(r2, r3, AppLovinSdk.getInstance(r4), r4);
    }

    public MaxAdView(String r9, MaxAdFormat r10, AppLovinSdk r11, Context r12) {
        super(r12.getApplicationContext());
        a.logApiCall("MaxAdView", "MaxAdView(adUnitId=" + r9 + ", adFormat=" + r10 + ", sdk=" + r11 + ")");
        a(r9, r10, 49, r11, r12);
    }

    public MaxAdView(String r2, AppLovinSdk r3, Context r4) {
        this(r2, e0.a(r4), r3, r4);
    }

    private void a(Context r4) {
        DisplayMetrics r0 = r4.getResources().getDisplayMetrics();
        int r1 = r0.widthPixels;
        int r2 = r0.heightPixels;
        TextView r3 = new TextView(r4);
        r3.setBackgroundColor(Color.rgb(220, 220, 220));
        r3.setTextColor(-16777216);
        r3.setText("AppLovin MAX Ad");
        r3.setGravity(17);
        addView(r3, r1, r2);
    }

    private void a(String r10, MaxAdFormat r11, int r12, AppLovinSdk r13, Context r14) {
        View r0 = new View(r14.getApplicationContext());
        this.b = r0;
        r0.setBackgroundColor(0);
        addView(this.b);
        this.b.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.c = getVisibility();
        this.a = new MaxAdViewImpl(r10.trim(), r11, this, this.b, r13.a(), r14);
        setGravity(r12);
        if ((getBackground() instanceof ColorDrawable) == false) goto L5;
        setBackgroundColor(((ColorDrawable) getBackground()).getColor());
    L5:
        super.setBackgroundColor(0);
    }

    public void destroy() {
        this.a.logApiCall("destroy()");
        this.a.destroy();
    }

    public MaxAdFormat getAdFormat() {
        return this.a.getAdFormat();
    }

    public String getAdUnitId() {
        return this.a.getAdUnitId();
    }

    public String getPlacement() {
        this.a.logApiCall("getPlacement()");
        return this.a.getPlacement();
    }

    public void loadAd() {
        this.a.logApiCall("loadAd()");
        this.a.loadAd();
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int r4) {
        super.onWindowVisibilityChanged(r4);
        if (isInEditMode() == true) goto L11;
        this.a.logApiCall("onWindowVisibilityChanged(visibility=" + r4 + ")");
        if (this.a != null) goto L7;
    L9:
        this.c = r4;
        return;
    L7:
        if (ar.a(this.c, r4) == false) goto L9;
        this.a.onWindowVisibilityChanged(r4);
        goto L9
    }

    public void setAdReviewListener(MaxAdReviewListener r4) {
        this.a.logApiCall("setAdReviewListener(listener=" + r4 + ")");
        this.a.setAdReviewListener(r4);
    }

    @Override // android.view.View
    public void setAlpha(float r4) {
        this.a.logApiCall("setAlpha(alpha=" + r4 + ")");
        View r0 = this.b;
        if (r0 == null) goto L6;
        r0.setAlpha(r4);
        return;
    }

    @Override // android.view.View
    public void setBackgroundColor(int r4) {
        this.a.logApiCall("setBackgroundColor(color=" + r4 + ")");
        MaxAdViewImpl r0 = this.a;
        if (r0 == null) goto L5;
        r0.setPublisherBackgroundColor(r4);
    L5:
        View r1 = this.b;
        if (r1 == null) goto L9;
        r1.setBackgroundColor(r4);
        return;
    }

    public void setCustomData(String r4) {
        this.a.logApiCall("setCustomData(value=" + r4 + ")");
        this.a.setCustomData(r4);
    }

    public void setExtraParameter(String r4, String r5) {
        this.a.logApiCall("setExtraParameter(key=" + r4 + ", value=" + r5 + ")");
        this.a.setExtraParameter(r4, r5);
    }

    public void setListener(MaxAdViewAdListener r4) {
        this.a.logApiCall("setListener(listener=" + r4 + ")");
        this.a.setListener(r4);
    }

    public void setLocalExtraParameter(String r4, Object r5) {
        this.a.logApiCall("setLocalExtraParameter(key=" + r4 + ", value=" + r5 + ")");
        this.a.setLocalExtraParameter(r4, r5);
    }

    public void setPlacement(String r4) {
        this.a.logApiCall("setPlacement(placement=" + r4 + ")");
        this.a.setPlacement(r4);
    }

    public void setRequestListener(MaxAdRequestListener r4) {
        this.a.logApiCall("setRequestListener(listener=" + r4 + ")");
        this.a.setRequestListener(r4);
    }

    public void setRevenueListener(MaxAdRevenueListener r4) {
        this.a.logApiCall("setRevenueListener(listener=" + r4 + ")");
        this.a.setRevenueListener(r4);
    }

    public void startAutoRefresh() {
        this.a.logApiCall("startAutoRefresh()");
        this.a.startAutoRefresh();
    }

    public void stopAutoRefresh() {
        this.a.logApiCall("stopAutoRefresh()");
        this.a.stopAutoRefresh();
    }

    @Override // android.view.View
    @NonNull
    public String toString() {
        MaxAdViewImpl r0 = this.a;
        if (r0 != null) goto L7;
        return "MaxAdView";
    L7:
        return r0.toString();
    }
}
