package com.google.android.material.progressindicator;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.vectordrawable.graphics.drawable.b;
import androidx.vectordrawable.graphics.drawable.d;
import com.google.android.material.color.MaterialColors;
import com.live.party.R;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
final class LinearIndeterminateDisjointAnimatorDelegate extends IndeterminateAnimatorDelegate<ObjectAnimator> {
    private static final Property<LinearIndeterminateDisjointAnimatorDelegate, Float> ANIMATION_FRACTION = null;
    private static final int[] DELAY_TO_MOVE_SEGMENT_ENDS = null;
    private static final int[] DURATION_TO_MOVE_SEGMENT_ENDS = null;
    private float animationFraction;
    private ObjectAnimator animator;
    b animatorCompleteCallback;
    private boolean animatorCompleteEndRequested;
    private final BaseProgressIndicatorSpec baseSpec;
    private boolean dirtyColors;
    private int indicatorColorIndex;
    private final Interpolator[] interpolatorArray;

    static {
        DURATION_TO_MOVE_SEGMENT_ENDS = new int[]{533, 567, 850, 750};
        DELAY_TO_MOVE_SEGMENT_ENDS = new int[]{1267, 1000, 333, 0};
        final Class<Float> r1 = Float.class;
        final String r2 = "animationFraction";
        ANIMATION_FRACTION = new AnonymousClass2(r1, r2);
    }

    public LinearIndeterminateDisjointAnimatorDelegate(@NonNull Context r4, @NonNull LinearProgressIndicatorSpec r5) {
        super(2);
        this.baseSpec = r5;
        this.interpolatorArray = new Interpolator[]{d.a(r4, R.animator.linear_indeterminate_line1_head_interpolator), d.a(r4, R.animator.linear_indeterminate_line1_tail_interpolator), d.a(r4, R.animator.linear_indeterminate_line2_head_interpolator), d.a(r4, R.animator.linear_indeterminate_line2_tail_interpolator)};
    }

    static /* synthetic */ int access$000(LinearIndeterminateDisjointAnimatorDelegate r0) {
        return r0.indicatorColorIndex;
    }

    static /* synthetic */ int access$002(LinearIndeterminateDisjointAnimatorDelegate r0, int r1) {
        r0.indicatorColorIndex = r1;
        return r1;
    }

    static /* synthetic */ BaseProgressIndicatorSpec access$100(LinearIndeterminateDisjointAnimatorDelegate r0) {
        return r0.baseSpec;
    }

    static /* synthetic */ boolean access$202(LinearIndeterminateDisjointAnimatorDelegate r0, boolean r1) {
        r0.dirtyColors = r1;
        return r1;
    }

    static /* synthetic */ boolean access$300(LinearIndeterminateDisjointAnimatorDelegate r0) {
        return r0.animatorCompleteEndRequested;
    }

    static /* synthetic */ boolean access$302(LinearIndeterminateDisjointAnimatorDelegate r0, boolean r1) {
        r0.animatorCompleteEndRequested = r1;
        return r1;
    }

    static /* synthetic */ ObjectAnimator access$400(LinearIndeterminateDisjointAnimatorDelegate r0) {
        return r0.animator;
    }

    static /* synthetic */ float access$500(LinearIndeterminateDisjointAnimatorDelegate r0) {
        return r0.getAnimationFraction();
    }

    private float getAnimationFraction() {
        return this.animationFraction;
    }

    private void maybeInitializeAnimators() {
        if (this.animator != null) goto L6;
        ObjectAnimator r0 = ObjectAnimator.ofFloat(this, ANIMATION_FRACTION, new float[]{0.0f, 1.0f});
        this.animator = r0;
        r0.setDuration(1800);
        this.animator.setInterpolator(null);
        this.animator.setRepeatCount(-1);
        this.animator.addListener(new AnonymousClass1(this));
        return;
    }

    private void maybeUpdateSegmentColors() {
        if (this.dirtyColors == false) goto L6;
        Arrays.fill(this.segmentColors, MaterialColors.compositeARGBWithAlpha(this.baseSpec.indicatorColors[this.indicatorColorIndex], this.drawable.getAlpha()));
        this.dirtyColors = false;
        return;
    }

    private void updateSegmentPositions(int r6) {
        int r0 = 0;
    L4:
        if (r0 >= 4) goto L6;
        float r1 = getFractionInRange(r6, DELAY_TO_MOVE_SEGMENT_ENDS[r0], DURATION_TO_MOVE_SEGMENT_ENDS[r0]);
        float r2 = this.interpolatorArray[r0].getInterpolation(r1);
        this.segmentPositions[r0] = Math.max(0.0f, Math.min(1.0f, r2));
        r0 = r0 + 1;
        goto L4
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    public void cancelAnimatorImmediately() {
        ObjectAnimator r0 = this.animator;
        if (r0 == null) goto L6;
        r0.cancel();
        return;
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    public void invalidateSpecValues() {
        resetPropertiesForNewStart();
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    public void registerAnimatorsCompleteCallback(@NonNull b r1) {
        this.animatorCompleteCallback = r1;
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    public void requestCancelAnimatorAfterCurrentCycle() {
        if (this.drawable.isVisible() == false) goto L5;
        this.animatorCompleteEndRequested = true;
        this.animator.setRepeatCount(0);
        return;
    L5:
        cancelAnimatorImmediately();
    }

    @VisibleForTesting
    void resetPropertiesForNewStart() {
        this.indicatorColorIndex = 0;
        int r1 = MaterialColors.compositeARGBWithAlpha(this.baseSpec.indicatorColors[0], this.drawable.getAlpha());
        int[] r2 = this.segmentColors;
        r2[0] = r1;
        r2[1] = r1;
    }

    @VisibleForTesting
    void setAnimationFraction(float r2) {
        this.animationFraction = r2;
        updateSegmentPositions((int) (r2 * 1800.0f));
        maybeUpdateSegmentColors();
        this.drawable.invalidateSelf();
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    public void startAnimator() {
        maybeInitializeAnimators();
        resetPropertiesForNewStart();
        this.animator.start();
    }

    @Override // com.google.android.material.progressindicator.IndeterminateAnimatorDelegate
    public void unregisterAnimatorsCompleteCallback() {
        this.animatorCompleteCallback = null;
    }
}
