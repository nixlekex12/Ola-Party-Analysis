package com.applovin.impl.sdk.nativeAd;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.utils.ImageViewUtils;
import com.applovin.impl.up;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ViewConstructor"})
public class AppLovinOptionsView extends FrameLayout implements View.OnClickListener {
    private final Uri privacyDestinationUri;
    private final k sdk;

    public AppLovinOptionsView(AppLovinNativeAdImpl r3, k r4, Context r5) {
        super(r5);
        this.sdk = r4;
        this.privacyDestinationUri = r3.getPrivacyDestinationUri();
        ImageView r6 = new ImageView(getContext());
        r6.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        Uri r7 = r3.getPrivacyIconUri();
        if (r7 == null) goto L5;
        ImageViewUtils.setImageUri(r6, r7, r4);
    L6:
        addView(r6);
        setOnClickListener(this);
        return;
    L5:
        r6.setImageResource(R.drawable.applovin_ic_privacy_icon_layered_list);
        goto L6
    }

    public void destroy() {
        setOnClickListener(null);
        removeAllViews();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r3) {
        up.a(this.privacyDestinationUri, k.k(), this.sdk);
    }
}
