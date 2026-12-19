package com.tp.ads;

import android.view.View;
import com.tp.adx.open.TPInnerAdListener;
import com.tp.adx.sdk.InnerMediaVideoMgr;

/* JADX INFO: loaded from: classes4.dex */
public class z implements View.OnClickListener {
    public final /* synthetic */ InnerMediaVideoMgr a;

    public z(InnerMediaVideoMgr r1) {
        this.a = r1;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r2) {
        h0.a().h(this.a.k);
        InnerMediaVideoMgr r3 = this.a;
        a r0 = r3.n;
        if (r0 == null) goto L5;
        r0.stopAd(r3.z);
        this.a.n.release();
    L5:
        TPInnerAdListener r4 = this.a.e;
        if (r4 == null) goto L9;
        r4.onSkip();
        this.a.e.onVideoEnd();
        return;
    }
}
