package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
public class MotionHelper extends ConstraintHelper implements MotionLayout.i {
    private boolean k;
    private boolean l;
    private float m;
    protected View[] n;

    public MotionHelper(Context r1, AttributeSet r2) {
        super(r1, r2);
        o(r2);
    }

    public MotionHelper(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        o(r2);
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.i
    public void a(MotionLayout r1, int r2, int r3, float r4) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.i
    public void b(MotionLayout r1, int r2) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.i
    public void c(MotionLayout r1, int r2, int r3) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.i
    public void d(MotionLayout r1, int r2, boolean r3, float r4) {
    }

    public float getProgress() {
        return this.m;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    protected void o(AttributeSet r5) {
        super.o(r5);
        if (r5 == null) goto L18;
        TypedArray r6 = getContext().obtainStyledAttributes(r5, new int[]{R.attr.onHide, R.attr.onShow});
        int r0 = r6.getIndexCount();
        int r1 = 0;
    L5:
        if (r1 >= r0) goto L12;
        int r2 = r6.getIndex(r1);
        if (r2 != 1) goto L9;
        this.k = r6.getBoolean(r2, this.k);
    L11:
        r1 = r1 + 1;
        goto L5
    L9:
        if (r2 != 0) goto L11;
        this.l = r6.getBoolean(r2, this.l);
        goto L11
    L12:
        r6.recycle();
        return;
    }

    public void setProgress(float r6) {
        this.m = r6;
        int r1 = 0;
        if (this.b <= 0) goto L8;
        this.n = n((ConstraintLayout) getParent());
    L6:
        if (r1 >= this.b) goto L15;
        z(this.n[r1], r6);
        r1 = r1 + 1;
        goto L6
    L15:
        return;
    L8:
        ViewGroup r0 = (ViewGroup) getParent();
        int r2 = r0.getChildCount();
    L9:
        if (r1 >= r2) goto L20;
        View r3 = r0.getChildAt(r1);
        if ((r3 instanceof MotionHelper) == true) goto L14;
        z(r3, r6);
    L14:
        r1 = r1 + 1;
        goto L9
    }

    public boolean x() {
        return this.l;
    }

    public boolean y() {
        return this.k;
    }

    public void z(View r1, float r2) {
    }
}
