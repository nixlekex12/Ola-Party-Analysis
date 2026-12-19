package com.bytedance.sdk.openadsdk.component.reward.view;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.model.IP;
import com.bytedance.sdk.openadsdk.core.model.bNS;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.layout.TTInteractionStyle001001Layout;
import com.bytedance.sdk.openadsdk.layout.TTInteractionStyle002003HLayout;
import com.bytedance.sdk.openadsdk.layout.TTInteractionStyle002003Layout;
import com.bytedance.sdk.openadsdk.layout.TTInteractionStyle003002HLayout;
import com.bytedance.sdk.openadsdk.layout.TTInteractionStyle003002Layout;
import com.bytedance.sdk.openadsdk.layout.TTInteractionStyle009016HLayout;
import com.bytedance.sdk.openadsdk.layout.TTInteractionStyle009016VLayout;
import com.bytedance.sdk.openadsdk.layout.TTInteractionStyle016009HLayout;
import com.bytedance.sdk.openadsdk.layout.TTInteractionStyle016009VLayout;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.jlb;
import com.bytedance.sdk.openadsdk.utils.kj;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class FullInteractionStyleView extends BackupView {
    private int IP;
    private boolean Ju;
    private int bNS;
    private View cR;
    private int mnm;
    private float pvs;
    private com.bytedance.sdk.openadsdk.core.icD.NB uc;
    private View vA;
    private FrameLayout zM;

    public FullInteractionStyleView(@NonNull Context r1, String r2) {
        super(r1, r2);
        this.mnm = 1;
        this.icD = r1;
    }

    static /* synthetic */ Context Jd(FullInteractionStyleView r0) {
        return r0.icD;
    }

    private void Jd() {
        this.zM = (FrameLayout) this.vA.findViewById(kj.Tdd);
        ImageView r0 = (ImageView) this.vA.findViewById(kj.Mnp);
        TTRoundRectImageView r1 = (TTRoundRectImageView) this.vA.findViewById(kj.EFw);
        TextView r8 = (TextView) this.vA.findViewById(kj.SJ);
        TextView r9 = (TextView) this.vA.findViewById(kj.sR);
        View r10 = this.vA.findViewById(520093739);
        if (TextUtils.isEmpty(this.vG.Cwg()) == true) goto L5;
        r9.setText(this.vG.Cwg());
    L5:
        pvs(this.zM, r0);
        if (this.vG.ea() != null) goto L8;
    L10:
        r8.setText(getTitle());
        vG(this.zM);
        vG(r0);
        vG(r1);
        vG(r8);
        vG(r9);
        r10.setOnClickListener(new AnonymousClass1(this));
        return;
    L8:
        if (TextUtils.isEmpty(this.vG.ea().pvs()) == true) goto L10;
        com.bytedance.sdk.openadsdk.qh.vG.pvs().pvs(this.vG.ea().pvs(), this.vG.ea().icD(), this.vG.ea().vG(), r1, this.vG);
        goto L10
    }

    private void Ju() {
        TTInteractionStyle016009VLayout r0 = new TTInteractionStyle016009VLayout(this.icD);
        this.vA = r0;
        icD(r0);
        Jd();
        sUS();
    }

    private void Mxy() {
        TTInteractionStyle009016HLayout r0 = new TTInteractionStyle009016HLayout(this.icD);
        this.vA = r0;
        icD(r0);
        Jd();
        sUS();
    }

    static /* synthetic */ cR NB(FullInteractionStyleView r0) {
        return r0.vG;
    }

    private void NB() {
        TTInteractionStyle002003Layout r0 = new TTInteractionStyle002003Layout(this.icD);
        this.vA = r0;
        icD(r0);
        Jd();
        sUS();
    }

    private void Wyp() {
        TTInteractionStyle016009HLayout r0 = new TTInteractionStyle016009HLayout(this.icD);
        this.vA = r0;
        icD(r0);
        Jd();
    }

    private float getHeightDp() {
        return Pj.vG(this.icD, Pj.Mxy(this.icD));
    }

    private float getWidthDp() {
        return Pj.vG(this.icD, Pj.Wyp(this.icD));
    }

    static /* synthetic */ cR icD(FullInteractionStyleView r0) {
        return r0.vG;
    }

    private void icD() {
        this.yiw = Pj.icD(this.icD, this.IP);
        this.so = Pj.icD(this.icD, this.bNS);
        int r0 = (int) (this.pvs * 1000.0f);
        if (this.mnm != 1) goto L20;
        if (r0 == 666) goto L17;
        if (r0 == 1000) goto L15;
        if (r0 != 1500) goto L8;
        qh();
        return;
    L8:
        if (r0 == 1777) goto L11;
        pvs(0.562f);
        kj();
        return;
    L11:
        Ju();
        return;
    L15:
        vG();
        return;
    L17:
        NB();
        return;
    L20:
        if (r0 == 562) goto L32;
        if (r0 == 666) goto L30;
        if (r0 == 1000) goto L28;
        if (r0 == 1500) goto L26;
        pvs(1.777f);
        Wyp();
        return;
    L26:
        so();
        return;
    L28:
        vG();
        return;
    L30:
        yiw();
        return;
    L32:
        Mxy();
    }

    private void icD(View r3) {
        if (r3.getParent() != null) goto L6;
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-1, -1);
        r3.setLayoutParams(r0);
        r0.gravity = 17;
        addView(r3);
        return;
    }

    private void kj() {
        TTInteractionStyle009016VLayout r0 = new TTInteractionStyle009016VLayout(this.icD);
        this.vA = r0;
        icD(r0);
        Jd();
    }

    static /* synthetic */ Context pvs(FullInteractionStyleView r0) {
        return r0.icD;
    }

    private com.com.bytedance.overseas.sdk.pvs.vG pvs(cR r4, Context r5) {
        if (r4 != null) goto L6;
        return null;
    L6:
        if (r4.jhZ() == 4) goto L8;
        return null;
    L8:
        return new com.com.bytedance.overseas.sdk.pvs.icD(r5, r4, this.sUS);
    }

    private void pvs(float r11) {
        float r0 = getHeightDp();
        float r1 = getWidthDp();
        if (this.mnm != 2) goto L5;
        float r2 = Math.max(r0, r1);
        float r3 = Math.min(r0, r1);
    L7:
        if (this.mnm != 2) goto L9;
    L11:
        int r7 = 20;
        int r9 = 0;
        if (this.mnm == 2) goto L19;
        if (r11 != 0.0f) goto L16;
    L23:
        int r12 = 0;
        int r4 = 0;
        r7 = 0;
    L24:
        int r5 = Pj.icD(this.icD, r7);
        int r13 = Pj.icD(this.icD, r12);
        ((Activity) this.icD).getWindow().getDecorView().setPadding(Pj.icD(this.icD, r9), r5, Pj.icD(this.icD, r4), r13);
        return;
    L16:
        if (r11 == 100.0f) goto L23;
        r12 = (int) Math.max((r3 - (((r2 - 20.0f) - 20.0f) / r11)) / 2.0f, 0.0f);
        r7 = r12;
        r4 = 20;
        r9 = 20;
        goto L24
    L19:
        if (r11 == 0.0f) goto L23;
        if (r11 == 100.0f) goto L23;
        r4 = (int) Math.max((r2 - (((r3 - 20.0f) - 20.0f) * r11)) / 2.0f, 0.0f);
        r9 = r4;
        r12 = 20;
        goto L24
    L9:
        if (Pj.vG((Activity) this.icD) == false) goto L11;
        r3 = r3 - Pj.vG(this.icD, Pj.pvs());
        goto L11
    L5:
        r2 = Math.min(r0, r1);
        r3 = Math.max(r0, r1);
        goto L7
    }

    private void pvs(FrameLayout r5, ImageView r6) {
        cR r0 = this.vG;
        if (r0 != null) goto L5;
        return;
    L5:
        boolean r1 = cR.NB(r0);
        if (this.vG.od() == null) goto L10;
        if (r1 == false) goto L10;
        Pj.pvs(r6, 8);
        Pj.pvs(r5, 0);
        return;
    L10:
        pvs(r6);
        Pj.pvs(r6, 0);
        Pj.pvs(r5, 8);
    }

    private void pvs(ImageView r4) {
        cR r0 = this.vG;
        if (r0 != null) goto L5;
        return;
    L5:
        List<bNS> r1 = r0.BSi();
        if (r1 != null) goto L8;
        return;
    L8:
        if (r1.size() <= 0) goto L14;
        bNS r2 = r1.get(0);
        if (r2 == null) goto L15;
        com.bytedance.sdk.openadsdk.sUS.Jd.pvs(r2).vG(2).pvs(com.bytedance.sdk.openadsdk.sUS.vG.pvs(this.vG, r2.pvs(), r4));
        return;
    L15:
        return;
    }

    private void qh() {
        View r0 = new TTInteractionStyle003002Layout(this.icD);
        this.vA = r0;
        icD(r0);
        this.zM = (FrameLayout) this.vA.findViewById(kj.Tdd);
        ImageView r1 = (ImageView) this.vA.findViewById(kj.ABo);
        TextView r2 = (TextView) this.vA.findViewById(kj.RKd);
        View r3 = this.vA.findViewById(520093739);
        pvs(this.zM, r1);
        r2.setText(getDescription());
        vG(this.zM);
        vG(r1);
        vG(r2);
        r3.setOnClickListener(new AnonymousClass2(this));
    }

    static /* synthetic */ String sUS(FullInteractionStyleView r0) {
        return r0.sUS;
    }

    private void sUS() {
        TextView r0 = (TextView) this.vA.findViewById(kj.ig);
        if (r0 == null) goto L6;
        r0.setText(getDescription());
        vG(r0);
        return;
    }

    private void so() {
        TTInteractionStyle003002HLayout r0 = new TTInteractionStyle003002HLayout(this.icD);
        this.vA = r0;
        icD(r0);
        Jd();
    }

    static /* synthetic */ String vG(FullInteractionStyleView r0) {
        return r0.sUS;
    }

    private void vG() {
        TTInteractionStyle001001Layout r0 = new TTInteractionStyle001001Layout(this.icD);
        this.vA = r0;
        icD(r0);
        Jd();
        sUS();
    }

    private void vG(View r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        com.bytedance.sdk.openadsdk.core.icD.icD r0 = this.uc;
        if (r0 != null) goto L7;
        Context r1 = this.icD;
        cR r2 = this.vG;
        String r3 = this.sUS;
        r0 = new com.bytedance.sdk.openadsdk.core.icD.pvs(r1, r2, r3, jlb.pvs(r3));
        r0.pvs(pvs(this.vG, this.icD));
    L7:
        r6.setOnTouchListener(r0);
        r6.setOnClickListener(r0);
    }

    private void yiw() {
        TTInteractionStyle002003HLayout r0 = new TTInteractionStyle002003HLayout(this.icD);
        this.vA = r0;
        icD(r0);
        Jd();
        sUS();
    }

    public View getInteractionStyleRootView() {
        return this;
    }

    public FrameLayout getVideoContainer() {
        return this.zM;
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView
    protected void pvs(View r1, int r2, IP r3) {
    }

    public void pvs(cR r1, float r2, int r3, int r4, int r5) {
        this.pvs = r2;
        this.mnm = r3;
        this.vG = r1;
        this.sUS = "fullscreen_interstitial_ad";
        this.IP = r4;
        this.bNS = r5;
        pvs(this.Mxy);
        icD();
    }

    public void setDownloadListener(com.bytedance.sdk.openadsdk.core.icD.NB r1) {
        this.uc = r1;
    }

    public void setIsMute(boolean r3) {
        this.Ju = r3;
        View r0 = this.cR;
        if (r0 != null) goto L6;
        return;
    L6:
        if ((r0 instanceof NativeVideoTsView) == false) goto L9;
        ((NativeVideoTsView) r0).setIsQuiet(r3);
        return;
    }
}
