package com.yy.hiyo.gamelist.home.presenter.collect;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.GamePlayInfoDBBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.a1;
import com.yy.base.utils.d1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GamePlayInfo;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import com.yy.hiyo.gamelist.home.adapter.item.BaseGameHolder;
import com.yy.hiyo.gamelist.home.u;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.share.base.q;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.bubble.BubbleLinearLayout;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.bubble.BubbleTextView;
import com.yy.weight.bubble.g;
import com.yy.weight.extensions.k;
import com.yy.weight.image.RoundCornerAnimFixImageView;
import com.yy.yylite.commonbase.hiido.i;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class GameCollectPresenter extends BasePresenter<h> {

    @NotNull
    public static final a o = null;

    @Nullable
    private com.yy.hiyo.gamelist.base.bean.a a;
    private boolean b;
    private boolean c;

    @Nullable
    private g d;

    @Nullable
    private g f;

    @Nullable
    private YYImageView g;

    @Nullable
    private RoundCornerAnimFixImageView h;

    @Nullable
    private CardView i;

    @Nullable
    private AnimatorSet j;

    @Nullable
    private u k;

    @Nullable
    private BaseGameHolder<?> l;
    private boolean m;

    @NotNull
    private final j n;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends AnimatorListenerAdapter {
        final /* synthetic */ GameCollectPresenter a;
        final /* synthetic */ AnimatorSet b;

        b(GameCollectPresenter r1, AnimatorSet r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            RoundCornerAnimFixImageView r4 = GameCollectPresenter.df(this.a);
            com.yy.hiyo.gamelist.base.bean.a r0 = GameCollectPresenter.m775if(this.a);
            if (r0 == null) goto L5;
            String r1 = r0.d();
        L6:
            com.yy.base.imageloader.g.R(r4, r1, R.drawable.icon_default_photo);
            CardView r5 = GameCollectPresenter.ff(this.a);
            if (r5 == null) goto L9;
            k.Y(r5);
        L9:
            this.b.start();
            return;
        L5:
            r1 = null;
            goto L6
        }
    }

    public static final class c extends AnimatorListenerAdapter {
        final /* synthetic */ GameCollectPresenter a;
        final /* synthetic */ AnimatorSet b;

        c(GameCollectPresenter r1, AnimatorSet r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            this.b.start();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            YYImageView r3 = GameCollectPresenter.cf(this.a);
            if (r3 == null) goto L6;
            k.Y(r3);
            return;
        }
    }

    public static final class d extends AnimatorListenerAdapter {
        final /* synthetic */ GameCollectPresenter a;

        d(GameCollectPresenter r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            CardView r3 = GameCollectPresenter.ff(this.a);
            Intrinsics.e(r3);
            r3.setTranslationX(0.0f);
            CardView r4 = GameCollectPresenter.ff(this.a);
            Intrinsics.e(r4);
            r4.setTranslationY(0.0f);
            GameCollectPresenter.bf(this.a);
        }
    }

    public static final class e extends AnimatorListenerAdapter {
        final /* synthetic */ AnimatorSet a;

        e(AnimatorSet r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            this.a.start();
        }
    }

    public static final class f extends RecyclerView.q {
        final /* synthetic */ GameCollectPresenter a;

        f(GameCollectPresenter r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NotNull RecyclerView r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "recyclerView");
            super.onScrollStateChanged(r2, r3);
            if (r3 != 0) goto L5;
            GameCollectPresenter.pf(this.a, true);
        L5:
            BaseGameHolder r4 = GameCollectPresenter.ef(this.a);
            if (r4 == null) goto L15;
            View r5 = r4.itemView;
            if (r5 == null) goto L16;
            GameCollectPresenter r6 = this.a;
            BaseGameHolder r0 = GameCollectPresenter.ef(r6);
            Intrinsics.e(r0);
            if (r0.O() == true) goto L12;
            return;
        L12:
            if (GameCollectPresenter.kf(r6, r5) == false) goto L18;
            BaseGameHolder r7 = GameCollectPresenter.ef(r6);
            Intrinsics.e(r7);
            r7.N();
            GameCollectPresenter.nf(r6, null);
            return;
        L18:
            return;
        L16:
            return;
        }
    }

    static {
        o = new a(null);
    }

    public GameCollectPresenter() {
        this.n = kotlin.k.b(GameCollectPresenter$mMyGameService$2.INSTANCE);
    }

    private final com.yy.hiyo.gamelist.base.service.mygame.a Af() {
        return (com.yy.hiyo.gamelist.base.service.mygame.a) this.n.getValue();
    }

    private final Pair<Integer, Integer> Bf() {
        return new Pair(2, 5);
    }

    private final int Cf(BubbleStyle.ArrowDirection r2) {
        if (r2 != BubbleStyle.ArrowDirection.Down) goto L6;
        return com.scwang.smartrefresh.layout.util.b.b(15.0f);
    L6:
        return -com.scwang.smartrefresh.layout.util.b.b(8.0f);
    }

    private final void Df(View r8) {
        View r1 = r8.findViewById(R.id.ll_collect);
        YYImageView r0 = (YYImageView) r8.findViewById(R.id.iv_collect);
        YYTextView r9 = (YYTextView) r8.findViewById(R.id.tv_collect);
        if (rf() == false) goto L5;
        int r2 = 0;
    L6:
        r1.setVisibility(r2);
        com.yy.hiyo.gamelist.base.service.mygame.a r3 = Af();
        com.yy.hiyo.gamelist.base.bean.a r4 = this.a;
        if (r4 == null) goto L9;
        String r5 = r4.c();
    L11:
        if (r3.rJ(r5) == false) goto L13;
        r0.setImageResource(R.drawable.icon_game_uncollect_btn);
        int r6 = R.string.btn_cancel_collect_game;
    L14:
        r9.setText(x0.k(r6));
        k.k(r1, 0, new GameCollectPresenter$handleBookmarkItem$1(this), 1, null);
        return;
    L13:
        r0.setImageResource(R.drawable.icon_game_collect_btn);
        r6 = R.string.game_list_collect_tutorials_add_to_favorite;
        goto L14
    L9:
        r5 = null;
        goto L11
    L5:
        r2 = 8;
        goto L6
    }

    private final void Ef(View r8) {
        View r1 = r8.findViewById(R.id.ll_top);
        View r9 = r8.findViewById(R.id.topDivider);
        if (sf() == false) goto L5;
        int r0 = 0;
    L6:
        r1.setVisibility(r0);
        r9.setVisibility(r0);
        k.k(r1, 0, new GameCollectPresenter$handleBringToTopItem$1(this), 1, null);
        return;
    L5:
        r0 = 8;
        goto L6
    }

    private final void Ff(View r8) {
        View r1 = r8.findViewById(R.id.ll_share);
        View r9 = r8.findViewById(R.id.bottomDivider);
        if (uf() == false) goto L5;
        int r0 = 0;
    L6:
        r1.setVisibility(r0);
        r9.setVisibility(r0);
        k.k(r1, 0, new GameCollectPresenter$handlePlayWithFriendsItem$1(this), 1, null);
        return;
    L5:
        r0 = 8;
        goto L6
    }

    private final void Gf() {
        if (this.j == null) goto L5;
        return;
    L5:
        if (this.g == null) goto L12;
        CardView r0 = this.i;
        if (r0 == null) goto L13;
        ObjectAnimator r1 = com.yy.base.ani.g.a(r0, View.SCALE_X, new float[]{0.5f, 1.0f});
        r1.setDuration(200);
        ObjectAnimator r2 = com.yy.base.ani.g.a(this.i, View.SCALE_Y, new float[]{0.5f, 1.0f});
        r2.setDuration(200);
        ObjectAnimator r5 = com.yy.base.ani.g.a(this.i, View.ALPHA, new float[]{0.0f, 1.0f});
        r5.setDuration(200);
        AnimatorSet r6 = com.yy.base.ani.f.a();
        r6.setDuration(200);
        r6.setStartDelay(500);
        r6.play(com.yy.base.ani.g.a(this.g, View.ALPHA, new float[]{0.0f, 1.0f}));
        com.yy.base.ani.a.c(r6, this.g, "");
        AnimatorSet r9 = com.yy.base.ani.f.a();
        r9.play(r1).with(r2).with(r5);
        this.j = r9;
        com.yy.base.ani.a.c(r9, this.g, "");
        AnimatorSet r3 = this.j;
        Intrinsics.e(r3);
        r3.addListener(new b(this, r6));
        YYImageView r4 = this.g;
        Intrinsics.e(r4);
        int r7 = r4.getLeft() / 2;
        YYImageView r8 = this.g;
        Intrinsics.e(r8);
        int r10 = r7 + (r8.getRight() / 2);
        CardView r11 = this.i;
        Intrinsics.e(r11);
        int r12 = r10 - (r11.getLeft() / 2);
        CardView r13 = this.i;
        Intrinsics.e(r13);
        int r14 = r12 - (r13.getRight() / 2);
        YYImageView r15 = this.g;
        Intrinsics.e(r15);
        int r16 = r15.getTop() / 2;
        YYImageView r17 = this.g;
        Intrinsics.e(r17);
        int r18 = r16 + (r17.getBottom() / 2);
        CardView r19 = this.i;
        Intrinsics.e(r19);
        int r20 = r18 - (r19.getTop() / 2);
        CardView r21 = this.i;
        Intrinsics.e(r21);
        int r22 = r20 - (r21.getBottom() / 2);
        ObjectAnimator r23 = com.yy.base.ani.g.a(this.i, View.TRANSLATION_X, new float[]{0.0f, r14});
        ObjectAnimator r24 = com.yy.base.ani.g.a(this.i, View.TRANSLATION_Y, new float[]{0.0f, r22});
        ObjectAnimator r25 = com.yy.base.ani.g.a(this.i, View.SCALE_X, new float[]{1.0f, 0.2f});
        ObjectAnimator r26 = com.yy.base.ani.g.a(this.i, View.SCALE_Y, new float[]{1.0f, 0.2f});
        ObjectAnimator r110 = com.yy.base.ani.g.a(this.i, View.ALPHA, new float[]{1.0f, 0.0f});
        AnimatorSet r111 = com.yy.base.ani.f.a();
        r111.setDuration(1000);
        r111.play(r23).with(r24).with(r25).with(r26).with(r110);
        r6.addListener(new c(this, r111));
        com.yy.base.ani.a.c(r111, this.i, "");
        AnimatorSet r27 = com.yy.base.ani.f.a();
        r27.setDuration(200);
        r27.setStartDelay(500);
        r27.play(com.yy.base.ani.g.a(this.g, View.ALPHA, new float[]{1.0f, 0.0f}));
        r27.addListener(new d(this));
        com.yy.base.ani.a.c(r27, this.g, "");
        r111.addListener(new e(r27));
        return;
    L13:
        return;
    }

    private final void If() {
        View r0 = LayoutInflater.from(getMvpContext().getContext()).inflate(R.layout.layout_game_collect_pop, null);
        View r1 = r0.findViewById(R.id.ll_container);
        Intrinsics.checkNotNullExpressionValue(r1, "view.findViewById(R.id.ll_container)");
        BubbleLinearLayout r2 = (BubbleLinearLayout) r1;
        Intrinsics.checkNotNullExpressionValue(r0, "view");
        Sf(r0);
        r2.setFillColor(Color.parseColor("#d9000000"));
        r2.setCornerRadius(w0.d(8.0f));
        g r3 = new g(r0, r2);
        this.d = r3;
        r3.l(false);
    }

    private final boolean Jf(View r3) {
        return !r3.getGlobalVisibleRect(new Rect());
    L6:
        e = move-exception;
        e.printStackTrace();
        return true;
    }

    private final boolean Kf(View r6) {
        Rect r1 = new Rect();     // Catch: Exception -> L11
        if (r6.getGlobalVisibleRect(r1) == true) goto L6;
    L9:
        return true;
    L6:
        if (r1.width() < r6.getMeasuredWidth()) goto L9;
        if (r1.height() < r6.getMeasuredHeight()) goto L9;
        return false;
    L11:
        e = move-exception;
        e.printStackTrace();
        return false;
    }

    private final boolean Lf(final String r7) {
        final Ref$BooleanRef r1 = new Ref$BooleanRef();
        final Pair<Integer, Integer> r2 = Bf();
        final long r3 = ((com.yy.hiyo.game.kvomodule.b) com.yy.appbase.kvomodule.e.i(com.yy.hiyo.game.kvomodule.b.class)).y(r7, GameContextDef$JoinFrom.FROM_HOME.getType());
        ((com.yy.hiyo.game.kvomodule.b) com.yy.appbase.kvomodule.e.i(com.yy.hiyo.game.kvomodule.b.class)).l0(new com.yy.hiyo.gamelist.home.presenter.collect.a(r7), new com.yy.hiyo.gamelist.home.presenter.collect.b(r3, r2, r1));
        return r1.element;
    }

    private static final boolean Mf(String r0, GamePlayInfoDBBean r1) {
        if (r1 == null) goto L4;
        String r2 = r1.c();
    L6:
        return Intrinsics.c(r2, r0);
    L4:
        r2 = null;
        goto L6
    }

    private static final void Nf(long r4, Pair r6, Ref$BooleanRef r7, List r8) {
        Intrinsics.checkNotNullParameter(r6, "$guideConfig");
        Intrinsics.checkNotNullParameter(r7, "$match");
        long r0 = 0;
        if (r8 == null) goto L9;
        Iterator r9 = r8.iterator();
    L6:
        if (r9.hasNext() == false) goto L9;
        r0 = r0 + ((GamePlayInfo) r9.next()).getTotalPlayTime();
    L9:
        if (com.yy.base.g.f == false) goto L11;
        m.l("GameCollectPresenter", "times from home:" + r4 + ", total play time:" + r0, new Object[0]);
    L11:
        long r1 = (r0 / ((long) 1000)) / ((long) 60);
        if (r4 >= ((Number) r6.getFirst()).intValue()) goto L14;
        return;
    L14:
        if (r1 < ((Number) r6.getSecond()).intValue()) goto L19;
        r7.element = true;
        return;
    }

    private static final void Of(GameCollectPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.isDestroyed() == false) goto L5;
        return;
    L5:
        r1.Tf(false);
    }

    private final void Qf() {
        if (this.c == false) goto L5;
        String r0 = "cancel_collect_game_click";
    L6:
        com.yy.hiyo.gamelist.base.bean.a r1 = this.a;
        String r2 = null;
        if (r1 == null) goto L9;
        Integer r3 = Integer.valueOf(r1.b());
    L11:
        if (r3 != null) goto L14;
    L16:
        boolean r4 = true;
        if (r3 == null) goto L23;
        if (r3.intValue() != 1) goto L23;
    L29:
        if (r4 == false) goto L31;
        String r5 = "2";
    L32:
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", r0);
        com.yy.hiyo.gamelist.base.bean.a r7 = this.a;
        if (r7 == null) goto L35;
        r2 = r7.c();
    L35:
        i.O(r6.p("gid", r2).p("page_type", r5));
        return;
    L31:
        r5 = "3";
    L23:
        if (r3 != null) goto L26;
    L28:
        r4 = false;
        goto L29
    L26:
        if (r3.intValue() != 2) goto L28;
    L14:
        if (r3.intValue() != 3) goto L16;
        r5 = "1";
        goto L32
    L9:
        r3 = null;
        goto L11
    L5:
        r0 = "collect_game_click";
        goto L6
    }

    private final void Rf(View r4) {
        if (this.f != null) goto L5;
        View r0 = LayoutInflater.from(getMvpContext().getContext()).inflate(R.layout.layout_collect_guide_pop, null);
        BubbleTextView r1 = (BubbleTextView) r0.findViewById(R.id.tv_content);
        r1.setFillColor(Color.parseColor("#f3ffaf02"));
        r1.setCornerRadius(w0.d(8.0f));
        this.f = new g(r0, r1);
    L5:
        g r2 = this.f;
        Intrinsics.e(r2);
        r2.r(r4, BubbleStyle.ArrowDirection.Down, com.scwang.smartrefresh.layout.util.b.b(9.0f));
    }

    private final void Sf(View r1) {
        Ef(r1);
        Df(r1);
        Ff(r1);
    }

    private final void Tf(boolean r3) {
        List<GamePlayInfoDBBean> r4 = ((com.yy.hiyo.game.kvomodule.b) com.yy.appbase.kvomodule.e.i(com.yy.hiyo.game.kvomodule.b.class)).v();
        if (r4 != null) goto L5;
    L8:
        boolean r0 = true;
    L9:
        if (r0 == true) goto L21;
        Intrinsics.checkNotNullExpressionValue(r4, "playInfos");
        if (r.t0(r4) == null) goto L22;
        GamePlayInfoDBBean r5 = (GamePlayInfoDBBean) r.t0(r4);
        String r1 = r5.c();
        Intrinsics.checkNotNullExpressionValue(r1, "playInfo.gameId");
        if (tf(r1) == true) goto L17;
        return;
    L17:
        if (Lf(r5.c()) == true) goto L19;
        return;
    L19:
        Vf(r5.c());
        return;
    L22:
        return;
    L21:
        return;
    L5:
        if (r4.isEmpty() == true) goto L8;
        r0 = false;
        goto L9
    }

    private final void Vf(String r6) {
        if (r6 == null) goto L7;
        BaseGameHolder<?> r0 = yf(r6);
        if (r0 == null) goto L8;
        m.l("GameCollectPresenter", "find game:" + ((AGameItemData) r0.w()).itemId, new Object[0]);
        d1.u("key_first_collect_for_game" + r6, false);
        this.l = r0;
        r0.U();
        View r1 = r0.itemView;
        Intrinsics.checkNotNullExpressionValue(r1, "itemHolder.itemView");
        Rf(r1);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "collect_game_tips_show").p("gid", r6));
        return;
    L8:
        return;
    }

    private final void Wf() {
        Gf();
        AnimatorSet r0 = this.j;
        if (r0 == null) goto L6;
        r0.start();
        return;
    }

    public static /* synthetic */ void Xe(GameCollectPresenter r0) {
        Of(r0);
    }

    public static /* synthetic */ void Ye(long r0, Pair r2, Ref$BooleanRef r3, List r4) {
        Nf(r0, r2, r3, r4);
    }

    public static /* synthetic */ boolean Ze(String r0, GamePlayInfoDBBean r1) {
        return Mf(r0, r1);
    }

    public static final /* synthetic */ void af(GameCollectPresenter r0, String r1) {
        r0.xf(r1);
    }

    public static final /* synthetic */ void bf(GameCollectPresenter r0) {
        r0.zf();
    }

    public static final /* synthetic */ YYImageView cf(GameCollectPresenter r0) {
        return r0.g;
    }

    public static final /* synthetic */ RoundCornerAnimFixImageView df(GameCollectPresenter r0) {
        return r0.h;
    }

    public static final /* synthetic */ BaseGameHolder ef(GameCollectPresenter r0) {
        return r0.l;
    }

    public static final /* synthetic */ CardView ff(GameCollectPresenter r0) {
        return r0.i;
    }

    public static final /* synthetic */ boolean gf(GameCollectPresenter r0) {
        return r0.c;
    }

    public static final /* synthetic */ com.yy.hiyo.gamelist.base.service.mygame.a hf(GameCollectPresenter r0) {
        return r0.Af();
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    public static final /* synthetic */ com.yy.hiyo.gamelist.base.bean.a m775if(GameCollectPresenter r0) {
        return r0.a;
    }

    public static final /* synthetic */ g jf(GameCollectPresenter r0) {
        return r0.d;
    }

    public static final /* synthetic */ boolean kf(GameCollectPresenter r0, View r1) {
        return r0.Jf(r1);
    }

    public static final /* synthetic */ boolean lf(GameCollectPresenter r0) {
        return r0.b;
    }

    public static final /* synthetic */ void mf(GameCollectPresenter r0) {
        r0.Qf();
    }

    public static final /* synthetic */ void nf(GameCollectPresenter r0, BaseGameHolder r1) {
        r0.l = r1;
    }

    public static final /* synthetic */ void pf(GameCollectPresenter r0, boolean r1) {
        r0.Tf(r1);
    }

    public static final /* synthetic */ void qf(GameCollectPresenter r0) {
        r0.Wf();
    }

    private final boolean rf() {
        com.yy.hiyo.game.service.i r0 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
        if (r0 == null) goto L17;
        com.yy.hiyo.gamelist.base.bean.a r2 = this.a;
        if (r2 == null) goto L7;
        String r3 = r2.c();
    L8:
        GameInfo r1 = r0.getGameInfoByGid(r3);
        if (r1 != null) goto L12;
        return false;
    L12:
        if (GameInfo.isLocalGamePlugin(r1) == false) goto L14;
        return false;
    L14:
        if (r1.getGameMode() == 8) goto L19;
        return true;
    L19:
        return false;
    L7:
        r3 = null;
        goto L8
    L17:
        return false;
    }

    private final boolean sf() {
        com.yy.hiyo.gamelist.base.bean.a r0 = this.a;
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == true) goto L16;
        com.yy.hiyo.gamelist.base.bean.a r2 = this.a;
        if (r2 != null) goto L12;
    L14:
        boolean r3 = false;
    L15:
        if (r3 == true) goto L16;
    L23:
        return false;
    L12:
        if (r2.b() != 3) goto L14;
        r3 = true;
    L16:
        com.yy.hiyo.gamelist.base.service.mygame.a r4 = Af();
        com.yy.hiyo.gamelist.base.bean.a r5 = this.a;
        if (r5 == null) goto L19;
        String r6 = r5.c();
    L21:
        if (r4.rJ(r6) == false) goto L23;
        return true;
    L19:
        r6 = null;
        goto L21
    L5:
        if (r0.b() != 2) goto L7;
        r1 = true;
        goto L8
    }

    private final boolean tf(String r7) {
        boolean r8 = d1.g("key_first_collect_for_game" + r7, true);
        boolean r1 = d1.g("key_first_collect_global", true);
        m.l("GameCollectPresenter", "collectForGame=" + r8 + ", collectGlobal=" + r1, new Object[0]);
        if (r1 == false) goto L6;
        if (r8 == false) goto L6;
        return true;
    L6:
        return false;
    }

    private final boolean uf() {
        com.yy.hiyo.game.service.i r0 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
        if (r0 == null) goto L29;
        com.yy.hiyo.gamelist.base.bean.a r2 = this.a;
        if (r2 == null) goto L7;
        String r3 = r2.c();
    L8:
        GameInfo r1 = r0.getGameInfoByGid(r3);
        if (r1 == null) goto L32;
        com.yy.hiyo.gamelist.base.bean.a r4 = this.a;
        if (r4 != null) goto L14;
    L16:
        boolean r5 = false;
    L17:
        if (r5 == true) goto L26;
        com.yy.hiyo.gamelist.base.bean.a r6 = this.a;
        if (r6 != null) goto L21;
    L23:
        boolean r7 = false;
    L24:
        if (r7 == true) goto L26;
        return false;
    L21:
        if (r6.b() != 2) goto L23;
        r7 = true;
    L26:
        if (r1.getGameMode() == 4) goto L31;
        return true;
    L31:
        return false;
    L14:
        if (r4.b() != 1) goto L16;
        r5 = true;
        goto L17
    L32:
        return false;
    L7:
        r3 = null;
        goto L8
    L29:
        return false;
    }

    private final BubbleStyle.ArrowDirection vf(View r4) {
        int[] r1 = new int[2];
        r4.getLocationInWindow(r1);
        if ((r1[1] + (r4.getHeight() / 2)) <= (a1.f().i() / 2)) goto L6;
        return BubbleStyle.ArrowDirection.Down;
    L6:
        return BubbleStyle.ArrowDirection.Up;
    }

    private final void xf(String r4) {
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.OPEN_SHARE_PANEL;
        r0.obj = new q.a(r4);
        v.r().v(r0);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023801").p("function_id", "2").p("page_id", "13").p("gid", r4));
    }

    private final BaseGameHolder<?> yf(String r11) {
        u r0 = this.k;
        if (r0 == null) goto L5;
        RecyclerView r1 = r0.getRecyclerView();
    L6:
        if (r1 == null) goto L8;
        RecyclerView.m r2 = r1.getLayoutManager();
    L9:
        if (r2 != null) goto L11;
        return null;
    L11:
        RecyclerView.m r3 = r1.getLayoutManager();
        if ((r3 instanceof LinearLayoutManager) == false) goto L14;
        LinearLayoutManager r4 = (LinearLayoutManager) r3;
    L15:
        if (r4 != null) goto L17;
        return null;
    L17:
        int r5 = r4.findFirstVisibleItemPosition();
        int r6 = r4.findLastVisibleItemPosition();
        if (r5 < 0) goto L55;
        if (r6 < 0) goto L55;
        if (r6 < r5) goto L55;
        if (r5 > r6) goto L55;
    L23:
        Object r7 = r1.findViewHolderForAdapterPosition(r5);
        if ((r7 instanceof com.yy.hiyo.gamelist.home.adapter.module.e) == false) goto L26;
        RecyclerView r8 = ((com.yy.hiyo.gamelist.home.adapter.module.e) r7).getRecyclerView();
    L27:
        if (r8 == null) goto L53;
        RecyclerView.m r9 = r8.getLayoutManager();
        if ((r9 instanceof LinearLayoutManager) == false) goto L32;
        LinearLayoutManager r10 = (LinearLayoutManager) r9;
    L33:
        if (r10 == null) goto L34;
        int r12 = r10.findFirstCompletelyVisibleItemPosition();
        int r13 = r10.findLastCompletelyVisibleItemPosition();
        if (r12 < 0) goto L53;
        if (r13 < 0) goto L53;
        if (r13 < r12) goto L53;
        if (r12 > r13) goto L53;
    L41:
        RecyclerView.a0 r14 = r8.findViewHolderForAdapterPosition(r12);
        if ((r14 instanceof BaseGameHolder) == false) goto L51;
        BaseGameHolder<?> r15 = (BaseGameHolder) r14;
        if (Intrinsics.c(((AGameItemData) r15.w()).itemId, r11) == false) goto L51;
        View r16 = r15.itemView;
        Intrinsics.checkNotNullExpressionValue(r16, "itemHolder.itemView");
        if (Kf(r16) == true) goto L51;
        if (r15.V() == false) goto L51;
        return r15;
    L51:
        if (r12 == r13) goto L53;
        r12 = r12 + 1;
        goto L41
    L34:
        return null;
    L32:
        r10 = null;
    L53:
        if (r5 == r6) goto L55;
        r5 = r5 + 1;
        goto L23
    L26:
        r8 = null;
    L55:
        return null;
    L14:
        r4 = null;
        goto L15
    L8:
        r2 = null;
        goto L9
    L5:
        r1 = null;
        goto L6
    }

    private final void zf() {
        this.j = null;
        CardView r0 = this.i;
        if (r0 == null) goto L5;
        r0.clearAnimation();
    L5:
        CardView r1 = this.i;
        if (r1 == null) goto L8;
        k.E(r1);
    L8:
        YYImageView r2 = this.g;
        if (r2 == null) goto L11;
        r2.clearAnimation();
    L11:
        YYImageView r3 = this.g;
        if (r3 == null) goto L15;
        k.E(r3);
        return;
    }

    public final void Hf(@NotNull u r4) {
        Intrinsics.checkNotNullParameter(r4, "homePage");
        this.k = r4;
        View r5 = r4.getGameCollectLayer();
        if ((r5 instanceof YYPlaceHolderView) == false) goto L7;
        YYPlaceHolderView r6 = (YYPlaceHolderView) r5;
        if (r6.f() == true) goto L7;
        View r0 = LayoutInflater.from(r6.getContext()).inflate(R.layout.layout_collect_layer, null);
        this.g = (YYImageView) r0.findViewById(R.id.iv_collect_dest);
        this.h = (RoundCornerAnimFixImageView) r0.findViewById(R.id.riv_game_icon);
        this.i = (CardView) r0.findViewById(R.id.cv_anim);
        Intrinsics.checkNotNullExpressionValue(r0, "view");
        r6.c(r0);
    L7:
        u r7 = this.k;
        Intrinsics.e(r7);
        RecyclerView r8 = r7.getRecyclerView();
        Intrinsics.checkNotNullExpressionValue(r8, "mHomePage!!.recyclerView");
        r8.addOnScrollListener(new f(this));
    }

    public final void Pf() {
        this.k = null;
    }

    public final void Uf(@NotNull com.yy.hiyo.gamelist.base.bean.a r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.PARAM);
        boolean r1 = false;
        if (this.m == false) goto L5;
        this.m = false;
        com.yy.hiyo.gamelist.home.presenter.collect.d.a.a(r5.c());
    L6:
        this.a = r5;
        this.c = Af().rJ(r5.c());
        if (sf() == false) goto L9;
    L12:
        r1 = true;
    L13:
        if (r1 == true) goto L15;
        return;
    L15:
        If();
        View r0 = r5.a();
        if (r0 == null) goto L20;
        BubbleStyle.ArrowDirection r2 = vf(r0);
        g r3 = this.d;
        if (r3 == null) goto L20;
        r3.r(r0, r2, Cf(r2));
    L20:
        r5.e(null);
        return;
    L9:
        if (rf() == true) goto L12;
        if (uf() == false) goto L13;
    L5:
        com.yy.hiyo.gamelist.home.presenter.collect.d.a.b(r5.c());
        goto L6
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        this.b = false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        this.b = true;
        com.yy.base.taskexecutor.u.X(new com.yy.hiyo.gamelist.home.presenter.collect.c(this), 150);
    }

    public final void wf(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "gameId");
        com.yy.hiyo.gamelist.home.presenter.collect.d.a.c(r4);
        BaseGameHolder<?> r5 = yf(r4);
        StringBuilder r0 = new StringBuilder();
        r0.append("collectTutorialsFinish game:");
        if (r5 == null) goto L7;
        AGameItemData r1 = (AGameItemData) r5.w();
        if (r1 == null) goto L7;
        String r2 = r1.itemId;
    L8:
        r0.append(r2);
        m.l("GameCollectPresenter", r0.toString(), new Object[0]);
        if (r5 == null) goto L12;
        r5.U();
        View r6 = r5.itemView;
        Intrinsics.checkNotNullExpressionValue(r6, "itemHolder.itemView");
        Rf(r6);
        return;
    L12:
        return;
    L7:
        r2 = null;
        goto L8
    }
}
