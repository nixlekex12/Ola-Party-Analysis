package com.yy.game.gamemodule.pkgame.gameresult.ui;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.Html;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.kvo.HeadFrameType;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.c1;
import com.yy.base.utils.e0;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.game.gamemodule.pkgame.gameresult.GameResultTipsManager;
import com.yy.game.wight.GameEmotionAnimView;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.emotion.base.emoji.EmojiManager;
import com.yy.hiyo.game.base.BarrageInfo;
import com.yy.hiyo.game.base.bean.GameDef;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.framework.bean.EmojiBean;
import com.yy.hiyo.game.framework.bean.GameCooperationRank;
import com.yy.hiyo.game.framework.bean.GameResultMsgBean;
import com.yy.hiyo.game.service.IGameService;
import com.yy.weight.bubble.BubbleLinearLayout;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes5.dex */
public class m extends BaseResultPager implements com.yy.game.gamemodule.pkgame.gameresult.n {
    YYFrameLayout A;
    YYRelativeLayout B;
    LinearLayout C;
    LinearLayout D;
    BubbleLinearLayout E;
    BubbleLinearLayout F;
    YYTextView G;
    YYTextView H;
    private GameEmotionAnimView I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private GameEmotionAnimView f900J;
    TextView K;
    TextView L;
    TextView M;
    YYTextView N;
    SVGAImageView O;
    SVGAImageView P;
    SVGAImageView Q;
    SVGAImageView R;
    RecycleImageView S;
    YYTextView T;
    SVGAImageView U;
    com.yy.game.gamemodule.pkgame.gameresult.a V;
    View W;
    TextView a0;
    TextView b0;
    TextView c0;
    BubbleLinearLayout d0;
    YYTextView e0;
    private Random f0;
    com.yy.game.gamemodule.pkgame.gameresult.l g;
    private ImageView g0;
    private View h;
    private boolean h0;
    View i;
    private YYLinearLayout i0;
    View j;
    private YYTextView j0;
    YYTextView k;
    private YYImageView k0;
    ViewGroup l;
    private YYTextView l0;
    ViewGroup m;
    private YYFrameLayout m0;
    HeadFrameImageView n;
    private YYTextView n0;
    HeadFrameImageView o;
    RecycleImageView p;
    RecycleImageView q;
    YYTextView r;
    YYTextView s;
    YYTextView t;
    YYTextView u;
    RecycleImageView v;
    RecycleImageView w;
    RecycleImageView x;
    RecycleImageView y;
    RecycleImageView z;

    class a implements Runnable {
        final /* synthetic */ m a;

        a(m r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            int[] r1 = new int[2];
            this.a.o.getLocationInWindow(r1);
            int r2 = w0.d(150.0f);
            int r4 = ((r1[1] + this.a.o.getHeight()) - w0.d(5.0f)) + w0.d(25.0f);
            int r7 = a1.f().m() - ((r1[0] + (this.a.o.getWidth() / 2)) + w0.d(25.0f));
            RelativeLayout.LayoutParams r3 = (RelativeLayout.LayoutParams) this.a.B.getLayoutParams();
            r3.width = r2;
            r3.topMargin = r4;
            r3.rightMargin = r7;
            r3.addRule(11);
            this.a.B.setLayoutParams(r3);
            int[] r5 = new int[2];
            this.a.n.getLocationInWindow(r5);
            int r6 = ((r5[0] + (this.a.n.getWidth() / 2)) - w0.d(15.0f)) * 2;
            int r0 = ((r5[1] + this.a.n.getHeight()) - w0.d(5.0f)) + w0.d(25.0f);
            int r8 = w0.d(15.0f);
            RelativeLayout.LayoutParams r9 = (RelativeLayout.LayoutParams) this.a.A.getLayoutParams();
            r9.width = r6;
            r9.topMargin = r0;
            r9.leftMargin = r8;
            this.a.A.setLayoutParams(r9);
        }
    }

    class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ m a;

        b(m r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r1) {
            m.h0(this.a);
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ m a;

        c(m r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            this.a.O.I();
            this.a.O.setVisibility(8);
        }
    }

    class d implements Runnable {
        final /* synthetic */ m a;

        d(m r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            int[] r1 = new int[2];
            this.a.H.getLocationInWindow(r1);
            int r2 = r1[1] + (this.a.H.getHeight() / 2);
            RelativeLayout.LayoutParams r0 = (RelativeLayout.LayoutParams) this.a.d0.getLayoutParams();
            r0.topMargin = r2;
            r0.rightMargin = w0.d(16.0f);
            r0.addRule(11);
            this.a.d0.setLayoutParams(r0);
        }
    }

    class e implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ m a;

        e(m r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r3) {
            com.yy.base.logger.m.d("GameResultPager", "updateResultBG error:" + r3, new Object[0]);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r3) {
            com.yy.base.logger.m.l("GameResultPager", "updateResultBG onFinished", new Object[0]);
            this.a.Q.A();
        }
    }

    class f implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ int b;
        final /* synthetic */ m c;

        class a implements com.yy.framework.core.ui.svga.a {
            final /* synthetic */ f a;

            a(f r1) {
                this.a = r1;
            }

            @Override // com.yy.framework.core.ui.svga.a
            public void onFailed(Exception r3) {
                com.yy.base.logger.m.d("GameResultPager", "new register err:" + r3, new Object[0]);
            }

            @Override // com.yy.framework.core.ui.svga.a
            public void onFinished(z r5) {
                com.yy.base.logger.m.l("GameResultPager", "updateResultBG new register onFinished", new Object[0]);
                f r0 = this.a;
                if (r0.c.R == null) goto L10;
                if (r5 != null) goto L6;
                return;
            L6:
                if (r0.b != 0) goto L8;
                SVGADynamicEntity r1 = new SVGADynamicEntity();
                TextPaint r2 = new TextPaint();
                r2.setColor(-1);
                r2.setTypeface(Typeface.create(Typeface.SANS_SERIF, 1));
                r2.setTextSize(w0.n(12.0f));
                r1.r(x0.k(R.string.short_tips_first_win), r2, "hint");
                this.a.c.R.setImageDrawable(new com.opensource.svgaplayer.h(r5, r1));
            L8:
                this.a.c.R.A();
                return;
            }
        }

        f(m r1, boolean r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a == false) goto L15;
            SVGAImageView r0 = this.c.R;
            if (r0 == null) goto L16;
            int r1 = this.b;
            if (r1 != 0) goto L10;
            com.yy.hiyo.dyres.inner.d r2 = com.yy.game.a.q;
        L13:
            DyResLoader.a.k(r0, r2, new a(this));
            return;
        L10:
            if (r1 != 1) goto L12;
            r2 = com.yy.game.a.H;
            goto L13
        L12:
            r2 = com.yy.game.a.L;
            goto L13
        L16:
            return;
        }
    }

    class g implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ m a;

        g(m r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r2) {
            com.yy.base.logger.m.e("GameResultPager", r2);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r3) {
            com.yy.base.logger.m.l("GameResultPager", "updateResultBG onFinished", new Object[0]);
            this.a.Q.A();
        }
    }

    class h implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ m a;

        h(m r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r2) {
            com.yy.base.logger.m.e("GameResultPager", r2);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r3) {
            com.yy.base.logger.m.l("GameResultPager", "updateResultBG onFinished", new Object[0]);
            this.a.Q.A();
        }
    }

    class i implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ int b;
        final /* synthetic */ m c;

        class a implements com.yy.framework.core.ui.svga.a {
            final /* synthetic */ i a;

            a(i r1) {
                this.a = r1;
            }

            @Override // com.yy.framework.core.ui.svga.a
            public void onFailed(Exception r3) {
                com.yy.base.logger.m.d("GameResultPager", "newRegisterNotWin err:" + r3, new Object[0]);
            }

            @Override // com.yy.framework.core.ui.svga.a
            public void onFinished(z r5) {
                com.yy.base.logger.m.l("GameResultPager", "updateResultBG new register onFinished", new Object[0]);
                i r0 = this.a;
                if (r0.c.R == null) goto L10;
                if (r5 != null) goto L6;
                return;
            L6:
                if (r0.b != 0) goto L8;
                SVGADynamicEntity r1 = new SVGADynamicEntity();
                TextPaint r2 = new TextPaint();
                r2.setColor(-1);
                r2.setTypeface(Typeface.create(Typeface.SANS_SERIF, 1));
                r2.setTextSize(w0.n(12.0f));
                r1.r(x0.k(R.string.short_tips_first_lost), r2, "hint");
                this.a.c.R.setImageDrawable(new com.opensource.svgaplayer.h(r5, r1));
            L8:
                this.a.c.R.A();
                return;
            }
        }

        i(m r1, boolean r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a == false) goto L15;
            SVGAImageView r0 = this.c.R;
            if (r0 == null) goto L16;
            int r1 = this.b;
            if (r1 != 0) goto L10;
            com.yy.hiyo.dyres.inner.d r2 = com.yy.game.a.p;
        L13:
            DyResLoader.a.k(r0, r2, new a(this));
            return;
        L10:
            if (r1 != 1) goto L12;
            r2 = com.yy.game.a.G;
            goto L13
        L12:
            r2 = com.yy.game.a.K;
            goto L13
        L16:
            return;
        }
    }

    class j implements Animator.AnimatorListener {
        final /* synthetic */ m a;

        j(m r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            this.a.K.setText(x0.k(R.string.joingame));
            this.a.K.setBackgroundResource(R.drawable.green_round_3);
            this.a.K.setScaleX(1.0f);
            this.a.K.setScaleY(1.0f);
            this.a.K.setAlpha(1.0f);
            this.a.L.setVisibility(8);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r1) {
        }
    }

    class k implements View.OnClickListener {
        final /* synthetic */ m a;

        k(m r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r5) {
            if (com.yy.appbase.util.v.c("game_result_click_both", 500) == true) goto L6;
            return;
        L6:
            if (m.f0(this.a) == false) goto L8;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023779").p("function_id", "play_again_pop_click"));
        L8:
            this.a.n0();
            this.a.g.PH(!x0.k(R.string.joingame).equals(this.a.K.getText().toString()));
            String r6 = this.a.g.K2().getExtendValue("mpl_id", "").toString();
            if (p1.G(r6) == false) goto L12;
            com.yy.game.gamemodule.activity.mpl.k.a.a(this.a.g.K2().getGameInfo().gid, r6, 1, 2);
            return;
        }
    }

    class l implements Runnable {
        final /* synthetic */ m a;

        l(m r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            String r0 = GameResultTipsManager.Instance.getPlayAgainTips();
            if (TextUtils.isEmpty(r0) == true) goto L12;
            m r1 = this.a;
            if (r1.K != null) goto L7;
            return;
        L7:
            if (r1.g.E8() == false) goto L10;
            this.a.U2();
            return;
        L10:
            m.g0(this.a, true);
            this.a.K.setText(r0);
            this.a.K1();
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.game.gamemodule.pkgame.gameresult.ui.m$m, reason: collision with other inner class name */
    class C0905m implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ m a;

        C0905m(m r1) {
            this.a = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator r1) {
            this.a.E.requestLayout();
        }
    }

    class n implements Runnable {
        final /* synthetic */ m a;

        class a implements ValueAnimator.AnimatorUpdateListener {
            final /* synthetic */ n a;

            a(n r1) {
                this.a = r1;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator r1) {
                this.a.a.F.invalidate();
            }
        }

        n(m r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.E.getHeight() <= 0) goto L5;
            int r0 = this.a.E.getHeight();
        L6:
            ObjectAnimator r1 = com.yy.base.ani.g.b(this.a.F, "translationY", new float[]{0.0f, r0});
            ObjectAnimator r2 = com.yy.base.ani.g.b(this.a.F, "alpha", new float[]{1.0f, 0.3f});
            AnimatorSet r3 = com.yy.base.ani.f.a();
            com.yy.base.ani.a.c(r3, this.a, "");
            r3.setDuration(300);
            r3.playTogether(new Animator[]{r1, r2});
            r1.addUpdateListener(new a(this));
            r3.start();
            return;
        L5:
            r0 = w0.d(40.0f);
            goto L6
        }
    }

    class o implements View.OnClickListener {
        final /* synthetic */ m a;

        o(m r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (this.a.g.E8() == false) goto L6;
            this.a.g.xh();
            return;
        L6:
            this.a.g.BK();
            this.a.g.i2("more_game");
        }
    }

    class p implements View.OnClickListener {
        final /* synthetic */ m a;

        p(m r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            if (com.yy.appbase.util.v.c("game_result_click_both", 500) == true) goto L5;
            return;
        L5:
            com.yy.game.gamemodule.pkgame.gameresult.l r4 = this.a.g;
            if (r4 == null) goto L9;
            r4.vB();
            return;
        }
    }

    class q implements View.OnClickListener {
        final /* synthetic */ m a;

        q(m r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            this.a.g.BK();
            if (this.a.g.getResult() != null) goto L5;
            return;
        L5:
            if (this.a.g.xa() == null) goto L9;
            this.a.g.i2("tap_to_contine");
            return;
        }
    }

    class r implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ m a;

        r(m r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r1) {
        }
    }

    class s implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ m b;

        s(m r1, View r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Rect r0 = new Rect();
            this.a.setEnabled(true);
            this.a.getHitRect(r0);
            r0.top = this.a.getTop() + w0.d(20.0f);
            r0.bottom = this.a.getBottom() + w0.d(20.0f);
            r0.left = this.a.getLeft() + w0.d(20.0f);
            r0.right = this.a.getRight() + w0.d(20.0f);
            TouchDelegate r1 = new TouchDelegate(r0, this.a);
            if (View.class.isInstance(this.a.getParent()) == false) goto L6;
            ((View) this.a.getParent()).setTouchDelegate(r1);
            return;
        }
    }

    class t implements View.OnClickListener {
        final /* synthetic */ m a;

        t(m r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.g.C0();
        }
    }

    class u implements View.OnClickListener {
        final /* synthetic */ m a;

        u(m r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r4) {
            m r5 = this.a;
            if (r5.g == null) goto L7;
            Object r6 = r5.o.getTag();
            if ((r6 instanceof UserInfoKS) == false) goto L7;
            this.a.g.l0(((UserInfoKS) r6).uid);
        L7:
            StatisContent r7 = new StatisContent();
            r7.h("act", "hagoperf");
            r7.f("ifield", 1);
            r7.h("sfield", com.yy.base.guid.a.a().a());
            r7.h("perftype", "r_head_click");
            com.yy.yylite.commonbase.hiido.i.M(r7);
        }
    }

    class v implements Runnable {
        final /* synthetic */ m a;

        v(m r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.Z(com.yy.game.a.A, true);
        }
    }

    public m(Context r2, com.yy.game.gamemodule.pkgame.gameresult.l r3) {
        super(r2);
        this.V = new com.yy.game.gamemodule.pkgame.gameresult.a();
        this.h0 = false;
        this.g = r3;
        createView(r2);
    }

    static /* synthetic */ boolean f0(m r0) {
        return r0.h0;
    }

    static /* synthetic */ boolean g0(m r0, boolean r1) {
        r0.h0 = r1;
        return r1;
    }

    static /* synthetic */ void h0(m r0) {
        r0.t0();
    }

    private boolean i0() {
        BubbleLinearLayout r0 = this.E;
        if (r0 == null) goto L7;
        if (r0.getVisibility() != 0) goto L7;
    L8:
        return true;
    L7:
        if (Y() == true) goto L8;
        return false;
    }

    private void j0() {
        if (this.W != null) goto L8;
        ViewStub r0 = (ViewStub) findViewById(R.id.viewstub_streak_win_area);
        if (r0 == null) goto L9;
        this.W = r0.inflate().findViewById(R.id.streak_win_area);
        this.T = (YYTextView) this.h.findViewById(R.id.tv_coin_tips);
        this.a0 = (TextView) this.W.findViewById(R.id.streak_count);
        this.b0 = (TextView) this.W.findViewById(R.id.streak_text);
        return;
    L9:
        return;
    }

    private void k0(View r3) {
        ((View) r3.getParent()).post(new s(this, r3));
    }

    private String m0(String r2, int r3) {
        if ("force_exit".equals(r2) == false) goto L9;
        if (r3 != 0) goto L6;
        int r4 = R.string.short_tips_game_exit_by_initiative_one;
    L15:
        return x0.k(r4);
    L6:
        r4 = R.string.short_tips_game_exit_by_initiative_two;
        goto L15
    L9:
        if ("escape".equals(r2) == false) goto L13;
        if (r3 != 0) goto L12;
        r4 = R.string.short_tips_game_exit_by_passive_one;
        goto L15
    L12:
        r4 = R.string.short_tips_game_exit_by_passive_two;
        goto L15
    L13:
        return "";
    }

    private boolean q0() {
        BubbleLinearLayout r0 = this.d0;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.getVisibility() != 0) goto L7;
        return true;
    }

    private void r0(boolean r2, int r3) {
        com.yy.base.taskexecutor.u.X(new i(this, r2, r3), 1000);
    }

    private void t0() {
        SVGAImageView r0 = this.O;
        if (r0 == null) goto L6;
        r0.A();
        this.O.setOnClickListener(new c(this));
        return;
    }

    private void u0() {
        ObjectAnimator r0 = com.yy.base.ani.g.b(this.E, "scaleX", new float[]{0.0f, 1.3f, 1.0f});
        ObjectAnimator r1 = com.yy.base.ani.g.b(this.E, "scaleY", new float[]{0.0f, 1.3f, 1.0f});
        AnimatorSet r2 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r2, this, "");
        r2.setDuration(500);
        r2.playTogether(new Animator[]{r0, r1});
        r2.setInterpolator(new AccelerateDecelerateInterpolator());
        r0.addUpdateListener(new C0905m(this));
        r2.start();
    }

    private void v0() {
        this.E.post(new n(this));
    }

    private void w0() {
        post(new d(this));
    }

    private void x0() {
        post(new a(this));
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void B1(String r3) {
        if (p1.E(r3) == false) goto L6;
        return;
    L6:
        if (this.d0 != null) goto L8;
        return;
    L8:
        if (this.e0 != null) goto L10;
        return;
    L10:
        if (i0() == false) goto L12;
        return;
    L12:
        if (this.f0 != null) goto L14;
        this.f0 = new Random();
    L14:
        String r4 = m0(r3, this.f0.nextInt(2));
        if (p1.E(r4) == false) goto L17;
        return;
    L17:
        this.d0.setArrowTo(this.H);
        this.e0.setText(r4);
        this.d0.setVisibility(0);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ boolean C2() {
        return com.yy.game.gamemodule.pkgame.gameresult.m.d(this);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void D1(int r1) {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void E1() {
        this.O.setVisibility(0);
        DyResLoader.a.k(this.O, com.yy.game.a.z, new b(this));
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void F1(UserInfoKS r1, UserInfoKS r2, UserInfoKS r3, UserInfoKS r4) {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void G1(boolean r2) {
        if (r2 == false) goto L5;
        this.C.setVisibility(8);
        this.D.setVisibility(8);
        return;
    L5:
        this.E.setVisibility(8);
        this.F.setVisibility(8);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void J1(boolean r2) {
        Z(com.yy.game.a.D, false);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void K1() {
        ImageView r0 = this.g0;
        if (r0 == null) goto L5;
        r0.setVisibility(0);
    L5:
        c0(this.K, this.g0);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void L1(String r13, com.yy.hiyo.game.coins.a r14) {
        if (r14 == null) goto L5;
        j0();
        this.V.c(this.U, this.T, this.a0, this.b0, this.W, r13, r14.c(), r14.a(), r14.b());
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void M1() {
        TextView r0 = this.M;
        if (r0 == null) goto L6;
        r0.setVisibility(8);
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void M2(EmojiBean r1, int r2) {
        if (r2 != 0) goto L6;
        GameEmotionAnimView r3 = this.I;
        if (r3 == null) goto L10;
    L8:
        r3.qc(r1);
        return;
    L10:
        return;
    L6:
        r3 = this.f900J;
        if (r3 != null) goto L8;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void R0(int r1) {
        com.yy.game.gamemodule.pkgame.gameresult.m.l(this, r1);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void R1() {
        TextView r0 = this.K;
        if (r0 == null) goto L6;
        r0.setEnabled(false);
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void R2(long r1) {
        com.yy.game.gamemodule.pkgame.gameresult.m.g(this, r1);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void S0() {
        com.yy.base.taskexecutor.u.X(new v(this), 300);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void U2() {
        if (e0.j() == false) goto L5;
        this.K.setTextSize(2, 15.0f);
    L6:
        this.M.setTextSize(2, 18.0f);
        this.K.setText(x0.k(R.string.game_result_play_with_real_people));
        this.K.setBackgroundResource(R.drawable.red_round_3_selector);
        this.M.setText(x0.k(R.string.game_result_practice_again));
        return;
    L5:
        this.K.setTextSize(2, 18.0f);
        goto L6
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void W0() {
        if (q0() == false) goto L5;
        return;
    L5:
        b0(this.z);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void X0(GameInfo r1, List r2) {
        com.yy.game.gamemodule.pkgame.gameresult.m.o(this, r1, r2);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void Y0(UserInfoKS r5, UserInfoKS r6) {
        this.G.setText(r5.nick);
        this.H.setText(r6.nick);
        com.yy.base.imageloader.g.R(this.n.getCircleImageView(), r5.avatar + x1.s(75), com.yy.appbase.ui.utils.b.a(r5.sex));
        com.yy.base.imageloader.g.R(this.o.getCircleImageView(), r6.avatar + x1.s(75), com.yy.appbase.ui.utils.b.a(r6.sex));
        this.n.setTag(r5);
        this.o.setTag(r6);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void Z0() {
        com.yy.base.taskexecutor.u.X(new l(this), 500);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void a3(UserInfoKS r1) {
        com.yy.game.gamemodule.pkgame.gameresult.m.m(this, r1);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void c1(ViewGroup r1) {
        r1.addView(this);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void c3(int r3) {
        HeadFrameImageView r0 = this.o;
        if (r0 == null) goto L6;
        r0.setHeadFrame(this.g.A(r3));
        return;
    }

    public void createView(Context r10) {
        View r11 = View.inflate(r10, R.layout.game_result_layout, null);
        this.h = r11;
        SVGAImageView r12 = (SVGAImageView) r11.findViewById(R.id.svg_coin_success);
        this.U = r12;
        SVGAImageView.FillMode r0 = SVGAImageView.FillMode.Forward;
        r12.setFillMode(r0);
        this.U.setClearsAfterStop(false);
        this.h.setPadding(0, x0.d(R.dimen.ver_game_result_top_padding), 0, 0);
        addView(this.h, new ViewGroup.LayoutParams(-1, -1));
        if (this.i != null) goto L5;
        this.i = this.g.sm();
    L5:
        View r13 = this.i;
        if (r13 != null) goto L8;
    L10:
        this.i = this.g.sm();
        RelativeLayout.LayoutParams r14 = new RelativeLayout.LayoutParams(-2, -2);
        r14.addRule(12);
        r14.addRule(14);
        r14.setMargins(0, 0, 0, x0.d(R.dimen.game_express_bottom));
        this.K = (TextView) this.h.findViewById(R.id.btn_join);
        this.L = (TextView) this.h.findViewById(R.id.btn_join_tmp);
        TextView r5 = this.K;
        FontUtils.FontType r6 = FontUtils.FontType.WenYueXinQingNianTi;
        r5.setTypeface(FontUtils.b(r6));
        this.K.setStateListAnimator(x0.j(R.animator.result_btn_selector));
        this.K.setOnClickListener(new k(this));
        TextView r7 = (TextView) this.h.findViewById(R.id.btn_change_op);
        this.M = r7;
        r7.setText(x0.k(R.string.more_game));
        this.M.setStateListAnimator(x0.j(R.animator.result_btn_selector));
        this.M.setOnClickListener(new o(this));
        this.M.setTypeface(FontUtils.b(r6));
        YYTextView r8 = (YYTextView) this.h.findViewById(R.id.btn_match_other);
        this.N = r8;
        r8.setStateListAnimator(x0.j(R.animator.result_btn_selector));
        this.N.setOnClickListener(new p(this));
        this.N.setTypeface(FontUtils.b(r6));
        addView(this.i, r14);
        this.j = this.g.gc();
        RelativeLayout.LayoutParams r15 = new RelativeLayout.LayoutParams(-1, -2);
        r15.addRule(10);
        r15.setMargins(0, x0.d(R.dimen.ver_game_result_top_padding), 0, 0);
        addView(this.j, r15);
        YYTextView r16 = (YYTextView) this.h.findViewById(R.id.tv_score);
        this.k = r16;
        FontUtils.FontType r2 = FontUtils.FontType.DINMittelschriftAlternate;
        r16.setTypeface(FontUtils.b(r2));
        this.Q = (SVGAImageView) this.h.findViewById(R.id.svg_back);
        SVGAImageView r17 = (SVGAImageView) this.h.findViewById(R.id.svga_new_result);
        this.R = r17;
        r17.setClearsAfterStop(false);
        this.S = (RecycleImageView) this.h.findViewById(R.id.img_back);
        this.O = (SVGAImageView) this.h.findViewById(R.id.svg_like);
        this.P = (SVGAImageView) this.h.findViewById(R.id.svg_like_success);
        this.Q.setFillMode(r0);
        this.Q.setClearsAfterStop(false);
        this.B = (YYRelativeLayout) findViewById(R.id.fl_im_other_container);
        this.A = (YYFrameLayout) findViewById(R.id.fl_im_my_container);
        this.r = (YYTextView) this.B.findViewById(R.id.game_result_im1_tv);
        this.s = (YYTextView) this.B.findViewById(R.id.game_result_im2_tv);
        this.t = (YYTextView) this.A.findViewById(R.id.game_result_im1_tv);
        this.u = (YYTextView) this.A.findViewById(R.id.game_result_im2_tv);
        this.v = (RecycleImageView) this.B.findViewById(R.id.game_img);
        this.x = (RecycleImageView) this.B.findViewById(R.id.game_img_2);
        this.w = (RecycleImageView) this.A.findViewById(R.id.game_img);
        this.E = (BubbleLinearLayout) this.B.findViewById(R.id.msg_layout_1);
        this.F = (BubbleLinearLayout) this.B.findViewById(R.id.msg_layout_2);
        this.C = (LinearLayout) this.A.findViewById(R.id.msg_layout_1);
        this.D = (LinearLayout) this.A.findViewById(R.id.msg_layout_2);
        this.g0 = (ImageView) findViewById(R.id.iv_game_result_light);
        this.c0 = (TextView) findViewById(R.id.tv_continue);
        BubbleLinearLayout r18 = (BubbleLinearLayout) findViewById(R.id.fl_user_leave_tip_container);
        this.d0 = r18;
        this.e0 = (YYTextView) r18.findViewById(R.id.user_leave_tip_text);
        this.m0 = (YYFrameLayout) this.h.findViewById(R.id.btn_change_op_layout);
        this.k.setTypeface(FontUtils.b(r2));
        this.c0.setTypeface(FontUtils.b(r6));
        this.c0.setOnClickListener(new q(this));
        this.c0.setVisibility(8);
        o0();
        p0();
        com.yy.base.event.kvo.a.a(((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p0(), this, "onMyHeadFrameTypeUpdate");
        DyResLoader.a.k(this.P, com.yy.game.a.r, new r(this));
        return;
    L8:
        if ((r13.getParent() instanceof ViewGroup) == false) goto L10;
        ((ViewGroup) this.i.getParent()).removeView(this.i);
        goto L10
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void d1() {
        d0();
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void e1(int r3, int r4) {
        this.k.setText(r3 + " : " + r4);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.BaseResultPager
    public View getOtherBtnLikeView() {
        return this.z;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.BaseResultPager, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ boolean h2(String r1) {
        return com.yy.game.gamemodule.pkgame.gameresult.m.e(this, r1);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void k1(boolean r2) {
        YYFrameLayout r0 = this.m0;
        if (r2 == false) goto L5;
        int r3 = 8;
    L6:
        r0.setVisibility(r3);
        return;
    L5:
        r3 = 0;
        goto L6
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void l1(int r3) {
        if (this.g.E8() == false) goto L6;
        this.M.setVisibility(0);
        this.c0.setVisibility(8);
        return;
    L6:
        IGameService.GAME_FROM.FROM_MATCH.value();
        this.M.setVisibility(0);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void m2(GameDef.PKGameInviteStatus r8) {
        this.K.setEnabled(true);
        if (this.g.E8() == false) goto L6;
        U2();
        return;
    L6:
        this.K.setTextSize(2, 20.0f);
        this.M.setTextSize(2, 20.0f);
        if (r8 != GameDef.PKGameInviteStatus.JOIN_GAME) goto L10;
        this.L.setText(x0.k(R.string.joingame));
        this.L.setBackgroundResource(R.drawable.green_round_3);
        this.L.setVisibility(0);
        ObjectAnimator r9 = com.yy.base.ani.g.b(this.L, "alpha", new float[]{0.0f, 1.0f});
        ObjectAnimator r0 = com.yy.base.ani.g.b(this.K, "alpha", new float[]{1.0f, 0.0f});
        ObjectAnimator r2 = com.yy.base.ani.g.b(this.L, "scaleY", new float[]{0.8f, 1.0f});
        ObjectAnimator r3 = com.yy.base.ani.g.b(this.K, "scaleY", new float[]{1.0f, 0.8f});
        ObjectAnimator r4 = com.yy.base.ani.g.b(this.L, "scaleX", new float[]{0.8f, 1.0f});
        ObjectAnimator r1 = com.yy.base.ani.g.b(this.K, "scaleX", new float[]{1.0f, 0.8f});
        AnimatorSet r5 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r5, this, "");
        r5.play(r9).with(r0).with(r2).with(r3).with(r4).with(r1);
        r5.setDuration(150);
        r5.addListener(new j(this));
        r5.start();
        return;
    L10:
        if (r8 != GameDef.PKGameInviteStatus.JOIN_OTHER_GAME) goto L13;
        com.yy.base.logger.m.o();
        this.K.setText(x0.k(R.string.joingame));
        this.K.setBackgroundResource(R.drawable.green_round_3);
        return;
    L13:
        if (r8 != GameDef.PKGameInviteStatus.PLAY_AGAIN) goto L17;
        this.K.setText(x0.k(R.string.play_again));
        TextView r10 = this.K;
        int r6 = R.drawable.red_round_3_selector;
    L15:
        r10.setBackgroundResource(r6);
        return;
    L17:
        if (r8 != GameDef.PKGameInviteStatus.WAIT_OPPOENT) goto L22;
        d0();
        this.K.setEnabled(false);
        this.K.setText(x0.k(R.string.wait_for_oppent));
        r10 = this.K;
        r6 = R.drawable.gary_round_3;
        goto L15
    }

    public void n0() {
        BubbleLinearLayout r0 = this.d0;
        if (r0 == null) goto L6;
        r0.setVisibility(8);
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void n3(boolean r1, String r2, List r3) {
        com.yy.game.gamemodule.pkgame.gameresult.m.n(this, r1, r2, r3);
    }

    public void o0() {
        View r0 = this.h;
        if (r0 == null) goto L6;
        ViewGroup r1 = (ViewGroup) r0.findViewById(R.id.layout_mine);
        this.l = r1;
        this.G = (YYTextView) r1.findViewById(R.id.tv_user_name);
        this.n = (HeadFrameImageView) this.l.findViewById(R.id.img_avtor);
        this.y = (RecycleImageView) this.l.findViewById(R.id.img_like);
        this.p = (RecycleImageView) this.l.findViewById(R.id.img_sex);
        this.I = (GameEmotionAnimView) this.l.findViewById(R.id.emotion);
        this.y.setVisibility(8);
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void o1() {
        com.yy.game.gamemodule.pkgame.gameresult.m.f(this);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void onHidden() {
        U();
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
        if (r1 == false) goto L6;
        x0();
        w0();
        return;
    }

    @KvoMethodAnnotation(name = "headFrameType", sourceClass = HeadFrameType.class)
    public void onMyHeadFrameTypeUpdate(com.yy.base.event.kvo.b r5) {
        HeadFrameImageView r0 = this.n;
        if (r0 == null) goto L6;
        r0.setHeadFrame(this.g.A((int) ((HeadFrameType) r5.t()).headFrameType));
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void onShow() {
    }

    public void p0() {
        View r0 = this.h;
        if (r0 == null) goto L6;
        ViewGroup r1 = (ViewGroup) r0.findViewById(R.id.layout_other);
        this.m = r1;
        this.H = (YYTextView) r1.findViewById(R.id.tv_user_name);
        this.o = (HeadFrameImageView) this.m.findViewById(R.id.img_avtor);
        this.n0 = (YYTextView) this.m.findViewById(R.id.tv_left);
        RecycleImageView r2 = (RecycleImageView) this.m.findViewById(R.id.iv_btn_like);
        this.z = r2;
        r2.setVisibility(0);
        this.q = (RecycleImageView) this.m.findViewById(R.id.img_sex);
        this.f900J = (GameEmotionAnimView) this.m.findViewById(R.id.emotion);
        this.z.setOnClickListener(new t(this));
        this.o.setOnClickListener(new u(this));
        k0(this.z);
        this.E.setArrowTo(this.H);
        this.F.setArrowTo(this.H);
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void p1(LinkedList<GameResultMsgBean> r9) {
        if (r9 != null) goto L4;
        return;
    L4:
        if (r9.size() <= 0) goto L48;
        U();
        n0();
        if (r9.size() != 1) goto L22;
        this.F.setVisibility(8);
        GameResultMsgBean r10 = r9.get(0);
        if (p1.G(r10.b()) == false) goto L11;
        this.v.setVisibility(0);
        com.yy.base.imageloader.g.Q(this.v, r10.b());
    L13:
        if (TextUtils.isEmpty(r10.b()) == false) goto L15;
        YYTextView r0 = this.r;
        CharSequence r1 = EmojiManager.INSTANCE.getExpressionString(r10.a().toString());
    L16:
        r0.setText(r1);
        u0();
        this.E.setVisibility(0);
        int r11 = r10.a().length();
        RelativeLayout.LayoutParams r2 = (RelativeLayout.LayoutParams) this.E.getLayoutParams();
        if (r11 >= 5) goto L19;
        r2.rightMargin = 0;
    L20:
        this.E.setLayoutParams(r2);
        return;
    L19:
        r2.rightMargin = -w0.d(40.0f);
        goto L20
    L15:
        r0 = this.r;
        r1 = r10.a();
        goto L16
    L11:
        this.v.setVisibility(8);
        goto L13
    L22:
        if (r9.size() != 2) goto L47;
        this.B.setVisibility(0);
        GameResultMsgBean r3 = r9.get(1);
        if (p1.G(r3.b()) == false) goto L26;
        this.v.setVisibility(0);
        com.yy.base.imageloader.g.Q(this.v, r3.b());
    L28:
        if (TextUtils.isEmpty(r3.b()) == false) goto L30;
        YYTextView r4 = this.r;
        CharSequence r6 = EmojiManager.INSTANCE.getExpressionString(r3.a().toString());
    L31:
        r4.setText(r6);
        RelativeLayout.LayoutParams r5 = (RelativeLayout.LayoutParams) this.E.getLayoutParams();
        if (r3.a().length() >= 5) goto L34;
        r5.rightMargin = 0;
    L35:
        this.E.setLayoutParams(r5);
        RelativeLayout.LayoutParams r7 = (RelativeLayout.LayoutParams) this.F.getLayoutParams();
        if (r9.get(0).a().length() >= 5) goto L38;
        r7.rightMargin = 0;
    L39:
        this.F.setLayoutParams(r7);
        if (TextUtils.isEmpty(r9.get(0).b()) == false) goto L42;
        this.x.setVisibility(8);
        this.s.setText(EmojiManager.INSTANCE.getExpressionString(r9.get(0).a().toString()));
    L43:
        this.E.setVisibility(0);
        this.F.setVisibility(0);
        u0();
        v0();
        return;
    L42:
        this.x.setVisibility(0);
        this.s.setText(r9.get(0).a());
        com.yy.base.imageloader.g.Q(this.x, r9.get(0).b());
        goto L43
    L38:
        r7.rightMargin = -w0.d(40.0f);
        goto L39
    L34:
        r5.rightMargin = -w0.d(40.0f);
        goto L35
    L30:
        r4 = this.r;
        r6 = r3.a();
        goto L31
    L26:
        this.v.setVisibility(8);
        goto L28
    L47:
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void r1(boolean r2) {
        YYTextView r0 = this.n0;
        if (r2 == false) goto L5;
        int r3 = 0;
    L6:
        r0.setVisibility(r3);
        return;
    L5:
        r3 = 8;
        goto L6
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public CharSequence s1(GameDef.PKGameInviteStatus r2, String r3) {
        if (r2 != GameDef.PKGameInviteStatus.JOIN_GAME) goto L7;
        return x0.k(R.string.letplayagain);
    L7:
        if (r2 != GameDef.PKGameInviteStatus.JOIN_OTHER_GAME) goto L11;
        return Html.fromHtml("<font color=\"#ffffff\">" + x0.k(R.string.play_antnother) + "</font> <font color=\"#fff000\">" + r3 + "</font>");
    L11:
        if (r2 != GameDef.PKGameInviteStatus.PLAY_AGAIN) goto L14;
        return null;
    L14:
        if (r2 == GameDef.PKGameInviteStatus.WAIT_OPPOENT) goto L16;
        return null;
    L16:
        return x0.k(R.string.ready);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void setPlayAgainEnable(boolean r2) {
        this.K.setEnabled(r2);
        this.L.setEnabled(r2);
        if (r2 == true) goto L6;
        this.K.setBackgroundResource(R.drawable.shape_bg_btn_play_again_disable);
        this.L.setBackgroundResource(R.drawable.shape_bg_btn_play_again_disable);
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void u2(int r4, int r5, int r6) {
        this.i0 = (YYLinearLayout) this.h.findViewById(R.id.ll_mpl_energy);
        this.j0 = (YYTextView) this.h.findViewById(R.id.tv_mpl_energy);
        this.l0 = (YYTextView) this.h.findViewById(R.id.tv_mpl_win_or_lose);
        this.k0 = (YYImageView) this.h.findViewById(R.id.iv_mpl_energy);
        this.i0.setVisibility(0);
        this.j0.setVisibility(0);
        this.j0.setText("x" + r6);
        if (r5 != 2) goto L5;
        this.k0.setImageResource(R.drawable.ico_mpl_rupee);
    L5:
        if (r4 != 0) goto L7;
        this.l0.setText("WON");
    L8:
        M1();
        return;
    L7:
        this.i0.setVisibility(8);
        goto L8
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void v1(BarrageInfo r1) {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void v2(GameCooperationRank r1) {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void w1(int r1) {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void x1(GameDef.GameResult r9, boolean r10, int r11) {
        int r0 = this.g.a2();
        if (r9 != GameDef.GameResult.GAME_WIN) goto L12;
        if (c1.a() == false) goto L7;
        this.Q.setVisibility(0);
        DyResLoader.a.k(this.Q, com.yy.game.a.I, new e(this));
        com.yy.base.taskexecutor.u.X(new f(this, r10, r11), 1000);
    L8:
        if (r0 < 1) goto L29;
        if (r10 == true) goto L30;
        j0();
        this.V.d();
        this.W.setBackgroundResource(R.drawable.streak_win_bk);
        this.a0.setVisibility(0);
        this.a0.setText(String.valueOf(r0 + 1));
        this.b0.setText(R.string.winning_streak);
        return;
    L30:
        return;
    L29:
        return;
    L7:
        this.S.setVisibility(0);
        com.yy.base.imageloader.g.P(this.S, R.drawable.game_win);
        goto L8
    L12:
        if (r9 != GameDef.GameResult.GAME_LOSE) goto L21;
        if (c1.a() == false) goto L16;
        this.Q.setVisibility(0);
        DyResLoader.a.k(this.Q, com.yy.game.a.n, new g(this));
        r0(r10, r11);
    L17:
        if (r0 <= 1) goto L32;
        if (r10 == true) goto L33;
    L19:
        j0();
        this.V.d();
        this.W.setBackgroundResource(R.drawable.streak_lose_bk);
        this.a0.setVisibility(8);
        this.b0.setText(R.string.losing_streak);
        return;
    L33:
        return;
    L32:
        return;
    L16:
        this.S.setVisibility(0);
        com.yy.base.imageloader.g.P(this.S, R.drawable.game_lose);
        goto L17
    L21:
        if (r9 != GameDef.GameResult.GAME_DRAW) goto L35;
        com.yy.base.logger.m.o();
        if (c1.a() == false) goto L25;
        this.Q.setVisibility(0);
        DyResLoader.a.k(this.Q, com.yy.game.a.j, new h(this));
        r0(r10, r11);
    L26:
        if (r10 == true) goto L36;
        if (r0 > 1) goto L19;
        return;
    L36:
        return;
    L25:
        this.S.setVisibility(0);
        com.yy.base.imageloader.g.P(this.S, R.drawable.game_tie);
        goto L26
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void y0(int r1) {
        com.yy.game.gamemodule.pkgame.gameresult.m.j(this, r1);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ boolean y1() {
        return com.yy.game.gamemodule.pkgame.gameresult.m.c(this);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void z2(LinkedList<GameResultMsgBean> r5) {
        if (r5.size() != 1) goto L6;
        this.D.setVisibility(8);
        GameResultMsgBean r6 = r5.get(0);
        this.t.setText(EmojiManager.INSTANCE.getExpressionString(r6.a().toString()));
        u0();
        this.C.setVisibility(0);
        return;
    L6:
        if (r5.size() != 2) goto L10;
        this.A.setVisibility(0);
        GameResultMsgBean r0 = r5.get(1);
        YYTextView r1 = this.t;
        EmojiManager r3 = EmojiManager.INSTANCE;
        r1.setText(r3.getExpressionString(r0.a().toString()));
        this.u.setText(r3.getExpressionString(r5.get(0).a().toString()));
        this.C.setVisibility(0);
        this.D.setVisibility(0);
        u0();
        v0();
        return;
    }
}
