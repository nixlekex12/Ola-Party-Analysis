package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.StyleRes;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.resources.MaterialResources;
import com.live.party.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BaseProgressIndicatorSpec {
    public int hideAnimationBehavior;

    @NonNull
    public int[] indicatorColors;
    public int showAnimationBehavior;

    @ColorInt
    public int trackColor;

    @Px
    public int trackCornerRadius;

    @Px
    public int trackThickness;

    protected BaseProgressIndicatorSpec(@NonNull Context r10, @Nullable AttributeSet r11, @AttrRes int r12, @StyleRes int r13) {
        this.indicatorColors = new int[0];
        int r1 = r10.getResources().getDimensionPixelSize(R.dimen.mtrl_progress_track_thickness);
        TypedArray r14 = ThemeEnforcement.obtainStyledAttributes(r10, r11, new int[]{android.R.attr.indeterminate, R.attr.hideAnimationBehavior, R.attr.indicatorColor, R.attr.minHideDelay, R.attr.showAnimationBehavior, R.attr.showDelay, R.attr.trackColor, R.attr.trackCornerRadius, R.attr.trackThickness}, r12, r13, new int[0]);
        this.trackThickness = MaterialResources.getDimensionPixelSize(r10, r14, 8, r1);
        this.trackCornerRadius = Math.min(MaterialResources.getDimensionPixelSize(r10, r14, 7, 0), this.trackThickness / 2);
        this.showAnimationBehavior = r14.getInt(4, 0);
        this.hideAnimationBehavior = r14.getInt(1, 0);
        loadIndicatorColors(r10, r14);
        loadTrackColor(r10, r14);
        r14.recycle();
    }

    private void loadIndicatorColors(@NonNull Context r6, @NonNull TypedArray r7) {
        if (r7.hasValue(2) == true) goto L7;
        this.indicatorColors = new int[]{MaterialColors.getColor(r6, R.attr.colorPrimary, -1)};
        return;
    L7:
        if (r7.peekValue(2).type == 1) goto L10;
        this.indicatorColors = new int[]{r7.getColor(2, -1)};
        return;
    L10:
        int[] r8 = r6.getResources().getIntArray(r7.getResourceId(2, -1));
        this.indicatorColors = r8;
        if (r8.length == 0) goto L14;
        return;
    L14:
        throw new IllegalArgumentException("indicatorColors cannot be empty when indicatorColor is not used.");
    }

    private void loadTrackColor(@NonNull Context r3, @NonNull TypedArray r4) {
        if (r4.hasValue(6) == false) goto L7;
        int r5 = r4.getColor(6, -1);
    L5:
        this.trackColor = r5;
        return;
    L7:
        this.trackColor = this.indicatorColors[0];
        TypedArray r6 = r3.getTheme().obtainStyledAttributes(new int[]{android.R.attr.disabledAlpha});
        float r7 = r6.getFloat(0, 0.2f);
        r6.recycle();
        r5 = MaterialColors.compositeARGBWithAlpha(this.trackColor, (int) (r7 * 255.0f));
        goto L5
    }

    public boolean isHideAnimationEnabled() {
        if (this.hideAnimationBehavior == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean isShowAnimationEnabled() {
        if (this.showAnimationBehavior == 0) goto L5;
        return true;
    L5:
        return false;
    }

    abstract void validateSpec();
}
