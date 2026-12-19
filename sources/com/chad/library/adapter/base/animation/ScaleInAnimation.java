package com.chad.library.adapter.base.animation;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class ScaleInAnimation implements BaseAnimation {
    private final float mFrom;

    public ScaleInAnimation() {
        this(0.5f);
    }

    public ScaleInAnimation(float r1) {
        this.mFrom = r1;
    }

    @Override // com.chad.library.adapter.base.animation.BaseAnimation
    public Animator[] getAnimators(View r8) {
        return new ObjectAnimator[]{ObjectAnimator.ofFloat(r8, "scaleX", new float[]{this.mFrom, 1.0f}), ObjectAnimator.ofFloat(r8, "scaleY", new float[]{this.mFrom, 1.0f})};
    }
}
