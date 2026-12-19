package com.bytedance.sdk.openadsdk.component.reward.view;

import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.icD.IP;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.model.zM;
import com.bytedance.sdk.openadsdk.core.nativeexpress.FullRewardExpressBackupView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.kj;
import com.bytedance.sdk.openadsdk.core.nativeexpress.vA;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.ae;

/* JADX INFO: loaded from: classes2.dex */
public class FullRewardExpressView extends NativeExpressView {
    public static float pvs = 100.0f;
    private final com.bytedance.sdk.openadsdk.component.reward.pvs.pvs Jd;
    kj icD;
    FullRewardExpressBackupView vG;

    static {
    }

    public FullRewardExpressView(com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r8, AdSlot r9, String r10) {
        super(r8.od, r8.icD, r9, r10, r8.ea, !r8.Ayu);
        this.Jd = r8;
    }

    static /* synthetic */ cR pvs(FullRewardExpressView r0) {
        return r0.qh;
    }

    static /* synthetic */ void pvs(FullRewardExpressView r0, IP r1) {
        r0.vG(r1);
    }

    private void vG(IP r13) {
        if (r13 != null) goto L4;
        return;
    L4:
        double r0 = r13.sUS();
        double r2 = r13.yiw();
        double r4 = r13.so();
        double r6 = r13.Mxy();
        int r1 = Pj.icD(this.so, (float) r0);
        int r3 = Pj.icD(this.so, (float) r2);
        int r5 = Pj.icD(this.so, (float) r4);
        int r7 = Pj.icD(this.so, (float) r6);
        if (r6 == 0.0d) goto L9;
        if (r4 == 0.0d) goto L9;
    L12:
        if (this.Gp.vG() == 7) goto L14;
    L19:
        FrameLayout.LayoutParams r14 = (FrameLayout.LayoutParams) this.kj.getLayoutParams();
        if (r14 != null) goto L22;
        r14 = new FrameLayout.LayoutParams(r5, r7);
    L22:
        r14.width = r5;
        r14.height = r7;
        r14.topMargin = r3;
        r14.leftMargin = r1;
        r14.setMarginStart(r1);
        r14.setMarginEnd(r14.rightMargin);
        this.kj.setLayoutParams(r14);
        return;
    L14:
        if ((r13 instanceof com.bytedance.sdk.openadsdk.core.ugen.vG.icD) == false) goto L19;
        FrameLayout r15 = ((com.bytedance.sdk.openadsdk.core.ugen.vG.icD) r13).mnm();
        if (r15 == null) goto L24;
        FrameLayout.LayoutParams r8 = new FrameLayout.LayoutParams(-1, -1);
        r8.gravity = 17;
        r15.addView(this.kj, r8);
        return;
    L24:
        return;
    L9:
        if (this.Gp.vG() == 7) goto L12;
    }

    private void yiw() {
        setBackupListener(new AnonymousClass1(this));
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.kj
    public int Jd() {
        kj r0 = this.icD;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.Jd();
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.kj
    public void NB() {
        kj r0 = this.icD;
        if (r0 == null) goto L6;
        r0.NB();
        return;
    }

    public View getBackupContainerBackgroundView() {
        if (Ju() == true) goto L5;
        return null;
    L5:
        return this.vG.getBackupContainerBackgroundView();
    }

    public FrameLayout getVideoFrameLayout() {
        if (Ju() == false) goto L7;
        return this.vG.getVideoContainer();
    L7:
        return this.kj;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.kj
    public void icD() {
        kj r0 = this.icD;
        if (r0 == null) goto L6;
        r0.icD();
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.kj
    public void icD(int r2) {
        kj r0 = this.icD;
        if (r0 == null) goto L6;
        r0.icD(r2);
        return;
    }

    public void icD(final IP r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        ae.pvs(new AnonymousClass2(this, r2));
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.kj
    public void pvs() {
        kj r0 = this.icD;
        if (r0 == null) goto L6;
        r0.pvs();
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.kj
    public void pvs(int r2) {
        kj r0 = this.icD;
        if (r0 == null) goto L6;
        r0.pvs(r2);
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.kj
    public void pvs(int r2, String r3) {
        kj r0 = this.icD;
        if (r0 == null) goto L6;
        r0.pvs(r2, r3);
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.component.adexpress.icD.so
    public void pvs(View r2, int r3, com.bytedance.sdk.component.adexpress.vG r4) {
        if (r3 == (-1)) goto L9;
        if (r4 == null) goto L9;
        if (r3 != 3) goto L9;
        NB();
        return;
    L9:
        super.pvs(r2, r3, r4);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.component.adexpress.icD.bNS
    public void pvs(com.bytedance.sdk.component.adexpress.icD.Jd<? extends View> r3, IP r4) {
        this.Gp = r3;
        cR r0 = this.qh;
        if (r0 == null) goto L9;
        if (r0.OBt() == false) goto L9;
        super.pvs(r3, r4);
        return;
    L9:
        if ((r3 instanceof vA) == false) goto L13;
        vA r1 = (vA) r3;
        if (r1.mnm() == null) goto L13;
        r1.mnm().pvs(this);
    L13:
        if (r4 != null) goto L15;
    L17:
        super.pvs(r3, r4);
        return;
    L15:
        if (r4.vG() == false) goto L17;
        icD(r4);
        goto L17
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.kj
    public void pvs(boolean r2) {
        kj r0 = this.icD;
        if (r0 == null) goto L5;
        r0.pvs(r2);
    L5:
        setSoundMute(r2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView
    protected boolean pvs(IP r3) {
        cR r0 = this.qh;
        if ((r0 instanceof zM) == false) goto L13;
        if (((zM) r0).aSt() == false) goto L13;
        if (r3.vG() == false) goto L13;
        if (r3.icD() != 1) goto L13;
        return false;
    L13:
        return super.pvs(r3);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView
    protected void sUS() {
        this.IP = true;
        this.kj = new FrameLayout(this.so);
        if (com.bytedance.sdk.openadsdk.core.ugen.vG.pvs(this.qh) == true) goto L5;
        addView(this.kj, new FrameLayout.LayoutParams(-1, -1));
    L5:
        super.sUS();
        SSWebView r0 = getWebView();
        if (r0 == null) goto L8;
        r0.setBackgroundColor(0);
    L8:
        yiw();
    }

    public void setExpressVideoListenerProxy(kj r1) {
        this.icD = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.kj
    public long vG() {
        kj r0 = this.icD;
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.vG();
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView
    protected com.bytedance.sdk.openadsdk.mnm.pvs.NB.pvs vG(int r3) {
        com.bytedance.sdk.openadsdk.mnm.pvs.NB.pvs r4 = super.vG(r3);
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r0 = this.Jd;
        if (r0.Ayu == false) goto L7;
        com.bytedance.sdk.openadsdk.activity.sUS r1 = r0.elv;
        if (r1 == null) goto L7;
        r4.icD = r1.Mxy;
    L7:
        return r4;
    }
}
