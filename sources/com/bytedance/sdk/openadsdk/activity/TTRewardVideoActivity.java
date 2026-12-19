package com.bytedance.sdk.openadsdk.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.component.utils.mnm;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.view.FullRewardExpressView;
import com.bytedance.sdk.openadsdk.core.OT;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.icD.Jd.icD.bNS;
import com.bytedance.sdk.openadsdk.icD.yiw;
import com.bytedance.sdk.openadsdk.utils.ae;
import com.bytedance.sdk.openadsdk.utils.jlb;
import com.bytedance.sdk.openadsdk.utils.rCZ;
import com.bytedance.sdk.openadsdk.utils.zM;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class TTRewardVideoActivity extends TTBaseVideoActivity {
    private static String IP;
    private static String bNS;
    private static String cR;
    private static String mnm;
    private static com.bytedance.sdk.openadsdk.apiImpl.Jd.pvs rCZ;
    private static String vA;
    protected com.bytedance.sdk.openadsdk.apiImpl.Jd.pvs Ju;
    private final AtomicBoolean OT;
    private boolean ZhG;
    protected int kj;
    private int ny;
    protected int qh;
    private String uc;
    private String zM;

    public TTRewardVideoActivity() {
        this.OT = new AtomicBoolean(false);
        this.ny = -1;
    }

    private JSONObject OT() {
        JSONObject r1 = new JSONObject();
        int r3 = (int) this.icD.ny.uc();
        r1.put("oversea_version_type", 1);     // Catch: Throwable -> L10
        r1.put("reward_name", this.icD.icD.uc());     // Catch: Throwable -> L10
        r1.put("reward_amount", this.icD.icD.rCZ());     // Catch: Throwable -> L10
        r1.put("network", mnm.vG(getApplicationContext()));     // Catch: Throwable -> L10
        r1.put(HianalyticsBaseData.SDK_VERSION, BuildConfig.VERSION_NAME);     // Catch: Throwable -> L10
        int r2 = this.icD.icD.sP();     // Catch: Throwable -> L10
        String r5 = "unKnow";
        if (r2 != 2) goto L6;
        r5 = jlb.icD();     // Catch: Throwable -> L10
    L8:
        r1.put("user_agent", r5);     // Catch: Throwable -> L10
        r1.put("extra", this.icD.icD.Je());     // Catch: Throwable -> L10
        r1.put("media_extra", this.zM);     // Catch: Throwable -> L10
        r1.put("video_duration", this.icD.icD.od().sUS());     // Catch: Throwable -> L10
        r1.put("play_start_ts", this.qh);     // Catch: Throwable -> L10
        r1.put("play_end_ts", this.kj);     // Catch: Throwable -> L10
        r1.put("duration", r3);     // Catch: Throwable -> L10
        r1.put("user_id", this.uc);     // Catch: Throwable -> L10
        r1.put("trans_id", rCZ.pvs().replace("-", ""));     // Catch: Throwable -> L10
        return r1;
    L6:
        if (r2 != 1) goto L8;
        r5 = jlb.vG();     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        Ju.pvs("TTAD.RVA", "", th);
        return null;
    }

    static /* synthetic */ void icD(TTRewardVideoActivity r0) {
        r0.uc();
    }

    private void ny() {
        if (this.so == true) goto L12;
        this.so = true;
        zM.pvs("BVA", "invoke callback onAdClose, ".concat(String.valueOf(this)));
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L8;
        pvs("onAdClose");
        return;
    L8:
        com.bytedance.sdk.openadsdk.apiImpl.Jd.pvs r0 = this.Ju;
        if (r0 == null) goto L13;
        r0.icD();
        return;
    L13:
        return;
    }

    static /* synthetic */ void pvs(TTRewardVideoActivity r0) {
        r0.rCZ();
    }

    static /* synthetic */ void pvs(TTRewardVideoActivity r0, boolean r1, int r2, String r3, int r4, String r5) {
        r0.pvs(r1, r2, r3, r4, r5);
    }

    static /* synthetic */ void pvs(TTRewardVideoActivity r0, boolean r1, boolean r2) {
        r0.pvs(r1, r2);
    }

    private void pvs(final String r11, final boolean r12, final int r13, final String r14, final int r15, final String r16) {
        final String r2 = "Reward_executeMultiProcessCallback";
        ae.vG(new AnonymousClass2(this, r2, r11, r12, r13, r14, r15, r16), 5);
    }

    private void pvs(final boolean r10, final int r11, final String r12, final int r13, final String r14) {
        zM.pvs("BVA", "invoke callback onRewardVerify: " + r10 + ", " + r11 + ", " + r12 + ", " + r13 + ", " + r14 + "; " + this);
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L6;
        pvs("onRewardVerify", r10, r11, r12, r13, r14);
        return;
    L6:
        this.Jd.post(new AnonymousClass7(this, r10, r11, r12, r13, r14));
    }

    private void pvs(final boolean r3, boolean r4) {
        if (r4 == true) goto L12;
        if (this.ZhG == false) goto L12;
        if (this.icD.Wyp.get() == false) goto L12;
        if (com.bytedance.sdk.openadsdk.core.model.rCZ.vG(this.icD.icD) == false) goto L12;
        this.icD.dx.yiw();
        return;
    L12:
        if (com.bytedance.sdk.openadsdk.core.mnm.Jd().so(String.valueOf(this.icD.sUS)) == true) goto L26;
        if (r4 == false) goto L15;
    L20:
        if (r3 == false) goto L23;
        finish();
        return;
    L23:
        uc();
        return;
    L15:
        if (this.icD.Wyp.get() == false) goto L20;
        if (com.bytedance.sdk.openadsdk.core.model.rCZ.vG(this.icD.icD) == false) goto L20;
        this.icD.dx.yiw();
        return;
    L26:
        if (this.OT.get() == false) goto L39;
        if (this.icD.Wyp.get() == true) goto L30;
    L33:
        if (r3 == false) goto L36;
        finish();
        return;
    L36:
        uc();
        return;
    L30:
        if (com.bytedance.sdk.openadsdk.core.model.rCZ.vG(this.icD.icD) == false) goto L33;
        this.icD.dx.yiw();
        return;
    L39:
        if (com.bytedance.sdk.openadsdk.core.model.rCZ.vG(this.icD.icD) == true) goto L41;
    L44:
        this.icD.uc.set(true);
        this.icD.ny.bNS();
        if (r3 == false) goto L47;
        this.icD.dyT.bNS();
    L47:
        final com.bytedance.sdk.openadsdk.core.widget.pvs r5 = new com.bytedance.sdk.openadsdk.core.widget.pvs(this);
        this.vG.Ju = r5;
        if (r3 == false) goto L50;
        com.bytedance.sdk.openadsdk.core.widget.pvs r0 = r5.pvs(bNS);
        String r1 = cR;
    L51:
        r0.icD(r1).vG(mnm);
        this.vG.Ju.pvs(new AnonymousClass5(this, r3, r5)).show();
        return;
    L50:
        r0 = r5.pvs(IP);
        r1 = vA;
        goto L51
    L41:
        if (this.icD.dx.Mxy().getVisibility() != 0) goto L44;
        this.icD.dx.yiw();
    }

    static /* synthetic */ boolean pvs(TTRewardVideoActivity r0, boolean r1) {
        r0.ZhG = r1;
        return r1;
    }

    private void rCZ() {
        zM.pvs("BVA", "invoke callback onAdClicked, ".concat(String.valueOf(this)));
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L6;
        pvs("onAdVideoBarClick");
        return;
    L6:
        com.bytedance.sdk.openadsdk.apiImpl.Jd.pvs r0 = this.Ju;
        if (r0 == null) goto L10;
        r0.onAdClicked();
        return;
    }

    private void uc() {
        bNS.pvs r0 = new bNS.pvs();
        r0.pvs(this.icD.ny.yiw());
        r0.vG(this.icD.ny.zM());
        r0.icD(this.icD.ny.qh());
        r0.vG(3);
        r0.Jd(this.icD.ny.cR());
        com.bytedance.sdk.openadsdk.icD.Jd.pvs.pvs.pvs(this.icD.ny.vG(), r0, this.icD.ny.pvs());
        com.bytedance.sdk.openadsdk.core.rCZ.vG(this.icD.sUS);
        this.icD.ny.pvs("skip", false);
        if (this.icD.vG == false) goto L8;
        pvs(true, 4);
        if (com.bytedance.sdk.openadsdk.core.model.mnm.pvs(this.icD.icD) == true) goto L7;
    L9:
        com.bytedance.sdk.openadsdk.core.yiw.pvs r1 = this.icD.icD.ig();
        if (r1 == null) goto L12;
        com.bytedance.sdk.openadsdk.core.yiw.Jd r2 = r1.pvs();
        long r3 = this.icD.ny.yiw();
        r2.sUS(r3);
        r2.NB(r3);
    L12:
        com.bytedance.sdk.openadsdk.mnm.pvs.NB.pvs(this.icD.icD, 5);
        return;
    L7:
        if (this.icD.mnm.get() == true) goto L9;
    L8:
        finish();
        goto L9
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.vG.icD
    public void IP() {
        int r0 = com.bytedance.sdk.openadsdk.core.mnm.Jd().Gp(String.valueOf(this.icD.sUS)).sUS;
        boolean r2 = false;
        if (com.bytedance.sdk.openadsdk.core.model.rCZ.kj(this.icD.icD) == false) goto L8;
        if (((1.0d - (((double) this.sUS) / this.icD.ny.Gp())) * 100.0d) < r0) goto L21;
    L6:
        r2 = true;
    L21:
        if (r2 == false) goto L24;
        zM();
        return;
    L24:
        return;
    L8:
        if (((1.0f - (this.icD.dyT.kj() / this.icD.icD.AEt())) * 100.0f) < r0) goto L10;
        boolean r1 = true;
    L11:
        int r3 = com.bytedance.sdk.openadsdk.core.mnm.Jd().pvs(String.valueOf(this.icD.sUS));
        if (r3 != 0) goto L19;
        boolean r4 = this.icD.dx.Wyp().NB();
        if (this.icD.dyT.cR() == false) goto L16;
        r4 = true;
    L16:
        if (r1 == false) goto L21;
        if (r4 == false) goto L21;
    L19:
        if (r3 != 1) goto L21;
        r2 = r1;
        goto L21
    L10:
        r1 = false;
        goto L11
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.vG.icD
    public void Jd() {
        rCZ();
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
        com.bytedance.sdk.openadsdk.apiImpl.Jd.pvs r0 = this.Ju;
        if (r0 == null) goto L9;
        r0.pvs();
        goto L9
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.vG.icD
    public void c_() {
        rCZ();
    }

    protected void finalize() throws Throwable {
        super.finalize();
        rCZ = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void finish() {
        ny();
        super.finish();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.core.video.vG.icD
    public void kj() {
        zM();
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
    protected void onCreate(Bundle r3) {
        super.onCreate(r3);
    L7:
        th = move-exception;
        Ju.pvs("TTAD.RVA", th.getMessage());
    L9:
        if (r3 == null) goto L18;
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r4 = this.icD;
        if (r4 != null) goto L13;
        return;
    L13:
        if (r4.icD.IL() == false) goto L20;
        this.OT.set(true);
        return;
    L20:
        return;
    L18:
        return;
    L4:
        if (IP != null) goto L9;
        IP = uc.pvs(this, "tt_reward_msg");     // Catch: Throwable -> L7
        bNS = uc.pvs(this, "tt_msgPlayable");     // Catch: Throwable -> L7
        mnm = uc.pvs(this, "tt_negtiveBtnBtnText");     // Catch: Throwable -> L7
        vA = uc.pvs(this, "tt_postiveBtnText");     // Catch: Throwable -> L7
        cR = uc.pvs(this, "tt_postiveBtnTextPlayable");     // Catch: Throwable -> L7
        goto L9
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        ny();
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L5;
        pvs("recycleRes");
    L5:
        this.Ju = null;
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
        rCZ = this.Ju;
        if (this.OT.get() == false) goto L9;
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r0 = this.icD;
        if (r0 == null) goto L9;
        r0.icD.JO();
    L9:
        super.onSaveInstanceState(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected void pvs() {
        this.icD.cRf.pvs(null, TTAdDislikeToast.getSkipText());
        this.icD.cRf.NB(true);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.vG.icD
    public void pvs(int r2) {
        if (r2 != 10000) goto L6;
        zM();
        return;
    }

    public void pvs(long r5, long r7) {
        long r6 = r5 + (((long) this.icD.CjQ) * 1000);
        if (this.ny != (-1)) goto L6;
        this.ny = com.bytedance.sdk.openadsdk.core.mnm.Jd().Gp(String.valueOf(this.icD.sUS)).sUS;
    L6:
        if (r7 > 0) goto L9;
        return;
    L9:
        if (r7 < CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) goto L15;
        if (r6 < 27000) goto L15;
        zM();
        return;
    L15:
        if (((r6 * 100) / r7) < this.ny) goto L18;
        zM();
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    protected void pvs(@NonNull Intent r2) {
        super.pvs(r2);
        this.zM = r2.getStringExtra("media_extra");
        this.uc = r2.getStringExtra("user_id");
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.core.video.vG.icD
    public void pvs(Bundle r2) {
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == true) goto L6;
        this.Ju = OT.pvs().vG();
    L6:
        if (this.Ju != null) goto L10;
        if (r2 == null) goto L11;
        this.Ju = rCZ;
        rCZ = null;
        return;
    L11:
        return;
    }

    protected void pvs(String r8) {
        pvs(r8, false, 0, "", 0, "");
    }

    public boolean pvs(long r8, boolean r10) {
        yiw r0 = new yiw();
        r0.pvs(System.currentTimeMillis(), 1.0f);
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r1 = this.icD;
        r1.ny.pvs(r1.gSd.sUS(), r0);
        com.bykv.vk.openvk.component.video.api.Jd.vG.pvs r2 = new AnonymousClass6(this);
        this.icD.ny.pvs(r2);
        com.bytedance.sdk.openadsdk.core.model.mnm r3 = this.icD.gSd.bNS;
        if (r3 == null) goto L5;
        r3.pvs(r2);
    L5:
        boolean r9 = this.icD.ny.pvs(r8, r10, null, this.vG);
        if (r9 == false) goto L9;
        if (r10 == true) goto L9;
        this.qh = (int) (System.currentTimeMillis() / 1000);
    L9:
        return r9;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseVideoActivity
    public boolean vA() {
        return true;
    }

    protected void zM() {
        if (this.OT.get() == false) goto L5;
        return;
    L5:
        this.OT.set(true);
        if (com.bytedance.sdk.openadsdk.core.mnm.Jd().mnm(String.valueOf(this.icD.sUS)) == false) goto L9;
        pvs(true, this.icD.icD.rCZ(), this.icD.icD.uc(), 0, "");
        return;
    L9:
        JSONObject r0 = OT();
        com.bytedance.sdk.openadsdk.core.mnm.vG().pvs(r0, new AnonymousClass8(this));
    }
}
