package com.tp.ads;

import android.text.TextUtils;
import android.view.View;
import com.tp.adx.open.TPInnerAdListener;
import com.tp.adx.sdk.InnerMediaVideoMgr;
import com.tp.adx.sdk.common.GlobalInner;
import com.tp.adx.sdk.event.InnerSendEventMessage;
import com.tp.vast.VastManager;

/* JADX INFO: loaded from: classes4.dex */
public class x implements View.OnClickListener {
    public final /* synthetic */ InnerMediaVideoMgr a;

    public x(InnerMediaVideoMgr r1) {
        this.a = r1;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r5) {
        InnerMediaVideoMgr r6 = this.a;
        String r0 = r6.k.getClickThroughUrl();
        if (TextUtils.isEmpty(r0) == true) goto L19;
        InnerSendEventMessage r1 = r6.h;
        if (r1 == null) goto L8;
        r1.sendClickAdStart();
    L8:
        TPInnerAdListener r2 = r6.e;
        if (r2 == null) goto L11;
        r2.onAdClicked();
    L11:
        boolean r3 = r6.a(GlobalInner.getInstance().getContext(), r0, "", r6.b);
        InnerSendEventMessage r4 = r6.h;
        if (r4 == null) goto L17;
        if (r3 == false) goto L15;
        int r7 = 1;
    L16:
        r4.sendClickAdEnd(r7);
        goto L17
    L15:
        r7 = 32;
    L17:
        h0.a().d(r6.k);
        g0.b(r6.j, r6.h, VastManager.getVastNetworkMediaUrl(r6.k));
        return;
    }
}
