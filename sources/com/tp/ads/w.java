package com.tp.ads;

import android.text.TextUtils;
import com.tp.adx.open.TPInnerAdListener;
import com.tp.adx.sdk.InnerFullScreenMgr;
import com.tp.adx.sdk.bean.TPPayloadInfo;
import com.tp.adx.sdk.event.InnerSendEventMessage;
import com.tp.vast.VastManager;
import com.tp.vast.VastTracker;
import com.tp.vast.VastVideoConfig;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class w implements VastManager.VastManagerListener {
    public final /* synthetic */ VastManager a;
    public final /* synthetic */ long b;
    public final /* synthetic */ TPPayloadInfo.SeatBid.Bid c;
    public final /* synthetic */ InnerFullScreenMgr d;

    public w(InnerFullScreenMgr r1, VastManager r2, long r3, TPPayloadInfo.SeatBid.Bid r5) {
        this.d = r1;
        this.a = r2;
        this.b = r3;
        this.c = r5;
    }

    @Override // com.tp.vast.VastManager.VastManagerListener
    public void onVastVideoConfigurationPrepared(VastVideoConfig r7) {
        InnerFullScreenMgr r0 = this.d;
        InnerSendEventMessage r1 = r0.i;
        if (r1 == null) goto L5;
        String r2 = r1.getRequestId();
    L6:
        r0.a(r2);
        if (r7 == null) goto L15;
        if (r7.getDiskMediaFileUrl() == null) goto L15;
        InnerSendEventMessage r3 = this.d.i;
        if (r3 == null) goto L35;
        r3.sendDownloadAdEnd("5840", 1, this.b);
    L35:
        this.d.k = r7;
        TPPayloadInfo.SeatBid.Bid r4 = this.c;
        if (r4 == null) goto L54;
        if (r7 == null) goto L54;
        if (r4.getExt() != null) goto L42;
        r4.setExt(new TPPayloadInfo.SeatBid.Bid.Ext());
    L42:
        Iterator<VastTracker> r5 = r7.getImpressionTrackers().iterator();
    L44:
        if (r5.hasNext() == false) goto L48;
        VastTracker r6 = r5.next();
        if (TextUtils.isEmpty(r6.getContent()) == true) goto L44;
        r4.getExt().getImpurl().add(r6.getContent());
        goto L44
    L48:
        Iterator<VastTracker> r8 = r7.getClickTrackers().iterator();
    L50:
        if (r8.hasNext() == false) goto L54;
        VastTracker r9 = r8.next();
        if (TextUtils.isEmpty(r9.getContent()) == true) goto L50;
        r4.getExt().getClkurl().add(r9.getContent());
    L54:
        InnerFullScreenMgr r10 = this.d;
        if (r10.e == null) goto L70;
        InnerFullScreenMgr.b(r10, true);
        g0.c(this.c, VastManager.getVastNetworkMediaUrl(r7));
        this.d.e.onAdLoaded();
        return;
    L70:
        return;
    L15:
        if (this.d.i == null) goto L20;
        if (this.a.isStartDownload() == false) goto L20;
        this.d.i.sendDownloadAdEnd("5840", 18, this.b);
    L20:
        if (this.c.getAdm().contains("<VAST") == false) goto L26;
        TPInnerAdListener r11 = this.d.e;
        if (r11 == null) goto L68;
        q.a(1006, "ad media source download fail", r11);
        return;
    L68:
        return;
    L26:
        if (this.c.getAdm().startsWith("<") == false) goto L28;
    L34:
        InnerFullScreenMgr.a(this.d, true);
        goto L35
    L28:
        if (this.c.getAdm().contains("mraid.js") == true) goto L34;
        TPInnerAdListener r12 = this.d.e;
        if (r12 == null) goto L69;
        q.a(1006, "ad media source download fail", r12);
        return;
    L69:
        return;
    L5:
        r2 = "";
        goto L6
    }

    @Override // com.tp.vast.VastManager.VastManagerListener
    public void onVastVideoDownloadStart() {
        this.d.i.sendDownloadAdStart("5830");
    }
}
