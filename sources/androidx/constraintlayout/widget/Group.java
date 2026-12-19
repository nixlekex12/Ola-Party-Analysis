package androidx.constraintlayout.widget;

import android.content.Context;
import android.util.AttributeSet;

/* JADX INFO: loaded from: classes.dex */
public class Group extends ConstraintHelper {
    public Group(Context r1) {
        super(r1);
    }

    public Group(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public Group(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    protected void o(AttributeSet r1) {
        super.o(r1);
        this.f = false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        i();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void r(ConstraintLayout r3) {
        ConstraintLayout.LayoutParams r4 = (ConstraintLayout.LayoutParams) getLayoutParams();
        r4.n0.Y0(0);
        r4.n0.z0(0);
    }

    @Override // android.view.View
    public void setElevation(float r1) {
        super.setElevation(r1);
        i();
    }

    @Override // android.view.View
    public void setVisibility(int r1) {
        super.setVisibility(r1);
        i();
    }
}
