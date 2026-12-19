package com.tp.ads;

import android.content.Context;
import android.text.TextUtils;
import com.iab.omid.library.tradplus.adsession.AdEvents;
import com.iab.omid.library.tradplus.adsession.AdSession;
import com.iab.omid.library.tradplus.adsession.CreativeType;
import com.iab.omid.library.tradplus.adsession.media.MediaEvents;
import com.iab.omid.library.tradplus.adsession.media.Position;
import com.iab.omid.library.tradplus.adsession.media.VastProperties;
import com.tp.ads.adx.utils.AdSessionUtil;
import com.tp.adx.open.TPInnerMediaView;
import com.tp.adx.sdk.InnerNativeMgr;
import com.tp.adx.sdk.bean.TPNativeInfo;
import com.tp.adx.sdk.common.GlobalInner;
import java.net.URL;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class c0 implements Runnable {
    public final /* synthetic */ InnerNativeMgr a;

    public c0(InnerNativeMgr r1) {
        this.a = r1;
    }

    @Override // java.lang.Runnable
    public void run() {
        URL r1 = null;
        if (this.a.p.getEventTrackers() == null) goto L17;
        Iterator<TPNativeInfo.EventTracker> r0 = this.a.p.getEventTrackers().iterator();     // Catch: Throwable -> L40
        String r2 = null;
        String r3 = null;
    L6:
        if (r0.hasNext() == false) goto L16;
        TPNativeInfo.EventTracker r4 = r0.next();     // Catch: Throwable -> L40
        if (r4.getEvent() != 555) goto L6;
        if (r4.getMethod() != 2) goto L6;
        if (TextUtils.isEmpty(r4.getUrl()) == true) goto L6;
        r1 = new URL(r4.getUrl());     // Catch: Throwable -> L40
        TPNativeInfo.EventTracker.Ext r5 = r4.getExt();     // Catch: Throwable -> L40
        if (r5 == null) goto L6;
        r2 = r5.getVerification_parameters();     // Catch: Throwable -> L40
        r3 = r5.getVendorkey();     // Catch: Throwable -> L40
        goto L6
    L16:
        URL r6 = r1;
        String r7 = r2;
        String r8 = r3;
    L19:
        if (this.a.o.getVastVideoConfig() == null) goto L21;
        boolean r9 = true;
    L22:
        InnerNativeMgr r10 = this.a;     // Catch: Throwable -> L40
        Context r11 = GlobalInner.getInstance().getContext();     // Catch: Throwable -> L40
        if (r9 == false) goto L26;
        CreativeType r12 = CreativeType.VIDEO;     // Catch: Throwable -> L40
    L27:
        r10.i = AdSessionUtil.getNativeAdSession(r11, r6, r7, r8, null, r12);     // Catch: Throwable -> L40
        InnerNativeMgr r13 = this.a;     // Catch: Throwable -> L40
        AdSession r14 = r13.i;     // Catch: Throwable -> L40
        if (r14 == null) goto L53;
        r13.j = AdEvents.createAdEvents(r14);     // Catch: Throwable -> L40
        if (r9 == false) goto L34;
        InnerNativeMgr r15 = this.a;     // Catch: Throwable -> L40
        r15.k = MediaEvents.createMediaEvents(r15.i);     // Catch: Throwable -> L40
        InnerNativeMgr r16 = this.a;     // Catch: Throwable -> L40
        TPInnerMediaView r17 = r16.r;     // Catch: Throwable -> L40
        if (r17 == null) goto L34;
        r17.setMediaEvent(r16.i, r16.k);     // Catch: Throwable -> L40
    L34:
        this.a.i.start();     // Catch: Throwable -> L40
        AdEvents r18 = this.a.j;     // Catch: Throwable -> L40
        if (r18 == null) goto L54;
        if (r9 == false) goto L38;
        this.a.j.loaded(VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE));     // Catch: Throwable -> L40
        return;
    L38:
        r18.loaded();     // Catch: Throwable -> L40
        return;
    L54:
        return;
    L53:
        return;
    L26:
        r12 = CreativeType.NATIVE_DISPLAY;     // Catch: Throwable -> L40
        goto L27
    L21:
        r9 = false;
        goto L22
    L17:
        r6 = null;
        r7 = null;
        r8 = null;
        goto L19
    }
}
