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
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.component.reward.pvs.IP;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.model.rCZ;
import com.bytedance.sdk.openadsdk.utils.zM;
import com.huawei.hms.android.HwBuildEx;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public abstract class pvs extends sUS implements dyT.pvs, com.bytedance.sdk.openadsdk.component.reward.pvs.NB.pvs, com.bytedance.sdk.openadsdk.core.video.vG.icD {
    private boolean IP;
    protected int Jd;
    private int Ju;
    private final AtomicBoolean NB;
    private boolean bNS;

    @Nullable
    protected com.bytedance.sdk.openadsdk.component.reward.icD.icD icD;
    protected final dyT pvs;
    private int sUS;
    protected com.bytedance.sdk.openadsdk.component.reward.pvs.pvs vG;
    private Bundle yiw;

    public pvs(icD r1, cR r2, int r3) {
        super(r1, r2, r3);
        this.pvs = new dyT(Looper.getMainLooper(), this);
        this.NB = new AtomicBoolean(false);
        this.sUS = 1;
        this.Ju = 0;
        this.IP = false;
    }

    private void OT() {
        this.vG.qD.pvs(this.icD);
        this.icD.pvs(this, this.pvs);
        this.icD.kj();
    }

    private void ae() {
        this.icD.pvs(this.kj);
        this.Jd = (int) this.vG.ny.Gp();
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r0 = this.vG;
        if (r0.Ayu == false) goto L5;
        pvs(r0.Gp.NB());
        pvs(this.vG.Gp.Jd());
    L5:
        vG();
        dx();
        if (this.vG.icD.ig() != null) goto L8;
        return;
    L8:
        if (this.vG.icD.ig().pvs() == null) goto L12;
        this.vG.icD.ig().pvs().pvs(0);
        return;
    }

    private void dx() {
        if (this.so.pvs() == false) goto L5;
        return;
    L5:
        if (rCZ.qh(this.vG.icD) == false) goto L8;
        pvs(false, com.bytedance.sdk.openadsdk.icD.icD.C0254icD.vG);
        return;
    L8:
        com.bytedance.sdk.openadsdk.component.reward.icD.icD r0 = this.icD;
        if (r0 == null) goto L13;
        r0.pvs(this.vG.gSd.sUS());
        this.icD.CvL();
        return;
    }

    private boolean gA() {
        if (this.vG.Wyp.get() == false) goto L9;
        if (this.vG.yiw == false) goto L9;
        return false;
    L9:
        if (this.so.pvs() == true) goto L11;
        return true;
    L11:
        return this.vG.Wyp.get();
    }

    private void jlb() {
        if (this.so.pvs() == true) goto L6;
        return;
    L6:
        if (this.IP == false) goto L8;
        return;
    L8:
        this.IP = true;
        pvs().post(new AnonymousClass2(this));
    }

    static /* synthetic */ int pvs(pvs r0) {
        return r0.sUS;
    }

    private void pvs(com.bytedance.sdk.openadsdk.core.icD.icD r4) {
        if (r4 == null) goto L5;
        HashMap r0 = new HashMap();
        r0.put("ad_show_order", Integer.valueOf(this.Mxy + 1));
        r4.pvs(r0);
        return;
    }

    private void pvs(cR r9, Bundle r10) {
        Activity r6 = ZhG();
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r7 = new com.bytedance.sdk.openadsdk.component.reward.pvs.pvs(r6, this.pvs, r9, this, 1);
        this.vG = r7;
        r7.Ayu = ny().pvs();
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r0 = this.vG;
        r0.tQ = ny().yiw();
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r1 = this.vG;
        r1.elv = this;
        r1.jlb = ny().vA();
        Intent r2 = r6.getIntent();
        com.bytedance.sdk.openadsdk.component.reward.pvs.icD.pvs(this.vG, r2, r10);
        if (r2 == null) goto L5;
        com.bytedance.sdk.openadsdk.component.reward.pvs.icD.pvs(r2, this.vG);
        r9.pvs(r2.getLongExtra("start_show_time", 0));
    L5:
        if (r10 != null) goto L7;
    L9:
        com.bytedance.sdk.openadsdk.component.reward.icD.icD r11 = com.bytedance.sdk.openadsdk.component.reward.icD.sUS.pvs(this.vG);
        this.icD = r11;
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r3 = this.vG;
        r3.Zm = r11;
        r3.sP.pvs(this);
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r12 = this.vG;
        if (r12.Ayu == false) goto L12;
        r12.ny.pvs(new AnonymousClass1(this));
        ny().yiw().setShowSound(cR.NB(r9));
    L12:
        Objects.toString(this.icD);
        return;
    L7:
        if (this.vG.rW == false) goto L9;
        icD();
        goto L9
    }

    @Override // com.bytedance.sdk.openadsdk.activity.sUS, com.bytedance.sdk.openadsdk.core.video.vG.icD
    public void IP() {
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

    protected final void Ju() {
        this.pvs.removeMessages(400);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.vG.icD
    public final void Mxy() {
        this.vG.ny.ae();
    }

    protected final void NB() {
        Message r0 = new Message();
        r0.what = 400;
        if (this.so.FJ() == false) goto L5;
        pvs(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
    L5:
        this.pvs.sendMessageDelayed(r0, 2000);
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
        return this.vG.ny.gA();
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

    public void cR() {
        com.bytedance.sdk.openadsdk.core.video.pvs.icD r0 = cR.pvs(CacheDirFactory.getICacheDir(this.so.LHy()).pvs(), this.so);
        r0.pvs("material_meta", this.so);
        r0.pvs("ad_slot", this.so.jlb());
        com.bytedance.sdk.openadsdk.core.video.Jd.pvs.pvs(r0, new AnonymousClass3(this));
    }

    protected icD.Jd icD(int r2) {
        icD.Jd r0 = new icD.Jd(r2);
        r0.vG = this.vG.ea;
        return r0;
    }

    protected abstract void icD();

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
        if (gA() == false) goto L10;
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r7 = this.vG;
        r7.cRf.pvs(r7.icD.yhq());
    L10:
        this.vG.gSd.bNS();
        this.vG.dx.zM();
        this.vG.dyT.Ju();
        if (this.icD.icD() == false) goto L17;
        this.vG.ny.pvs(this.icD);
        IP r8 = this.vG.ny;
        if (this.Ju == 0) goto L15;
        boolean r1 = true;
    L16:
        r8.pvs(false, this, r1);
        goto L17
    L15:
        r1 = false;
    L17:
        this.Ju++;
        jlb();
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

    public void kj() {
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.pvs.NB.pvs
    public void mnm() {
        icD r0 = ny();
        if (r0 == null) goto L8;
        vG r1 = r0.NB();
        if (r1 == null) goto L9;
        r1.NB();
        return;
    L9:
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.sUS
    public final View pvs() {
        return this.vG.qD;
    }

    public void pvs(float r4) {
        icD r0 = ny();
        if (r0 != null) goto L5;
        return;
    L5:
        r0.pvs(r4);
        if (this.bNS == false) goto L8;
        return;
    L8:
        if (r4 < (this.so.Eyq() / 100.0f)) goto L14;
        this.bNS = true;
        sUS r5 = r0.so();
        if ((r5 instanceof pvs) == false) goto L15;
        ((pvs) r5).cR();
        return;
    L15:
        return;
    }

    public void pvs(int r1) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.sUS
    public void pvs(Activity r1) {
        super.pvs(r1);
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r2 = this.vG;
        if (r2 != null) goto L5;
        return;
    L5:
        r2.CvL.pvs();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.sUS
    public final void pvs(Activity r1, Bundle r2) {
        this.yiw = r2;
        super.pvs(r1, r2);
        pvs(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.sUS
    public void pvs(Activity r2, icD.Jd r3) {
        super.pvs(r2, r3);
        this.sUS = this.so.rcB();
        pvs(this.so, this.yiw);
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r4 = this.vG;
        if (r4.Ayu == true) goto L5;
    L13:
        OT();     // Catch: Throwable -> L10
        ae();
        return;
    L10:
        th = move-exception;
        Ju.pvs("TTAD.AdScene", "onCreate: ", th);
        com.bytedance.sdk.openadsdk.Wyp.vG.icD();
        dyT();
        return;
    L5:
        if (this.Mxy <= 0) goto L13;
        r4.ea = r3.vG;
        goto L13
    }

    public abstract void pvs(Bundle r1);

    @Override // com.bytedance.sdk.component.utils.dyT.pvs
    public final void pvs(Message r2) {
        com.bytedance.sdk.openadsdk.component.reward.icD.icD r0 = this.icD;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.pvs(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.sUS
    public void pvs(sUS r3, sUS r4, icD.Jd r5) {
        super.pvs(r3, r4, r5);
        if (r3 != this) goto L22;
        if ((r4 instanceof vG) == false) goto L22;
        int r6 = r5.icD;
        if (r6 != 3) goto L11;
        IP r7 = this.vG.ny;
        int r8 = !r7.CvL() ? 1 : 0;
        int r0 = 2;
    L9:
        r7.pvs(r8, r0);
    L20:
        this.vG.cRf.pvs(false);
        this.vG.cRf.Jd(false);
        goto L22
    L11:
        if (r6 != 6) goto L14;
        r7 = this.vG.ny;
        r8 = !r7.CvL() ? 1 : 0;
        r0 = !this.vG.ny.CvL() ? 1 : 0;
        goto L9
    L14:
        if (r6 != 5) goto L20;
        if (cR.NB(this.vG.icD) == true) goto L20;
        if (r5.Jd == false) goto L20;
        this.vG.ny.pvs("skip", true);
    L22:
        if (r4.Mxy == 0) goto L24;
        return;
    L24:
        if (this.Mxy == 0) goto L30;
        this.so.Mxy("0");
        Map<String, Object> r9 = this.so.Wby();
        if (r9 == null) goto L31;
        r9.put("price", "0");
        return;
    L31:
        return;
    }

    public final void pvs(boolean r2, int r3) {
        pvs(r2, false, r3);
    }

    public final void pvs(boolean r8, boolean r9, int r10) {
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r0 = this.vG;
        r0.sP.pvs(r8, r9, false, r0.Zm, r10);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.pvs.NB.pvs
    public void pvs(boolean r1, boolean r2, boolean r3, com.bytedance.sdk.openadsdk.component.reward.icD.icD r4, int r5) {
        pvs(r1, r2, r3, r5);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.vG.icD
    public final void qh() {
        if (this.vG.IP.getAndSet(true) == true) goto L5;
    L7:
        this.vG.Gp.pvs();
        return;
    L5:
        if (rCZ.qh(this.vG.icD) == true) goto L7;
    }

    public void rCZ() {
        ny().pvs(this, icD(com.bytedance.sdk.openadsdk.icD.icD.C0254icD.icD));
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.vG.icD
    public final void sUS() {
        if (this.NB.compareAndSet(false, true) == true) goto L5;
        return;
    L5:
        zM.pvs("BVA", "invoke callback onShow, ".concat(String.valueOf(this)));
        yiw();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.vG.icD
    public final void so() {
        com.bytedance.sdk.openadsdk.component.reward.icD.icD r0 = this.icD;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.IP();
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

    protected abstract void vG();

    @Override // com.bytedance.sdk.openadsdk.activity.sUS
    public void vG(Activity r1) {
        super.vG(r1);
        com.bytedance.sdk.openadsdk.component.reward.icD.icD r2 = this.icD;
        if (r2 != null) goto L5;
        return;
    L5:
        r2.OT();
    }

    protected abstract void yiw();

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
