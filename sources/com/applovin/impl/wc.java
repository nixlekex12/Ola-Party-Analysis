package com.applovin.impl;

import android.R;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.mediation.adapter.listeners.MaxAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxAppOpenAdapterListener;
import com.applovin.mediation.adapter.listeners.MaxInterstitialAdapterListener;
import okio.Segment;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public abstract class wc extends Activity implements vc.a {
    protected com.applovin.impl.sdk.k a;
    protected vc b;
    protected xc c;
    private MaxAdapterListener d;

    public wc() {
        this.c = new xc(null);
    }

    private void a(String r3) {
        MaxAdapterError r0 = new MaxAdapterError(-4205, "Null hybrid ad view (" + r3 + ")");
        MaxAdapterListener r4 = this.d;
        if ((r4 instanceof MaxInterstitialAdapterListener) == false) goto L6;
        ((MaxInterstitialAdapterListener) r4).onInterstitialAdDisplayFailed(r0);
    L8:
        finish();
        return;
    L6:
        if ((r4 instanceof MaxAppOpenAdapterListener) == false) goto L11;
        ((MaxAppOpenAdapterListener) r4).onAppOpenAdDisplayFailed(r0);
        goto L8
    L11:
        throw new IllegalStateException("Failed to fire display failed callback (" + this.d + "): neither interstitial nor app open ad");
    }

    protected void a(View r2, String r3) {
        if (r2 != null) goto L5;
        a(r3);
        return;
    L5:
        ((ViewGroup) findViewById(R.id.content)).addView(r2);
        this.b.bringToFront();
        MaxAdapterListener r4 = this.d;
        if ((r4 instanceof MaxInterstitialAdapterListener) == false) goto L9;
        ((MaxInterstitialAdapterListener) r4).onInterstitialAdDisplayed();
        return;
    L9:
        if ((r4 instanceof MaxAppOpenAdapterListener) == false) goto L13;
        ((MaxAppOpenAdapterListener) r4).onAppOpenAdDisplayed();
        return;
    L13:
        throw new IllegalStateException("Failed to fire display callback (" + this.d + "): neither interstitial nor app open ad");
    }

    @Override // com.applovin.impl.vc.a
    public void a(vc r1) {
        if (isFinishing() == true) goto L6;
        finish();
        return;
    }

    protected void a(xc r1, com.applovin.impl.sdk.k r2, MaxAdapterListener r3) {
        this.a = r2;
        this.c = r1;
        this.d = r3;
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle r3) {
        super.onCreate(r3);
        boolean r4 = true;
        requestWindowFeature(1);
        getWindow().setFlags(Segment.SHARE_MINIMUM, Segment.SHARE_MINIMUM);
        getWindow().addFlags(16777216);
        getWindow().addFlags(TJ.FLAG_FORCESSE3);
        ViewGroup r0 = (ViewGroup) findViewById(R.id.content);
        r0.setBackgroundColor(this.c.a());
        com.applovin.impl.sdk.k r1 = this.a;
        if (r1 == null) goto L5;
        r4 = ((Boolean) r1.a(oj.I2)).booleanValue();
    L5:
        r.a(r4, this);
        vc r5 = new vc(this.c, this);
        this.b = r5;
        r5.setListener(this);
        this.b.setVisibility(4);
        r0.addView(this.b);
        ar.a(this.b, this.c.b());
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        MaxAdapterListener r0 = this.d;
        if (r0 != null) goto L5;
    L12:
        super.onDestroy();
        return;
    L5:
        if ((r0 instanceof MaxInterstitialAdapterListener) == false) goto L8;
        ((MaxInterstitialAdapterListener) r0).onInterstitialAdHidden();
        goto L12
    L8:
        if ((r0 instanceof MaxAppOpenAdapterListener) == false) goto L11;
        ((MaxAppOpenAdapterListener) r0).onAppOpenAdHidden();
        goto L12
    L11:
        throw new IllegalStateException("Failed to fire hidden callback (" + this.d + "): neither interstitial nor app open ad");
    }
}
