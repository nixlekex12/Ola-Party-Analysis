package com.yy.hiyo.coins.gamecoins.view;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class CoinEnterPoolAnimView extends YYFrameLayout {

    @Nullable
    private b a;

    @Nullable
    private b b;

    @Nullable
    private b c;

    @Nullable
    private b d;
    private final int f;

    @NotNull
    private final Runnable g;

    public static final class a {

        @NotNull
        private final View a;
        private final int b;
        private final int c;
        private final int d;
        private final int e;

        public a(@NotNull View r2, int r3, int r4, int r5, int r6) {
            Intrinsics.checkNotNullParameter(r2, "view");
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
        }

        @NotNull
        public final View a() {
            return this.a;
        }

        public final int b() {
            return this.b;
        }

        public final int c() {
            return this.d;
        }

        public final int d() {
            return this.c;
        }

        public final int e() {
            return this.e;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof a) == true) goto L8;
            return false;
        L8:
            a r6 = (a) r5;
            if (Intrinsics.c(this.a, r6.a) == true) goto L12;
            return false;
        L12:
            if (this.b == r6.b) goto L15;
            return false;
        L15:
            if (this.c == r6.c) goto L18;
            return false;
        L18:
            if (this.d == r6.d) goto L21;
            return false;
        L21:
            if (this.e == r6.e) goto L23;
            return false;
        L23:
            return true;
        }

        public int hashCode() {
            return (((((((this.a.hashCode() * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e;
        }

        @NotNull
        public String toString() {
            return "CoinConfig(view=" + this.a + ", x=" + this.b + ", y=" + this.c + ", x1=" + this.d + ", y1=" + this.e + ')';
        }
    }

    @SourceDebugExtension
    public final class b {

        @NotNull
        private View a;

        @NotNull
        private View b;
        private int c;

        @NotNull
        private final List<a> d;
        final /* synthetic */ CoinEnterPoolAnimView e;

        public b(@NotNull CoinEnterPoolAnimView r19, @NotNull View r20, View r21, int r22) {
            Intrinsics.checkNotNullParameter(r20, "targetView");
            Intrinsics.checkNotNullParameter(r21, "sourceView");
            this.e = r19;
            this.a = r20;
            this.b = r21;
            this.c = r22;
            this.d = new ArrayList();
            int[] r2 = new int[2];
            this.b.getLocationInWindow(r2);
            int r3 = 0;
            int r4 = r2[0];
            int r5 = r2[1];
            int r6 = this.b.getWidth();
            int r7 = this.b.getHeight();
            int[] r8 = new int[2];
            this.a.getLocationInWindow(r8);
            int r9 = r8[0];
            int r10 = r8[1];
            int r11 = this.a.getWidth();
            int r12 = this.a.getHeight();
            float r13 = -w0.d(20.0f);
            int r14 = (r11 / 2) + r9;
            int r15 = (r12 / 2) + r10;
            int r1 = this.c;
            if (r1 < 0) goto L7;
        L4:
            double r16 = Math.random();
            int r110 = r6;
            YYImageView r17 = new YYImageView(this.e.getContext());
            r17.setX(r13);
            r17.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            r17.setBackground(x0.e(R.drawable.bg_single_coin));
            this.d.add(new a(r17, (int) ((((double) r6) * r16) + ((double) r4)), (int) ((r16 * ((double) r7)) + ((double) r5)), r14, r15));
            if (r3 == r1) goto L9;
            r3 = r3 + 1;
            r6 = r110;
            goto L4
        L9:
            return;
        }

        public final void a() {
            com.yy.base.taskexecutor.u.Y(this.e.getClearRunnable());
            List<a> r0 = this.d;
            CoinEnterPoolAnimView r1 = this.e;
            Iterator<T> r2 = r0.iterator();
        L4:
            if (r2.hasNext() == false) goto L6;
            a r3 = (a) r2.next();
            View r4 = r3.a();
            r1.addView(r4);
            ObjectAnimator r5 = com.yy.base.ani.g.b(r4, View.TRANSLATION_X.getName(), new float[]{r3.b(), r3.c()});
            ObjectAnimator r6 = com.yy.base.ani.g.b(r4, View.TRANSLATION_Y.getName(), new float[]{r3.d(), r3.e()});
            AnimatorSet r7 = com.yy.base.ani.f.a();
            com.yy.base.ani.a.c(r7, r4, "");
            r7.setDuration(1000);
            r7.playTogether(new Animator[]{r5, r6});
            r7.setStartDelay((long) (Math.random() * 1000));
            r7.start();
            goto L4
        L6:
            com.yy.base.taskexecutor.u.X(this.e.getClearRunnable(), 2000);
        }
    }

    public CoinEnterPoolAnimView(@Nullable Context r1) {
        super(r1);
        this.f = 20;
        this.g = new f(this);
    }

    public CoinEnterPoolAnimView(@Nullable Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
        this.f = 20;
        this.g = new f(this);
    }

    public CoinEnterPoolAnimView(@Nullable Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.f = 20;
        this.g = new f(this);
    }

    public static /* synthetic */ void gc(CoinEnterPoolAnimView r0) {
        hc(r0);
    }

    private static final void hc(CoinEnterPoolAnimView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.removeAllViews();
    }

    public final int getCOUNTS() {
        return this.f;
    }

    @NotNull
    public final Runnable getClearRunnable() {
        return this.g;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void jc(@NotNull View r3, @Nullable View r4) {
        Intrinsics.checkNotNullParameter(r3, "targetView");
        if (r4 == null) goto L6;
        b r0 = new b(this, r3, r4, this.f);
        this.a = r0;
        r0.a();
        return;
    }

    public final void lc(@NotNull View r3, @Nullable View r4, @Nullable View r5, @Nullable View r6, @Nullable View r7) {
        Intrinsics.checkNotNullParameter(r3, "targetView");
        if (r4 == null) goto L5;
        b r0 = new b(this, r3, r4, this.f);
        this.a = r0;
        r0.a();
    L5:
        if (r5 == null) goto L7;
        b r8 = new b(this, r3, r5, this.f);
        this.b = r8;
        r8.a();
    L7:
        if (r6 == null) goto L9;
        b r9 = new b(this, r3, r6, this.f);
        this.c = r9;
        r9.a();
    L9:
        if (r7 == null) goto L12;
        b r10 = new b(this, r3, r7, this.f);
        this.d = r10;
        r10.a();
        return;
    }
}
