package com.bytedance.sdk.openadsdk.component.reward.top;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.adexpress.Jd;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.mnm;
import com.bytedance.sdk.openadsdk.core.model.cR;
import com.bytedance.sdk.openadsdk.core.model.rCZ;
import com.bytedance.sdk.openadsdk.core.widget.ShadowImageView;
import com.bytedance.sdk.openadsdk.core.widget.ShadowTextView;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.so;

/* JADX INFO: loaded from: classes2.dex */
public class TopLayoutDislike2 extends PAGLinearLayout implements pvs<TopLayoutDislike2> {
    private PAGImageView IP;
    private TextView Jd;
    private boolean Ju;
    private icD Mxy;
    private int NB;
    private boolean Wyp;
    private ImageView icD;
    private CharSequence kj;
    private View pvs;
    private boolean qh;
    private int sUS;
    private boolean so;
    private ShadowImageView vG;
    private boolean yiw;

    public TopLayoutDislike2(@NonNull Context r2) {
        this(r2, null);
    }

    public TopLayoutDislike2(@NonNull Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public TopLayoutDislike2(@NonNull Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.kj = "";
        setOrientation(0);
    }

    static /* synthetic */ ShadowImageView Jd(TopLayoutDislike2 r0) {
        return r0.vG;
    }

    static /* synthetic */ boolean icD(TopLayoutDislike2 r0) {
        return r0.so;
    }

    static /* synthetic */ icD pvs(TopLayoutDislike2 r0) {
        return r0.Mxy;
    }

    private void pvs(boolean r4) {
        if (this.qh == false) goto L6;
        return;
    L6:
        if (this.Wyp == false) goto L9;
        this.icD.setVisibility(8);
        this.Jd.setVisibility(0);
        return;
    L9:
        if (r4 == false) goto L12;
        this.Jd.setVisibility(0);
        this.icD.setVisibility(8);
        return;
    L12:
        this.Jd.setVisibility(8);
        this.icD.setVisibility(0);
    }

    static /* synthetic */ boolean pvs(TopLayoutDislike2 r0, boolean r1) {
        r0.so = r1;
        return r1;
    }

    private void so() {
        View r0 = this.pvs;
        if (r0 == null) goto L5;
        r0.setOnClickListener(new AnonymousClass1(this));
    L5:
        ShadowImageView r1 = this.vG;
        if (r1 == null) goto L8;
        r1.setOnClickListener(new AnonymousClass2(this));
    L8:
        View r2 = this.icD;
        if (r2 == null) goto L12;
        View.OnClickListener r3 = new AnonymousClass3(this);
    L11:
        r2.setOnClickListener(r3);
    L15:
        PAGImageView r4 = this.IP;
        if (r4 == null) goto L19;
        r4.setOnClickListener(new AnonymousClass5(this));
        return;
    L19:
        return;
    L12:
        r2 = this.Jd;
        if (r2 == null) goto L15;
        r3 = new AnonymousClass4(this);
        goto L11
    }

    static /* synthetic */ ImageView vG(TopLayoutDislike2 r0) {
        return r0.icD;
    }

    private void yiw() {
        this.vG = new ShadowImageView(getContext());
        LinearLayout.LayoutParams r0 = new LinearLayout.LayoutParams(Pj.icD(getContext(), 28.0f), Pj.icD(getContext(), 28.0f));
        r0.leftMargin = Pj.icD(getContext(), 16.0f);
        r0.topMargin = Pj.icD(getContext(), 20.0f);
        this.vG.setLayoutParams(r0);
        this.vG.setScaleType(ImageView.ScaleType.CENTER);
        ShadowImageView r1 = new ShadowImageView(getContext());
        this.pvs = r1;
        r1.setId(520093713);
        LinearLayout.LayoutParams r2 = new LinearLayout.LayoutParams(Pj.icD(getContext(), 28.0f), Pj.icD(getContext(), 28.0f));
        r2.topMargin = Pj.icD(getContext(), 20.0f);
        r2.leftMargin = Pj.icD(getContext(), 16.0f);
        this.pvs.setLayoutParams(r2);
        ((ImageView) this.pvs).setScaleType(ImageView.ScaleType.CENTER);
        View r3 = new View(getContext());
        LinearLayout.LayoutParams r5 = new LinearLayout.LayoutParams(0, 0);
        r5.weight = 1.0f;
        r3.setLayoutParams(r5);
        ShadowTextView r6 = new ShadowTextView(getContext());
        this.Jd = r6;
        r6.setId(520093714);
        LinearLayout.LayoutParams r7 = new LinearLayout.LayoutParams(-2, Pj.icD(getContext(), 28.0f));
        r7.topMargin = Pj.icD(getContext(), 20.0f);
        int r8 = Pj.icD(getContext(), 16.0f);
        r2.rightMargin = r8;
        r7.rightMargin = r8;
        this.Jd.setLayoutParams(r7);
        this.Jd.setGravity(17);
        this.Jd.setTextColor(-1);
        this.Jd.setTextSize(14.0f);
        this.Jd.setVisibility(8);
        this.icD = new ShadowImageView(getContext());
        LinearLayout.LayoutParams r4 = new LinearLayout.LayoutParams(Pj.icD(getContext(), 28.0f), Pj.icD(getContext(), 28.0f));
        r4.topMargin = Pj.icD(getContext(), 20.0f);
        r4.rightMargin = Pj.icD(getContext(), 16.0f);
        this.icD.setLayoutParams(r4);
        this.icD.setPadding(Pj.icD(getContext(), 4.0f), Pj.icD(getContext(), 4.0f), Pj.icD(getContext(), 4.0f), Pj.icD(getContext(), 4.0f));
        this.icD.setScaleType(ImageView.ScaleType.CENTER_CROP);
        PAGImageView r9 = new PAGImageView(getContext());
        this.IP = r9;
        r9.setId(520093708);
        this.IP.setPadding(Pj.icD(getContext(), 8.0f), Pj.icD(getContext(), 8.0f), Pj.icD(getContext(), 8.0f), Pj.icD(getContext(), 8.0f));
        FrameLayout.LayoutParams r10 = new FrameLayout.LayoutParams(Pj.icD(getContext(), 28.0f), Pj.icD(getContext(), 28.0f));
        r10.gravity = 8388661;
        r10.topMargin = Pj.icD(getContext(), 20.0f);
        r10.rightMargin = Pj.icD(getContext(), 24.0f);
        this.IP.setBackground(so.pvs(getContext(), "tt_mute_btn_bg"));
        this.IP.setLayoutParams(r10);
        this.IP.setImageResource(uc.Jd(getContext(), "tt_video_close_drawable"));
        this.IP.setContentDescription(uc.pvs(getContext(), "tt_ad_close_text"));
        this.IP.setVisibility(8);
        addView(this.vG);
        addView(this.pvs);
        addView(r3);
        addView(this.Jd);
        addView(this.icD);
        addView(this.IP);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.pvs
    public void Jd() {
        this.Jd.setVisibility(0);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.pvs
    public void NB() {
        ImageView r0 = this.icD;
        if (r0 == null) goto L5;
        r0.setVisibility(0);
    L5:
        this.Jd.setVisibility(8);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.pvs
    public View getCloseButton() {
        return this.IP;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.pvs
    public void icD() {
        ShadowImageView r0 = this.vG;
        if (r0 == null) goto L6;
        r0.performClick();
        return;
    }

    public TopLayoutDislike2 pvs(@NonNull cR r7) {
        yiw();
        this.pvs.setVisibility(0);
        ((ImageView) this.pvs).setImageResource(uc.Jd(mnm.pvs(), "tt_reward_full_feedback"));
        this.icD.setImageResource(uc.Jd(mnm.pvs(), "tt_skip_btn"));
        if (this.icD.getDrawable() == null) goto L5;
        this.icD.getDrawable().setAutoMirrored(true);
    L5:
        this.icD.setVisibility(8);
        if (r7.od() != null) goto L8;
        int r0 = 0;
    L9:
        this.NB = r0;
        if (com.bytedance.sdk.openadsdk.core.model.mnm.vG(r7) == false) goto L16;
        if (r7.Mxy() == null) goto L16;
        long r4 = r7.Mxy().icD();
    L14:
        this.NB = (int) r4;
    L21:
        if (this.NB > 0) goto L24;
        this.NB = 10;
    L24:
        if (r7.VLm() == 8) goto L26;
    L28:
        int r1 = mnm.Jd().Wyp(r7.jlb().getCodeId());
    L29:
        this.sUS = r1;
        if (rCZ.qh(r7) == false) goto L32;
        this.sUS = mnm.Jd().pvs(String.valueOf(r7.yTz()), r7.FJ());
        this.NB = r7.AEt();
    L32:
        int r2 = this.sUS;
        if (r2 != (-1)) goto L35;
    L38:
        boolean r3 = true;
    L39:
        this.Wyp = r3;
        if (r7.SJ() == false) goto L42;
        this.pvs.setVisibility(8);
        this.yiw = true;
    L42:
        this.Jd.setVisibility(0);
        this.Jd.setText("");
        this.Jd.setEnabled(false);
        this.Jd.setClickable(false);
        so();
        return this;
    L35:
        if (r2 >= this.NB) goto L38;
        r3 = false;
        goto L39
    L26:
        if (r7.jlb() == null) goto L28;
        r1 = mnm.Jd().zM(r7.jlb().getCodeId());
    L16:
        if (com.bytedance.sdk.openadsdk.core.model.mnm.Jd(r7) == false) goto L21;
        if (r7.Mxy() == null) goto L21;
        r4 = r7.Mxy().Jd();
        goto L14
    L8:
        r0 = ((int) r7.od().sUS()) * r7.od().OT();
        goto L9
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.pvs
    public void pvs() {
        ImageView r0 = this.icD;
        if (r0 == null) goto L5;
        r0.performClick();
    L5:
        TextView r1 = this.Jd;
        if (r1 == null) goto L9;
        r1.performClick();
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.pvs
    @SuppressLint({"SetTextI18n"})
    public void pvs(CharSequence r5, CharSequence r6) {
        if (TextUtils.isEmpty(r5) == true) goto L6;
        this.kj = r5;
    L6:
        if (this.icD != null) goto L8;
        return;
    L8:
        this.Ju = true;
        if (this.Wyp == false) goto L12;
        this.Jd.setText(this.kj + "s");
        pvs(false);
        return;
    L12:
        String r7 = (String) this.kj;
        int r2 = this.sUS;     // Catch: Exception -> L27
        if (r2 != 0) goto L17;
        int r8 = Integer.parseInt(r7);     // Catch: Exception -> L27
    L18:
        if (r8 > 0) goto L20;
        this.Jd.setText(this.kj + "s");
        pvs(false);
        return;
    L20:
        if (this.sUS != 0) goto L23;
        pvs(false);
        return;
    L23:
        this.Jd.setText(String.format(uc.pvs(Jd.pvs(), "tt_reward_full_skip"), new Object[]{Integer.valueOf(r8)}));
        pvs(true);
        return;
    L17:
        r8 = r2 - (this.NB - Integer.parseInt(r7));
        goto L18
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.pvs
    public void sUS() {
        vG();
        this.icD.setVisibility(8);
        this.IP.setVisibility(0);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.pvs
    public void setListener(icD r1) {
        this.Mxy = r1;
    }

    public void setShouldShowSkipTime(boolean r1) {
        this.Wyp = r1;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.pvs
    public void setShowDislike(boolean r3) {
        View r0 = this.pvs;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.yiw == true) goto L12;
        if (r3 == false) goto L8;
        int r4 = 0;
    L9:
        r0.setVisibility(r4);
        return;
    L8:
        r4 = 8;
        goto L9
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.pvs
    public void setShowSkip(boolean r5) {
        TextView r0 = this.Jd;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r5 == true) goto L8;
        r0.setText("");
    L8:
        if (this.icD.getVisibility() != 4) goto L10;
        return;
    L10:
        this.qh = !r5;
        ImageView r1 = this.icD;
        int r2 = 0;
        if (r5 == true) goto L13;
    L15:
        int r3 = 8;
    L16:
        r1.setVisibility(r3);
        TextView r4 = this.Jd;
        if (r5 == true) goto L20;
        r2 = 8;
    L20:
        r4.setVisibility(r2);
        return;
    L13:
        if (this.Ju == false) goto L15;
        r3 = 0;
        goto L16
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.pvs
    public void setShowSound(boolean r2) {
        ShadowImageView r0 = this.vG;
        if (r0 == null) goto L9;
        if (r2 == false) goto L6;
        int r3 = 0;
    L7:
        r0.setVisibility(r3);
        return;
    L6:
        r3 = 8;
        goto L7
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.pvs
    public void setSkipEnable(boolean r2) {
        ImageView r0 = this.icD;
        if (r0 == null) goto L6;
        r0.setEnabled(r2);
        this.icD.setClickable(r2);
        return;
    L6:
        TextView r1 = this.Jd;
        if (r1 == null) goto L10;
        r1.setEnabled(r2);
        this.Jd.setClickable(r2);
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.pvs
    public void setSkipText(CharSequence r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        return;
    L5:
        this.Jd.setText(r2);
        ImageView r3 = this.icD;
        if (r3 == null) goto L9;
        r3.setVisibility(8);
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.pvs
    public void setSoundMute(boolean r2) {
        this.so = r2;
        if (this.icD == null) goto L8;
        if (r2 == false) goto L6;
        Context r3 = getContext();
        String r0 = "tt_reward_full_mute";
    L7:
        Drawable r4 = uc.vG(r3, r0);
    L12:
        this.vG.setImageDrawable(r4);
        if (this.vG.getDrawable() == null) goto L16;
        this.vG.getDrawable().setAutoMirrored(true);
        return;
    L16:
        return;
    L6:
        r3 = getContext();
        r0 = "tt_reward_full_unmute";
        goto L7
    L8:
        if (r2 == false) goto L10;
        Context r5 = getContext();
        String r1 = "tt_mute_wrapper";
    L11:
        r4 = so.pvs(r5, r1);
        goto L12
    L10:
        r5 = getContext();
        r1 = "tt_unmute_wrapper";
        goto L11
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.pvs
    public void vG() {
        this.Jd.setWidth(20);
        this.Jd.setVisibility(4);
        this.icD.setVisibility(4);
        this.qh = true;
    }
}
