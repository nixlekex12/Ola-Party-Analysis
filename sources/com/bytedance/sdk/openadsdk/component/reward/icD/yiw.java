package com.bytedance.sdk.openadsdk.component.reward.icD;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.component.reward.view.RatioImageView;
import com.bytedance.sdk.openadsdk.component.reward.view.RewardFullBaseLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.bNS;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.model.rCZ;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.TTRatingBar2;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.jlb;
import com.bytedance.sdk.openadsdk.utils.kj;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class yiw extends icD {
    private String CvL;
    private PAGTextView OT;
    private PAGTextView ZhG;
    private boolean bNS;
    private RatioImageView cR;
    private PAGRelativeLayout dX;
    private PAGLogoView dyT;
    private final int mnm;
    private TTRatingBar2 ny;
    private PAGTextView rCZ;
    private PAGTextView uc;
    private View vA;
    private TTRoundRectImageView zM;

    public yiw(com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r2) {
        super(r2);
        this.CvL = "fullscreen_interstitial_ad";
        this.mnm = this.icD.Ye();
        if (this.pvs.cnN != 2) goto L5;
        boolean r3 = true;
    L6:
        this.bNS = r3;
        return;
    L5:
        r3 = false;
        goto L6
    }

    private View Jd(Context r17) {
        PAGRelativeLayout r2 = new PAGRelativeLayout(r17);
        r2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        PAGRelativeLayout r3 = new PAGRelativeLayout(r17);
        int r5 = kj.FN;
        r3.setId(r5);
        RelativeLayout.LayoutParams r6 = new RelativeLayout.LayoutParams(-1, pvs(70.0f));
        r6.topMargin = pvs(45.0f);
        r6.leftMargin = pvs(20.0f);
        r6.rightMargin = pvs(20.0f);
        r3.setLayoutParams(r6);
        TTRoundRectImageView r7 = new TTRoundRectImageView(r17);
        this.zM = r7;
        int r8 = kj.EFw;
        r7.setId(r8);
        RelativeLayout.LayoutParams r9 = new RelativeLayout.LayoutParams(pvs(65.0f), pvs(65.0f));
        r9.addRule(9);
        r9.addRule(15);
        this.zM.setBackgroundColor(0);
        this.zM.setLayoutParams(r9);
        PAGLinearLayout r10 = new PAGLinearLayout(r17);
        RelativeLayout.LayoutParams r11 = new RelativeLayout.LayoutParams(-2, -1);
        r11.addRule(1, r8);
        r10.setGravity(16);
        r10.setOrientation(1);
        r10.setLayoutParams(r11);
        this.uc = new PAGTextView(r17);
        LinearLayout.LayoutParams r12 = new LinearLayout.LayoutParams(-2, pvs(27.0f));
        r12.leftMargin = pvs(14.0f);
        this.uc.setEllipsize(TextUtils.TruncateAt.END);
        this.uc.setGravity(16);
        this.uc.setMaxWidth(pvs(176.0f));
        this.uc.setSingleLine(true);
        this.uc.setTextColor(Color.parseColor("#ffffffff"));
        this.uc.setTextSize(17.0f);
        this.uc.setLayoutParams(r12);
        PAGLinearLayout r13 = new PAGLinearLayout(r17);
        LinearLayout.LayoutParams r14 = new LinearLayout.LayoutParams(-2, -2);
        r14.topMargin = pvs(10.0f);
        r13.setGravity(16);
        r13.setOrientation(0);
        r13.setLayoutParams(r14);
        this.ny = new TTRatingBar2(r17, null);
        LinearLayout.LayoutParams r4 = new LinearLayout.LayoutParams(-2, -2);
        r4.leftMargin = pvs(14.0f);
        r4.gravity = 17;
        this.ny.setLayoutParams(r4);
        this.OT = new PAGTextView(r17);
        LinearLayout.LayoutParams r15 = new LinearLayout.LayoutParams(-2, -2);
        r15.leftMargin = pvs(10.0f);
        this.OT.setEllipsize(TextUtils.TruncateAt.END);
        this.OT.setMaxWidth(pvs(170.0f));
        this.OT.setSingleLine(true);
        this.OT.setText(uc.pvs(r17, "tt_comment_num"));
        this.OT.setTextColor(Color.parseColor("#ffffffff"));
        this.OT.setTextSize(13.0f);
        RatioImageView r16 = new RatioImageView(r17);
        this.cR = r16;
        int r18 = kj.AEt;
        r16.setId(r18);
        RelativeLayout.LayoutParams r19 = new RelativeLayout.LayoutParams(-1, -2);
        r19.topMargin = pvs(31.0f);
        r19.addRule(3, r5);
        this.cR.setScaleType(ImageView.ScaleType.FIT_XY);
        this.cR.setLayoutParams(r19);
        PAGLogoView r20 = new PAGLogoView(r17);
        this.dyT = r20;
        r20.setId(520093757);
        RelativeLayout.LayoutParams r21 = new RelativeLayout.LayoutParams(-2, pvs(14.0f));
        r21.addRule(8, r18);
        r21.leftMargin = pvs(5.0f);
        r21.bottomMargin = pvs(5.0f);
        this.dyT.setGravity(17);
        this.dyT.setPadding(pvs(2.0f), 0, 0, 0);
        this.dyT.setLayoutParams(r21);
        PAGTextView r22 = new PAGTextView(r17);
        this.rCZ = r22;
        int r23 = kj.mRq;
        r22.setId(r23);
        RelativeLayout.LayoutParams r24 = new RelativeLayout.LayoutParams(-1, -2);
        r24.addRule(3, r18);
        r24.leftMargin = pvs(40.0f);
        r24.topMargin = pvs(20.0f);
        r24.rightMargin = pvs(40.0f);
        this.rCZ.setGravity(17);
        this.rCZ.setTextColor(Color.parseColor("#ffffff"));
        this.rCZ.setTextSize(17.0f);
        this.rCZ.setLayoutParams(r24);
        this.ZhG = new PAGTextView(r17);
        RelativeLayout.LayoutParams r25 = new RelativeLayout.LayoutParams(-1, pvs(40.0f));
        r25.addRule(3, r23);
        r25.addRule(13);
        r25.leftMargin = pvs(40.0f);
        r25.topMargin = pvs(35.0f);
        r25.rightMargin = pvs(40.0f);
        this.ZhG.setBackground(com.bytedance.sdk.openadsdk.utils.so.pvs(r17, "tt_reward_video_download_btn_bg"));
        this.ZhG.setGravity(17);
        this.ZhG.setText(uc.pvs(r17, "tt_video_download_apk"));
        this.ZhG.setTextColor(Color.parseColor("#ffffff"));
        this.ZhG.setTextSize(15.0f);
        this.ZhG.setLayoutParams(r25);
        r2.addView(r3);
        r3.addView(this.zM);
        r3.addView(r10);
        r10.addView(this.uc);
        r10.addView(r13);
        r13.addView(this.ny);
        r13.addView(this.OT);
        r2.addView(this.cR);
        r2.addView(this.dyT);
        r2.addView(this.rCZ);
        r2.addView(this.ZhG);
        return r2;
    }

    private void Jd(cR r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        RatioImageView r8 = this.cR;
        if (r8 == null) goto L16;
        int r0 = this.mnm;
        if (r0 != 33) goto L11;
        float r1 = 1.0f;
    L9:
        r8.setRatio(r1);
        pvs(this.cR);
        goto L16
    L11:
        if (r0 != 3) goto L13;
        r1 = 1.91f;
        goto L9
    L13:
        r1 = 0.56f;
    L16:
        if (this.zM != null) goto L18;
    L22:
        PAGTextView r9 = this.uc;
        if (r9 == null) goto L25;
        r9.setText(pvs(this.icD));
    L25:
        PAGTextView r10 = this.rCZ;
        if (r10 == null) goto L28;
        r10.setText(icD(this.icD));
    L28:
        od();
        OhP();
        return;
    L18:
        if (this.icD.ea() == null) goto L22;
        if (TextUtils.isEmpty(this.icD.ea().pvs()) == true) goto L22;
        com.bytedance.sdk.openadsdk.qh.vG.pvs().pvs(this.icD.ea().pvs(), this.icD.ea().icD(), this.icD.ea().vG(), this.zM, this.icD);
        goto L22
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private View NB(Context r15) {
        PAGRelativeLayout r0 = new PAGRelativeLayout(r15);
        r0.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.cR = new RatioImageView(r15);
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-1, -1);
        this.cR.setScaleType(ImageView.ScaleType.FIT_XY);
        this.cR.setLayoutParams(r1);
        PAGRelativeLayout r2 = new PAGRelativeLayout(r15);
        this.dX = r2;
        int r3 = kj.pR;
        r2.setId(r3);
        RelativeLayout.LayoutParams r4 = new RelativeLayout.LayoutParams(-1, pvs(100.0f));
        r4.addRule(12);
        r4.setMargins(pvs(15.0f), pvs(15.0f), pvs(15.0f), pvs(15.0f));
        this.dX.setBackgroundColor(Color.parseColor("#E4FFFFFF"));
        this.dX.setGravity(16);
        this.dX.setPadding(pvs(15.0f), 0, 0, 0);
        this.dX.setLayoutParams(r4);
        TTRoundRectImageView r5 = new TTRoundRectImageView(r15);
        this.zM = r5;
        int r6 = kj.EFw;
        r5.setId(r6);
        RelativeLayout.LayoutParams r7 = new RelativeLayout.LayoutParams(pvs(69.0f), pvs(69.0f));
        r7.addRule(9);
        r7.addRule(15);
        this.zM.setBackgroundColor(0);
        this.zM.setLayoutParams(r7);
        PAGLinearLayout r8 = new PAGLinearLayout(r15);
        RelativeLayout.LayoutParams r9 = new RelativeLayout.LayoutParams(-2, -1);
        r9.addRule(1, r6);
        r8.setGravity(16);
        r8.setOrientation(1);
        r8.setLayoutParams(r9);
        this.uc = new PAGTextView(r15);
        LinearLayout.LayoutParams r10 = new LinearLayout.LayoutParams(-2, pvs(27.0f));
        r10.leftMargin = pvs(14.0f);
        this.uc.setEllipsize(TextUtils.TruncateAt.END);
        this.uc.setGravity(16);
        this.uc.setMaxWidth(pvs(153.0f));
        this.uc.setSingleLine(true);
        this.uc.setTextColor(Color.parseColor("#ff000000"));
        this.uc.setTextSize(15.0f);
        this.uc.setLayoutParams(r10);
        this.rCZ = new PAGTextView(r15);
        LinearLayout.LayoutParams r11 = new LinearLayout.LayoutParams(-2, -2);
        r11.leftMargin = pvs(14.0f);
        this.rCZ.setEllipsize(TextUtils.TruncateAt.END);
        this.rCZ.setGravity(16);
        this.rCZ.setMaxWidth(pvs(153.0f));
        this.rCZ.setSingleLine(true);
        this.rCZ.setTextColor(Color.parseColor("#4A4A4A"));
        this.rCZ.setTextSize(14.0f);
        this.rCZ.setLayoutParams(r11);
        PAGTextView r12 = new PAGTextView(r15);
        this.ZhG = r12;
        r12.setId(kj.sR);
        RelativeLayout.LayoutParams r13 = new RelativeLayout.LayoutParams(pvs(80.0f), pvs(36.0f));
        r13.addRule(11);
        r13.addRule(15);
        r13.rightMargin = pvs(15.0f);
        this.ZhG.setBackground(com.bytedance.sdk.openadsdk.utils.so.pvs(r15, "tt_download_corner_bg"));
        this.ZhG.setGravity(17);
        this.ZhG.setText(uc.pvs(r15, "tt_video_download_apk"));
        this.ZhG.setTextColor(Color.parseColor("#ffffff"));
        this.ZhG.setTextSize(15.0f);
        this.ZhG.setLayoutParams(r13);
        PAGLogoView r14 = new PAGLogoView(r15);
        this.dyT = r14;
        r14.setId(520093757);
        RelativeLayout.LayoutParams r16 = new RelativeLayout.LayoutParams(-2, pvs(14.0f));
        r16.addRule(2, r3);
        r16.leftMargin = pvs(16.0f);
        r16.bottomMargin = pvs(10.0f);
        this.dyT.setPadding(pvs(2.0f), 0, 0, 0);
        this.dyT.setLayoutParams(r16);
        r0.addView(this.cR);
        r0.addView(this.dX);
        this.dX.addView(this.zM);
        this.dX.addView(r8);
        r8.addView(this.uc);
        r8.addView(this.rCZ);
        this.dX.addView(this.ZhG);
        r0.addView(this.dyT);
        return r0;
    }

    private com.com.bytedance.overseas.sdk.pvs.vG NB(cR r4) {
        if (r4.jhZ() == 4) goto L5;
        return null;
    L5:
        return new com.com.bytedance.overseas.sdk.pvs.icD(mnm.pvs(), r4, this.CvL);
    }

    private void OhP() {
        PAGTextView r0 = this.OT;
        if (r0 == null) goto L9;
        cR r1 = this.icD;
        if (r1 == null) goto L10;
        Pj.pvs(r0, r1, this.pvs.od, "tt_comment_num_backup");
        return;
    L10:
        return;
    }

    private void Pj() {
        this.vA = Jd(this.pvs.od);
        qD();
    }

    private void cRf() {
        this.vA = pvs(this.pvs.od, 0);
        qD();
    }

    private void dx() {
        final Activity r0 = this.pvs.od;
        this.vA = icD(r0);
        pvs(this.cR);
        pvs(this.zM);
        pvs(this.uc);
        pvs(this.rCZ);
        pvs(this.OT);
        pvs(this.ZhG);
        this.dyT.setOnClickListener(new AnonymousClass1(this, r0));
        this.ZhG.post(new AnonymousClass2(this));
    }

    private void gA() {
        if (this.pvs.cnN != 2) goto L5;
        boolean r0 = true;
    L6:
        this.bNS = r0;
        boolean r1 = this.bNS;
        int r2 = this.mnm;
        if (r1 == false) goto L16;
        if (r2 == 3) goto L14;
        if (r2 == 33) goto L12;
        gSd();
        return;
    L12:
        cRf();
        return;
    L14:
        dx();
        return;
    L16:
        if (r2 == 3) goto L22;
        if (r2 == 33) goto L20;
        sP();
        return;
    L20:
        Pj();
        return;
    L22:
        jlb();
        return;
    L5:
        r0 = false;
        goto L6
    }

    private void gSd() {
        this.vA = pvs(this.pvs.od, 2);
        qD();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private View icD(Context r13) {
        PAGRelativeLayout r0 = new PAGRelativeLayout(r13);
        r0.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.cR = new RatioImageView(r13);
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-1, -1);
        this.cR.setScaleType(ImageView.ScaleType.FIT_XY);
        this.cR.setLayoutParams(r1);
        r0.addView(this.cR);
        PAGLogoView r2 = new PAGLogoView(r13);
        this.dyT = r2;
        r2.setId(520093757);
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-2, pvs(14.0f));
        int r4 = kj.pR;
        r3.addRule(2, r4);
        this.dyT.setPadding(pvs(2.0f), 0, 0, 0);
        this.dyT.setLayoutParams(r3);
        r0.addView(this.dyT);
        PAGRelativeLayout r5 = new PAGRelativeLayout(r13);
        this.dX = r5;
        r5.setId(r4);
        RelativeLayout.LayoutParams r6 = new RelativeLayout.LayoutParams(-1, pvs(90.0f));
        r6.addRule(12);
        this.dX.setBackgroundColor(Color.parseColor("#E4FFFFFF"));
        this.dX.setGravity(16);
        this.dX.setLayoutParams(r6);
        r0.addView(this.dX);
        TTRoundRectImageView r7 = new TTRoundRectImageView(r13);
        this.zM = r7;
        int r8 = kj.EFw;
        r7.setId(r8);
        RelativeLayout.LayoutParams r9 = new RelativeLayout.LayoutParams(pvs(69.0f), pvs(69.0f));
        r9.addRule(9);
        r9.addRule(15);
        this.zM.setBackgroundColor(0);
        this.zM.setLayoutParams(r9);
        this.dX.addView(this.zM);
        PAGLinearLayout r10 = new PAGLinearLayout(r13);
        RelativeLayout.LayoutParams r11 = new RelativeLayout.LayoutParams(-2, -1);
        r11.addRule(1, r8);
        int r12 = kj.sR;
        r11.addRule(0, r12);
        r10.setGravity(16);
        r10.setOrientation(1);
        r10.setLayoutParams(r11);
        this.dX.addView(r10);
        this.uc = new PAGTextView(r13);
        LinearLayout.LayoutParams r14 = new LinearLayout.LayoutParams(-2, pvs(27.0f));
        r14.leftMargin = pvs(14.0f);
        this.uc.setEllipsize(TextUtils.TruncateAt.END);
        this.uc.setGravity(16);
        this.uc.setMaxWidth(pvs(153.0f));
        this.uc.setSingleLine(true);
        this.uc.setTextColor(Color.parseColor("#ff000000"));
        this.uc.setTextSize(17.0f);
        this.uc.setLayoutParams(r14);
        r10.addView(this.uc);
        this.rCZ = new PAGTextView(r13);
        LinearLayout.LayoutParams r15 = new LinearLayout.LayoutParams(-2, -2);
        r15.leftMargin = pvs(14.0f);
        r15.topMargin = pvs(5.0f);
        this.rCZ.setEllipsize(TextUtils.TruncateAt.END);
        this.rCZ.setSingleLine(true);
        this.rCZ.setTextColor(Color.parseColor("#4A4A4A"));
        this.rCZ.setTextSize(15.0f);
        this.rCZ.setLayoutParams(r15);
        r10.addView(this.rCZ);
        PAGTextView r16 = new PAGTextView(r13);
        this.ZhG = r16;
        r16.setId(r12);
        RelativeLayout.LayoutParams r17 = new RelativeLayout.LayoutParams(-2, pvs(36.0f));
        r17.addRule(11);
        r17.addRule(15);
        r17.rightMargin = pvs(15.0f);
        this.ZhG.setMinWidth(pvs(90.0f));
        this.ZhG.setBackground(com.bytedance.sdk.openadsdk.utils.so.pvs(r13, "tt_download_corner_bg"));
        this.ZhG.setGravity(17);
        this.ZhG.setSingleLine(true);
        this.ZhG.setText(uc.pvs(r13, "tt_video_download_apk"));
        this.ZhG.setTextColor(Color.parseColor("#ffffff"));
        this.ZhG.setTextSize(17.0f);
        this.ZhG.setLayoutParams(r17);
        this.dX.addView(this.ZhG);
        return r0;
    }

    static /* synthetic */ PAGRelativeLayout icD(yiw r0) {
        return r0.dX;
    }

    private boolean jhZ() {
        cR r0 = this.icD;
        if (r0 != null) goto L6;
        return false;
    L6:
        if (r0.OT() != 2) goto L9;
        return true;
    L9:
        return false;
    }

    private void jlb() {
        this.vA = vG(this.pvs.od);
        qD();
    }

    private void od() {
        TTRatingBar2 r0 = this.ny;
        if (r0 != null) goto L5;
        return;
    L5:
        Pj.pvs(null, r0, this.icD);
    }

    private int pvs(float r2) {
        return Pj.icD(this.pvs.od, r2);
    }

    private View pvs(Context r17, int r18) {
        PAGRelativeLayout r3 = new PAGRelativeLayout(r17);
        r3.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        RatioImageView r4 = new RatioImageView(r17);
        this.cR = r4;
        int r6 = kj.AEt;
        r4.setId(r6);
        RelativeLayout.LayoutParams r5 = new RelativeLayout.LayoutParams(-2, -1);
        this.cR.setScaleType(ImageView.ScaleType.FIT_XY);
        this.cR.setLayoutParams(r5);
        PAGRelativeLayout r7 = new PAGRelativeLayout(r17);
        int r8 = kj.FN;
        r7.setId(r8);
        RelativeLayout.LayoutParams r9 = new RelativeLayout.LayoutParams(-1, pvs(70.0f));
        if (r18 != 0) goto L5;
        int r13 = pvs(20.0f);
    L7:
        r9.leftMargin = r13;
    L8:
        r9.topMargin = pvs(60.0f);
        r9.addRule(1, r6);
        r7.setLayoutParams(r9);
        TTRoundRectImageView r10 = new TTRoundRectImageView(r17);
        this.zM = r10;
        int r15 = kj.EFw;
        r10.setId(r15);
        RelativeLayout.LayoutParams r11 = new RelativeLayout.LayoutParams(pvs(69.0f), pvs(69.0f));
        if (r18 != 2) goto L11;
        r11 = new RelativeLayout.LayoutParams(pvs(80.0f), pvs(80.0f));
    L11:
        r11.addRule(9);
        r11.addRule(15);
        this.zM.setBackgroundColor(0);
        this.zM.setLayoutParams(r11);
        PAGLinearLayout r12 = new PAGLinearLayout(r17);
        RelativeLayout.LayoutParams r14 = new RelativeLayout.LayoutParams(-2, -1);
        if (r18 != 2) goto L14;
        r14 = new RelativeLayout.LayoutParams(-1, -1);
    L14:
        r14.addRule(1, r15);
        r12.setOrientation(1);
        r12.setGravity(16);
        r12.setLayoutParams(r14);
        this.uc = new PAGTextView(r17);
        LinearLayout.LayoutParams r16 = new LinearLayout.LayoutParams(-2, pvs(27.0f));
        if (r18 != 2) goto L17;
        r16 = new LinearLayout.LayoutParams(-2, pvs(33.0f));
    L17:
        r16.leftMargin = pvs(14.0f);
        this.uc.setEllipsize(TextUtils.TruncateAt.END);
        this.uc.setGravity(16);
        this.uc.setMaxWidth(pvs(176.0f));
        this.uc.setSingleLine(true);
        this.uc.setTextColor(Color.parseColor("#ffffffff"));
        this.uc.setTextSize(17.0f);
        this.uc.setLayoutParams(r16);
        PAGLinearLayout r19 = new PAGLinearLayout(r17);
        LinearLayout.LayoutParams r110 = new LinearLayout.LayoutParams(-2, -2);
        r110.leftMargin = pvs(14.0f);
        r110.topMargin = pvs(10.0f);
        r19.setGravity(16);
        r19.setOrientation(0);
        r19.setLayoutParams(r110);
        this.ny = new TTRatingBar2(r17, null);
        LinearLayout.LayoutParams r20 = new LinearLayout.LayoutParams(-2, pvs(14.0f));
        if (r18 != 2) goto L20;
        r20 = new LinearLayout.LayoutParams(-2, pvs(20.0f));
    L20:
        r20.gravity = 17;
        this.ny.setLayoutParams(r20);
        if (r18 != 2) goto L23;
        this.OT = new PAGTextView(r17);
        LinearLayout.LayoutParams r111 = new LinearLayout.LayoutParams(-2, -2);
        r111.leftMargin = pvs(10.0f);
        this.OT.setEllipsize(TextUtils.TruncateAt.END);
        this.OT.setMaxWidth(pvs(170.0f));
        this.OT.setSingleLine(true);
        this.OT.setText(uc.pvs(r17, "tt_comment_num"));
        this.OT.setTextColor(Color.parseColor("#ffffffff"));
        this.OT.setTextSize(15.0f);
        this.OT.setLayoutParams(r111);
    L23:
        PAGTextView r112 = new PAGTextView(r17);
        this.rCZ = r112;
        int r113 = kj.mRq;
        r112.setId(r113);
        RelativeLayout.LayoutParams r114 = new RelativeLayout.LayoutParams(-1, -2);
        r114.addRule(3, r8);
        r114.topMargin = pvs(30.0f);
        r114.addRule(1, r6);
        if (r18 != 0) goto L27;
        r114.leftMargin = pvs(20.0f);
        this.rCZ.setGravity(17);
    L29:
        this.rCZ.setTextColor(Color.parseColor("#ffffff"));
        this.rCZ.setTextSize(17.0f);
        this.rCZ.setLayoutParams(r114);
        this.ZhG = new PAGTextView(r17);
        RelativeLayout.LayoutParams r21 = new RelativeLayout.LayoutParams(-1, pvs(40.0f));
        r21.addRule(3, r113);
        r21.addRule(14);
        r21.addRule(15);
        if (r18 != 0) goto L34;
        r21.leftMargin = pvs(40.0f);
        r21.topMargin = pvs(80.0f);
        int r22 = pvs(40.0f);
    L32:
        r21.rightMargin = r22;
    L36:
        r21.addRule(1, r6);
        this.ZhG.setBackground(com.bytedance.sdk.openadsdk.utils.so.pvs(r17, "tt_reward_video_download_btn_bg"));
        this.ZhG.setGravity(17);
        this.ZhG.setText(uc.pvs(r17, "tt_video_download_apk"));
        this.ZhG.setTextColor(Color.parseColor("#ffffff"));
        this.ZhG.setTextSize(15.0f);
        this.ZhG.setLayoutParams(r21);
        PAGLogoView r23 = new PAGLogoView(r17);
        this.dyT = r23;
        r23.setId(520093757);
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-2, pvs(14.0f));
        r1.addRule(9);
        r1.addRule(12);
        r1.leftMargin = pvs(16.0f);
        r1.bottomMargin = pvs(20.0f);
        this.dyT.setGravity(17);
        this.dyT.setPadding(pvs(2.0f), 0, 0, 0);
        this.dyT.setLayoutParams(r1);
        r3.addView(this.cR);
        r3.addView(r7);
        r7.addView(this.zM);
        r7.addView(r12);
        r12.addView(this.uc);
        r12.addView(r19);
        r19.addView(this.ny);
        if (r18 != 2) goto L39;
        r19.addView(this.OT);
    L39:
        r3.addView(this.rCZ);
        r3.addView(this.ZhG);
        r3.addView(this.dyT);
        return r3;
    L34:
        if (r18 != 2) goto L36;
        r21.leftMargin = pvs(25.0f);
        r21.topMargin = pvs(60.0f);
        r22 = pvs(25.0f);
        goto L32
    L27:
        if (r18 != 2) goto L29;
        r114.leftMargin = pvs(20.0f);
        goto L29
    L5:
        if (r18 != 2) goto L8;
        r9 = new RelativeLayout.LayoutParams(-1, pvs(100.0f));
        r13 = pvs(25.0f);
        goto L7
    }

    static /* synthetic */ String pvs(yiw r0) {
        return r0.CvL;
    }

    private void pvs(ImageView r4) {
        cR r0 = this.icD;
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
        com.bytedance.sdk.openadsdk.sUS.Jd.pvs(r1.get(0)).vG(2).pvs(com.bytedance.sdk.openadsdk.sUS.vG.pvs(this.icD, r2.pvs(), r4));
        return;
    L15:
        return;
    }

    private void qD() {
        if (this.vA != null) goto L5;
        return;
    L5:
        final Activity r0 = this.pvs.od;
        pvs(this.cR);
        pvs(this.zM);
        pvs(this.uc);
        pvs(this.rCZ);
        pvs(this.OT);
        pvs(this.ny);
        pvs(this.ZhG);
        this.dyT.setOnClickListener(new AnonymousClass4(this, r0));
    }

    private void sP() {
        final Activity r0 = this.pvs.od;
        this.vA = NB(r0);
        pvs(this.cR);
        pvs(this.zM);
        pvs(this.uc);
        pvs(this.rCZ);
        pvs(this.ZhG);
        this.dyT.setOnClickListener(new AnonymousClass3(this, r0));
    }

    private View vG(Context r15) {
        LinearLayout r0 = new LinearLayout(r15);
        ViewGroup.LayoutParams r1 = new ViewGroup.LayoutParams(-1, -1);
        r0.setGravity(17);
        r0.setOrientation(1);
        r0.setLayoutParams(r1);
        PAGRelativeLayout r2 = new PAGRelativeLayout(r15);
        LinearLayout.LayoutParams r5 = new LinearLayout.LayoutParams(-1, 0);
        r5.weight = 1.0f;
        r2.setLayoutParams(r5);
        RatioImageView r6 = new RatioImageView(r15);
        this.cR = r6;
        int r7 = kj.AEt;
        r6.setId(r7);
        RelativeLayout.LayoutParams r8 = new RelativeLayout.LayoutParams(-1, -2);
        this.cR.setScaleType(ImageView.ScaleType.FIT_XY);
        this.cR.setLayoutParams(r8);
        PAGLogoView r9 = new PAGLogoView(r15);
        this.dyT = r9;
        r9.setId(520093757);
        RelativeLayout.LayoutParams r10 = new RelativeLayout.LayoutParams(-2, pvs(14.0f));
        r10.addRule(8, r7);
        this.dyT.setPadding(pvs(2.0f), 0, 0, 0);
        this.dyT.setLayoutParams(r10);
        PAGLinearLayout r11 = new PAGLinearLayout(r15);
        LinearLayout.LayoutParams r12 = new LinearLayout.LayoutParams(-1, 0);
        r12.weight = 2.0f;
        r11.setGravity(17);
        r11.setOrientation(1);
        r11.setLayoutParams(r12);
        this.zM = new TTRoundRectImageView(r15);
        LinearLayout.LayoutParams r13 = new LinearLayout.LayoutParams(pvs(80.0f), pvs(80.0f));
        this.zM.setBackgroundColor(0);
        this.zM.setLayoutParams(r13);
        r11.addView(this.zM);
        this.uc = new PAGTextView(r15);
        LinearLayout.LayoutParams r14 = new LinearLayout.LayoutParams(-2, pvs(28.0f));
        this.uc.setEllipsize(TextUtils.TruncateAt.END);
        this.uc.setMaxWidth(pvs(180.0f));
        this.uc.setSingleLine(true);
        this.uc.setTextColor(Color.parseColor("#ffffff"));
        this.uc.setTextSize(20.0f);
        this.uc.setLayoutParams(r14);
        this.rCZ = new PAGTextView(r15);
        LinearLayout.LayoutParams r16 = new LinearLayout.LayoutParams(-1, -2);
        r16.leftMargin = pvs(40.0f);
        r16.topMargin = pvs(20.0f);
        r16.rightMargin = pvs(40.0f);
        this.rCZ.setGravity(17);
        this.rCZ.setTextColor(Color.parseColor("#ffffff"));
        this.rCZ.setTextSize(20.0f);
        this.rCZ.setLayoutParams(r16);
        this.OT = new PAGTextView(r15);
        LinearLayout.LayoutParams r17 = new LinearLayout.LayoutParams(-2, pvs(20.0f));
        r17.topMargin = pvs(50.0f);
        this.OT.setEllipsize(TextUtils.TruncateAt.END);
        this.OT.setSingleLine(true);
        this.OT.setText(uc.pvs(r15, "tt_comment_num_backup"));
        this.OT.setTextColor(Color.parseColor("#ff93959a"));
        this.OT.setTextSize(14.0f);
        this.OT.setLayoutParams(r17);
        this.ny = new TTRatingBar2(r15, null);
        LinearLayout.LayoutParams r4 = new LinearLayout.LayoutParams(-2, pvs(16.0f));
        r4.gravity = 17;
        r4.topMargin = pvs(12.0f);
        this.ny.setLayoutParams(r4);
        this.ZhG = new PAGTextView(r15);
        LinearLayout.LayoutParams r18 = new LinearLayout.LayoutParams(-1, pvs(40.0f));
        r18.leftMargin = pvs(40.0f);
        r18.rightMargin = pvs(40.0f);
        r18.topMargin = pvs(30.0f);
        this.ZhG.setBackground(com.bytedance.sdk.openadsdk.utils.so.pvs(r15, "tt_reward_video_download_btn_bg"));
        this.ZhG.setGravity(17);
        this.ZhG.setText(uc.pvs(r15, "tt_video_download_apk"));
        this.ZhG.setTextColor(Color.parseColor("#ffffff"));
        this.ZhG.setTextSize(15.0f);
        this.ZhG.setLayoutParams(r18);
        r0.addView(r2);
        r2.addView(this.cR);
        r2.addView(this.dyT);
        r0.addView(r11);
        r11.addView(this.uc);
        r11.addView(this.rCZ);
        r11.addView(this.OT);
        r11.addView(this.ny);
        r11.addView(this.ZhG);
        return r0;
    }

    static /* synthetic */ PAGTextView vG(yiw r0) {
        return r0.ZhG;
    }

    public static boolean vG(cR r2) {
        if (cR.NB(r2) == false) goto L6;
        return false;
    L6:
        if (r2.UYh() != 100.0f) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.icD.icD
    public boolean NB() {
        if (jhZ() == false) goto L5;
        return true;
    L5:
        if (rCZ.icD(this.icD) == true) goto L11;
        return false;
    L11:
        return true;
    }

    protected String icD(cR r3) {
        if (r3 != null) goto L6;
        return "";
    L6:
        if (TextUtils.isEmpty(r3.qd()) == true) goto L10;
        return r3.qd();
    L10:
        if (TextUtils.isEmpty(r3.rW()) == false) goto L12;
        return "";
    L12:
        return r3.rW();
    }

    protected String pvs(cR r3) {
        if (r3 != null) goto L6;
        return "";
    L6:
        if (r3.Ca() == null) goto L12;
        if (TextUtils.isEmpty(r3.Ca().icD()) == true) goto L12;
        return r3.Ca().icD();
    L12:
        if (TextUtils.isEmpty(r3.OhP()) == true) goto L16;
        return r3.OhP();
    L16:
        if (TextUtils.isEmpty(r3.qd()) == false) goto L18;
        return "";
    L18:
        return r3.qd();
    }

    protected void pvs(View r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (this.pvs.od != null) goto L6;
        return;
    L6:
        if (this.icD == null) goto L22;
        com.bytedance.sdk.openadsdk.core.icD.icD r0 = this.kj;
        if (r0 != null) goto L15;
        Activity r1 = this.pvs.od;
        cR r2 = this.icD;
        String r3 = this.CvL;
        r0 = new com.bytedance.sdk.openadsdk.core.icD.pvs(r1, r2, r3, jlb.pvs(r3));
        r0.pvs(NB(this.icD));
        HashMap r4 = new HashMap();
        if (rCZ.qh(this.icD) == false) goto L13;
        int r5 = 3;
    L14:
        r4.put("click_scence", Integer.valueOf(r5));
        r0.pvs(r4);
        goto L15
    L13:
        r5 = 1;
    L15:
        Activity r7 = this.pvs.od;
        if (r7 == null) goto L18;
        r0.pvs(r7);
    L18:
        r6.setOnTouchListener(r0);
        r6.setOnClickListener(r0);
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.icD.icD
    public void pvs(FrameLayout r2) {
        gA();
        Jd(this.icD);
        r2.addView(this.vA);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.icD.icD
    public void pvs(RewardFullBaseLayout r6) {
        if (com.bytedance.sdk.openadsdk.core.model.mnm.icD(this.icD) == false) goto L8;
        vG.icD(r6);
    L5:
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r7 = this.pvs;
        r7.Ye.pvs((long) (r7.ny.Gp() * 1000.0d));
        return;
    L8:
        if (com.bytedance.sdk.openadsdk.core.model.mnm.vG(this.icD) == false) goto L10;
    L14:
        vG.vG(r6);
        goto L5
    L10:
        if (com.bytedance.sdk.openadsdk.core.model.mnm.Jd(this.icD) == true) goto L14;
        super.pvs(r6);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.icD.icD
    public boolean sUS() {
        return jhZ();
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.icD.icD
    public void yiw() {
        this.sUS.Jd(8);
        this.sUS.vG(8);
        this.so.vG(false);
        this.so.Jd(false);
        if (this.icD.OT() != 2) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        this.so.pvs(false);
        this.sUS.sUS(8);
        return;
    L9:
        this.so.pvs(this.icD.yhq());
        if (this.pvs.HWd == false) goto L13;
        Message r1 = Message.obtain();
        r1.what = 900;
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r2 = this.pvs;
        int r3 = (int) (r2.ny.Gp() * 1000.0d);
        r2.Mxy = r3;
        r1.arg1 = r3;
        this.pvs.SE.sendMessage(r1);
        return;
    L13:
        return;
    L5:
        r0 = false;
        goto L6
    }
}
