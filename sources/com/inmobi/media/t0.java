package com.inmobi.media;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class t0 {
    public final String a;

    @NotNull
    public final List<a> b;
    public boolean c;

    public final class a {

        @NotNull
        public Animator a;
        public long b;
        public boolean c;

        public a(t0 r2, @NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            Intrinsics.checkNotNullParameter(r3, "animator");
            this.a = r3;
        }
    }

    public t0() {
        this.a = t0.class.getSimpleName();
        this.b = new ArrayList();
    }

    public static final void a(s8.a r1, View r2, ValueAnimator r3) {
        Intrinsics.checkNotNullParameter(r2, "$view");
        Intrinsics.checkNotNullParameter(r3, "valueAnimator");
        if (r1 == null) goto L8;
        Object r4 = r3.getAnimatedValue();
        if (r4 == null) goto L11;
        r1.a = (int) ((Float) r4).floatValue();
        goto L8
    L11:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
    L8:
        r2.setLayoutParams(r1);
        r2.requestLayout();
    }

    public static final void b(s8.a r1, View r2, ValueAnimator r3) {
        Intrinsics.checkNotNullParameter(r2, "$view");
        Intrinsics.checkNotNullParameter(r3, "valueAnimator");
        if (r1 == null) goto L8;
        Object r4 = r3.getAnimatedValue();
        if (r4 == null) goto L11;
        r1.b = (int) ((Float) r4).floatValue();
        goto L8
    L11:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
    L8:
        r2.setLayoutParams(r1);
        r2.requestLayout();
    }

    public final Animator a(final View r3, float r4, float r5) {
        ValueAnimator r6 = ValueAnimator.ofFloat(new float[]{r4, r5});
        ViewGroup.LayoutParams r7 = r3.getLayoutParams();
        if ((r7 instanceof s8.a) == false) goto L5;
        final s8.a r8 = (s8.a) r7;
    L6:
        r6.addUpdateListener(new gk(r8, r3));
        Intrinsics.checkNotNullExpressionValue(r6, "animator");
        return r6;
    L5:
        r8 = null;
        goto L6
    }

    public final Animator a(View r2, String r3, float r4, float r5) {
        r2.setPivotX(0.0f);
        r2.setPivotY(0.0f);
        ObjectAnimator r6 = ObjectAnimator.ofFloat(r2, r3, new float[]{r5 / r4});
        Intrinsics.checkNotNullExpressionValue(r6, "ofFloat(view, property, scaleFactor)");
        return r6;
    }

    public final a a(Animator r7, o8 r8) {
        r7.setDuration(0);
        r7.setStartDelay(0);
        m9 r9 = r8.d.k;
        if (r9 == null) goto L10;
        m9.a r0 = r9.a;
        m9.a r10 = r9.b;
        if (r10 == null) goto L7;
        r7.setDuration(r10.a() * ((long) 1000));
    L7:
        if (r0 == null) goto L10;
        r7.setStartDelay(r0.a() * ((long) 1000));
    L10:
        return new a(this, r7);
    }

    public final void a(@Nullable List<a> r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        Iterator<a> r6 = r5.iterator();
    L6:
        if (r6.hasNext() == false) goto L13;
        a r0 = r6.next();
        if (r0.c == true) goto L11;
        ValueAnimator r1 = (ValueAnimator) r0.a;
        r1.setCurrentPlayTime(r0.b);
        r1.start();
    L11:
        if (this.b.contains(r0) == true) goto L6;
        this.b.add(r0);
        goto L6
    }

    public final Animator b(final View r3, float r4, float r5) {
        ValueAnimator r6 = ValueAnimator.ofFloat(new float[]{r4, r5});
        ViewGroup.LayoutParams r7 = r3.getLayoutParams();
        if ((r7 instanceof s8.a) == false) goto L5;
        final s8.a r8 = (s8.a) r7;
    L6:
        r6.addUpdateListener(new fk(r8, r3));
        Intrinsics.checkNotNullExpressionValue(r6, "animator");
        return r6;
    L5:
        r8 = null;
        goto L6
    }
}
