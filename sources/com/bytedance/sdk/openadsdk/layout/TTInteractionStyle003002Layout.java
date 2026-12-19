package com.bytedance.sdk.openadsdk.layout;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.Pj;
import com.bytedance.sdk.openadsdk.utils.kj;

/* JADX INFO: loaded from: classes2.dex */
public class TTInteractionStyle003002Layout extends TTInteractionStyleBaseFrameLayout {
    private PAGTextView so;
    private PAGImageView yiw;

    public TTInteractionStyle003002Layout(Context r2) {
        this(r2, null);
    }

    public TTInteractionStyle003002Layout(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public TTInteractionStyle003002Layout(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    public PAGTextView getTtBuDescTV() {
        return this.so;
    }

    public PAGImageView getTtBuImg() {
        return this.yiw;
    }

    @Override // com.bytedance.sdk.openadsdk.layout.TTInteractionStyleBaseFrameLayout
    protected void pvs(Context r6) {
        int r0 = Pj.icD(r6, 6.0f);
        setPadding(r0, r0, r0, r0);
        PAGFrameLayout r1 = NB(r6);
        this.pvs = r1;
        r1.setId(kj.Tdd);
        FrameLayout.LayoutParams r2 = new FrameLayout.LayoutParams(-1, -1);
        int r3 = Pj.icD(r6, 26.0f);
        r2.topMargin = r3;
        this.pvs.setLayoutParams(r2);
        addView(this.pvs);
        PAGImageView r4 = new PAGImageView(r6);
        this.yiw = r4;
        r4.setId(kj.ABo);
        this.yiw.setScaleType(ImageView.ScaleType.FIT_CENTER);
        FrameLayout.LayoutParams r5 = new FrameLayout.LayoutParams(-1, -1);
        r5.topMargin = r3;
        this.yiw.setLayoutParams(r5);
        addView(this.yiw);
        PAGLogoView r7 = so(r6);
        FrameLayout.LayoutParams r8 = new FrameLayout.LayoutParams(-2, -2);
        r8.gravity = 80;
        int r9 = Pj.icD(r6, 10.0f);
        r8.leftMargin = r9;
        r8.topMargin = r9;
        r8.bottomMargin = r9;
        r7.setLayoutParams(r8);
        addView(r7);
        PAGLinearLayout r10 = new PAGLinearLayout(r6);
        r10.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        r10.setOrientation(0);
        r10.setGravity(17);
        addView(r10);
        PAGTextView r11 = new PAGTextView(r6);
        this.so = r11;
        r11.setId(kj.RKd);
        this.so.setEllipsize(TextUtils.TruncateAt.END);
        this.so.setMaxLines(1);
        this.so.setTextColor(-1);
        this.so.setTextSize(2, 12.0f);
        LinearLayout.LayoutParams r12 = new LinearLayout.LayoutParams(0, -2);
        r12.weight = 1.0f;
        this.so.setLayoutParams(r12);
        r10.addView(this.so);
    }
}
