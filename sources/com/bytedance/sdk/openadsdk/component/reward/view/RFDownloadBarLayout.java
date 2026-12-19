package com.bytedance.sdk.openadsdk.component.reward.view;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.icD.yiw;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.widget.TTRatingBar2;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.jlb;
import com.bytedance.sdk.openadsdk.utils.kj;
import com.bytedance.sdk.openadsdk.utils.so;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class RFDownloadBarLayout extends PAGRelativeLayout {
    private TTRoundRectImageView Jd;
    private TextView NB;
    private TextView icD;
    private TTRatingBar2 pvs;
    private boolean sUS;
    private TextView so;
    private TextView vG;
    private com.bytedance.sdk.openadsdk.component.reward.pvs.pvs yiw;

    public RFDownloadBarLayout(@NonNull Context r1) {
        super(r1);
        setVisibility(8);
    }

    private static TextView Jd(Context r4) {
        PAGTextView r0 = new PAGTextView(r4);
        r0.setGravity(17);
        r0.setEllipsize(TextUtils.TruncateAt.END);
        r0.setLines(1);
        r0.setTextColor(-1);
        r0.setTextSize(2, 14.0f);
        r0.setBackground(so.pvs(r4, "tt_reward_video_download_btn_bg"));
        r0.setId(520093705);
        r0.setPadding(Pj.icD(r4, 10.0f), 0, Pj.icD(r4, 10.0f), 0);
        r0.setText(uc.icD(r4, "tt_video_mobile_go_detail"));
        return r0;
    }

    private void Jd() {
        Context r0 = getContext();
        TTRoundRectImageView r1 = pvs(r0);
        this.Jd = r1;
        addView(r1);
        PAGLinearLayout r2 = new PAGLinearLayout(r0);
        r2.setOrientation(1);
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-2, -1);
        int r5 = kj.icD;
        r3.addRule(1, r5);
        r3.addRule(17, r5);
        addView(r2, r3);
        TextView r4 = icD(r0);
        this.NB = r4;
        r4.setMaxWidth(Pj.icD(r0, 176.0f));
        r2.addView(this.NB);
        PAGLinearLayout r6 = new PAGLinearLayout(r0);
        r6.setGravity(16);
        r6.setOrientation(0);
        LinearLayout.LayoutParams r7 = new LinearLayout.LayoutParams(-2, -2);
        r7.leftMargin = Pj.icD(r0, 14.0f);
        r7.topMargin = Pj.icD(r0, 10.0f);
        r2.addView(r6, r7);
        TTRatingBar2 r8 = pvs(r0, 17);
        this.pvs = r8;
        r6.addView(r8);
        TextView r9 = vG(r0);
        this.icD = r9;
        r6.addView(r9);
    }

    private void NB() {
        Context r0 = getContext();
        TTRoundRectImageView r1 = pvs(r0);
        this.Jd = r1;
        RelativeLayout.LayoutParams r2 = (RelativeLayout.LayoutParams) r1.getLayoutParams();
        int r3 = Pj.icD(r0, 52.0f);
        r2.height = r3;
        r2.width = r3;
        addView(this.Jd);
        PAGLinearLayout r4 = new PAGLinearLayout(r0);
        r4.setGravity(17);
        int r5 = kj.sUS;
        r4.setId(r5);
        RelativeLayout.LayoutParams r6 = new RelativeLayout.LayoutParams(Pj.icD(r0, 100.0f), Pj.icD(r0, 45.0f));
        r6.addRule(11);
        r6.addRule(21);
        r6.addRule(15);
        r6.rightMargin = Pj.icD(r0, 15.0f);
        addView(r4, r6);
        this.vG = Jd(r0);
        LinearLayout.LayoutParams r7 = new LinearLayout.LayoutParams(-1, Pj.icD(r0, 41.0f));
        r7.bottomMargin = Pj.icD(r0, 3.0f);
        r4.addView(this.vG, r7);
        PAGLinearLayout r8 = new PAGLinearLayout(r0);
        r8.setGravity(16);
        r8.setOrientation(1);
        RelativeLayout.LayoutParams r9 = new RelativeLayout.LayoutParams(-2, -1);
        r9.addRule(0, r5);
        r9.addRule(1, kj.icD);
        addView(r8, r9);
        TextView r10 = icD(r0);
        this.NB = r10;
        r10.setTextColor(Color.parseColor("#222222"));
        this.NB.setTextSize(2, 16.0f);
        LinearLayout.LayoutParams r11 = (LinearLayout.LayoutParams) this.NB.getLayoutParams();
        r11.width = -1;
        r11.height = Pj.icD(r0, 22.0f);
        r11.leftMargin = Pj.icD(r0, 10.0f);
        r8.addView(this.NB);
        PAGTextView r12 = new PAGTextView(r0);
        this.so = r12;
        r12.setEllipsize(TextUtils.TruncateAt.END);
        this.so.setSingleLine(true);
        this.so.setTextColor(Color.parseColor("#4A4A4A"));
        this.so.setTextSize(2, 14.0f);
        this.so.setId(kj.yiw);
        LinearLayout.LayoutParams r13 = new LinearLayout.LayoutParams(-1, Pj.icD(r0, 16.0f));
        r13.leftMargin = Pj.icD(r0, 10.0f);
        r13.topMargin = Pj.icD(r0, 5.0f);
        r8.addView(this.so, r13);
    }

    private String getCnOrEnBtnText() {
        if (this.yiw.icD.jhZ() == 4) goto L6;
        return "View";
    L6:
        return "Install";
    }

    private static TextView icD(Context r4) {
        PAGTextView r0 = new PAGTextView(r4);
        r0.setEllipsize(TextUtils.TruncateAt.END);
        r0.setGravity(16);
        r0.setSingleLine(true);
        r0.setTextColor(-1);
        r0.setTextSize(2, 17.0f);
        r0.setId(kj.vG);
        LinearLayout.LayoutParams r1 = new LinearLayout.LayoutParams(-2, Pj.icD(r4, 27.0f));
        r1.leftMargin = Pj.icD(r4, 14.0f);
        r0.setLayoutParams(r1);
        return r0;
    }

    static /* synthetic */ TTRoundRectImageView icD(RFDownloadBarLayout r0) {
        return r0.Jd;
    }

    static /* synthetic */ TextView pvs(RFDownloadBarLayout r0) {
        return r0.vG;
    }

    private static TTRatingBar2 pvs(Context r3, int r4) {
        TTRatingBar2 r0 = new TTRatingBar2(r3);
        r0.setId(kj.NB);
        LinearLayout.LayoutParams r1 = new LinearLayout.LayoutParams(-2, Pj.icD(r3, 14.0f));
        r1.gravity = r4;
        r0.setLayoutParams(r1);
        return r0;
    }

    private static TTRoundRectImageView pvs(Context r4) {
        TTRoundRectImageView r0 = new TTRoundRectImageView(r4);
        r0.setBackgroundColor(0);
        r0.setId(kj.icD);
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(Pj.icD(r4, 69.0f), Pj.icD(r4, 69.0f));
        r1.addRule(20);
        r1.addRule(9);
        r1.addRule(15);
        r0.setLayoutParams(r1);
        return r0;
    }

    private void pvs(final int r8, final String r9, final String r10) {
        final String r2 = "load_vast_icon_fail";
        com.bytedance.sdk.openadsdk.icD.vG.pvs(new AnonymousClass3(this, r2, r8, r9, r10));
    }

    static /* synthetic */ void pvs(RFDownloadBarLayout r0, int r1, String r2, String r3) {
        r0.pvs(r1, r2, r3);
    }

    private void sUS() {
        Context r0 = getContext();
        TTRoundRectImageView r1 = pvs(r0);
        this.Jd = r1;
        RelativeLayout.LayoutParams r2 = (RelativeLayout.LayoutParams) r1.getLayoutParams();
        int r3 = Pj.icD(r0, 52.0f);
        r2.height = r3;
        r2.width = r3;
        addView(this.Jd);
        PAGLinearLayout r4 = new PAGLinearLayout(r0);
        int r5 = kj.sUS;
        r4.setId(r5);
        RelativeLayout.LayoutParams r6 = new RelativeLayout.LayoutParams(Pj.icD(r0, 76.0f), Pj.icD(r0, 45.0f));
        r6.addRule(11);
        r6.addRule(21);
        r6.addRule(15);
        r6.rightMargin = Pj.icD(r0, 15.0f);
        int[] r7 = {Color.parseColor("#0070FF")};
        com.bytedance.sdk.openadsdk.core.widget.vG.pvs(r4, new com.bytedance.sdk.openadsdk.core.widget.vG.pvs().pvs(r7[0]).icD(Color.parseColor("#80000000")).pvs(r7).vG(Pj.icD(r0, 17.0f)).Jd(0).NB(Pj.icD(r0, 3.0f)));
        addView(r4, r6);
        this.vG = Jd(r0);
        LinearLayout.LayoutParams r8 = new LinearLayout.LayoutParams(-1, -1);
        r8.bottomMargin = Pj.icD(r0, 3.0f);
        r4.addView(this.vG, r8);
        PAGLinearLayout r9 = new PAGLinearLayout(r0);
        r9.setGravity(16);
        r9.setOrientation(1);
        RelativeLayout.LayoutParams r10 = new RelativeLayout.LayoutParams(-2, -1);
        r10.addRule(16, r5);
        r10.addRule(0, r5);
        int r11 = kj.icD;
        r10.addRule(1, r11);
        r10.addRule(17, r11);
        addView(r9, r10);
        TextView r12 = icD(r0);
        this.NB = r12;
        r12.setTextColor(Color.parseColor("#222222"));
        this.NB.setTextSize(2, 16.0f);
        LinearLayout.LayoutParams r13 = (LinearLayout.LayoutParams) this.NB.getLayoutParams();
        r13.width = -1;
        r13.height = Pj.icD(r0, 22.0f);
        r13.leftMargin = Pj.icD(r0, 10.0f);
        r9.addView(this.NB);
        PAGLinearLayout r14 = new PAGLinearLayout(r0);
        r14.setGravity(16);
        r14.setOrientation(0);
        LinearLayout.LayoutParams r15 = new LinearLayout.LayoutParams(-2, -2);
        r15.leftMargin = Pj.icD(r0, 14.0f);
        r15.topMargin = Pj.icD(r0, 5.0f);
        r9.addView(r14, r15);
        TTRatingBar2 r16 = pvs(r0, -1);
        this.pvs = r16;
        ((LinearLayout.LayoutParams) r16.getLayoutParams()).height = Pj.icD(r0, 12.0f);
        r14.addView(this.pvs);
        TextView r17 = vG(r0);
        this.icD = r17;
        r17.setTextColor(Color.parseColor("#4A4A4A"));
        this.icD.setTextSize(2, 14.0f);
        this.icD.setMaxWidth(Pj.icD(r0, 83.0f));
        ((LinearLayout.LayoutParams) this.icD.getLayoutParams()).height = Pj.icD(r0, 20.0f);
        r14.addView(this.icD);
    }

    private static TextView vG(Context r3) {
        PAGTextView r0 = new PAGTextView(r3);
        r0.setEllipsize(TextUtils.TruncateAt.END);
        r0.setSingleLine(true);
        r0.setTextColor(-1);
        r0.setTextSize(2, 13.0f);
        r0.setId(kj.Jd);
        r0.setMaxWidth(Pj.icD(r3, 72.0f));
        r0.setText(uc.icD(r3, "tt_comment_num"));
        LinearLayout.LayoutParams r1 = new LinearLayout.LayoutParams(-2, -2);
        r1.leftMargin = Pj.icD(r3, 10.0f);
        r0.setLayoutParams(r1);
        return r0;
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.component.reward.pvs.pvs vG(RFDownloadBarLayout r0) {
        return r0.yiw;
    }

    private void vG() {
        this.sUS = true;
        Context r1 = getContext();
        int r2 = this.yiw.icD.ae();
        if (r2 == 1) goto L10;
        if (r2 != 3) goto L6;
        sUS();
    L12:
        if (this.vG != null) goto L14;
        this.vG = (TextView) this.yiw.qD.findViewById(520093705);
    L14:
        final cR r3 = this.yiw.icD;
        TextView r4 = this.vG;
        if (r4 == null) goto L29;
        r4.addOnLayoutChangeListener(new AnonymousClass1(this));
        if (r3.SJ() == true) goto L19;
        TextView r5 = this.vG;
        if (r3.ae() != 3) goto L26;
        String r6 = getButtonTextForNewStyleBar();
    L27:
        r5.setText(r6);
        goto L29
    L26:
        r6 = r3.Cwg();
        goto L27
    L19:
        if (r3.ig() == null) goto L29;
        if (TextUtils.isEmpty(r3.ig().sUS()) == false) goto L29;
        Pj.pvs(this.vG, 8);
    L29:
        if (this.Jd == null) goto L43;
        if (r3.ea() == null) goto L43;
        if (TextUtils.isEmpty(r3.ea().pvs()) == true) goto L43;
        final String r7 = r3.ea().pvs();
        if (r3.SJ() == false) goto L41;
        com.bytedance.sdk.openadsdk.sUS.Jd.pvs(r3.ea()).vG(2).pvs(new com.bytedance.sdk.openadsdk.sUS.icD(r3, r3.ea().pvs(), new AnonymousClass2(this, r3, r7)));
        if (r3.ig() == null) goto L43;
        if (r3.ig().icD() == null) goto L43;
        r3.ig().icD().icD(0);
        goto L43
    L41:
        com.bytedance.sdk.openadsdk.qh.vG.pvs().pvs(r3.ea(), this.Jd, r3);
    L43:
        if (this.NB != null) goto L45;
    L53:
        TextView r8 = this.icD;
        if (r8 == null) goto L57;
        Pj.pvs(r8, r3, this.yiw.jhZ, "tt_comment_num");
    L57:
        if (this.yiw.cnN != 1) goto L61;
        TextView r9 = this.NB;
        if (r9 == null) goto L65;
        float r10 = 153.0f;
    L64:
        r9.setMaxWidth(Pj.icD(r1, r10));
    L65:
        TTRatingBar2 r11 = this.pvs;
        if (r11 == null) goto L69;
        Pj.pvs(null, r11, r3);
    L69:
        if (r3.SJ() == false) goto L74;
        TextView r12 = this.so;
        if (r12 == null) goto L74;
        r12.setText(r3.rW());
    L74:
        if (this.yiw.cnN == 2) goto L76;
    L78:
        icD();
        return;
    L76:
        if (r3.ae() != 1) goto L78;
        RelativeLayout.LayoutParams r0 = (RelativeLayout.LayoutParams) this.vG.getLayoutParams();
        r0.height = Pj.icD(this.yiw.jhZ, 55.0f);
        r0.topMargin = Pj.icD(this.yiw.jhZ, 20.0f);
        this.vG.setLayoutParams(r0);
        FrameLayout.LayoutParams r13 = (FrameLayout.LayoutParams) getLayoutParams();
        r13.bottomMargin = Pj.icD(this.yiw.jhZ, 12.0f);
        setLayoutParams(r13);
        goto L78
    L61:
        r9 = this.NB;
        if (r9 == null) goto L65;
        r10 = 404.0f;
        goto L64
    L45:
        if (this.yiw.cnN == 1) goto L47;
    L51:
        TextView r14 = this.NB;
        String r15 = r3.qd();
    L52:
        r14.setText(r15);
        goto L53
    L47:
        if (r3.Ca() == null) goto L51;
        if (TextUtils.isEmpty(r3.Ca().icD()) == true) goto L51;
        r14 = this.NB;
        r15 = r3.Ca().icD();
        goto L52
    L6:
        if (r2 == 5) goto L8;
        yiw();
        goto L12
    L8:
        NB();
        goto L12
    L10:
        Jd();
        goto L12
    }

    private void yiw() {
        Context r0 = getContext();
        TTRoundRectImageView r1 = pvs(r0);
        this.Jd = r1;
        addView(r1);
        TextView r2 = Jd(r0);
        this.vG = r2;
        r2.setBackground(so.pvs(r0, "tt_download_corner_bg"));
        this.vG.setMaxWidth(Pj.icD(r0, 105.0f));
        this.vG.setText(uc.icD(r0, "tt_video_download_apk"));
        this.vG.setTextSize(2, 17.0f);
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-2, Pj.icD(r0, 36.0f));
        r3.addRule(21);
        r3.addRule(11);
        r3.addRule(15);
        r3.rightMargin = Pj.icD(r0, 15.0f);
        addView(this.vG, r3);
        PAGLinearLayout r4 = new PAGLinearLayout(r0);
        r4.setGravity(16);
        r4.setOrientation(1);
        RelativeLayout.LayoutParams r6 = new RelativeLayout.LayoutParams(-2, -1);
        r6.addRule(0, this.vG.getId());
        r6.addRule(16, this.vG.getId());
        r6.addRule(1, this.Jd.getId());
        r6.addRule(17, this.Jd.getId());
        addView(r4, r6);
        TextView r5 = icD(r0);
        this.NB = r5;
        r5.setTextColor(-16777216);
        r4.addView(this.NB);
        PAGLinearLayout r7 = new PAGLinearLayout(r0);
        LinearLayout.LayoutParams r8 = new LinearLayout.LayoutParams(-2, -2);
        r8.leftMargin = Pj.icD(r0, 14.0f);
        r8.topMargin = Pj.icD(r0, 5.0f);
        r4.addView(r7, r8);
        r7.setGravity(16);
        r7.setOrientation(0);
        TTRatingBar2 r9 = pvs(r0, 17);
        this.pvs = r9;
        r7.addView(r9);
        TextView r10 = vG(r0);
        this.icD = r10;
        r10.setTextColor(Color.parseColor("#4A4A4A"));
        this.icD.setTextSize(2, 11.0f);
        r7.addView(this.icD);
    }

    protected String getButtonTextForNewStyleBar() {
        String r0 = jlb.yiw(this.yiw.jhZ);
        if (r0 != null) goto L34;
        r0 = "";
    L34:
        boolean r1 = r0.equals(Locale.ENGLISH.getLanguage());     // Catch: Throwable -> L7
    L9:
        if (TextUtils.isEmpty(this.yiw.icD.Cwg()) == true) goto L11;
        String r2 = this.yiw.icD.Cwg();
        if (r2 != null) goto L17;
    L22:
        if (r2 != null) goto L24;
    L29:
        if (r1 == true) goto L31;
    L33:
        return r2;
    L31:
        if (jlb.sUS(r2) == true) goto L33;
        LinearLayout.LayoutParams r3 = (LinearLayout.LayoutParams) this.vG.getLayoutParams();
        r3.bottomMargin = Pj.icD(this.yiw.jhZ, 4.0f);
        this.vG.setLayoutParams(r3);
        goto L33
    L24:
        if (jlb.sUS(r2) == true) goto L29;
        if (r2.length() <= 7) goto L29;
        if (r1 == false) goto L29;
    L21:
        r2 = getCnOrEnBtnText();
        goto L29
    L17:
        if (jlb.sUS(r2) == false) goto L22;
        if (r2.length() <= 2) goto L22;
        if (r1 == false) goto L29;
    L11:
        if (this.yiw.icD.jhZ() == 4) goto L13;
        r2 = "View";
        goto L29
    L13:
        r2 = "Install";
    L7:
        r1 = false;
        goto L9
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void icD() {
        final com.bytedance.sdk.openadsdk.core.icD.NB r0 = this.yiw.Gp.NB();
        final com.bytedance.sdk.openadsdk.core.icD.icD r1 = this.yiw.Gp.Jd();
        final cR r2 = this.yiw.icD;
        if (r2.gA() != null) goto L6;
        return;
    L6:
        if (r2.ae() == 5) goto L14;
        if (this.vG == null) goto L14;
        if (r2.gA().NB == false) goto L12;
        this.vG.setOnClickListener(r0);
        this.vG.setOnTouchListener(r0);
        goto L14
    L12:
        this.vG.setOnClickListener(r1);
    L14:
        if (r2.ae() != 1) goto L22;
        if (r2.gA().pvs == false) goto L19;
        Pj.pvs(this, r0, "TTBaseVideoActivity#mRlDownloadBar");
        Pj.pvs(this, r0, "TTBaseVideoActivity#mRlDownloadBar");
        this.NB.setOnClickListener(r0);
        this.NB.setOnTouchListener(r0);
        this.icD.setOnClickListener(r0);
        this.icD.setOnTouchListener(r0);
        this.pvs.setOnClickListener(r0);
        this.pvs.setOnTouchListener(r0);
        this.Jd.setOnClickListener(r0);
        this.Jd.setOnTouchListener(r0);
        return;
    L19:
        Pj.pvs(this, r1, "TTBaseVideoActivity#mRlDownloadBar");
        this.NB.setOnClickListener(r1);
        this.icD.setOnClickListener(r1);
        this.pvs.setOnClickListener(r1);
        this.Jd.setOnClickListener(r1);
        return;
    L22:
        if (r2.ae() != 5) goto L60;
        final String r4 = "VAST_ICON";
        if (r2.gA().NB == false) goto L42;
        final com.bytedance.sdk.openadsdk.core.yiw.pvs r3 = r2.ig();
        final String r5 = "VAST_ACTION_BUTTON";
        yiw r6 = new AnonymousClass4(this, r5, r3, r0);
        final com.bytedance.sdk.openadsdk.core.yiw.pvs r7 = r2.ig();
        yiw r8 = new AnonymousClass5(this, r4, r7, r0);
        TextView r9 = this.vG;
        if (r9 == null) goto L28;
        r9.setOnClickListener(r6);
        this.vG.setOnTouchListener(r6);
    L28:
        TTRoundRectImageView r10 = this.Jd;
        if (r10 == null) goto L31;
        r10.setOnClickListener(r8);
        this.Jd.setOnTouchListener(r8);
    L31:
        TextView r11 = this.NB;
        if (r11 != null) goto L34;
    L36:
        TextView r12 = this.so;
        if (r12 != null) goto L39;
        return;
    L39:
        if (TextUtils.isEmpty(r12.getText()) == true) goto L66;
        this.so.setOnClickListener(r6);
        this.so.setOnTouchListener(r6);
        return;
    L66:
        return;
    L34:
        if (TextUtils.isEmpty(r11.getText()) == true) goto L36;
        this.NB.setOnClickListener(r6);
        this.NB.setOnTouchListener(r6);
        goto L36
    L42:
        View.OnClickListener r13 = new AnonymousClass6(this, r1, r2);
        TextView r14 = this.vG;
        if (r14 == null) goto L45;
        r14.setOnClickListener(r13);
    L45:
        TextView r15 = this.NB;
        if (r15 != null) goto L48;
    L50:
        TextView r16 = this.so;
        if (r16 != null) goto L53;
    L55:
        TTRoundRectImageView r17 = this.Jd;
        if (r17 == null) goto L67;
        r17.setTag(570425345, "VAST_ICON");
        this.Jd.setOnClickListener(r1);
        return;
    L67:
        return;
    L53:
        if (TextUtils.isEmpty(r16.getText()) == true) goto L55;
        this.so.setOnClickListener(r13);
        goto L55
    L48:
        if (TextUtils.isEmpty(r15.getText()) == true) goto L50;
        this.NB.setOnClickListener(r13);
        goto L50
    L60:
        if (r2.gA().vG == false) goto L63;
        Pj.pvs(this, r0, "TTBaseVideoActivity#mRlDownloadBar");
        Pj.pvs(this, r0, "TTBaseVideoActivity#mRlDownloadBar");
        return;
    L63:
        Pj.pvs(this, r1, "TTBaseVideoActivity#mRlDownloadBar");
    }

    public void pvs() {
        Keyframe r0 = Keyframe.ofFloat(0.0f, 0.0f);
        Keyframe r1 = Keyframe.ofFloat(0.65f, 1.0f);
        Keyframe r3 = Keyframe.ofFloat(0.765f, 0.9f);
        Keyframe r4 = Keyframe.ofFloat(0.88f, 1.0f);
        Keyframe r5 = Keyframe.ofFloat(0.95f, 0.95f);
        Keyframe r2 = Keyframe.ofFloat(1.0f, 1.0f);
        ObjectAnimator r6 = ObjectAnimator.ofPropertyValuesHolder(this, new PropertyValuesHolder[]{PropertyValuesHolder.ofKeyframe("scaleX", new Keyframe[]{r0, r1, r3, r4, r5, r2}), PropertyValuesHolder.ofKeyframe("scaleY", new Keyframe[]{r0, r1, r3, r4, r5, r2})});
        r6.setDuration(1000);
        r6.start();
    }

    public void pvs(com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r2) {
        this.yiw = r2;
        if (r2.icD.ae() != 1) goto L6;
        vG();
        return;
    }

    @Override // android.view.View
    public void setVisibility(int r1) {
        super.setVisibility(r1);
        if (r1 == 0) goto L5;
        return;
    L5:
        if (this.sUS == true) goto L9;
        vG();
        return;
    }
}
