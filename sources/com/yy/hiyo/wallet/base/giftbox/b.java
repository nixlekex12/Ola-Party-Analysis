package com.yy.hiyo.wallet.base.giftbox;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.utils.x1;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class b {
    private static String f = "GiftBoxCarouselAnimator";
    private ObjectAnimator a;
    boolean b;
    private int c;
    private int d;
    private String e;

    class a extends AnimatorListenerAdapter {
        final /* synthetic */ List a;
        final /* synthetic */ int b;
        final /* synthetic */ long c;
        final /* synthetic */ d d;
        final /* synthetic */ b f;

        a(b r1, List r2, int r3, long r4, d r6) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r6;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r5) {
            super.onAnimationEnd(r5);
            b r6 = this.f;
            r6.b = true;
            b.d(r6);
            if (b.b(this.f) < this.a.size()) goto L6;
            b.c(this.f, 0);
        L6:
            if (b.e(this.f) >= this.b) goto L8;
            b r7 = this.f;
            String r0 = ((String) this.a.get(b.b(this.f))) + x1.r();
        L9:
            b.g(r7, r0);
            if (b.e(this.f) <= this.b) goto L12;
            d r8 = this.d;
            if (r8 == null) goto L20;
            r8.a();
            return;
        L20:
            return;
        L12:
            if (this.c <= 0) goto L14;
            b.h(this.f).setStartDelay(this.c);
        L14:
            b.i(this.f);
            return;
        L8:
            r7 = this.f;
            r0 = "";
            goto L9
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.base.giftbox.b$b, reason: collision with other inner class name */
    class C2456b extends AnimatorListenerAdapter {
        final /* synthetic */ List a;
        final /* synthetic */ int b;
        final /* synthetic */ d c;
        final /* synthetic */ b d;

        C2456b(b r1, List r2, int r3, d r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r4) {
            super.onAnimationEnd(r4);
            b r5 = this.d;
            r5.b = true;
            b.d(r5);
            if (b.b(this.d) < this.a.size()) goto L6;
            b.c(this.d, 0);
        L6:
            if (b.e(this.d) >= this.b) goto L8;
            b r6 = this.d;
            String r0 = ((String) this.a.get(b.b(this.d))) + x1.r();
        L9:
            b.g(r6, r0);
            if (b.e(this.d) > this.b) goto L12;
            b.i(this.d);
            return;
        L12:
            d r7 = this.c;
            if (r7 == null) goto L17;
            r7.a();
            return;
        L17:
            return;
        L8:
            r6 = this.d;
            r0 = "";
            goto L9
        }
    }

    class c implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ RecycleImageView a;
        final /* synthetic */ b b;

        c(b r1, RecycleImageView r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator r6) {
            float r7 = r6.getAnimatedFraction();
            b r0 = this.b;
            if (r0.b == true) goto L5;
            return;
        L5:
            if (r7 <= 0.5d) goto L9;
            r0.b = false;
            g.R(this.a, b.f(r0), R.drawable.icon_gift_box);
            return;
        }
    }

    interface d {
        void a();
    }

    static {
    }

    public b() {
        this.b = true;
    }

    public static /* synthetic */ void a(b r0, RecycleImageView r1, ValueAnimator r2) {
        r0.n(r1, r2);
    }

    static /* synthetic */ int b(b r0) {
        return r0.c;
    }

    static /* synthetic */ int c(b r0, int r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ int d(b r2) {
        int r0 = r2.c;
        r2.c = r0 + 1;
        return r0;
    }

    static /* synthetic */ int e(b r0) {
        return r0.d;
    }

    static /* synthetic */ String f(b r0) {
        return r0.e;
    }

    static /* synthetic */ String g(b r0, String r1) {
        r0.e = r1;
        return r1;
    }

    static /* synthetic */ ObjectAnimator h(b r0) {
        return r0.a;
    }

    static /* synthetic */ void i(b r0) {
        r0.o();
    }

    @NonNull
    private ObjectAnimator k(View r5) {
        return com.yy.base.ani.g.d(r5, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{1.0f, 0.2f, 1.0f}), PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{1.0f, 0.2f, 1.0f})});
    }

    private /* synthetic */ void n(RecycleImageView r5, ValueAnimator r6) {
        float r7 = r6.getAnimatedFraction();
        if (this.b == true) goto L5;
        return;
    L5:
        if (r7 <= 0.5d) goto L12;
        this.b = false;
        if (this.e.isEmpty() == false) goto L9;
        r5.setVisibility(4);
        return;
    L9:
        g.R(r5, this.e, R.drawable.icon_gift_box);
        return;
    }

    private void o() {
        ObjectAnimator r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        this.d++;
        r0.start();
    }

    public void j() {
        ObjectAnimator r0 = this.a;
        if (r0 == null) goto L6;
        this.e = "";
        r0.removeAllListeners();
        this.a.removeAllUpdateListeners();
        this.a.end();
        this.a = null;
        return;
    }

    public void l(final RecycleImageView r9, ViewGroup r10, List<String> r11, int r12, long r13, d r15) {
        if (r11 != null) goto L4;
        return;
    L4:
        if (r11.size() <= 0) goto L12;
        m.l(f, "initAndStartRepeatScale", new Object[0]);
        this.c = 0;
        this.d = 0;
        this.e = r11.get(0) + x1.r();
        if (this.a != null) goto L11;
        ObjectAnimator r14 = k(r10);
        this.a = r14;
        r14.addListener(new a(this, r11, r12, r13, r15));
        this.a.addUpdateListener(new com.yy.hiyo.wallet.base.giftbox.a(this, r9));
        this.a.setStartDelay(1000);
        this.a.setDuration(380);
        o();
        return;
    L11:
        return;
    }

    public void m(RecycleImageView r5, List<String> r6, int r7, d r8) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (r6.size() <= 0) goto L12;
        m.l(f, "initAndStartRepeatScale", new Object[0]);
        this.c = 0;
        this.d = 0;
        this.e = r6.get(0) + x1.r();
        if (this.a != null) goto L11;
        ObjectAnimator r0 = k(r5);
        this.a = r0;
        r0.addListener(new C2456b(this, r6, r7, r8));
        this.a.addUpdateListener(new c(this, r5));
        this.a.setStartDelay(1000);
        this.a.setDuration(380);
        o();
        return;
    L11:
        return;
    }
}
