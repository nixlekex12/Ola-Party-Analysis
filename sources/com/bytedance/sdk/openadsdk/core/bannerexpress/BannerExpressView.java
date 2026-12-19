package com.bytedance.sdk.openadsdk.core.bannerexpress;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.Ju;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.core.so;
import com.bytedance.sdk.openadsdk.utils.Pj;

/* JADX INFO: loaded from: classes2.dex */
public class BannerExpressView extends PAGFrameLayout {
    protected cR Jd;
    protected String Mxy;
    protected AdSlot NB;
    protected NativeExpressView icD;
    protected final Context pvs;
    protected PAGBannerAdWrapperListener sUS;
    protected boolean so;
    protected NativeExpressView vG;
    protected int yiw;

    public BannerExpressView(@NonNull Context r2, cR r3, AdSlot r4) {
        super(r2);
        this.Mxy = "banner_ad";
        this.pvs = r2;
        this.Jd = r3;
        this.NB = r4;
        pvs();
        AdSlot r5 = this.NB;
        if (r5 == null) goto L6;
        pvs(r5.getExpressViewAcceptedWidth(), this.NB.getExpressViewAcceptedHeight());
        return;
    }

    private ObjectAnimator icD(NativeExpressView r4) {
        ObjectAnimator r5 = ObjectAnimator.ofFloat(r4, "translationX", new float[]{getWidth(), 0.0f});
        r5.addListener(new AnonymousClass4(this));
        return r5;
    }

    private ObjectAnimator pvs(NativeExpressView r5) {
        return ObjectAnimator.ofFloat(r5, "translationX", new float[]{0.0f, -getWidth()});
    }

    static /* synthetic */ void pvs(BannerExpressView r0) {
        r0.yiw();
    }

    private void yiw() {
        NativeExpressView r0 = this.icD;
        this.icD = this.vG;
        this.vG = r0;
        if (r0 == null) goto L6;
        removeView(r0);
        this.vG.qh();
        this.vG = null;
        return;
    }

    public void Jd() {
        NativeExpressView r0 = this.vG;
        if (r0 == null) goto L6;
        r0.Mxy();
        return;
    }

    protected void NB() {
    L8:
        th = move-exception;
        Ju.pvs("BannerExpressView", th.getMessage());
        return;
    L3:
        if (this.so == false) goto L5;
        return;
    L5:
        if (this.vG == null) goto L14;
        AnimatorSet r0 = new AnimatorSet();     // Catch: Throwable -> L8
        r0.play(pvs(this.icD)).with(icD(this.vG));     // Catch: Throwable -> L8
        r0.setDuration(this.yiw).start();     // Catch: Throwable -> L8
        Pj.pvs(this.vG, 0);     // Catch: Throwable -> L8
        this.so = true;     // Catch: Throwable -> L8
        return;
    }

    public NativeExpressView getCurView() {
        return this.icD;
    }

    public NativeExpressView getNextView() {
        return this.vG;
    }

    public void icD() {
        NativeExpressView r0 = this.icD;
        if (r0 == null) goto L6;
        r0.Mxy();
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.icD != null) goto L5;
        pvs();
    L5:
        com.bytedance.sdk.openadsdk.utils.vG.pvs(this, this.Jd);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    protected void pvs() {
        NativeExpressView r0 = new NativeExpressView(this.pvs, this.Jd, this.NB, this.Mxy);
        this.icD = r0;
        addView(r0, new ViewGroup.LayoutParams(-1, -1));
        PAGBannerAdWrapperListener r1 = this.sUS;
        if (r1 == null) goto L6;
        setExpressInteractionListener(r1);
        return;
    }

    protected void pvs(float r2, float r3) {
        int r4 = Pj.icD(this.pvs, r2);
        int r5 = Pj.icD(this.pvs, r3);
        ViewGroup.LayoutParams r0 = getLayoutParams();
        if (r0 != null) goto L5;
        r0 = new ViewGroup.LayoutParams(r4, r5);
    L5:
        r0.width = r4;
        r0.height = r5;
        setLayoutParams(r0);
    }

    public void pvs(cR r4, AdSlot r5) {
        NativeExpressView r0 = new NativeExpressView(this.pvs, r4, r5, this.Mxy);
        this.vG = r0;
        r0.setExpressInteractionListener(new AnonymousClass1(this));
        Pj.pvs(this.vG, 8);
        addView(this.vG, new ViewGroup.LayoutParams(-1, -1));
    }

    public boolean sUS() {
        if (this.vG == null) goto L6;
        return true;
    L6:
        return false;
    }

    public void setDuration(int r1) {
        this.yiw = r1;
    }

    public void setExpressInteractionListener(PAGBannerAdWrapperListener r2) {
        this.sUS = r2;
        NativeExpressView r3 = this.icD;
        if (r3 == null) goto L6;
        r3.setJsbLandingPageOpenListener(new AnonymousClass2(this));
        this.icD.setExpressInteractionListener(new AnonymousClass3(this));
        return;
    }

    public void vG() {
        if (this.icD == null) goto L6;
        so.icD().Jd(this.icD.getClosedListenerKey());
        removeView(this.icD);
        this.icD.qh();
        this.icD = null;
    L6:
        if (this.vG == null) goto L8;
        so.icD().Jd(this.vG.getClosedListenerKey());
        removeView(this.vG);
        this.vG.qh();
        this.vG = null;
    L8:
        so.icD().rCZ();
    }
}
