package com.bytedance.sdk.openadsdk.core.yiw;

import android.util.Pair;
import android.view.View;
import com.iab.omid.library.bytedance2.adsession.AdEvents;
import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.bytedance2.adsession.media.Position;
import com.iab.omid.library.bytedance2.adsession.media.VastProperties;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class yiw {
    protected VastProperties Jd;
    private final AdSession NB;
    protected int icD;
    protected boolean pvs;
    private final AdEvents sUS;
    protected String vG;
    private boolean yiw;

    public yiw(AdSession r1, AdEvents r2, View r3) {
        this.NB = r1;
        this.sUS = r2;
        this.vG = r1.getAdSessionId();
        pvs(r3);
    }

    public void Jd() {
        pvs(3);
    }

    void icD() {
        pvs(1);
    }

    void icD(int r1) {
    }

    void pvs(float r1, boolean r2) {
    }

    public void pvs(int r5) {
        if (this.NB != null) goto L5;
        return;
    L5:
        if (this.sUS == null) goto L42;
        boolean r1 = false;
        if (NB.vG() == false) goto L37;
        if (r5 == 1) goto L34;
        if (r5 == 2) goto L28;
        if (r5 == 3) goto L22;
        if (r5 != 4) goto L37;
        int r3 = this.icD;
        if (r3 == 0) goto L37;
        if (r3 == 4) goto L37;
        this.NB.finish();
        this.pvs = false;
    L36:
        r1 = true;
        goto L37
    L22:
        if (this.yiw == true) goto L37;
        int r4 = this.icD;
        if (r4 == 1) goto L26;
        if (r4 != 2) goto L37;
    L26:
        this.sUS.impressionOccurred();
        this.yiw = true;
        goto L36
    L28:
        if (this.icD != 0) goto L37;
        this.NB.start();
        if (this.Jd != null) goto L32;
        this.Jd = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
    L32:
        this.sUS.loaded(this.Jd);
        this.pvs = true;
        this.Jd = null;
        goto L36
    L34:
        if (this.icD != 0) goto L37;
        this.NB.start();
        this.sUS.loaded();
        this.pvs = true;
    L37:
        if (r1 == false) goto L41;
        this.icD = r5;
        return;
    L41:
        return;
    }

    void pvs(View r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        AdSession r0 = this.NB;
        if (r0 == null) goto L8;
        r0.registerAdView(r2);
        return;
    }

    public void pvs(View r3, FriendlyObstructionPurpose r4) {
        AdSession r0 = this.NB;
        if (r0 == null) goto L6;
        r0.addFriendlyObstruction(r3, r4, null);
        return;
    }

    public void pvs(Set<Pair<View, FriendlyObstructionPurpose>> r3) {
        Iterator<Pair<View, FriendlyObstructionPurpose>> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        Pair<View, FriendlyObstructionPurpose> r0 = r4.next();
        pvs((View) r0.first, (FriendlyObstructionPurpose) r0.second);
        goto L4
    }

    public void pvs(boolean r1) {
    }

    public void pvs(boolean r1, float r2) {
    }

    boolean pvs() {
        return this.pvs;
    }

    void vG() {
        pvs(4);
    }
}
