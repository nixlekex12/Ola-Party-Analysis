package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.model.bNS;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.model.vA;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.Pj;

/* JADX INFO: loaded from: classes2.dex */
public class LandingPageLoadingLayout extends PAGFrameLayout {
    private long Jd;
    private Runnable NB;
    View icD;
    protected yiw pvs;
    private Runnable sUS;
    private int vG;

    public LandingPageLoadingLayout(@NonNull Context r3) {
        super(r3);
        this.Jd = 10;
        vG();
    }

    private void icD(int r2) {
        yiw r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.pvs(r2);
    L6:
        if (r2 != 100) goto L9;
        icD();
        return;
    }

    static /* synthetic */ int pvs(LandingPageLoadingLayout r0) {
        return r0.vG;
    }

    static /* synthetic */ void pvs(LandingPageLoadingLayout r0, int r1) {
        r0.icD(r1);
    }

    private void vG() {
        setBackgroundColor(-1);
        this.icD = new PAGLogoView(getContext());
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-2, Pj.icD(getContext(), 14.0f));
        this.icD.setVisibility(8);
        this.icD.setId(520093739);
        r0.gravity = 8388691;
        r0.leftMargin = Pj.icD(getContext(), 16.0f);
        r0.bottomMargin = Pj.icD(getContext(), 16.0f);
        addView(this.icD, r0);
        setVisibility(8);
    }

    public void icD() {
        this.vG = 0;
        yiw r0 = this.pvs;
        if (r0 == null) goto L5;
        removeView(r0.NB);
        this.pvs.Jd();
    L5:
        setVisibility(8);
        this.pvs = null;
        Runnable r1 = this.NB;
        if (r1 == null) goto L8;
        removeCallbacks(r1);
    L8:
        Runnable r2 = this.sUS;
        if (r2 == null) goto L11;
        removeCallbacks(r2);
    L11:
        this.sUS = null;
        this.NB = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable r0 = this.NB;
        if (r0 == null) goto L6;
        removeCallbacks(r0);
        this.NB = null;
        return;
    }

    public void pvs() {
        post(new AnonymousClass2(this));
        if (this.NB != null) goto L5;
        this.NB = new AnonymousClass3(this);
    L5:
        postDelayed(this.NB, this.Jd * 1000);
    }

    public void pvs(int r3) {
        if (r3 != 100) goto L5;
    L7:
        this.vG = r3;
        if (com.bykv.vk.openvk.component.video.pvs.vG.pvs.icD() == false) goto L12;
        icD(this.vG);
        return;
    L12:
        if (this.sUS != null) goto L14;
        this.sUS = new AnonymousClass4(this);
    L14:
        post(this.sUS);
        return;
    L5:
        if ((r3 - this.vG) >= 7) goto L7;
    }

    public void pvs(cR r2, String r3) {
        pvs(r2, r3, false);
    }

    public void pvs(final cR r13, final String r14, boolean r15) {
        bNS r1 = null;
        if (r13 == null) goto L13;
        vA r2 = r13.Mxy();
        if (r2 == null) goto L7;
        this.Jd = r2.pvs();
    L7:
        String r3 = r13.BiC();
        String[] r4 = r13.Irm();
        int r5 = r13.VVr();
        if (r13.ea() != null) goto L10;
    L12:
        bNS r10 = r1;
        vA r11 = r2;
        String r8 = r3;
        String[] r9 = r4;
    L15:
        if (r5 != 1) goto L17;
        yiw r6 = new sUS(getContext(), r8, r9, r10, r11);
    L18:
        this.pvs = r6;
        View r7 = this.pvs.NB();
        if ((r7.getParent() instanceof ViewGroup) == false) goto L21;
        ((ViewGroup) r7.getParent()).removeView(r7);
    L21:
        addView(r7);
        View r12 = this.icD;
        if (r12 == null) goto L27;
        if (r15 == false) goto L25;
        r12.setVisibility(0);
    L25:
        this.icD.setOnClickListener(new AnonymousClass1(this, r13, r14));
        return;
    L27:
        return;
    L17:
        r6 = new NB(getContext(), r8, r9, r10, r11);
        goto L18
    L10:
        if (TextUtils.isEmpty(r13.ea().pvs()) == true) goto L12;
        r1 = r13.ea();
        goto L12
    L13:
        r8 = null;
        r9 = null;
        r10 = null;
        r11 = null;
        r5 = 0;
        goto L15
    }
}
