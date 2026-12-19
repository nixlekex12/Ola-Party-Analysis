package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.component.utils.dyT;
import com.bytedance.sdk.component.utils.mnm;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.component.reward.pvs.IP;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.utils.jlb;
import com.bytedance.sdk.openadsdk.utils.rCZ;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class vG extends sUS implements dyT.pvs, com.bytedance.sdk.openadsdk.core.video.vG.icD {
    private static String Jd;
    private static String Ju;
    private static String NB;
    private static String sUS;
    private static String yiw;
    private Bundle IP;
    private int bNS;
    private String cR;

    @Nullable
    protected com.bytedance.sdk.openadsdk.component.reward.icD.icD icD;
    private icD.Jd mnm;
    protected final dyT pvs;
    private boolean vA;
    protected com.bytedance.sdk.openadsdk.component.reward.pvs.pvs vG;
    private String zM;

    public vG(icD r1, cR r2, int r3) {
        super(r1, r2, r3);
        this.pvs = new dyT(Looper.getMainLooper(), this);
        this.bNS = 0;
        pvs(r2, this.IP);
        mnm();     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        Ju.pvs("TTAD.EndCardScene", "onCreate: ", th);
        dyT();
    }

    private boolean OT() {
        if (this.vG.Wyp.get() == false) goto L9;
        if (this.vG.yiw == false) goto L9;
        return false;
    L9:
        if (this.so.pvs() == true) goto L11;
        return true;
    L11:
        return this.vG.Wyp.get();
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
        r1.put("play_start_ts", 0);     // Catch: Throwable -> L10
        r1.put("play_end_ts", 0);     // Catch: Throwable -> L10
        r1.put("duration", r3);     // Catch: Throwable -> L10
        r1.put("user_id", this.cR);     // Catch: Throwable -> L10
        r1.put("trans_id", rCZ.pvs().replace("-", ""));     // Catch: Throwable -> L10
        return r1;
    L6:
        if (r2 != 1) goto L8;
        r5 = jlb.vG();     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        Ju.pvs("TTAD.EndCardScene", "", th);
        return null;
    }

    private void cR() {
        if (this.vA == false) goto L5;
        return;
    L5:
        this.vA = true;
        this.icD.pvs(this.kj);
        rCZ();
    }

    private void mnm() {
        this.vG.qD.pvs(this.icD);
        this.icD.pvs(this, this.pvs);
        this.icD.kj();
    }

    private void pvs(cR r9, Bundle r10) {
        Activity r6 = ZhG();
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r7 = new com.bytedance.sdk.openadsdk.component.reward.pvs.pvs(r6, this.pvs, r9, this, 2);
        this.vG = r7;
        r7.Ayu = ny().pvs();
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r11 = this.vG;
        r11.elv = this;
        r11.jlb = ny().vA();
        Intent r12 = r6.getIntent();
        com.bytedance.sdk.openadsdk.component.reward.pvs.icD.pvs(this.vG, r12, r10);
        com.bytedance.sdk.openadsdk.component.reward.icD.icD r13 = com.bytedance.sdk.openadsdk.component.reward.icD.sUS.pvs(this.vG);
        this.icD = r13;
        this.vG.Zm = r13;
        Objects.toString(this.icD);
    }

    static /* synthetic */ boolean pvs(vG r0, boolean r1, boolean r2) {
        return r0.pvs(r1, r2);
    }

    private boolean pvs(final boolean r4, boolean r5) {
        if (this.vG.Jd == true) goto L5;
    L29:
        return false;
    L5:
        if (ny().Mxy().getBoolean("reward_verify", false) == true) goto L29;
        if (ny().Ju() == true) goto L29;
        if (r5 == true) goto L14;
        if (ny().Mxy().getBoolean("user_has_give_up_reward", false) == false) goto L14;
        return false;
    L14:
        if (com.bytedance.sdk.openadsdk.core.mnm.Jd().so(String.valueOf(this.vG.sUS)) == true) goto L20;
        if (r5 == true) goto L17;
        return false;
    L17:
        if (r4 == false) goto L20;
        dyT();
        return true;
    L20:
        this.vG.uc.set(true);
        if (r4 == false) goto L23;
        this.vG.dyT.bNS();
    L23:
        final com.bytedance.sdk.openadsdk.core.widget.pvs r6 = new com.bytedance.sdk.openadsdk.core.widget.pvs(this.vG.od);
        this.icD.Ju = r6;
        if (r4 == false) goto L26;
        com.bytedance.sdk.openadsdk.core.widget.pvs r0 = r6.pvs(Jd);
        String r1 = NB;
    L27:
        r0.icD(r1).vG(sUS);
        this.icD.Ju.pvs(new AnonymousClass4(this, r4, r6)).show();
        return true;
    L26:
        r0 = r6.pvs(yiw);
        r1 = Ju;
        goto L27
    }

    private void rCZ() {
        final View r0 = this.vG.gSd.Wyp();
        if (r0 == null) goto L5;
        View.OnClickListener r1 = new AnonymousClass1(this);
        r0.setOnClickListener(r1);
        r0.setTag(r0.getId(), r1);
    L5:
        this.vG.cRf.pvs(new AnonymousClass2(this, r0));
    }

    @Override // com.bytedance.sdk.openadsdk.activity.sUS, com.bytedance.sdk.openadsdk.core.video.vG.icD
    public void IP() {
        boolean r2 = false;
        if (((1.0f - (this.vG.dyT.kj() / this.vG.icD.AEt())) * 100.0f) < com.bytedance.sdk.openadsdk.core.mnm.Jd().Gp(String.valueOf(this.vG.sUS)).sUS) goto L5;
        boolean r0 = true;
    L6:
        int r1 = com.bytedance.sdk.openadsdk.core.mnm.Jd().pvs(String.valueOf(this.vG.sUS));
        if (r1 != 0) goto L14;
        boolean r3 = this.vG.dx.Wyp().NB();
        if (this.vG.dyT.cR() == false) goto L11;
        r3 = true;
    L11:
        if (r0 == false) goto L16;
        if (r3 == false) goto L16;
        r2 = true;
    L16:
        if (r2 == false) goto L19;
        vG();
        return;
    L19:
        return;
    L14:
        if (r1 != 1) goto L16;
        r2 = r0;
        goto L16
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.vG.icD
    public final void Jd() {
        Gp();
        this.vG.icD.udE();
        this.vG.icD.pvs(true);
        if (cR.NB(this.vG.icD) == false) goto L6;
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r0 = this.vG;
        cR r1 = r0.icD;
        com.bytedance.sdk.openadsdk.icD.vG.icD(r1, r0.NB, r1.QnQ());
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.sUS
    public final void Jd(Activity r2) {
        super.Jd(r2);
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r0 = this.vG;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.dx.ae();
        com.bytedance.sdk.openadsdk.utils.vG.pvs(r2, this.vG.icD);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.vG.icD
    public final void Mxy() {
    }

    public void NB() {
        com.bytedance.sdk.openadsdk.component.reward.icD.icD r0 = this.icD;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.Gp();
        this.vG.sP.icD();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.sUS
    public final void NB(Activity r1) {
        super.NB(r1);
        com.bytedance.sdk.openadsdk.component.reward.icD.icD r2 = this.icD;
        if (r2 != null) goto L5;
        return;
    L5:
        r2.rCZ();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.vG.icD
    public final View Wyp() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.sUS
    protected boolean a_() {
        return this.vG.Jd;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.sUS
    public void bNS() {
        super.bNS();
        com.bytedance.sdk.openadsdk.component.reward.icD.icD r0 = this.icD;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.ny();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.sUS
    public String b_() {
        return this.vG.NB;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.vG.icD
    public void c_() {
        Gp();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.sUS
    public final void icD(Activity r4) {
        super.icD(r4);
        if (this.vG == null) goto L22;
        com.bytedance.sdk.openadsdk.component.reward.icD.icD r5 = this.icD;
        if (r5 == null) goto L23;
        r5.cR();
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r6 = this.vG;
        r6.ZsW = true;
        r6.CvL.icD(this.pvs);
        if (OT() == false) goto L10;
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r7 = this.vG;
        r7.cRf.pvs(r7.icD.yhq());
    L10:
        this.vG.gSd.bNS();
        this.vG.dx.zM();
        this.vG.dyT.Ju();
        if (this.icD.icD() == false) goto L17;
        this.vG.ny.pvs(this.icD);
        IP r8 = this.vG.ny;
        if (this.bNS == 0) goto L15;
        boolean r1 = true;
    L16:
        r8.pvs(false, this, r1);
        goto L17
    L15:
        r1 = false;
    L17:
        this.bNS++;
        com.bytedance.sdk.openadsdk.component.reward.view.vG r9 = this.vG.dX;
        if (r9 == null) goto L20;
        r9.yiw();
    L20:
        this.vG.CvL.pvs(this.pvs);
        this.icD.uc();
        return;
    L23:
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.vG.icD
    public void kj() {
        vG();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.sUS
    public final View pvs() {
        return this.vG.qD;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.vG.icD
    public void pvs(int r1) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.sUS
    public final void pvs(Activity r1, Bundle r2) {
        this.IP = r2;
        super.pvs(r1, r2);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.sUS
    public void pvs(Activity r1, icD.Jd r2) {
        super.pvs(r1, r2);
        this.mnm = r2;
        Intent r3 = r1.getIntent();
        this.zM = r3.getStringExtra("media_extra");
        this.cR = r3.getStringExtra("user_id");
    L7:
        th = move-exception;
        Ju.pvs("TTAD.EndCardScene", th.getMessage());
    L9:
        cR();
        so();
        return;
    L4:
        if (yiw != null) goto L9;
        yiw = uc.pvs(this.vG.jhZ, "tt_reward_msg");     // Catch: Throwable -> L7
        Jd = uc.pvs(this.vG.jhZ, "tt_msgPlayable");     // Catch: Throwable -> L7
        sUS = uc.pvs(this.vG.jhZ, "tt_negtiveBtnBtnText");     // Catch: Throwable -> L7
        Ju = uc.pvs(this.vG.jhZ, "tt_postiveBtnText");     // Catch: Throwable -> L7
        NB = uc.pvs(this.vG.jhZ, "tt_postiveBtnTextPlayable");     // Catch: Throwable -> L7
        goto L9
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.vG.icD
    public void pvs(Bundle r1) {
    }

    @Override // com.bytedance.sdk.component.utils.dyT.pvs
    public final void pvs(Message r2) {
        com.bytedance.sdk.openadsdk.component.reward.icD.icD r0 = this.icD;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.pvs(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.sUS
    public void pvs(sUS r1, sUS r2, icD.Jd r3) {
        super.pvs(r1, r2, r3);
        if (r1 != null) goto L10;
        if (r2 != this) goto L6;
        return;
    L6:
        if (com.bytedance.sdk.openadsdk.core.model.rCZ.icD(this.vG.icD) == false) goto L8;
        ny().pvs(pvs());
    L8:
        cR();
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.vG.icD
    public boolean pvs(long r1, boolean r3) {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.vG.icD
    public final void qh() {
        if (this.vG.IP.getAndSet(true) == true) goto L5;
    L7:
        this.vG.Gp.pvs();
        return;
    L5:
        if (com.bytedance.sdk.openadsdk.core.model.rCZ.qh(this.vG.icD) == true) goto L7;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.vG.icD
    public final void sUS() {
        CvL();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.vG.icD
    public final void so() {
        if (ny() != null) goto L5;
        return;
    L5:
        boolean r4 = this.mnm.pvs.getBoolean("isSkip", false);
        boolean r5 = this.mnm.pvs.getBoolean("force", false);
        boolean r6 = this.mnm.pvs.getBoolean("isFromLandingPage", false);
        this.vG.sP.pvs(r4, r5, r6, this.icD, this.mnm.icD);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.sUS
    protected String uc() {
        return this.vG.sq;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.sUS
    public void vA() {
        super.vA();
        com.bytedance.sdk.openadsdk.component.reward.icD.icD r0 = this.icD;
        if (r0 == null) goto L6;
        r0.ZhG();
        return;
    }

    public void vG() {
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
        com.bytedance.sdk.openadsdk.core.mnm.vG().pvs(r0, new AnonymousClass3(this));
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.sUS
    public void vG(Activity r1) {
        super.vG(r1);
        com.bytedance.sdk.openadsdk.component.reward.icD.icD r2 = this.icD;
        if (r2 != null) goto L5;
        return;
    L5:
        r2.OT();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.sUS
    public boolean zM() {
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r0 = this.vG;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.ny.ZhG() == false) goto L10;
        return true;
    L10:
        return false;
    }
}
