package com.tp.ads;

import com.tp.adx.open.TPInnerAdListener;
import com.tp.adx.sdk.InnerSplashMgr;
import com.tp.adx.sdk.event.InnerSendEventMessage;
import com.tp.vast.VastManager;
import com.tp.vast.VastVideoConfig;

/* JADX INFO: loaded from: classes4.dex */
public class e0 implements VastManager.VastManagerListener {
    public final /* synthetic */ VastManager a;
    public final /* synthetic */ long b;
    public final /* synthetic */ InnerSplashMgr c;

    public e0(InnerSplashMgr r1, VastManager r2, long r3) {
        this.c = r1;
        this.a = r2;
        this.b = r3;
    }

    @Override // com.tp.vast.VastManager.VastManagerListener
    public void onVastVideoConfigurationPrepared(VastVideoConfig r7) {
        InnerSplashMgr r0 = this.c;
        InnerSendEventMessage r1 = r0.n;
        if (r1 == null) goto L5;
        String r2 = r1.getRequestId();
    L6:
        r0.a(r2);
        if (r7 == null) goto L15;
        if (r7.getDiskMediaFileUrl() == null) goto L15;
        InnerSendEventMessage r3 = this.c.n;
        if (r3 == null) goto L35;
        r3.sendDownloadAdEnd("5840", 1, this.b);
    L35:
        InnerSplashMgr r4 = this.c;
        r4.r = r7;
        r4.a(r4.o, r7);
        InnerSplashMgr r5 = this.c;
        if (r5.e == null) goto L39;
        r5.s = true;
        r5.n.sendLoadAdNetworkEnd(1);
        g0.c(this.c.o, VastManager.getVastNetworkMediaUrl(r7));
        this.c.e.onAdLoaded();
        return;
    L39:
        return;
    L15:
        if (this.c.n == null) goto L20;
        if (this.a.isStartDownload() == false) goto L20;
        this.c.n.sendDownloadAdEnd("5840", 18, this.b);
    L20:
        if (this.c.o.getAdm().contains("<VAST") == false) goto L27;
        TPInnerAdListener r8 = this.c.e;
        if (r8 == null) goto L24;
    L23:
        q.a(1006, "ad media source download fail", r8);
    L24:
        this.c.n.sendLoadAdNetworkEnd(17);
        return;
    L27:
        if (this.c.o.getAdm().startsWith("<") == false) goto L29;
    L34:
        InnerSplashMgr.a(this.c, true);
        goto L35
    L29:
        if (this.c.o.getAdm().contains("mraid.js") == true) goto L34;
        r8 = this.c.e;
        if (r8 == null) goto L24;
    L5:
        r2 = "";
        goto L6
    }

    @Override // com.tp.vast.VastManager.VastManagerListener
    public void onVastVideoDownloadStart() {
        this.c.n.sendDownloadAdStart("5830");
    }
}
