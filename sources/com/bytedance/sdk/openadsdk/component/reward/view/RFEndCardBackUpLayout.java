package com.bytedance.sdk.openadsdk.component.reward.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.component.widget.SSWebView;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.model.zM;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.TTRatingBar2;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.kj;
import com.bytedance.sdk.openadsdk.utils.so;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class RFEndCardBackUpLayout extends PAGFrameLayout {
    private TextView Jd;
    private int Mxy;
    private TTRatingBar2 NB;
    private com.bytedance.sdk.openadsdk.component.reward.pvs.pvs icD;
    private boolean pvs;
    private TextView sUS;
    private PAGLogoView so;
    private TTRoundRectImageView vG;
    private PAGTextView yiw;

    private static final class pvs extends Drawable {
        private final Drawable icD;
        Path pvs;
        private final int vG;

        public pvs(Context r2) {
            this.pvs = new Path();
            this.icD = uc.vG(r2, "tt_ad_bg_header_gradient");
            this.vG = Pj.icD(r2, 8.0f);
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(@NonNull Canvas r2) {
            r2.clipPath(this.pvs);
            r2.drawColor(-1);
            this.icD.draw(r2);
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int r1) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setBounds(int r5, int r6, int r7, int r8) {
            super.setBounds(r5, r6, r7, r8);
            float r2 = r7;
            this.icD.setBounds(r5, r6, r7, (int) (((1.0f * r2) / this.icD.getIntrinsicWidth()) * this.icD.getIntrinsicHeight()));
            this.pvs.reset();
            Path r9 = this.pvs;
            RectF r10 = new RectF(0.0f, 0.0f, r2, r8);
            int r11 = this.vG;
            r9.addRoundRect(r10, r11, r11, Path.Direction.CCW);
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(@Nullable ColorFilter r1) {
        }
    }

    public RFEndCardBackUpLayout(Context r1) {
        super(r1);
        setVisibility(8);
        setId(kj.yhq);
    }

    private void Jd() {
        Context r0 = getContext();
        setBackgroundColor(-1);
        PAGLinearLayout r2 = new PAGLinearLayout(r0);
        r2.setGravity(1);
        r2.setOrientation(1);
        FrameLayout.LayoutParams r4 = new FrameLayout.LayoutParams(-1, -2);
        r4.gravity = 17;
        addView(r2, r4);
        TTRoundRectImageView r5 = new TTRoundRectImageView(r0);
        this.vG = r5;
        r5.setBackgroundColor(0);
        r2.addView(this.vG, new LinearLayout.LayoutParams(Pj.icD(r0, 100.0f), Pj.icD(r0, 100.0f)));
        PAGTextView r6 = new PAGTextView(r0);
        this.Jd = r6;
        r6.setEllipsize(TextUtils.TruncateAt.END);
        this.Jd.setSingleLine(true);
        this.Jd.setMaxWidth(Pj.icD(r0, 180.0f));
        this.Jd.setTextColor(Color.parseColor("#ff333333"));
        this.Jd.setTextSize(2, 20.0f);
        LinearLayout.LayoutParams r7 = new LinearLayout.LayoutParams(-2, Pj.icD(r0, 28.0f));
        r7.topMargin = Pj.icD(r0, 16.0f);
        r2.addView(this.Jd, r7);
        this.NB = new TTRatingBar2(r0);
        LinearLayout.LayoutParams r8 = new LinearLayout.LayoutParams(-2, Pj.icD(r0, 16.0f));
        r8.topMargin = Pj.icD(r0, 12.0f);
        r2.addView(this.NB, r8);
        PAGTextView r9 = new PAGTextView(r0);
        this.sUS = r9;
        r9.setEllipsize(TextUtils.TruncateAt.END);
        this.sUS.setSingleLine(true);
        this.sUS.setTextColor(Color.parseColor("#ff93959a"));
        this.sUS.setTextSize(2, 14.0f);
        LinearLayout.LayoutParams r3 = new LinearLayout.LayoutParams(-2, Pj.icD(r0, 20.0f));
        r3.topMargin = Pj.icD(r0, 8.0f);
        r2.addView(this.sUS, r3);
        PAGTextView r10 = new PAGTextView(r0);
        this.yiw = r10;
        r10.setId(520093707);
        this.yiw.setGravity(17);
        this.yiw.setText(uc.icD(r0, "tt_video_download_apk"));
        this.yiw.setTextColor(-1);
        this.yiw.setTextSize(2, 16.0f);
        this.yiw.setBackground(so.pvs(r0, "tt_reward_full_video_backup_btn_bg"));
        LinearLayout.LayoutParams r11 = new LinearLayout.LayoutParams(-1, Pj.icD(r0, 46.0f));
        int r1 = Pj.icD(r0, 20.0f);
        r11.bottomMargin = r1;
        r11.rightMargin = r1;
        r11.topMargin = r1;
        r11.leftMargin = r1;
        r2.addView(this.yiw, r11);
        this.so = new PAGLogoView(r0);
        LinearLayout.LayoutParams r12 = new LinearLayout.LayoutParams(-2, Pj.icD(r0, 14.0f));
        r12.gravity = 8388691;
        r12.bottomMargin = Pj.icD(r0, 16.0f);
        r12.leftMargin = Pj.icD(r0, 20.0f);
        r2.addView(this.so, r12);
    }

    private void icD() {
        Context r0 = getContext();
        setBackgroundColor(Color.parseColor("#C2FFFFFF"));
        PAGLinearLayout r1 = new PAGLinearLayout(r0);
        r1.setOrientation(1);
        FrameLayout.LayoutParams r2 = new FrameLayout.LayoutParams(-1, -2);
        r2.setMargins(Pj.icD(r0, 16.0f), 0, Pj.icD(r0, 16.0f), 0);
        r2.gravity = 17;
        addView(r1, r2);
        if (this.icD.cnN != 2) goto L6;
        PAGLinearLayout r3 = new PAGLinearLayout(r0);
        r3.setOrientation(0);
        r1.addView(r3, new FrameLayout.LayoutParams(-1, -2));
        pvs(r3, this.Mxy);
    L9:
        View r4 = new PAGLogoView(this.icD.od);
        r4.setId(520093757);
        r1.addView(r4);
        r4.setOnClickListener(new AnonymousClass2(this));
        return;
    L6:
        if (this.Mxy != 2) goto L8;
        icD(r1);
        goto L9
    L8:
        pvs(r1);
        goto L9
    }

    private void icD(PAGLinearLayout r4) {
        cR r0 = this.icD.icD;
        if ((r0 instanceof zM) == false) goto L10;
        List<cR> r1 = ((zM) r0).wgm().vG();
        int r2 = 0;
    L6:
        if (r2 >= r1.size()) goto L13;
        if (r2 >= 2) goto L14;
        icD(r4, r1.get(r2), r2);
        r2 = r2 + 1;
        goto L6
    L14:
        return;
    L13:
        return;
    }

    private void icD(PAGLinearLayout r13, cR r14, int r15) {
        Context r0 = getContext();
        PAGLinearLayout r1 = new PAGLinearLayout(r0);
        r1.setOrientation(1);
        r1.setGravity(1);
        FrameLayout.LayoutParams r3 = new FrameLayout.LayoutParams(-1, -2);
        if (r15 <= 0) goto L5;
        int r8 = Pj.icD(r0, 12.0f);
    L6:
        r3.setMargins(0, r8, 0, 0);
        r1.setBackground(new pvs(r0));
        r13.addView(r1, r3);
        TTRoundRectImageView r16 = new TTRoundRectImageView(r0);
        FrameLayout.LayoutParams r4 = new FrameLayout.LayoutParams(Pj.icD(r0, 70.0f), Pj.icD(r0, 63.0f));
        r4.setMargins(0, Pj.icD(r0, 24.0f), 0, Pj.icD(r0, 12.0f));
        r1.addView(r16, r4);
        pvs(r16, r14);
        PAGTextView r17 = new PAGTextView(r0);
        r17.setSingleLine(true);
        r17.setEllipsize(TextUtils.TruncateAt.END);
        r17.setTextSize(18.0f);
        r17.setTextColor(Color.parseColor("#161823"));
        r17.setGravity(17);
        r17.setTypeface(null, 1);
        FrameLayout.LayoutParams r6 = new FrameLayout.LayoutParams(-1, -2);
        r6.setMargins(Pj.icD(r0, 56.0f), 0, Pj.icD(r0, 56.0f), 0);
        r1.addView(r17, r6);
        pvs(r17, r14, r14.OhP());
        PAGTextView r18 = new PAGTextView(r0);
        r18.setSingleLine(true);
        r18.setEllipsize(TextUtils.TruncateAt.END);
        r18.setTextSize(16.0f);
        r18.setTextColor(Color.parseColor("#80161823"));
        FrameLayout.LayoutParams r9 = new FrameLayout.LayoutParams(-1, -2);
        r9.setMargins(Pj.icD(r0, 56.0f), Pj.icD(r0, 4.0f), Pj.icD(r0, 56.0f), 0);
        r1.addView(r18, r9);
        pvs(r18, r14);
        PAGLinearLayout r19 = new PAGLinearLayout(r0);
        r19.setOrientation(0);
        r19.setGravity(16);
        r1.addView(r19, new FrameLayout.LayoutParams(-2, -2));
        PAGTextView r7 = new PAGTextView(r0);
        r7.setTextSize(16.0f);
        r7.setTextColor(Color.parseColor("#80161823"));
        r19.addView(r7, new ViewGroup.LayoutParams(-2, -2));
        TTRatingBar2 r10 = new TTRatingBar2(r0);
        LinearLayout.LayoutParams r11 = new LinearLayout.LayoutParams(-2, -2);
        r11.leftMargin = Pj.icD(r0, 8.0f);
        r19.addView(r10, r11);
        Pj.pvs(r7, r10, r14, 18);
        PAGTextView r110 = new PAGTextView(r0);
        r110.setGravity(17);
        r110.setId(520093707);
        r110.setText(uc.icD(r0, "tt_video_download_apk"));
        r110.setTextColor(-1);
        r110.setTextSize(2, 16.0f);
        r110.setBackground(so.pvs(r0, "tt_reward_full_video_backup_btn_bg"));
        FrameLayout.LayoutParams r2 = new FrameLayout.LayoutParams(-1, Pj.icD(r0, 36.0f));
        r2.setMargins(Pj.icD(r0, 20.0f), Pj.icD(r0, 36.0f), Pj.icD(r0, 20.0f), Pj.icD(r0, 20.0f));
        r1.addView(r110, r2);
        pvs(r110, r14, r15);
        return;
    L5:
        r8 = 0;
        goto L6
    }

    static /* synthetic */ com.bytedance.sdk.openadsdk.component.reward.pvs.pvs pvs(RFEndCardBackUpLayout r0) {
        return r0.icD;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void pvs() {
        if (this.pvs == false) goto L5;
        return;
    L5:
        this.pvs = true;
        if (this.icD.icD.EAq() == true) goto L8;
    L11:
        cR r0 = this.icD.icD;
        if (r0.SJ() == false) goto L15;
        vG();
        return;
    L15:
        Jd();
        pvs(r0, this.yiw);
        return;
    L8:
        if (this.Mxy <= 1) goto L11;
        icD();
    }

    private void pvs(TextView r2, cR r3, String r4) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r3.Ca() != null) goto L6;
    L9:
        r2.setText(r4);
        return;
    L6:
        if (TextUtils.isEmpty(r3.Ca().icD()) == true) goto L9;
        r2.setText(r3.Ca().icD());
    }

    private void pvs(PAGImageView r3, cR r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r4.ea() != null) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r4.ea().pvs()) == true) goto L11;
        com.bytedance.sdk.openadsdk.qh.vG.pvs().pvs(r4.ea(), r3, r4);
        return;
    }

    private void pvs(PAGLinearLayout r4) {
        cR r0 = this.icD.icD;
        if ((r0 instanceof zM) == false) goto L10;
        List<cR> r1 = ((zM) r0).wgm().vG();
        int r2 = 0;
    L6:
        if (r2 >= r1.size()) goto L13;
        if (r2 >= 3) goto L14;
        pvs(r4, r1.get(r2), r2);
        r2 = r2 + 1;
        goto L6
    L14:
        return;
    L13:
        return;
    }

    private void pvs(PAGLinearLayout r4, int r5) {
        cR r0 = this.icD.icD;
        if ((r0 instanceof zM) == false) goto L11;
        List<cR> r1 = ((zM) r0).wgm().vG();
        int r2 = 0;
    L6:
        if (r2 >= r1.size()) goto L15;
        if (r2 >= r5) goto L16;
        if (r2 >= 3) goto L17;
        pvs(r4, r1.get(r2), r2, r5);
        r2 = r2 + 1;
        goto L6
    L17:
        return;
    L16:
        return;
    L15:
        return;
    }

    private void pvs(PAGLinearLayout r13, cR r14, int r15) {
        Context r0 = getContext();
        PAGLinearLayout r1 = new PAGLinearLayout(r0);
        r1.setOrientation(1);
        r1.setGravity(1);
        FrameLayout.LayoutParams r3 = new FrameLayout.LayoutParams(-1, -2);
        if (r15 <= 0) goto L5;
        int r7 = Pj.icD(r0, 12.0f);
    L6:
        r3.setMargins(0, r7, 0, 0);
        r1.setBackground(new pvs(r0));
        r13.addView(r1, r3);
        PAGLinearLayout r16 = new PAGLinearLayout(r0);
        r16.setOrientation(0);
        r16.setGravity(16);
        LinearLayout.LayoutParams r8 = new LinearLayout.LayoutParams(-1, -2);
        r8.topMargin = Pj.icD(r0, 20.0f);
        r8.leftMargin = Pj.icD(r0, 17.0f);
        r8.rightMargin = Pj.icD(r0, 30.0f);
        r1.addView(r16, r8);
        TTRoundRectImageView r9 = new TTRoundRectImageView(r0);
        r16.addView(r9, new FrameLayout.LayoutParams(Pj.icD(r0, 70.0f), Pj.icD(r0, 63.0f)));
        pvs(r9, r14);
        PAGLinearLayout r10 = new PAGLinearLayout(r0);
        r10.setOrientation(1);
        LinearLayout.LayoutParams r11 = new LinearLayout.LayoutParams(-1, -2);
        r11.leftMargin = Pj.icD(r0, 7.0f);
        r16.addView(r10, r11);
        PAGTextView r17 = new PAGTextView(r0);
        r17.setSingleLine(true);
        r17.setEllipsize(TextUtils.TruncateAt.END);
        r17.setTextSize(18.0f);
        r17.setTextColor(Color.parseColor("#161823"));
        r17.setGravity(8388611);
        r17.setTypeface(null, 1);
        r10.addView(r17, new FrameLayout.LayoutParams(-1, -2));
        pvs(r17, r14, r14.OhP());
        PAGTextView r18 = new PAGTextView(r0);
        r18.setSingleLine(true);
        r18.setEllipsize(TextUtils.TruncateAt.END);
        r18.setTextSize(16.0f);
        r18.setTextColor(Color.parseColor("#80161823"));
        r10.addView(r18, new FrameLayout.LayoutParams(-1, -2));
        pvs(r18, r14);
        PAGLinearLayout r19 = new PAGLinearLayout(r0);
        r19.setOrientation(0);
        r19.setGravity(16);
        r10.addView(r19, new FrameLayout.LayoutParams(-2, -2));
        PAGTextView r4 = new PAGTextView(r0);
        r4.setTextSize(16.0f);
        r4.setTextColor(Color.parseColor("#80161823"));
        r19.addView(r4, new ViewGroup.LayoutParams(-2, -2));
        TTRatingBar2 r6 = new TTRatingBar2(r0);
        LinearLayout.LayoutParams r12 = new LinearLayout.LayoutParams(-2, -2);
        r12.leftMargin = Pj.icD(r0, 8.0f);
        r19.addView(r6, r12);
        Pj.pvs(r4, r6, r14, 18);
        PAGTextView r110 = new PAGTextView(r0);
        r110.setGravity(17);
        r110.setId(520093707);
        r110.setText(uc.icD(r0, "tt_video_download_apk"));
        r110.setTextColor(-1);
        r110.setTextSize(2, 16.0f);
        r110.setBackground(so.pvs(r0, "tt_reward_full_video_backup_btn_bg"));
        FrameLayout.LayoutParams r2 = new FrameLayout.LayoutParams(-1, Pj.icD(r0, 36.0f));
        r2.setMargins(Pj.icD(r0, 20.0f), Pj.icD(r0, 22.0f), Pj.icD(r0, 20.0f), Pj.icD(r0, 20.0f));
        r1.addView(r110, r2);
        pvs(r110, r14, r15);
        return;
    L5:
        r7 = 0;
        goto L6
    }

    private void pvs(PAGLinearLayout r17, cR r18, int r19, int r20) {
        Context r3 = getContext();
        PAGLinearLayout r4 = new PAGLinearLayout(r3);
        r4.setOrientation(1);
        r4.setGravity(1);
        LinearLayout.LayoutParams r6 = new LinearLayout.LayoutParams(0, -2);
        r6.weight = 1.0f;
        if (r19 <= 0) goto L5;
        r6.setMargins(Pj.icD(r3, 12.0f), 0, 0, 0);
    L5:
        r4.setBackground(new pvs(r3));
        r17.addView(r4, r6);
        PAGLinearLayout r7 = new PAGLinearLayout(r3);
        r7.setOrientation(0);
        r7.setGravity(48);
        LinearLayout.LayoutParams r10 = new LinearLayout.LayoutParams(-1, -2);
        r10.topMargin = Pj.icD(r3, 20.0f);
        r10.leftMargin = Pj.icD(r3, 17.0f);
        r10.rightMargin = Pj.icD(r3, 30.0f);
        r4.addView(r7, r10);
        TTRoundRectImageView r13 = new TTRoundRectImageView(r3);
        r7.addView(r13, new FrameLayout.LayoutParams(Pj.icD(r3, 44.0f), Pj.icD(r3, 44.0f)));
        pvs(r13, r18);
        PAGLinearLayout r12 = new PAGLinearLayout(r3);
        r12.setOrientation(1);
        LinearLayout.LayoutParams r14 = new LinearLayout.LayoutParams(-1, -2);
        r14.leftMargin = Pj.icD(r3, 7.0f);
        r7.addView(r12, r14);
        PAGTextView r8 = new PAGTextView(r3);
        r8.setSingleLine(true);
        r8.setEllipsize(TextUtils.TruncateAt.END);
        r8.setTextSize(18.0f);
        r8.setTextColor(Color.parseColor("#161823"));
        r8.setGravity(8388611);
        r8.setTypeface(null, 1);
        r12.addView(r8, new FrameLayout.LayoutParams(-1, -2));
        pvs(r8, r18, r18.OhP());
        PAGLinearLayout r9 = new PAGLinearLayout(r3);
        r9.setOrientation(0);
        r9.setGravity(16);
        r12.addView(r9, new FrameLayout.LayoutParams(-2, -2));
        PAGTextView r11 = new PAGTextView(r3);
        r11.setTextSize(16.0f);
        r11.setTextColor(Color.parseColor("#80161823"));
        r9.addView(r11, new ViewGroup.LayoutParams(-2, -2));
        TTRatingBar2 r15 = new TTRatingBar2(r3);
        LinearLayout.LayoutParams r16 = new LinearLayout.LayoutParams(-2, -2);
        r16.leftMargin = Pj.icD(r3, 8.0f);
        r9.addView(r15, r16);
        Pj.pvs(r11, r15, r18, 18);
        PAGTextView r21 = new PAGTextView(r3);
        if (r20 != 2) goto L8;
        r21.setSingleLine(true);
    L9:
        r21.setEllipsize(TextUtils.TruncateAt.END);
        r21.setTextSize(16.0f);
        r21.setTextColor(Color.parseColor("#80161823"));
        LinearLayout.LayoutParams r5 = new LinearLayout.LayoutParams(-1, -2);
        int r22 = r10.leftMargin;
        r5.rightMargin = r22;
        r5.leftMargin = r22;
        r5.topMargin = Pj.icD(r3, 12.0f);
        r4.addView(r21, r5);
        pvs(r21, r18);
        PAGTextView r23 = new PAGTextView(r3);
        r23.setGravity(17);
        r23.setId(520093707);
        r23.setText(uc.icD(r3, "tt_video_download_apk"));
        r23.setTextColor(-1);
        r23.setTextSize(2, 16.0f);
        r23.setBackground(so.pvs(r3, "tt_reward_full_video_backup_btn_bg"));
        FrameLayout.LayoutParams r24 = new FrameLayout.LayoutParams(-1, Pj.icD(r3, 36.0f));
        r24.setMargins(Pj.icD(r3, 20.0f), Pj.icD(r3, 22.0f), Pj.icD(r3, 20.0f), Pj.icD(r3, 20.0f));
        r4.addView(r23, r24);
        pvs(r23, r18, r19);
        return;
    L8:
        r21.setLines(2);
        goto L9
    }

    private void pvs(PAGTextView r2, cR r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        String r4 = r3.rW();
        if (TextUtils.isEmpty(r4) == true) goto L8;
        r2.setText(r4);
        return;
    }

    private void pvs(PAGTextView r4, cR r5, int r6) {
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r0 = this.icD;
        com.bytedance.sdk.openadsdk.core.icD.NB r1 = r0.Gp.pvs(r0, r5);
        com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r2 = this.icD;
        r1.pvs(com.com.bytedance.overseas.sdk.pvs.Jd.pvs(r2.od, r5, r2.NB));
        if (r6 == (-1)) goto L5;
        HashMap r3 = new HashMap();
        r3.put("ad_show_order", Integer.valueOf(r6 + 1));
        r1.pvs(r3);
    L5:
        r4.setOnClickListener(r1);
        r4.setOnTouchListener(r1);
        CharSequence r7 = r5.Cwg();
        if (TextUtils.isEmpty(r7) == true) goto L9;
        r4.setText(r7);
        return;
    }

    private void pvs(cR r3, PAGTextView r4) {
        Context r0 = getContext();
        pvs(r4, r3, -1);
        TTRoundRectImageView r5 = this.vG;
        if (r5 == null) goto L5;
        LinearLayout.LayoutParams r6 = (LinearLayout.LayoutParams) r5.getLayoutParams();
        r6.setMargins(0, Pj.icD(r0, 50.0f), 0, 0);
        this.vG.setLayoutParams(r6);
    L5:
        pvs(this.vG, r3);
        TTRatingBar2 r7 = this.NB;
        if (r7 == null) goto L8;
        Pj.pvs(null, r7, r3);
    L8:
        pvs(this.Jd, r3, r3.qd());
        TextView r8 = this.sUS;
        if (r8 == null) goto L11;
        Pj.pvs(r8, r3, getContext(), "tt_comment_num_backup");
    L11:
        this.so.setOnClickListener(new AnonymousClass1(this));
    }

    private void vG() {
        Context r0 = getContext();
        setBackgroundColor(-16777216);
        PAGImageView r1 = new PAGImageView(r0);
        r1.setId(kj.so);
        r1.setVisibility(8);
        addView(r1, new FrameLayout.LayoutParams(-1, -1));
        View r2 = new SSWebView(r0, true);
        r2.setVisibility(8);
        r2.setId(kj.Mxy);
        addView(r2, new FrameLayout.LayoutParams(-1, -1));
    }

    public void pvs(com.bytedance.sdk.openadsdk.component.reward.pvs.pvs r1) {
        this.icD = r1;
        if (r1.icD.SJ() == false) goto L6;
        pvs();
        return;
    }

    public void setShownAdCount(int r1) {
        this.Mxy = r1;
    }

    @Override // android.view.View
    public void setVisibility(int r1) {
        super.setVisibility(r1);
        if (r1 != 0) goto L6;
        pvs();
        return;
    }
}
