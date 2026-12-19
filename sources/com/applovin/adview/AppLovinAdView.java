package com.applovin.adview;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.impl.sdk.t;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinSdk;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinAdView extends RelativeLayout {
    private com.applovin.impl.adview.a a;

    public AppLovinAdView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public AppLovinAdView(Context r7, AttributeSet r8, int r9) {
        super(r7, r8, r9);
        a(null, null, null, r7, r8);
    }

    public AppLovinAdView(AppLovinAdSize r2, Context r3) {
        this(r2, null, r3);
    }

    public AppLovinAdView(AppLovinAdSize r7, String r8, Context r9) {
        super(r9);
        a(r7, r8, null, r9, null);
    }

    public AppLovinAdView(AppLovinSdk r2, AppLovinAdSize r3, Context r4) {
        this(r2, r3, null, r4);
    }

    public AppLovinAdView(AppLovinSdk r8, AppLovinAdSize r9, String r10, Context r11) {
        super(r11.getApplicationContext());
        a(r9, r10, r8, r11, null);
    }

    private void a(AttributeSet r4, Context r5) {
        DisplayMetrics r6 = r5.getResources().getDisplayMetrics();
        int r0 = r6.widthPixels;
        int r7 = (int) TypedValue.applyDimension(1, 50.0f, r6);
        TextView r1 = new TextView(r5);
        r1.setBackgroundColor(Color.rgb(220, 220, 220));
        r1.setTextColor(-16777216);
        r1.setText("AppLovin Ad");
        r1.setGravity(17);
        addView(r1, r0, r7);
    }

    private void a(AppLovinAdSize r9, String r10, AppLovinSdk r11, Context r12, AttributeSet r13) {
        if (isInEditMode() == true) goto L5;
        com.applovin.impl.adview.a r1 = new com.applovin.impl.adview.a();
        this.a = r1;
        r1.a(this, r12, r9, r10, r11, r13);
        return;
    L5:
        a(r13, r12);
    }

    public void destroy() {
        com.applovin.impl.adview.a r0 = this.a;
        if (r0 == null) goto L6;
        r0.b();
        return;
    }

    public com.applovin.impl.adview.a getController() {
        return this.a;
    }

    public AppLovinAdSize getSize() {
        com.applovin.impl.adview.a r0 = this.a;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.m();
    }

    public String getZoneId() {
        com.applovin.impl.adview.a r0 = this.a;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.n();
    }

    public void loadNextAd() {
        com.applovin.impl.adview.a r0 = this.a;
        if (r0 == null) goto L5;
        r0.v();
        return;
    L5:
        t.i("AppLovinSdk", "Unable to load next ad: AppLovinAdView is not initialized.");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.applovin.impl.adview.a r0 = this.a;
        if (r0 == null) goto L6;
        r0.A();
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        com.applovin.impl.adview.a r0 = this.a;
        if (r0 == null) goto L5;
        r0.B();
    L5:
        super.onDetachedFromWindow();
    }

    public void pause() {
        com.applovin.impl.adview.a r0 = this.a;
        if (r0 == null) goto L6;
        r0.E();
        return;
    }

    public void renderAd(AppLovinAd r2) {
        com.applovin.impl.adview.a r0 = this.a;
        if (r0 == null) goto L6;
        r0.c(r2);
        return;
    }

    public void resume() {
        com.applovin.impl.adview.a r0 = this.a;
        if (r0 == null) goto L6;
        r0.G();
        return;
    }

    public void setAdClickListener(AppLovinAdClickListener r2) {
        com.applovin.impl.adview.a r0 = this.a;
        if (r0 == null) goto L6;
        r0.a(r2);
        return;
    }

    public void setAdDisplayListener(AppLovinAdDisplayListener r2) {
        com.applovin.impl.adview.a r0 = this.a;
        if (r0 == null) goto L6;
        r0.a(r2);
        return;
    }

    public void setAdLoadListener(AppLovinAdLoadListener r2) {
        com.applovin.impl.adview.a r0 = this.a;
        if (r0 == null) goto L6;
        r0.a(r2);
        return;
    }

    public void setAdViewEventListener(AppLovinAdViewEventListener r2) {
        com.applovin.impl.adview.a r0 = this.a;
        if (r0 == null) goto L6;
        r0.a(r2);
        return;
    }

    public void setExtraInfo(@NonNull String r2, @Nullable Object r3) {
        if (r2 == null) goto L8;
        com.applovin.impl.adview.a r0 = this.a;
        if (r0 == null) goto L9;
        r0.a(r2, r3);
        return;
    L9:
        return;
    L8:
        throw new IllegalArgumentException("No key specified");
    }

    @Override // android.view.View
    public String toString() {
        return "AppLovinAdView{zoneId='" + getZoneId() + "\", size=" + getSize() + '}';
    }
}
