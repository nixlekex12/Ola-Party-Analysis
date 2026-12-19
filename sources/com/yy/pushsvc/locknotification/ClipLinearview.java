package com.yy.pushsvc.locknotification;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.yy.pushsvc.util.ScreenUtil;

/* JADX INFO: loaded from: classes10.dex */
public class ClipLinearview extends LinearLayout {
    private int mRadius;

    public ClipLinearview(Context r1) {
        super(r1);
        this.mRadius = 10;
    }

    public ClipLinearview(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.mRadius = 10;
    }

    public ClipLinearview(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.mRadius = 10;
    }

    @Override // android.view.View
    public void draw(Canvas r6) {
        Path r0 = new Path();
        r0.addRoundRect(new RectF(0.0f, 0.0f, getWidth(), getHeight()), ScreenUtil.dpToPx(this.mRadius), ScreenUtil.dpToPx(this.mRadius), Path.Direction.CW);
        r6.clipPath(r0);
        super.draw(r6);
    }

    public void setRadius(int r1) {
        this.mRadius = r1;
    }
}
