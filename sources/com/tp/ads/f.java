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
import com.tp.adx.sdk.common.GlobalInner;
import com.tp.adx.sdk.ui.InnerActivity;
import com.tp.vast.VastVideoConfig;
import com.tp.vast.ViewabilityVendor;
import java.net.URL;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class f implements Runnable {
    public final /* synthetic */ InnerActivity a;

    public f(InnerActivity r1) {
        this.a = r1;
    }

    @Override // java.lang.Runnable
    public void run() {
        Set<ViewabilityVendor> r0 = this.a.c.getViewabilityVendors();     // Catch: Throwable -> L38
        if (r0 == null) goto L7;
        Iterator<ViewabilityVendor> r1 = r0.iterator();     // Catch: Throwable -> L38
        if (r1.hasNext() == false) goto L7;
        ViewabilityVendor r2 = r1.next();     // Catch: Throwable -> L38
        String r3 = r2.getVendorKey();     // Catch: Throwable -> L38
        String r4 = r2.getVerificationParameters();     // Catch: Throwable -> L38
        URL r5 = r2.getJavascriptResourceUrl();     // Catch: Throwable -> L38
        String r6 = r3;
        String r7 = r4;
    L8:
        InnerActivity r8 = this.a;     // Catch: Throwable -> L38
        if (r8.u == true) goto L32;
        VastVideoConfig r9 = r8.c;     // Catch: Throwable -> L38
        if (r9 != null) goto L13;
    L15:
        boolean r10 = false;
    L16:
        InnerActivity r11 = this.a;     // Catch: Throwable -> L38
        Context r12 = GlobalInner.getInstance().getContext();     // Catch: Throwable -> L38
        if (r10 == false) goto L19;
        CreativeType r13 = CreativeType.VIDEO;     // Catch: Throwable -> L38
    L20:
        r11.L = AdSessionUtil.getNativeAdSession(r12, r5, r7, r6, null, r13);     // Catch: Throwable -> L38
        InnerActivity r14 = this.a;     // Catch: Throwable -> L38
        AdSession r15 = r14.L;     // Catch: Throwable -> L38
        if (r15 == null) goto L40;
        r14.M = AdEvents.createAdEvents(r15);     // Catch: Throwable -> L38
        InnerActivity r16 = this.a;     // Catch: Throwable -> L38
        r16.N = MediaEvents.createMediaEvents(r16.L);     // Catch: Throwable -> L38
        if (r10 == false) goto L27;
        InnerActivity r17 = this.a;     // Catch: Throwable -> L38
        TPInnerMediaView r18 = r17.a;     // Catch: Throwable -> L38
        if (r18 == null) goto L27;
        r18.setMediaEvent(r17.L, r17.N);     // Catch: Throwable -> L38
    L27:
        InnerActivity r19 = this.a;     // Catch: Throwable -> L38
        r19.L.registerAdView(r19.w);     // Catch: Throwable -> L38
        InnerActivity.k(this.a);     // Catch: Throwable -> L38
        this.a.L.start();     // Catch: Throwable -> L38
        InnerActivity r20 = this.a;     // Catch: Throwable -> L38
        AdEvents r21 = r20.M;     // Catch: Throwable -> L38
        if (r21 == null) goto L41;
        if (r10 == false) goto L31;
        this.a.M.loaded(VastProperties.createVastPropertiesForSkippableMedia(Float.valueOf(r20.y * 1000).floatValue(), true, Position.STANDALONE));     // Catch: Throwable -> L38
        return;
    L31:
        r21.loaded();     // Catch: Throwable -> L38
        return;
    L41:
        return;
    L40:
        return;
    L19:
        r13 = CreativeType.NATIVE_DISPLAY;     // Catch: Throwable -> L38
        goto L20
    L13:
        if (TextUtils.isEmpty(r9.getDiskMediaFileUrl()) == true) goto L15;
        r10 = true;
        goto L16
    L32:
        r8.L = AdSessionUtil.getNativeAdSession(GlobalInner.getInstance().getContext(), r5, r7, r6, null, CreativeType.HTML_DISPLAY);     // Catch: Throwable -> L38
        InnerActivity r22 = this.a;     // Catch: Throwable -> L38
        AdSession r23 = r22.L;     // Catch: Throwable -> L38
        if (r23 == null) goto L44;
        r23.registerAdView(r22.x);     // Catch: Throwable -> L38
        InnerActivity r24 = this.a;     // Catch: Throwable -> L38
        r24.M = AdEvents.createAdEvents(r24.L);     // Catch: Throwable -> L38
        InnerActivity.k(this.a);     // Catch: Throwable -> L38
        this.a.L.start();     // Catch: Throwable -> L38
        AdEvents r25 = this.a.M;     // Catch: Throwable -> L38
        if (r25 == null) goto L45;
        r25.loaded();     // Catch: Throwable -> L38
        return;
    L45:
        return;
    L44:
        return;
    L7:
        r5 = null;
        r7 = null;
        r6 = null;
        goto L8
    }
}
