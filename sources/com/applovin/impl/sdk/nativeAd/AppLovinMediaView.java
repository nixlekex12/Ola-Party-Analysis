package com.applovin.impl.sdk.nativeAd;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.StrictMode;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.applovin.impl.adview.AppLovinTouchToClickListener;
import com.applovin.impl.bq;
import com.applovin.impl.oj;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.t;
import com.applovin.impl.sdk.utils.ImageViewUtils;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ViewConstructor"})
public class AppLovinMediaView extends FrameLayout {
    protected final ImageView imageView;
    protected final t logger;
    protected final k sdk;

    public AppLovinMediaView(AppLovinNativeAdImpl r5, k r6, Context r7) {
        super(r7);
        setBackgroundColor(-16777216);
        this.sdk = r6;
        this.logger = r6.L();
        LayoutInflater.from(r7).inflate(R.layout.applovin_native_ad_media_view, this, true);
        Uri r0 = r5.getMainImageUri();
        bq r1 = r5.getVastAd();
        if (r1 == null) goto L5;
        Uri r2 = r1.s0();
    L6:
        if (r0 != null) goto L11;
        if (r2 != null) goto L11;
        throw new IllegalStateException("AppLovin native ad missing image AND video resources");
    L11:
        StrictMode.ThreadPolicy r3 = StrictMode.allowThreadDiskReads();
        if (((Boolean) r6.a(oj.S2)).booleanValue() == false) goto L14;
        setOnTouchListener(new AppLovinTouchToClickListener(r6, oj.D0, r7, r5));
    L15:
        ImageView r8 = (ImageView) findViewById(R.id.image_view);
        this.imageView = r8;
        if (r0 == null) goto L18;
        ImageViewUtils.setAndDownscaleImageUri(r8, r0);
    L18:
        StrictMode.setThreadPolicy(r3);
        return;
    L14:
        setOnClickListener(r5);
        goto L15
    L5:
        r2 = null;
        goto L6
    }

    public void destroy() {
        setOnClickListener(null);
        setOnTouchListener(null);
        removeAllViews();
    }

    public float getAspectRatio() {
        ImageView r0 = this.imageView;
        if (r0 == null) goto L8;
        Drawable r1 = r0.getDrawable();
        if (r1 != null) goto L7;
        return 0.0f;
    L7:
        return r1.getIntrinsicWidth() / r1.getIntrinsicHeight();
    L8:
        return 0.0f;
    }
}
