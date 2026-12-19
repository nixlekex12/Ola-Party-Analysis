package com.applovin.mediation.hybridAds;

import android.os.Bundle;
import com.applovin.impl.kn;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sm;
import com.applovin.impl.wc;
import com.applovin.impl.xc;
import com.applovin.mediation.adapter.listeners.MaxAdapterListener;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.mediation.nativeAds.MaxNativeAdViewBinder;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
public class MaxHybridNativeAdActivity extends wc {
    private MaxNativeAdView f;

    class a implements Runnable {
        final /* synthetic */ MaxNativeAd a;
        final /* synthetic */ MaxHybridNativeAdActivity b;

        a(MaxHybridNativeAdActivity r1, MaxNativeAd r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.prepareForInteraction(MaxHybridNativeAdActivity.a(this.b).getClickableViews(), MaxHybridNativeAdActivity.a(this.b)) == true) goto L6;
            this.a.prepareViewForInteraction(MaxHybridNativeAdActivity.a(this.b));
            return;
        }
    }

    public MaxHybridNativeAdActivity() {
    }

    static /* synthetic */ MaxNativeAdView a(MaxHybridNativeAdActivity r0) {
        return r0.f;
    }

    public void a(xc r2, MaxNativeAd r3, k r4, MaxAdapterListener r5) {
        super.a(r2, r4, r5);
        MaxNativeAdView r6 = new MaxNativeAdView(r3, new MaxNativeAdViewBinder.Builder(R.layout.max_hybrid_native_ad_view).setTitleTextViewId(R.id.applovin_native_title_text_view).setBodyTextViewId(R.id.applovin_native_body_text_view).setAdvertiserTextViewId(R.id.applovin_native_advertiser_text_view).setIconImageViewId(R.id.applovin_native_icon_image_view).setMediaContentViewGroupId(R.id.applovin_native_media_content_view).setOptionsContentViewGroupId(R.id.applovin_native_options_view).setCallToActionButtonId(R.id.applovin_native_cta_button).build(), this);
        this.f = r6;
        r6.renderCustomNativeAdView(r3);
        a r7 = new a(this, r3);
        if (r3.shouldPrepareViewForInteractionOnMainThread() == false) goto L5;
        runOnUiThread(r7);
        return;
    L5:
        r4.l0().a(new kn(r4, "MaxHybridNativeAdPrepareForInteraction", r7), sm.b.c);
    }

    @Override // com.applovin.impl.wc, android.app.Activity
    protected void onCreate(Bundle r2) {
        super.onCreate(r2);
        a(this.f, "MaxHybridNativeAdActivity");
    }
}
