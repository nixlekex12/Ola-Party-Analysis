package com.tp.ads;

import com.tp.adx.open.TPInnerAdListener;
import com.tp.adx.sdk.InnerBannerMgr;
import com.tp.adx.sdk.bean.TPPayloadInfo;
import com.tp.adx.sdk.event.InnerSendEventMessage;
import com.tp.adx.sdk.util.InnerLog;

/* JADX INFO: loaded from: classes4.dex */
public class t implements Runnable {
    public final /* synthetic */ InnerBannerMgr a;

    public t(InnerBannerMgr r1) {
        this.a = r1;
    }

    @Override // java.lang.Runnable
    public void run() {
    L17:
        TPInnerAdListener r0 = this.a.e;
        if (r0 == null) goto L24;
        q.a(1007, "webview package not found", r0);
        return;
    L24:
        return;
    L3:
        if (this.a.c() != 1) goto L6;
        this.a.a();     // Catch: Throwable -> L17
        return;
    L6:
        if (this.a.t.getAdm().contains("mraid.js") == false) goto L9;
        TPPayloadInfo.SeatBid.Bid r1 = this.a.t;     // Catch: Throwable -> L17
        r1.setAdm(r1.getAdm().replace("src=\"mraid.js\">", ">" + c.a));     // Catch: Throwable -> L17
        InnerLog.v("InnerSDK", "adm:" + this.a.t.getAdm());     // Catch: Throwable -> L17
        InnerBannerMgr r2 = this.a;     // Catch: Throwable -> L17
        r2.getClass();     // Catch: Throwable -> L17
        r2.i = new com.tp.adx.sdk.ui.c(r2.h.getContext());     // Catch: Throwable -> L17
    L8:
        r2.prepareView();     // Catch: Throwable -> L17
        TPInnerAdListener r3 = this.a.e;     // Catch: Throwable -> L17
        if (r3 == null) goto L13;
        r3.onAdLoaded();     // Catch: Throwable -> L17
    L13:
        InnerSendEventMessage r4 = this.a.s;     // Catch: Throwable -> L17
        if (r4 == null) goto L23;
        r4.sendLoadAdNetworkEnd(1);     // Catch: Throwable -> L17
        return;
    L23:
        return;
    L9:
        r2 = this.a;     // Catch: Throwable -> L17
        r2.getClass();     // Catch: Throwable -> L17
        r2.i = new com.tp.adx.sdk.ui.b(r2.h.getContext(), true);     // Catch: Throwable -> L17
        goto L8
    }
}
