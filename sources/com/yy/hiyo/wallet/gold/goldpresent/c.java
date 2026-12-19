package com.yy.hiyo.wallet.gold.goldpresent;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.base.ani.h;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.hiyo.game.base.CocoViewBean;
import com.yy.hiyo.game.base.GameGoldChangeBean;
import java.util.Random;

/* JADX INFO: loaded from: classes9.dex */
public class c implements com.yy.hiyo.wallet.gold.goldpresent.b {
    private GoldPresentDialog a;
    private com.yy.hiyo.wallet.gold.goldpresent.a b;
    private Random c;
    private com.yy.hiyo.wallet.base.gold.a d;

    class a implements com.yy.hiyo.wallet.gold.goldpresent.a.d {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.gold.goldpresent.a.d
        public void a() {
            c.b(this.a).dismiss();
        }

        @Override // com.yy.hiyo.wallet.gold.goldpresent.a.d
        public void b(long r1, long r3, long r5) {
            c.a(this.a, r1);
        }
    }

    class b implements com.yy.hiyo.wallet.gold.goldpresent.a.c {
        final /* synthetic */ c a;

        b(c r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.wallet.gold.goldpresent.a.c
        public void a() {
            c.b(this.a).dismiss();
        }

        @Override // com.yy.hiyo.wallet.gold.goldpresent.a.c
        public void b(long r1, long r3) {
            c.a(this.a, r1);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.gold.goldpresent.c$c, reason: collision with other inner class name */
    class RunnableC2485c implements Runnable {
        final /* synthetic */ CocoViewBean a;
        final /* synthetic */ c b;

        RunnableC2485c(c r1, CocoViewBean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.l(this.a);
            c.b(this.b).dismiss();
        }
    }

    class d implements Runnable {
        final /* synthetic */ c a;

        class a implements com.yy.hiyo.wallet.gold.goldpresent.a.d {
            final /* synthetic */ d a;

            a(d r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.wallet.gold.goldpresent.a.d
            public void a() {
                com.yy.base.featurelog.d.b("GameGoldPresentationPresenter", "queryJoinCoin failed", new Object[0]);
            }

            @Override // com.yy.hiyo.wallet.gold.goldpresent.a.d
            public void b(long r7, long r9, long r11) {
                if (r11 != 0) goto L5;
                return;
            L5:
                if (r9 > 0) goto L7;
                return;
            L7:
                if (c.c(this.a.a).d() == false) goto L12;
                this.a.a.k(r9, 2, r11);
                return;
            }
        }

        d(c r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            String r0 = c.c(this.a).getGameId();
            if (r.e(r0) == true) goto L6;
            c.d(this.a).b(new a(this), 0, r0);
            return;
        }
    }

    class e implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ PathMeasure a;
        final /* synthetic */ float[] b;
        final /* synthetic */ ImageView c;
        final /* synthetic */ c d;

        e(c r1, PathMeasure r2, float[] r3, ImageView r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator r4) {
            float r5 = ((Float) r4.getAnimatedValue()).floatValue();
            this.a.getPosTan(r5, this.b, null);
            this.c.setTranslationX(this.b[0]);
            this.c.setTranslationY(this.b[1]);
        }
    }

    class f implements Animator.AnimatorListener {
        final /* synthetic */ ImageView a;
        final /* synthetic */ c b;

        f(c r1, ImageView r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            if (this.a.getParent() == null) goto L5;
            ((ViewGroup) this.a.getParent()).removeView(this.a);
            return;
        L5:
            this.a.setVisibility(8);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r1) {
        }
    }

    public c(com.yy.hiyo.wallet.base.gold.a r1) {
        this.d = r1;
    }

    static /* synthetic */ void a(c r0, long r1) {
        r0.g(r1);
    }

    static /* synthetic */ GoldPresentDialog b(c r0) {
        return r0.a;
    }

    static /* synthetic */ com.yy.hiyo.wallet.base.gold.a c(c r0) {
        return r0.d;
    }

    static /* synthetic */ com.yy.hiyo.wallet.gold.goldpresent.a d(c r0) {
        return r0.b;
    }

    private void g(long r6) {
        long r0 = this.a.z();
        if (r0 > 0) goto L6;
        this.a.dismiss();
        return;
    L6:
        i(r0, r6);
        if (this.a.isShowing() == false) goto L10;
        u.W(new RunnableC2485c(this, this.d.b()));
        return;
    }

    private void i(long r2, long r4) {
        GameGoldChangeBean r0 = new GameGoldChangeBean();
        r0.setCoinChange(r2);
        r0.setCoinCount(r4);
        this.d.c(r0);
    }

    public void e(int r3, long r4) {
        if (this.b != null) goto L6;
        this.b = new com.yy.hiyo.wallet.gold.goldpresent.a();
    L6:
        if (r3 != 2) goto L12;
        String r5 = this.d.getGameId();
        if (r.e(r5) == true) goto L10;
        this.b.b(new a(this), r4, r5);
    L10:
        com.yy.hiyo.wallet.gold.statis.a.d(this.a.z(), this.d.getRoomId());
        return;
    L12:
        if (r3 != 1) goto L16;
        this.b.a(new b(this), r4);
        com.yy.hiyo.wallet.gold.statis.a.b(this.a.z(), this.d.getRoomId());
        return;
    }

    public void f() {
        h();
    }

    public void h() {
        GoldPresentDialog r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isShowing() == false) goto L9;
        this.a.dismiss();
        return;
    }

    public void j() {
        if (this.b != null) goto L6;
        this.b = new com.yy.hiyo.wallet.gold.goldpresent.a();
    L6:
        if (this.c != null) goto L8;
        this.c = new Random();
    L8:
        u.r(new d(this), this.c.nextInt(10) * 1000);
    }

    public void k(long r3, int r5, long r6) {
        if (this.a != null) goto L5;
        this.a = new GoldPresentDialog(this.d.getContext(), r5, this);
    L5:
        this.a.D(r3);
        this.a.H(r5);
        this.a.E(r6);
        this.a.setCanceledOnTouchOutside(false);
        this.a.show();
        if (r5 != 2) goto L9;
        com.yy.hiyo.wallet.gold.statis.a.c(r3, this.d.getRoomId());
        return;
    L9:
        if (r5 != 1) goto L13;
        com.yy.hiyo.wallet.gold.statis.a.a(r3, this.d.getRoomId());
        return;
    }

    public void l(CocoViewBean r10) {
        if (r10 != null) goto L4;
        return;
    L4:
        YYImageView r0 = new YYImageView(this.d.getContext());
        r0.setImageResource(R.drawable.ico_gold_box);
        this.d.a().addView(r0);
        RelativeLayout.LayoutParams r1 = (RelativeLayout.LayoutParams) r0.getLayoutParams();
        r1.height = 100;
        r1.width = 100;
        r0.setLayoutParams(r1);
        int[] r2 = new int[2];
        this.d.a().getLocationOnScreen(r2);
        int[] r3 = this.a.v();
        int[] r11 = r10.getLocation();
        int r5 = r3[0];
        int r6 = r2[0];
        float r7 = (r5 - r6) + 50;
        int r4 = r3[1];
        int r8 = r2[1];
        float r9 = (r4 - r8) + 50;
        float r12 = (r11[0] - r6) + 20;
        float r13 = r11[1] - r8;
        Path r14 = new Path();
        r14.moveTo(r7, r9);
        r14.quadTo((r7 + r12) / 2.0f, r9, r12, r13);
        PathMeasure r15 = new PathMeasure(r14, false);
        ValueAnimator r16 = h.ofFloat(new float[]{0.0f, r15.getLength()});
        com.yy.base.ani.a.c(r16, r0, "");
        r16.setDuration(500);
        r16.setInterpolator(new LinearInterpolator());
        r16.addUpdateListener(new e(this, r15, new float[2], r0));
        r16.start();
        r16.addListener(new f(this, r0));
    }
}
