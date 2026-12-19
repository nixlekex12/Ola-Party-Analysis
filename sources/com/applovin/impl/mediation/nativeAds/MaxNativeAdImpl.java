package com.applovin.impl.mediation.nativeAds;

import android.view.View;
import androidx.annotation.Nullable;
import com.applovin.impl.mediation.ads.b;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class MaxNativeAdImpl {
    private b adViewTracker;
    private List<View> clickableViews;

    public MaxNativeAdImpl() {
    }

    @Nullable
    public b getAdViewTracker() {
        return this.adViewTracker;
    }

    @Nullable
    public List<View> getClickableViews() {
        return this.clickableViews;
    }

    public void setAdViewTracker(b r1) {
        this.adViewTracker = r1;
    }

    public void setClickableViews(List<View> r1) {
        this.clickableViews = r1;
    }
}
