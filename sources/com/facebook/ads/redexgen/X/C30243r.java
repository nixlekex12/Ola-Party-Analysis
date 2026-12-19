package com.facebook.ads.redexgen.X;

import android.os.Build;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3r, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C30243r extends C3263Eb {
    public C30243r(C3780Yn r1) {
        super(r1);
        setCarouselLayoutManager(r1);
    }

    public AbstractC3615Sa getFullscreenCarouselRecyclerViewAdapter() {
        getAdapter();
        if (0 == 0) goto L6;
        getAdapter();
        return null;
    L6:
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.C3263Eb
    public /* bridge */ /* synthetic */ AbstractC30464o getLayoutManager() {
        return getLayoutManager();
    }

    @Override // com.facebook.ads.redexgen.X.C3263Eb
    public C3806Zo getLayoutManager() {
        return (C3806Zo) super.getLayoutManager();
    }

    public AbstractC30514t getOnScrollListener() {
        return new US(this);
    }

    private void setCarouselLayoutManager(C3780Yn r4) {
        C3806Zo r2 = new C3806Zo(r4, 0, false);
        if (Build.VERSION.SDK_INT < 24) goto L5;
        r2.A1R(true);
    L5:
        super.setLayoutManager(r2);
    }

    @Override // com.facebook.ads.redexgen.X.C3263Eb
    public void setLayoutManager(AbstractC30464o r1) {
    }
}
