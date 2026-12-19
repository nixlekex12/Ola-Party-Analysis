package com.bytedance.sdk.openadsdk.layout;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.utils.so;

/* JADX INFO: loaded from: classes2.dex */
public abstract class TTInteractionStyleBaseFrameLayout extends PAGFrameLayout {
    protected PAGTextView Jd;
    protected PAGTextView NB;
    protected PAGImageView icD;
    protected PAGFrameLayout pvs;
    protected PAGTextView sUS;
    protected TTRoundRectImageView vG;

    public TTInteractionStyleBaseFrameLayout(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        pvs(r1);
    }

    protected PAGTextView Jd(Context r3) {
        PAGTextView r0 = new PAGTextView(r3);
        r0.setBackground(so.pvs(r3, "tt_backup_btn_1"));
        r0.setGravity(17);
        r0.setText(uc.icD(r3, "tt_video_download_apk"));
        r0.setTextColor(-1);
        r0.setTextSize(2, 14.0f);
        return r0;
    }

    protected PAGFrameLayout NB(Context r2) {
        return new PAGFrameLayout(r2);
    }

    public FrameLayout getTtAdContainer() {
        return this.pvs;
    }

    public TextView getTtFullAdAppName() {
        return this.Jd;
    }

    public TextView getTtFullAdDesc() {
        return this.NB;
    }

    public TextView getTtFullAdDownload() {
        return this.sUS;
    }

    public TTRoundRectImageView getTtFullAdIcon() {
        return this.vG;
    }

    public ImageView getTtFullImg() {
        return this.icD;
    }

    protected PAGTextView icD(Context r3) {
        PAGTextView r0 = new PAGTextView(r3);
        r0.setEllipsize(TextUtils.TruncateAt.END);
        r0.setMaxLines(1);
        r0.setTextColor(Color.parseColor("#FF999999"));
        r0.setTextSize(2, 16.0f);
        return r0;
    }

    protected abstract void pvs(Context r1);

    protected PAGImageView sUS(Context r2) {
        PAGImageView r0 = new PAGImageView(r2);
        r0.setScaleType(ImageView.ScaleType.FIT_CENTER);
        return r0;
    }

    protected PAGLogoView so(Context r2) {
        PAGLogoView r0 = new PAGLogoView(r2);
        r0.setId(520093739);
        return r0;
    }

    protected PAGTextView vG(Context r3) {
        PAGTextView r0 = new PAGTextView(r3);
        r0.setEllipsize(TextUtils.TruncateAt.END);
        r0.setMaxLines(1);
        r0.setSingleLine();
        r0.setTextColor(Color.parseColor("#FF999999"));
        r0.setTextSize(2, 12.0f);
        return r0;
    }

    protected TTRoundRectImageView yiw(Context r2) {
        TTRoundRectImageView r0 = new TTRoundRectImageView(r2);
        r0.setScaleType(ImageView.ScaleType.FIT_XY);
        r0.setBackgroundColor(0);
        return r0;
    }
}
