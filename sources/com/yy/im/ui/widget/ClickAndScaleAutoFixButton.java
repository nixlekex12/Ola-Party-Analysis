package com.yy.im.ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.a1;

/* JADX INFO: loaded from: classes9.dex */
public class ClickAndScaleAutoFixButton extends ClickAndScaleButton {
    private Paint d;
    private float f;
    private boolean g;

    public ClickAndScaleAutoFixButton(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public ClickAndScaleAutoFixButton(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    private void d(String r6, int r7) {
        if (r6 == null) goto L11;
        if (r7 <= 0) goto L12;
        Paint r8 = new Paint();
        this.d = r8;
        r8.set(getPaint());
        int r9 = (getWidth() - getPaddingLeft()) - getPaddingRight();
        float[] r0 = new float[r6.length()];
        Rect r1 = new Rect();
        this.d.getTextBounds(r6, 0, r6.length(), r1);
        int r2 = r1.width();
        this.f = getTextSize();
    L6:
        if (r2 <= r9) goto L8;
        float r3 = this.f - a1.f().b(1);
        this.f = r3;
        this.d.setTextSize(r3);
        r2 = this.d.getTextWidths(r6, r0);
        goto L6
    L8:
        setTextSize(0, this.f);
        return;
    L12:
        return;
    }

    @Override // com.yy.im.ui.widget.ClickAndScaleButton, com.yy.base.memoryrecycle.views.YYTextView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, android.widget.TextView, android.view.View
    protected void onDraw(Canvas r2) {
        super.onDraw(r2);
        if (this.g == false) goto L6;
        d(getText().toString(), getWidth());
        return;
    }

    public void setAutoFit(boolean r1) {
        this.g = r1;
    }
}
