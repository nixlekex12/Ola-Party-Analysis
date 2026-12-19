package com.bytedance.sdk.openadsdk.component.reward.view;

import android.content.Context;
import android.graphics.Color;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGProgressBar;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;
import com.bytedance.sdk.openadsdk.core.widget.TwoSemicirclesView;
import com.bytedance.sdk.openadsdk.utils.Pj;

/* JADX INFO: loaded from: classes2.dex */
public class PAGLoadingBaseLayout extends PAGRelativeLayout {
    PAGTextView Jd;
    PAGLogoView NB;
    PAGTextView icD;
    TTRoundRectImageView pvs;
    PAGLinearLayout sUS;
    TwoSemicirclesView so;
    PAGProgressBar vG;
    TwoSemicirclesView yiw;

    public PAGLoadingBaseLayout(@NonNull Context r2) {
        super(r2);
        setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        setBackgroundColor(Color.parseColor("#161823"));
    }

    @Nullable
    public TwoSemicirclesView getInnerCircle() {
        return this.yiw;
    }

    @Nullable
    public PAGTextView getLoadingAppName() {
        return this.icD;
    }

    @Nullable
    public TTRoundRectImageView getLoadingIcon() {
        return this.pvs;
    }

    @Nullable
    public PAGLogoView getLoadingLogo() {
        return this.NB;
    }

    @Nullable
    public PAGProgressBar getLoadingProgressBar() {
        return this.vG;
    }

    @Nullable
    public PAGTextView getLoadingProgressNumber() {
        return this.Jd;
    }

    @Nullable
    public TwoSemicirclesView getOuterCircle() {
        return this.so;
    }

    @Nullable
    public PAGLinearLayout getWaveContainer() {
        return this.sUS;
    }

    public void pvs(Context r4) {
        this.NB = new PAGLogoView(r4);
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-2, Pj.icD(r4, 14.0f));
        r0.setMarginStart(Pj.icD(r4, 20.0f));
        r0.leftMargin = Pj.icD(r4, 20.0f);
        r0.bottomMargin = Pj.icD(r4, 20.0f);
        r0.addRule(12);
        this.NB.setLayoutParams(r0);
    }
}
