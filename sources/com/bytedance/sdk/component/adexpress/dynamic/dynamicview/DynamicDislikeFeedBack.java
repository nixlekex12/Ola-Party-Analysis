package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.Jd.yiw;
import com.bytedance.sdk.component.adexpress.dynamic.vG.so;
import com.bytedance.sdk.component.utils.uc;

/* JADX INFO: loaded from: classes.dex */
public class DynamicDislikeFeedBack extends DynamicBaseWidgetImp {
    public DynamicDislikeFeedBack(Context r1, DynamicRootView r2, so r3) {
        super(r1, r2, r3);
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L5;
        ImageView r4 = new ImageView(r1);
        this.bNS = r4;
        r4.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.yiw = this.so;
    L6:
        this.bNS.setTag(3);
        addView(this.bNS, getWidgetLayoutParams());
        r2.setDislikeView(this.bNS);
        if (r2.getRenderRequest() != null) goto L9;
        return;
    L9:
        if (r2.getRenderRequest().so() == true) goto L11;
    L12:
        this.bNS.setVisibility(8);
        setVisibility(8);
        return;
    L11:
        if (r2.getRenderRequest().dyT() == false) goto L12;
        return;
    L5:
        this.bNS = new TextView(r1);
        goto L6
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Jd
    public boolean Mxy() {
        super.Mxy();
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L6;
        GradientDrawable r0 = (GradientDrawable) uc.vG(getContext(), "tt_ad_skip_btn_bg");
        r0.setCornerRadius(this.so / 2);
        r0.setColor(this.kj.Gp());
        ((ImageView) this.bNS).setBackgroundDrawable(r0);
        ((ImageView) this.bNS).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        ((ImageView) this.bNS).setImageResource(uc.Jd(getContext(), "tt_reward_full_feedback"));
        return true;
    L6:
        ((TextView) this.bNS).setText(getText());
        this.bNS.setTextAlignment(this.kj.so());
        ((TextView) this.bNS).setTextColor(this.kj.yiw());
        ((TextView) this.bNS).setTextSize(this.kj.NB());
        this.bNS.setBackground(getBackgroundDrawable());
        if (this.kj.OT() == true) goto L10;
        ((TextView) this.bNS).setMaxLines(1);
        ((TextView) this.bNS).setGravity(17);
    L9:
        ((TextView) this.bNS).setEllipsize(TextUtils.TruncateAt.END);
    L13:
        this.bNS.setPadding((int) yiw.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), this.kj.vG()), (int) yiw.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), this.kj.icD()), (int) yiw.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), this.kj.Jd()), (int) yiw.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), this.kj.pvs()));
        ((TextView) this.bNS).setGravity(17);
        return true;
    L10:
        int r1 = this.kj.ny();
        if (r1 <= 0) goto L13;
        ((TextView) this.bNS).setLines(r1);
        goto L9
    }

    public String getText() {
        return uc.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), "tt_reward_feedback");
    }
}
