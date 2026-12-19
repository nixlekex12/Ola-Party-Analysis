package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;

/* JADX INFO: loaded from: classes2.dex */
public class RatioFrameLayout extends PAGFrameLayout {
    public float pvs;

    public RatioFrameLayout(Context r2) {
        this(r2, null);
    }

    public RatioFrameLayout(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public RatioFrameLayout(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.pvs = 0.0f;
    }

    @Override // com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout, android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r8, int r9) {
        int r0 = View.MeasureSpec.getMode(r8);
        int r10 = View.MeasureSpec.getSize(r8);
        int r1 = View.MeasureSpec.getMode(r9);
        int r11 = View.MeasureSpec.getSize(r9);
        int r2 = getLayoutParams().width;
        int r3 = getLayoutParams().height;
        float r4 = this.pvs;
        if (r4 > 0.0f) goto L5;
    L9:
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(r10, r0), View.MeasureSpec.makeMeasureSpec(r11, r1));
        return;
    L5:
        if (r2 != (-2)) goto L7;
        r10 = (int) (r11 * r4);
        r0 = 1073741824;
        goto L9
    L7:
        if (r3 != (-2)) goto L9;
        r11 = (int) (r10 / r4);
        r1 = 1073741824;
        goto L9
    }

    public void setRatio(float r1) {
        this.pvs = r1;
    }
}
