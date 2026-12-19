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
public final class FadeThroughProvider implements VisibilityAnimatorProvider {
    public FadeThroughProvider() {
    }

    private static Animator createFadeThroughAnimator(final View r8, final float r9, final float r10, @FloatRange final float r11, @FloatRange final float r12, final float r13) {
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
    L7:
        return createFadeThroughAnimator(r8, 0.0f, r5, 0.35f, 1.0f, r5);
    L5:
        r5 = r8.getAlpha();
        goto L7
    }

    @Override // com.google.android.material.transition.platform.VisibilityAnimatorProvider
    @Nullable
    public Animator createDisappear(@NonNull ViewGroup r7, @NonNull View r8) {
        if (r8.getAlpha() != 0.0f) goto L5;
        float r5 = 1.0f;
    L7:
        return createFadeThroughAnimator(r8, r5, 0.0f, 0.0f, 0.35f, r5);
    L5:
        r5 = r8.getAlpha();
        goto L7
    }
}
