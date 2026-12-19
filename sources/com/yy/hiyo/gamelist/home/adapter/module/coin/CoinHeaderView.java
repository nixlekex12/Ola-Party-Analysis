package com.yy.hiyo.gamelist.home.adapter.module.coin;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.framework.core.v;
import com.yy.hiyo.coins.base.GameCoinStateData;
import com.yy.hiyo.x2c.X2CUtils;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class CoinHeaderView extends YYConstraintLayout {

    @NotNull
    private final RecyclerView d;

    @NotNull
    private final LinearLayout f;

    @NotNull
    private final LinearLayout g;

    @Nullable
    private final YYImageView h;

    @NotNull
    private final FrameLayout i;

    @Nullable
    private final YYTextView j;

    @Nullable
    private Animator k;

    @Nullable
    private Animator l;

    @NotNull
    private final CoinListAdapter m;

    public static final class a implements com.yy.appbase.growth.m {
        final /* synthetic */ CoinHeaderView a;

        a(CoinHeaderView r1) {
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
            Object r0 = v.r().m(com.yy.appbase.growth.l.t, r3);
            if ((r0 instanceof Animator) == false) goto L16;
            CoinHeaderView r1 = this.a;
            Animator r2 = (Animator) r0;
            if (r9.b() != 2) goto L12;
            boolean r10 = true;
        L13:
            CoinHeaderView.H3(r1, r2, r10, r3, 5, 1000);
            return;
        L12:
            r10 = false;
            goto L13
        L16:
            return;
        }
    }

    public static final class b implements Animator.AnimatorListener {
        final /* synthetic */ CoinHeaderView a;

        b(CoinHeaderView r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            CoinHeaderView.M3(this.a, null);
            YYTextView r3 = CoinHeaderView.K3(this.a);
            if (r3 == null) goto L6;
            com.yy.weight.extensions.k.E(r3);
            return;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            CoinHeaderView.M3(this.a, null);
            YYTextView r3 = CoinHeaderView.K3(this.a);
            if (r3 == null) goto L6;
            com.yy.weight.extensions.k.E(r3);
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
        final /* synthetic */ CoinHeaderView a;

        c(CoinHeaderView r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationCancel(r2);
            CoinHeaderView.L3(this.a, null);
            CoinHeaderView.J3(this.a).setTranslationX(0.0f);
            com.yy.weight.extensions.k.J(CoinHeaderView.J3(this.a));
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationEnd(r2);
            CoinHeaderView.L3(this.a, null);
            CoinHeaderView.J3(this.a).setTranslationX(0.0f);
            com.yy.weight.extensions.k.J(CoinHeaderView.J3(this.a));
        }
    }

    @JvmOverloads
    public CoinHeaderView(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public CoinHeaderView(@NotNull Context r5, @Nullable AttributeSet r6, int r7) {
        Intrinsics.checkNotNullParameter(r5, "context");
        super(r5, r6, r7);
        X2CUtils.mergeInflate(r5, R.layout.layout_home_coin_activity_module_header, this);
        setLayoutParams(new ConstraintLayout.LayoutParams(-1, -2));
        setBackgroundResource(R.drawable.bg_fc7b2a_to_fff0db_gradient);
        setPadding(0, 0, 0, w0.d(10));
        View r8 = findViewById(R.id.list_coin_activities);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.list_coin_activities)");
        RecyclerView r9 = (RecyclerView) r8;
        this.d = r9;
        View r0 = findViewById(R.id.fl_coin_mall_entrance);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.fl_coin_mall_entrance)");
        this.i = (FrameLayout) r0;
        View r1 = findViewById(R.id.ll_get_reward);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.ll_get_reward)");
        LinearLayout r2 = (LinearLayout) r1;
        this.f = r2;
        View r3 = findViewById(R.id.ll_coin_mall);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.ll_coin_mall)");
        LinearLayout r4 = (LinearLayout) r3;
        this.g = r4;
        this.h = (YYImageView) findViewById(R.id.iv_coin_mall_flash);
        YYTextView r10 = (YYTextView) findViewById(R.id.tv_coin_pop);
        this.j = r10;
        if (r10 == null) goto L5;
        r10.setOnClickListener(new d());
    L5:
        CoinListAdapter r11 = new CoinListAdapter();
        this.m = r11;
        r9.setAdapter(r11);
        r9.setNestedScrollingEnabled(false);
        r9.setLayoutManager(new LinearLayoutManager(r5, 0, false));
        r9.addItemDecoration(new m());
        r4.setOnClickListener(new e(this));
        r2.setOnClickListener(new f(this));
        post(new g(this));
    }

    public /* synthetic */ CoinHeaderView(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    private static final void B3(CoinHeaderView r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        c0 r6 = ServiceManagerProxy.d();
        boolean r1 = false;
        if (r4.k == null) goto L5;
    L8:
        boolean r0 = true;
    L9:
        com.yy.hiyo.coins.base.f.d(r6, "appHome", r0);
        com.yy.hiyo.gamelist.home.adapter.module.coin.b r7 = com.yy.hiyo.gamelist.home.adapter.module.coin.b.a;
        r7.a("homepage");
        if (r4.k == null) goto L12;
    L15:
        boolean r2 = true;
    L16:
        YYTextView r3 = r4.j;
        if (r3 != null) goto L19;
    L24:
        r7.d(r2, r1);
        r4.V3();
        return;
    L19:
        if (r3.getVisibility() != 0) goto L21;
        boolean r8 = true;
    L22:
        if (r8 != true) goto L24;
        r1 = true;
        goto L24
    L21:
        r8 = false;
        goto L22
    L12:
        if (r4.l != null) goto L15;
        r2 = false;
        goto L16
    L5:
        if (r4.l != null) goto L8;
        r0 = false;
        goto L9
    }

    private static final void C3(CoinHeaderView r4, View r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        c0 r6 = ServiceManagerProxy.d();
        boolean r1 = false;
        if (r4.k == null) goto L5;
    L8:
        boolean r0 = true;
    L9:
        com.yy.hiyo.coins.base.f.e(r6, r0);
        com.yy.hiyo.gamelist.home.adapter.module.coin.b r7 = com.yy.hiyo.gamelist.home.adapter.module.coin.b.a;
        r7.a("homepage_reward");
        if (r4.k == null) goto L12;
    L15:
        boolean r2 = true;
    L16:
        YYTextView r3 = r4.j;
        if (r3 != null) goto L19;
    L24:
        r7.d(r2, r1);
        r4.V3();
        return;
    L19:
        if (r3.getVisibility() != 0) goto L21;
        boolean r8 = true;
    L22:
        if (r8 != true) goto L24;
        r1 = true;
        goto L24
    L21:
        r8 = false;
        goto L22
    L12:
        if (r4.l != null) goto L15;
        r2 = false;
        goto L16
    L5:
        if (r4.l != null) goto L8;
        r0 = false;
        goto L9
    }

    private static final void D3(final CoinHeaderView r7) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        u.W(new h(r7));
        a r0 = new a(r7);
        v r1 = v.r();
        int r2 = com.yy.appbase.growth.l.p;
        r1.e(r2, new com.yy.appbase.growth.f(new com.yy.hiyo.coins.base.growth.a(3, r7.i), r0));
        v.r().e(r2, new com.yy.appbase.growth.f(new com.yy.hiyo.coins.base.growth.a(2, r7.i), r0));
        u.W(new i(r7));
    }

    public static final /* synthetic */ void H3(CoinHeaderView r0, Animator r1, boolean r2, View r3, int r4, long r5) {
        r0.O3(r1, r2, r3, r4, r5);
    }

    public static final /* synthetic */ YYImageView J3(CoinHeaderView r0) {
        return r0.h;
    }

    public static final /* synthetic */ YYTextView K3(CoinHeaderView r0) {
        return r0.j;
    }

    public static final /* synthetic */ void L3(CoinHeaderView r0, Animator r1) {
        r0.l = r1;
    }

    public static final /* synthetic */ void M3(CoinHeaderView r0, Animator r1) {
        r0.k = r1;
    }

    private final void N3() {
        c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L7;
        com.yy.hiyo.coins.base.g r2 = (com.yy.hiyo.coins.base.g) r1.U(com.yy.hiyo.coins.base.g.class);
        if (r2 == null) goto L7;
        GameCoinStateData r3 = r2.CL();
    L8:
        if (r3 == null) goto L10;
        com.yy.base.event.kvo.a.a(r3, this, "onInitRewardChanged");
        com.yy.base.event.kvo.a.a(r3, this, "onLoginRewardChanged");
        com.yy.base.event.kvo.a.a(r3, this, "onPlayGameCoinsNeedGetChanged");
    L10:
        c0 r4 = ServiceManagerProxy.d();
        if (r4 == null) goto L15;
        com.yy.hiyo.coins.base.g r5 = (com.yy.hiyo.coins.base.g) r4.U(com.yy.hiyo.coins.base.g.class);
        if (r5 == null) goto L15;
        r5.H6(null, false);
    L15:
        c0 r6 = ServiceManagerProxy.d();
        if (r6 == null) goto L21;
        com.yy.hiyo.coins.base.g r0 = (com.yy.hiyo.coins.base.g) r6.U(com.yy.hiyo.coins.base.g.class);
        if (r0 == null) goto L22;
        r0.Rl(null);
        return;
    L22:
        return;
    L21:
        return;
    L7:
        r3 = null;
        goto L8
    }

    private final void O3(final Animator r9, final boolean r10, View r11, final int r12, final long r13) {
        r11.post(new j(r9, this, r13, r12, r10));
    }

    private static final void P3(Animator r3, CoinHeaderView r4, long r5, int r7, boolean r8) {
        Intrinsics.checkNotNullParameter(r3, "$animator");
        Intrinsics.checkNotNullParameter(r4, "this$0");
        r4.k = r3;
        r3.addListener(new b(r4));
        r3.start();
        com.yy.hiyo.gamelist.home.adapter.module.coin.b r6 = com.yy.hiyo.gamelist.home.adapter.module.coin.b.a;
        YYTextView r0 = r4.j;
        if (r0 != null) goto L5;
    L10:
        boolean r1 = false;
    L11:
        r6.e(true, r1);
        r4.S3(r5, r7, null);
        if (r8 == false) goto L17;
        YYTextView r9 = r4.j;
        if (r9 == null) goto L16;
        com.yy.weight.extensions.k.Y(r9);
    L16:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "coinmall_entrance_tips_show"));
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

    private static final void Q3(CoinHeaderView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.N3();
    }

    private static final void R3(CoinHeaderView r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        com.yy.hiyo.gamelist.home.adapter.module.coin.b r0 = com.yy.hiyo.gamelist.home.adapter.module.coin.b.a;
        boolean r2 = false;
        if (r4.k == null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        YYTextView r5 = r4.j;
        if (r5 != null) goto L12;
    L17:
        r0.e(r1, r2);
        return;
    L12:
        if (r5.getVisibility() != 0) goto L14;
        boolean r6 = true;
    L15:
        if (r6 != true) goto L17;
        r2 = true;
        goto L17
    L14:
        r6 = false;
        goto L15
    L5:
        if (r4.l != null) goto L8;
        r1 = false;
        goto L9
    }

    private final void S3(long r6, int r8, Animator.AnimatorListener r9) {
        YYImageView r0 = this.h;
        if (r0 != null) goto L5;
        return;
    L5:
        com.yy.weight.extensions.k.Y(r0);
        this.h.setTranslationX(0.0f);
        float r1 = this.i.getWidth() + w0.d(15.0f);
        ObjectAnimator r2 = ObjectAnimator.ofFloat(this.h, "translationX", new float[]{-r1, r1});
        r2.setDuration(r6);
        r2.setRepeatCount(r8);
        r2.setInterpolator(new DecelerateInterpolator(1.5f));
        if (r9 == null) goto L8;
        r2.addListener(r9);
    L8:
        r2.addListener(new c(this));
        this.l = r2;
        r2.start();
    }

    private final void T3(List<CoinBannerItemData> r8) {
        if (r8.size() > 3) goto L5;
        androidx.constraintlayout.widget.b r9 = new androidx.constraintlayout.widget.b();
        r9.l(this);
        r9.o(this.d.getId(), 6, 0, 6, w0.d(10.0f));
        r9.o(this.d.getId(), 7, 0, 7, w0.d(10.0f));
    L6:
        r9.d(this);
        return;
    L5:
        r9 = new androidx.constraintlayout.widget.b();
        r9.l(this);
        r9.n(this.d.getId(), 6, 0, 6);
        r9.n(this.d.getId(), 7, 0, 7);
        goto L6
    }

    private final void V3() {
        Animator r0 = this.k;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        Animator r1 = this.l;
        if (r1 == null) goto L9;
        r1.cancel();
        return;
    }

    private final void W3() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L7;
        com.yy.hiyo.coins.base.g r1 = (com.yy.hiyo.coins.base.g) r0.U(com.yy.hiyo.coins.base.g.class);
        if (r1 == null) goto L7;
        GameCoinStateData r2 = r1.CL();
    L8:
        if (r2 != null) goto L10;
        return;
    L10:
        if (r2.isInit == true) goto L12;
    L16:
        com.yy.weight.extensions.k.Y(this.f);
        com.yy.weight.extensions.k.E(this.g);
        return;
    L12:
        if (r2.isGotLoginAward == false) goto L16;
        if (r2.playGameCoinsNeedGet > 0) goto L16;
        com.yy.weight.extensions.k.E(this.f);
        com.yy.weight.extensions.k.Y(this.g);
        return;
    L7:
        r2 = null;
        goto L8
    }

    public static /* synthetic */ void r3(CoinHeaderView r0, View r1) {
        B3(r0, r1);
    }

    public static /* synthetic */ void s3(CoinHeaderView r0) {
        Q3(r0);
    }

    public static /* synthetic */ void t3(Animator r0, CoinHeaderView r1, long r2, int r4, boolean r5) {
        P3(r0, r1, r2, r4, r5);
    }

    public static /* synthetic */ void u3(CoinHeaderView r0) {
        R3(r0);
    }

    public static /* synthetic */ void v3(CoinHeaderView r0, View r1) {
        C3(r0, r1);
    }

    public static /* synthetic */ void w3(View r0) {
        z3(r0);
    }

    public static /* synthetic */ void y3(CoinHeaderView r0) {
        D3(r0);
    }

    private static final void z3(View r2) {
        Intrinsics.checkNotNullExpressionValue(r2, "it");
        com.yy.weight.extensions.k.E(r2);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "coinmall_entrance_tips_click"));
    }

    public final void X3(@NotNull List<CoinBannerItemData> r2) {
        Intrinsics.checkNotNullParameter(r2, "coinActivities");
        if (r2.isEmpty() == false) goto L5;
        return;
    L5:
        T3(r2);
        W3();
        this.m.setData(r2);
        this.m.notifyDataSetChanged();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = "isInit", sourceClass = GameCoinStateData.class, thread = 1)
    public final void onInitRewardChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        W3();
    }

    @KvoMethodAnnotation(name = "isGotLoginAward", sourceClass = GameCoinStateData.class, thread = 1)
    public final void onLoginRewardChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        W3();
    }

    @KvoMethodAnnotation(name = "playGameCoinsNeedGet", sourceClass = GameCoinStateData.class, thread = 1)
    public final void onPlayGameCoinsNeedGetChanged(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        W3();
    }
}
