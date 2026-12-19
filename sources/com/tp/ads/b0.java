package com.tp.ads;

import android.util.Log;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.tp.adx.sdk.InnerNativeMgr;
import com.tp.common.InnerImpressionUtils;

/* JADX INFO: loaded from: classes4.dex */
public class b0 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ ViewTreeObserver a;
    public final /* synthetic */ ViewGroup b;
    public final /* synthetic */ InnerNativeMgr c;

    public b0(InnerNativeMgr r1, ViewTreeObserver r2, ViewGroup r3) {
        this.c = r1;
        this.a = r2;
        this.b = r3;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        if (this.a.isAlive() == false) goto L5;
        this.a.removeOnGlobalLayoutListener(this);
    L5:
        InnerNativeMgr r0 = this.c;
        if (r0.a(r0.n) == false) goto L9;
        this.c.b("900");
        return;
    L9:
        StringBuilder r1 = b.a("mIsShowing = ");
        r1.append(this.c.u);
        Log.i("InnerSDK", r1.toString());
        InnerNativeMgr r2 = this.c;
        if (r2.u == false) goto L12;
        return;
    L12:
        InnerNativeMgr.a(r2, true);
        if (InnerImpressionUtils.isDefaultImpressionSetting(this.c.l) == false) goto L15;
        InnerNativeMgr r3 = this.c;
        r3.v = this.b;
        r3.c();
        return;
    L15:
        this.c.a(this.b);
    }
}
