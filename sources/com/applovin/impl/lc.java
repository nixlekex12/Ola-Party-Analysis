package com.applovin.impl;

import android.os.Bundle;
import com.applovin.adview.AppLovinAdView;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class lc {
    private final StringBuilder a;

    public lc() {
        this.a = new StringBuilder();
    }

    public lc a() {
        this.a.append("\n========================================");
        return this;
    }

    public lc a(Bundle r4) {
        if (r4 != null) goto L4;
        return this;
    L4:
        Iterator<String> r0 = r4.keySet().iterator();
    L6:
        if (r0.hasNext() == false) goto L8;
        String r1 = r0.next();
        a(r1, r4.get(r1));
        goto L6
    L8:
        return this;
    }

    public lc a(AppLovinAdView r4) {
        return a("Size", r4.getSize().getWidth() + "x" + r4.getSize().getHeight()).a("Alpha", Float.valueOf(r4.getAlpha())).a("Visibility", ar.a(r4.getVisibility()));
    }

    public lc a(be r5) {
        lc r0 = a("Network", r5.c()).a("Adapter Version", r5.y()).a("Format", r5.getFormat().getLabel()).a("Ad Unit ID", r5.getAdUnitId()).a("Placement", r5.getPlacement()).a("Network Placement", r5.S()).a("Serve ID", r5.Q());
        String r2 = "None";
        if (StringUtils.isValidString(r5.getCreativeId()) == false) goto L5;
        String r1 = r5.getCreativeId();
    L6:
        lc r3 = r0.a("Creative ID", r1);
        if (StringUtils.isValidString(r5.getAdReviewCreativeId()) == false) goto L9;
        String r4 = r5.getAdReviewCreativeId();
    L10:
        lc r6 = r3.a("Ad Review Creative ID", r4);
        if (StringUtils.isValidString(r5.u()) == false) goto L13;
        String r7 = r5.u();
    L14:
        lc r8 = r6.a("Ad Domain", r7);
        if (StringUtils.isValidString(r5.getDspName()) == false) goto L17;
        String r9 = r5.getDspName();
    L18:
        lc r10 = r8.a("DSP Name", r9);
        if (StringUtils.isValidString(r5.getDspId()) == false) goto L22;
        r2 = r5.getDspId();
    L22:
        return r10.a("DSP ID", r2).a("Server Parameters", r5.l());
    L17:
        r9 = "None";
        goto L18
    L13:
        r7 = "None";
        goto L14
    L9:
        r4 = "None";
        goto L10
    L5:
        r1 = "None";
        goto L6
    }

    public lc a(com.applovin.impl.sdk.ad.b r5) {
        if (r5.getAdZone().d() == null) goto L5;
        String r0 = r5.getAdZone().d().getLabel();
    L6:
        lc r1 = a("Format", r0).a("Ad ID", Long.valueOf(r5.getAdIdNumber())).a("Zone ID", r5.getAdZone().e());
        boolean r2 = r5 instanceof bq;
        if (r2 == false) goto L9;
        String r3 = "VastAd";
    L10:
        r1.a("Ad Class", r3);
        String r4 = r5.getDspName();
        if (StringUtils.isValidString(r4) == false) goto L13;
        a("DSP Name", r4);
    L13:
        if (r2 == false) goto L15;
        a("VAST DSP", ((bq) r5).m1());
    L15:
        return this;
    L9:
        r3 = "AdServerAd";
        goto L10
    L5:
        r0 = null;
        goto L6
    }

    public lc a(com.applovin.impl.sdk.k r2) {
        return a("Muted", Boolean.valueOf(r2.g0().isMuted()));
    }

    public lc a(String r3) {
        StringBuilder r0 = this.a;
        r0.append("\n");
        r0.append(r3);
        return this;
    }

    public lc a(String r2, Object r3) {
        return a(r2, r3, "");
    }

    public lc a(String r3, Object r4, String r5) {
        StringBuilder r0 = this.a;
        r0.append("\n");
        r0.append(r3);
        r0.append(": ");
        r0.append(r4);
        r0.append(r5);
        return this;
    }

    public lc b(com.applovin.impl.sdk.ad.b r5) {
        a("Target", r5.d0()).a("close_style", r5.n()).a("close_delay_graphic", Long.valueOf(r5.p()), "s");
        if ((r5 instanceof com.applovin.impl.sdk.ad.a) == false) goto L6;
        com.applovin.impl.sdk.ad.a r0 = (com.applovin.impl.sdk.ad.a) r5;
        a("HTML", r0.e1().substring(0, Math.min(r0.e1().length(), 64)));
    L6:
        if (r5.hasVideoUrl() == false) goto L8;
        a("close_delay", Long.valueOf(r5.k0()), "s").a("skip_style", r5.b0()).a("Streaming", Boolean.valueOf(r5.G0())).a("Video Location", r5.P()).a("video_button_properties", r5.i0());
    L8:
        return this;
    }

    public lc b(String r2) {
        this.a.append(r2);
        return this;
    }

    public String toString() {
        return this.a.toString();
    }
}
