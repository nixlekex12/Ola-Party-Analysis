package com.tp.ads;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import com.tp.adx.open.TPInnerAdListener;
import com.tp.adx.sdk.InnerMediaVideoMgr;
import com.tp.adx.sdk.bean.InnerAdMediaInfo;
import com.tp.adx.sdk.bean.TPPayloadInfo;
import com.tp.adx.sdk.common.GlobalInner;
import com.tp.adx.sdk.event.InnerSendEventMessage;
import com.tp.adx.sdk.util.ResourceUtils;
import com.tp.vast.VastManager;
import com.tp.vast.VastTracker;
import com.tp.vast.VastVideoConfig;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class a0 implements VastManager.VastManagerListener {
    public final /* synthetic */ VastManager a;
    public final /* synthetic */ long b;
    public final /* synthetic */ TPPayloadInfo.SeatBid.Bid c;
    public final /* synthetic */ InnerMediaVideoMgr d;

    public a0(InnerMediaVideoMgr r1, VastManager r2, long r3, TPPayloadInfo.SeatBid.Bid r5) {
        this.d = r1;
        this.a = r2;
        this.b = r3;
        this.c = r5;
    }

    @Override // com.tp.vast.VastManager.VastManagerListener
    public void onVastVideoConfigurationPrepared(VastVideoConfig r6) {
        InnerMediaVideoMgr r0 = this.d;
        InnerSendEventMessage r1 = r0.h;
        if (r1 == null) goto L5;
        String r2 = r1.getRequestId();
    L6:
        r0.a(r2);
        if (r6 == null) goto L59;
        if (this.d.o == false) goto L13;
        if (r6.getDiskMediaFileUrl() == null) goto L59;
    L13:
        if (this.d.o == false) goto L15;
    L17:
        this.d.k = r6;
        TPPayloadInfo.SeatBid.Bid r3 = this.c;
        if (r3 != null) goto L20;
    L34:
        InnerSendEventMessage r4 = this.d.h;
        if (r4 == null) goto L37;
        r4.sendDownloadAdEnd("5840", 1, this.b);
    L37:
        InnerMediaVideoMgr r5 = this.d;
        if (r5.e == null) goto L77;
        InnerMediaVideoMgr.e(r5, true);
        g0.c(this.c, VastManager.getVastNetworkMediaUrl(r6));
        this.d.e.onAdLoaded();
        InnerMediaVideoMgr r7 = this.d;
        if (r7.o == false) goto L42;
        String r8 = r6.getDiskMediaFileUrl();
    L43:
        r7.z = new InnerAdMediaInfo(r8);
        InnerMediaVideoMgr r9 = this.d;
        a r10 = r9.n;
        if (r10 == null) goto L46;
        r10.addCallback(r9.B);
        InnerMediaVideoMgr r11 = this.d;
        r11.n.loadAd(r11.z, null);
    L46:
        InnerMediaVideoMgr r12 = this.d;
        r12.getClass();
        Context r13 = GlobalInner.getInstance().getContext();
        ViewGroup r14 = (ViewGroup) LayoutInflater.from(r13).inflate(ResourceUtils.getLayoutIdByName(r13, r12.A), null);
        r12.v = r14;
        if (r14 == null) goto L78;
        Button r15 = (Button) r14.findViewById(ResourceUtils.getViewIdByName(r13, "tp_inner_detail"));
        if (r15 == null) goto L51;
        r15.setOnClickListener(new x(r12));
    L51:
        r12.x = (Button) r12.v.findViewById(ResourceUtils.getViewIdByName(r13, "tp_inner_time"));
        ImageView r16 = (ImageView) r12.v.findViewById(ResourceUtils.getViewIdByName(r13, "tp_inner_privacy_tips"));
        if (r16 == null) goto L54;
        r16.setOnClickListener(new y(r12));
    L54:
        Button r17 = (Button) r12.v.findViewById(ResourceUtils.getViewIdByName(r13, "tp_inner_skip"));
        r12.y = r17;
        if (r17 == null) goto L79;
        r17.setOnClickListener(new z(r12));
        return;
    L79:
        return;
    L78:
        return;
    L42:
        r8 = r6.getNetworkMediaFileUrl();
        goto L43
    L77:
        return;
    L20:
        if (r3.getExt() != null) goto L22;
        r3.setExt(new TPPayloadInfo.SeatBid.Bid.Ext());
    L22:
        Iterator<VastTracker> r18 = r6.getImpressionTrackers().iterator();
    L24:
        if (r18.hasNext() == false) goto L28;
        VastTracker r19 = r18.next();
        if (TextUtils.isEmpty(r19.getContent()) == true) goto L24;
        r3.getExt().getImpurl().add(r19.getContent());
        goto L24
    L28:
        Iterator<VastTracker> r20 = r6.getClickTrackers().iterator();
    L30:
        if (r20.hasNext() == false) goto L34;
        VastTracker r21 = r20.next();
        if (TextUtils.isEmpty(r21.getContent()) == true) goto L30;
        r3.getExt().getClkurl().add(r21.getContent());
        goto L30
    L15:
        if (TextUtils.isEmpty(r6.getNetworkMediaFileUrl()) == false) goto L17;
    L59:
        if (this.d.h != null) goto L61;
    L63:
        TPInnerAdListener r22 = this.d.e;
        if (r22 == null) goto L80;
        q.a(1006, "ad media source download fail", r22);
        return;
    L80:
        return;
    L61:
        if (this.a.isStartDownload() == false) goto L63;
        this.d.h.sendDownloadAdEnd("5840", 18, this.b);
        goto L63
    L5:
        r2 = "";
        goto L6
    }

    @Override // com.tp.vast.VastManager.VastManagerListener
    public void onVastVideoDownloadStart() {
        this.d.h.sendDownloadAdStart("5830");
    }
}
