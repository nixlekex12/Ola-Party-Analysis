package com.bytedance.sdk.openadsdk.component.reward;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.bytedance.sdk.openadsdk.activity.AdActivity;
import com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTInterstitialActivity;
import com.bytedance.sdk.openadsdk.activity.TTInterstitialExpressActivity;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.OT;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.utils.ae;
import com.bytedance.sdk.openadsdk.utils.dyT;
import com.bytedance.sdk.openadsdk.utils.rCZ;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
class sUS extends PAGInterstitialAd {
    private boolean Jd;
    private boolean Mxy;
    private final AtomicBoolean NB;
    private final com.bytedance.sdk.openadsdk.core.model.pvs icD;
    private final Context pvs;
    private boolean sUS;
    private boolean so;
    private com.bytedance.sdk.openadsdk.apiImpl.icD.icD vG;
    private final String yiw;

    sUS(Context r3, com.bytedance.sdk.openadsdk.core.model.pvs r4) {
        this.NB = new AtomicBoolean(false);
        this.sUS = false;
        this.pvs = r3;
        this.icD = r4;
        this.Jd = false;
        this.yiw = rCZ.pvs();
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.apiImpl.icD.icD icD(sUS r0) {
        return r0.vG;
    }

    private void pvs(final int r3) {
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == true) goto L5;
        return;
    L5:
        final String r1 = "FullScreen_registerMultiProcessListener";
        ae.vG(new AnonymousClass2(this, r1, r3), 5);
    }

    static /* synthetic */ boolean pvs(sUS r0) {
        return r0.sUS;
    }

    private static boolean pvs(cR r3) {
        if (r3 != null) goto L5;
        return false;
    L5:
        int r1 = r3.mnm();
        if (r3.OT() == 2) goto L8;
    L19:
        return false;
    L8:
        if (r1 == 5) goto L19;
        if (r1 == 33) goto L19;
        if (r1 == 6) goto L19;
        if (r1 == 19) goto L19;
        if (r1 == 12) goto L19;
        return true;
    }

    static /* synthetic */ String vG(sUS r0) {
        return r0.yiw;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        com.bytedance.sdk.openadsdk.core.model.pvs r0 = this.icD;
        if (r0 != null) goto L5;
        return null;
    L5:
        if (r0.NB() != null) goto L7;
        return null;
    L7:
        return this.icD.NB().Wby();
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double r2, String r3, String r4) {
        if (this.Mxy == true) goto L6;
        dyT.pvs(this.icD.NB(), r2, r3, r4);
        this.Mxy = true;
        return;
    }

    public void pvs() {
        if (this.NB.get() == false) goto L5;
        return;
    L5:
        this.Jd = true;
    }

    public void pvs(boolean r1) {
        this.sUS = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void setAdInteractionCallback(PAGInterstitialAdInteractionCallback r2) {
        this.vG = new com.bytedance.sdk.openadsdk.component.vG.pvs(r2);
        pvs(1);
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void setAdInteractionListener(PAGInterstitialAdInteractionListener r2) {
        this.vG = new com.bytedance.sdk.openadsdk.component.vG.pvs(r2);
        pvs(1);
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void show(Activity r9) {
        if (r9 != null) goto L5;
    L7:
        com.bytedance.sdk.openadsdk.core.model.pvs r3 = this.icD;
        if (r3 != null) goto L10;
        return;
    L10:
        if (r3.Jd() == false) goto L58;
        boolean r4 = this.icD.sUS();
        final cR r5 = this.icD.NB();
        if (com.bykv.vk.openvk.component.video.pvs.vG.pvs.icD() == true) goto L15;
        com.bytedance.sdk.openadsdk.icD.vG.pvs(r5, "fullscreen_interstitial_ad", "showFullScreenVideoAd error2: not main looper");
        com.bytedance.sdk.component.utils.Ju.pvs("TTFullScreenVideoAdImpl", "showFullScreenVideoAd error2: not main looper");
        throw new IllegalStateException("Cannot be called in a child thread —— TTFullScreenVideoAd.showFullScreenVideoAd");
    L15:
        if (this.NB.get() == false) goto L17;
        return;
    L17:
        this.NB.set(true);
        if (r5 != null) goto L20;
    L52:
        com.bytedance.sdk.openadsdk.icD.vG.pvs(r5, "fullscreen_interstitial_ad", "materialMeta error ");
        return;
    L20:
        if (r5.od() == null) goto L22;
    L24:
        if (r9 != null) goto L26;
        Context r2 = this.pvs;
    L27:
        if (r2 != null) goto L30;
        r2 = mnm.pvs();
    L30:
        if (com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().Mnp() == false) goto L32;
        Intent r0 = new Intent(r2, AdActivity.class);
    L45:
        r0.putExtra("start_show_time", SystemClock.elapsedRealtime());
        com.bytedance.sdk.openadsdk.component.reward.pvs.icD.pvs(r0, r9, this.Jd, this.icD, this.yiw);
        r0.putExtra("is_verity_playable", this.sUS);
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == true) goto L48;
        OT.pvs().pvs(this.vG);
        this.vG = null;
    L48:
        com.bytedance.sdk.component.utils.icD.pvs(r2, r0, new AnonymousClass1(this, r5));
        if (r4 == true) goto L57;
        pvs.pvs(this.icD.NB(), this.Jd);
        return;
    L57:
        return;
    L32:
        if (r4 == false) goto L36;
        Intent r6 = new Intent(r2, TTFullScreenExpressVideoActivity.class);
    L34:
        r0 = r6;
        goto L45
    L36:
        if (pvs(r5) == false) goto L42;
        if (com.bytedance.sdk.openadsdk.component.reward.icD.so.pvs(r5) == false) goto L40;
        r0 = new Intent(r2, TTInterstitialExpressActivity.class);
        goto L45
    L40:
        r6 = new Intent(r2, TTFullScreenExpressVideoActivity.class);
        goto L34
    L42:
        if (com.bytedance.sdk.openadsdk.component.reward.icD.so.pvs(r5) == false) goto L44;
        r0 = new Intent(r2, TTInterstitialActivity.class);
        goto L45
    L44:
        r0 = new Intent(r2, TTFullScreenVideoActivity.class);
        goto L45
    L26:
        r2 = r9;
        goto L27
    L22:
        if (r5.BSi() != null) goto L24;
    L58:
        return;
    L5:
        if (r9.isFinishing() == false) goto L7;
        com.bytedance.sdk.component.utils.Ju.pvs("TTFullScreenVideoAdImpl", "showFullScreenVideoAd error1: activity is finishing");
        r9 = null;
        goto L7
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double r2) {
        if (this.so == true) goto L6;
        dyT.pvs(this.icD.NB(), r2);
        this.so = true;
        return;
    }
}
