package com.bytedance.sdk.openadsdk.activity;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.common.LandingPageLoadingLayout;
import com.bytedance.sdk.openadsdk.common.Mxy;
import com.bytedance.sdk.openadsdk.common.PangleViewStub;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeDialog;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.core.CvL;
import com.bytedance.sdk.openadsdk.core.Ju;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.core.widget.CornerIV;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.ShadowImageView;
import com.bytedance.sdk.openadsdk.core.widget.ShadowTextView;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.icD.qh;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.jlb;
import com.bytedance.sdk.openadsdk.utils.kj;
import com.bytedance.sdk.openadsdk.utils.so;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class TTVideoLandingPageLink2Activity extends TTVideoLandingPageActivity {
    final AtomicBoolean BSi;
    private Mxy Ca;
    final AtomicBoolean CjQ;
    private long Cwg;
    private com.bytedance.sdk.openadsdk.common.icD HWd;
    private View OyE;
    private LinearLayout Zm;
    TTAdDislikeToast ZsW;
    private boolean cGU;
    private LandingPageLoadingLayout cnN;
    TTAdDislikeDialog ea;
    private View joF;
    private boolean neB;
    private TextView qd;
    private TextView rW;
    private boolean thO;

    public TTVideoLandingPageLink2Activity() {
        this.CjQ = new AtomicBoolean(false);
        this.BSi = new AtomicBoolean(false);
    }

    private void IP() {
        LandingPageLoadingLayout r0 = this.cnN;
        if (r0 == null) goto L6;
        r0.icD();
        return;
    }

    static /* synthetic */ void Jd(TTVideoLandingPageLink2Activity r0) {
        r0.IP();
    }

    private void Ju() {
        com.bytedance.sdk.openadsdk.icD.vG.pvs(this.mnm, "landingpage_split_screen", "click_video", null);
    }

    static /* synthetic */ void Ju(TTVideoLandingPageLink2Activity r0) {
        r0.vA();
    }

    static /* synthetic */ View Mxy(TTVideoLandingPageLink2Activity r0) {
        return r0.joF;
    }

    static /* synthetic */ long NB(TTVideoLandingPageLink2Activity r2) {
        return r2.Cwg;
    }

    static /* synthetic */ boolean Wyp(TTVideoLandingPageLink2Activity r0) {
        return r0.neB;
    }

    private void bNS() {
        TTAdDislikeToast r0 = this.ZsW;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.pvs(TTAdDislikeToast.getDislikeTip());
    }

    static /* synthetic */ boolean icD(TTVideoLandingPageLink2Activity r0) {
        return r0.thO;
    }

    static /* synthetic */ boolean icD(TTVideoLandingPageLink2Activity r0, boolean r1) {
        r0.thO = r1;
        return r1;
    }

    static /* synthetic */ TextView kj(TTVideoLandingPageLink2Activity r0) {
        return r0.qd;
    }

    private void mnm() {
    L9:
        th = move-exception;
        ApmHelper.reportCustomError("initDislike error", "TTVideoLandingPageLink2Activity", th);
        return;
    L3:
        if (this.ea != null) goto L5;
        TTAdDislikeDialog r0 = new TTAdDislikeDialog(this.NB, this.mnm);     // Catch: Throwable -> L9
        this.ea = r0;     // Catch: Throwable -> L9
        r0.setDislikeSource("landing_page");     // Catch: Throwable -> L9
        this.ea.setCallback(new AnonymousClass6(this));     // Catch: Throwable -> L9
    L5:
        FrameLayout r1 = (FrameLayout) findViewById(R.id.content);     // Catch: Throwable -> L9
        r1.addView(this.ea);     // Catch: Throwable -> L9
        if (this.ZsW != null) goto L14;
        TTAdDislikeToast r2 = new TTAdDislikeToast(this.NB);     // Catch: Throwable -> L9
        this.ZsW = r2;     // Catch: Throwable -> L9
        r1.addView(r2);     // Catch: Throwable -> L9
        return;
    }

    static /* synthetic */ long pvs(TTVideoLandingPageLink2Activity r0, long r1) {
        r0.Cwg = r1;
        return r1;
    }

    static /* synthetic */ View pvs(TTVideoLandingPageLink2Activity r0) {
        return r0.OyE;
    }

    static /* synthetic */ boolean pvs(TTVideoLandingPageLink2Activity r0, boolean r1) {
        r0.neB = r1;
        return r1;
    }

    static /* synthetic */ void qh(TTVideoLandingPageLink2Activity r0) {
        r0.Ju();
    }

    static /* synthetic */ boolean sUS(TTVideoLandingPageLink2Activity r0) {
        return r0.cGU;
    }

    static /* synthetic */ LandingPageLoadingLayout so(TTVideoLandingPageLink2Activity r0) {
        return r0.cnN;
    }

    private void vA() {
        if (isFinishing() == true) goto L9;
        TTAdDislikeToast r0 = this.ZsW;
        if (r0 == null) goto L10;
        r0.pvs(TTAdDislikeToast.getDislikeSendTip());
        return;
    L10:
        return;
    }

    static /* synthetic */ LinearLayout vG(TTVideoLandingPageLink2Activity r0) {
        return r0.Zm;
    }

    static /* synthetic */ Mxy yiw(TTVideoLandingPageLink2Activity r0) {
        return r0.Ca;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity
    @SuppressLint({"ClickableViewAccessibility"})
    protected void Jd() {
        if (NB() == false) goto L14;
        super.Jd();
        NativeVideoTsView r0 = this.IP;
        if (r0 != null) goto L7;
        return;
    L7:
        if (r0.getNativeVideoController() == null) goto L9;
        this.IP.getNativeVideoController().pvs(false);
        ((com.bytedance.sdk.openadsdk.core.video.nativevideo.vG) this.IP.getNativeVideoController()).yiw(false);
        this.kj.setClickable(true);
        this.kj.setOnTouchListener(new AnonymousClass3(this));
    L9:
        this.IP.getNativeVideoController().pvs(new AnonymousClass4(this));
        return;
    L14:
        ImageView r1 = new ImageView(this);     // Catch: Exception -> L13
        r1.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));     // Catch: Exception -> L13
        r1.setScaleType(ImageView.ScaleType.FIT_CENTER);     // Catch: Exception -> L13
        com.bytedance.sdk.openadsdk.qh.vG.pvs().pvs(this.mnm.BSi().get(0), r1, this.mnm);     // Catch: Exception -> L13
        this.kj.setVisibility(0);     // Catch: Exception -> L13
        this.kj.removeAllViews();     // Catch: Exception -> L13
        this.kj.addView(r1);     // Catch: Exception -> L13
        r1.setOnClickListener(new AnonymousClass5(this));     // Catch: Exception -> L13
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity
    @SuppressLint({"ClickableViewAccessibility"})
    public void Mxy() {
        super.Mxy();
        cR r0 = this.mnm;
        if (r0 == null) goto L5;
        r0.sUS(true);
    L5:
        TextView r1 = this.rW;
        if (r1 == null) goto L9;
        r1.setText(icD());
        this.rW.setClickable(true);
        this.rW.setOnClickListener(this.sq);
        this.rW.setOnTouchListener(this.sq);
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity
    protected boolean NB() {
        int r0 = this.Ju;
        if (r0 != 5) goto L5;
        return true;
    L5:
        if (r0 != 15) goto L7;
        return true;
    L7:
        if (r0 == 50) goto L14;
        return false;
    L14:
        return true;
    }

    protected void kj() {
        if (isFinishing() == false) goto L6;
        return;
    L6:
        if (this.BSi.get() == false) goto L10;
        bNS();
        return;
    L10:
        if (this.ea != null) goto L12;
        mnm();
    L12:
        TTAdDislikeDialog r0 = this.ea;
        if (r0 == null) goto L16;
        r0.pvs();
        return;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        LandingPageLoadingLayout r0 = this.cnN;
        if (r0 == null) goto L6;
        r0.pvs();
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle r10) {
        super.onCreate(r10);
        if (Ju.NB() == false) goto L29;
        cR r11 = this.mnm;
        if (r11 == null) goto L29;
        SSWebView r0 = this.pvs;
        if (r0 == null) goto L29;
        com.bytedance.sdk.openadsdk.common.icD r12 = jlb.pvs(r11, r0, this.NB, this.jlb);
        this.HWd = r12;
        if (r12 == null) goto L12;
        r12.pvs("landingpage_split_screen");
    L12:
        this.cGU = mnm.Jd().ny();
        if (this.pvs.getWebView() != null) goto L15;
    L17:
        SSWebView r13 = this.pvs;
        final Context r2 = this.NB;
        final CvL r3 = this.Wyp;
        final String r4 = this.so;
        final com.bytedance.sdk.openadsdk.common.icD r5 = this.HWd;
        final qh r6 = this.od;
        final boolean r7 = true;
        r13.setWebViewClient(new AnonymousClass7(this, r2, r3, r4, r5, r6, r7));
        SSWebView r14 = this.pvs;
        final CvL r1 = this.Wyp;
        final qh r8 = this.od;
        final com.bytedance.sdk.openadsdk.common.icD r9 = this.HWd;
        r14.setWebChromeClient(new AnonymousClass8(this, r1, r8, r9));
        TextView r15 = (TextView) findViewById(kj.wS);
        if (r15 != null) goto L20;
    L22:
        long r16 = 10000;
        cR r17 = this.mnm;
        if (r17 != null) goto L25;
    L27:
        Ju.vG().postDelayed(new AnonymousClass9(this), r16);
        return;
    L25:
        if (r17.Mxy() == null) goto L27;
        r16 = this.mnm.Mxy().pvs() * 1000;
        goto L27
    L20:
        if (this.mnm.Mxy() == null) goto L22;
        r15.setText(this.mnm.Mxy().NB());
        goto L22
    L15:
        if (Build.VERSION.SDK_INT < 23) goto L17;
        a.a(this.pvs.getWebView(), new AnonymousClass1(this));
    L29:
        finish();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity, android.app.Activity
    protected void onDestroy() {
        IP();
        if (this.thO == false) goto L5;
    L11:
        super.onDestroy();
        return;
    L5:
        if (this.od == null) goto L11;
        if (this.pvs == null) goto L11;
        if (this.cnN.getVisibility() != 8) goto L11;
        this.od.pvs(this.pvs);
        goto L11
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity
    protected View pvs() {
        PAGLinearLayout r1 = new PAGLinearLayout(this);
        r1.setOrientation(1);
        r1.setBackgroundColor(-1);
        PAGFrameLayout r4 = new PAGFrameLayout(this);
        r1.addView(r4, new LinearLayout.LayoutParams(-1, Pj.icD(this, 220.0f)));
        View r5 = new PAGFrameLayout(this);
        r5.setId(kj.gSd);
        r4.addView(r5, new FrameLayout.LayoutParams(-1, -1));
        PAGLinearLayout r6 = new PAGLinearLayout(this);
        r6.setOrientation(0);
        r6.setPadding(0, Pj.icD(this, 20.0f), 0, 0);
        r4.addView(r6, new FrameLayout.LayoutParams(-1, -2));
        View r7 = new View(this);
        LinearLayout.LayoutParams r8 = new LinearLayout.LayoutParams(0, 0);
        r8.weight = 1.0f;
        r6.addView(r7, r8);
        ShadowTextView r9 = new ShadowTextView(this);
        r9.setId(520093713);
        r9.setGravity(17);
        r9.setText(uc.icD(this, "tt_reward_feedback"));
        r9.setTextColor(-1);
        r9.setTextSize(2, 14.0f);
        LinearLayout.LayoutParams r12 = new LinearLayout.LayoutParams(-2, Pj.icD(this, 28.0f));
        int r15 = Pj.icD(this, 16.0f);
        r12.rightMargin = r15;
        r12.leftMargin = r15;
        r6.addView(r9, r12);
        ShadowImageView r10 = new ShadowImageView(this);
        r10.setId(kj.qD);
        r10.setPadding(Pj.icD(this, 7.0f), Pj.icD(this, 7.0f), Pj.icD(this, 7.0f), Pj.icD(this, 7.0f));
        r10.setImageResource(uc.Jd(this, "tt_video_close_drawable"));
        LinearLayout.LayoutParams r11 = new LinearLayout.LayoutParams(Pj.icD(this, 28.0f), Pj.icD(this, 28.0f));
        r11.rightMargin = Pj.icD(this, 12.0f);
        r6.addView(r10, r11);
        PAGRelativeLayout r13 = new PAGRelativeLayout(this);
        r13.setVisibility(8);
        r13.setId(kj.od);
        LinearLayout.LayoutParams r14 = new LinearLayout.LayoutParams(-1, -2);
        r14.topMargin = Pj.icD(this, 10.0f);
        r1.addView(r13, r14);
        CornerIV r16 = new CornerIV(this);
        r16.setId(kj.OhP);
        r16.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        r16.setVisibility(8);
        RelativeLayout.LayoutParams r17 = new RelativeLayout.LayoutParams(Pj.icD(this, 44.0f), Pj.icD(this, 44.0f));
        r17.addRule(9);
        r17.leftMargin = Pj.icD(this, 5.0f);
        r13.addView(r16, r17);
        PAGTextView r18 = new PAGTextView(this);
        int r19 = kj.jhZ;
        r18.setId(r19);
        r18.setBackground(so.pvs(this, "tt_circle_solid_mian"));
        r18.setGravity(17);
        r18.setTextColor(-1);
        r18.setTextSize(2, 19.0f);
        r18.setTypeface(Typeface.DEFAULT_BOLD);
        RelativeLayout.LayoutParams r110 = new RelativeLayout.LayoutParams(Pj.icD(this, 44.0f), Pj.icD(this, 44.0f));
        r110.addRule(9);
        r110.leftMargin = Pj.icD(this, 5.0f);
        r13.addView(r18, r110);
        PAGTextView r3 = new PAGTextView(this);
        r3.setId(kj.SE);
        r3.setMaxLines(1);
        r3.setEllipsize(TextUtils.TruncateAt.END);
        r3.setTextColor(Color.parseColor("#e5000000"));
        r3.setTextSize(2, 12.0f);
        RelativeLayout.LayoutParams r20 = new RelativeLayout.LayoutParams(-2, -2);
        r20.addRule(15);
        r20.leftMargin = Pj.icD(this, 5.0f);
        r20.rightMargin = Pj.icD(this, 80.0f);
        r20.addRule(1, r19);
        r13.addView(r3, r20);
        PAGTextView r21 = new PAGTextView(this);
        r21.setId(kj.yWX);
        r21.setClickable(true);
        r21.setMaxLines(1);
        r21.setEllipsize(TextUtils.TruncateAt.END);
        r21.setFocusable(true);
        r21.setGravity(17);
        r21.setText(uc.icD(this, "tt_video_mobile_go_detail"));
        r21.setTextColor(-1);
        r21.setTextSize(2, 14.0f);
        r21.setPadding(Pj.icD(this, 2.0f), Pj.icD(this, 2.0f), Pj.icD(this, 2.0f), Pj.icD(this, 2.0f));
        r21.setBackground(so.pvs(this, "tt_ad_cover_btn_begin_bg"));
        RelativeLayout.LayoutParams r111 = new RelativeLayout.LayoutParams(Pj.icD(this, 90.0f), Pj.icD(this, 36.0f));
        r111.addRule(11);
        r111.addRule(15);
        r111.rightMargin = Pj.icD(this, 5.0f);
        r13.addView(r21, r111);
        PAGFrameLayout r22 = new PAGFrameLayout(this);
        r1.addView(r22, new LinearLayout.LayoutParams(-1, -1));
        View r23 = new SSWebView(this);
        r23.setId(kj.sq);
        FrameLayout.LayoutParams r112 = new FrameLayout.LayoutParams(-1, -1);
        r112.topMargin = Pj.icD(this, 2.0f);
        r22.addView(r23, r112);
        PAGRelativeLayout r24 = new PAGRelativeLayout(this);
        r24.setId(kj.ea);
        r24.setBackgroundColor(Color.parseColor("#F8F8F8"));
        r22.addView(r24, new FrameLayout.LayoutParams(-1, -1));
        View r25 = new LandingPageLoadingLayout(this);
        r25.setId(kj.ZsW);
        r24.addView(r25, new RelativeLayout.LayoutParams(-1, -1));
        PAGLinearLayout r26 = new PAGLinearLayout(this);
        r26.setId(kj.sP);
        r26.setOrientation(1);
        r26.setVisibility(8);
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(-1, -2);
        r2.addRule(13);
        r24.addView(r26, r2);
        TTRoundRectImageView r27 = new TTRoundRectImageView(this);
        r27.setId(kj.CjQ);
        LinearLayout.LayoutParams r28 = new LinearLayout.LayoutParams(Pj.icD(this, 80.0f), Pj.icD(this, 80.0f));
        r28.gravity = 17;
        r26.addView(r27, r28);
        PAGTextView r29 = new PAGTextView(this);
        r29.setId(kj.BSi);
        r29.setTextColor(Color.parseColor("#161823"));
        r29.setTextSize(0, Pj.icD(this, 24.0f));
        LinearLayout.LayoutParams r30 = new LinearLayout.LayoutParams(-2, -2);
        r30.gravity = 17;
        r30.topMargin = Pj.icD(this, 12.0f);
        r26.addView(r29, r30);
        PAGTextView r31 = new PAGTextView(this);
        r31.setId(kj.cnN);
        r31.setTextColor(Color.parseColor("#80161823"));
        r31.setTextSize(0, Pj.icD(this, 16.0f));
        r31.setTextAlignment(4);
        LinearLayout.LayoutParams r32 = new LinearLayout.LayoutParams(-2, -2);
        r32.gravity = 17;
        int r113 = Pj.icD(this, 60.0f);
        r32.rightMargin = r113;
        r32.leftMargin = r113;
        r32.topMargin = Pj.icD(this, 8.0f);
        r26.addView(r31, r32);
        PAGTextView r33 = new PAGTextView(this);
        r33.setId(kj.OyE);
        r33.setGravity(17);
        r33.setTextColor(-1);
        r33.setText(uc.icD(this, "tt_video_mobile_go_detail"));
        r33.setBackground(so.pvs(this, "tt_reward_video_download_btn_bg"));
        LinearLayout.LayoutParams r34 = new LinearLayout.LayoutParams(Pj.icD(this, 255.0f), Pj.icD(this, 44.0f));
        r34.gravity = 17;
        r34.topMargin = Pj.icD(this, 32.0f);
        r26.addView(r33, r34);
        View r35 = new PAGLogoView(this);
        r35.setId(kj.joF);
        RelativeLayout.LayoutParams r36 = new RelativeLayout.LayoutParams(-2, Pj.icD(this, 14.0f));
        r36.addRule(12);
        r36.leftMargin = Pj.icD(this, 16.0f);
        r36.bottomMargin = Pj.icD(this, 20.0f);
        r24.addView(r35, r36);
        View r37 = new PangleViewStub(this, new AnonymousClass10(this));
        r37.setId(kj.thO);
        FrameLayout.LayoutParams r38 = new FrameLayout.LayoutParams(-1, Pj.icD(this, 48.0f));
        r38.gravity = 81;
        r22.addView(r37, r38);
        View r39 = new PangleViewStub(this, new AnonymousClass11(this));
        r39.setId(kj.qd);
        FrameLayout.LayoutParams r40 = new FrameLayout.LayoutParams(-1, Pj.icD(this, 44.0f));
        r40.gravity = 80;
        r22.addView(r39, r40);
        return r1;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity
    @SuppressLint({"ClickableViewAccessibility"})
    protected void vG() {
        super.vG();
        TextView r0 = (TextView) findViewById(520093713);
        if (r0 == null) goto L5;
        r0.setText(uc.pvs(mnm.pvs(), "tt_reward_feedback"));
        r0.setOnClickListener(new AnonymousClass12(this));
    L5:
        this.qd = (TextView) findViewById(520093714);
        this.cnN = (LandingPageLoadingLayout) findViewById(kj.ZsW);
        this.OyE = findViewById(kj.ea);
        this.joF = findViewById(kj.sP);
        TextView r1 = (TextView) findViewById(kj.BSi);
        TextView r2 = (TextView) findViewById(kj.cnN);
        TTRoundRectImageView r3 = (TTRoundRectImageView) findViewById(kj.CjQ);
        this.rW = (TextView) findViewById(kj.OyE);
        if (this.mnm.ea() != null) goto L8;
    L10:
        r1.setText(this.mnm.OhP());
        r2.setText(this.mnm.rW());
        findViewById(kj.joF).setOnClickListener(new AnonymousClass13(this));
        SSWebView r4 = this.pvs;
        if (r4 != null) goto L13;
    L15:
        boolean r5 = mnm.Jd().ny();
        this.cGU = r5;
        if (r5 == false) goto L21;
        ((PangleViewStub) findViewById(kj.qd)).setVisibility(0);
        LinearLayout r6 = (LinearLayout) findViewById(kj.tQ);
        this.Zm = r6;
        r6.setVisibility(8);
        this.Ca = new Mxy(this, this.Zm, this.pvs, this.mnm, "landingpage_split_screen");
        if (this.pvs.getWebView() == null) goto L24;
        WebView r7 = this.pvs.getWebView();
        View.OnTouchListener r8 = new AnonymousClass14(this);
    L23:
        r7.setOnTouchListener(r8);
    L24:
        LandingPageLoadingLayout r9 = this.cnN;
        if (r9 == null) goto L28;
        r9.pvs(this.mnm, this.jlb);
        return;
    L28:
        return;
    L21:
        if (this.pvs.getWebView() == null) goto L24;
        r7 = this.pvs.getWebView();
        r8 = new AnonymousClass2(this);
        goto L23
    L13:
        if (r4.getWebView() == null) goto L15;
        jlb.pvs(this.mnm, this.pvs);
        goto L15
    L8:
        if (TextUtils.isEmpty(this.mnm.ea().pvs()) == true) goto L10;
        com.bytedance.sdk.openadsdk.qh.vG.pvs().pvs(this.mnm.ea(), r3, this.mnm);
        goto L10
    }
}
