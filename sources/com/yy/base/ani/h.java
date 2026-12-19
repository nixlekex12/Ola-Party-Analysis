package com.yy.base.ani;

import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes5.dex */
public class h extends ValueAnimator {
    public static ValueAnimator ofFloat(float... r0) {
        ValueAnimator r1 = ValueAnimator.ofFloat(r0);
        b.e(r1);
        return r1;
    }

    public static ValueAnimator ofInt(int... r0) {
        ValueAnimator r1 = ValueAnimator.ofInt(r0);
        b.e(r1);
        return r1;
    }

    public static ValueAnimator ofObject(TypeEvaluator r0, Object... r1) {
        ValueAnimator r2 = ValueAnimator.ofObject(r0, r1);
        b.e(r2);
        return r2;
    }
}
