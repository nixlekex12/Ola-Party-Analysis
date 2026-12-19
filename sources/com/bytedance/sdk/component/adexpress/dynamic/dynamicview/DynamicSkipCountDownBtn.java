package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.Jd.yiw;
import com.bytedance.sdk.component.adexpress.dynamic.vG.so;
import com.bytedance.sdk.component.utils.uc;

/* JADX INFO: loaded from: classes.dex */
public class DynamicSkipCountDownBtn extends DynamicButton implements com.bytedance.sdk.component.adexpress.dynamic.vG {
    private int icD;
    private int[] pvs;
    private int uc;

    public DynamicSkipCountDownBtn(Context r1, DynamicRootView r2, so r3) {
        super(r1, r2, r3);
        r2.setTimeOutListener(this);
    }

    private void pvs() {
        int r0 = (int) yiw.pvs(this.qh, this.kj.NB());
        int r1 = this.kj.pvs();
        this.icD = ((this.so - r0) / 2) - r1;
        this.uc = 0;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicButton, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Jd
    public boolean Mxy() {
        super.Mxy();
        ((TextView) this.bNS).setText("");
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r1, int r2) {
        super.onMeasure(r1, r2);
        if (TextUtils.isEmpty(((TextView) this.bNS).getText()) == false) goto L7;
        int r3 = 0;
    L5:
        setMeasuredDimension(r3, this.so);
        return;
    L7:
        r3 = this.yiw;
        goto L5
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.vG
    @SuppressLint({"SetTextI18n"})
    public void pvs(CharSequence r3, boolean r4, int r5, boolean r6) {
        String r7 = uc.pvs(com.bytedance.sdk.component.adexpress.Jd.pvs(), "tt_reward_screen_skip_tx");
        if (r5 != 0) goto L5;
        this.bNS.setVisibility(0);
        ((TextView) this.bNS).setText("| ".concat(String.valueOf(r7)));
        this.bNS.measure(-2, -2);
        this.pvs = new int[]{this.bNS.getMeasuredWidth() + 1, this.bNS.getMeasuredHeight()};
        View r8 = this.bNS;
        int[] r0 = this.pvs;
        r8.setLayoutParams(new FrameLayout.LayoutParams(r0[0], r0[1]));
        ((TextView) this.bNS).setGravity(17);
        ((TextView) this.bNS).setIncludeFontPadding(false);
        pvs();
        this.bNS.setPadding(this.kj.vG(), this.icD, this.kj.Jd(), this.uc);
    L5:
        requestLayout();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget
    public void sUS() {
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(this.yiw, this.so);
        r0.gravity = 8388629;
        r0.setMarginStart(r0.leftMargin);
        r0.setMarginEnd(r0.rightMargin);
        setLayoutParams(r0);
    }
}
