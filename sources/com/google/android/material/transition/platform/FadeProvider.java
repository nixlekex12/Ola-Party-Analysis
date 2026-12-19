package com.google.android.material.transition.platform;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
public final class FadeProvider implements VisibilityAnimatorProvider {
    private float incomingEndThreshold;

    public FadeProvider() {
        this.incomingEndThreshold = 1.0f;
    }

    private static Animator createFadeAnimator(final View r8, final float r9, final float r10, @FloatRange final float r11, @FloatRange final float r12, final float r13) {
        ValueAnimator r0 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        r0.addUpdateListener(new AnonymousClass1(r8, r9, r10, r11, r12));
        r0.addListener(new AnonymousClass2(r8, r13));
        return r0;
    }

    @Override // com.google.android.material.transition.platform.VisibilityAnimatorProvider
    @Nullable
    public Animator createAppear(@NonNull ViewGroup r7, @NonNull View r8) {
        if (r8.getAlpha() != 0.0f) goto L5;
        float r5 = 1.0f;
    L6:
        float r2 = r5;
        return createFadeAnimator(r8, 0.0f, r2, 0.0f, this.incomingEndThreshold, r5);
    L5:
        r5 = r8.getAlpha();
        goto L6
    }

    @Override // com.google.android.material.transition.platform.VisibilityAnimatorProvider
    @Nullable
    public Animator createDisappear(@NonNull ViewGroup r7, @NonNull View r8) {
        if (r8.getAlpha() != 0.0f) goto L5;
        float r5 = 1.0f;
    L7:
        return createFadeAnimator(r8, r5, 0.0f, 0.0f, 1.0f, r5);
    L5:
        r5 = r8.getAlpha();
        goto L7
    }

    public float getIncomingEndThreshold() {
        return this.incomingEndThreshold;
    }

    public void setIncomingEndThreshold(float r1) {
        this.incomingEndThreshold = r1;
    }
}
