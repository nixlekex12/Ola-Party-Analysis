package com.facebook.ads.redexgen.X;

import android.view.View;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.MediaViewVideoRenderer;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class V5 implements JO {
    public V5() {
    }

    @Override // com.facebook.ads.redexgen.X.JO
    public final boolean AGK(View r2) {
        if ((r2 instanceof MediaViewVideoRenderer) == false) goto L5;
    L10:
        return true;
    L5:
        if ((r2 instanceof AdOptionsView) == true) goto L10;
        if ((r2 instanceof C3C) == true) goto L10;
        if ((r2 instanceof C3560Px) == true) goto L10;
        return false;
    }
}
