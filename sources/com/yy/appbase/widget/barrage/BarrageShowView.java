package com.yy.appbase.widget.barrage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x1;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Random;

/* JADX INFO: loaded from: classes5.dex */
public class BarrageShowView extends YYFrameLayout {
    protected List<com.yy.appbase.widget.barrage.b> a;
    protected List<com.yy.appbase.widget.barrage.b> b;
    protected List<com.yy.appbase.widget.barrage.b> c;
    protected float d;
    protected int f;
    protected int g;
    private Queue<com.yy.appbase.widget.barrage.b> h;
    private int i;
    private List<c> j;
    private b k;
    private boolean l;
    private Random m;

    public class a extends TranslateAnimation {
        private com.yy.appbase.widget.barrage.b a;
        final /* synthetic */ BarrageShowView b;

        /* JADX INFO: renamed from: com.yy.appbase.widget.barrage.BarrageShowView$a$a, reason: collision with other inner class name */
        class AnimationAnimationListenerC0793a implements Animation.AnimationListener {
            final /* synthetic */ BarrageShowView a;
            final /* synthetic */ a b;

            /* JADX INFO: renamed from: com.yy.appbase.widget.barrage.BarrageShowView$a$a$a, reason: collision with other inner class name */
            class RunnableC0794a implements Runnable {
                final /* synthetic */ AnimationAnimationListenerC0793a a;

                RunnableC0794a(AnimationAnimationListenerC0793a r1) {
                    this.a = r1;
                }

                @Override // java.lang.Runnable
                public void run() {
                    a r0 = this.a.b;
                    BarrageShowView.gc(r0.b, a.b(r0));
                }
            }

            AnimationAnimationListenerC0793a(a r1, BarrageShowView r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation r1) {
                u.W(new RunnableC0794a(this));
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation r1) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation r1) {
            }
        }

        a(BarrageShowView r2, com.yy.appbase.widget.barrage.b r3, float r4, float r5) {
            this.b = r2;
            super(r4, r5, 0.0f, 0.0f);
            this.a = r3;
            setAnimationListener(new AnimationAnimationListenerC0793a(this, r2));
        }

        static /* synthetic */ com.yy.appbase.widget.barrage.b b(a r0) {
            return r0.a;
        }
    }

    public class b extends Handler {
        final /* synthetic */ BarrageShowView a;

        b(BarrageShowView r1) {
            this.a = r1;
            super(Looper.getMainLooper());
        }

        @Override // android.os.Handler
        public void handleMessage(Message r4) {
            Object r5 = r4.obj;
            if ((r5 instanceof com.yy.appbase.widget.barrage.b) == true) goto L5;
            return;
        L5:
            com.yy.appbase.widget.barrage.b r6 = (com.yy.appbase.widget.barrage.b) r5;
            FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-2, -2);
            if (e0.f() == false) goto L8;
            r0.gravity = 53;
            r0.rightMargin = -r6.d;
        L9:
            r0.topMargin = r6.g.b;
            r6.a.setVisibility(0);
            this.a.addView(r6.a, r0);
            Animation r1 = BarrageShowView.hc(this.a, r6);
            r6.h = r1;
            r6.a.startAnimation(r1);
            this.a.b.remove(r6);
            this.a.a.add(r6);
            return;
        L8:
            r0.gravity = 51;
            r0.leftMargin = -r6.d;
            goto L9
        }
    }

    public class c {
        public long a;
        public int b;
        final /* synthetic */ BarrageShowView c;

        public c(BarrageShowView r1) {
            this.c = r1;
        }
    }

    public BarrageShowView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
        Ac();
    }

    public BarrageShowView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = 0.3f;
        this.f = w0.d(10.0f);
        this.g = w0.d(25.0f);
        this.h = new LinkedList();
        this.i = 2;
        this.j = new ArrayList();
        this.k = new b(this);
        this.l = false;
        Ac();
    }

    private com.yy.appbase.widget.barrage.b Bc(com.yy.appbase.widget.barrage.a r2) {
        com.yy.appbase.widget.barrage.b r0 = this.h.poll();
        if (r0 != null) goto L5;
        r0 = pc();
    L5:
        lc(r0, r2);
        return r0;
    }

    private int Cc() {
        if (this.m != null) goto L6;
        this.m = new Random();
    L6:
        return this.m.nextInt(this.i);
    }

    private void Ec(com.yy.appbase.widget.barrage.b r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        Animation r0 = r3.h;
        if (r0 == null) goto L7;
        r0.cancel();
        r3.h = null;
    L7:
        r3.a.setVisibility(4);
        removeView(r3.a);
        this.a.remove(r3);
        this.h.offer(r3);
    }

    static /* synthetic */ void gc(BarrageShowView r0, com.yy.appbase.widget.barrage.b r1) {
        r0.Ec(r1);
    }

    static /* synthetic */ Animation hc(BarrageShowView r0, com.yy.appbase.widget.barrage.b r1) {
        return r0.mc(r1);
    }

    private Animation mc(com.yy.appbase.widget.barrage.b r5) {
        int r0 = getWidth() + r5.d;
        if (e0.f() == false) goto L5;
        a r1 = new a(this, r5, 0.0f, -r0);
    L6:
        r1.setDuration((int) (r0 / this.d));
        r1.setInterpolator(new LinearInterpolator());
        r1.setFillAfter(false);
        return r1;
    L5:
        r1 = new a(this, r5, 0.0f, r0);
        goto L6
    }

    private void qc(com.yy.appbase.widget.barrage.b r10) {
        if (r10 != null) goto L4;
        return;
    L4:
        c r0 = r10.g;
        long r1 = System.currentTimeMillis();
        long r3 = 0;
        if (r1 >= r0.a) goto L7;
        r3 = r10.g.a - r1;
    L7:
        long r5 = ((long) (r10.d / this.d)) + 150;
        r0.a = (r1 + r3) + r5;
        r10.f = r5;
        Message r2 = Message.obtain();
        r2.obj = r10;
        this.k.sendMessageDelayed(r2, r3);
    }

    protected void Ac() {
    }

    public void Fc() {
        Iterator<com.yy.appbase.widget.barrage.b> r0 = this.c.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        com.yy.appbase.widget.barrage.b r1 = r0.next();
        if (r1.g == null) goto L4;
        r1.g = uc();
        qc(r1);
        this.b.add(r1);
        goto L4
    L9:
        this.c.clear();
        this.l = false;
    }

    public void clear() {
        this.k.removeCallbacksAndMessages(null);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void jc(com.yy.appbase.widget.barrage.a r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        com.yy.appbase.widget.barrage.b r4 = Bc(r3);
        FrameLayout.LayoutParams r0 = new FrameLayout.LayoutParams(-2, -2);
        r4.a.setLayoutParams(r0);
        int r1 = View.MeasureSpec.makeMeasureSpec(0, 0);
        r4.a.measure(r1, r1);
        r4.d = r4.a.getMeasuredWidth();
        r4.e = r4.a.getMeasuredHeight();
        if (this.l == false) goto L7;
        List<com.yy.appbase.widget.barrage.b> r2 = this.c;
    L8:
        r2.add(r4);
        return;
    L7:
        r4.g = uc();
        qc(r4);
        r2 = this.b;
        goto L8
    }

    protected void lc(com.yy.appbase.widget.barrage.b r3, com.yy.appbase.widget.barrage.a r4) {
        if (TextUtils.isEmpty(r4.e()) == true) goto L5;
        g.Q(r3.b, r4.e() + x1.s(75));
    L5:
        r3.c.setText(r4.g());
        Drawable r5 = r3.c.getBackground();
        if ((r5 instanceof GradientDrawable) == false) goto L9;
        ((GradientDrawable) r5).setColor(r4.f());
        return;
    }

    public void pause() {
        this.k.removeCallbacksAndMessages(null);
        this.c.clear();
        Iterator<com.yy.appbase.widget.barrage.b> r0 = this.b.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        com.yy.appbase.widget.barrage.b r1 = r0.next();
        c r2 = r1.g;
        if (r2 == null) goto L8;
        r2.a -= r1.f;
    L8:
        this.c.add(r1);
        goto L4
    L9:
        this.b.clear();
        this.l = true;
    }

    protected com.yy.appbase.widget.barrage.b pc() {
        YYRelativeLayout r0 = new YYRelativeLayout(getContext());
        YYTextView r1 = new YYTextView(getContext());
        GradientDrawable r2 = new GradientDrawable();
        r2.setShape(0);
        r2.setCornerRadius(w0.d(3.0f));
        r1.setBackground(r2);
        r1.setGravity(16);
        r1.setTextSize(12.0f);
        r1.setTextColor(-1);
        r1.getPaint().setFakeBoldText(true);
        int r4 = w0.d(17.0f);
        int r5 = w0.d(10.0f);
        if (e0.f() == false) goto L5;
        r1.setPadding(r4, 0, r5, 0);
    L6:
        RelativeLayout.LayoutParams r6 = new RelativeLayout.LayoutParams(-2, this.g);
        int r7 = w0.d(13.0f);
        if (e0.f() == false) goto L9;
        r6.setMargins(r7, 0, 0, 0);
    L10:
        r0.addView(r1, r6);
        CircleImageView r3 = new CircleImageView(getContext());
        r3.setBorderColor(-1);
        r3.setBorderWidth(w0.d(1.5f));
        int r8 = this.g;
        r0.addView(r3, r8, r8);
        com.yy.appbase.widget.barrage.b r9 = new com.yy.appbase.widget.barrage.b();
        r9.a = r0;
        r9.b = r3;
        r9.c = r1;
        return r9;
    L9:
        r6.setMargins(0, 0, r7, 0);
        goto L10
    L5:
        r1.setPadding(r5, 0, r4, 0);
        goto L6
    }

    protected c uc() {
        return this.j.get(Cc());
    }

    protected c wc(int r2) {
        if (r2 >= 0) goto L4;
        r2 = 0;
    L8:
        return this.j.get(r2);
    L4:
        int r0 = this.i;
        if (r2 < r0) goto L8;
        r2 = r0 - 1;
        goto L8
    }

    public void xc(int r6) {
        if (r6 <= 0) goto L4;
        this.i = r6;
    L4:
        long r0 = System.currentTimeMillis();
        this.j.clear();
        int r7 = 0;
    L5:
        int r2 = this.i;
        if (r7 >= r2) goto L8;
        c r3 = new c(this);
        r3.a = r0;
        r3.b = (this.g + this.f) * r7;
        this.j.add(r3);
        r7 = r7 + 1;
        goto L5
    L8:
        setMinimumHeight((this.g * r2) + (this.f * (r2 - 1)));
    }
}
