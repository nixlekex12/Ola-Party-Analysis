package com.bytedance.sdk.openadsdk.component.reward.view;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.component.reward.pvs.Ju;
import com.bytedance.sdk.openadsdk.core.customview.PAGProgressBar;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.model.mnm;
import com.bytedance.sdk.openadsdk.core.model.rCZ;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.kj;
import com.bytedance.sdk.openadsdk.utils.so;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class NB {
    protected final AtomicBoolean IP;
    final cR Jd;
    protected int Ju;
    PAGLogoView Mxy;
    ImageView NB;
    private RFDownloadBarLayout OT;
    ImageView Wyp;
    public mnm bNS;
    private final boolean cR;
    final Activity icD;
    Ju kj;
    PAGProgressBar mnm;
    int pvs;
    RelativeLayout qh;
    private boolean rCZ;
    FrameLayout sUS;
    View so;
    private int uc;
    Runnable vA;
    protected final com.bytedance.sdk.openadsdk.component.reward.pvs.pvs vG;
    View yiw;
    private final String zM;

    public NB(com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r3) {
        this.pvs = 3;
        this.IP = new AtomicBoolean(false);
        this.vA = new AnonymousClass2(this);
        this.vG = r3;
        this.icD = r3.od;
        this.Jd = r3.icD;
        this.zM = r3.NB;
        this.cR = r3.Jd;
    }

    private void cR() {
        RFDownloadBarLayout r0 = (RFDownloadBarLayout) this.vG.qD.findViewById(kj.kj);
        this.OT = r0;
        r0.pvs(this.vG);
        this.Mxy = (PAGLogoView) this.vG.qD.findViewById(520093757);
        this.Wyp = (ImageView) this.vG.qD.findViewById(kj.Yjw);
        this.NB = (ImageView) this.vG.qD.findViewById(520093708);
        this.sUS = (FrameLayout) this.vG.qD.findViewById(kj.qh);
        this.yiw = this.vG.qD.findViewById(kj.vA);
        this.so = this.vG.qD.findViewById(kj.wjr);
        this.qh = (RelativeLayout) this.vG.qD.findViewById(kj.Sn);
        Ju r1 = this.kj;
        if (r1 != null) goto L5;
        return;
    L5:
        if (r1.Jd() == null) goto L11;
        RelativeLayout r2 = this.qh;
        if (r2 == null) goto L12;
        r2.addView(this.kj.Jd(), new LinearLayout.LayoutParams(-1, -1));
        this.kj.icD();
        return;
    L12:
        return;
    }

    private int pvs(String r4) {
        Resources r0 = this.icD.getResources();
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.getDimensionPixelSize(r0.getIdentifier(r4, "dimen", "android"));
    }

    static /* synthetic */ String pvs(NB r0) {
        return r0.zM;
    }

    private void pvs(com.bytedance.sdk.openadsdk.core.icD.vG r3) {
        Pj.pvs(this.sUS, r3, "TTBaseVideoActivity#mVideoNativeFrame");
    }

    public void IP() {
        mnm r0 = this.bNS;
        if (r0 == null) goto L5;
        r0.NB();
    L5:
        ImageView r1 = this.NB;
        if (r1 == null) goto L9;
        r1.removeCallbacks(this.vA);
        return;
    }

    public void Jd() {
        Pj.pvs(this.sUS, 8);
        Pj.pvs(this.yiw, 8);
        Pj.pvs(this.so, 8);
        vG(8);
        Pj.pvs(this.NB, 8);
        Pj.pvs(this.Mxy, 8);
        Pj.pvs(this.qh, 8);
        Pj.pvs(this.Wyp, 8);
    }

    public void Jd(int r2) {
        Pj.pvs(this.Mxy, r2);
    }

    public void Ju() {
        Activity r0 = this.vG.od;     // Catch: Throwable -> L8
        Animation r1 = AnimationUtils.loadAnimation(r0, uc.Wyp(r0, "tt_fade_out"));     // Catch: Throwable -> L8
        if (r1 == null) goto L6;
        r1.setAnimationListener(new AnonymousClass3(this));     // Catch: Throwable -> L8
        this.vG.gSd.pvs(r1);     // Catch: Throwable -> L8
        return;
    L6:
        this.vG.gSd.kj();     // Catch: Throwable -> L8
        return;
    L8:
        this.vG.gSd.kj();
    }

    public boolean Mxy() {
        ImageView r0 = this.NB;
        if (r0 != null) goto L5;
    L8:
        return false;
    L5:
        if (r0.getVisibility() != 0) goto L8;
        return true;
    }

    void NB() {
        int r0 = this.Jd.dx();
        this.pvs = r0;
        if (r0 != (-200)) goto L6;
        this.pvs = com.bytedance.sdk.openadsdk.core.mnm.Jd().bNS(String.valueOf(this.Jd.yTz()));
    L6:
        if (this.pvs == (-1)) goto L8;
        return;
    L8:
        if (pvs() == false) goto L10;
        return;
    L10:
        if ((this.vG.Zm instanceof com.bytedance.sdk.openadsdk.component.reward.icD.vG) == true) goto L15;
        vG(0);
        return;
    }

    public void NB(int r3) {
        int r0 = this.pvs;
        if (r0 == (-1)) goto L9;
        if (r3 == r0) goto L6;
        return;
    L6:
        if (this.IP.get() == true) goto L11;
        vG(0);
        this.IP.set(true);
        so();
        return;
    L11:
        return;
    }

    public View Wyp() {
        return this.NB;
    }

    public void bNS() {
        mnm r0 = this.bNS;
        if (r0 == null) goto L6;
        r0.sUS();
        return;
    }

    public void icD() {
        if (this.rCZ == false) goto L5;
        return;
    L5:
        this.rCZ = true;
        this.uc = this.vG.cnN;
        if (pvs() == false) goto L8;
        Ju r0 = new Ju(this.vG);
        this.kj = r0;
        r0.pvs();
    L8:
        cR();
        Activity r3 = this.icD;
        cR r4 = this.Jd;
        String r5 = this.zM;
        FrameLayout r6 = this.sUS;
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r1 = this.vG;
        mnm r2 = new mnm(r3, r4, r5, r6, r1.OhP, r1.qD);
        this.bNS = r2;
        r2.pvs();
    }

    public void icD(int r3) {
        if (this.mnm != null) goto L5;
        this.mnm = new PAGProgressBar(this.vG.od);
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(120, 120);
        r0.gravity = 17;
        this.mnm.setLayoutParams(r0);
        Drawable r1 = so.pvs(this.vG.od, "tt_video_loading_progress_bar");
        this.mnm.setIndeterminateDrawable(r1);
        this.vG.gSd.sUS().addView(this.mnm);
    L5:
        this.mnm.setVisibility(r3);
    }

    void icD(boolean r5) {
        if (this.uc == 1) goto L19;
        ImageView r0 = this.NB;
        if (r0 == null) goto L19;
        if (r5 == false) goto L19;
        ViewGroup.LayoutParams r6 = r0.getLayoutParams();
        if ((r6 instanceof ViewGroup.MarginLayoutParams) == false) goto L19;
        int r1 = pvs("status_bar_height");
        int r2 = pvs("navigation_bar_height");
        if (r1 <= 0) goto L14;
        ViewGroup.MarginLayoutParams r3 = (ViewGroup.MarginLayoutParams) r6;
        if (r1 <= r3.topMargin) goto L14;
        r3.topMargin = r1;
        this.vG.cRf.pvs(r1);
    L14:
        if (r2 <= 0) goto L19;
        ViewGroup.MarginLayoutParams r7 = (ViewGroup.MarginLayoutParams) r6;
        if (r2 <= r7.rightMargin) goto L19;
        r7.rightMargin = r2;
    L19:
        if ((this.vG.Zm instanceof com.bytedance.sdk.openadsdk.component.reward.icD.vG) == true) goto L22;
        vG(0);
        return;
    }

    public void kj() {
        Ju r0 = this.kj;     // Catch: Throwable -> L9
        if (r0 == null) goto L5;
        r0.vG();     // Catch: Throwable -> L9
    L5:
        RelativeLayout r1 = this.qh;     // Catch: Throwable -> L9
        if (r1 == null) goto L15;
        r1.removeAllViews();     // Catch: Throwable -> L9
        return;
    L15:
        return;
    L9:
        RelativeLayout r2 = this.qh;
        if (r2 == null) goto L16;
        r2.setAlpha(0.0f);
        return;
    }

    public void mnm() {
        mnm r0 = this.bNS;
        if (r0 == null) goto L6;
        r0.yiw();
        return;
    }

    public void pvs(float r2) {
        Pj.pvs(this.NB, r2);
    }

    public void pvs(int r4) {
        ViewGroup.MarginLayoutParams r0 = (ViewGroup.MarginLayoutParams) this.Mxy.getLayoutParams();
        r0.setMargins(16, 0, 0, r4);
        this.Mxy.setLayoutParams(r0);
        ViewGroup.MarginLayoutParams r1 = (ViewGroup.MarginLayoutParams) this.Wyp.getLayoutParams();
        r1.setMargins(0, 0, 7, r4);
        r1.setMarginStart(0);
        r1.setMarginEnd(7);
        this.Wyp.setLayoutParams(r1);
    }

    public void pvs(int r2, int r3) {
        if (this.Jd.ae() != 1) goto L10;
        FrameLayout r4 = this.sUS;
        if (r4 != null) goto L7;
        return;
    L7:
        if ((r4.getLayoutParams() instanceof RelativeLayout.LayoutParams) == false) goto L12;
        int r5 = Pj.vG(this.icD);
        RelativeLayout.LayoutParams r6 = (RelativeLayout.LayoutParams) this.sUS.getLayoutParams();
        r6.width = r5;
        int r7 = (r5 * 9) / 16;
        r6.height = r7;
        this.sUS.setLayoutParams(r6);
        this.Ju = (Pj.Jd(this.icD) - r7) / 2;
        com.bytedance.sdk.component.utils.Ju.pvs("TTAD.RFullVideoLayout", "NonContentAreaHeight:" + this.Ju);
        return;
    L12:
        return;
    }

    public void pvs(View.OnClickListener r3) {
        Pj.pvs(this.sUS, r3, "TTBaseVideoActivity#mVideoNativeFrame");
    }

    public void pvs(Animation r2) {
        RelativeLayout r0 = this.qh;
        if (r0 == null) goto L6;
        r0.startAnimation(r2);
        return;
    }

    public void pvs(com.bytedance.sdk.openadsdk.core.icD.vG r5, View.OnTouchListener r6, View.OnClickListener r7) {
        if (this.sUS == null) goto L14;
        cR r0 = this.Jd;
        if (r0 == null) goto L14;
        if (r0.gA() == null) goto L14;
        if (this.Jd.gA().sUS == true) goto L11;
    L13:
        pvs(r7);
        goto L14
    L11:
        if (mnm.icD(this.Jd) == true) goto L13;
        pvs(r5);
        pvs(r5);
    L14:
        cR r1 = this.Jd;
        if (r1 != null) goto L17;
    L34:
        PAGLogoView r8 = this.Mxy;
        if (r8 == null) goto L37;
        r8.setOnClickListener(new AnonymousClass1(this));
    L37:
        ImageView r9 = this.Wyp;
        if (r9 == null) goto L41;
        r9.setClickable(true);
        com.bytedance.sdk.openadsdk.qh.vG.pvs().pvs((int) Pj.pvs(com.bytedance.sdk.openadsdk.core.mnm.pvs(), 14.0f, true), this.Wyp, this.vG.icD);
        return;
    L41:
        return;
    L17:
        if (r1.ae() != 1) goto L34;
        if (this.Jd.gA() == null) goto L27;
        View r2 = this.yiw;
        if (r2 == null) goto L27;
        Pj.pvs(r2, 0);
        RelativeLayout.LayoutParams r3 = (RelativeLayout.LayoutParams) this.yiw.getLayoutParams();
        r3.height = this.Ju;
        this.yiw.setLayoutParams(r3);
        if (this.Jd.gA().icD == false) goto L25;
        this.yiw.setOnClickListener(r5);
        this.yiw.setOnTouchListener(r6);
        goto L27
    L25:
        this.yiw.setOnClickListener(r7);
    L27:
        if (this.Jd.gA() == null) goto L34;
        View r4 = this.so;
        if (r4 == null) goto L34;
        Pj.pvs(r4, 0);
        RelativeLayout.LayoutParams r10 = (RelativeLayout.LayoutParams) this.so.getLayoutParams();
        r10.height = this.Ju;
        this.so.setLayoutParams(r10);
        if (this.Jd.gA().Jd == false) goto L33;
        this.so.setOnClickListener(r5);
        this.so.setOnTouchListener(r6);
        goto L34
    L33:
        this.so.setOnClickListener(r7);
        goto L34
    }

    public void pvs(boolean r5) {
        PAGLogoView r0 = this.Mxy;
        int r2 = 8;
        if (rCZ.qh(this.Jd) == false) goto L5;
        int r1 = 8;
    L6:
        Pj.pvs(r0, r1);
        ImageView r3 = this.Wyp;
        if (this.Jd.SJ() == true) goto L9;
    L11:
        Pj.pvs(r3, r2);
        icD(r5);
        if (this.cR == false) goto L15;
        NB();
        return;
    L15:
        return;
    L9:
        if (this.Jd.so() == false) goto L11;
        r2 = 0;
        goto L11
    L5:
        r1 = 0;
        goto L6
    }

    protected boolean pvs() {
        return true;
    }

    public View qh() {
        return this.OT;
    }

    public FrameLayout sUS() {
        return this.sUS;
    }

    public void sUS(int r9) {
        Pj.pvs(this.NB, r9);
        if (com.bytedance.sdk.component.adexpress.Jd.icD.pvs(this.vG.jhZ) == true) goto L7;
        ImageView r0 = this.NB;
        if (r0 == null) goto L7;
        r0.post(this.vA);
    L7:
        if (r9 == 0) goto L9;
        return;
    L9:
        if (this.vG.Wyp.get() == false) goto L11;
        return;
    L11:
        if (rCZ.icD(this.vG.icD) == false) goto L16;
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r10 = this.vG;
        com.bytedance.sdk.openadsdk.icD.vG.pvs(r10.icD, r10.NB, "show_close_button", null, System.currentTimeMillis() - this.vG.neB);
        return;
    }

    protected void so() {
        RFDownloadBarLayout r0 = this.OT;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.pvs();
    }

    public void vA() {
        com.bytedance.sdk.openadsdk.core.icD.NB r0 = this.vG.Gp.NB();
        View r1 = this.OT;
        if (r1 != null) goto L6;
        r1 = this.vG.qD;
    L6:
        r0.onClick(r1);
    }

    public void vG() {
        this.sUS.removeAllViews();
    }

    public void vG(int r2) {
        cR r0 = this.Jd;
        if (r0 != null) goto L5;
    L10:
        Pj.pvs(this.OT, r2);
        return;
    L5:
        if (r0.SJ() == false) goto L10;
        if (com.bytedance.sdk.openadsdk.core.model.Ju.pvs(this.Jd) == false) goto L10;
        Pj.pvs(this.OT, 8);
    }

    public void yiw() {
        if (this.Wyp.getVisibility() != 0) goto L6;
        ViewGroup.MarginLayoutParams r0 = (ViewGroup.MarginLayoutParams) this.Wyp.getLayoutParams();
        r0.setMargins(0, 0, 11, 16);
        r0.setMarginStart(0);
        r0.setMarginEnd(11);
        this.Wyp.setLayoutParams(r0);
        return;
    }
}
