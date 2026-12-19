package com.tp.ads;

import android.view.ViewGroup;
import com.tp.adx.sdk.InnerBannerMgr;
import com.tp.common.InnerImpressionUtils;

/* JADX INFO: loaded from: classes4.dex */
public class r implements Runnable {
    public final /* synthetic */ ViewGroup a;
    public final /* synthetic */ InnerBannerMgr b;

    public r(InnerBannerMgr r1, ViewGroup r2) {
        this.b = r1;
        this.a = r2;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (InnerImpressionUtils.needViewVisible(this.b.r) == false) goto L6;
        InnerBannerMgr r0 = this.b;
        if (r0.a(r0.h, r0.t) == true) goto L6;
    L12:
        InnerBannerMgr.a(this.b, this.a);
        return;
    L6:
        InnerBannerMgr r1 = this.b;
        if (InnerImpressionUtils.isCover(r1.h, r1.r, r1.t.getW(), this.b.t.getH()) == true) goto L12;
        InnerBannerMgr r2 = this.b;
        int r3 = r2.C + 1;
        r2.C = r3;
        if (r3 < InnerImpressionUtils.getValidCount(r2.r)) goto L12;
        this.b.e();
    }
}
