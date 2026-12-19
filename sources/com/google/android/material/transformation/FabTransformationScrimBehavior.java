package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.animation.AnimatorSetCompat;
import com.google.android.material.animation.MotionTiming;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class FabTransformationScrimBehavior extends ExpandableTransformationBehavior {
    private final MotionTiming collapseTiming;
    private final MotionTiming expandTiming;

    public FabTransformationScrimBehavior() {
        this.expandTiming = new MotionTiming(75, 150);
        this.collapseTiming = new MotionTiming(0, 150);
    }

    public FabTransformationScrimBehavior(Context r5, AttributeSet r6) {
        super(r5, r6);
        this.expandTiming = new MotionTiming(75, 150);
        this.collapseTiming = new MotionTiming(0, 150);
    }

    private void createScrimAnimation(@NonNull View r4, boolean r5, boolean r6, @NonNull List<Animator> r7, List<Animator.AnimatorListener> r8) {
        if (r5 == false) goto L4;
        MotionTiming r9 = this.expandTiming;
    L6:
        if (r5 == false) goto L10;
        if (r6 == true) goto L9;
        r4.setAlpha(0.0f);
    L9:
        ObjectAnimator r10 = ObjectAnimator.ofFloat(r4, View.ALPHA, new float[]{1.0f});
    L11:
        r9.apply(r10);
        r7.add(r10);
        return;
    L10:
        r10 = ObjectAnimator.ofFloat(r4, View.ALPHA, new float[]{0.0f});
        goto L11
    L4:
        r9 = this.collapseTiming;
        goto L6
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean layoutDependsOn(CoordinatorLayout r1, View r2, View r3) {
        return r3 instanceof FloatingActionButton;
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    @NonNull
    protected AnimatorSet onCreateExpandedStateChangeAnimation(@NonNull View r7, @NonNull final View r8, final boolean r9, boolean r10) {
        ArrayList r11 = new ArrayList();
        createScrimAnimation(r8, r9, r10, r11, new ArrayList());
        AnimatorSet r12 = new AnimatorSet();
        AnimatorSetCompat.playTogether(r12, r11);
        r12.addListener(new AnonymousClass1(this, r9, r8));
        return r12;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onTouchEvent(@NonNull CoordinatorLayout r1, @NonNull View r2, @NonNull MotionEvent r3) {
        return super.onTouchEvent(r1, r2, r3);
    }
}
