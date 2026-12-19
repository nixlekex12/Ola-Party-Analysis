package com.bytedance.sdk.openadsdk.component.reward.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;

/* JADX INFO: loaded from: classes2.dex */
public class RatioImageView extends PAGImageView {
    private float pvs;

    public RatioImageView(Context r2) {
        this(r2, null);
    }

    public RatioImageView(Context r2, AttributeSet r3) {
        super(r2, r3, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.core.customview.PAGImageView, android.widget.ImageView, android.view.View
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
        setMeasuredDimension(View.MeasureSpec.makeMeasureSpec(r10, r0), View.MeasureSpec.makeMeasureSpec(r11, r1));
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
