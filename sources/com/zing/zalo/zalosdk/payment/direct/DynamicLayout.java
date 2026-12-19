package com.zing.zalo.zalosdk.payment.direct;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import com.zing.zalo.zalosdk.core.helper.DeviceHelper;

/* JADX INFO: loaded from: classes10.dex */
public class DynamicLayout extends RelativeLayout {
    int mBoundedWidth;
    int w;

    public DynamicLayout(Context r1) {
        super(r1);
        this.mBoundedWidth = 900;
    }

    public DynamicLayout(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.mBoundedWidth = 900;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    @TargetApi(13)
    protected void onMeasure(int r7, int r8) {
        if (DeviceHelper.isTablet(getContext()) == false) goto L12;
        Display r0 = ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay();
        Point r1 = new Point();
        r0.getSize(r1);
        int r2 = r1.x;
        int r3 = r1.y;
        if (View.MeasureSpec.getSize(r7) >= View.MeasureSpec.getSize(r8)) goto L7;
        double r4 = r2;
    L8:
        this.mBoundedWidth = (int) (r4 * 0.8d);
        if (this.mBoundedWidth >= View.MeasureSpec.getSize(r7)) goto L16;
        r7 = View.MeasureSpec.makeMeasureSpec(this.mBoundedWidth, View.MeasureSpec.getMode(r7));
    L15:
        this.w = r7;
    L16:
        super.onMeasure(this.w, r8);
        return;
    L7:
        r4 = r3;
        goto L8
    L12:
        if (View.MeasureSpec.getSize(r7) < View.MeasureSpec.getSize(r8)) goto L15;
        r7 = r8 + 50;
        goto L15
    }
}
