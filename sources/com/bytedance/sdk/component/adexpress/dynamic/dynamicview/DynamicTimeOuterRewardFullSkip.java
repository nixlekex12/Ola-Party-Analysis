package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.dynamic.vG.so;
import com.bytedance.sdk.component.utils.uc;

/* JADX INFO: loaded from: classes.dex */
public class DynamicTimeOuterRewardFullSkip extends DynamicBaseWidgetImp implements com.bytedance.sdk.component.adexpress.dynamic.vG {
    private boolean pvs;

    public DynamicTimeOuterRewardFullSkip(Context r1, DynamicRootView r2, so r3) {
        super(r1, r2, r3);
        if (r2.getRenderRequest() == null) goto L5;
        this.pvs = r2.getRenderRequest().Ju();
    L5:
        this.yiw = this.so;
        ImageView r4 = new ImageView(r1);
        this.bNS = r4;
        r4.setTag(Integer.valueOf(getClickArea()));
        addView(this.bNS, getWidgetLayoutParams());
        r2.setTimeOutListener(this);
        if (r2.getRenderRequest() != null) goto L8;
        return;
    L8:
        if (r2.getRenderRequest().dyT() == true) goto L12;
        this.bNS.setVisibility(8);
        setVisibility(8);
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Jd
    public boolean Mxy() {
        super.Mxy();
        ((ImageView) this.bNS).setScaleType(ImageView.ScaleType.CENTER_CROP);
        GradientDrawable r0 = (GradientDrawable) uc.vG(getContext(), "tt_ad_skip_btn_bg");
        r0.setCornerRadius(this.so / 2);
        r0.setColor(this.kj.Gp());
        ((ImageView) this.bNS).setBackgroundDrawable(r0);
        if (this.pvs == false) goto L5;
        Context r1 = getContext();
        String r2 = "tt_close_move_details_normal";
    L6:
        ((ImageView) this.bNS).setImageResource(uc.Jd(r1, r2));
        setVisibility(8);
        return true;
    L5:
        r1 = getContext();
        r2 = "tt_skip_btn_wrapper";
        goto L6
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.vG
    public void pvs(CharSequence r1, boolean r2, int r3, boolean r4) {
        int r5 = 0;
        if (r2 == true) goto L8;
        if (r4 == true) goto L8;
        r5 = 8;
    L8:
        setVisibility(r5);
    }
}
