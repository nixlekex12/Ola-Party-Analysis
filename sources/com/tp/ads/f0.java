package com.tp.ads;

import android.util.Log;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.tp.adx.sdk.InnerSplashMgr;
import com.tp.common.InnerImpressionUtils;

/* JADX INFO: loaded from: classes4.dex */
public class f0 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ ViewTreeObserver a;
    public final /* synthetic */ ViewGroup b;
    public final /* synthetic */ InnerSplashMgr c;

    public f0(InnerSplashMgr r1, ViewTreeObserver r2, ViewGroup r3) {
        this.c = r1;
        this.a = r2;
        this.b = r3;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        if (this.a.isAlive() == false) goto L5;
        this.a.removeOnGlobalLayoutListener(this);
    L5:
        InnerSplashMgr r0 = this.c;
        if (r0.a(r0.o) == false) goto L9;
        this.c.b("900");
        return;
    L9:
        StringBuilder r1 = b.a("mIsShowing = ");
        r1.append(this.c.x);
        Log.i("InnerSDK", r1.toString());
        InnerSplashMgr r2 = this.c;
        if (r2.x == false) goto L12;
        return;
    L12:
        InnerSplashMgr.b(r2, true);
        if (InnerImpressionUtils.isDefaultImpressionSetting(this.c.m) == false) goto L15;
        InnerSplashMgr r3 = this.c;
        r3.y = this.b;
        r3.e();
        return;
    L15:
        this.c.a(this.b);
    }
}
