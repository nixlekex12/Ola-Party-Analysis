package com.bytedance.sdk.openadsdk.activity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.dyT;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.component.reward.pvs.IP;
import com.bytedance.sdk.openadsdk.component.reward.pvs.so;
import com.bytedance.sdk.openadsdk.core.Ju;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.model.rCZ;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.ny;
import com.bytedance.sdk.openadsdk.utils.zM;
import com.huawei.hms.android.HwBuildEx;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public abstract class TTBaseVideoActivity extends TTBaseActivity implements dyT.pvs, com.bytedance.sdk.openadsdk.core.video.vG.icD {
    final dyT Jd;
    private final AtomicBoolean Ju;
    int Mxy;
    protected IListenerManager NB;
    protected com.bytedance.sdk.openadsdk.Mxy.NB Wyp;
    com.bytedance.sdk.openadsdk.component.reward.pvs.pvs icD;
    private int kj;
    public final String pvs;
    private boolean qh;
    int sUS;
    boolean so;

    @Nullable
    protected com.bytedance.sdk.openadsdk.component.reward.icD.icD vG;

    public TTBaseVideoActivity() {
        if (vA() == false) goto L5;
        String r0 = "rewarded_video";
    L6:
        this.pvs = r0;
        this.Jd = new dyT(Looper.getMainLooper(), this);
        this.qh = false;
        this.kj = 0;
        this.Mxy = 1;
        this.Ju = new AtomicBoolean(false);
        this.Wyp = new AnonymousClass2(this);
        return;
    L5:
        r0 = "fullscreen_interstitial_ad";
        goto L6
    }

    private void pvs(cR r8, Bundle r9) {
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r6 = new com.bytedance.sdk.openadsdk.component.reward.pvs.pvs(this, this.Jd, r8, this, 0);
        this.icD = r6;
        com.bytedance.sdk.openadsdk.component.reward.pvs.icD.pvs(r6, getIntent(), r9);
        Intent r0 = getIntent();
        if (r0 == null) goto L5;
        pvs(r0);
        r8.pvs(r0.getLongExtra("start_show_time", 0));
    L5:
        if (r9 != null) goto L7;
    L9:
        com.bytedance.sdk.openadsdk.component.reward.icD.icD r10 = com.bytedance.sdk.openadsdk.component.reward.icD.sUS.pvs(this.icD);
        this.vG = r10;
        this.icD.Zm = r10;
        Objects.toString(this.vG);
        return;
    L7:
        if (this.icD.rW == false) goto L9;
        pvs();
        goto L9
    }

    private boolean rCZ() {
        if (this.icD.Wyp.get() == false) goto L9;
        if (this.icD.yiw == false) goto L9;
        return false;
    L9:
        if ((this instanceof TTFullScreenExpressVideoActivity) == true) goto L16;
        if ((this instanceof TTRewardExpressVideoActivity) == true) goto L16;
        return true;
    L16:
        return this.icD.Wyp.get();
    }

    private void uc() {
        this.vG.pvs(this.Wyp);
        this.sUS = (int) this.icD.ny.Gp();
        mnm();
        vG();
        if (this.icD.icD.ig() != null) goto L5;
        return;
    L5:
        if (this.icD.icD.ig().pvs() == null) goto L9;
        this.icD.icD.ig().pvs().pvs(0);
        return;
    }

    private void zM() {
        setContentView(this.icD.qD);
        this.icD.qD.pvs(this.vG);
        this.vG.pvs(this, this.Jd);
        this.vG.kj();
    }

    protected void Ju() {
        Message r0 = new Message();
        r0.what = 400;
        if (vA() == false) goto L5;
        pvs(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
    L5:
        this.Jd.sendMessageDelayed(r0, 2000);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.vG.icD
    public void Mxy() {
        this.icD.ny.ae();
    }

    protected abstract void NB();

    @Override // com.bytedance.sdk.openadsdk.core.video.vG.icD
    public View Wyp() {
        return this.icD.ny.gA();
    }

    protected void bNS() {
        this.Jd.removeMessages(400);
    }

    public boolean cR() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    public void finish() {
        super.finish();
        if (this.icD != null) goto L6;
        return;
    L6:
        if (ny.NB() == false) goto L9;
        Pj.icD(this);
    L9:
        if (rCZ.icD(this.icD.icD) == true) goto L11;
        return;
    L11:
        if (this.icD.Wyp.get() == true) goto L15;
        ApmHelper.reportCustomError("invalid finish", "playable", new RuntimeException());
        return;
    }

    protected IListenerManager icD(int r2) {
        if (this.NB != null) goto L6;
        this.NB = IListenerManager.Stub.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.pvs.pvs().pvs(r2));
    L6:
        return this.NB;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.vG.icD
    public void kj() {
    }

    protected abstract void mnm();

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r0 = this.icD;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.CvL.pvs();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.icD == null) goto L9;
        com.bytedance.sdk.openadsdk.component.reward.icD.icD r0 = this.vG;
        if (r0 == null) goto L9;
        r0.ZhG();
        return;
    L9:
        super.onBackPressed();
    }

    @Override // android.app.Activity
    protected void onCreate(@Nullable Bundle r3) {
        super.onCreate(r3);
        zM.pvs("BVA", "onCreate ".concat(String.valueOf(this)));
        mnm.pvs(getApplicationContext());
        if (Ju.NB() == true) goto L6;
        finish();
        return;
    L6:
        cR r0 = com.bytedance.sdk.openadsdk.component.reward.pvs.icD.pvs(getIntent(), r3, this);
        if (r0 != null) goto L10;
        finish();
        return;
    L10:
        com.bytedance.sdk.openadsdk.utils.icD.pvs(r0);
        this.Mxy = r0.rcB();
        pvs(r0, r3);
        if (r3 != null) goto L13;
    L29:
        zM();     // Catch: Throwable -> L26
        uc();
        return;
    L26:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.BVA", "onCreate: ", th);
        com.bytedance.sdk.openadsdk.Wyp.vG.icD();
        finish();
        return;
    L13:
        if (r0.reT() == false) goto L16;
        this.Ju.set(true);
    L16:
        if (r0.Mvw() == false) goto L20;
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r4 = this.icD;
        if (r4 == null) goto L20;
        r4.Ju.set(true);
    L20:
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r5 = this.icD;
        if (r5 == null) goto L29;
        r5.Gp.yiw();
        goto L29
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        zM.pvs("BVA", "onDestroy ".concat(String.valueOf(this)));
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r0 = this.icD;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.vG != null) goto L8;
        return;
    L8:
        if (r0.neB > 0) goto L10;
    L12:
        this.icD.gA.icD();
        this.Jd.removeCallbacksAndMessages(null);
        this.vG.ny();
        com.bytedance.sdk.openadsdk.mnm.pvs.NB.pvs(this.icD.icD);
        final AdSlot r1 = this.icD.icD.jlb();
        if (this.icD.ny.ZhG() == true) goto L20;
        if (r1 != null) goto L16;
        return;
    L16:
        if (TextUtils.isEmpty(r1.getBidAdm()) == false) goto L22;
        Ju.icD().post(new AnonymousClass1(this, r1));
        return;
    L22:
        return;
    L20:
        return;
    L10:
        if (r0.Ju.get() == false) goto L12;
        String r2 = String.valueOf(SystemClock.elapsedRealtime() - this.icD.neB);
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r3 = this.icD;
        com.bytedance.sdk.openadsdk.icD.vG.pvs(r2, r3.icD, this.pvs, r3.ny.pvs());
        this.icD.neB = 0;
        goto L12
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        zM.pvs("BVA", "onPause ".concat(String.valueOf(this)));
        com.bytedance.sdk.openadsdk.component.reward.icD.icD r0 = this.vG;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.rCZ();
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r0 = this.icD;
        if (r0 == null) goto L17;
        cR r1 = r0.icD;
        if (r1 != null) goto L7;
        return;
    L7:
        if (this.yiw == false) goto L14;
        if (r1.sR() == true) goto L14;
        if (TextUtils.isEmpty(cR.pvs(this, r1)) == true) goto L14;
        finish();
    L14:
        if (r1.sR() == false) goto L19;
        r1.NB(false);
        return;
    L19:
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        zM.pvs("BVA", "onResume ".concat(String.valueOf(this)));
        if (this.icD == null) goto L22;
        com.bytedance.sdk.openadsdk.component.reward.icD.icD r0 = this.vG;
        if (r0 == null) goto L23;
        r0.cR();
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r1 = this.icD;
        r1.ZsW = true;
        r1.CvL.icD(this.Jd);
        if (rCZ() == false) goto L10;
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r2 = this.icD;
        r2.cRf.pvs(r2.icD.yhq());
    L10:
        this.icD.gSd.bNS();
        this.icD.dx.zM();
        this.icD.dyT.Ju();
        if (this.vG.icD() == false) goto L17;
        this.icD.ny.pvs(this.vG);
        IP r3 = this.icD.ny;
        if (this.kj == 0) goto L15;
        boolean r4 = true;
    L16:
        r3.pvs(false, this, r4);
        goto L17
    L15:
        r4 = false;
    L17:
        this.kj++;
        yiw();
        com.bytedance.sdk.openadsdk.component.reward.view.vG r5 = this.icD.dX;
        if (r5 == null) goto L20;
        r5.yiw();
    L20:
        this.icD.CvL.pvs(this.Jd);
        this.vG.uc();
        return;
    L23:
        return;
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle r3) {
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r0 = this.icD;
        if (r0 != null) goto L7;
        super.onSaveInstanceState(r3);
        return;
    L7:
        if (r0.Ju.get() == false) goto L10;
        this.icD.icD.so(true);
    L10:
        if (this.Ju.get() == false) goto L12;
        this.icD.icD.fhd();
    L12:
        com.bytedance.sdk.openadsdk.component.reward.pvs.icD.pvs(this.icD, r3);
        super.onSaveInstanceState(r3);
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        zM.pvs("BVA", "onStart ".concat(String.valueOf(this)));
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r0 = this.icD;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.dx.ae();
        com.bytedance.sdk.openadsdk.utils.vG.pvs(this, this.icD.icD);
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        zM.pvs("BVA", "onStop ".concat(String.valueOf(this)));
        com.bytedance.sdk.openadsdk.component.reward.icD.icD r0 = this.vG;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.OT();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean r3) {
        super.onWindowFocusChanged(r3);
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r0 = this.icD;
        if (r0 == null) goto L7;
        so r1 = r0.Gp;
        if (r1 == null) goto L7;
        r1.icD(r3);
        this.icD.Gp.vG(r3);
    L7:
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r2 = this.icD;
        if (r2 == null) goto L13;
        com.bytedance.sdk.openadsdk.component.reward.icD.icD r4 = r2.Zm;
        if ((r4 instanceof com.bytedance.sdk.openadsdk.component.reward.icD.NB) == false) goto L14;
        ((com.bytedance.sdk.openadsdk.component.reward.icD.NB) r4).icD(r3);
        return;
    L14:
        return;
    }

    protected abstract void pvs();

    protected void pvs(@NonNull Intent r1) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.vG.icD
    public void pvs(Bundle r1) {
    }

    @Override // com.bytedance.sdk.component.utils.dyT.pvs
    public void pvs(Message r2) {
        com.bytedance.sdk.openadsdk.component.reward.icD.icD r0 = this.vG;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.pvs(r2);
    }

    public void pvs(boolean r2, int r3) {
        pvs(r2, false, r3);
    }

    public void pvs(boolean r3, boolean r4, int r5) {
        com.bytedance.sdk.openadsdk.component.reward.icD.icD r0 = this.vG;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.pvs(r3, r4, false, r5);
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.vG.icD
    public void qh() {
        if (this.icD.IP.getAndSet(true) == true) goto L5;
    L7:
        this.icD.Gp.pvs();
        return;
    L5:
        if (rCZ.qh(this.icD.icD) == true) goto L7;
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.vG.icD
    public final void sUS() {
        if (this.Ju.compareAndSet(false, true) == true) goto L5;
        return;
    L5:
        zM.pvs("BVA", "invoke callback onShow, ".concat(String.valueOf(this)));
        NB();
    }

    @Override // com.bytedance.sdk.openadsdk.core.video.vG.icD
    public void so() {
        com.bytedance.sdk.openadsdk.component.reward.icD.icD r0 = this.vG;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.IP();
    }

    public abstract boolean vA();

    protected void vG() {
        if (rCZ.qh(this.icD.icD) == false) goto L6;
        pvs(false, com.bytedance.sdk.openadsdk.icD.icD.C0254icD.vG);
        return;
    L6:
        com.bytedance.sdk.openadsdk.component.reward.icD.icD r0 = this.vG;
        if (r0 == null) goto L10;
        r0.pvs(this.icD.gSd.sUS());
        this.vG.CvL();
        return;
    }

    protected void yiw() {
        if (cR() == true) goto L6;
        return;
    L6:
        if (this.qh == false) goto L8;
        return;
    L8:
        this.qh = true;
        getWindow().getDecorView().post(new AnonymousClass3(this));
    }
}
