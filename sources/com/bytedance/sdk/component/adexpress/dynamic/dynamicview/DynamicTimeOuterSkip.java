package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.dynamic.vG.so;
import com.bytedance.sdk.component.utils.uc;

/* JADX INFO: loaded from: classes.dex */
public class DynamicTimeOuterSkip extends DynamicButton implements com.bytedance.sdk.component.adexpress.dynamic.vG {
    private boolean pvs;

    public DynamicTimeOuterSkip(Context r1, DynamicRootView r2, so r3) {
        super(r1, r2, r3);
        r2.setTimeOutListener(this);
        if (r2.getRenderRequest() == null) goto L6;
        this.pvs = r2.getRenderRequest().Ju();
        return;
    }

    private String pvs(boolean r4) {
        String r0 = uc.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), "tt_reward_screen_skip_tx");
        if ("skip-with-time-skip-btn".equals(this.Ju.Wyp().icD()) == true) goto L5;
        return r0;
    L5:
        if (com.bytedance.sdk.component.adexpress.Jd.icD() == true) goto L7;
    L9:
        if (r4 == false) goto L12;
        return r0;
    L12:
        return "| ".concat(String.valueOf(r0));
    L7:
        if (this.pvs == false) goto L9;
        r0 = "X";
        goto L9
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicButton, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Jd
    public boolean Mxy() {
        super.Mxy();
        if (TextUtils.equals(this.Ju.Wyp().icD(), "skip-with-time-skip-btn") == false) goto L7;
        ((TextView) this.bNS).setText("");
        return true;
    L7:
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r1, int r2) {
        super.onMeasure(r1, r2);
        if (TextUtils.isEmpty(((TextView) this.bNS).getText()) == false) goto L6;
        setMeasuredDimension(0, this.so);
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.vG
    public void pvs(CharSequence r1, boolean r2, int r3, boolean r4) {
        int r5 = 0;
        if (r2 == false) goto L5;
        ((TextView) this.bNS).setText(pvs(r4));
    L10:
        setVisibility(r5);
        return;
    L5:
        if (r4 == false) goto L7;
        ((TextView) this.bNS).setText(pvs(r4));
    L7:
        if (r4 == true) goto L10;
        r5 = 8;
        goto L10
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget
    public void sUS() {
        if (TextUtils.equals("skip-with-time-skip-btn", this.Ju.Wyp().icD()) == false) goto L5;
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(this.yiw, this.so);
        r0.gravity = 8388629;
        setLayoutParams(r0);
        this.bNS.setTextAlignment(1);
        ((TextView) this.bNS).setGravity(17);
    L7:
        if ("skip-with-time-skip-btn".equals(this.Ju.Wyp().icD()) == true) goto L9;
        this.bNS.setTextAlignment(1);
        ((TextView) this.bNS).setGravity(17);
    L9:
        setVisibility(8);
        return;
    L5:
        super.sUS();
        goto L7
    }
}
