package com.yy.hiyo.user.profile;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes9.dex */
public class c {
    private ViewGroup a;
    private View b;
    private RecycleImageView c;
    private ObjectAnimator d;
    private ViewPager e;
    private int f;
    int g;
    private Animator.AnimatorListener h;

    class a implements View.OnClickListener {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            c.a(this.a);
        }
    }

    class b implements Runnable {
        final /* synthetic */ c a;

        class a implements ValueAnimator.AnimatorUpdateListener {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator r3) {
                int r4 = (int) ((Float) r3.getAnimatedValue()).floatValue();
                c.e(this.a.a).scrollTo(this.a.a.g - r4, 0);
            }
        }

        b(c r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            int r0 = com.yy.base.utils.w0.d(30.0f);
            if (com.yy.base.utils.e0.i() == false) goto L5;
            c r1 = this.a;
            float r2 = r0;
            ObjectAnimator r3 = com.yy.base.ani.g.a(c.d(r1), View.TRANSLATION_X, new float[]{0.0f, r2, 0.0f, r2, 0.0f});
        L6:
            c.c(r1, r3);
            c.b(this.a).setInterpolator(new LinearInterpolator());
            c.b(this.a).setDuration(3000);
            c.b(this.a).addUpdateListener(new a(this));
            c r4 = this.a;
            r4.g = c.e(r4).getScrollX();
            c.b(this.a).addListener(c.f(this.a));
            c.b(this.a).start();
            return;
        L5:
            r1 = this.a;
            float r5 = -r0;
            r3 = com.yy.base.ani.g.a(c.d(r1), View.TRANSLATION_X, new float[]{0.0f, r5, 0.0f, r5, 0.0f});
            goto L6
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.user.profile.c$c, reason: collision with other inner class name */
    class C2399c implements Animator.AnimatorListener {
        final /* synthetic */ c a;

        C2399c(c r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(C2399c r0) {
            r0.b();
        }

        private /* synthetic */ void b() {
            c.a(this.a);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r1) {
            com.yy.base.taskexecutor.u.W(new d(this));
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r1) {
        }
    }

    public c(View r2, ViewPager r3, int r4) {
        this.h = new C2399c(this);
        this.e = r3;
        this.f = r4;
        h(r2);
    }

    static /* synthetic */ void a(c r0) {
        r0.j();
    }

    static /* synthetic */ ObjectAnimator b(c r0) {
        return r0.d;
    }

    static /* synthetic */ ObjectAnimator c(c r0, ObjectAnimator r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ RecycleImageView d(c r0) {
        return r0.c;
    }

    static /* synthetic */ ViewPager e(c r0) {
        return r0.e;
    }

    static /* synthetic */ Animator.AnimatorListener f(c r0) {
        return r0.h;
    }

    private void h(View r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        ViewGroup r5 = (ViewGroup) r4;
        this.a = r5;
        this.b = LayoutInflater.from(r5.getContext()).inflate(R.layout.layout_single_game_new_guide, null, false);
        ViewGroup.LayoutParams r6 = new ViewGroup.LayoutParams(-1, -1);
        this.a.addView(this.b, r6);
        this.b.setOnClickListener(new a(this));
        this.c = (RecycleImageView) this.b.findViewById(R.id.single_game_guide_finger);
        ((YYTextView) this.b.findViewById(R.id.single_game_guide_tip)).setText(R.string.slide_to_switch_photoes);
    }

    private void j() {
        ObjectAnimator r0 = this.d;
        if (r0 == null) goto L5;
        r0.cancel();
        this.d = null;
    L5:
        View r1 = this.b;
        if (r1 != null) goto L8;
        return;
    L8:
        if (this.a == null) goto L16;
        r1.setVisibility(8);
        if (com.yy.base.utils.e0.i() == false) goto L12;
        this.e.setCurrentItem(this.f - 2, false);
        this.e.setCurrentItem(this.f - 1, false);
    L13:
        this.a.removeView(this.b);
        return;
    L12:
        this.e.setCurrentItem(1, false);
        this.e.setCurrentItem(0, false);
        goto L13
    }

    public void g() {
        ObjectAnimator r0 = this.d;
        if (r0 == null) goto L5;
        r0.cancel();
        this.d = null;
    L5:
        View r1 = this.b;
        if (r1 != null) goto L8;
        return;
    L8:
        if (this.a == null) goto L12;
        r1.setVisibility(8);
        this.a.removeView(this.b);
        return;
    }

    public void i() {
        if (this.c != null) goto L5;
        return;
    L5:
        com.yy.base.logger.m.l("GuideScrollPhotoAnimator", "show scroll photoes animator", new Object[0]);
        this.c.post(new b(this));
    }
}
