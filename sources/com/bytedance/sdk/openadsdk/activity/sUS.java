package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.utils.ae;

/* JADX INFO: loaded from: classes2.dex */
public abstract class sUS {
    public int Mxy;
    public boolean Wyp;
    protected com.bytedance.sdk.openadsdk.Mxy.NB kj;
    private final icD pvs;
    protected IListenerManager qh;
    protected final cR so;

    public sUS(icD r2, cR r3, int r4) {
        this.kj = new AnonymousClass1(this);
        this.pvs = r2;
        this.so = r3;
        this.Mxy = r4;
    }

    private void icD(final String r3) {
        final String r1 = "FullScreen_executeMultiProcessCallback";
        ae.vG(new AnonymousClass3(this, r1, r3), 5);
    }

    private void pvs(final String r11, final boolean r12, final int r13, final String r14, final int r15, final String r16) {
        final String r2 = "Reward_executeMultiProcessCallback";
        ae.vG(new AnonymousClass2(this, r2, r11, r12, r13, r14, r15, r16), 5);
    }

    protected void CvL() {
        if (this.pvs.bNS() == false) goto L6;
        return;
    L6:
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L8;
        pvs("onAdShow");
    L9:
        this.pvs.mnm();
        return;
    L8:
        this.pvs.kj();
        goto L9
    }

    protected final void Gp() {
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L6;
        pvs("onAdVideoBarClick");
        return;
    L6:
        this.pvs.Wyp();
    }

    public void IP() {
    }

    public void Jd(Activity r1) {
    }

    public void NB(Activity r1) {
    }

    public Activity ZhG() {
        return this.pvs.vG();
    }

    protected abstract boolean a_();

    public void bNS() {
    }

    public abstract String b_();

    public void dX() {
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L6;
        pvs("onAdClose");
        return;
    L6:
        this.pvs.qh();
    }

    protected void dyT() {
        this.pvs.pvs(this);
    }

    public void icD(Activity r1) {
    }

    public icD ny() {
        return this.pvs;
    }

    public abstract View pvs();

    public void pvs(Activity r1) {
    }

    public void pvs(Activity r1, Bundle r2) {
    }

    public void pvs(Activity r1, icD.Jd r2) {
    }

    public void pvs(sUS r1, sUS r2, icD.Jd r3) {
    }

    protected void pvs(String r9) {
        if (a_() == false) goto L6;
        pvs(r9, false, 0, "", 0, "");
        return;
    L6:
        icD(r9);
    }

    protected final void pvs(boolean r11, int r12, String r13, int r14, String r15) {
        if (this.pvs.Ju() == false) goto L6;
        return;
    L6:
        if (com.bytedance.sdk.openadsdk.multipro.icD.vG() == false) goto L8;
        pvs("onRewardVerify", r11, r12, r13, r14, r15);
    L9:
        this.pvs.IP();
        return;
    L8:
        this.pvs.pvs(this, r11, r12, r13, r14, r15);
        goto L9
    }

    protected void pvs(boolean r7, boolean r8, boolean r9, int r10) {
        this.pvs.pvs(this, r7, r8, r9, r10);
    }

    protected abstract String uc();

    public void vA() {
    }

    protected final IListenerManager vG(int r2) {
        if (this.qh != null) goto L6;
        this.qh = IListenerManager.Stub.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.pvs.pvs().pvs(r2));
    L6:
        return this.qh;
    }

    public void vG(Activity r1) {
    }

    public abstract boolean zM();
}
