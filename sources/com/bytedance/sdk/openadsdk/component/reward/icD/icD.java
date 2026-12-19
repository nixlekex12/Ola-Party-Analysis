package com.bytedance.sdk.openadsdk.component.reward.icD;

import android.app.Activity;
import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.dyT;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity;
import com.bytedance.sdk.openadsdk.component.reward.pvs.IP;
import com.bytedance.sdk.openadsdk.component.reward.pvs.qh;
import com.bytedance.sdk.openadsdk.component.reward.top.TopProxyLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.RFDownloadBarLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.RewardFullBaseLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.Ju;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.model.rCZ;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.PlayableLoadingView;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.kj;
import com.huawei.hms.android.HwBuildEx;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public abstract class icD extends com.bytedance.sdk.openadsdk.component.reward.icD.pvs {
    public LinearLayout IP;
    public com.bytedance.sdk.openadsdk.core.widget.pvs Ju;
    private com.bytedance.sdk.openadsdk.Mxy.NB bNS;
    protected com.bytedance.sdk.openadsdk.core.icD.NB kj;
    protected String qh;

    public interface pvs {
        void pvs(boolean r1);
    }

    public icD(com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r1) {
        super(r1);
    }

    private void Jd(FrameLayout r8) {
        Context r0 = r8.getContext();
        if (this.pvs.HWd == false) goto L6;
        r8.addView(pvs(r0));
        View r1 = new RFDownloadBarLayout(r0);
        r1.setBackground(com.bytedance.sdk.openadsdk.utils.so.pvs(r0, "tt_reward_full_new_bar_bg"));
        r1.setPadding(Pj.icD(r0, 15.0f), 0, 0, 0);
        r1.setId(kj.kj);
        FrameLayout.LayoutParams r4 = new FrameLayout.LayoutParams(-1, Pj.icD(r0, 76.0f));
        r4.gravity = 80;
        r4.leftMargin = Pj.icD(r0, 10.0f);
        r4.rightMargin = Pj.icD(r0, 10.0f);
        r4.setMarginStart(r4.leftMargin);
        r4.setMarginEnd(r4.rightMargin);
        r4.bottomMargin = Pj.icD(r0, 14.0f);
        r8.addView(r1, r4);
        View r2 = new PAGLinearLayout(r0);
        r2.setId(kj.Ju);
        r2.setVisibility(8);
        r8.addView(r2, new FrameLayout.LayoutParams(-1, -1));
    L6:
        if (this.pvs.yWX == false) goto L8;
        View r3 = new SSWebView(r0, true);
        r3.setLayerType(2, null);
        r3.setVisibility(4);
        r3.setId(kj.IP);
        r8.addView(r3, new FrameLayout.LayoutParams(-1, -1));
        View r5 = new FrameLayout(r0);
        r5.setId(kj.bNS);
        r5.setVisibility(4);
        r8.addView(r5, new FrameLayout.LayoutParams(-1, -1));
    L8:
        View r6 = new SSWebView(r0, true);
        r6.setVisibility(8);
        r6.setId(kj.mnm);
        r8.addView(r6, new FrameLayout.LayoutParams(-1, -1));
    }

    private void icD(FrameLayout r14) {
        Context r0 = r14.getContext();
        PAGRelativeLayout r1 = new PAGRelativeLayout(r0);
        r1.setBackgroundColor(-16777216);
        r14.addView(r1, new FrameLayout.LayoutParams(-1, -1));
        if (this.pvs.HWd == false) goto L6;
        PAGFrameLayout r15 = new PAGFrameLayout(r0);
        int r6 = kj.qh;
        r15.setId(r6);
        RelativeLayout.LayoutParams r7 = new RelativeLayout.LayoutParams(-1, Pj.icD(r0, 211.0f));
        r7.addRule(13);
        r1.addView(r15, r7);
        View r16 = new View(r0);
        r16.setVisibility(8);
        r16.setId(kj.vA);
        RelativeLayout.LayoutParams r8 = new RelativeLayout.LayoutParams(-1, -2);
        r8.addRule(2, r6);
        r1.addView(r16, r8);
        RFDownloadBarLayout r17 = new RFDownloadBarLayout(r0);
        r17.setId(kj.kj);
        RelativeLayout.LayoutParams r9 = new RelativeLayout.LayoutParams(Pj.icD(r0, 280.0f), Pj.icD(r0, 70.0f));
        r9.addRule(2, r6);
        r9.addRule(14);
        r9.bottomMargin = Pj.icD(r0, 33.0f);
        r1.addView(r17, r9);
        View r18 = new View(r0);
        r18.setId(kj.wjr);
        r18.setVisibility(8);
        RelativeLayout.LayoutParams r10 = new RelativeLayout.LayoutParams(-1, -2);
        r10.addRule(3, r6);
        r1.addView(r18, r10);
        PAGTextView r19 = new PAGTextView(r0);
        r19.setEllipsize(TextUtils.TruncateAt.END);
        r19.setLines(1);
        r19.setGravity(17);
        r19.setText(uc.icD(r0, "tt_video_download_apk"));
        r19.setTextColor(-1);
        r19.setTextSize(2, 15.0f);
        r19.setBackground(com.bytedance.sdk.openadsdk.utils.so.pvs(r0, "tt_reward_video_download_btn_bg"));
        r19.setId(520093705);
        RelativeLayout.LayoutParams r11 = new RelativeLayout.LayoutParams(Pj.icD(r0, 260.0f), Pj.icD(r0, 36.0f));
        r11.addRule(3, r6);
        r11.addRule(14);
        r11.topMargin = Pj.icD(r0, 70.0f);
        r1.addView(r19, r11);
    L6:
        if (this.pvs.yWX == false) goto L8;
        SSWebView r110 = new SSWebView(r0, true);
        r110.setLayerType(2, null);
        r110.setVisibility(4);
        r110.setId(kj.IP);
        r1.addView(r110, new RelativeLayout.LayoutParams(-1, -1));
        FrameLayout r111 = new FrameLayout(r0);
        r111.setId(kj.bNS);
        r111.setVisibility(4);
        r1.addView(r111, new FrameLayout.LayoutParams(-1, -1));
    L8:
        SSWebView r112 = new SSWebView(r0, true);
        r112.setVisibility(8);
        r112.setId(kj.mnm);
        r1.addView(r112, new RelativeLayout.LayoutParams(-1, -1));
    }

    protected static FrameLayout pvs(Context r2) {
        PAGFrameLayout r0 = new PAGFrameLayout(r2);
        r0.setId(kj.qh);
        r0.setBackgroundColor(-16777216);
        FrameLayout.LayoutParams r3 = new FrameLayout.LayoutParams(-1, -1);
        r3.gravity = 17;
        r0.setLayoutParams(r3);
        return r0;
    }

    private void pvs(long r3, long r5) {
        Activity r0 = this.pvs.od;
        if ((r0 instanceof TTRewardVideoActivity) == true) goto L5;
        return;
    L5:
        TTRewardVideoActivity r1 = (TTRewardVideoActivity) r0;
        r1.pvs(r5 - r3, r5);
    }

    static void pvs(FrameLayout r7, com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r8) {
        Context r0 = r7.getContext();
        if (r8.HWd == false) goto L6;
        PAGFrameLayout r1 = new PAGFrameLayout(r0);
        r1.setId(kj.Wyp);
        r7.addView(r1, new FrameLayout.LayoutParams(-1, -1));
        r1.addView(pvs(r0));
        View r2 = new RFDownloadBarLayout(r0);
        r2.setId(kj.kj);
        r2.setPadding(Pj.icD(r0, 15.0f), 0, 0, 0);
        r2.setBackgroundColor(uc.so(r0, "tt_download_bar_background_new"));
        FrameLayout.LayoutParams r5 = new FrameLayout.LayoutParams(-1, Pj.icD(r0, 90.0f));
        r5.gravity = 80;
        r7.addView(r2, r5);
        PAGLinearLayout r3 = new PAGLinearLayout(r0);
        r3.setId(kj.Ju);
        r3.setOrientation(1);
        r3.setVisibility(8);
        r7.addView(r3, new FrameLayout.LayoutParams(-1, -1));
    L6:
        if (r8.yWX == false) goto L8;
        View r9 = new SSWebView(r0, true);
        r9.setId(kj.IP);
        r9.setLayerType(2, null);
        r9.setVisibility(4);
        r7.addView(r9, new FrameLayout.LayoutParams(-1, -1));
        View r10 = new FrameLayout(r0);
        r10.setId(kj.bNS);
        r10.setVisibility(4);
        r7.addView(r10, new FrameLayout.LayoutParams(-1, -1));
    L8:
        View r11 = new SSWebView(r0, true);
        r11.setId(kj.mnm);
        r11.setVisibility(8);
        r7.addView(r11, new FrameLayout.LayoutParams(-1, -1));
    }

    private void vG(FrameLayout r8) {
        Context r0 = r8.getContext();
        if (this.pvs.HWd == false) goto L6;
        r8.addView(pvs(r0));
        View r1 = new RFDownloadBarLayout(r0);
        r1.setBackground(com.bytedance.sdk.openadsdk.utils.so.pvs(r0, "tt_reward_full_new_bar_bg"));
        r1.setPadding(Pj.icD(r0, 15.0f), 0, 0, 0);
        r1.setId(kj.kj);
        FrameLayout.LayoutParams r4 = new FrameLayout.LayoutParams(-1, Pj.icD(r0, 76.0f));
        r4.gravity = 80;
        r4.leftMargin = Pj.icD(r0, 10.0f);
        r4.rightMargin = Pj.icD(r0, 10.0f);
        r4.setMarginStart(r4.leftMargin);
        r4.setMarginEnd(r4.rightMargin);
        r4.bottomMargin = Pj.icD(r0, 14.0f);
        r8.addView(r1, r4);
        View r2 = new PAGLinearLayout(r0);
        r2.setId(kj.Ju);
        r2.setVisibility(8);
        r8.addView(r2, new FrameLayout.LayoutParams(-1, -1));
    L6:
        if (this.pvs.yWX == false) goto L8;
        View r3 = new SSWebView(r0, true);
        r3.setLayerType(2, null);
        r3.setVisibility(4);
        r3.setId(kj.IP);
        r8.addView(r3, new FrameLayout.LayoutParams(-1, -1));
        View r5 = new FrameLayout(r0);
        r5.setId(kj.bNS);
        r5.setVisibility(4);
        r8.addView(r5, new FrameLayout.LayoutParams(-1, -1));
    L8:
        View r6 = new SSWebView(r0, true);
        r6.setVisibility(8);
        r6.setId(kj.mnm);
        r8.addView(r6, new FrameLayout.LayoutParams(-1, -1));
    }

    public void CvL() {
        if (sUS() == true) goto L11;
        if ((this instanceof yiw) == false) goto L7;
    L8:
        this.pvs.Gp.icD();
        return;
    L7:
        if ((this instanceof so) == true) goto L8;
    L11:
        if (this.Mxy.pvs(this.NB.Mxy(), false) == true) goto L18;
        this.Wyp.removeMessages(300);
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r0 = this.pvs;
        if (r0.Ayu == false) goto L17;
        com.bytedance.sdk.openadsdk.activity.sUS r1 = r0.elv;
        if ((r1 instanceof com.bytedance.sdk.openadsdk.activity.pvs) == false) goto L17;
        ((com.bytedance.sdk.openadsdk.activity.pvs) r1).rCZ();
    L17:
        pvs(com.bytedance.sdk.openadsdk.icD.icD.C0254icD.pvs);
        IP r2 = this.NB;
        r2.pvs(!r2.CvL() ? 1 : 0, 4);
    L18:
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r3 = this.pvs;
        if (r3 == null) goto L28;
        cR r4 = r3.icD;
        if (r4 != null) goto L23;
        return;
    L23:
        if (r3.Ye != null) goto L25;
        return;
    L25:
        if (r4.OBt() == false) goto L31;
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r5 = this.pvs;
        r5.Ye.pvs(r5.ny.uc());
        return;
    L31:
        return;
    }

    public final void Gp() {
        if (this.pvs.od.isFinishing() == false) goto L5;
        return;
    L5:
        this.pvs.dx.Ju();
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r0 = this.pvs;
        if (r0.Jd == false) goto L8;
        String r1 = "reward_endcard";
    L9:
        r0.dx.pvs(this.bNS, r1, r0.OhP);
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r2 = this.pvs;
        r2.dyT.pvs(this.bNS, r2.ea);
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r3 = this.pvs;
        r3.dx.pvs(r1, r3.OhP);
        this.pvs.dx.NB();
        return;
    L8:
        r1 = "fullscreen_endcard";
        goto L9
    }

    public void IP() {
    }

    public pvs Jd() {
        return null;
    }

    public void Ju() {
        LinearLayout r0 = (LinearLayout) this.pvs.qD.findViewById(kj.Ju);
        this.IP = r0;
        Pj.pvs(r0, 8);
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r1 = this.pvs;
        r1.cGU = new com.bytedance.sdk.openadsdk.common.so(r1.od, r1.icD, "landingpage_endcard");
        this.pvs.cGU.vG().setOnClickListener(new AnonymousClass1(this));
        this.IP.addView(this.pvs.cGU.NB(), new LinearLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r2 = this.pvs;
        r2.dx.pvs(r2.cGU);
    }

    public View Mxy() {
        PAGFrameLayout r0 = new PAGFrameLayout(this.pvs.od);
        r0.setId(kj.XPz);
        PAGImageView r1 = new PAGImageView(this.pvs.od);
        r1.setId(520093708);
        r1.setPadding(Pj.icD(this.pvs.jhZ, 8.0f), Pj.icD(this.pvs.jhZ, 8.0f), Pj.icD(this.pvs.jhZ, 8.0f), Pj.icD(this.pvs.jhZ, 8.0f));
        FrameLayout.LayoutParams r2 = new FrameLayout.LayoutParams(Pj.icD(this.pvs.od, 28.0f), Pj.icD(this.pvs.od, 28.0f));
        r2.gravity = 8388661;
        r2.topMargin = Pj.icD(this.pvs.od, 20.0f);
        r2.rightMargin = Pj.icD(this.pvs.od, 24.0f);
        r1.setBackground(com.bytedance.sdk.openadsdk.utils.so.pvs(this.pvs.od, "tt_mute_btn_bg"));
        r1.setLayoutParams(r2);
        r1.setImageResource(uc.Jd(this.pvs.od, "tt_video_close_drawable"));
        r1.setContentDescription(uc.pvs(this.pvs.od, "tt_ad_close_text"));
        r1.setVisibility(8);
        View r3 = new PAGLogoView(this.pvs.od);
        r3.setId(520093757);
        FrameLayout.LayoutParams r4 = new FrameLayout.LayoutParams(-2, Pj.icD(this.pvs.od, 14.0f));
        r4.gravity = 8388691;
        r4.leftMargin = Pj.icD(this.pvs.od, 16.0f);
        r4.bottomMargin = Pj.icD(this.pvs.od, 100.0f);
        r3.setLayoutParams(r4);
        PAGImageView r5 = new PAGImageView(this.pvs.od);
        r5.setId(kj.Yjw);
        FrameLayout.LayoutParams r6 = new FrameLayout.LayoutParams(Pj.icD(this.pvs.od, 32.0f), Pj.icD(this.pvs.od, 14.0f));
        r6.gravity = 8388693;
        r6.rightMargin = Pj.icD(this.pvs.od, 7.0f);
        r6.bottomMargin = Pj.icD(this.pvs.od, 100.0f);
        r5.setLayoutParams(r6);
        r5.setPadding(Pj.icD(this.pvs.od, 9.0f), 0, Pj.icD(this.pvs.od, 9.0f), 0);
        r5.setScaleType(ImageView.ScaleType.FIT_CENTER);
        View r7 = new PlayableLoadingView(this.pvs.od);
        r7.setId(kj.OBt);
        r7.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        r7.setClickable(true);
        r7.setFocusable(true);
        r0.addView(r3);
        r0.addView(r5);
        r0.addView(r7);
        if (this.pvs.icD.EAq() == false) goto L8;
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r8 = this.pvs;
        if (r8.Ayu == false) goto L8;
        if (r8.pvs != 1) goto L8;
    L9:
        r0.addView(r1);
        return r0;
    L8:
        View r9 = new TopProxyLayout(this.pvs.od);
        r9.setId(kj.xyK);
        r9.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        r0.addView(r9);
        goto L9
    }

    public abstract boolean NB();

    public void OT() {
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r0 = this.pvs;
        if (r0 != null) goto L5;
        return;
    L5:
        com.bytedance.sdk.openadsdk.component.reward.view.NB r1 = r0.gSd;
        if (r1 == null) goto L8;
        r1.mnm();
    L8:
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r2 = this.pvs;
        boolean r3 = r2.ea;
        r2.jlb.pvs();
        DeviceUtils.yiw();
        this.pvs.dx.vA();
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r4 = this.pvs;
        if (r4.ea == false) goto L12;
        r4.od.runOnUiThread(new AnonymousClass2(this));
        return;
    }

    public View Wyp() {
        if (this.icD.ae() == 5) goto L5;
        PAGRelativeLayout r0 = new PAGRelativeLayout(this.pvs.od);
        r0.setId(kj.Sn);
    L6:
        Objects.toString(r0);
        return r0;
    L5:
        r0 = null;
        goto L6
    }

    public void ZhG() {
        if (mnm.Jd().rCZ(String.valueOf(this.pvs.sUS)) != 1) goto L38;
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r0 = this.pvs;
        boolean r2 = r0.Jd;
        boolean r1 = rCZ.qh(r0.icD);
        if (r2 == false) goto L9;
        if (r1 == false) goto L8;
        int r3 = mnm.Jd().pvs(String.valueOf(this.pvs.sUS), true);
    L12:
        com.bytedance.sdk.openadsdk.component.reward.view.NB r4 = this.pvs.gSd;
        if (r4 == null) goto L21;
        if (r4.Mxy() == false) goto L21;
        com.bytedance.sdk.openadsdk.component.reward.view.NB r5 = this.pvs.gSd;
        if (r5 == null) goto L39;
        r5.Wyp().performClick();
        return;
    L39:
        return;
    L21:
        if (this.pvs.Wyp.get() == false) goto L25;
        if (rCZ.qh(this.pvs.icD) == true) goto L25;
        return;
    L25:
        if (r3 == (-1)) goto L41;
        IP r6 = this.pvs.ny;
        if (r6 != null) goto L29;
    L30:
        com.bytedance.sdk.openadsdk.component.reward.pvs.yiw r7 = this.pvs.dyT;
        if (r7 != null) goto L33;
        return;
    L33:
        if ((r7.qh() - this.pvs.dyT.kj()) < r3) goto L43;
    L34:
        qh r8 = this.pvs.cRf;
        if (r8 == null) goto L44;
        r8.Jd();
        return;
    L44:
        return;
    L43:
        return;
    L29:
        if (r6.so() >= (((long) r3) * 1000)) goto L34;
    L41:
        return;
    L8:
        r3 = mnm.Jd().Wyp(String.valueOf(this.pvs.sUS));
        goto L12
    L9:
        if (r1 == false) goto L11;
        r3 = mnm.Jd().pvs(String.valueOf(this.pvs.sUS), false);
        goto L12
    L11:
        r3 = mnm.Jd().zM(String.valueOf(this.pvs.sUS));
        goto L12
    }

    protected boolean ae() {
        return true;
    }

    public void bNS() {
        com.bytedance.sdk.openadsdk.core.widget.pvs r0 = this.Ju;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isShowing() == false) goto L9;
        this.Ju.dismiss();
        return;
    }

    public void cR() {
        zM();
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r0 = this.pvs;
        if (r0 != null) goto L5;
        return;
    L5:
        com.bytedance.sdk.openadsdk.utils.qh r1 = r0.Ye;
        if (r1 == null) goto L8;
        r1.pvs();
    L8:
        this.pvs.pvs();
    }

    public void dX() {
        this.kj = this.pvs.Gp.vG();
    }

    public void dyT() {
        this.pvs.cRf.vG();
        this.pvs.cRf.NB(true);
    }

    public void kj() {
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r0 = this.pvs;
        r0.CvL.pvs(r0.Jd);
        this.pvs.gSd.icD();
        this.pvs.gSd.pvs(qh());
        this.pvs.sP.pvs();
        if (this.pvs.icD.SJ() == true) goto L10;
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r1 = this.pvs;
        if (r1.yiw == true) goto L7;
    L9:
        this.pvs.dx.pvs();
        this.pvs.Pj.pvs();
        goto L10
    L7:
        if (TextUtils.isEmpty(cR.pvs(r1.jhZ, this.icD)) == false) goto L9;
        Ju();
    L10:
        this.pvs.dyT.pvs();
        this.pvs.cRf.pvs();
        if (rCZ.icD(this.pvs.icD) == false) goto L19;
        SSWebView r2 = this.pvs.dx.so();
        if (r2 == null) goto L15;
        r2.setBackgroundColor(-16777216);
    L15:
        this.pvs.dx.Mxy().setBackgroundColor(-16777216);
        this.pvs.cRf.vG(true);
        if (rCZ.qh(this.pvs.icD) == false) goto L19;
        this.pvs.gSd.Jd();
        Pj.pvs(r2, 4);
        Pj.pvs(this.pvs.dx.Mxy(), 0);
    L19:
        if (com.bytedance.sdk.openadsdk.core.model.mnm.vG(this.pvs.icD) == false) goto L21;
        return;
    L21:
        if (com.bytedance.sdk.openadsdk.core.model.mnm.icD(this.pvs.icD) == false) goto L23;
        return;
    L23:
        if (com.bytedance.sdk.openadsdk.core.model.mnm.Jd(this.pvs.icD) == true) goto L36;
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r3 = this.pvs;
        com.bytedance.sdk.openadsdk.component.reward.view.NB r4 = r3.gSd;
        int r5 = Pj.icD(r3.jhZ, r3.joF);
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r6 = this.pvs;
        r4.pvs(r5, Pj.icD(r6.jhZ, r6.thO));
        this.pvs.ZhG.pvs();
        if (rCZ.qh(this.pvs.icD) == false) goto L29;
        this.pvs.dx.pvs(true);
        this.pvs.dx.NB();
        pvs(false, false, false, com.bytedance.sdk.openadsdk.icD.icD.C0254icD.vG);
        return;
    L29:
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r7 = this.pvs;
        if (r7.Ca == false) goto L35;
        r7.gSd.icD(0);
        return;
    L35:
        return;
    }

    public void mnm() {
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r0 = this.pvs;
        if (r0.yiw == false) goto L5;
        return;
    L5:
        r0.cRf.sUS();
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r1 = this.pvs;
        if (r1.Ayu == true) goto L8;
    L9:
        r1.gSd.sUS(0);
        return;
    L8:
        if ((r1.elv instanceof com.bytedance.sdk.openadsdk.activity.pvs) == false) goto L9;
    }

    public void ny() {
        com.bytedance.sdk.openadsdk.component.reward.view.vG r0 = this.pvs.dX;
        if (r0 == null) goto L5;
        r0.sUS();
    L5:
        com.bytedance.sdk.openadsdk.component.reward.view.NB r1 = this.pvs.gSd;
        if (r1 == null) goto L8;
        r1.IP();
    L8:
        this.pvs.ny.dyT();
        if (NB() == true) goto L11;
        this.pvs.Wyp.get();
    L11:
        this.pvs.dx.IP();
        this.pvs.dyT.NB();
        this.pvs.gSd.kj();
        this.pvs.sP.vG();
        this.pvs.CvL.icD();
        com.bytedance.sdk.openadsdk.utils.qh r2 = this.pvs.Ye;
        if (r2 == null) goto L15;
        r2.vG();
        return;
    }

    public void pvs(int r3) {
        this.NB.Ju();
        pvs(false, true, false, r3);
        if (this.pvs.Jd == false) goto L6;
        this.Mxy.pvs(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        return;
    }

    public void pvs(Message r13) {
        int r0 = r13.what;
        if (r0 != 1) goto L5;
        dyT();
        return;
    L5:
        if (r0 != 300) goto L7;
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r14 = this.pvs;
        if (r14.Ayu == false) goto L93;
        com.bytedance.sdk.openadsdk.activity.sUS r15 = r14.elv;
        if ((r15 instanceof com.bytedance.sdk.openadsdk.activity.pvs) == false) goto L93;
        ((com.bytedance.sdk.openadsdk.activity.pvs) r15).rCZ();
    L95:
        if (this.pvs.icD.ig() != null) goto L97;
        return;
    L97:
        if (this.pvs.icD.ig().pvs() == null) goto L117;
        this.pvs.icD.ig().pvs().pvs(com.bytedance.sdk.openadsdk.core.yiw.pvs.pvs.NB);
        return;
    L117:
        return;
    L93:
        pvs(com.bytedance.sdk.openadsdk.icD.icD.C0254icD.icD);
        IP r16 = this.pvs.ny;
        r16.pvs(!r16.CvL() ? 1 : 0, 1 ^ (this.pvs.ny.CvL() ? 1 : 0));
        goto L95
    L7:
        if (r0 != 400) goto L9;
        this.pvs.ny.Ju();
        pvs(false, true, false, 3);
        return;
    L9:
        if (r0 == 500) goto L68;
        if (r0 != 600) goto L13;
        mnm();
        return;
    L13:
        if (r0 != 700) goto L15;
        int r17 = r13.arg1;
        if (this.pvs.rCZ.get() == true) goto L111;
        if (r17 <= 0) goto L53;
        this.pvs.cRf.icD();
        this.pvs.cRf.pvs((r17 / 1000) + "s");
        this.pvs.cRf.NB(false);
        Message r1 = Message.obtain();
        r1.what = 700;
        r1.arg1 = r17 - 1000;
        this.pvs.so -= 1000;
        this.Wyp.sendMessageDelayed(r1, 1000);
        return;
    L53:
        this.Wyp.removeMessages(700);
        if (rCZ.vG(this.icD) == true) goto L56;
        mnm();
        return;
    L56:
        if (this.pvs.dyT.vA() == false) goto L58;
    L62:
        mnm();
        return;
    L58:
        if (this.pvs.dx.mnm() == false) goto L62;
        dyT();
        return;
    L111:
        return;
    L15:
        if (r0 == 800) goto L38;
        if (r0 == 900) goto L20;
        return;
    L20:
        if (this.pvs.OT.get() == true) goto L107;
        int r18 = r13.arg1;
        double r6 = this.pvs.ny.Gp();
        pvs(r18, (long) (1000.0d * r6));
        if (r18 <= 0) goto L31;
        this.pvs.cRf.icD();
        this.pvs.cRf.pvs((r18 / 1000) + "s");
        this.pvs.cRf.NB(false);
        Message r2 = Message.obtain();
        r2.what = 900;
        int r3 = r18 - 1000;
        r2.arg1 = r3;
        this.pvs.Mxy = r3;
        this.Wyp.sendMessageDelayed(r2, 1000);
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r4 = this.pvs;
        if (r4.Ayu == false) goto L102;
        com.bytedance.sdk.openadsdk.activity.sUS r5 = r4.elv;
        if ((r5 instanceof com.bytedance.sdk.openadsdk.activity.pvs) == true) goto L28;
        return;
    L28:
        if (r6 <= 0.0d) goto L104;
        ((com.bytedance.sdk.openadsdk.activity.pvs) r5).pvs((float) (1.0d - (((double) (r18 / 1000.0f)) / r6)));
        return;
    L104:
        return;
    L102:
        return;
    L31:
        this.Wyp.removeMessages(900);
        mnm();
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r19 = this.pvs;
        com.bytedance.sdk.openadsdk.activity.sUS r7 = r19.elv;
        if (r19.Ayu == true) goto L34;
        return;
    L34:
        if ((r7 instanceof com.bytedance.sdk.openadsdk.activity.pvs) == false) goto L106;
        r7.ny().pvs(r7, new com.bytedance.sdk.openadsdk.activity.icD.Jd(5));
        return;
    L106:
        return;
    L107:
        return;
    L38:
        if (rCZ.icD(this.pvs.icD) == true) goto L40;
        this.pvs.cRf.vG(false);
    L40:
        this.pvs.gSd.pvs(1.0f);
        if (this.pvs.icD.FJ() == false) goto L43;
        return;
    L43:
        if (this.pvs.ny.icD() == true) goto L45;
        return;
    L45:
        if (this.pvs.cR.get() == false) goto L110;
        this.pvs.ny.Ju();
        return;
    L110:
        return;
    L68:
        if (rCZ.icD(this.pvs.icD) == true) goto L70;
        this.pvs.cRf.vG(false);
    L70:
        SSWebView r110 = this.pvs.dx.so();
        if (r110 == null) goto L76;
        if (r110.getWebView() == null) goto L76;
        r110.Mxy();
        r110.getWebView().resumeTimers();
    L76:
        if (this.pvs.dx.so() == null) goto L79;
        this.pvs.dx.pvs(1.0f);
        this.pvs.gSd.pvs(1.0f);
    L79:
        if (this.pvs.icD.FJ() == false) goto L81;
        return;
    L81:
        if (this.pvs.ny.icD() == true) goto L83;
        return;
    L83:
        if (this.pvs.cR.get() == false) goto L115;
        this.pvs.ny.Ju();
        return;
    }

    public abstract void pvs(FrameLayout r1);

    public void pvs(com.bytedance.sdk.openadsdk.Mxy.NB r4) {
        this.bNS = r4;
        vG();
        if (this.pvs.icD.SJ() == true) goto L8;
        if (ae() == false) goto L8;
        Gp();
    L8:
        if (ae() == false) goto L11;
        this.pvs.sP.icD();
    L11:
        if (com.bytedance.sdk.openadsdk.core.model.mnm.vG(this.pvs.icD) == false) goto L13;
    L14:
        this.Wyp.sendEmptyMessageDelayed(500, 100);
    L15:
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r5 = this.pvs;
        com.bytedance.sdk.openadsdk.component.reward.view.NB r0 = r5.gSd;
        if (r5.OyE != 100.0f) goto L18;
        boolean r6 = true;
    L19:
        r0.pvs(r6);
        dX();
        yiw();
        return;
    L18:
        r6 = false;
        goto L19
    L13:
        if (com.bytedance.sdk.openadsdk.core.model.mnm.Jd(this.pvs.icD) == false) goto L15;
        goto L14
    }

    public void pvs(RewardFullBaseLayout r3) {
        int r0 = this.icD.ae();
        if (r0 != 1) goto L9;
        if (rCZ.qh(this.icD) == true) goto L9;
        icD(r3);
        return;
    L9:
        if (r0 != 3) goto L13;
        vG(r3);
        return;
    L13:
        if (r0 != 5) goto L16;
        Jd(r3);
        return;
    L16:
        pvs(r3, this.pvs);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.icD.pvs
    public void pvs(com.bytedance.sdk.openadsdk.core.video.vG.icD r1, dyT r2) {
        super.pvs(r1, r2);
        if (this.pvs.icD.pvs() == false) goto L8;
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r3 = this.pvs;
        if (r3.HWd == false) goto L8;
        r3.dx.pvs(false);
    L8:
        if (rCZ.qh(this.pvs.icD) == false) goto L11;
        this.pvs.dyT.sUS();
        return;
    }

    public void pvs(boolean r8, boolean r9, boolean r10, int r11) {
        this.pvs.sP.pvs(r8, r9, r10, this, r11);
    }

    protected int qh() {
        float r1 = 20.0f;
        float r2 = 100.0f;
        if (this.icD.ae() != 1) goto L9;
        if (rCZ.qh(this.icD) == true) goto L9;
        r2 = 20.0f;
    L9:
        if (Ju.pvs(this.icD) == true) goto L13;
        r1 = r2;
    L13:
        return Pj.icD(this.pvs.jhZ, r1);
    }

    public void rCZ() {
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r0 = this.pvs;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.ZsW = false;
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r1 = this.pvs;
        boolean r2 = r1.ZsW;
        boolean r3 = r1.ea;
        if (r1.qh.get() == true) goto L8;
        this.pvs.ny.Wyp();
    L8:
        vA();
        this.pvs.dx.cR();
        this.pvs.dyT.IP();
        this.pvs.OT.set(true);
        if (this.pvs.Wyp.get() == false) goto L11;
        this.pvs.rCZ.set(true);
    L11:
        com.bytedance.sdk.openadsdk.utils.qh r4 = this.pvs.Ye;
        if (r4 == null) goto L14;
        r4.icD();
    L14:
        this.pvs.icD();
    }

    public abstract boolean sUS();

    public RFEndCardBackUpLayout so() {
        return new RFEndCardBackUpLayout(this.pvs.jhZ);
    }

    public void uc() {
    }

    public void vA() {
        this.Wyp.removeMessages(300);
    }

    public abstract void yiw();

    protected void zM() {
        if (this.pvs.Wyp.get() == false) goto L13;
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r0 = this.pvs;
        if (r0.yiw == true) goto L13;
        if (r0.rCZ.getAndSet(false) == false) goto L13;
        int r1 = this.pvs.so;
        if (r1 < 0) goto L11;
    L12:
        Message r2 = Message.obtain();
        r2.what = 700;
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r3 = this.pvs;
        r2.arg1 = r3.so;
        r3.SE.sendMessage(r2);
        goto L13
    L11:
        if (r1 == (-1)) goto L12;
    L13:
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r4 = this.pvs;
        if (r4.Mxy > 0) goto L16;
        return;
    L16:
        if (r4.OT.getAndSet(false) == false) goto L20;
        Message r5 = Message.obtain();
        r5.what = 900;
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r6 = this.pvs;
        r5.arg1 = r6.Mxy;
        r6.SE.sendMessage(r5);
        return;
    }
}
