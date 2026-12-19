package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.PorterDuff;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.dynamic.vG.so;
import com.bytedance.sdk.component.utils.uc;

/* JADX INFO: loaded from: classes.dex */
public class DynamicLogoUnion extends DynamicBaseWidgetImp {
    public DynamicLogoUnion(Context r1, DynamicRootView r2, so r3) {
        super(r1, r2, r3);
        ImageView r4 = new ImageView(r1);
        this.bNS = r4;
        r4.setTag(Integer.valueOf(getClickArea()));
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L5;
        this.so = Math.max(r2.getLogoUnionHeight(), this.so);
    L5:
        addView(this.bNS, getWidgetLayoutParams());
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Jd
    public boolean Mxy() {
        super.Mxy();
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == false) goto L5;
        ((ImageView) this.bNS).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        ImageView r0 = (ImageView) this.bNS;
        Context r1 = getContext();
        String r2 = "tt_ad_logo_reward_full";
    L6:
        r0.setImageResource(uc.Jd(r1, r2));
        ((ImageView) this.bNS).setColorFilter(this.kj.yiw(), PorterDuff.Mode.SRC_IN);
        return true;
    L5:
        r0 = (ImageView) this.bNS;
        r1 = getContext();
        r2 = "tt_ad_logo";
        goto L6
    }
}
