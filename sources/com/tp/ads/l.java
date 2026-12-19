package com.tp.ads;

import android.util.Log;
import com.tp.adx.sdk.ui.InnerActivity;
import com.tp.common.InnerImpressionUtils;

/* JADX INFO: loaded from: classes4.dex */
public class l implements Runnable {
    public final /* synthetic */ InnerActivity a;

    public l(InnerActivity r1) {
        this.a = r1;
    }

    @Override // java.lang.Runnable
    public void run() {
        InnerActivity r0 = this.a;
        if (r0.z == true) goto L5;
        return;
    L5:
        if (r0.a0 == true) goto L10;
        r0.W++;
        StringBuilder r1 = b.a("valid count  = ");
        r1.append(InnerImpressionUtils.getValidCount(this.a.B));
        Log.i("InnerSDK", r1.toString());
        InnerActivity r2 = this.a;
        if (r2.W < InnerImpressionUtils.getValidCount(r2.B)) goto L9;
        this.a.n();
        return;
    L9:
        r0 = this.a;
    L10:
        InnerActivity.d(r0);
    }
}
