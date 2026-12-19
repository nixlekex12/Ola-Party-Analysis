package com.yy.im.pushnotify;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.core.view.ViewCompat;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public abstract class f extends YYFrameLayout implements View.OnTouchListener {
    private int a;
    private boolean b;

    @Nullable
    private com.yy.appbase.notify.c c;

    @NotNull
    private List<WeakReference<com.yy.appbase.notify.c>> d;
    private boolean f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private boolean l;

    @NotNull
    private final Runnable m;

    @NotNull
    private com.yy.base.taskexecutor.i n;

    public static final class a extends AnimatorListenerAdapter {
        final /* synthetic */ f a;

        a(f r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            super.onAnimationEnd(r3);
            this.a.requestLayout();
            com.yy.appbase.notify.c r4 = this.a.getMPushLayoutAnimateListener();
            if (r4 == null) goto L5;
            r4.Y();
        L5:
            this.a.Ac("onShowed", new Object[0]);
        }
    }

    public static final class b implements Animator.AnimatorListener {
        final /* synthetic */ f a;

        b(f r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r4) {
            Intrinsics.checkNotNullParameter(r4, "animator");
            this.a.Ac("onExit", new Object[0]);
            com.yy.appbase.notify.c r5 = this.a.getMPushLayoutAnimateListener();
            if (r5 == null) goto L6;
            r5.u9(this.a, false, false);
            return;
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
        final /* synthetic */ f a;

        c(f r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animator");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r4) {
            Intrinsics.checkNotNullParameter(r4, "animator");
            com.yy.appbase.notify.c r5 = this.a.getMPushLayoutAnimateListener();
            if (r5 == null) goto L5;
            r5.tk(this.a);
        L5:
            this.a.Ac("onReset", new Object[0]);
            f.pc(this.a, false);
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

    public f(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        this.d = new ArrayList();
        this.j = w0.d(8.0f);
        Runnable r0 = new e(this);
        this.m = r0;
        com.yy.base.taskexecutor.i r1 = u.j(r0, 1000, true);
        Intrinsics.checkNotNullExpressionValue(r1, "createAPollExecuter(switchRunnable, 1000, true)");
        this.n = r1;
        this.a = ViewConfiguration.get(r4).getScaledTouchSlop();
        setOnTouchListener(this);
        this.n.setTag("BaseMessageToastView " + getClass().hashCode());
        com.yy.base.taskexecutor.i r5 = this.n;
        Intrinsics.f(this, "null cannot be cast to non-null type com.yy.base.memoryrecycle.views.IRecycleView");
        r5.c(this);
    }

    private static final void Cc(boolean r2, f r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Object[] r0 = new Object[0];
        if (r2 == false) goto L5;
        r3.Ac("onTimeOut", r0);
    L6:
        com.yy.appbase.notify.c r1 = r3.c;
        if (r1 == null) goto L10;
        r1.u9(r3, r2, true);
        return;
    L10:
        return;
    L5:
        r3.Ac("onExitByClick", r0);
        goto L6
    }

    private static final void Fc(f r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.wc();
    }

    private static final void Jc(int r2, int r3, f r4, ValueAnimator r5) {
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

    private final void Kc(final int r7, final int r8) {
        this.f = true;
        ValueAnimator r1 = com.yy.base.ani.h.ofInt(new int[]{Math.abs(r7), 0});
        com.yy.base.ani.a.c(r1, this, "");
        r1.setDuration(50);
        r1.setRepeatCount(0);
        r1.setRepeatMode(1);
        r1.addUpdateListener(new com.yy.im.pushnotify.b(r7, r8, this));
        r1.addListener(new c(this));
        r1.start();
    }

    private static final void Mc(int r1, int r2, f r3, ValueAnimator r4) {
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

    private static final void Tc(f r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Ec();
    }

    public static /* synthetic */ void gc(f r0) {
        Fc(r0);
    }

    public static /* synthetic */ void hc(boolean r0, f r1) {
        Cc(r0, r1);
    }

    public static /* synthetic */ void jc(int r0, int r1, f r2, ValueAnimator r3) {
        Mc(r0, r1, r2, r3);
    }

    public static /* synthetic */ void lc(int r0, int r1, f r2, ValueAnimator r3) {
        Jc(r0, r1, r2, r3);
    }

    public static /* synthetic */ void mc(f r0) {
        Tc(r0);
    }

    public static final /* synthetic */ void pc(f r0, boolean r1) {
        r0.f = r1;
    }

    private final int xc(int r7, int r8) {
        if (((int) Math.sqrt(Math.pow(r7 - this.h, 2.0d) + Math.pow(r8 - this.g, 2.0d))) >= this.j) goto L6;
        return 0;
    L6:
        if (Math.abs(r7 - this.h) < Math.abs(r8 - this.g)) goto L8;
        int r9 = 1;
    L9:
        com.yy.base.logger.m.l("MessageToastView", "judgeMoveDirection value: %s", new Object[]{Integer.valueOf(r9)});
        return r9;
    L8:
        r9 = 2;
        goto L9
    }

    public final void Ac(@NotNull String r7, @NotNull Object... r8) {
        Intrinsics.checkNotNullParameter(r7, "methodStr");
        Intrinsics.checkNotNullParameter(r8, "any");
        Iterator<T> r0 = this.d.iterator();
    L4:
        if (r0.hasNext() == false) goto L71;
        WeakReference r1 = (WeakReference) r0.next();
        boolean r4 = false;
        switch(r7.hashCode()) {
            case -1338248528: goto L66;
            case -1257737964: goto L60;
            case -1013369955: goto L54;
            case -888407491: goto L39;
            case 22337122: goto L33;
            case 201463643: goto L27;
            case 332528994: goto L21;
            case 628263643: goto L15;
            case 1495266075: goto L9;
            default: goto L4;
        };
    L9:
        if (r7.equals("onShowed") == false) goto L4;
        com.yy.appbase.notify.c r2 = (com.yy.appbase.notify.c) r1.get();
        if (r2 == null) goto L4;
        r2.Y();
        goto L4
    L15:
        if (r7.equals("onJumpClick") == false) goto L4;
        com.yy.appbase.notify.c r3 = (com.yy.appbase.notify.c) r1.get();
        if (r3 == null) goto L4;
        r3.F2();
        goto L4
    L21:
        if (r7.equals("onTouchDown") == false) goto L4;
        com.yy.appbase.notify.c r5 = (com.yy.appbase.notify.c) r1.get();
        if (r5 == null) goto L4;
        r5.OD(this);
        goto L4
    L27:
        if (r7.equals("onTouchUp") == false) goto L4;
        com.yy.appbase.notify.c r6 = (com.yy.appbase.notify.c) r1.get();
        if (r6 == null) goto L4;
        r6.Qd(this);
        goto L4
    L33:
        if (r7.equals("onTimeOut") == false) goto L4;
        com.yy.appbase.notify.c r9 = (com.yy.appbase.notify.c) r1.get();
        if (r9 == null) goto L4;
        r9.u9(this, true, false);
        goto L4
    L39:
        if (r7.equals("onBlockingQueue") == false) goto L4;
        com.yy.appbase.notify.c r10 = (com.yy.appbase.notify.c) r1.get();
        if (r10 == null) goto L4;
        Boolean r11 = null;
        if (r8 == null) goto L46;
        Object r12 = kotlin.collections.j.L(r8, 0);
    L48:
        if ((r12 instanceof Boolean) == false) goto L50;
        r11 = (Boolean) r12;
    L50:
        if (r11 == null) goto L52;
        r4 = r11.booleanValue();
    L52:
        r10.wf(r4);
        goto L4
    L46:
        r12 = null;
        goto L48
    L54:
        if (r7.equals("onExit") == false) goto L4;
        com.yy.appbase.notify.c r13 = (com.yy.appbase.notify.c) r1.get();
        if (r13 == null) goto L4;
        r13.u9(this, false, false);
        goto L4
    L60:
        if (r7.equals("onExitByClick") == false) goto L4;
        com.yy.appbase.notify.c r14 = (com.yy.appbase.notify.c) r1.get();
        if (r14 == null) goto L4;
        r14.u9(this, false, true);
        goto L4
    L66:
        if (r7.equals("onReset") == false) goto L4;
        com.yy.appbase.notify.c r15 = (com.yy.appbase.notify.c) r1.get();
        if (r15 == null) goto L4;
        r15.tk(this);
        goto L4
    }

    public final void Bc(final boolean r4) {
        ViewCompat.e(getContentLayout()).q(-getContentLayout().getHeight()).i(300).j(new AccelerateInterpolator()).r(new d(r4, this)).o();
    }

    public void Ec() {
    }

    protected void Ic(final int r6, final int r7, int r8, int r9) {
        this.f = true;
        if (r7 != 1) goto L5;
        r8 = r9;
    L5:
        ValueAnimator r10 = com.yy.base.ani.h.ofInt(new int[]{Math.abs(r6), r8});
        com.yy.base.ani.a.c(r10, this, "");
        r10.setDuration(500);
        r10.setRepeatCount(0);
        r10.setRepeatMode(1);
        r10.addUpdateListener(new com.yy.im.pushnotify.c(r7, r6, this));
        r10.addListener(new b(this));
        r10.start();
    }

    public final void Nc() {
        List<WeakReference<com.yy.appbase.notify.c>> r0 = this.d;
        if (r0 == null) goto L8;
        Iterator<T> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L8;
        ((WeakReference) r1.next()).clear();
    L8:
        List<WeakReference<com.yy.appbase.notify.c>> r2 = this.d;
        if (r2 == null) goto L13;
        r2.clear();
        return;
    }

    public final void Oc() {
        com.yy.base.taskexecutor.i r0 = this.n;
        if (r0 == null) goto L6;
        r0.start();
        return;
    }

    public final void Sc() {
        com.yy.base.taskexecutor.i r0 = this.n;
        if (r0 == null) goto L6;
        r0.stop();
        return;
    }

    @NotNull
    public abstract View getContentLayout();

    public final int getMDirection() {
        return this.k;
    }

    public final int getMDistance() {
        return this.i;
    }

    public final int getMDownX() {
        return this.h;
    }

    public final int getMDownY() {
        return this.g;
    }

    public final int getMMoveDistance() {
        return this.j;
    }

    @Nullable
    public final com.yy.appbase.notify.c getMPushLayoutAnimateListener() {
        return this.c;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
        if (this.l == true) goto L6;
        this.l = true;
        post(new com.yy.im.pushnotify.a(this));
        return;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(@Nullable View r5, @Nullable MotionEvent r6) {
        if (this.f == true) goto L75;
        if (r6 == null) goto L75;
        int r7 = r6.getAction();
        if (r7 != 0) goto L9;
        this.i = 0;
        this.k = 0;
        this.g = (int) r6.getRawY();
        this.h = (int) r6.getRawX();
        com.yy.appbase.notify.c r8 = this.c;
        if (r8 == null) goto L73;
        r8.OD(this);
    L73:
        Ac("onTouchDown", new Object[0]);
        this.b = false;
    L74:
        return true;
    L9:
        if (r7 == 1) goto L49;
        if (r7 != 2) goto L12;
        int r9 = (int) r6.getRawX();
        int r10 = (int) r6.getRawY();
        int r2 = this.k;
        if (r2 != 0) goto L36;
        this.k = xc(r9, r10);
    L42:
        if (this.b == true) goto L74;
        if (Math.abs(r9 - this.h) <= this.a) goto L46;
    L47:
        this.b = true;
        goto L74
    L46:
        if (Math.abs(r10 - this.g) <= this.a) goto L74;
    L36:
        if (r2 != 1) goto L38;
        int r3 = r9 - this.h;
        this.i = r3;
        scrollTo(-r3, 0);
        goto L42
    L38:
        int r4 = this.g;
        if (r4 < r10) goto L42;
        int r11 = r4 - r10;
        this.i = r11;
        scrollTo(0, r11);
        goto L42
    L12:
        if (this.k != 0) goto L14;
    L26:
        com.yy.appbase.notify.c r12 = this.c;
        if (r12 == null) goto L29;
        r12.Qd(this);
    L29:
        Ac("onTouchUp", new Object[0]);
    L31:
        if (this.b == true) goto L74;
    L69:
        uc();
        goto L74
    L14:
        if (this.i == 0) goto L26;
        int r13 = getContentLayout().getMeasuredWidth();
        int r14 = getContentLayout().getMeasuredHeight();
        if (this.k != 1) goto L23;
        if (Math.abs(this.i) <= ((r13 * 2) / 10)) goto L21;
        Ic(this.i, 1, getMeasuredHeight(), getMeasuredWidth());
        goto L31
    L21:
        Kc(this.i, 1);
        goto L31
    L23:
        if (Math.abs(this.i) <= ((r14 * 2) / 10)) goto L25;
        Ic(this.i, 2, getMeasuredHeight(), getMeasuredWidth());
        goto L31
    L25:
        Kc(this.i, 2);
        goto L31
    L49:
        if (this.k != 0) goto L51;
    L63:
        com.yy.appbase.notify.c r15 = this.c;
        if (r15 == null) goto L66;
        r15.Qd(this);
    L66:
        Ac("onTouchUp", new Object[0]);
    L68:
        if (this.b == true) goto L74;
    L51:
        if (this.i == 0) goto L63;
        int r16 = getContentLayout().getMeasuredWidth();
        int r17 = getContentLayout().getMeasuredHeight();
        if (this.k != 1) goto L60;
        if (Math.abs(this.i) <= ((r16 * 2) / 10)) goto L58;
        Ic(this.i, 1, getMeasuredHeight(), getMeasuredWidth());
        goto L68
    L58:
        Kc(this.i, 1);
        goto L68
    L60:
        if (Math.abs(this.i) <= ((r17 * 2) / 10)) goto L62;
        Ic(this.i, 2, getMeasuredHeight(), getMeasuredWidth());
        goto L68
    L62:
        Kc(this.i, 2);
    L75:
        return false;
    }

    public final void qc(@Nullable com.yy.appbase.notify.c r3) {
        if (r3 == null) goto L5;
        this.d.add(new WeakReference(r3));
        return;
    }

    public final void setMDirection(int r1) {
        this.k = r1;
    }

    public final void setMDistance(int r1) {
        this.i = r1;
    }

    public final void setMDownX(int r1) {
        this.h = r1;
    }

    public final void setMDownY(int r1) {
        this.g = r1;
    }

    public final void setMMoveDistance(int r1) {
        this.j = r1;
    }

    public final void setMPushLayoutAnimateListener(@Nullable com.yy.appbase.notify.c r1) {
        this.c = r1;
    }

    public abstract void uc();

    public void wc() {
        getContentLayout().setTranslationY(-getContentLayout().getHeight());
        getContentLayout().setVisibility(0);
        setFocusable(true);
        ObjectAnimator r2 = ObjectAnimator.ofFloat(getContentLayout(), "translationY", new float[]{-getContentLayout().getHeight(), 0.0f});
        r2.setDuration(300);
        r2.addListener(new a(this));
        float r4 = w0.d(8.0f);
        ObjectAnimator r5 = ObjectAnimator.ofFloat(getContentLayout(), "translationX", new float[]{0.0f, -r4, 0.0f, r4, 0.0f});
        r5.setInterpolator(new LinearInterpolator());
        r5.setRepeatCount(1);
        r5.setDuration(200);
        AnimatorSet r6 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r6, this, "");
        r6.playSequentially(new Animator[]{r2, r5});
        r6.start();
    }
}
