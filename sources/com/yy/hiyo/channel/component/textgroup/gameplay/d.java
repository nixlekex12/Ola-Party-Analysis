package com.yy.hiyo.channel.component.textgroup.gameplay;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.ViewPager;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.widget.tablayout.SlidingTabLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.a1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.viewpager.YYViewPager;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class d extends YYConstraintLayout {

    @NotNull
    private final com.yy.hiyo.channel.databinding.m d;

    @Nullable
    private com.yy.hiyo.channel.component.play.g f;

    @NotNull
    private List<? extends com.yy.hiyo.channel.component.play.common.b> g;

    @Nullable
    private ObjectAnimator h;
    private boolean i;
    private int j;

    @Nullable
    private String k;
    private boolean l;

    @Nullable
    private n m;

    public static final class a extends AnimatorListenerAdapter {
        final /* synthetic */ d a;
        final /* synthetic */ List<String> b;
        final /* synthetic */ boolean c;

        a(d r1, List<String> r2, boolean r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            super.onAnimationEnd(r3);
            this.a.setReplacePic$channel_components_release(true);
            d r4 = this.a;
            d.v3(r4, d.u3(r4) + 1);
            if (d.u3(this.a) < this.b.size()) goto L5;
            d.v3(this.a, 0);
        L5:
            d r5 = this.a;
            d.w3(r5, this.b.get(d.u3(r5)));
            if (this.c == false) goto L9;
            d.y3(this.a);
            return;
        }
    }

    public static final class b implements ViewPager.OnPageChangeListener {
        final /* synthetic */ d a;

        b(d r1) {
            this.a = r1;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int r1) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageScrolled(int r1, float r2, int r3) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public void onPageSelected(int r2) {
            n r0 = d.t3(this.a);
            if (r0 == null) goto L6;
            r0.a(r2);
            return;
        }
    }

    public d(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r1 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.databinding.m r6 = com.yy.hiyo.channel.databinding.m.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r6, "bindingInflate(this, Cha…ePalyTabBinding::inflate)");
        this.d = r6;
        this.g = new ArrayList();
        this.i = true;
        D3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r7 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");
        r6 = com.yy.hiyo.channel.databinding.m.b(r7, this);
        goto L7
    }

    private static final void C3(d r4, ValueAnimator r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "animation");
        float r6 = r5.getAnimatedFraction();
        if (r4.i == true) goto L5;
        return;
    L5:
        if (r6 <= 0.5d) goto L9;
        r4.i = false;
        com.yy.base.imageloader.g.R(r4.d.b, r4.k, R.drawable.icon_avatar_default_male);
        return;
    }

    private final void D3() {
        YYViewPager r0 = this.d.k;
        if (r0 == null) goto L5;
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
    L6:
        if (r1 != null) goto L8;
        r1 = new ConstraintLayout.LayoutParams(-1, -2);
    L8:
        r1.height = Math.min(w0.d(230.0f), (a1.f().e() * 6) / 10);
        YYViewPager r2 = this.d.k;
        if (r2 == null) goto L12;
        r2.setLayoutParams(r1);
    L12:
        setBackgroundDrawable(x0.e(R.drawable.bg_d8d8d8_5corner));
        com.yy.hiyo.channel.component.play.g r3 = new com.yy.hiyo.channel.component.play.g(this.g);
        this.f = r3;
        YYViewPager r4 = this.d.k;
        if (r4 == null) goto L16;
        r4.setAdapter(r3);
    L16:
        YYViewPager r5 = this.d.k;
        if (r5 == null) goto L19;
        r5.addOnPageChangeListener(new b(this));
    L19:
        com.yy.hiyo.channel.databinding.m r6 = this.d;
        SlidingTabLayout r7 = r6.h;
        if (r7 == null) goto L23;
        r7.setViewPager(r6.k);
        return;
    L23:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private static final void K3(View r0) {
    }

    private final void L3() {
        ObjectAnimator r0 = this.h;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0 == null) goto L8;
        r0.start();
        return;
    }

    private final ObjectAnimator getScaleAnim() {
        PropertyValuesHolder r0 = PropertyValuesHolder.ofFloat(View.SCALE_X, new float[]{1.0f, 0.2f, 1.0f});
        PropertyValuesHolder r1 = PropertyValuesHolder.ofFloat(View.SCALE_Y, new float[]{1.0f, 0.2f, 1.0f});
        ObjectAnimator r2 = com.yy.base.ani.g.d(this.d.g, new PropertyValuesHolder[]{r0, r1});
        Intrinsics.checkNotNullExpressionValue(r2, "ofPropertyValuesHolder(b…llAvatar, scaleX, scaleY)");
        return r2;
    }

    public static /* synthetic */ void r3(View r0) {
        K3(r0);
    }

    public static /* synthetic */ void s3(d r0, ValueAnimator r1) {
        C3(r0, r1);
    }

    public static final /* synthetic */ n t3(d r0) {
        return r0.m;
    }

    public static final /* synthetic */ int u3(d r0) {
        return r0.j;
    }

    public static final /* synthetic */ void v3(d r0, int r1) {
        r0.j = r1;
    }

    public static final /* synthetic */ void w3(d r0, String r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void y3(d r0) {
        r0.L3();
    }

    public final void B3(@Nullable List<String> r5, boolean r6) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.isEmpty() == false) goto L7;
        return;
    L7:
        if (r5.size() >= 2) goto L13;
        YYImageView r7 = this.d.d;
        if (r7 == null) goto L35;
        r7.setVisibility(8);
        return;
    L35:
        return;
    L13:
        YYImageView r0 = this.d.d;
        if (r0 == null) goto L17;
        r0.setVisibility(0);
    L17:
        this.l = r6;
        com.yy.base.logger.m.l("GamePlayTabPresenter", "initAndStartRepeatScale", new Object[0]);
        this.j = 0;
        this.k = r5.get(0);
        if (this.h != null) goto L37;
        ObjectAnimator r1 = getScaleAnim();
        this.h = r1;
        if (r1 == null) goto L22;
        r1.addListener(new a(this, r5, r6));
    L22:
        ObjectAnimator r8 = this.h;
        if (r8 == null) goto L25;
        r8.addUpdateListener(new com.yy.hiyo.channel.component.textgroup.gameplay.b(this));
    L25:
        ObjectAnimator r9 = this.h;
        if (r9 == null) goto L29;
        r9.setStartDelay(1000);
    L29:
        ObjectAnimator r10 = this.h;
        if (r10 == null) goto L33;
        r10.setDuration(380);
    L33:
        L3();
        return;
    }

    public final void H3() {
        ObjectAnimator r0 = this.h;
        if (r0 == null) goto L5;
        r0.removeAllListeners();
    L5:
        ObjectAnimator r1 = this.h;
        if (r1 == null) goto L9;
        r1.removeAllUpdateListeners();
        return;
    }

    public final void J3(@NotNull View.OnClickListener r3) {
        Intrinsics.checkNotNullParameter(r3, "onBack");
        YYConstraintLayout r0 = this.d.i;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.titleLayout");
        com.yy.weight.extensions.k.Y(r0);
        this.d.f.setOnClickListener(r3);
        this.d.getRoot().setOnClickListener(new c());
        YYViewPager r4 = this.d.k;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.viewPager");
        ViewGroup.LayoutParams r1 = r4.getLayoutParams();
        if (r1 == null) goto L7;
        r1.height = CommonExtensionsKt.d(350).intValue();
        r4.setLayoutParams(r1);
        return;
    L7:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    @NotNull
    public final CircleImageView getAvatar() {
        CircleImageView r0 = this.d.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.avatar");
        return r0;
    }

    public final boolean getReplacePic$channel_components_release() {
        return this.i;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setAvatarVisibity(int r2) {
        this.d.g.setVisibility(r2);
    }

    public final void setCurrentTab(int r3) {
        SlidingTabLayout r0 = this.d.h;
        if (r0 == null) goto L6;
        r0.v(r3, false);
        return;
    }

    public final void setRepeat(boolean r1) {
        this.l = r1;
    }

    public final void setReplacePic$channel_components_release(boolean r1) {
        this.i = r1;
    }

    public final void setTabItemList(@NotNull List<? extends com.yy.hiyo.channel.component.play.common.b> r2) {
        Intrinsics.checkNotNullParameter(r2, "tabItems");
        this.g = r2;
        com.yy.hiyo.channel.component.play.g r0 = this.f;
        if (r0 == null) goto L5;
        r0.b(r2);
    L5:
        SlidingTabLayout r3 = this.d.h;
        if (r3 == null) goto L9;
        r3.r();
        return;
    }

    public final void z3(@NotNull n r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.m = r2;
    }
}
