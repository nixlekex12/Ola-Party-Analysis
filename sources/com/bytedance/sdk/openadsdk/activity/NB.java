package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.component.utils.mnm;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.icD.Jd.icD.bNS;
import com.bytedance.sdk.openadsdk.icD.yiw;
import com.bytedance.sdk.openadsdk.utils.jlb;
import com.bytedance.sdk.openadsdk.utils.rCZ;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class NB extends pvs {
    private static String IP;
    private static String Ju;
    private static String bNS;
    private static String mnm;
    private static String vA;
    protected int NB;
    private String cR;
    protected int sUS;
    private int uc;
    int yiw;
    private String zM;

    public NB(icD r1, cR r2, int r3) {
        super(r1, r2, r3);
        this.uc = -1;
    }

    private JSONObject ae() {
        JSONObject r1 = new JSONObject();
        int r3 = (int) this.vG.ny.uc();
        r1.put("oversea_version_type", 1);     // Catch: Throwable -> L10
        r1.put("reward_name", this.vG.icD.uc());     // Catch: Throwable -> L10
        r1.put("reward_amount", this.vG.icD.rCZ());     // Catch: Throwable -> L10
        r1.put("network", mnm.vG(this.vG.jhZ));     // Catch: Throwable -> L10
        r1.put(HianalyticsBaseData.SDK_VERSION, BuildConfig.VERSION_NAME);     // Catch: Throwable -> L10
        int r2 = this.vG.icD.sP();     // Catch: Throwable -> L10
        String r5 = "unKnow";
        if (r2 != 2) goto L6;
        r5 = jlb.icD();     // Catch: Throwable -> L10
    L8:
        r1.put("user_agent", r5);     // Catch: Throwable -> L10
        r1.put("extra", this.vG.icD.Je());     // Catch: Throwable -> L10
        r1.put("media_extra", this.zM);     // Catch: Throwable -> L10
        r1.put("video_duration", this.vG.icD.od().sUS());     // Catch: Throwable -> L10
        r1.put("play_start_ts", this.sUS);     // Catch: Throwable -> L10
        r1.put("play_end_ts", this.NB);     // Catch: Throwable -> L10
        r1.put("duration", r3);     // Catch: Throwable -> L10
        r1.put("user_id", this.cR);     // Catch: Throwable -> L10
        r1.put("trans_id", rCZ.pvs().replace("-", ""));     // Catch: Throwable -> L10
        return r1;
    L6:
        if (r2 != 1) goto L8;
        r5 = jlb.vG();     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        Ju.pvs("TTAD.RewardAdScene", "", th);
        return null;
    }

    private void gA() {
        bNS.pvs r0 = new bNS.pvs();
        r0.pvs(this.vG.ny.yiw());
        r0.vG(this.vG.ny.zM());
        r0.icD(this.vG.ny.qh());
        r0.vG(3);
        r0.Jd(this.vG.ny.cR());
        com.bytedance.sdk.openadsdk.icD.Jd.pvs.pvs.pvs(this.vG.ny.vG(), r0, this.vG.ny.pvs());
        com.bytedance.sdk.openadsdk.core.rCZ.vG(this.vG.sUS);
        this.vG.ny.pvs("skip", false);
        if (this.vG.vG == false) goto L8;
        pvs(true, 4);
        if (com.bytedance.sdk.openadsdk.core.model.mnm.pvs(this.vG.icD) == true) goto L7;
    L9:
        com.bytedance.sdk.openadsdk.core.yiw.pvs r1 = this.vG.icD.ig();
        if (r1 == null) goto L12;
        com.bytedance.sdk.openadsdk.core.yiw.Jd r2 = r1.pvs();
        long r3 = this.vG.ny.yiw();
        r2.sUS(r3);
        r2.NB(r3);
    L12:
        com.bytedance.sdk.openadsdk.mnm.pvs.NB.pvs(this.vG.icD, 5);
        return;
    L7:
        if (this.vG.mnm.get() == true) goto L9;
    L8:
        dyT();
        goto L9
    }

    static /* synthetic */ void pvs(NB r0) {
        r0.gA();
    }

    static /* synthetic */ void pvs(NB r0, boolean r1, boolean r2) {
        r0.pvs(r1, r2);
    }

    private void pvs(final boolean r3, boolean r4) {
        if (r4 == true) goto L11;
        if (ny().Mxy().getBoolean("user_has_give_up_reward", false) == false) goto L11;
        if (com.bytedance.sdk.openadsdk.core.model.rCZ.vG(this.vG.icD) == false) goto L11;
        gA();
        return;
    L11:
        if (com.bytedance.sdk.openadsdk.core.mnm.Jd().so(String.valueOf(this.vG.sUS)) == true) goto L18;
        if (r3 == false) goto L15;
        dyT();
        return;
    L15:
        gA();
        return;
    L18:
        if (ny().Mxy().getBoolean("reward_verify", false) == true) goto L20;
        this.vG.uc.set(true);
        this.vG.ny.bNS();
        if (r3 == false) goto L31;
        this.vG.dyT.bNS();
    L31:
        final com.bytedance.sdk.openadsdk.core.widget.pvs r5 = new com.bytedance.sdk.openadsdk.core.widget.pvs(ZhG());
        this.icD.Ju = r5;
        if (r3 == false) goto L34;
        com.bytedance.sdk.openadsdk.core.widget.pvs r0 = r5.pvs(Ju);
        String r1 = IP;
    L35:
        r0.icD(r1).vG(bNS);
        this.icD.Ju.pvs(new AnonymousClass5(this, r3, r5)).show();
        return;
    L34:
        r0 = r5.pvs(mnm);
        r1 = vA;
        goto L35
    L20:
        if (com.bytedance.sdk.openadsdk.core.model.rCZ.vG(this.vG.icD) == false) goto L23;
        gA();
        return;
    L23:
        if (r3 == false) goto L26;
        dyT();
        return;
    L26:
        gA();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.pvs, com.bytedance.sdk.openadsdk.activity.sUS, com.bytedance.sdk.openadsdk.core.video.vG.icD
    public void IP() {
        if (this.so.FJ() == true) goto L5;
        return;
    L5:
        int r0 = com.bytedance.sdk.openadsdk.core.mnm.Jd().Gp(String.valueOf(this.vG.sUS)).sUS;
        boolean r2 = false;
        if (com.bytedance.sdk.openadsdk.core.model.rCZ.kj(this.vG.icD) == false) goto L11;
        if (((1.0d - (((double) this.yiw) / this.vG.ny.Gp())) * 100.0d) < r0) goto L24;
    L9:
        r2 = true;
    L24:
        if (r2 == false) goto L27;
        OT();
        return;
    L27:
        return;
    L11:
        if (((1.0f - (this.vG.dyT.kj() / this.vG.icD.AEt())) * 100.0f) < r0) goto L13;
        boolean r1 = true;
    L14:
        int r3 = com.bytedance.sdk.openadsdk.core.mnm.Jd().pvs(String.valueOf(this.vG.sUS));
        if (r3 != 0) goto L22;
        boolean r4 = this.vG.dx.Wyp().NB();
        if (this.vG.dyT.cR() == false) goto L19;
        r4 = true;
    L19:
        if (r1 == false) goto L24;
        if (r4 == false) goto L24;
    L22:
        if (r3 != 1) goto L24;
        r2 = r1;
        goto L24
    L13:
        r1 = false;
        goto L14
    }

    public void OT() {
        if (ny().Mxy().getBoolean("reward_verify", false) == false) goto L5;
        return;
    L5:
        if (ny().Ju() == true) goto L14;
        ny().Mxy().putBoolean("reward_verify", true);
        if (com.bytedance.sdk.openadsdk.core.mnm.Jd().mnm(String.valueOf(this.vG.sUS)) == false) goto L11;
        pvs(true, this.vG.icD.rCZ(), this.vG.icD.uc(), 0, "");
        return;
    L11:
        JSONObject r0 = ae();
        com.bytedance.sdk.openadsdk.core.mnm.vG().pvs(r0, new AnonymousClass6(this));
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.sUS
    protected boolean a_() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.sUS
    public String b_() {
        return "rewarded_video";
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.vG.icD
    public void c_() {
        Gp();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.pvs
    protected void icD() {
        this.vG.cRf.pvs(null, TTAdDislikeToast.getSkipText());
        this.vG.cRf.NB(true);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.pvs, com.bytedance.sdk.openadsdk.core.video.vG.icD
    public void kj() {
        OT();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.pvs, com.bytedance.sdk.openadsdk.core.video.vG.icD
    public void pvs(int r2) {
        if (r2 != 10000) goto L6;
        OT();
        return;
    }

    protected void pvs(long r5, long r7) {
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r0 = this.vG;
        if (r0.Ayu == false) goto L5;
        return;
    L5:
        long r6 = r5 + (((long) r0.CjQ) * 1000);
        if (this.uc != (-1)) goto L9;
        this.uc = com.bytedance.sdk.openadsdk.core.mnm.Jd().Gp(String.valueOf(this.vG.sUS)).sUS;
    L9:
        if (r7 > 0) goto L12;
        return;
    L12:
        if (r7 < CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) goto L18;
        if (r6 < 27000) goto L18;
        OT();
        return;
    L18:
        if (((r6 * 100) / r7) < this.uc) goto L21;
        OT();
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.pvs, com.bytedance.sdk.openadsdk.activity.sUS
    public void pvs(Activity r1, icD.Jd r2) {
        super.pvs(r1, r2);
        if (r1.isFinishing() == false) goto L5;
        return;
    L5:
        Intent r3 = r1.getIntent();
        this.zM = r3.getStringExtra("media_extra");
        this.cR = r3.getStringExtra("user_id");
    L10:
        th = move-exception;
        Ju.pvs("TTAD.RewardAdScene", th.getMessage());
        return;
    L7:
        if (mnm != null) goto L15;
        mnm = uc.pvs(this.vG.jhZ, "tt_reward_msg");     // Catch: Throwable -> L10
        Ju = uc.pvs(this.vG.jhZ, "tt_msgPlayable");     // Catch: Throwable -> L10
        bNS = uc.pvs(this.vG.jhZ, "tt_negtiveBtnBtnText");     // Catch: Throwable -> L10
        vA = uc.pvs(this.vG.jhZ, "tt_postiveBtnText");     // Catch: Throwable -> L10
        IP = uc.pvs(this.vG.jhZ, "tt_postiveBtnTextPlayable");     // Catch: Throwable -> L10
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.pvs, com.bytedance.sdk.openadsdk.core.video.vG.icD
    public void pvs(Bundle r1) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.vG.icD
    public boolean pvs(long r12, boolean r14) {
        if (this.so.pvs() == false) goto L26;
        com.bytedance.sdk.openadsdk.component.reward.view.vG r0 = this.vG.dX;
        if (r0 != null) goto L7;
    L9:
        yiw r1 = new yiw();
    L10:
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r3 = this.vG;
        r3.ny.pvs(r3.dX.icD(), r1);
        HashMap r9 = new HashMap();
        com.bytedance.sdk.openadsdk.component.reward.view.vG r2 = this.vG.dX;
        if (r2 == null) goto L21;
        r9.put("dynamic_show_type", Integer.valueOf(r2.Mxy()));
        JSONObject r4 = this.vG.dX.pvs(null);
        if (r4 == null) goto L21;
        Iterator<String> r5 = r4.keys();
    L16:
        if (r5.hasNext() == false) goto L21;
        String r6 = r5.next();
        r9.put(r6, r4.get(r6));     // Catch: JSONException -> L20
    L21:
        this.vG.ny.pvs(new AnonymousClass3(this));
        boolean r13 = this.vG.ny.pvs(r12, r14, r9, this.icD);
        if (r13 == false) goto L25;
        if (r14 == true) goto L25;
        this.sUS = (int) (System.currentTimeMillis() / 1000);
    L25:
        return r13;
    L7:
        if (r0.pvs() == null) goto L9;
        r1 = this.vG.dX.pvs().getAdShowTime();
        goto L10
    L26:
        yiw r7 = new yiw();
        r7.pvs(System.currentTimeMillis(), 1.0f);
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r8 = this.vG;
        r8.ny.pvs(r8.gSd.sUS(), r7);
        com.bykv.vk.openvk.component.video.api.Jd.vG.pvs r10 = new AnonymousClass4(this);
        this.vG.ny.pvs(r10);
        com.bytedance.sdk.openadsdk.core.model.mnm r11 = this.vG.gSd.bNS;
        if (r11 == null) goto L29;
        r11.pvs(r10);
    L29:
        boolean r15 = this.vG.ny.pvs(r12, r14, null, this.icD);
        if (r15 == false) goto L33;
        if (r14 == true) goto L33;
        this.sUS = (int) (System.currentTimeMillis() / 1000);
    L33:
        return r15;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.pvs
    protected void vG() {
        final View r0 = this.vG.gSd.Wyp();
        if (r0 == null) goto L5;
        View.OnClickListener r1 = new AnonymousClass1(this);
        r0.setOnClickListener(r1);
        r0.setTag(r0.getId(), r1);
    L5:
        this.vG.cRf.pvs(new AnonymousClass2(this, r0));
    }

    @Override // com.bytedance.sdk.openadsdk.activity.pvs
    protected void yiw() {
        CvL();
        if (this.so.pvs() == false) goto L6;
        this.vG.dX.Wyp();
        return;
    }
}
