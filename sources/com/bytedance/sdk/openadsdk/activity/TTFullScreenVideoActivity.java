package com.bytedance.sdk.openadsdk.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.icD.so;
import com.bytedance.sdk.openadsdk.component.reward.pvs.IP;
import com.bytedance.sdk.openadsdk.component.reward.pvs.qh;
import com.bytedance.sdk.openadsdk.component.reward.view.FullRewardExpressView;
import com.bytedance.sdk.openadsdk.core.OT;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.icD.yiw;
import com.bytedance.sdk.openadsdk.utils.ae;
import com.bytedance.sdk.openadsdk.utils.zM;

/* JADX INFO: loaded from: classes2.dex */
public class TTFullScreenVideoActivity extends TTBaseVideoActivity {
    private static com.bytedance.sdk.openadsdk.apiImpl.icD.icD kj;
    private boolean Ju;
    private com.bytedance.sdk.openadsdk.apiImpl.icD.icD qh;

    public TTFullScreenVideoActivity() {
    }

    private void Jd(int r4) {
        this.icD.cRf.pvs(null, String.format(uc.pvs(mnm.pvs(), "tt_skip_ad_time_text"), new Object[]{Integer.valueOf(r4)}));
    }

    private boolean icD(cR r2) {
        if (r2 != null) goto L6;
        return false;
    L6:
        return mnm.Jd().uc(String.valueOf(this.icD.sUS));
    }

    static /* synthetic */ void pvs(TTFullScreenVideoActivity r0) {
        r0.zM();
    }

    private void pvs(final String r3) {
        final String r1 = "FullScreen_executeMultiProcessCallback";
        ae.vG(new AnonymousClass2(this, r1, r3), 5);
    }

    private boolean pvs(cR r3) {
        if (r3 != null) goto L6;
        return true;
    L6:
        if (r3.UYh() != 100.0f) goto L8;
        return true;
    L8:
        return false;
    }

    private void uc() {
        if (this.so == true) goto L12;
        this.so = true;
        zM.pvs("BVA", "invoke callback onAdClose, ".concat(String.valueOf(this)));
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L8;
        pvs("onAdClose");
        return;
    L8:
        com.bytedance.sdk.openadsdk.apiImpl.icD.icD r0 = this.qh;
        if (r0 == null) goto L13;
        r0.icD();
        return;
    L13:
        return;
    }

    private void zM() {
        zM.pvs("BVA", "invoke callback onAdClicked, ".concat(String.valueOf(this)));
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L6;
        pvs("onAdVideoBarClick");
        return;
    L6:
        com.bytedance.sdk.openadsdk.apiImpl.icD.icD r0 = this.qh;
        if (r0 == null) goto L10;
        r0.onAdClicked();
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.vG.icD
    public void IP() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.vG.icD
    public void Jd() {
        zM();
        this.icD.icD.udE();
        this.icD.icD.pvs(true);
        if (cR.NB(this.icD.icD) == false) goto L6;
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r0 = this.icD;
        cR r1 = r0.icD;
        com.bytedance.sdk.openadsdk.icD.vG.icD(r1, r0.NB, r1.QnQ());
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected void NB() {
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L5;
        pvs("onAdShow");
    L9:
        if (cR() == false) goto L12;
        this.icD.dX.Wyp();
        return;
    L12:
        return;
    L5:
        com.bytedance.sdk.openadsdk.apiImpl.icD.icD r0 = this.qh;
        if (r0 == null) goto L9;
        r0.pvs();
        goto L9
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.vG.icD
    public void c_() {
        if (this.icD.icD.UYh() == 100.0f) goto L5;
        this.Ju = true;
    L5:
        zM();
    }

    protected void finalize() throws Throwable {
        super.finalize();
        kj = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void finish() {
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r0 = this.icD;
        if (r0 == null) goto L9;
        r0.dyT.icD(r0.Cwg);
    L9:
        uc();     // Catch: Exception -> L8
    L6:
        super.finish();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected void mnm() {
        final View r0 = this.icD.gSd.Wyp();
        if (r0 == null) goto L5;
        View.OnClickListener r1 = new AnonymousClass3(this);
        r0.setOnClickListener(r1);
        r0.setTag(r0.getId(), r1);
    L5:
        this.icD.cRf.pvs(new AnonymousClass4(this, r0));
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle r8) {
        super.onCreate(r8);
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r9 = this.icD;
        if (r9 != null) goto L5;
        return;
    L5:
        if (cR.NB(r9.icD) == true) goto L15;
        com.bykv.vk.openvk.component.video.api.vG.icD r10 = this.icD.icD.od();
        if (r10 != null) goto L11;
        com.bykv.vk.openvk.component.video.api.vG.icD r11 = new com.bykv.vk.openvk.component.video.api.vG.icD();
        r11.pvs(10.0d);
        this.icD.icD.pvs(r11);
        return;
    L11:
        if (r10.sUS() > 0.0d) goto L16;
        r10.pvs(10.0d);
        return;
    L16:
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        uc();
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L5;
        pvs("recycleRes");
    L5:
        this.qh = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r0 = this.icD;
        if (r0 != null) goto L5;
        return;
    L5:
        FullRewardExpressView r1 = r0.dX.pvs();
        if (r1 == null) goto L9;
        r1.setJsbLandingPageOpenListener(new AnonymousClass1(this));
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle r2) {
        if (r2 != null) goto L4;
        r2 = new Bundle();
    L4:
        kj = this.qh;
        super.onSaveInstanceState(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r0 = this.icD;
        if (r0 != null) goto L6;
        return;
    L6:
        if (icD(r0.icD) == true) goto L8;
        return;
    L8:
        if (pvs(this.icD.icD) == false) goto L11;
        return;
    L11:
        if (this.Ju == false) goto L15;
        this.Ju = false;
        finish();
        return;
    L15:
        if (this.icD.dx.gA() == false) goto L19;
        finish();
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected void pvs() {
        if (cR.NB(this.icD.icD) == true) goto L7;
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r0 = this.icD;
        if (r0.vG == true) goto L7;
        qh r1 = r0.cRf;
        String r2 = "X";
    L8:
        r1.pvs(null, r2);
        this.icD.cRf.NB(true);
        return;
    L7:
        r1 = this.icD.cRf;
        r2 = TTAdDislikeToast.getSkipText();
        goto L8
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.vG.icD
    public void pvs(int r1) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected void pvs(@NonNull Intent r4) {
        super.pvs(r4);
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r0 = this.icD;
        r0.Cwg = r4.getBooleanExtra("is_verity_playable", false);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.core.video.vG.icD
    public void pvs(Bundle r2) {
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == true) goto L6;
        this.qh = OT.pvs().Jd();
    L6:
        if (this.qh != null) goto L10;
        if (r2 == null) goto L11;
        this.qh = kj;
        kj = null;
        return;
    L11:
        return;
    }

    public boolean pvs(long r8, boolean r10) {
        yiw r0 = new yiw();
        r0.pvs(System.currentTimeMillis(), 1.0f);
        com.bytedance.sdk.openadsdk.component.reward.icD.icD r1 = this.vG;
        if (r1 != null) goto L5;
    L7:
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r2 = this.icD;
        IP r3 = r2.ny;
        FrameLayout r4 = r2.gSd.sUS();
    L8:
        r3.pvs(r4, r0);
        com.bykv.vk.openvk.component.video.api.Jd.vG.pvs r5 = new AnonymousClass5(this);
        this.icD.ny.pvs(r5);
        com.bytedance.sdk.openadsdk.core.model.mnm r6 = this.icD.gSd.bNS;
        if (r6 == null) goto L12;
        r6.pvs(r5);
    L12:
        return this.icD.ny.pvs(r8, r10, null, this.vG);
    L5:
        if ((r1 instanceof so) == false) goto L7;
        r3 = this.icD.ny;
        r4 = ((so) r1).gA();
        goto L8
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public boolean vA() {
        return false;
    }

    protected void vG(int r5) {
        int r0 = mnm.Jd().zM(String.valueOf(this.icD.sUS));
        if (mnm.Jd().sUS(String.valueOf(this.icD.sUS)) == true) goto L5;
    L16:
        if (r5 < r0) goto L23;
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r6 = this.icD;
        if (r6.rW == true) goto L20;
        r6.pvs(true);
    L20:
        pvs();
        return;
    L23:
        return;
    L5:
        if (cR.NB(this.icD.icD) == false) goto L7;
    L9:
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r1 = this.icD;
        if (r1.rW == true) goto L12;
        r1.pvs(true);
    L12:
        if (r5 > r0) goto L15;
        Jd(r0 - r5);
        this.icD.cRf.NB(false);
        return;
    L15:
        pvs();
        return;
    L7:
        if (this.icD.vG == true) goto L9;
        goto L9
    }
}
