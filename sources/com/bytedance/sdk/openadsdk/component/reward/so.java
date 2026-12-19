package com.bytedance.sdk.openadsdk.component.reward;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.activity.AdActivity;
import com.bytedance.sdk.openadsdk.activity.TTRewardExpressVideoActivity;
import com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.OT;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.utils.ae;
import com.bytedance.sdk.openadsdk.utils.dyT;
import com.bytedance.sdk.openadsdk.utils.rCZ;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
class so extends PAGRewardedAd {
    private com.bytedance.sdk.openadsdk.apiImpl.Jd.pvs Jd;
    private boolean Mxy;
    private boolean NB;
    private final com.bytedance.sdk.openadsdk.core.model.pvs icD;
    private final Context pvs;
    private final AtomicBoolean sUS;
    private boolean so;
    private final AdSlot vG;
    private final String yiw;

    so(Context r3, com.bytedance.sdk.openadsdk.core.model.pvs r4, AdSlot r5) {
        this.sUS = new AtomicBoolean(false);
        this.pvs = r3;
        this.icD = r4;
        this.vG = r5;
        this.yiw = rCZ.pvs();
    }

    static /* synthetic */ String Jd(so r0) {
        return r0.yiw;
    }

    static /* synthetic */ boolean icD(so r0) {
        return r0.NB;
    }

    static /* synthetic */ Context pvs(so r0) {
        return r0.pvs;
    }

    private void pvs(final int r3) {
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == true) goto L5;
        return;
    L5:
        final String r1 = "Reward_registerMultiProcessListener";
        ae.vG(new AnonymousClass3(this, r1, r3), 5);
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

    static /* synthetic */ com.bytedance.sdk.openadsdk.apiImpl.Jd.pvs vG(so r0) {
        return r0.Jd;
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
        if (this.sUS.get() == false) goto L5;
        return;
    L5:
        this.NB = true;
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    public void setAdInteractionCallback(PAGRewardedAdInteractionCallback r2) {
        this.Jd = new Mxy(r2);
        pvs(0);
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    public void setAdInteractionListener(PAGRewardedAdInteractionListener r2) {
        this.Jd = new Mxy(r2);
        pvs(0);
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    public void show(@Nullable Activity r9) {
        if (r9 != null) goto L5;
    L7:
        com.bytedance.sdk.openadsdk.core.model.pvs r3 = this.icD;
        if (r3 != null) goto L10;
        return;
    L10:
        if (r3.Jd() == false) goto L46;
        boolean r4 = this.icD.sUS();
        final cR r5 = this.icD.NB();
        if (com.bykv.vk.openvk.component.video.pvs.vG.pvs.icD() == true) goto L15;
        com.bytedance.sdk.openadsdk.icD.vG.pvs(r5, "fullscreen_interstitial_ad", "showFullScreenVideoAd error2: not main looper");
        com.bytedance.sdk.component.utils.Ju.pvs("TTRewardVideoAdImpl", "showRewardVideoAd error2: not main looper");
        throw new IllegalStateException("Cannot be called in a child thread —— TTRewardVideoAd.showRewardVideoAd");
    L15:
        if (this.sUS.compareAndSet(false, true) == true) goto L17;
        return;
    L17:
        if (r5 != null) goto L19;
    L41:
        com.bytedance.sdk.openadsdk.icD.vG.pvs(r5, "fullscreen_interstitial_ad", "materialMeta error ");
        return;
    L19:
        if (r5.od() == null) goto L41;
        if (r9 != null) goto L23;
        Context r2 = this.pvs;
    L24:
        if (r2 != null) goto L27;
        r2 = mnm.pvs();
    L27:
        if (com.bytedance.sdk.openadsdk.core.settings.mnm.Lxj().Mnp() == false) goto L29;
        Intent r0 = new Intent(r2, AdActivity.class);
    L36:
        com.bytedance.sdk.openadsdk.component.reward.pvs.icD.pvs(r0, r9, this.NB, this.icD, this.yiw);
        r0.putExtra("media_extra", this.vG.getMediaExtra());
        r0.putExtra("user_id", this.vG.getUserID());
        r0.putExtra("start_show_time", SystemClock.elapsedRealtime());
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == true) goto L39;
        OT.pvs().pvs(this.Jd);
        this.Jd = null;
    L39:
        com.bytedance.sdk.component.utils.icD.pvs(r2, r0, new AnonymousClass1(this, r5));
        com.bytedance.sdk.openadsdk.core.Ju.icD().post(new AnonymousClass2(this, r5));
        return;
    L29:
        if (r4 == false) goto L33;
        Intent r6 = new Intent(r2, TTRewardExpressVideoActivity.class);
    L31:
        r0 = r6;
        goto L36
    L33:
        if (pvs(r5) == false) goto L35;
        r6 = new Intent(r2, TTRewardExpressVideoActivity.class);
        goto L31
    L35:
        r0 = new Intent(r2, TTRewardVideoActivity.class);
        goto L36
    L23:
        r2 = r9;
        goto L24
    L46:
        return;
    L5:
        if (r9.isFinishing() == false) goto L7;
        com.bytedance.sdk.component.utils.Ju.pvs("TTRewardVideoAdImpl", "showRewardVideoAd error1: activity is finishing");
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
