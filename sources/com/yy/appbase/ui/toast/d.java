package com.yy.appbase.ui.toast;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.weight.extensions.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class d {

    @NotNull
    private final Context a;

    @Nullable
    private YYTextView b;

    @Nullable
    private ViewGroup c;

    @NotNull
    private final List<f> d;

    @Nullable
    private f e;

    @Nullable
    private AnimatorSet f;

    @Nullable
    private ObjectAnimator g;

    @NotNull
    private final Runnable h;

    public static final class a extends com.yy.appbase.callback.f {
        final /* synthetic */ d a;

        a(d r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            f r3 = d.e(this.a);
            if (r3 != null) goto L5;
            d.f(this.a, null);
            d.d(this.a);
            return;
        L5:
            d.g(this.a, r3);
            d.f(this.a, r3);
        }
    }

    public static final class b extends com.yy.appbase.callback.f {
        final /* synthetic */ d a;
        final /* synthetic */ f b;

        b(d r1, f r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            u.X(d.c(this.a), this.b.a());
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            ViewGroup r3 = d.b(this.a);
            if (r3 == null) goto L6;
            k.Y(r3);
            return;
        }
    }

    public d(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.a = r2;
        this.d = new ArrayList(5);
        this.h = new c(this);
    }

    public static /* synthetic */ void a(d r0) {
        q(r0);
    }

    public static final /* synthetic */ ViewGroup b(d r0) {
        return r0.c;
    }

    public static final /* synthetic */ Runnable c(d r0) {
        return r0.h;
    }

    public static final /* synthetic */ void d(d r0) {
        r0.k();
    }

    public static final /* synthetic */ f e(d r0) {
        return r0.m();
    }

    public static final /* synthetic */ void f(d r0, f r1) {
        r0.e = r1;
    }

    public static final /* synthetic */ void g(d r0, f r1) {
        r0.n(r1);
    }

    private final void h() {
        AnimatorSet r0 = this.f;
        Boolean r1 = null;
        if (r0 == null) goto L5;
        Boolean r2 = Boolean.valueOf(r0.isStarted());
    L7:
        if (com.yy.appbase.extension.a.a(r2) == false) goto L11;
        AnimatorSet r3 = this.f;
        if (r3 == null) goto L11;
        r3.end();
    L11:
        ObjectAnimator r4 = this.g;
        if (r4 == null) goto L15;
        r1 = Boolean.valueOf(r4.isStarted());
    L15:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L19;
        ObjectAnimator r5 = this.g;
        if (r5 == null) goto L19;
        r5.end();
    L19:
        u.Y(this.h);
        ViewGroup r6 = this.c;
        if (r6 == null) goto L22;
        k.E(r6);
    L22:
        ViewGroup r7 = this.c;
        if (r7 == null) goto L26;
        r7.removeAllViews();
        return;
    L26:
        return;
    L5:
        r2 = null;
        goto L7
    }

    private final void i() {
        if (this.g != null) goto L5;
        ObjectAnimator r0 = com.yy.base.ani.g.a(this.c, View.ALPHA, new float[]{1.0f, 0.0f}).setDuration(500);
        this.g = r0;
        Intrinsics.e(r0);
        r0.addListener(new a(this));
        com.yy.base.ani.a.c(this.g, this.c, "");
    L5:
        ObjectAnimator r1 = this.g;
        Intrinsics.e(r1);
        if (r1.isStarted() == true) goto L9;
        ObjectAnimator r2 = this.g;
        Intrinsics.e(r2);
        r2.start();
        return;
    }

    private final void k() {
        ViewGroup r0 = this.c;
        boolean r1 = false;
        if (r0 != null) goto L5;
    L7:
        if (r1 == false) goto L13;
        ViewGroup r2 = this.c;
        if (r2 == null) goto L14;
        r2.setVisibility(8);
        return;
    L14:
        return;
    L13:
        return;
    L5:
        if (r0.getVisibility() != 0) goto L7;
        r1 = true;
        goto L7
    }

    private final void l(f r5) {
        Iterator<f> r0 = this.d.iterator();
        int r1 = 0;
    L4:
        if (r0.hasNext() == false) goto L9;
        if (r0.next().d() < r5.d()) goto L9;
        r1 = r1 + 1;
    L9:
        this.d.add(r1, r5);
    }

    private final f m() {
        if (this.d.isEmpty() == false) goto L6;
        return null;
    L6:
        return this.d.remove(0);
    }

    private final void n(f r5) {
        h();
        YYTextView r1 = null;
        if (r5.e() <= 0) goto L5;
        LayoutInflater r0 = LayoutInflater.from(this.a);
        int r2 = r5.e();
    L6:
        View r3 = r0.inflate(r2, null);
        if (r5.b() <= 0.0f) goto L12;
        if (r3 == null) goto L10;
        ViewGroup r4 = (ViewGroup) r3.findViewById(R.id.rootView);
    L11:
        Intrinsics.f(r4, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup.LayoutParams r6 = r4.getLayoutParams();
        Intrinsics.f(r6, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) r6).topMargin = (int) r5.b();
        goto L12
    L10:
        r4 = null;
    L12:
        ViewGroup r7 = this.c;
        if (r7 == null) goto L15;
        r7.addView(r3);
    L15:
        if (r3 == null) goto L17;
        YYTextView r8 = (YYTextView) r3.findViewById(R.id.toast_msg);
    L19:
        if ((r8 instanceof YYTextView) == false) goto L21;
        r1 = r8;
    L21:
        this.b = r1;
        if (r1 == null) goto L25;
        r1.setText(r5.c());
    L25:
        p(r5);
        return;
    L17:
        r8 = null;
        goto L19
    L5:
        r0 = LayoutInflater.from(this.a);
        r2 = R.layout.layout_default_toast;
        goto L6
    }

    private final void p(f r9) {
        if (this.f != null) goto L5;
        ObjectAnimator r0 = com.yy.base.ani.g.a(this.c, View.TRANSLATION_Y, new float[]{-w0.d(54.0f), 0.0f}).setDuration(500);
        Intrinsics.checkNotNullExpressionValue(r0, "ofFloat(\n               …       ).setDuration(500)");
        r0.addListener(new b(this, r9));
        ObjectAnimator r10 = com.yy.base.ani.g.a(this.c, View.ALPHA, new float[]{0.0f, 1.0f}).setDuration(500);
        Intrinsics.checkNotNullExpressionValue(r10, "ofFloat(rootView, View.A…        .setDuration(500)");
        AnimatorSet r1 = com.yy.base.ani.f.a();
        this.f = r1;
        com.yy.base.ani.a.c(r1, this.c, "");
        AnimatorSet r2 = this.f;
        Intrinsics.e(r2);
        r2.playTogether(new Animator[]{r0, r10});
    L5:
        AnimatorSet r11 = this.f;
        Intrinsics.e(r11);
        if (r11.isStarted() == true) goto L18;
        ObjectAnimator r12 = this.g;
        if (r12 == null) goto L10;
        Boolean r13 = Boolean.valueOf(r12.isStarted());
    L12:
        if (com.yy.appbase.extension.a.a(r13) == false) goto L16;
        ObjectAnimator r14 = this.g;
        if (r14 == null) goto L16;
        r14.end();
    L16:
        AnimatorSet r15 = this.f;
        Intrinsics.e(r15);
        r15.start();
        return;
    L10:
        r13 = null;
        goto L12
    }

    private static final void q(d r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.i();
    }

    @Nullable
    public final View j() {
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-1, -1);
        r0.gravity = 17;
        YYFrameLayout r1 = new YYFrameLayout(this.a);
        this.c = r1;
        r1.setLayoutParams(r0);
        return this.c;
    }

    public final void o(@Nullable f r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (TextUtils.isEmpty(r6.c()) == false) goto L7;
        return;
    L7:
        if (Intrinsics.c(r6, this.e) == false) goto L10;
        this.e = r6;
        u.Z(this.h);
        u.X(this.h, r6.a());
        return;
    L10:
        int r0 = this.d.indexOf(r6);
        if (r0 < 0) goto L16;
        f r1 = this.d.get(r0);
        r1.f(Math.max(r1.a(), r6.a()));
        r6.f(r1.a());
        if (r1.d() < r6.d()) goto L15;
        return;
    L15:
        this.d.remove(r1);
    L16:
        l(r6);
        if (this.e != null) goto L21;
        this.h.run();
        return;
    }
}
