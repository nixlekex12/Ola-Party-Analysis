package com.bytedance.sdk.openadsdk.component.view;

import android.content.Context;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.widget.DSPAdChoice;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;

/* JADX INFO: loaded from: classes2.dex */
public class PAGAppOpenBaseLayout extends PAGRelativeLayout {
    PAGLogoView Jd;
    DSPAdChoice Ju;
    final PAGAppOpenTopBarView Mxy;
    ButtonFlash NB;
    TTRoundRectImageView Wyp;
    PAGFrameLayout icD;
    PAGTextView kj;
    PAGImageView pvs;
    PAGTextView qh;
    PAGLinearLayout sUS;
    PAGTextView so;
    PAGImageView vG;
    TTRoundRectImageView yiw;

    public PAGAppOpenBaseLayout(Context r2) {
        super(r2);
        this.Mxy = new PAGAppOpenTopBarView(r2);
    }

    public PAGLogoView getAdLogo() {
        return this.Jd;
    }

    public TTRoundRectImageView getAppIcon() {
        return this.yiw;
    }

    public PAGTextView getAppName() {
        return this.so;
    }

    public PAGImageView getBackImage() {
        return this.pvs;
    }

    public ButtonFlash getClickButton() {
        return this.NB;
    }

    public PAGTextView getContent() {
        return this.kj;
    }

    public DSPAdChoice getDspAdChoice() {
        return this.Ju;
    }

    public TTRoundRectImageView getIconOnlyView() {
        return this.Wyp;
    }

    public PAGImageView getImageView() {
        return this.vG;
    }

    public PAGTextView getTitle() {
        return this.qh;
    }

    public TextView getTopDisLike() {
        PAGAppOpenTopBarView r0 = this.Mxy;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.getTopDislike();
    }

    public TextView getTopSkip() {
        PAGAppOpenTopBarView r0 = this.Mxy;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.getTopSkip();
    }

    public PAGLinearLayout getUserInfo() {
        return this.sUS;
    }

    public PAGFrameLayout getVideoContainer() {
        return this.icD;
    }
}
