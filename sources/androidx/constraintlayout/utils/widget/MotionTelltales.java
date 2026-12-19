package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.ViewParent;
import androidx.constraintlayout.motion.widget.MotionLayout;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
public class MotionTelltales extends MockView {
    private Paint m;
    MotionLayout n;
    float[] o;
    Matrix p;
    int q;
    int r;
    float s;

    public MotionTelltales(Context r2, AttributeSet r3) {
        super(r2, r3);
        this.m = new Paint();
        this.o = new float[2];
        this.p = new Matrix();
        this.q = 0;
        this.r = -65281;
        this.s = 0.25f;
        a(r2, r3);
    }

    public MotionTelltales(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.m = new Paint();
        this.o = new float[2];
        this.p = new Matrix();
        this.q = 0;
        this.r = -65281;
        this.s = 0.25f;
        a(r1, r2);
    }

    private void a(Context r4, AttributeSet r5) {
        if (r5 == null) goto L16;
        TypedArray r6 = r4.obtainStyledAttributes(r5, new int[]{R.attr.telltales_tailColor, R.attr.telltales_tailScale, R.attr.telltales_velocityMode});
        int r7 = r6.getIndexCount();
        int r0 = 0;
    L4:
        if (r0 >= r7) goto L15;
        int r1 = r6.getIndex(r0);
        if (r1 != 0) goto L9;
        this.r = r6.getColor(r1, this.r);
    L14:
        r0 = r0 + 1;
        goto L4
    L9:
        if (r1 != 2) goto L12;
        this.q = r6.getInt(r1, this.q);
        goto L14
    L12:
        if (r1 != 1) goto L14;
        this.s = r6.getFloat(r1, this.s);
        goto L14
    L15:
        r6.recycle();
    L16:
        this.m.setColor(this.r);
        this.m.setStrokeWidth(5.0f);
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // androidx.constraintlayout.utils.widget.MockView, android.view.View
    public void onDraw(Canvas r23) {
        super.onDraw(r23);
        getMatrix().invert(this.p);
        if (this.n != null) goto L8;
        ViewParent r0 = getParent();
        if ((r0 instanceof MotionLayout) == false) goto L17;
        this.n = (MotionLayout) r0;
        return;
    L17:
        return;
    L8:
        int r7 = getWidth();
        int r8 = getHeight();
        float[] r10 = {0.1f, 0.25f, 0.5f, 0.75f, 0.9f};
        int r12 = 0;
    L9:
        if (r12 >= 5) goto L14;
        float r13 = r10[r12];
        int r14 = 0;
    L11:
        if (r14 >= 5) goto L13;
        float r15 = r10[r14];
        this.n.i4(this, r15, r13, this.o, this.q);
        this.p.mapVectors(this.o);
        float r17 = r7 * r15;
        float r18 = r8 * r13;
        float[] r1 = this.o;
        float r2 = r1[0];
        float r3 = this.s;
        float r20 = r18 - (r1[1] * r3);
        this.p.mapVectors(r1);
        r23.drawLine(r17, r18, r17 - (r2 * r3), r20, this.m);
        r14 = r14 + 1;
        goto L11
    L13:
        r12 = r12 + 1;
        goto L9
    }

    @Override // android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
        postInvalidate();
    }

    public void setText(CharSequence r1) {
        this.g = r1.toString();
        requestLayout();
    }
}
