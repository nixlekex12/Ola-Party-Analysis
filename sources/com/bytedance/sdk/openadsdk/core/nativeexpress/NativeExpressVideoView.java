package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.ae;
import com.bytedance.sdk.openadsdk.utils.jlb;

/* JADX INFO: loaded from: classes2.dex */
public class NativeExpressVideoView extends NativeExpressView implements com.bykv.vk.openvk.component.video.api.Jd.vG.Jd, com.bykv.vk.openvk.component.video.api.Jd.vG.InterfaceC0180vG {
    int Jd;
    boolean NB;
    private com.bytedance.sdk.openadsdk.apiImpl.feed.vG Pj;
    private ExpressVideoView ae;
    private long dx;
    private com.bytedance.sdk.openadsdk.multipro.icD.pvs gA;
    boolean icD;
    private long jlb;
    int pvs;
    boolean sUS;
    boolean vG;
    int yiw;

    public NativeExpressVideoView(@NonNull Context r8, cR r9, AdSlot r10, String r11) {
        super(r8, r9, r10, r11, false, true);
        this.pvs = 1;
        this.vG = true;
        this.NB = true;
        this.sUS = true;
        this.yiw = -1;
        yiw();
    }

    static /* synthetic */ ExpressVideoView icD(NativeExpressVideoView r0) {
        return r0.ae;
    }

    private void icD(long r6, long r8) {
        int r1 = (int) Math.abs(((long) this.cR) - r6);
        int r0 = this.cR;
        if (r0 >= 0) goto L5;
        return;
    L5:
        if (r1 <= 500) goto L7;
        return;
    L7:
        if (r0 > r8) goto L22;
        if (r1 < 500) goto L11;
        return;
    L11:
        if (this.uc.contains(this.zM) == false) goto L13;
        return;
    L13:
        if (this.cR <= r6) goto L15;
        postDelayed(new AnonymousClass3(this), r1);
    L16:
        this.uc.add(this.zM);
        return;
    L15:
        this.ae.setCanInterruptVideoPlay(true);
        this.ae.performClick();
        icD(this.cR, this.zM);
        goto L16
    }

    private void icD(final com.bytedance.sdk.component.adexpress.icD.IP r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        ae.pvs(new AnonymousClass2(this, r2));
    }

    private void mnm() {
        this.gA = new com.bytedance.sdk.openadsdk.multipro.icD.pvs();     // Catch: Exception -> L20
        ExpressVideoView r0 = new ExpressVideoView(this.so, this.qh, this.Mxy, this.dyT);     // Catch: Exception -> L20
        this.ae = r0;     // Catch: Exception -> L20
        r0.setShouldCheckNetChange(false);     // Catch: Exception -> L20
        this.ae.setControllerStatusCallBack(new AnonymousClass1(this));     // Catch: Exception -> L20
        this.ae.setVideoAdLoadListener(this);     // Catch: Exception -> L20
        this.ae.setVideoAdInteractionListener(this);     // Catch: Exception -> L20
        if ("embeded_ad".equals(this.Mxy) == false) goto L11;
        ExpressVideoView r1 = this.ae;     // Catch: Exception -> L20
        if (this.icD == false) goto L8;
        boolean r3 = this.Wyp.isAutoPlay();     // Catch: Exception -> L20
    L9:
        r1.setIsAutoPlay(r3);     // Catch: Exception -> L20
    L15:
        if ("open_ad".equals(this.Mxy) == false) goto L17;
        this.ae.setIsQuiet(true);     // Catch: Exception -> L20
    L18:
        this.ae.Jd();     // Catch: Exception -> L20
        return;
    L17:
        boolean r2 = com.bytedance.sdk.openadsdk.core.mnm.Jd().vG(String.valueOf(this.Jd));     // Catch: Exception -> L20
        this.OT = r2;     // Catch: Exception -> L20
        this.ae.setIsQuiet(r2);     // Catch: Exception -> L20
    L8:
        r3 = this.vG;     // Catch: Exception -> L20
        goto L9
    L11:
        if ("open_ad".equals(this.Mxy) == false) goto L13;
        this.ae.setIsAutoPlay(true);     // Catch: Exception -> L20
        goto L15
    L13:
        r1 = this.ae;     // Catch: Exception -> L20
    L20:
        this.ae = null;
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.multipro.icD.pvs pvs(NativeExpressVideoView r0) {
        return r0.gA;
    }

    static /* synthetic */ void pvs(NativeExpressVideoView r0, com.bytedance.sdk.component.adexpress.icD.IP r1) {
        r0.vG(r1);
    }

    private void setShowAdInteractionView(boolean r2) {
        ExpressVideoView r0 = this.ae;
        if (r0 == null) goto L6;
        r0.setShowAdInteractionView(r2);
        return;
    }

    private void vG(@NonNull com.bytedance.sdk.component.adexpress.icD.IP r13) {
        double r0 = r13.sUS();
        double r2 = r13.yiw();
        double r4 = r13.so();
        double r6 = r13.Mxy();
        if (r4 == 0.0d) goto L7;
        if (r6 == 0.0d) goto L7;
    L9:
        int r1 = Pj.icD(this.so, (float) r0);
        int r3 = Pj.icD(this.so, (float) r2);
        int r5 = Pj.icD(this.so, (float) r4);
        int r7 = Pj.icD(this.so, (float) r6);
        float r8 = Math.min(Math.min(Pj.icD(this.so, r13.kj()), Pj.icD(this.so, r13.Ju())), Math.min(Pj.icD(this.so, r13.IP()), Pj.icD(this.so, r13.bNS())));
        FrameLayout.LayoutParams r9 = (FrameLayout.LayoutParams) this.kj.getLayoutParams();
        if (r9 != null) goto L12;
        r9 = new FrameLayout.LayoutParams(r5, r7);
    L12:
        r9.width = r5;
        r9.height = r7;
        r9.topMargin = r3;
        r9.leftMargin = r1;
        r9.setMarginStart(r1);
        r9.setMarginEnd(r9.rightMargin);
        this.kj.setLayoutParams(r9);
        this.kj.removeAllViews();
        if (this.ae != null) goto L15;
        return;
    L15:
        if (this.yiw != 7) goto L22;
        if ((r13 instanceof com.bytedance.sdk.openadsdk.core.ugen.vG.icD) == false) goto L22;
        FrameLayout r14 = ((com.bytedance.sdk.openadsdk.core.ugen.vG.icD) r13).mnm();
        if (r14 == null) goto L27;
        r14.removeAllViews();
        r14.addView(this.ae, new FrameLayout.LayoutParams(-1, -1));
    L27:
        Pj.icD(this.kj, r8);
        this.ae.pvs(0, true, false);
        Jd(this.Jd);
        if (com.bytedance.sdk.component.utils.mnm.Jd(this.so) == true) goto L35;
        if (this.vG == true) goto L35;
        if (this.NB == false) goto L35;
        this.ae.NB();
    L35:
        if (TextUtils.equals("embeded_ad", this.Mxy) == true) goto L39;
        setShowAdInteractionView(false);
        return;
    L39:
        return;
    L22:
        if (r13.pvs() != null) goto L24;
        this.kj.addView(this.ae);
        goto L27
    L24:
        if (this.sUS == false) goto L27;
        r13.pvs().setTag(com.bytedance.sdk.component.adexpress.dynamic.pvs.sUS, 1);
        ((FrameLayout) r13.pvs()).removeAllViews();
        ((FrameLayout) r13.pvs()).addView(this.ae, new FrameLayout.LayoutParams(-1, -1));
        this.sUS = false;
    L7:
        if (this.yiw == 7) goto L9;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.kj
    public int Jd() {
        if (this.pvs != 3) goto L7;
        ExpressVideoView r0 = this.ae;
        if (r0 == null) goto L7;
        r0.Jd();
    L7:
        ExpressVideoView r1 = this.ae;
        if (r1 == null) goto L14;
        if (r1.getNativeVideoController().mnm() == false) goto L14;
        return 1;
    L14:
        return this.pvs;
    }

    void Jd(int r6) {
        int r7 = com.bytedance.sdk.openadsdk.core.mnm.Jd().icD(r6);
        if (3 != r7) goto L6;
        this.icD = false;
        this.vG = false;
    L28:
        if (this.vG == true) goto L31;
        this.pvs = 3;
        return;
    L31:
        return;
    L6:
        if (4 != r7) goto L8;
        this.icD = true;
        goto L28
    L8:
        int r2 = com.bytedance.sdk.component.utils.mnm.vG(com.bytedance.sdk.openadsdk.core.mnm.pvs());
        if (1 != r7) goto L12;
        this.icD = false;
        this.vG = jlb.Jd(r2);
        goto L28
    L12:
        if (2 != r7) goto L21;
        if (jlb.NB(r2) == false) goto L16;
    L19:
        this.icD = false;
        this.vG = true;
        goto L28
    L16:
        if (jlb.Jd(r2) == true) goto L19;
        if (jlb.sUS(r2) == false) goto L28;
    L21:
        if (5 != r7) goto L28;
        if (jlb.Jd(r2) == true) goto L19;
        if (jlb.sUS(r2) == false) goto L28;
        goto L19
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.kj
    public void NB() {
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG.InterfaceC0180vG
    public void e_() {
        this.NB = false;
        this.pvs = 2;
        com.bytedance.sdk.openadsdk.apiImpl.feed.vG r0 = this.Pj;
        if (r0 == null) goto L6;
        r0.pvs(null);
        return;
    }

    protected ExpressVideoView getExpressVideoView() {
        return this.ae;
    }

    public com.bytedance.sdk.openadsdk.apiImpl.feed.vG getVideoAdListener() {
        return this.Pj;
    }

    @Nullable
    public com.bykv.vk.openvk.component.video.api.Jd.vG getVideoController() {
        ExpressVideoView r0 = this.ae;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.getNativeVideoController();
    }

    public com.bytedance.sdk.openadsdk.multipro.icD.pvs getVideoModel() {
        return this.gA;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG.InterfaceC0180vG
    public void h_() {
        this.NB = false;
        this.Ju = true;
        this.pvs = 3;
        com.bytedance.sdk.openadsdk.apiImpl.feed.vG r0 = this.Pj;
        if (r0 == null) goto L6;
        r0.icD(null);
        return;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG.InterfaceC0180vG
    public void i_() {
        this.NB = false;
        this.Ju = false;
        this.pvs = 2;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.kj
    public void icD() {
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG.InterfaceC0180vG
    public void j_() {
        this.NB = false;
        this.pvs = 5;
        com.bytedance.sdk.component.adexpress.icD.icD r0 = this.CvL;
        if (r0 != null) goto L5;
    L7:
        com.bytedance.sdk.openadsdk.apiImpl.feed.vG r1 = this.Pj;
        if (r1 == null) goto L10;
        r1.vG(null);
    L10:
        com.bytedance.sdk.component.adexpress.icD.Jd<? extends View> r2 = this.Gp;
        if ((r2 instanceof com.bytedance.sdk.openadsdk.core.ugen.vG.vG) == false) goto L14;
        ((com.bytedance.sdk.openadsdk.core.ugen.vG.vG) r2).d_();
        return;
    L14:
        return;
    L5:
        if (r0.icD() == null) goto L7;
        this.CvL.icD().d_();
        goto L7
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.kj
    public void pvs() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.kj
    public void pvs(int r7) {
        ExpressVideoView r0 = this.ae;
        if (r0 != null) goto L7;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.NativeExpressVideoView", "onChangeVideoState,ExpressVideoView is null !!!!!!!!!!!!");
        return;
    L7:
        if (r7 != 1) goto L9;
        r0.pvs(0, true, false);
        return;
    L9:
        if (r7 != 2) goto L11;
    L21:
        r0.setCanInterruptVideoPlay(true);
        this.ae.performClick();
        return;
    L11:
        if (r7 == 3) goto L21;
        if (r7 != 4) goto L15;
        r0.getNativeVideoController().Jd();
        return;
    L15:
        if (r7 != 5) goto L25;
        r0.pvs(0, true, false);
        return;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG.Jd
    public void pvs(int r3, int r4) {
        this.jlb = this.dx;
        this.pvs = 4;
        com.bytedance.sdk.openadsdk.apiImpl.feed.vG r0 = this.Pj;
        if (r0 == null) goto L6;
        r0.pvs(r3, r4);
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.kj
    public void pvs(int r1, String r2) {
        this.cR = r1;
        this.zM = r2;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG.InterfaceC0180vG
    public void pvs(long r4, long r6) {
        this.NB = false;
        int r0 = this.pvs;
        if (r0 != 5) goto L5;
    L9:
        this.jlb = r4;
        this.dx = r6;
        com.bytedance.sdk.component.adexpress.icD.icD r1 = this.CvL;
        if (r1 != null) goto L12;
    L14:
        com.bytedance.sdk.component.adexpress.icD.Jd<? extends View> r2 = this.Gp;
        if ((r2 instanceof com.bytedance.sdk.openadsdk.core.ugen.vG.vG) == false) goto L17;
        ((com.bytedance.sdk.openadsdk.core.ugen.vG.vG) r2).setTimeUpdate(((int) (r6 - r4)) / 1000);
    L17:
        icD(r4, r6);
        return;
    L12:
        if (r1.icD() == null) goto L14;
        this.CvL.icD().setTimeUpdate(((int) (r6 - r4)) / 1000);
        goto L14
    L5:
        if (r0 == 3) goto L9;
        if (r4 <= this.jlb) goto L9;
        this.pvs = 2;
        goto L9
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.component.adexpress.icD.so
    public void pvs(View r2, int r3, com.bytedance.sdk.component.adexpress.vG r4) {
        if (r3 == (-1)) goto L22;
        if (r4 != null) goto L7;
        return;
    L7:
        if (r3 == 11) goto L17;
        super.pvs(r2, r3, r4);
        return;
    L17:
        ExpressVideoView r5 = this.ae;     // Catch: Exception -> L16
        if (r5 == null) goto L19;
        r5.setCanInterruptVideoPlay(true);     // Catch: Exception -> L16
        this.ae.performClick();     // Catch: Exception -> L16
        if (this.Ju == false) goto L20;
        this.ae.findViewById(com.bytedance.sdk.openadsdk.utils.kj.BiC).setVisibility(0);     // Catch: Exception -> L16
        return;
    L20:
        return;
    L19:
        return;
    L21:
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.component.adexpress.icD.bNS
    public void pvs(com.bytedance.sdk.component.adexpress.icD.Jd<? extends View> r3, com.bytedance.sdk.component.adexpress.icD.IP r4) {
        this.Gp = r3;
        this.yiw = r3.vG();
        com.bytedance.sdk.component.adexpress.icD.Jd<? extends View> r0 = this.Gp;
        if ((r0 instanceof vA) == true) goto L5;
    L7:
        if (r4 != null) goto L9;
    L11:
        super.pvs(r3, r4);
        return;
    L9:
        if (r4.vG() == false) goto L11;
        icD(r4);
        goto L11
    L5:
        if (((vA) r0).mnm() == null) goto L7;
        ((vA) this.Gp).mnm().pvs(this);
        goto L7
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.kj
    public void pvs(boolean r2) {
        ExpressVideoView r0 = this.ae;
        if (r0 == null) goto L6;
        r0.setIsQuiet(r2);
        setSoundMute(r2);
        return;
    }

    public void setVideoAdListener(com.bytedance.sdk.openadsdk.apiImpl.feed.vG r1) {
        this.Pj = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView, com.bytedance.sdk.openadsdk.core.nativeexpress.kj
    public long vG() {
        return this.jlb;
    }

    protected void yiw() {
        this.kj = new FrameLayout(this.so);
        cR r0 = this.qh;
        if (r0 == null) goto L5;
        int r1 = r0.yTz();
    L6:
        this.Jd = r1;
        Jd(r1);
        mnm();
        addView(this.kj, new FrameLayout.LayoutParams(-1, -1));
        if (getWebView() == null) goto L10;
        getWebView().setBackgroundColor(0);
        return;
    L10:
        return;
    L5:
        r1 = 0;
        goto L6
    }
}
