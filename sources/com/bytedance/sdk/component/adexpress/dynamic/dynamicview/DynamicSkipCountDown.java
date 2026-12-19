package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.dynamic.vG.so;
import com.bytedance.sdk.component.utils.uc;

/* JADX INFO: loaded from: classes.dex */
public class DynamicSkipCountDown extends DynamicButton implements com.bytedance.sdk.component.adexpress.dynamic.vG {
    public DynamicSkipCountDown(Context r1, DynamicRootView r2, so r3) {
        super(r1, r2, r3);
        r2.setTimeOutListener(this);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicButton, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp
    protected FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r1, int r2) {
        super.onMeasure(r1, r2);
        if (TextUtils.isEmpty(((TextView) this.bNS).getText()) == false) goto L6;
        setMeasuredDimension(0, this.so);
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.vG
    public void pvs(CharSequence r2, boolean r3, int r4, boolean r5) {
        if (r4 == 0) goto L4;
        ((TextView) this.bNS).setText(" | " + String.format(uc.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), "tt_reward_full_skip_count_down"), new Object[]{Integer.valueOf(r4)}));
    L7:
        requestLayout();
        return;
    L4:
        if (getParent() == null) goto L7;
        ((ViewGroup) getParent()).removeView(this);
        goto L7
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget
    public void sUS() {
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(this.yiw, this.so);
        int r1 = this.Mxy;
        r0.leftMargin = r1;
        r0.gravity = 16;
        r0.setMarginStart(r1);
        r0.setMarginEnd(r0.rightMargin);
        setLayoutParams(r0);
    }
}
