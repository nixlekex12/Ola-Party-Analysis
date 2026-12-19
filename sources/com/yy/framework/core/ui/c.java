package com.yy.framework.core.ui;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Stack;

/* JADX INFO: loaded from: classes5.dex */
public class c extends YYFrameLayout implements com.yy.framework.core.t {
    public static boolean p;
    private AbstractWindow a;
    private AbstractWindow b;
    private AbstractWindow c;
    private Stack<AbstractWindow> d;
    private boolean f;
    private boolean g;
    private ViewGroup.OnHierarchyChangeListener h;
    private ArrayList<Runnable> i;
    private AnimatorSet j;
    private long k;
    private boolean l;
    private Runnable m;
    private boolean n;
    private boolean o;

    class a implements Runnable {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            c.uc(this.a);
        }
    }

    class b implements ViewGroup.OnHierarchyChangeListener {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View r2, View r3) {
            if (com.yy.base.a.b == true) goto L5;
            return;
        L5:
            if (c.lc(this.a) == false) goto L9;
            com.yy.base.a.c("ACWindowStack", "ACWindowStack onChildViewAdded, is in dispatch drawing", new Object[0]);
            return;
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View r1, View r2) {
        }
    }

    /* JADX INFO: renamed from: com.yy.framework.core.ui.c$c, reason: collision with other inner class name */
    class RunnableC0855c implements Runnable {
        final /* synthetic */ AbstractWindow a;
        final /* synthetic */ c b;

        RunnableC0855c(c r1, AbstractWindow r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c.pc(this.b) == false) goto L5;
            return;
        L5:
            if (c.mc(this.b) == true) goto L11;
            AbstractWindow r0 = this.a;
            if (r0 == null) goto L12;
            c.Ac(this.b, r0);
            return;
        L12:
            return;
        }
    }

    class d implements Animation.AnimationListener {
        final /* synthetic */ AbstractWindow a;
        final /* synthetic */ AbstractWindow b;
        final /* synthetic */ c c;

        class a implements Runnable {
            final /* synthetic */ d a;

            a(d r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (com.yy.base.a.b == false) goto L5;
                d r2 = this.a;
                com.yy.base.a.b("ACWindowStack", "startPushAnimation front %s back %s end", new Object[]{r2.a, r2.b});
            L5:
                c.xc(this.a.c);
                c.qc(this.a.c).remove(this);
            }
        }

        d(c r1, AbstractWindow r2, AbstractWindow r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation r2) {
            a r3 = new a(this);
            c.qc(this.c).add(r3);
            this.c.post(r3);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation r1) {
        }
    }

    class e implements Animator.AnimatorListener {
        boolean a;
        final /* synthetic */ AbstractWindow b;
        final /* synthetic */ AbstractWindow c;
        final /* synthetic */ c d;

        class a implements Runnable {
            final /* synthetic */ e a;

            a(e r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (com.yy.base.a.b == false) goto L6;
                com.yy.base.a.b("ACWindowStack", "startPushAnimation front %s back %s end", new Object[]{this.a.b.toString(), this.a.c.toString()});
            L6:
                if (c.jc(this.a.d) == null) goto L11;
                if (c.jc(this.a.d).isSupportHardwareAni() == false) goto L11;
                y.b(c.jc(this.a.d), 0);
            L11:
                if (c.gc(this.a.d) != null) goto L13;
            L15:
                c.xc(this.a.d);
                c.qc(this.a.d).remove(this);
                return;
            L13:
                if (c.gc(this.a.d).isSupportHardwareAni() == false) goto L15;
                y.b(c.gc(this.a.d), 0);
                goto L15
            }
        }

        e(c r1, AbstractWindow r2, AbstractWindow r3) {
            this.d = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r4) {
            if (this.a == true) goto L9;
            this.a = true;
            if (com.yy.base.a.b == false) goto L7;
            com.yy.base.a.b("ACWindowStack", "startPushAnimation front %s back %s cancle", new Object[]{this.b.toString(), this.c.toString()});
        L7:
            c r5 = this.d;
            r5.post(c.hc(r5));
            return;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            if (this.a == true) goto L6;
            a r3 = new a(this);
            c.qc(this.d).add(r3);
            this.d.post(r3);
            return;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r1) {
        }
    }

    class f implements Animator.AnimatorListener {
        boolean a;
        final /* synthetic */ AbstractWindow b;
        final /* synthetic */ AbstractWindow c;
        final /* synthetic */ c d;

        class a implements Runnable {
            final /* synthetic */ f a;

            a(f r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (com.yy.base.a.b == false) goto L6;
                f r2 = this.a;
                com.yy.base.a.b("ACWindowStack", "startPushAnimation front %s back %s end", new Object[]{r2.b, r2.c});
            L6:
                if (c.jc(this.a.d) == null) goto L11;
                if (c.jc(this.a.d).isSupportHardwareAni() == false) goto L11;
                y.b(c.jc(this.a.d), 0);
            L11:
                if (c.gc(this.a.d) != null) goto L13;
            L15:
                c.xc(this.a.d);
                c.qc(this.a.d).remove(this);
                return;
            L13:
                if (c.gc(this.a.d).isSupportHardwareAni() == false) goto L15;
                y.b(c.gc(this.a.d), 0);
                goto L15
            }
        }

        f(c r1, AbstractWindow r2, AbstractWindow r3) {
            this.d = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r4) {
            if (this.a == true) goto L9;
            this.a = true;
            if (com.yy.base.a.b == false) goto L7;
            com.yy.base.a.b("ACWindowStack", "startPushAnimation front %s back %s cancel", new Object[]{this.b.toString(), this.c});
        L7:
            c r5 = this.d;
            r5.post(c.hc(r5));
            return;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            if (this.a == true) goto L6;
            a r3 = new a(this);
            c.qc(this.d).add(r3);
            this.d.post(r3);
            return;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r1) {
        }
    }

    class g implements Animation.AnimationListener {
        final /* synthetic */ AbstractWindow a;
        final /* synthetic */ AbstractWindow b;
        final /* synthetic */ c c;

        class a implements Runnable {
            final /* synthetic */ g a;

            a(g r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (com.yy.base.a.b == false) goto L5;
                com.yy.base.a.b("ACWindowStack", "startPopAnimation front %s back %s end", new Object[]{this.a.a.toString(), this.a.b.toString()});
            L5:
                c.wc(this.a.c);
                c.qc(this.a.c).remove(this);
            }
        }

        g(c r1, AbstractWindow r2, AbstractWindow r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation r2) {
            a r3 = new a(this);
            c.qc(this.c).add(r3);
            this.c.post(r3);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation r1) {
        }
    }

    class h implements Animator.AnimatorListener {
        boolean a;
        final /* synthetic */ AbstractWindow b;
        final /* synthetic */ AbstractWindow c;
        final /* synthetic */ c d;

        class a implements Runnable {
            final /* synthetic */ h a;

            a(h r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (com.yy.base.a.b == false) goto L6;
                com.yy.base.a.b("ACWindowStack", "startPopAnimation front %s back %s end", new Object[]{this.a.b.toString(), this.a.c.toString()});
            L6:
                if (c.jc(this.a.d) == null) goto L11;
                if (c.jc(this.a.d).isSupportHardwareAni() == false) goto L11;
                y.b(c.jc(this.a.d), 0);
            L11:
                if (c.gc(this.a.d) != null) goto L13;
            L15:
                c.wc(this.a.d);
                c.qc(this.a.d).remove(this);
                return;
            L13:
                if (c.gc(this.a.d).isSupportHardwareAni() == false) goto L15;
                y.b(c.gc(this.a.d), 0);
                goto L15
            }
        }

        h(c r1, AbstractWindow r2, AbstractWindow r3) {
            this.d = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r4) {
            if (this.a == true) goto L9;
            this.a = true;
            if (com.yy.base.a.b == false) goto L7;
            com.yy.base.a.b("ACWindowStack", "startPopAnimation front %s back %s cancel", new Object[]{this.b.toString(), this.c.toString()});
        L7:
            c r5 = this.d;
            r5.post(c.hc(r5));
            return;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            if (this.a == true) goto L6;
            a r3 = new a(this);
            c.qc(this.d).add(r3);
            this.d.post(r3);
            return;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r1) {
        }
    }

    class i implements Animator.AnimatorListener {
        boolean a;
        final /* synthetic */ AbstractWindow b;
        final /* synthetic */ AbstractWindow c;
        final /* synthetic */ c d;

        class a implements Runnable {
            final /* synthetic */ i a;

            a(i r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (com.yy.base.a.b == false) goto L6;
                com.yy.base.a.b("ACWindowStack", "startPopAnimation front %s back %s end", new Object[]{this.a.b.toString(), this.a.c.toString()});
            L6:
                if (c.jc(this.a.d) == null) goto L11;
                if (c.jc(this.a.d).isSupportHardwareAni() == false) goto L11;
                y.b(c.jc(this.a.d), 0);
            L11:
                if (c.gc(this.a.d) != null) goto L13;
            L15:
                c.wc(this.a.d);
                c.qc(this.a.d).remove(this);
                return;
            L13:
                if (c.gc(this.a.d).isSupportHardwareAni() == false) goto L15;
                y.b(c.gc(this.a.d), 0);
                goto L15
            }
        }

        i(c r1, AbstractWindow r2, AbstractWindow r3) {
            this.d = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r4) {
            if (this.a == false) goto L5;
            return;
        L5:
            if (com.yy.base.a.b == false) goto L7;
            com.yy.base.a.b("ACWindowStack", "startPopAnimation front %s back %s cancel", new Object[]{this.b.toString(), this.c.toString()});
        L7:
            this.a = true;
            c r5 = this.d;
            r5.post(c.hc(r5));
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            if (this.a == true) goto L6;
            a r3 = new a(this);
            c.qc(this.d).add(r3);
            this.d.post(r3);
            return;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r1) {
        }
    }

    static {
        p = false;
    }

    public c(Context r3, AbstractWindow r4) {
        super(r3);
        this.d = new Stack();
        this.i = new ArrayList();
        this.j = new AnimatorSet();
        this.k = -1;
        this.l = false;
        this.m = new a(this);
        this.n = false;
        this.o = true;
        this.a = r4;
        this.b = r4;
        addView(r4);
        Nc();
        this.d.push(this.b);
        this.o = true;
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.m, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.d, this);
        b r5 = new b(this);
        this.h = r5;
        setOnHierarchyChangeListener(r5);
    }

    static /* bridge */ /* synthetic */ void Ac(c r0, AbstractWindow r1) {
        r0.gd(r1);
    }

    private void Bc() {
        AbstractWindow r0 = this.b;
        if (r0 == null) goto L7;
        r0.setAnimation(null);
        this.b.animate().cancel();
        gd(this.b);
        if (com.yy.base.a.b == false) goto L7;
        com.yy.base.a.b("ACWindowStack", "reset front %s", new Object[]{this.b.toString()});
    L7:
        AbstractWindow r1 = this.c;
        if (r1 == null) goto L12;
        r1.setAnimation(null);
        this.c.animate().cancel();
        gd(this.c);
        if (com.yy.base.a.b == false) goto L12;
        com.yy.base.a.b("ACWindowStack", "reset back %s", new Object[]{this.c.toString()});
    L12:
        removeCallbacks(this.m);
    }

    private void Cc() {
        Bc();
        AbstractWindow r0 = this.b;
        AbstractWindow r1 = this.c;
        if (r0 == null) goto L11;
        if (r1 == null) goto L11;
        r1.onWindowStateChange((byte) 1);
        r0.onWindowStateChange((byte) 4);
        dd(r0);     // Catch: NullPointerException -> L8
        Nc();
        r0.onWindowStateChange((byte) 13);
    L8:
        e = move-exception;
        com.yy.base.a.c("ACWindowStack", "startPopAnimation", new Object[]{e});
        throw e;
    L11:
        this.g = false;
        this.b = null;
        this.c = null;
        AnimatorSet r2 = this.j;
        if (r2 == null) goto L17;
        r2.removeAllListeners();
        return;
    }

    private void Ec() {
        Bc();
        AbstractWindow r0 = this.b;
        AbstractWindow r1 = this.c;
        if (r0 == null) goto L11;
        if (r1 == null) goto L11;
        if (r0.isTransparent() == true) goto L8;
        r1.setVisibility(4);
    L8:
        r1.onWindowStateChange((byte) 4);
        r0.onWindowStateChange((byte) 1);
        if (r0.isSingleTop() == false) goto L11;
        r1.setVisibility(8);
    L11:
        this.f = false;
        this.b = null;
        this.c = null;
        AnimatorSet r2 = this.j;
        if (r2 == null) goto L15;
        r2.removeAllListeners();
        return;
    }

    private void Fc() {
        if (this.i.size() <= 0) goto L10;
        Iterator<Runnable> r0 = this.i.iterator();
    L6:
        if (r0.hasNext() == false) goto L8;
        removeCallbacks(r0.next());
        goto L6
    L8:
        this.i.clear();
    L10:
        if (this.f == true) goto L15;
        if (this.g == true) goto L15;
        Bc();
    L15:
        if (this.f == false) goto L18;
        Ec();
    L18:
        if (this.g == false) goto L22;
        Cc();
        return;
    }

    private void Nc() {
    }

    private void dd(View r3) {
        com.yy.base.g.d(true);
        removeView(r3);     // Catch: Throwable -> L5
    L9:
        com.yy.base.g.d(false);
        return;
    L5:
        th = move-exception;
        if (p == false) goto L12;
        com.yy.base.a.d("ACWindowStack", th);
        goto L9
    L12:
        throw new RuntimeException("应该是在Window Dettach的过程中，进行了视图remove，导致崩溃，查看Log: MonitorRemoveView, 看哪儿进行了remove操作，进行修复；\n", th);
    }

    static /* bridge */ /* synthetic */ AbstractWindow gc(c r0) {
        return r0.c;
    }

    private void gd(AbstractWindow r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        r2.setTranslationX(0.0f);
        r2.setScaleX(1.0f);
        r2.setScaleY(1.0f);
        r2.setAlpha(1.0f);
    }

    static /* bridge */ /* synthetic */ Runnable hc(c r0) {
        return r0.m;
    }

    private void hd() {
        Animation r1 = this.b.getPopAnimation();
        boolean r2 = com.yy.base.a.b;
        AbstractWindow r3 = null;
        if (r2 == false) goto L5;
        AbstractWindow r4 = this.b;
    L6:
        if (r2 == false) goto L9;
        r3 = this.c;
    L9:
        if (r1 == null) goto L11;
        r1.setAnimationListener(new g(this, r4, r3));
        this.g = true;
        this.b.startAnimation(r1);
        return;
    L11:
        int r5 = this.b.getPushAnimationType();
        this.g = true;
        if (r5 != 3) goto L25;
        AnimatorSet r6 = this.j;
        if (r6 == null) goto L16;
        r6.cancel();
    L16:
        this.j = new AnimatorSet();
        ObjectAnimator r7 = ObjectAnimator.ofFloat(this.b, "alpha", new float[]{1.0f, 0.0f});
        ObjectAnimator r8 = ObjectAnimator.ofFloat(this.c, "alpha", new float[]{0.0f, 1.0f});
        if (com.yy.base.a.b == false) goto L19;
        com.yy.base.a.b("ACWindowStack", "setX -0.3f%s", new Object[]{this.c.toString()});
    L19:
        this.j.setDuration(300);
        this.j.setInterpolator(new DecelerateInterpolator());
        this.j.removeAllListeners();
        this.j.addListener(new h(this, r4, r3));
        this.j.playTogether(new Animator[]{r7, r8});
        if (this.b.isSupportHardwareAni() == false) goto L23;
        y.b(this.b, 2);
        y.a(this.b);
    L23:
        if (this.c.isSupportHardwareAni() == true) goto L36;
    L37:
        this.j.start();
        return;
    L36:
        y.b(this.c, 2);
        y.a(this.c);
        goto L37
    L25:
        AnimatorSet r9 = this.j;
        if (r9 == null) goto L28;
        r9.cancel();
    L28:
        this.j = new AnimatorSet();
        this.b.setTranslationX(0.0f);
        ObjectAnimator r10 = ObjectAnimator.ofFloat(this.b, "translationX", new float[]{0.0f, getWidth()});
        ObjectAnimator r11 = ObjectAnimator.ofFloat(this.c, "translationX", new float[]{(-getWidth()) * 0.3f, 0.0f});
        if (com.yy.base.a.b == false) goto L31;
        com.yy.base.a.b("ACWindowStack", "setX -0.3f%s", new Object[]{this.c.toString()});
    L31:
        this.j.setDuration(300);
        this.j.setInterpolator(new DecelerateInterpolator());
        this.j.removeAllListeners();
        this.j.addListener(new i(this, r4, r3));
        this.j.playTogether(new Animator[]{r10, r11});
        if (this.b.isSupportHardwareAni() == false) goto L35;
        y.b(this.b, 2);
        y.a(this.b);
    L35:
        if (this.c.isSupportHardwareAni() == false) goto L37;
    L5:
        r4 = null;
        goto L6
    }

    private void id() {
        Animation r0 = this.b.getPushAnimation();
        boolean r1 = com.yy.base.a.b;
        ObjectAnimator r2 = null;
        if (r1 == false) goto L5;
        AbstractWindow r3 = this.b;
    L6:
        if (r1 == false) goto L8;
        AbstractWindow r4 = this.c;
    L10:
        if (r0 == null) goto L12;
        r0.setAnimationListener(new d(this, r3, r4));
        this.f = true;
        this.b.startAnimation(r0);
        return;
    L12:
        int r5 = this.b.getPushAnimationType();
        this.f = true;
        if (r5 != 3) goto L35;
        AnimatorSet r6 = this.j;
        if (r6 == null) goto L17;
        r6.cancel();
    L17:
        this.b.setTranslationX(0.0f);
        this.b.setAlpha(0.0f);
        this.b.setScaleY(1.2f);
        ObjectAnimator r7 = ObjectAnimator.ofFloat(this.b, "alpha", new float[]{0.0f, 1.0f});
        ObjectAnimator r9 = ObjectAnimator.ofFloat(this.b, "scaleY", new float[]{1.2f, 1.0f});
        this.b.setScaleX(1.2f);
        ObjectAnimator r8 = ObjectAnimator.ofFloat(this.b, "scaleX", new float[]{1.2f, 1.0f});
        AbstractWindow r11 = this.c;
        if (r11 == null) goto L20;
        r2 = ObjectAnimator.ofFloat(r11, "alpha", new float[]{1.0f, 0.0f});
        ObjectAnimator r10 = ObjectAnimator.ofFloat(this.c, "scaleY", new float[]{1.0f, 1.2f});
        ObjectAnimator r12 = ObjectAnimator.ofFloat(this.c, "scaleX", new float[]{1.0f, 1.2f});
    L21:
        AnimatorSet r13 = new AnimatorSet();
        this.j = r13;
        r13.setDuration(this.b.getPushAniLength());
        this.j.setInterpolator(new DecelerateInterpolator());
        this.j.removeAllListeners();
        this.j.addListener(new e(this, r3, r4));
        if (r2 == null) goto L26;
        if (r12 == null) goto L26;
        if (r10 == null) goto L26;
        this.j.playTogether(new Animator[]{r7, r2, r9, r10, r8, r12});
    L28:
        if (this.b.isSupportHardwareAni() == false) goto L30;
        y.b(this.b, 2);
        y.a(this.b);
    L30:
        AbstractWindow r14 = this.c;
        if (r14 != null) goto L33;
    L46:
        this.j.start();
        return;
    L33:
        if (r14.isSupportHardwareAni() == false) goto L46;
    L45:
        y.b(this.c, 2);
        y.a(this.c);
    L26:
        this.j.playTogether(new Animator[]{r7, r9, r8});
        goto L28
    L20:
        r10 = null;
        r12 = null;
        goto L21
    L35:
        AnimatorSet r15 = this.j;
        if (r15 == null) goto L38;
        r15.cancel();
    L38:
        this.j = new AnimatorSet();
        this.b.setTranslationX(getWidth());
        ObjectAnimator r16 = ObjectAnimator.ofFloat(this.b, "translationX", new float[]{getWidth(), 0.0f});
        ObjectAnimator r17 = ObjectAnimator.ofFloat(this.c, "translationX", new float[]{0.0f, getWidth() * (-0.3f)});
        this.j.setDuration(this.b.getPushAniLength());
        this.j.setInterpolator(new DecelerateInterpolator());
        this.j.removeAllListeners();
        this.j.addListener(new f(this, r3, r4));
        this.j.playTogether(new Animator[]{r16, r17});
        if (this.b.isSupportHardwareAni() == false) goto L41;
        y.b(this.b, 2);
        y.a(this.b);
    L41:
        AbstractWindow r18 = this.c;
        if (r18 == null) goto L46;
        if (r18.isSupportHardwareAni() == false) goto L46;
    L8:
        r4 = null;
        goto L10
    L5:
        r3 = null;
        goto L6
    }

    static /* bridge */ /* synthetic */ AbstractWindow jc(c r0) {
        return r0.b;
    }

    static /* bridge */ /* synthetic */ boolean lc(c r0) {
        return r0.l;
    }

    static /* bridge */ /* synthetic */ boolean mc(c r0) {
        return r0.g;
    }

    static /* bridge */ /* synthetic */ boolean pc(c r0) {
        return r0.f;
    }

    static /* bridge */ /* synthetic */ ArrayList qc(c r0) {
        return r0.i;
    }

    public static void setRemoveViewCrashCatch(boolean r0) {
        p = r0;
    }

    static /* bridge */ /* synthetic */ void uc(c r0) {
        r0.Bc();
    }

    static /* bridge */ /* synthetic */ void wc(c r0) {
        r0.Cc();
    }

    static /* bridge */ /* synthetic */ void xc(c r0) {
        r0.Ec();
    }

    public AbstractWindow Ic(int r2) {
        return this.d.elementAt(r2);
    }

    void Jc(AbstractWindow r8, AbstractWindow r9) {
        if (r8.getParent() == null) goto L6;
        return;
    L6:
        if (com.hgrouter.utils.b.c() == true) goto L8;
        com.yy.base.a.c("ACWindowStack", "insertWindowAfter:%s not in MainThread, ViewsStack size:%d!", new Object[]{r8.getName(), Integer.valueOf(this.d.size())});
    L9:
        int r0 = this.d.indexOf(r9);
        if (r0 >= 0) goto L13;
        com.yy.base.a.c("ACWindowStack", "insertWindowAfter error :%s not find!", new Object[]{r9.getName()});
        return;
    L13:
        int r6 = indexOfChild(r9);
        if (r6 >= 0) goto L17;
        com.yy.base.a.c("ACWindowStack", "insertWindowAfter error :%s not find!", new Object[]{r9.getName()});
        return;
    L17:
        this.d.add(r0, r8);
        addView(r8, r6);
        if (r8.getVisibility() == 4) goto L20;
        r8.setVisibility(4);
    L20:
        r8.onWindowStateChange((byte) 12);
        com.yy.base.a.l("ACWindowStack", "insertWindowAfter:%s, ViewsStack size:%d!", new Object[]{r8.getName(), Integer.valueOf(this.d.size())});
        return;
    L8:
        com.yy.base.a.l("ACWindowStack", "insertWindowAfter:%s in MainThread, ViewsStack size:%d!", new Object[]{r8.getName(), Integer.valueOf(this.d.size())});
        goto L9
    }

    public boolean Kc(AbstractWindow r2) {
        return this.d.contains(r2);
    }

    public boolean Mc(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return false;
    L5:
        Iterator<AbstractWindow> r0 = this.d.iterator();
    L7:
        if (r0.hasNext() == false) goto L12;
        if (TextUtils.equals(r4, r0.next().getName()) == false) goto L7;
        return true;
    L12:
        return false;
    }

    void Oc(boolean r8) {
        com.yy.base.a.b("ACWindowStack", "===PopToRootWindow", new Object[0]);
        int r1 = this.d.size();
        if (r1 != 1) goto L5;
        return;
    L5:
        int r2 = r1 - 2;
    L6:
        if (r2 <= 0) goto L14;
        AbstractWindow r4 = this.d.remove(r2);
        if (r4 == null) goto L13;
        if (com.hgrouter.utils.b.c() == true) goto L12;
        com.yy.base.a.c("ACWindowStack", "popToRootWindow:%s not in MainThread!", new Object[]{r4.getName()});
        goto L13
    L12:
        com.yy.base.a.l("ACWindowStack", "popToRootWindow:%s in MainThread!", new Object[]{r4.getName()});
    L13:
        dd(r4);
        Nc();
        r4.onWindowStateChange((byte) 13);
        r2 = r2 - 1;
        goto L6
    L14:
        Tc(r8);
    }

    boolean Sc(AbstractWindow r10, boolean r11) {
        ArrayList r0 = new ArrayList(3);
        if (this.d.contains(r10) == false) goto L31;
        int r1 = this.d.size() - 1;
        AbstractWindow r4 = null;
    L5:
        if (r1 <= 0) goto L17;
        AbstractWindow r5 = this.d.get(r1);
        if (r5 == r10) goto L17;
        if (r4 != null) goto L11;
        if (r11 == false) goto L11;
    L12:
        if (r11 == false) goto L15;
        if (r4 != null) goto L15;
        r4 = r5;
    L15:
        r1 = r1 - 1;
    L11:
        r0.add(r5);
    L17:
        if (r0.size() <= 0) goto L26;
        Iterator r2 = r0.iterator();
    L20:
        if (r2.hasNext() == false) goto L26;
        AbstractWindow r3 = (AbstractWindow) r2.next();
        this.d.remove(r3);
        if (com.hgrouter.utils.b.c() == true) goto L24;
        com.yy.base.a.c("ACWindowStack", "popToWindow:%s not in MainThread, stack Size:%d!", new Object[]{r3.getName(), Integer.valueOf(this.d.size())});
    L25:
        dd(r3);
        Nc();
        r3.onWindowStateChange((byte) 13);
        goto L20
    L24:
        com.yy.base.a.l("ACWindowStack", "popToWindow:%s in MainThread, stack size:%d!", new Object[]{r3.getName(), Integer.valueOf(this.d.size())});
    L26:
        if (r4 == null) goto L28;
        Tc(r11);
    L28:
        if (r10 == null) goto L30;
        com.yy.base.a.l("ACWindowStack", "popToWindow:%s, ViewsStack size:%d!", new Object[]{r10.getName(), Integer.valueOf(this.d.size())});
    L30:
        return true;
    L31:
        return false;
    }

    void Tc(boolean r7) {
        Fc();
        if (this.d.size() > 1) goto L5;
        return;
    L5:
        this.b = this.d.pop();
        this.c = this.d.peek();
        AbstractWindow r0 = this.b;
        if (r0 == this.a) goto L49;
        if (r0 != null) goto L10;
        return;
    L10:
        if (com.hgrouter.utils.b.c() == true) goto L12;
        com.yy.base.a.c("ACWindowStack", "popWindow:%s not in MainThread, ViewsStack.size:%d!", new Object[]{this.b.getName(), Integer.valueOf(this.d.size())});
    L14:
        if (com.yy.base.a.b == false) goto L16;
        com.yy.base.a.b("ACWindowStack", "PopWindow: " + this.b + " ani:" + r7, new Object[0]);
    L21:
        gd(this.b);
        gd(this.c);
        if (this.b.isTransparent() == true) goto L25;
        if (r7 == false) goto L25;
        this.b.setEnableBackground(true);
        this.b.invalidate();
    L25:
        AbstractWindow r1 = this.c;
        if (r1 != null) goto L28;
    L30:
        if (r7 == true) goto L32;
    L34:
        ViewGroup.LayoutParams r8 = this.b.getLayoutParams();
        if (r8 != null) goto L37;
    L41:
        this.b.onWindowStateChange((byte) 5);
        AbstractWindow r9 = this.c;
        if (r9 == null) goto L50;
        r9.onWindowStateChange((byte) 2);
    L50:
        dd(this.b);     // Catch: NullPointerException -> L47
        Nc();
        this.b.onWindowStateChange((byte) 13);
        com.yy.base.a.l("ACWindowStack", "popWindow:%s, ViewsStack.size:%d!", new Object[]{this.b.getName(), Integer.valueOf(this.d.size())});
        AbstractWindow r10 = this.c;
        this.b = null;
        this.c = null;
        com.yy.base.f.h(300, new RunnableC0855c(this, r10));
        return;
    L47:
        e = move-exception;
        throw e;
    L37:
        if ((r8 instanceof WindowManager.LayoutParams) == false) goto L41;
        ((WindowManager.LayoutParams) r8).windowAnimations = 0;
        if (this.b.getParent() == null) goto L41;
        t.G(getContext(), this.b, r8);
        goto L41
    L32:
        if (this.c == null) goto L34;
        this.b.onWindowStateChange((byte) 3);
        this.c.onWindowStateChange((byte) 0);
        hd();
        return;
    L28:
        if (r1.getVisibility() == 0) goto L30;
        this.c.setVisibility(0);
        goto L30
    L16:
        Object[] r2 = new Object[2];
        r2[0] = this.b.getName();
        AbstractWindow r5 = this.c;
        if (r5 != null) goto L19;
        String r6 = "";
    L20:
        r2[1] = r6;
        com.yy.base.a.l("ACWindowStack", "PopWindow: front %s back %s", r2);
        goto L21
    L19:
        r6 = r5.getName();
        goto L20
    L12:
        com.yy.base.a.l("ACWindowStack", "popWindow:%s in MainThread, ViewsStack.size:%d!", new Object[]{this.b.getName(), Integer.valueOf(this.d.size())});
        goto L14
    }

    void Uc(AbstractWindow r6, boolean r7) {
        if (r6.getClass().equals(this.d.peek().getClass()) == false) goto L5;
        return;
    L5:
        Iterator<AbstractWindow> r0 = this.d.iterator();
    L7:
        if (r0.hasNext() == false) goto L15;
        AbstractWindow r1 = r0.next();
        if (r1.getClass().equals(r6.getClass()) == false) goto L7;
        if (com.hgrouter.utils.b.c() == true) goto L13;
        com.yy.base.a.c("ACWindowStack", "pushSingleTopWindow:%s not in MainThread!", new Object[]{r1.getName()});
    L14:
        this.d.remove(r1);
        dd(r1);
        Nc();
        goto L15
    L13:
        com.yy.base.a.l("ACWindowStack", "pushSingleTopWindow:%s in MainThread!", new Object[]{r1.getName()});
    L15:
        Vc(r6, r7);
    }

    void Vc(AbstractWindow r2, boolean r3) {
        Yc(r2, r3, true, true);
    }

    void Yc(AbstractWindow r7, boolean r8, boolean r9, boolean r10) {
        ad(r7, r8, r9, true, r10);
    }

    void ad(AbstractWindow r8, boolean r9, boolean r10, boolean r11, boolean r12) {
        bd(r8, r9, r10, r11, r12, false);
    }

    void bd(AbstractWindow r7, boolean r8, boolean r9, boolean r10, boolean r11, boolean r12) {
        if (r7 != null) goto L4;
        return;
    L4:
        if (r7.getParent() == null) goto L7;
        return;
    L7:
        if (com.hgrouter.utils.b.c() == true) goto L9;
        com.yy.base.a.c("ACWindowStack", "pushWindow:%s not in MainThread, ViewsStack size:%d!", new Object[]{r7.getName(), Integer.valueOf(this.d.size())});
    L10:
        Fc();
        this.b = r7;
        if (this.d.size() <= 0) goto L13;
        AbstractWindow r0 = this.d.peek();
    L14:
        this.c = r0;
        if (r7.isTransparent() == true) goto L19;
        if (r8 == false) goto L19;
        r7.setEnableBackground(true);
    L19:
        if (r7.getVisibility() == 0) goto L21;
        r7.setVisibility(0);
    L21:
        addView(r7);
        Nc();
        gd(r7);
        gd(this.c);
        if (r8 == true) goto L24;
    L35:
        AnimatorSet r13 = this.j;
        if (r13 != null) goto L38;
    L40:
        this.d.push(r7);
        if (r10 == true) goto L43;
    L45:
        if (r9 == false) goto L47;
        r7.onWindowStateChange((byte) 2);
    L47:
        if (r11 == false) goto L51;
        AbstractWindow r14 = this.c;
        if (r14 == null) goto L51;
        r14.onWindowStateChange((byte) 5);
    L51:
        if (r12 == false) goto L53;
    L66:
        if (r10 == true) goto L68;
    L70:
        this.b = null;
        this.c = null;
    L71:
        com.yy.base.a.l("ACWindowStack", "pushWindow:%s, ViewsStack size:%d!", new Object[]{r7.getName(), Integer.valueOf(this.d.size())});
        return;
    L68:
        if (this.o == true) goto L70;
        r7.onWindowStateChange((byte) 12);
        goto L70
    L53:
        if (r7.isTransparent() == true) goto L60;
        AbstractWindow r15 = this.c;
        if (r15 == null) goto L60;
        if (r15.mWindowInfo.d() == false) goto L60;
        this.c.setVisibility(4);
    L60:
        if (r7.isSingleTop() == false) goto L66;
        AbstractWindow r16 = this.c;
        if (r16 == null) goto L66;
        if (r16.mWindowInfo.d() == false) goto L66;
        this.c.setVisibility(8);
        goto L66
    L43:
        if (this.o == false) goto L45;
        r7.onWindowStateChange((byte) 12);
        goto L45
    L38:
        if (r13.isRunning() == false) goto L40;
        this.j.cancel();
        goto L40
    L24:
        if (this.c == null) goto L35;
        if (r9 == false) goto L27;
        r7.onWindowStateChange((byte) 0);
    L27:
        if (r11 == false) goto L31;
        AbstractWindow r17 = this.c;
        if (r17 == null) goto L31;
        r17.onWindowStateChange((byte) 3);
    L31:
        this.d.push(r7);
        if (r10 == false) goto L34;
        r7.onWindowStateChange((byte) 12);
    L34:
        id();
        goto L71
    L13:
        r0 = null;
        goto L14
    L9:
        com.yy.base.a.l("ACWindowStack", "pushWindow:%s in MainThread, ViewsStack size:%d!", new Object[]{r7.getName(), Integer.valueOf(this.d.size())});
        goto L10
    }

    public boolean cd(AbstractWindow r2) {
        return this.d.remove(r2);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas r2) {
        this.l = true;
        com.yy.base.g.e(true);
        super.dispatchDraw(r2);
        com.yy.base.g.e(false);
        this.n = true;
        this.l = false;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.View
    public void draw(Canvas r1) {
        super.draw(r1);
        this.n = true;
    }

    void ed(AbstractWindow r4) {
        dd(this.a);
        this.a = r4;
        r4.onWindowStateChange((byte) 2);
        this.d.set(0, this.a);
        addView(r4, 0);
        Nc();
        this.b = null;
        this.c = null;
    }

    AbstractWindow getRootWindow() {
        return this.a;
    }

    public AbstractWindow getStackTopWindow() {
        return this.d.peek();
    }

    public int getWindowCount() {
        return this.d.size();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r3) {
        int r4 = r3.a;
        if (r4 != com.yy.framework.core.e.m) goto L6;
    L4:
        this.n = false;
        return;
    L6:
        if (r4 == com.yy.framework.core.e.d) goto L4;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r3, int r4, int r5, int r6, int r7) {
        if (this.n == true) goto L5;
    L7:
        super.onLayout(r3, r4, r5, r6, r7);
        return;
    L5:
        if (getVisibility() != 4) goto L7;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r3, int r4) {
        if (this.n == true) goto L5;
    L8:
        super.onMeasure(r3, r4);
        return;
    L5:
        if (getVisibility() != 4) goto L8;
        setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
    }
}
