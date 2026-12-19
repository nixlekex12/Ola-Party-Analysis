package com.yy.hiyo.gamelist.home.adapter.module.coinnew;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import com.facebook.ads.AdError;
import com.live.party.R;
import com.yy.appbase.growth.l;
import com.yy.appbase.growth.m;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.w0;
import com.yy.framework.core.v;
import com.yy.hiyo.gamelist.home.ui.widget.flipper.CustomViewFlipper;
import com.yy.hiyo.x2c.X2CUtils;
import com.yy.weight.extensions.k;
import com.yy.yylite.commonbase.hiido.i;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class CoinBottomView extends YYConstraintLayout {

    @NotNull
    private final Context d;

    @NotNull
    private View f;

    @NotNull
    private CustomViewFlipper g;

    @Nullable
    private YYImageView h;

    @Nullable
    private YYTextView i;

    @Nullable
    private Animator j;

    @Nullable
    private Animator k;

    @NotNull
    private final com.yy.hiyo.gamelist.home.adapter.module.coinnew.a l;

    public static final class a implements m {
        final /* synthetic */ CoinBottomView a;

        a(CoinBottomView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.growth.m
        public void u(@Nullable Object r8) {
            if ((r8 instanceof com.yy.hiyo.coins.base.growth.a) == false) goto L15;
            com.yy.hiyo.coins.base.growth.a r9 = (com.yy.hiyo.coins.base.growth.a) r8;
            View r3 = r9.a();
            if (r3 != null) goto L7;
            return;
        L7:
            Object r0 = v.r().m(l.t, r3);
            if ((r0 instanceof Animator) == false) goto L16;
            CoinBottomView r1 = this.a;
            Animator r2 = (Animator) r0;
            if (r9.b() != 2) goto L12;
            boolean r10 = true;
        L13:
            r1.C3(r2, r10, r3, 5, 1000);
            return;
        L12:
            r10 = false;
            goto L13
        L16:
            return;
        }
    }

    public static final class b implements Animator.AnimatorListener {
        final /* synthetic */ CoinBottomView a;

        b(CoinBottomView r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            CoinBottomView.B3(this.a, null);
            YYTextView r3 = CoinBottomView.y3(this.a);
            if (r3 == null) goto L6;
            k.E(r3);
            return;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            CoinBottomView.B3(this.a, null);
            YYTextView r3 = CoinBottomView.y3(this.a);
            if (r3 == null) goto L6;
            k.E(r3);
            return;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }
    }

    public static final class c extends AnimatorListenerAdapter {
        final /* synthetic */ CoinBottomView a;

        c(CoinBottomView r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationCancel(r2);
            CoinBottomView.z3(this.a, null);
            YYImageView r3 = CoinBottomView.w3(this.a);
            if (r3 == null) goto L6;
            r3.setTranslationX(0.0f);
        L6:
            YYImageView r4 = CoinBottomView.w3(this.a);
            if (r4 == null) goto L10;
            k.J(r4);
            return;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationEnd(r2);
            CoinBottomView.z3(this.a, null);
            YYImageView r3 = CoinBottomView.w3(this.a);
            if (r3 == null) goto L6;
            r3.setTranslationX(0.0f);
        L6:
            YYImageView r4 = CoinBottomView.w3(this.a);
            if (r4 == null) goto L10;
            k.J(r4);
            return;
        }
    }

    @JvmOverloads
    public CoinBottomView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "mContext");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public CoinBottomView(@NotNull Context r6, @Nullable AttributeSet r7, int r8) {
        Intrinsics.checkNotNullParameter(r6, "mContext");
        super(r6, r7, r8);
        this.d = r6;
        com.yy.hiyo.gamelist.home.adapter.module.coinnew.a r9 = new com.yy.hiyo.gamelist.home.adapter.module.coinnew.a(r6);
        this.l = r9;
        boolean r10 = false;
        setClipChildren(false);
        setClipToPadding(false);
        X2CUtils.mergeInflate(getContext(), R.layout.layout_home_new_coin_bottom, this);
        View r0 = findViewById(R.id.flipper);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.flipper)");
        CustomViewFlipper r1 = (CustomViewFlipper) r0;
        this.g = r1;
        r1.setAdapter(r9);
        View r11 = findViewById(R.id.ll_icon_mall);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.ll_icon_mall)");
        this.f = r11;
        this.h = (YYImageView) findViewById(R.id.iv_coin_mall_flash);
        YYTextView r12 = (YYTextView) findViewById(R.id.tv_coin_pop);
        this.i = r12;
        if (r12 == null) goto L5;
        r12.setOnClickListener(new com.yy.hiyo.gamelist.home.adapter.module.coinnew.b());
    L5:
        this.f.setOnClickListener(new com.yy.hiyo.gamelist.home.adapter.module.coinnew.c(this));
        CustomViewFlipper r13 = this.g;
        r13.setFlipInterval(AdError.SERVER_ERROR_CODE);
        r13.setAutoStart(false);
        r13.setInAnimation(AnimationUtils.loadAnimation(r6, R.anim.in_animation));
        r13.setOutAnimation(AnimationUtils.loadAnimation(r6, R.anim.out_animation));
        a r14 = new a(this);
        v r15 = v.r();
        int r2 = l.p;
        r15.e(r2, new com.yy.appbase.growth.f(new com.yy.hiyo.coins.base.growth.a(3, this.f), r14));
        v.r().e(r2, new com.yy.appbase.growth.f(new com.yy.hiyo.coins.base.growth.a(2, this.f), r14));
        com.yy.hiyo.gamelist.home.adapter.module.coin.b r16 = com.yy.hiyo.gamelist.home.adapter.module.coin.b.a;
        if (this.j == null) goto L8;
    L11:
        boolean r17 = true;
    L12:
        YYTextView r3 = this.i;
        if (r3 != null) goto L15;
    L20:
        r16.e(r17, r10);
        return;
    L15:
        if (r3.getVisibility() != 0) goto L17;
        boolean r4 = true;
    L18:
        if (r4 != true) goto L20;
        r10 = true;
        goto L20
    L17:
        r4 = false;
        goto L18
    L8:
        if (this.k != null) goto L11;
        r17 = false;
        goto L12
    }

    public /* synthetic */ CoinBottomView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ void B3(CoinBottomView r0, Animator r1) {
        r0.j = r1;
    }

    private static final void D3(Animator r3, CoinBottomView r4, long r5, int r7, boolean r8) {
        Intrinsics.checkNotNullParameter(r3, "$animator");
        Intrinsics.checkNotNullParameter(r4, "this$0");
        r4.j = r3;
        r3.addListener(new b(r4));
        r3.start();
        com.yy.hiyo.gamelist.home.adapter.module.coin.b r6 = com.yy.hiyo.gamelist.home.adapter.module.coin.b.a;
        YYTextView r0 = r4.i;
        if (r0 != null) goto L5;
    L10:
        boolean r1 = false;
    L11:
        r6.e(true, r1);
        r4.J3(r5, r7, null);
        if (r8 == false) goto L17;
        YYTextView r9 = r4.i;
        if (r9 == null) goto L16;
        k.Y(r9);
    L16:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "coinmall_entrance_tips_show"));
    L17:
        com.yy.base.logger.m.l("CoinGuidePresenter", "play mall anim", new Object[0]);
        return;
    L5:
        if (r0.getVisibility() != 0) goto L7;
        boolean r2 = true;
    L8:
        if (r2 != true) goto L10;
        r1 = true;
        goto L11
    L7:
        r2 = false;
        goto L8
    }

    private final void H3() {
        boolean r2 = true;
        v.r().b(com.yy.framework.core.d.SHOW_HOME_COIN_GAME, 1);
        c0 r0 = ServiceManagerProxy.d();
        if (this.j == null) goto L5;
    L8:
        com.yy.hiyo.coins.base.f.d(r0, "appHome", r2);
        return;
    L5:
        if (this.k != null) goto L8;
        r2 = false;
        goto L8
    }

    private final void J3(long r6, int r8, Animator.AnimatorListener r9) {
        YYImageView r0 = this.h;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0 == null) goto L7;
        k.Y(r0);
    L7:
        float r1 = this.f.getWidth() + w0.d(15.0f);
        ObjectAnimator r2 = ObjectAnimator.ofFloat(this.h, "translationX", new float[]{-r1, r1});
        r2.setDuration(r6);
        r2.setRepeatCount(r8);
        r2.setInterpolator(new DecelerateInterpolator(1.5f));
        if (r9 == null) goto L10;
        r2.addListener(r9);
    L10:
        r2.addListener(new c(this));
        this.k = r2;
        r2.start();
    }

    private final void K3() {
        if (this.g.getVisibility() != 0) goto L6;
        this.g.s();
        return;
    }

    private final void M3() {
        if (this.g.getVisibility() != 0) goto L6;
        this.g.l();
        return;
    }

    public static /* synthetic */ void r3(Animator r0, CoinBottomView r1, long r2, int r4, boolean r5) {
        D3(r0, r1, r2, r4, r5);
    }

    public static /* synthetic */ void s3(CoinBottomView r0, View r1) {
        v3(r0, r1);
    }

    private final void setViewFlipper(List<? extends CarouselData> r2) {
        this.l.a(r2);
        this.l.notifyDataSetChanged();
    }

    public static /* synthetic */ void t3(View r0) {
        u3(r0);
    }

    private static final void u3(View r2) {
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        k.E(r2);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "coinmall_entrance_tips_click"));
    }

    private static final void v3(CoinBottomView r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        r4.H3();
        com.yy.hiyo.gamelist.home.adapter.module.coin.b r6 = com.yy.hiyo.gamelist.home.adapter.module.coin.b.a;
        boolean r1 = false;
        if (r4.j == null) goto L5;
    L8:
        boolean r0 = true;
    L9:
        YYTextView r3 = r4.i;
        if (r3 != null) goto L12;
    L17:
        r6.d(r0, r1);
        r4.N3();
        return;
    L12:
        if (r3.getVisibility() != 0) goto L14;
        boolean r7 = true;
    L15:
        if (r7 != true) goto L17;
        r1 = true;
        goto L17
    L14:
        r7 = false;
        goto L15
    L5:
        if (r4.k != null) goto L8;
        r0 = false;
        goto L9
    }

    public static final /* synthetic */ YYImageView w3(CoinBottomView r0) {
        return r0.h;
    }

    public static final /* synthetic */ YYTextView y3(CoinBottomView r0) {
        return r0.i;
    }

    public static final /* synthetic */ void z3(CoinBottomView r0, Animator r1) {
        r0.k = r1;
    }

    public final void C3(@NotNull final Animator r9, final boolean r10, @NotNull View r11, final int r12, final long r13) {
        Intrinsics.checkNotNullParameter(r9, "animator");
        Intrinsics.checkNotNullParameter(r11, "target");
        r11.post(new d(r9, this, r13, r12, r10));
    }

    public final void L3() {
        M3();
    }

    public final void M() {
        K3();
    }

    public final void N3() {
        Animator r0 = this.j;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        Animator r1 = this.k;
        if (r1 == null) goto L9;
        r1.cancel();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setData(@Nullable List<? extends CarouselData> r2) {
        if (r2 != null) goto L4;
    L7:
        boolean r0 = true;
    L8:
        if (r0 == true) goto L10;
        setViewFlipper(r2);
        k.Y(this);
        return;
    L10:
        k.E(this);
        return;
    L4:
        if (r2.isEmpty() == true) goto L7;
        r0 = false;
        goto L8
    }
}
