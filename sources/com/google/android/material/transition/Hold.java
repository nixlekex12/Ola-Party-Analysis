package com.google.android.material.transition;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.transition.Visibility;
import androidx.transition.b0;

/* JADX INFO: loaded from: classes3.dex */
public final class Hold extends Visibility {
    public Hold() {
    }

    @Override // androidx.transition.Visibility
    @NonNull
    public Animator onAppear(@NonNull ViewGroup r1, @NonNull View r2, @Nullable b0 r3, @Nullable b0 r4) {
        return ValueAnimator.ofFloat(new float[]{0.0f});
    }

    @Override // androidx.transition.Visibility
    @NonNull
    public Animator onDisappear(@NonNull ViewGroup r1, @NonNull View r2, @Nullable b0 r3, @Nullable b0 r4) {
        return ValueAnimator.ofFloat(new float[]{0.0f});
    }
}
