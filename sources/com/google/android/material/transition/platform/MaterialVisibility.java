package com.google.android.material.transition.platform;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.transition.TransitionValues;
import android.transition.Visibility;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.animation.AnimatorSetCompat;
import com.google.android.material.transition.platform.VisibilityAnimatorProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@RequiresApi
abstract class MaterialVisibility<P extends VisibilityAnimatorProvider> extends Visibility {
    private final List<VisibilityAnimatorProvider> additionalAnimatorProviders;
    private final P primaryAnimatorProvider;

    @Nullable
    private VisibilityAnimatorProvider secondaryAnimatorProvider;

    protected MaterialVisibility(P r2, @Nullable VisibilityAnimatorProvider r3) {
        this.additionalAnimatorProviders = new ArrayList();
        this.primaryAnimatorProvider = r2;
        this.secondaryAnimatorProvider = r3;
        setInterpolator(AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR);
    }

    private static void addAnimatorIfNeeded(List<Animator> r0, @Nullable VisibilityAnimatorProvider r1, ViewGroup r2, View r3, boolean r4) {
        if (r1 != null) goto L4;
        return;
    L4:
        if (r4 == false) goto L6;
        Animator r5 = r1.createAppear(r2, r3);
    L7:
        if (r5 == null) goto L10;
        r0.add(r5);
        return;
    L10:
        return;
    L6:
        r5 = r1.createDisappear(r2, r3);
        goto L7
    }

    private Animator createAnimator(ViewGroup r5, View r6, boolean r7) {
        AnimatorSet r0 = new AnimatorSet();
        ArrayList r1 = new ArrayList();
        addAnimatorIfNeeded(r1, this.primaryAnimatorProvider, r5, r6, r7);
        addAnimatorIfNeeded(r1, this.secondaryAnimatorProvider, r5, r6, r7);
        Iterator<VisibilityAnimatorProvider> r2 = this.additionalAnimatorProviders.iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        addAnimatorIfNeeded(r1, r2.next(), r5, r6, r7);
        goto L4
    L6:
        AnimatorSetCompat.playTogether(r0, r1);
        return r0;
    }

    public void addAdditionalAnimatorProvider(@NonNull VisibilityAnimatorProvider r2) {
        this.additionalAnimatorProviders.add(r2);
    }

    public void clearAdditionalAnimatorProvider() {
        this.additionalAnimatorProviders.clear();
    }

    @NonNull
    public P getPrimaryAnimatorProvider() {
        return this.primaryAnimatorProvider;
    }

    @Nullable
    public VisibilityAnimatorProvider getSecondaryAnimatorProvider() {
        return this.secondaryAnimatorProvider;
    }

    @Override // android.transition.Visibility
    public Animator onAppear(ViewGroup r1, View r2, TransitionValues r3, TransitionValues r4) {
        return createAnimator(r1, r2, true);
    }

    @Override // android.transition.Visibility
    public Animator onDisappear(ViewGroup r1, View r2, TransitionValues r3, TransitionValues r4) {
        return createAnimator(r1, r2, false);
    }

    public boolean removeAdditionalAnimatorProvider(@NonNull VisibilityAnimatorProvider r2) {
        return this.additionalAnimatorProviders.remove(r2);
    }

    public void setSecondaryAnimatorProvider(@Nullable VisibilityAnimatorProvider r1) {
        this.secondaryAnimatorProvider = r1;
    }
}
