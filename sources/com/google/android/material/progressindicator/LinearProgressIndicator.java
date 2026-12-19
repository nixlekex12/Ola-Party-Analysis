package com.google.android.material.progressindicator;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import com.live.party.R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes3.dex */
public final class LinearProgressIndicator extends BaseProgressIndicator<LinearProgressIndicatorSpec> {
    public static final int DEF_STYLE_RES = 2131952439;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface IndeterminateAnimationType {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface IndicatorDirection {
    }

    static {
    }

    public LinearProgressIndicator(@NonNull Context r2) {
        this(r2, null);
    }

    public LinearProgressIndicator(@NonNull Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, R.attr.linearProgressIndicatorStyle);
    }

    public LinearProgressIndicator(@NonNull Context r2, @Nullable AttributeSet r3, @AttrRes int r4) {
        super(r2, r3, r4, DEF_STYLE_RES);
        initializeDrawables();
    }

    private void initializeDrawables() {
        setIndeterminateDrawable(IndeterminateDrawable.createLinearDrawable(getContext(), (LinearProgressIndicatorSpec) this.spec));
        setProgressDrawable(DeterminateDrawable.createLinearDrawable(getContext(), (LinearProgressIndicatorSpec) this.spec));
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    /* bridge */ /* synthetic */ BaseProgressIndicatorSpec createSpec(@NonNull Context r1, @NonNull AttributeSet r2) {
        return createSpec(r1, r2);
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    LinearProgressIndicatorSpec createSpec(@NonNull Context r2, @NonNull AttributeSet r3) {
        return new LinearProgressIndicatorSpec(r2, r3);
    }

    public int getIndeterminateAnimationType() {
        return ((LinearProgressIndicatorSpec) this.spec).indeterminateAnimationType;
    }

    public int getIndicatorDirection() {
        return ((LinearProgressIndicatorSpec) this.spec).indicatorDirection;
    }

    @Override // android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
        S r6 = this.spec;
        LinearProgressIndicatorSpec r7 = (LinearProgressIndicatorSpec) r6;
        boolean r8 = true;
        if (((LinearProgressIndicatorSpec) r6).indicatorDirection != 1) goto L5;
    L14:
        r7.drawHorizontallyInverse = r8;
        return;
    L5:
        if (ViewCompat.G(this) != 1) goto L9;
        if (((LinearProgressIndicatorSpec) this.spec).indicatorDirection == 2) goto L14;
    L9:
        if (ViewCompat.G(this) == 0) goto L11;
    L13:
        r8 = false;
        goto L14
    L11:
        if (((LinearProgressIndicatorSpec) this.spec).indicatorDirection != 3) goto L13;
        goto L13
    }

    @Override // android.widget.ProgressBar, android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        int r5 = r1 - (getPaddingLeft() + getPaddingRight());
        int r6 = r2 - (getPaddingTop() + getPaddingBottom());
        IndeterminateDrawable<LinearProgressIndicatorSpec> r7 = getIndeterminateDrawable();
        if (r7 == null) goto L5;
        r7.setBounds(0, 0, r5, r6);
    L5:
        DeterminateDrawable<LinearProgressIndicatorSpec> r8 = getProgressDrawable();
        if (r8 == null) goto L9;
        r8.setBounds(0, 0, r5, r6);
        return;
    }

    public void setIndeterminateAnimationType(int r4) {
        if (((LinearProgressIndicatorSpec) this.spec).indeterminateAnimationType != r4) goto L6;
        return;
    L6:
        if (visibleToUser() == true) goto L8;
    L12:
        S r0 = this.spec;
        ((LinearProgressIndicatorSpec) r0).indeterminateAnimationType = r4;
        ((LinearProgressIndicatorSpec) r0).validateSpec();
        if (r4 != 0) goto L15;
        IndeterminateDrawable<LinearProgressIndicatorSpec> r5 = getIndeterminateDrawable();
        IndeterminateAnimatorDelegate<ObjectAnimator> r1 = new LinearIndeterminateContiguousAnimatorDelegate((LinearProgressIndicatorSpec) this.spec);
    L16:
        r5.setAnimatorDelegate(r1);
        invalidate();
        return;
    L15:
        r5 = getIndeterminateDrawable();
        r1 = new LinearIndeterminateDisjointAnimatorDelegate(getContext(), (LinearProgressIndicatorSpec) this.spec);
        goto L16
    L8:
        if (isIndeterminate() == false) goto L12;
        throw new IllegalStateException("Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode.");
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setIndicatorColor(@NonNull int... r1) {
        super.setIndicatorColor(r1);
        ((LinearProgressIndicatorSpec) this.spec).validateSpec();
    }

    public void setIndicatorDirection(int r5) {
        S r0 = this.spec;
        ((LinearProgressIndicatorSpec) r0).indicatorDirection = r5;
        LinearProgressIndicatorSpec r1 = (LinearProgressIndicatorSpec) r0;
        boolean r2 = true;
        if (r5 != 1) goto L5;
    L14:
        r1.drawHorizontallyInverse = r2;
        invalidate();
        return;
    L5:
        if (ViewCompat.G(this) != 1) goto L9;
        if (((LinearProgressIndicatorSpec) this.spec).indicatorDirection == 2) goto L14;
    L9:
        if (ViewCompat.G(this) == 0) goto L11;
    L13:
        r2 = false;
        goto L14
    L11:
        if (r5 != 3) goto L13;
        goto L13
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setProgressCompat(int r2, boolean r3) {
        S r0 = this.spec;
        if (r0 != 0) goto L5;
    L9:
        super.setProgressCompat(r2, r3);
        return;
    L5:
        if (((LinearProgressIndicatorSpec) r0).indeterminateAnimationType != 0) goto L9;
        if (isIndeterminate() == false) goto L9;
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setTrackCornerRadius(int r1) {
        super.setTrackCornerRadius(r1);
        ((LinearProgressIndicatorSpec) this.spec).validateSpec();
        invalidate();
    }
}
