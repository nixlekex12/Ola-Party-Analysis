package com.yy.hiyo.gamelist.growth.newuser;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.utils.w0;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.act.api.lowactive.GameInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class j extends YYConstraintLayout {

    @NotNull
    private final GameInfo d;

    @Nullable
    private final k f;
    private boolean g;
    private boolean h;
    private float i;
    private float j;
    private int k;
    private int l;
    private int m;

    @Nullable
    private RecycleImageView n;

    public static final class a extends AnimatorListenerAdapter {
        final /* synthetic */ j a;

        a(j r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationEnd(r2);
            this.a.requestLayout();
            k r3 = this.a.getListener();
            if (r3 == null) goto L6;
            r3.Y();
            return;
        }
    }

    public static final class b implements Animator.AnimatorListener {
        final /* synthetic */ j a;

        b(j r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animator");
            k r4 = this.a.getListener();
            if (r4 == null) goto L5;
            r4.b(this.a);
        L5:
            NewUserPathStatic r5 = NewUserPathStatic.a;
            String r0 = this.a.getInfo().id;
            Intrinsics.checkNotNullExpressionValue(r0, "info.id");
            r5.b(r0, NewUserPathStatic.CloseType.SLIDE);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animator");
        }
    }

    public static final class c implements Animator.AnimatorListener {
        final /* synthetic */ j a;

        c(j r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animator");
            j.v3(this.a, false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animator");
        }
    }

    @JvmOverloads
    public j(@NotNull Context r2, @Nullable AttributeSet r3, int r4, @NotNull GameInfo r5, @Nullable k r6) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r5, "info");
        super(r2, r3, r4);
        this.d = r5;
        this.f = r6;
        this.l = w0.d(8.0f);
        View.inflate(r2, R.layout.view_new_user_float, this);
        setLayoutParams(new ConstraintLayout.LayoutParams(-1, -2));
        RecycleImageView r7 = (RecycleImageView) findViewById(R.id.ivIcon);
        this.n = r7;
        com.yy.base.imageloader.g.Q(r7, r5.icon);
        NewUserPathStatic r8 = NewUserPathStatic.a;
        String r9 = r5.id;
        Intrinsics.checkNotNullExpressionValue(r9, "info.id");
        r8.c(r9);
    }

    public /* synthetic */ j(Context r7, AttributeSet r8, int r9, GameInfo r10, k r11, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 2) == 0) goto L5;
        r8 = null;
    L5:
        AttributeSet r2 = r8;
        if ((r12 & 4) == 0) goto L8;
        int r3 = 0;
    L9:
        this(r7, r2, r3, r10, r11);
        return;
    L8:
        r3 = r9;
        goto L9
    }

    private static final void C3(j r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        k r0 = r1.f;
        if (r0 == null) goto L6;
        r0.b(r1);
        return;
    }

    private final void D3(final int r6, final int r7, int r8, int r9) {
        this.h = true;
        if (r7 != 1) goto L5;
        r8 = r9;
    L5:
        ValueAnimator r10 = com.yy.base.ani.h.ofInt(new int[]{Math.abs(r6), r8});
        com.yy.base.ani.a.c(r10, this, "NewUserFloatingView_PlayExit");
        r10.setDuration(500);
        r10.setRepeatCount(0);
        r10.setRepeatMode(1);
        r10.addUpdateListener(new g(r7, r6, this));
        r10.addListener(new b(this));
        r10.start();
    }

    private static final void H3(int r2, int r3, j r4, ValueAnimator r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "valueAnimator");
        Object r6 = r5.getAnimatedValue();
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.Int");
        int r7 = ((Integer) r6).intValue();
        if (r2 != 1) goto L7;
        if (r3 <= 0) goto L6;
        r7 = -r7;
    L6:
        r4.scrollTo(r7, 0);
        return;
    L7:
        r4.scrollTo(0, r7);
    }

    private final void J3(final int r7, final int r8) {
        this.h = true;
        ValueAnimator r1 = com.yy.base.ani.h.ofInt(new int[]{Math.abs(r7), 0});
        com.yy.base.ani.a.c(r1, this, "NewUserFloatingView_PlayReset");
        r1.setDuration(50);
        r1.setRepeatCount(0);
        r1.setRepeatMode(1);
        r1.addUpdateListener(new h(r7, r8, this));
        r1.addListener(new c(this));
        r1.start();
    }

    private static final void K3(int r1, int r2, j r3, ValueAnimator r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "valueAnimator");
        Object r5 = r4.getAnimatedValue();
        Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Int");
        int r6 = ((Integer) r5).intValue();
        if (r1 <= 0) goto L6;
        r6 = -r6;
    L6:
        if (r2 != 1) goto L8;
        r3.scrollTo(r6, 0);
        return;
    L8:
        r3.scrollTo(0, r6);
    }

    public static /* synthetic */ void r3(j r0) {
        C3(r0);
    }

    public static /* synthetic */ void s3(int r0, int r1, j r2, ValueAnimator r3) {
        H3(r0, r1, r2, r3);
    }

    public static /* synthetic */ void t3(int r0, int r1, j r2, ValueAnimator r3) {
        K3(r0, r1, r2, r3);
    }

    public static /* synthetic */ void u3(j r0) {
        z3(r0);
    }

    public static final /* synthetic */ void v3(j r0, boolean r1) {
        r0.h = r1;
    }

    private final void w3() {
        setTranslationY(-getHeight());
        setVisibility(0);
        setFocusable(true);
        ObjectAnimator r3 = ObjectAnimator.ofFloat(this, "translationY", new float[]{-getHeight(), 0.0f});
        r3.setDuration(300);
        r3.addListener(new a(this));
        float r5 = w0.d(8.0f);
        ObjectAnimator r4 = ObjectAnimator.ofFloat(this, "translationX", new float[]{0.0f, -r5, 0.0f, r5, 0.0f});
        r4.setInterpolator(new LinearInterpolator());
        r4.setRepeatCount(1);
        r4.setDuration(200);
        AnimatorSet r6 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r6, this, "");
        r6.playSequentially(new Animator[]{r3, r4});
        r6.start();
    }

    private final int y3(float r9, float r10) {
        if (((int) Math.sqrt(Math.pow(((double) r9) - ((double) this.j), 2.0d) + Math.pow(((double) r10) - ((double) this.i), 2.0d))) >= this.l) goto L6;
        return 0;
    L6:
        if (Math.abs(r9 - this.j) < Math.abs(r10 - this.i)) goto L8;
        int r11 = 1;
    L9:
        m.l("NewUserFloatingView", "judgeMoveDirection value: %s", new Object[]{Integer.valueOf(r11)});
        return r11;
    L8:
        r11 = 2;
        goto L9
    }

    private static final void z3(j r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.w3();
    }

    public final void B3() {
        ViewCompat.e(this).q(-getHeight()).i(300).j(new AccelerateInterpolator()).r(new i(this)).o();
        NewUserPathStatic r0 = NewUserPathStatic.a;
        String r1 = this.d.id;
        Intrinsics.checkNotNullExpressionValue(r1, "info.id");
        r0.b(r1, NewUserPathStatic.CloseType.TIMEOUT);
    }

    @NotNull
    public final GameInfo getInfo() {
        return this.d;
    }

    @Nullable
    public final k getListener() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
        if (this.g == true) goto L6;
        this.g = true;
        post(new f(this));
        return;
    }

    @Override // android.view.View
    public boolean onTouchEvent(@Nullable MotionEvent r5) {
        if (this.h == false) goto L5;
        return false;
    L5:
        if (r5 == null) goto L7;
        Integer r0 = Integer.valueOf(r5.getAction());
    L9:
        if (r0 == null) goto L17;
        if (r0.intValue() != 0) goto L17;
        this.k = 0;
        this.m = 0;
        this.i = r5.getRawY();
        this.j = r5.getRawX();
        k r6 = this.f;
        if (r6 == null) goto L48;
        r6.a(this);
    L48:
        return true;
    L17:
        if (r0 == null) goto L30;
        if (r0.intValue() != 2) goto L30;
        float r1 = r5.getRawX();
        float r7 = r5.getRawY();
        int r3 = this.m;
        if (r3 != 0) goto L24;
        this.m = y3(r1, r7);
        goto L48
    L24:
        if (r3 != 1) goto L26;
        int r8 = (int) (r1 - this.j);
        this.k = r8;
        scrollTo(-r8, 0);
        goto L48
    L26:
        float r2 = this.i;
        if (r2 < r7) goto L48;
        int r9 = (int) (r2 - r7);
        this.k = r9;
        scrollTo(0, r9);
    L30:
        if (this.m != 0) goto L32;
    L44:
        k r10 = this.f;
        if (r10 == null) goto L47;
        r10.c(this);
    L47:
        NewUserPathStatic r11 = NewUserPathStatic.a;
        String r4 = this.d.id;
        Intrinsics.checkNotNullExpressionValue(r4, "info.id");
        r11.a(r4);
        String r12 = this.d.id;
        Intrinsics.checkNotNullExpressionValue(r12, "info.id");
        r11.b(r12, NewUserPathStatic.CloseType.CLICK);
        goto L48
    L32:
        if (this.k == 0) goto L44;
        int r13 = getMeasuredWidth();
        int r14 = getMeasuredHeight();
        if (this.m != 1) goto L41;
        if (Math.abs(this.k) <= ((r13 * 2) / 10)) goto L39;
        D3(this.k, 1, getMeasuredHeight(), getMeasuredWidth());
        goto L48
    L39:
        J3(this.k, 1);
        goto L48
    L41:
        if (Math.abs(this.k) <= ((r14 * 2) / 10)) goto L43;
        D3(this.k, 2, getMeasuredHeight(), getMeasuredWidth());
        goto L48
    L43:
        J3(this.k, 2);
        goto L48
    L7:
        r0 = null;
        goto L9
    }
}
