package com.yy.game.gamemodule.pkgame.gameresult.pkevent;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class r {

    public static final class a extends AnimatorListenerAdapter {
        final /* synthetic */ Function0<Unit> a;

        a(Function0<Unit> r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationEnd(r2);
            this.a.invoke();
        }
    }

    public static final /* synthetic */ void a(ValueAnimator r0, Function0 r1) {
        b(r0, r1);
    }

    private static final void b(ValueAnimator r1, Function0<Unit> r2) {
        r1.addListener(new a(r2));
    }
}
