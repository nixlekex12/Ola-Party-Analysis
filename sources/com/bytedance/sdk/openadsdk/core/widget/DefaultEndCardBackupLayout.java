package com.bytedance.sdk.openadsdk.core.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.kj;
import com.bytedance.sdk.openadsdk.utils.so;

/* JADX INFO: loaded from: classes2.dex */
public class DefaultEndCardBackupLayout extends FrameLayout {
    private TTRatingBar2 Jd;
    private String Mxy;
    private TextView NB;
    private com.bytedance.sdk.openadsdk.core.icD.pvs Wyp;
    private TTRoundRectImageView icD;
    private boolean pvs;
    private TextView sUS;
    private cR so;
    private TextView vG;
    private PAGLogoView yiw;

    public DefaultEndCardBackupLayout(@NonNull Context r1) {
        super(r1);
        setVisibility(8);
        setId(kj.yhq);
    }

    static /* synthetic */ String icD(DefaultEndCardBackupLayout r0) {
        return r0.Mxy;
    }

    private void icD() {
        Context r0 = getContext();
        setBackgroundColor(-1);
        PAGLinearLayout r2 = new PAGLinearLayout(r0);
        r2.setGravity(1);
        r2.setOrientation(1);
        FrameLayout.LayoutParams r4 = new FrameLayout.LayoutParams(-1, -2);
        r4.gravity = 17;
        addView(r2, r4);
        TTRoundRectImageView r5 = new TTRoundRectImageView(r0);
        this.icD = r5;
        r5.setBackgroundColor(0);
        r2.addView(this.icD, new LinearLayout.LayoutParams(Pj.icD(r0, 100.0f), Pj.icD(r0, 100.0f)));
        PAGTextView r6 = new PAGTextView(r0);
        this.vG = r6;
        r6.setEllipsize(TextUtils.TruncateAt.END);
        this.vG.setSingleLine(true);
        this.vG.setMaxWidth(Pj.icD(r0, 180.0f));
        this.vG.setTextColor(Color.parseColor("#ff333333"));
        this.vG.setTextSize(2, 20.0f);
        LinearLayout.LayoutParams r7 = new LinearLayout.LayoutParams(-2, Pj.icD(r0, 28.0f));
        r7.topMargin = Pj.icD(r0, 16.0f);
        r2.addView(this.vG, r7);
        this.Jd = new TTRatingBar2(r0);
        LinearLayout.LayoutParams r8 = new LinearLayout.LayoutParams(-2, Pj.icD(r0, 16.0f));
        r8.topMargin = Pj.icD(r0, 12.0f);
        r2.addView(this.Jd, r8);
        PAGTextView r9 = new PAGTextView(r0);
        this.NB = r9;
        r9.setEllipsize(TextUtils.TruncateAt.END);
        this.NB.setSingleLine(true);
        this.NB.setTextColor(Color.parseColor("#ff93959a"));
        this.NB.setTextSize(2, 14.0f);
        LinearLayout.LayoutParams r3 = new LinearLayout.LayoutParams(-2, Pj.icD(r0, 20.0f));
        r3.topMargin = Pj.icD(r0, 8.0f);
        r2.addView(this.NB, r3);
        PAGTextView r10 = new PAGTextView(r0);
        this.sUS = r10;
        r10.setId(520093707);
        this.sUS.setGravity(17);
        this.sUS.setText(uc.icD(r0, "tt_video_download_apk"));
        this.sUS.setTextColor(-1);
        this.sUS.setTextSize(2, 16.0f);
        this.sUS.setBackground(so.pvs(r0, "tt_reward_full_video_backup_btn_bg"));
        LinearLayout.LayoutParams r11 = new LinearLayout.LayoutParams(-1, Pj.icD(r0, 46.0f));
        int r1 = Pj.icD(r0, 20.0f);
        r11.bottomMargin = r1;
        r11.rightMargin = r1;
        r11.topMargin = r1;
        r11.leftMargin = r1;
        r2.addView(this.sUS, r11);
        this.yiw = new PAGLogoView(r0);
        LinearLayout.LayoutParams r12 = new LinearLayout.LayoutParams(-2, Pj.icD(r0, 14.0f));
        r12.gravity = 8388691;
        r12.bottomMargin = Pj.icD(r0, 16.0f);
        r12.leftMargin = Pj.icD(r0, 20.0f);
        r2.addView(this.yiw, r12);
    }

    static /* synthetic */ cR pvs(DefaultEndCardBackupLayout r0) {
        return r0.so;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void pvs() {
        if (this.pvs == false) goto L5;
        return;
    L5:
        this.pvs = true;
        icD();
        Context r0 = getContext();
        this.sUS.setOnClickListener(this.Wyp);
        this.sUS.setOnTouchListener(this.Wyp);
        String r1 = this.so.Cwg();
        if (TextUtils.isEmpty(r1) == true) goto L8;
        this.sUS.setText(r1);
    L8:
        TTRoundRectImageView r2 = this.icD;
        if (r2 == null) goto L12;
        LinearLayout.LayoutParams r3 = (LinearLayout.LayoutParams) r2.getLayoutParams();
        r3.setMargins(0, Pj.icD(r0, 50.0f), 0, 0);
        this.icD.setLayoutParams(r3);
    L12:
        if (this.icD != null) goto L14;
    L18:
        TTRatingBar2 r4 = this.Jd;
        if (r4 == null) goto L22;
        Pj.pvs(null, r4, this.so);
    L22:
        if (this.vG != null) goto L24;
    L30:
        TextView r5 = this.NB;
        if (r5 == null) goto L33;
        Pj.pvs(r5, this.so, getContext(), "tt_comment_num_backup");
    L33:
        this.yiw.setOnClickListener(new AnonymousClass1(this));
        return;
    L24:
        if (this.so.Ca() != null) goto L26;
    L28:
        TextView r6 = this.vG;
        String r7 = this.so.qd();
    L29:
        r6.setText(r7);
        goto L30
    L26:
        if (TextUtils.isEmpty(this.so.Ca().icD()) == true) goto L28;
        r6 = this.vG;
        r7 = this.so.Ca().icD();
        goto L29
    L14:
        if (this.so.ea() == null) goto L18;
        if (TextUtils.isEmpty(this.so.ea().pvs()) == true) goto L18;
        com.bytedance.sdk.openadsdk.qh.vG.pvs().pvs(this.so.ea(), this.icD, this.so);
        goto L18
    }

    public void pvs(cR r1, String r2, com.bytedance.sdk.openadsdk.core.icD.pvs r3) {
        this.so = r1;
        this.Mxy = r2;
        this.Wyp = r3;
    }

    @Override // android.view.View
    public void setVisibility(int r1) {
        super.setVisibility(r1);
        if (r1 != 0) goto L6;
        pvs();
        return;
    }
}
