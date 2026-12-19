package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.animation.AnimatorSetCompat;
import com.google.android.material.animation.ArgbEvaluatorCompat;
import com.google.android.material.animation.ChildrenAlphaProperty;
import com.google.android.material.animation.DrawableAlphaProperty;
import com.google.android.material.animation.MotionSpec;
import com.google.android.material.animation.MotionTiming;
import com.google.android.material.animation.Positioning;
import com.google.android.material.circularreveal.CircularRevealCompat;
import com.google.android.material.circularreveal.CircularRevealHelper;
import com.google.android.material.circularreveal.CircularRevealWidget;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.math.MathUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {
    private float dependencyOriginalTranslationX;
    private float dependencyOriginalTranslationY;
    private final int[] tmpArray;
    private final Rect tmpRect;
    private final RectF tmpRectF1;
    private final RectF tmpRectF2;

    protected static class FabTransformationSpec {
        public Positioning positioning;

        @Nullable
        public MotionSpec timings;

        protected FabTransformationSpec() {
        }
    }

    public FabTransformationBehavior() {
        this.tmpRect = new Rect();
        this.tmpRectF1 = new RectF();
        this.tmpRectF2 = new RectF();
        this.tmpArray = new int[2];
    }

    public FabTransformationBehavior(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.tmpRect = new Rect();
        this.tmpRectF1 = new RectF();
        this.tmpRectF2 = new RectF();
        this.tmpArray = new int[2];
    }

    @Nullable
    private ViewGroup calculateChildContentContainer(@NonNull View r2) {
        View r0 = r2.findViewById(R.id.mtrl_child_content_container);
        if (r0 == null) goto L7;
        return toViewGroupOrNull(r0);
    L7:
        if ((r2 instanceof TransformationChildLayout) == true) goto L14;
        if ((r2 instanceof TransformationChildCard) == true) goto L14;
        return toViewGroupOrNull(r2);
    L14:
        return toViewGroupOrNull(((ViewGroup) r2).getChildAt(0));
    }

    private void calculateChildVisibleBoundsAtEndOfExpansion(@NonNull View r1, @NonNull FabTransformationSpec r2, @NonNull MotionTiming r3, @NonNull MotionTiming r4, float r5, float r6, float r7, float r8, @NonNull RectF r9) {
        float r10 = calculateValueOfAnimationAtEndOfExpansion(r2, r3, r5, r7);
        float r11 = calculateValueOfAnimationAtEndOfExpansion(r2, r4, r6, r8);
        Rect r12 = this.tmpRect;
        r1.getWindowVisibleDisplayFrame(r12);
        RectF r13 = this.tmpRectF1;
        r13.set(r12);
        RectF r14 = this.tmpRectF2;
        calculateWindowBounds(r1, r14);
        r14.offset(r10, r11);
        r14.intersect(r13);
        r9.set(r14);
    }

    private void calculateDependencyWindowBounds(@NonNull View r2, @NonNull RectF r3) {
        calculateWindowBounds(r2, r3);
        r3.offset(this.dependencyOriginalTranslationX, this.dependencyOriginalTranslationY);
    }

    @NonNull
    private Pair<MotionTiming, MotionTiming> calculateMotionTiming(float r2, float r3, boolean r4, @NonNull FabTransformationSpec r5) {
        if (r2 != 0.0f) goto L5;
    L14:
        MotionTiming r6 = r5.timings.getTiming("translationXLinear");
        MotionSpec r7 = r5.timings;
        String r8 = "translationYLinear";
    L16:
        return new Pair(r6, r7.getTiming(r8));
    L5:
        if (r3 == 0.0f) goto L14;
        if (r4 == true) goto L9;
    L10:
        if (r4 == true) goto L13;
        if (r3 <= 0.0f) goto L13;
    L12:
        r6 = r5.timings.getTiming("translationXCurveUpwards");
        r7 = r5.timings;
        r8 = "translationYCurveUpwards";
    L13:
        r6 = r5.timings.getTiming("translationXCurveDownwards");
        r7 = r5.timings;
        r8 = "translationYCurveDownwards";
        goto L16
    L9:
        if (r3 < 0.0f) goto L12;
        goto L10
    }

    private float calculateRevealCenterX(@NonNull View r3, @NonNull View r4, @NonNull Positioning r5) {
        RectF r0 = this.tmpRectF1;
        RectF r1 = this.tmpRectF2;
        calculateDependencyWindowBounds(r3, r0);
        calculateWindowBounds(r4, r1);
        r1.offset(-calculateTranslationX(r3, r4, r5), 0.0f);
        return r0.centerX() - r1.left;
    }

    private float calculateRevealCenterY(@NonNull View r3, @NonNull View r4, @NonNull Positioning r5) {
        RectF r0 = this.tmpRectF1;
        RectF r1 = this.tmpRectF2;
        calculateDependencyWindowBounds(r3, r0);
        calculateWindowBounds(r4, r1);
        r1.offset(0.0f, -calculateTranslationY(r3, r4, r5));
        return r0.centerY() - r1.top;
    }

    private float calculateTranslationX(@NonNull View r3, @NonNull View r4, @NonNull Positioning r5) {
        RectF r0 = this.tmpRectF1;
        RectF r1 = this.tmpRectF2;
        calculateDependencyWindowBounds(r3, r0);
        calculateWindowBounds(r4, r1);
        int r6 = r5.gravity & 7;
        if (r6 != 1) goto L5;
        float r7 = r1.centerX();
        float r8 = r0.centerX();
    L12:
        float r9 = r7 - r8;
    L14:
        return r9 + r5.xAdjustment;
    L5:
        if (r6 != 3) goto L7;
        r7 = r1.left;
        r8 = r0.left;
        goto L12
    L7:
        if (r6 == 5) goto L9;
        r9 = 0.0f;
        goto L14
    L9:
        r7 = r1.right;
        r8 = r0.right;
        goto L12
    }

    private float calculateTranslationY(@NonNull View r3, @NonNull View r4, @NonNull Positioning r5) {
        RectF r0 = this.tmpRectF1;
        RectF r1 = this.tmpRectF2;
        calculateDependencyWindowBounds(r3, r0);
        calculateWindowBounds(r4, r1);
        int r6 = r5.gravity & 112;
        if (r6 != 16) goto L5;
        float r7 = r1.centerY();
        float r8 = r0.centerY();
    L12:
        float r9 = r7 - r8;
    L14:
        return r9 + r5.yAdjustment;
    L5:
        if (r6 != 48) goto L7;
        r7 = r1.top;
        r8 = r0.top;
        goto L12
    L7:
        if (r6 == 80) goto L9;
        r9 = 0.0f;
        goto L14
    L9:
        r7 = r1.bottom;
        r8 = r0.bottom;
        goto L12
    }

    private float calculateValueOfAnimationAtEndOfExpansion(@NonNull FabTransformationSpec r9, @NonNull MotionTiming r10, float r11, float r12) {
        long r0 = r10.getDelay();
        long r2 = r10.getDuration();
        MotionTiming r13 = r9.timings.getTiming("expansion");
        return AnimationUtils.lerp(r11, r12, r10.getInterpolator().getInterpolation((((r13.getDelay() + r13.getDuration()) + 17) - r0) / r2));
    }

    private void calculateWindowBounds(@NonNull View r4, RectF r5) {
        r5.set(0.0f, 0.0f, r4.getWidth(), r4.getHeight());
        int[] r0 = this.tmpArray;
        r4.getLocationInWindow(r0);
        r5.offsetTo(r0[0], r0[1]);
        r5.offset((int) (-r4.getTranslationX()), (int) (-r4.getTranslationY()));
    }

    private void createChildrenFadeAnimation(View r2, View r3, boolean r4, boolean r5, @NonNull FabTransformationSpec r6, @NonNull List<Animator> r7, List<Animator.AnimatorListener> r8) {
        if ((r3 instanceof ViewGroup) == true) goto L6;
        return;
    L6:
        if ((r3 instanceof CircularRevealWidget) == true) goto L8;
    L10:
        ViewGroup r9 = calculateChildContentContainer(r3);
        if (r9 != null) goto L14;
        return;
    L14:
        if (r4 == false) goto L18;
        if (r5 == true) goto L17;
        ChildrenAlphaProperty.CHILDREN_ALPHA.set(r9, Float.valueOf(0.0f));
    L17:
        ObjectAnimator r10 = ObjectAnimator.ofFloat(r9, ChildrenAlphaProperty.CHILDREN_ALPHA, new float[]{1.0f});
    L19:
        r6.timings.getTiming("contentFade").apply(r10);
        r7.add(r10);
        return;
    L18:
        r10 = ObjectAnimator.ofFloat(r9, ChildrenAlphaProperty.CHILDREN_ALPHA, new float[]{0.0f});
        goto L19
    L8:
        if (CircularRevealHelper.STRATEGY != 0) goto L10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void createColorAnimation(@NonNull View r3, View r4, boolean r5, boolean r6, @NonNull FabTransformationSpec r7, @NonNull List<Animator> r8, List<Animator.AnimatorListener> r9) {
        if ((r4 instanceof CircularRevealWidget) == true) goto L5;
        return;
    L5:
        CircularRevealWidget r10 = (CircularRevealWidget) r4;
        int r11 = getBackgroundTint(r3);
        int r12 = 16777215 & r11;
        if (r5 == false) goto L10;
        if (r6 == true) goto L9;
        r10.setCircularRevealScrimColor(r11);
    L9:
        ObjectAnimator r13 = ObjectAnimator.ofInt(r10, CircularRevealWidget.CircularRevealScrimColorProperty.CIRCULAR_REVEAL_SCRIM_COLOR, new int[]{r12});
    L11:
        r13.setEvaluator(ArgbEvaluatorCompat.getInstance());
        r7.timings.getTiming(RemoteMessageConst.Notification.COLOR).apply(r13);
        r8.add(r13);
        return;
    L10:
        r13 = ObjectAnimator.ofInt(r10, CircularRevealWidget.CircularRevealScrimColorProperty.CIRCULAR_REVEAL_SCRIM_COLOR, new int[]{r11});
        goto L11
    }

    private void createDependencyTranslationAnimation(@NonNull View r7, @NonNull View r8, boolean r9, @NonNull FabTransformationSpec r10, @NonNull List<Animator> r11) {
        float r0 = calculateTranslationX(r7, r8, r10.positioning);
        float r12 = calculateTranslationY(r7, r8, r10.positioning);
        Pair<MotionTiming, MotionTiming> r13 = calculateMotionTiming(r0, r12, r9, r10);
        MotionTiming r1 = (MotionTiming) r13.first;
        MotionTiming r14 = (MotionTiming) r13.second;
        Property r2 = View.TRANSLATION_X;
        float[] r4 = new float[1];
        if (r9 == true) goto L6;
        r0 = this.dependencyOriginalTranslationX;
    L6:
        r4[0] = r0;
        ObjectAnimator r3 = ObjectAnimator.ofFloat(r7, r2, r4);
        Property r5 = View.TRANSLATION_Y;
        float[] r6 = new float[1];
        if (r9 == true) goto L10;
        r12 = this.dependencyOriginalTranslationY;
    L10:
        r6[0] = r12;
        ObjectAnimator r15 = ObjectAnimator.ofFloat(r7, r5, r6);
        r1.apply(r3);
        r14.apply(r15);
        r11.add(r3);
        r11.add(r15);
    }

    @TargetApi(21)
    private void createElevationAnimation(View r2, @NonNull View r3, boolean r4, boolean r5, @NonNull FabTransformationSpec r6, @NonNull List<Animator> r7, List<Animator.AnimatorListener> r8) {
        float r9 = ViewCompat.A(r3) - ViewCompat.A(r2);
        if (r4 == false) goto L7;
        if (r5 == true) goto L6;
        r3.setTranslationZ(-r9);
    L6:
        ObjectAnimator r10 = ObjectAnimator.ofFloat(r3, View.TRANSLATION_Z, new float[]{0.0f});
    L8:
        r6.timings.getTiming("elevation").apply(r10);
        r7.add(r10);
        return;
    L7:
        r10 = ObjectAnimator.ofFloat(r3, View.TRANSLATION_Z, new float[]{-r9});
        goto L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void createExpansionAnimation(@NonNull View r18, View r19, boolean r20, boolean r21, @NonNull FabTransformationSpec r22, float r23, float r24, @NonNull List<Animator> r25, @NonNull List<Animator.AnimatorListener> r26) {
        if ((r19 instanceof CircularRevealWidget) == true) goto L5;
        return;
    L5:
        final CircularRevealWidget r13 = (CircularRevealWidget) r19;
        float r1 = calculateRevealCenterX(r18, r19, r22.positioning);
        float r10 = calculateRevealCenterY(r18, r19, r22.positioning);
        ((FloatingActionButton) r18).getContentRect(this.tmpRect);
        float r11 = this.tmpRect.width() / 2.0f;
        MotionTiming r14 = r22.timings.getTiming("expansion");
        if (r20 == false) goto L12;
        if (r21 == true) goto L9;
        r13.setRevealInfo(new CircularRevealWidget.RevealInfo(r1, r10, r11));
    L9:
        if (r21 == false) goto L11;
        r11 = r13.getRevealInfo().radius;
    L11:
        Animator r9 = CircularRevealCompat.createCircularReveal(r13, r1, r10, MathUtils.distanceToFurthestCorner(r1, r10, 0.0f, 0.0f, r23, r24));
        r9.addListener(new AnonymousClass4(this, r13));
        createPreFillRadialExpansion(r19, r14.getDelay(), (int) r1, (int) r10, r11, r25);
    L13:
        r14.apply(r9);
        r25.add(r9);
        r26.add(CircularRevealCompat.createCircularRevealListener(r13));
        return;
    L12:
        float r6 = r13.getRevealInfo().radius;
        Animator r15 = CircularRevealCompat.createCircularReveal(r13, r1, r10, r11);
        int r7 = (int) r1;
        int r12 = (int) r10;
        createPreFillRadialExpansion(r19, r14.getDelay(), r7, r12, r6, r25);
        createPostFillRadialExpansion(r19, r14.getDelay(), r14.getDuration(), r22.timings.getTotalDuration(), r7, r12, r11, r25);
        r9 = r15;
        goto L13
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void createIconFadeAnimation(View r5, final View r6, boolean r7, boolean r8, @NonNull FabTransformationSpec r9, @NonNull List<Animator> r10, @NonNull List<Animator.AnimatorListener> r11) {
        if ((r6 instanceof CircularRevealWidget) == true) goto L5;
        return;
    L5:
        if ((r5 instanceof ImageView) == false) goto L19;
        final CircularRevealWidget r0 = (CircularRevealWidget) r6;
        final Drawable r12 = ((ImageView) r5).getDrawable();
        if (r12 != null) goto L10;
        return;
    L10:
        r12.mutate();
        if (r7 == false) goto L15;
        if (r8 == true) goto L14;
        r12.setAlpha(255);
    L14:
        ObjectAnimator r13 = ObjectAnimator.ofInt(r12, DrawableAlphaProperty.DRAWABLE_ALPHA_COMPAT, new int[]{0});
    L16:
        r13.addUpdateListener(new AnonymousClass2(this, r6));
        r9.timings.getTiming("iconFade").apply(r13);
        r10.add(r13);
        r11.add(new AnonymousClass3(this, r0, r12));
        return;
    L15:
        r13 = ObjectAnimator.ofInt(r12, DrawableAlphaProperty.DRAWABLE_ALPHA_COMPAT, new int[]{255});
        goto L16
    }

    private void createPostFillRadialExpansion(View r1, long r2, long r4, long r6, int r8, int r9, float r10, @NonNull List<Animator> r11) {
        long r3 = r2 + r4;
        if (r3 >= r6) goto L6;
        Animator r5 = ViewAnimationUtils.createCircularReveal(r1, r8, r9, r10, r10);
        r5.setStartDelay(r3);
        r5.setDuration(r6 - r3);
        r11.add(r5);
        return;
    }

    private void createPreFillRadialExpansion(View r4, long r5, int r7, int r8, float r9, @NonNull List<Animator> r10) {
        if (r5 <= 0) goto L6;
        Animator r6 = ViewAnimationUtils.createCircularReveal(r4, r7, r8, r9, r9);
        r6.setStartDelay(0);
        r6.setDuration(r5);
        r10.add(r6);
        return;
    }

    private void createTranslationAnimation(@NonNull View r17, @NonNull View r18, boolean r19, boolean r20, @NonNull FabTransformationSpec r21, @NonNull List<Animator> r22, List<Animator.AnimatorListener> r23, @NonNull RectF r24) {
        float r4 = calculateTranslationX(r17, r18, r21.positioning);
        float r0 = calculateTranslationY(r17, r18, r21.positioning);
        Pair<MotionTiming, MotionTiming> r5 = calculateMotionTiming(r4, r0, r19, r21);
        MotionTiming r12 = (MotionTiming) r5.first;
        MotionTiming r13 = (MotionTiming) r5.second;
        if (r19 == false) goto L7;
        if (r20 == true) goto L6;
        r18.setTranslationX(-r4);
        r18.setTranslationY(-r0);
    L6:
        ObjectAnimator r14 = ObjectAnimator.ofFloat(r18, View.TRANSLATION_X, new float[]{0.0f});
        ObjectAnimator r15 = ObjectAnimator.ofFloat(r18, View.TRANSLATION_Y, new float[]{0.0f});
        calculateChildVisibleBoundsAtEndOfExpansion(r18, r21, r12, r13, -r4, -r0, 0.0f, 0.0f, r24);
    L8:
        r12.apply(r14);
        r13.apply(r15);
        r22.add(r14);
        r22.add(r15);
        return;
    L7:
        r14 = ObjectAnimator.ofFloat(r18, View.TRANSLATION_X, new float[]{-r4});
        r15 = ObjectAnimator.ofFloat(r18, View.TRANSLATION_Y, new float[]{-r0});
        goto L8
    }

    private int getBackgroundTint(@NonNull View r3) {
        ColorStateList r0 = ViewCompat.w(r3);
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.getColorForState(r3.getDrawableState(), r0.getDefaultColor());
    }

    @Nullable
    private ViewGroup toViewGroupOrNull(View r2) {
        if ((r2 instanceof ViewGroup) == true) goto L5;
        return null;
    L5:
        return (ViewGroup) r2;
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    @CallSuper
    public boolean layoutDependsOn(@NonNull CoordinatorLayout r2, @NonNull View r3, @NonNull View r4) {
        if (r3.getVisibility() == 8) goto L13;
        if ((r4 instanceof FloatingActionButton) == false) goto L14;
        int r5 = ((FloatingActionButton) r4).getExpandedComponentIdHint();
        if (r5 != 0) goto L9;
    L10:
        return true;
    L9:
        if (r5 == r3.getId()) goto L10;
        return false;
    L14:
        return false;
    L13:
        throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    @CallSuper
    public void onAttachedToLayoutParams(@NonNull CoordinatorLayout.d r2) {
        if (r2.h != 0) goto L6;
        r2.h = 80;
        return;
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    @NonNull
    protected AnimatorSet onCreateExpandedStateChangeAnimation(@NonNull final View r16, @NonNull final View r17, final boolean r18, boolean r19) {
        FabTransformationSpec r12 = onCreateMotionSpec(r17.getContext(), r18);
        if (r18 == false) goto L5;
        this.dependencyOriginalTranslationX = r16.getTranslationX();
        this.dependencyOriginalTranslationY = r16.getTranslationY();
    L5:
        ArrayList r13 = new ArrayList();
        ArrayList r14 = new ArrayList();
        createElevationAnimation(r16, r17, r18, r19, r12, r13, r14);
        RectF r9 = this.tmpRectF1;
        createTranslationAnimation(r16, r17, r18, r19, r12, r13, r14, r9);
        float r8 = r9.width();
        float r10 = r9.height();
        createDependencyTranslationAnimation(r16, r17, r18, r12, r13);
        createIconFadeAnimation(r16, r17, r18, r19, r12, r13, r14);
        createExpansionAnimation(r16, r17, r18, r19, r12, r8, r10, r13, r14);
        createColorAnimation(r16, r17, r18, r19, r12, r13, r14);
        createChildrenFadeAnimation(r16, r17, r18, r19, r12, r13, r14);
        AnimatorSet r0 = new AnimatorSet();
        AnimatorSetCompat.playTogether(r0, r13);
        r0.addListener(new AnonymousClass1(this, r18, r17, r16));
        int r1 = 0;
        int r2 = r14.size();
    L6:
        if (r1 >= r2) goto L8;
        r0.addListener(r14.get(r1));
        r1 = r1 + 1;
        goto L6
    L8:
        return r0;
    }

    protected abstract FabTransformationSpec onCreateMotionSpec(Context r1, boolean r2);
}
