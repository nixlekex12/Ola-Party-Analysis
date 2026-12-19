package com.applovin.mediation.hybridAds;

import android.os.Bundle;
import android.view.View;
import com.applovin.impl.sdk.k;
import com.applovin.impl.wc;
import com.applovin.impl.xc;
import com.applovin.mediation.adapter.listeners.MaxAdapterListener;

/* JADX INFO: loaded from: classes.dex */
public class MaxHybridMRecAdActivity extends wc {
    private View f;

    public MaxHybridMRecAdActivity() {
    }

    public void a(xc r1, View r2, k r3, MaxAdapterListener r4) {
        super.a(r1, r3, r4);
        this.f = r2;
    }

    @Override // com.applovin.impl.wc, android.app.Activity
    protected void onCreate(Bundle r2) {
        super.onCreate(r2);
        a(this.f, "MaxHybridMRecAdActivity");
    }
}
