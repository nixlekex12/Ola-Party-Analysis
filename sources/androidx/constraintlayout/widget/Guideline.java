package androidx.constraintlayout.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class Guideline extends View {
    public Guideline(Context r1) {
        super(r1);
        super.setVisibility(8);
    }

    public Guideline(Context r1, AttributeSet r2) {
        super(r1, r2);
        super.setVisibility(8);
    }

    public Guideline(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        super.setVisibility(8);
    }

    @Override // android.view.View
    public void draw(Canvas r1) {
    }

    @Override // android.view.View
    protected void onMeasure(int r1, int r2) {
        setMeasuredDimension(0, 0);
    }

    public void setGuidelineBegin(int r2) {
        ConstraintLayout.LayoutParams r0 = (ConstraintLayout.LayoutParams) getLayoutParams();
        r0.a = r2;
        setLayoutParams(r0);
    }

    public void setGuidelineEnd(int r2) {
        ConstraintLayout.LayoutParams r0 = (ConstraintLayout.LayoutParams) getLayoutParams();
        r0.b = r2;
        setLayoutParams(r0);
    }

    public void setGuidelinePercent(float r2) {
        ConstraintLayout.LayoutParams r0 = (ConstraintLayout.LayoutParams) getLayoutParams();
        r0.c = r2;
        setLayoutParams(r0);
    }

    @Override // android.view.View
    public void setVisibility(int r1) {
    }
}
