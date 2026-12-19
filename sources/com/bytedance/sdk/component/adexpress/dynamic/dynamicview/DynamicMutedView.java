package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.Jd.sUS;
import com.bytedance.sdk.component.adexpress.dynamic.vG.so;
import com.bytedance.sdk.component.utils.uc;

/* JADX INFO: loaded from: classes.dex */
public class DynamicMutedView extends DynamicBaseWidgetImp implements com.bytedance.sdk.component.adexpress.dynamic.icD {
    public DynamicMutedView(Context r1, DynamicRootView r2, so r3) {
        super(r1, r2, r3);
        ImageView r4 = new ImageView(r1);
        this.bNS = r4;
        r4.setTag(5);
        addView(this.bNS, getWidgetLayoutParams());
        r2.setMuteListener(this);
        if (r2.getRenderRequest() != null) goto L5;
        return;
    L5:
        if (r2.getRenderRequest().dyT() == true) goto L9;
        this.bNS.setVisibility(8);
        setVisibility(8);
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Jd
    public boolean Mxy() {
        super.Mxy();
        if (sUS.icD(this.IP.getRenderRequest().Jd()) == false) goto L5;
        ImageView r0 = (ImageView) this.bNS;
        ImageView.ScaleType r1 = ImageView.ScaleType.FIT_CENTER;
    L6:
        r0.setScaleType(r1);
        setSoundMute(this.IP.icD);
        GradientDrawable r2 = (GradientDrawable) uc.vG(getContext(), "tt_ad_skip_btn_bg");
        r2.setCornerRadius(this.so / 2);
        r2.setColor(this.kj.Gp());
        ((ImageView) this.bNS).setBackgroundDrawable(r2);
        return true;
    L5:
        r0 = (ImageView) this.bNS;
        r1 = ImageView.ScaleType.CENTER;
        goto L6
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget
    public boolean NB() {
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.icD
    public void setSoundMute(boolean r2) {
        if (sUS.icD(this.IP.getRenderRequest().Jd()) == false) goto L8;
        if (r2 == false) goto L6;
        Context r3 = getContext();
        String r0 = "tt_reward_full_mute";
    L7:
        int r4 = uc.Jd(r3, r0);
        ((ImageView) this.bNS).setImageResource(r4);
        if (((ImageView) this.bNS).getDrawable() == null) goto L15;
        ((ImageView) this.bNS).getDrawable().setAutoMirrored(true);
        return;
    L15:
        return;
    L6:
        r3 = getContext();
        r0 = "tt_reward_full_unmute";
        goto L7
    L8:
        if (r2 == false) goto L10;
        r3 = getContext();
        r0 = "tt_mute";
        goto L7
    L10:
        r3 = getContext();
        r0 = "tt_unmute";
        goto L7
    }
}
