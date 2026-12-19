package com.bytedance.sdk.openadsdk.apiImpl.feed;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.core.bNS;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.utils.jlb;

/* JADX INFO: loaded from: classes2.dex */
public class icD extends so implements com.bykv.vk.openvk.component.video.api.Jd.vG.Jd, com.bykv.vk.openvk.component.video.api.Jd.vG.InterfaceC0180vG, com.bytedance.sdk.openadsdk.multipro.icD.pvs.InterfaceC0256pvs {
    private long Ju;
    private final com.bytedance.sdk.openadsdk.multipro.icD.pvs Mxy;
    private boolean Wyp;
    private AdSlot kj;
    private boolean qh;
    private vG so;

    public icD(@NonNull Context r2, @NonNull cR r3, int r4, AdSlot r5) {
        super(r2, r3, r4, true);
        this.qh = true;
        this.NB = r4;
        this.kj = r5;
        this.Mxy = new com.bytedance.sdk.openadsdk.multipro.icD.pvs();
        pvs(this.sUS);
        pvs("embeded_ad");
        this.Jd.pvs(this);
    }

    public icD(@NonNull Context r2, @NonNull cR r3, int r4, AdSlot r5, pvs r6, bNS r7) {
        super(r2, r3, r4, false);
        this.qh = true;
        this.Jd = r6;
        this.pvs = r7;
        this.NB = r4;
        this.kj = r5;
        this.Mxy = new com.bytedance.sdk.openadsdk.multipro.icD.pvs();
        pvs(this.sUS);
        pvs("embeded_ad");
        r6.pvs(this);
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.multipro.icD.pvs pvs(icD r0) {
        return r0.Mxy;
    }

    private void pvs(int r5) {
        int r6 = mnm.Jd().icD(r5);
        int r0 = com.bytedance.sdk.component.utils.mnm.vG(mnm.pvs());
        if (3 != r6) goto L6;
        this.Wyp = false;
        this.qh = false;
    L29:
        pvs r7 = this.Jd;
        if (r7 == null) goto L33;
        r7.pvs(this.Wyp);
        return;
    L33:
        return;
    L6:
        if (1 != r6) goto L11;
        if (jlb.Jd(r0) == false) goto L11;
    L9:
        this.Wyp = false;
    L28:
        this.qh = true;
    L11:
        if (2 != r6) goto L20;
        if (jlb.NB(r0) == true) goto L9;
        if (jlb.Jd(r0) == true) goto L9;
        if (jlb.sUS(r0) == false) goto L29;
    L20:
        if (4 != r6) goto L23;
        this.Wyp = true;
        goto L29
    L23:
        if (5 != r6) goto L29;
        if (jlb.Jd(r0) == true) goto L28;
        if (jlb.sUS(r0) == false) goto L29;
        goto L28
    }

    public View NB() {
        cR r0 = this.icD;
        if (r0 != null) goto L5;
    L40:
        return null;
    L5:
        if (this.vG == null) goto L40;
        if (cR.NB(r0) == true) goto L41;
    L31:
        NativeVideoTsView r1 = null;
    L33:
        if (cR.NB(this.icD) == false) goto L39;
        if (r1 == null) goto L39;
        if (r1.pvs(0, true, false) == false) goto L39;
        return r1;
    L39:
        ApmHelper.reportCustomError(this.icD.Ye() + "," + r1, "getAdView null", new RuntimeException());
        goto L40
    L41:
        r1 = new NativeVideoTsView(this.vG, this.icD, this.pvs.pvs());     // Catch: Exception -> L29
        cR r3 = this.icD;     // Catch: Exception -> L29
        if (r3 != null) goto L12;
    L16:
        this.pvs.pvs(r1.getNativeVideoController());     // Catch: Exception -> L29
        pvs r4 = this.Jd;     // Catch: Exception -> L29
        if (r4 == null) goto L19;
        r4.pvs(r1);     // Catch: Exception -> L29
    L19:
        r1.setVideoAdClickListenerTTNativeAd(this);     // Catch: Exception -> L29
        r1.setAdCreativeClickListener(new AnonymousClass1(this));     // Catch: Exception -> L29
        r1.setControllerStatusCallBack(new AnonymousClass2(this));     // Catch: Exception -> L29
        r1.setVideoAdLoadListener(this);     // Catch: Exception -> L29
        r1.setVideoAdInteractionListener(this);     // Catch: Exception -> L29
        if (5 == this.NB) goto L22;
        boolean r5 = this.qh;     // Catch: Exception -> L29
    L25:
        r1.setIsAutoPlay(r5);     // Catch: Exception -> L29
        r1.setIsQuiet(mnm.Jd().vG(String.valueOf(this.sUS)));     // Catch: Exception -> L29
        goto L33
    L22:
        if (this.Wyp == false) goto L24;
        r5 = this.kj.isAutoPlay();     // Catch: Exception -> L29
        goto L25
    L24:
        r5 = this.qh;     // Catch: Exception -> L29
        goto L25
    L12:
        if (r3.SJ() == false) goto L16;
        com.bytedance.sdk.openadsdk.core.yiw.sUS r6 = r1.pvs(null);     // Catch: Exception -> L29
        pvs r7 = this.Jd;     // Catch: Exception -> L29
        if (r7 == null) goto L16;
        r7.pvs(r6);     // Catch: Exception -> L29
    L29:
        e = move-exception;
        ApmHelper.reportCustomError("", "getAdView null", e);
        goto L31
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG.InterfaceC0180vG
    public void e_() {
        vG r0 = this.so;
        if (r0 == null) goto L6;
        r0.pvs(this);
        return;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG.InterfaceC0180vG
    public void h_() {
        vG r0 = this.so;
        if (r0 == null) goto L6;
        r0.icD(this);
        return;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG.InterfaceC0180vG
    public void i_() {
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG.InterfaceC0180vG
    public void j_() {
        vG r0 = this.so;
        if (r0 == null) goto L6;
        r0.vG(this);
        return;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG.Jd
    public void pvs(int r2, int r3) {
        vG r0 = this.so;
        if (r0 == null) goto L6;
        r0.pvs(r2, r3);
        return;
    }

    @Override // com.bykv.vk.openvk.component.video.api.Jd.vG.InterfaceC0180vG
    public void pvs(long r1, long r3) {
        this.Ju = r1;
    }

    public void pvs(vG r1) {
        this.so = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.apiImpl.feed.so
    protected void pvs(String r1) {
        super.pvs(r1);
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.icD.pvs.InterfaceC0256pvs
    public com.bytedance.sdk.openadsdk.multipro.icD.pvs sUS() {
        return this.Mxy;
    }

    @Override // com.bytedance.sdk.openadsdk.apiImpl.feed.so, com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void showPrivacyActivity() {
        pvs r0 = this.Jd;
        if (r0 == null) goto L6;
        r0.kj();
        return;
    }
}
