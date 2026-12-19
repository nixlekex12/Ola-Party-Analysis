package com.tp.ads;

import android.view.ViewTreeObserver;
import com.tp.adx.sdk.InnerBannerMgr;
import com.tp.adx.sdk.util.InnerLog;
import com.tp.common.InnerImpressionUtils;

/* JADX INFO: loaded from: classes4.dex */
public class u implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ ViewTreeObserver a;
    public final /* synthetic */ InnerBannerMgr b;

    public u(InnerBannerMgr r1, ViewTreeObserver r2) {
        this.b = r1;
        this.a = r2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        if (this.a.isAlive() == false) goto L5;
        this.a.removeOnGlobalLayoutListener(this);
    L5:
        InnerBannerMgr r0 = this.b;
        if (r0.a(r0.t) == false) goto L9;
        this.b.s.sendShowEndAd(14);
        return;
    L9:
        StringBuilder r1 = b.a("adx banner ");
        r1.append(this.b.h.getWidth());
        r1.append(" height = ");
        r1.append(this.b.h.getHeight());
        InnerLog.d(r1.toString());
        InnerBannerMgr r2 = this.b;
        if (r2.j == false) goto L12;
        return;
    L12:
        InnerBannerMgr.a(r2, true);
        if (InnerImpressionUtils.isDefaultImpressionSetting(this.b.r) == false) goto L15;
        this.b.e();
        return;
    L15:
        InnerBannerMgr r3 = this.b;
        InnerBannerMgr.a(r3, r3.h);
    }
}
