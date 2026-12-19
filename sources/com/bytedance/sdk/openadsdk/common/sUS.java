package com.bytedance.sdk.openadsdk.common;

import android.R;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGProgressBar;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.model.bNS;
import com.bytedance.sdk.openadsdk.core.model.vA;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.utils.Pj;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class sUS extends yiw {
    private int Ju;
    private TextView Mxy;
    private PAGProgressBar Wyp;
    private FrameLayout kj;
    AnimatorSet pvs;
    private TextView qh;
    private TextView so;

    public sUS(Context r1, String r2, String[] r3, bNS r4, vA r5) {
        super(r1, r2, r3, r4, r5);
    }

    static /* synthetic */ void Jd(sUS r0) {
        r0.yiw();
    }

    private ObjectAnimator icD(final TextView r5) {
        ObjectAnimator r0 = ObjectAnimator.ofFloat(r5, "translationY", new float[]{this.kj.getHeight() + Pj.icD(this.sUS, 10.0f), 0.0f});
        r0.addListener(new AnonymousClass2(this, r5));
        return r0;
    }

    static /* synthetic */ ObjectAnimator icD(sUS r0, TextView r1) {
        return r0.pvs(r1);
    }

    static /* synthetic */ TextView icD(sUS r0) {
        return r0.so;
    }

    private void icD(int r5) {
        FrameLayout r0 = this.kj;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.getVisibility() != 0) goto L9;
        this.kj.postDelayed(new AnonymousClass1(this), r5);
        return;
    }

    private ObjectAnimator pvs(TextView r5) {
        return ObjectAnimator.ofFloat(r5, "translationY", new float[]{0.0f, -this.kj.getHeight()});
    }

    static /* synthetic */ ObjectAnimator pvs(sUS r0, TextView r1) {
        return r0.icD(r1);
    }

    static /* synthetic */ TextView pvs(sUS r0) {
        return r0.Mxy;
    }

    static /* synthetic */ void pvs(sUS r0, int r1) {
        r0.icD(r1);
    }

    private View sUS() {
        PAGLinearLayout r1 = new PAGLinearLayout(this.sUS);
        LinearLayout.LayoutParams r2 = new LinearLayout.LayoutParams(-1, -1);
        r2.gravity = 17;
        r1.setGravity(17);
        r1.setOrientation(1);
        r1.setLayoutParams(r2);
        int r3 = Pj.icD(this.sUS, 68.0f);
        TTRoundRectImageView r6 = new TTRoundRectImageView(this.sUS);
        r1.addView(r6, new LinearLayout.LayoutParams(r3, r3));
        PAGTextView r4 = new PAGTextView(this.sUS);
        LinearLayout.LayoutParams r7 = new LinearLayout.LayoutParams(Pj.icD(this.sUS, 170.0f), -2);
        r7.topMargin = Pj.icD(this.sUS, 8.0f);
        r4.setEllipsize(TextUtils.TruncateAt.END);
        r4.setGravity(17);
        r4.setMaxWidth(Pj.icD(this.sUS, 150.0f));
        r4.setMaxLines(2);
        r4.setTextColor(Color.parseColor("#222222"));
        r4.setTextSize(18.0f);
        r1.addView(r4, r7);
        this.kj = new PAGFrameLayout(this.sUS);
        LinearLayout.LayoutParams r8 = new LinearLayout.LayoutParams(-2, -2);
        r8.width = Pj.icD(this.sUS, 244.0f);
        r8.height = Pj.icD(this.sUS, 24.0f);
        r8.topMargin = Pj.icD(this.sUS, 16.0f);
        r1.addView(this.kj, r8);
        this.so = new PAGTextView(this.sUS);
        FrameLayout.LayoutParams r9 = new FrameLayout.LayoutParams(-2, -1);
        this.so.setEllipsize(TextUtils.TruncateAt.END);
        this.so.setVisibility(4);
        r9.gravity = 17;
        Drawable r10 = com.bytedance.sdk.openadsdk.utils.so.pvs(this.sUS, "tt_landingpage_loading_text_rect");
        this.so.setBackground(r10);
        this.so.setGravity(17);
        this.so.setMaxLines(1);
        int r11 = Pj.icD(this.sUS, 12.0f);
        int r13 = Pj.icD(this.sUS, 4.0f);
        this.so.setPadding(r11, r13, r11, r13);
        int r14 = Color.parseColor("#1A73E8");
        this.so.setTextColor(r14);
        this.so.setTextSize(12.0f);
        this.kj.addView(this.so, r9);
        this.Mxy = new PAGTextView(this.sUS);
        FrameLayout.LayoutParams r12 = new FrameLayout.LayoutParams(-2, -1);
        this.Mxy.setEllipsize(TextUtils.TruncateAt.END);
        r12.gravity = 17;
        this.Mxy.setBackground(r10);
        this.Mxy.setGravity(17);
        this.Mxy.setMaxLines(1);
        this.Mxy.setPadding(r11, r13, r11, r13);
        this.Mxy.setTextColor(r14);
        this.Mxy.setTextSize(12.0f);
        this.kj.addView(this.Mxy, r12);
        PAGLinearLayout r5 = new PAGLinearLayout(this.sUS);
        LinearLayout.LayoutParams r15 = new LinearLayout.LayoutParams(-2, -2);
        int r16 = Pj.icD(this.sUS, 21.0f);
        int r17 = Pj.icD(this.sUS, 43.0f);
        r15.topMargin = r16;
        r5.setOrientation(0);
        r5.setPadding(r17, 0, 0, 0);
        r1.addView(r5, r15);
        this.Wyp = new PAGProgressBar(this.sUS, null, R.style.Widget.ProgressBar.Horizontal);
        LinearLayout.LayoutParams r18 = new LinearLayout.LayoutParams(Pj.icD(this.sUS, 160.0f), r11);
        r18.gravity = 16;
        this.Wyp.setMax(100);
        this.Wyp.setProgress(1);
        this.Wyp.setProgressDrawable(com.bytedance.sdk.openadsdk.utils.so.pvs(this.sUS, "tt_full_reward_loading_progress_style"));
        r5.addView(this.Wyp, r18);
        this.qh = new PAGTextView(this.sUS);
        LinearLayout.LayoutParams r19 = new LinearLayout.LayoutParams(Pj.icD(this.sUS, 35.0f), -2);
        this.qh.setMaxLines(1);
        r19.leftMargin = Pj.icD(this.sUS, 8.0f);
        this.qh.setTextColor(Color.parseColor("#161823"));
        this.qh.setTextSize(14.0f);
        r5.addView(this.qh, r19);
        if (TextUtils.isEmpty(this.vG) == true) goto L5;
        r4.setText(this.vG);
    L6:
        bNS r20 = this.icD;
        if (r20 != null) goto L9;
    L11:
        r6.setVisibility(8);
    L12:
        return r1;
    L9:
        if (TextUtils.isEmpty(r20.pvs()) == true) goto L11;
        com.bytedance.sdk.openadsdk.qh.vG.pvs().pvs(this.icD, r6, null);
        goto L12
    L5:
        r4.setVisibility(8);
        goto L6
    }

    static /* synthetic */ FrameLayout vG(sUS r0) {
        return r0.kj;
    }

    private void yiw() {
        String[] r0 = this.Jd;
        if (r0 != null) goto L5;
        return;
    L5:
        int r2 = 0;
        if (this.Ju < r0.length) goto L8;
        this.Ju = 0;
    L8:
        TextView r1 = this.so;
        if (r1 != null) goto L11;
    L14:
        TextView r3 = this.Mxy;
        if (r3 == null) goto L21;
        int r4 = this.Ju + 1;
        String[] r5 = this.Jd;
        if (r4 >= r5.length) goto L20;
        r2 = r4;
    L20:
        r3.setText(r5[r2]);
        this.Mxy.setVisibility(4);
    L21:
        this.Ju++;
        return;
    L11:
        if (r1.getVisibility() == 0) goto L13;
        this.so.setVisibility(0);
    L13:
        this.so.setText(this.Jd[this.Ju]);
        this.so.setY(0.0f);
        goto L14
    }

    @Override // com.bytedance.sdk.openadsdk.common.yiw
    public void Jd() {
        super.Jd();
    }

    @Override // com.bytedance.sdk.openadsdk.common.yiw
    public void icD() {
        icD(0);
    }

    @Override // com.bytedance.sdk.openadsdk.common.yiw
    protected void pvs() {
        if (this.sUS != null) goto L5;
        return;
    L5:
        this.NB = sUS();
        String[] r0 = this.Jd;
        if (r0 != null) goto L8;
    L13:
        FrameLayout r1 = this.kj;
        if (r1 == null) goto L18;
        r1.setVisibility(8);
        return;
    L18:
        return;
    L8:
        if (r0.length <= 0) goto L13;
        TextView r2 = this.Mxy;
        if (r2 == null) goto L17;
        r2.setText(r0[0]);
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.common.yiw
    public void pvs(int r5) {
        PAGProgressBar r0 = this.Wyp;
        if (r0 == null) goto L5;
        r0.setProgress(r5);
    L5:
        TextView r1 = this.qh;
        if (r1 == null) goto L9;
        r1.setText(String.format(Locale.getDefault(), "%d%%", new Object[]{Integer.valueOf(r5)}));
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.common.yiw
    public void vG() {
        AnimatorSet r0 = this.pvs;
        if (r0 == null) goto L6;
        r0.cancel();
        return;
    }
}
