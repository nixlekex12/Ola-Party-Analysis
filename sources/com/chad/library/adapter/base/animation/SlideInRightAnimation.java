package com.chad.library.adapter.base.animation;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class SlideInRightAnimation implements BaseAnimation {
    public SlideInRightAnimation() {
    }

    @Override // com.chad.library.adapter.base.animation.BaseAnimation
    public Animator[] getAnimators(View r6) {
        return new Animator[]{ObjectAnimator.ofFloat(r6, "translationX", new float[]{r6.getRootView().getWidth(), 0.0f})};
    }
}
