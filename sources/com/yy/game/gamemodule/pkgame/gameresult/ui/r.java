package com.yy.game.gamemodule.pkgame.gameresult.ui;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.text.Html;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.core.widget.TextViewCompat;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.c1;
import com.yy.base.utils.d1;
import com.yy.base.utils.e0;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.game.gamemodule.pkgame.gameresult.GameResultTipsManager;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.emotion.base.emoji.EmojiManager;
import com.yy.hiyo.game.base.BarrageInfo;
import com.yy.hiyo.game.base.DR;
import com.yy.hiyo.game.base.GameResultBean;
import com.yy.hiyo.game.base.bean.GameDef;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.framework.bean.EmojiBean;
import com.yy.hiyo.game.framework.bean.GameCooperationRank;
import com.yy.hiyo.game.framework.bean.GameResultMsgBean;
import com.yy.hiyo.game.service.IGameService;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.bubble.BubbleFrameLayout;
import com.yy.weight.bubble.BubbleLinearLayout;
import com.yy.weight.bubble.RelativePos;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class r extends BaseResultPager implements com.yy.game.gamemodule.pkgame.gameresult.n, com.yy.game.gamemodule.pkgame.gameresult.k {
    TextView A;
    TextView B;
    TextView C;
    YYTextView D;
    SVGAImageView E;
    SVGAImageView F;
    SVGAImageView G;
    protected RecycleImageView H;
    YYTextView I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    SVGAImageView f901J;
    SVGAImageView K;
    com.yy.game.gamemodule.pkgame.gameresult.a L;
    GameResultAvatarView M;
    protected GameResultAvatarView N;
    View O;
    TextView P;
    TextView Q;
    TextView R;
    private RecycleImageView S;
    BubbleLinearLayout T;
    YYTextView U;
    private Random V;
    private ImageView W;
    boolean a0;
    private boolean b0;
    protected GameInfo c0;
    private ViewFlipper d0;
    private Long e0;
    private YYLinearLayout f0;
    protected boolean g;
    private YYTextView g0;
    com.yy.game.gamemodule.pkgame.gameresult.l h;
    private YYImageView h0;
    protected View i;
    private YYTextView i0;
    protected RecycleImageView j;
    private YYFrameLayout j0;
    protected View k;
    private YYFrameLayout k0;
    protected View l;
    protected YYImageView l0;
    View m;
    private LinearLayout.LayoutParams m0;
    YYTextView n;
    private com.yy.weight.bubble.g n0;
    YYTextView o;
    protected YYLinearLayout o0;
    YYTextView p;
    protected boolean p0;
    YYTextView q;
    protected View q0;
    RecycleImageView r;
    private boolean r0;
    RecycleImageView s;
    RecycleImageView t;
    YYFrameLayout u;
    YYRelativeLayout v;
    LinearLayout w;
    LinearLayout x;
    BubbleLinearLayout y;
    BubbleLinearLayout z;

    class a implements Runnable {
        final /* synthetic */ r a;

        a(r r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            int[] r1 = new int[2];
            this.a.N.Y(r1);
            int r2 = w0.d(150.0f);
            int r4 = ((r1[1] + this.a.N.getHeadHeight()) - w0.d(5.0f)) + w0.d(25.0f);
            int r7 = a1.f().m() - ((r1[0] + (this.a.N.getHeadWidth() / 2)) + w0.d(25.0f));
            RelativeLayout.LayoutParams r3 = (RelativeLayout.LayoutParams) this.a.v.getLayoutParams();
            r3.width = r2;
            r3.topMargin = r4;
            r3.rightMargin = r7;
            r3.addRule(11);
            this.a.v.setLayoutParams(r3);
            int[] r5 = new int[2];
            this.a.M.Y(r5);
            int r6 = ((r5[0] + (this.a.M.getHeadWidth() / 2)) - w0.d(15.0f)) * 2;
            int r0 = ((r5[1] + this.a.M.getHeadHeight()) - w0.d(5.0f)) + w0.d(25.0f);
            int r8 = w0.d(15.0f);
            RelativeLayout.LayoutParams r9 = (RelativeLayout.LayoutParams) this.a.u.getLayoutParams();
            r9.width = r6;
            r9.topMargin = r0;
            r9.leftMargin = r8;
            this.a.u.setLayoutParams(r9);
        }
    }

    class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ r a;

        b(r r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r1) {
            r.r0(this.a);
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ r a;

        c(r r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            this.a.E.I();
            this.a.E.setVisibility(8);
        }
    }

    class d implements Runnable {
        final /* synthetic */ r a;

        d(r r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            int[] r1 = new int[2];
            this.a.N.Z(r1);
            int r2 = r1[1] + (this.a.N.getNameHeight() / 2);
            RelativeLayout.LayoutParams r0 = (RelativeLayout.LayoutParams) this.a.T.getLayoutParams();
            r0.topMargin = r2;
            r0.rightMargin = w0.d(16.0f);
            r0.addRule(11);
            this.a.T.setLayoutParams(r0);
        }
    }

    class e implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ int b;
        final /* synthetic */ r c;

        class a implements com.yy.framework.core.ui.svga.a {
            final /* synthetic */ e a;

            a(e r1) {
                this.a = r1;
            }

            @Override // com.yy.framework.core.ui.svga.a
            public void onFailed(Exception r3) {
                com.yy.base.logger.m.d("GameResultPagerNew", "new register err:" + r3, new Object[0]);
            }

            @Override // com.yy.framework.core.ui.svga.a
            public void onFinished(z r5) {
                com.yy.base.logger.m.l("GameResultPagerNew", "updateResultBG new register onFinished", new Object[0]);
                e r0 = this.a;
                if (r0.c.G == null) goto L10;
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
                this.a.c.G.setImageDrawable(new com.opensource.svgaplayer.h(r5, r1));
            L8:
                this.a.c.G.A();
                return;
            }
        }

        e(r r1, boolean r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a == false) goto L15;
            SVGAImageView r0 = this.c.G;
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

    class f implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ int b;
        final /* synthetic */ r c;

        class a implements com.yy.framework.core.ui.svga.a {
            final /* synthetic */ f a;

            a(f r1) {
                this.a = r1;
            }

            @Override // com.yy.framework.core.ui.svga.a
            public void onFailed(Exception r3) {
                com.yy.base.logger.m.d("GameResultPagerNew", "newRegisterNotWin err:" + r3, new Object[0]);
            }

            @Override // com.yy.framework.core.ui.svga.a
            public void onFinished(z r5) {
                com.yy.base.logger.m.l("GameResultPagerNew", "updateResultBG new register onFinished", new Object[0]);
                f r0 = this.a;
                if (r0.c.G == null) goto L10;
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
                this.a.c.G.setImageDrawable(new com.opensource.svgaplayer.h(r5, r1));
            L8:
                this.a.c.G.A();
                return;
            }
        }

        f(r r1, boolean r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a == false) goto L15;
            SVGAImageView r0 = this.c.G;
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

    class g implements Animator.AnimatorListener {
        final /* synthetic */ r a;

        g(r r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            this.a.A.setText(x0.k(R.string.joingame));
            this.a.A.setBackgroundResource(R.drawable.green_round_3);
            this.a.A.setScaleX(1.0f);
            this.a.A.setScaleY(1.0f);
            this.a.A.setAlpha(1.0f);
            this.a.B.setVisibility(8);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r1) {
        }
    }

    class h implements Runnable {
        final /* synthetic */ r a;

        h(r r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            String r0 = GameResultTipsManager.Instance.getPlayAgainTips();
            if (TextUtils.isEmpty(r0) == true) goto L12;
            r r1 = this.a;
            if (r1.A != null) goto L7;
            return;
        L7:
            if (r1.h.E8() == false) goto L10;
            this.a.U2();
            return;
        L10:
            r.k0(this.a, true);
            this.a.A.setText(r0);
            this.a.K1();
            return;
        }
    }

    class i implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ r a;

        class a implements com.opensource.svgaplayer.e {
            final /* synthetic */ i a;

            a(i r1) {
                this.a = r1;
            }

            @Override // com.opensource.svgaplayer.e
            public void b(int r1, double r2) {
                if (r1 != 56) goto L8;
                r r3 = this.a.a;
                if (r3.a0 == true) goto L9;
                r3.a0 = true;
                r3.M.n0(true);
                this.a.a.N.n0(false);
                return;
            L9:
                return;
            }

            @Override // com.opensource.svgaplayer.e
            public void d() {
            }

            @Override // com.opensource.svgaplayer.e
            public void onFinished() {
            }

            @Override // com.opensource.svgaplayer.e
            public void onPause() {
            }
        }

        i(r r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r2) {
            SVGAImageView r3 = this.a.K;
            if (r3 == null) goto L6;
            r3.A();
            ((com.yy.hiyo.game.service.e) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.e.class)).play("coinEnterPool");
            r r4 = this.a;
            r4.a0 = false;
            r4.K.setCallback(new a(this));
            return;
        }
    }

    class j implements View.OnClickListener {
        final /* synthetic */ r a;

        j(r r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r5) {
            if (com.yy.appbase.util.v.c("game_result_click_both", 500) == true) goto L6;
            return;
        L6:
            if (r.j0(this.a) == false) goto L8;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023779").p("function_id", "play_again_pop_click"));
        L8:
            this.a.E0();
            this.a.h.PH(!x0.k(R.string.joingame).equals(this.a.A.getText().toString()));
            String r6 = this.a.h.K2().getExtendValue("mpl_id", "").toString();
            if (p1.G(r6) == false) goto L12;
            com.yy.game.gamemodule.activity.mpl.k.a.a(this.a.h.K2().getGameInfo().gid, r6, 1, 2);
            return;
        }
    }

    class k implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ r a;

        k(r r1) {
            this.a = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator r1) {
            BubbleLinearLayout r2 = this.a.y;
            if (r2 == null) goto L6;
            r2.requestLayout();
            return;
        }
    }

    class l implements Runnable {
        final /* synthetic */ r a;

        class a implements ValueAnimator.AnimatorUpdateListener {
            final /* synthetic */ l a;

            a(l r1) {
                this.a = r1;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator r1) {
                this.a.a.z.invalidate();
            }
        }

        l(r r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.y.getHeight() <= 0) goto L5;
            int r0 = this.a.y.getHeight();
        L6:
            ObjectAnimator r1 = com.yy.base.ani.g.b(this.a.z, "translationY", new float[]{0.0f, r0});
            ObjectAnimator r2 = com.yy.base.ani.g.b(this.a.z, "alpha", new float[]{1.0f, 0.3f});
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

    class m implements Animation.AnimationListener {
        int a;
        final int b;
        final /* synthetic */ r c;

        m(r r1) {
            this.c = r1;
            this.b = 1;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation r2) {
            com.yy.base.logger.m.o();
            if (this.a < 1) goto L5;
            r.p0(this.c).stopFlipping();
        L5:
            this.a++;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation r1) {
        }
    }

    class n implements Runnable {
        final /* synthetic */ r a;

        class a implements Animation.AnimationListener {
            final /* synthetic */ AlphaAnimation a;
            final /* synthetic */ n b;

            a(n r1, AlphaAnimation r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation r2) {
                r.q0(this.b.a).startAnimation(this.a);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation r1) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation r2) {
                r.q0(this.b.a).setVisibility(0);
            }
        }

        class b implements Animation.AnimationListener {
            final /* synthetic */ n a;

            b(n r1) {
                this.a = r1;
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation r2) {
                r.q0(this.a.a).setVisibility(8);
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation r1) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation r1) {
            }
        }

        n(r r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            AlphaAnimation r0 = new AlphaAnimation(1.0f, 0.0f);
            ScaleAnimation r1 = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1.0f, 1.0f);
            r0.setDuration(4000);
            r0.setFillAfter(true);
            r1.setDuration(500);
            r1.setAnimationListener(new a(this, r0));
            r0.setAnimationListener(new b(this));
            r.q0(this.a).startAnimation(r1);
        }
    }

    class o implements View.OnClickListener {
        final /* synthetic */ boolean a;
        final /* synthetic */ r b;

        o(r r1, boolean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            r r3 = this.b;
            boolean r0 = r3.g;
            com.yy.game.gamemodule.pkgame.gameresult.l r4 = r3.h;
            if (r0 == false) goto L6;
        L4:
            r4.vB();
            return;
        L6:
            if (r4.E8() == false) goto L10;
            this.b.h.xh();
            return;
        L10:
            if (this.a == false) goto L12;
            r4 = this.b.h;
            goto L4
        L12:
            this.b.h.i2("more_game");
            this.b.h.BK();
        }
    }

    class p implements View.OnClickListener {
        final /* synthetic */ r a;

        p(r r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            if (com.yy.appbase.util.v.c("game_result_click_both", 500) == true) goto L5;
            return;
        L5:
            com.yy.game.gamemodule.pkgame.gameresult.l r4 = this.a.h;
            if (r4 == null) goto L9;
            r4.vB();
            return;
        }
    }

    class q implements View.OnClickListener {
        final /* synthetic */ r a;

        q(r r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            this.a.h.BK();
            if (this.a.h.getResult() != null) goto L5;
            return;
        L5:
            if (this.a.h.xa() == null) goto L9;
            this.a.h.i2("tap_to_contine");
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.game.gamemodule.pkgame.gameresult.ui.r$r, reason: collision with other inner class name */
    class C0906r implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ r a;

        C0906r(r r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r1) {
        }
    }

    class s implements com.yy.hiyo.dyres.api.b {
        final /* synthetic */ r a;

        s(r r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void a(@NotNull String r3) {
            if (com.yy.base.utils.r.e(r3) == true) goto L10;
            Bitmap r4 = com.yy.base.imageloader.o.c(r3, com.yy.base.imageloader.d.b(), false);
            if (r4 != null) goto L8;
            com.yy.base.logger.m.l("GameResultPagerNew", "DyResLoader.game_result_avatar bitmap is null", new Object[0]);
            return;
        L8:
            this.a.setTopBg(r4);
            return;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void onFailed(@NotNull String r3) {
            com.yy.base.logger.m.d("GameResultPagerNew", r3, new Object[0]);
        }
    }

    class t implements com.yy.hiyo.dyres.api.b {
        final /* synthetic */ r a;

        t(r r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void a(@NotNull String r3) {
            if (com.yy.base.utils.r.e(r3) == true) goto L10;
            Bitmap r4 = com.yy.base.imageloader.o.c(r3, com.yy.base.imageloader.d.b(), false);
            if (r4 != null) goto L8;
            com.yy.base.logger.m.l("GameResultPagerNew", "DyResLoader.bg_game_coins_result bitmap is null", new Object[0]);
            return;
        L8:
            BitmapDrawable r0 = new BitmapDrawable(r4);
            this.a.i.setBackgroundDrawable(r0);
            return;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void onFailed(@NotNull String r3) {
            com.yy.base.logger.m.d("GameResultPagerNew", r3, new Object[0]);
        }
    }

    class u implements Runnable {
        final /* synthetic */ r a;

        u(r r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            r r0 = this.a;
            r0.Z(r.m0(r0), true);
        }
    }

    class v extends com.yy.appbase.callback.g {
        final /* synthetic */ r a;

        v(r r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void b(int r3, double r4) {
            if (r4 >= 0.6d) goto L10;
            r r5 = this.a;
            if (r5.f == false) goto L7;
            return;
        L7:
            if (r.o0(r5) == null) goto L12;
            double r0 = (((double) com.yy.appbase.f.x) * r4) + ((double) com.yy.appbase.f.B);
            r.o0(this.a).setMarginStart((int) (-r0));
            r.n0(this.a).setLayoutParams(r.o0(this.a));
            return;
        L12:
            return;
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void onFinished() {
            int r1 = 8;
            this.a.d.setVisibility(8);
            if (this.a.getOtherBtnLikeView() == null) goto L13;
            this.a.getOtherBtnLikeView().setEnabled(this.a.f);
            r r0 = this.a;
            YYImageView r2 = r0.l0;
            if (r0.f == false) goto L7;
            int r3 = 0;
        L8:
            r0.t1(r2, r3);
            YYFrameLayout r4 = r.n0(this.a);
            if (this.a.f == false) goto L11;
            r1 = 0;
        L11:
            r4.setVisibility(r1);
            return;
        L7:
            r3 = 8;
            goto L8
        }
    }

    public r(Context r2, com.yy.game.gamemodule.pkgame.gameresult.l r3, GameInfo r4) {
        super(r2);
        this.L = new com.yy.game.gamemodule.pkgame.gameresult.a();
        this.a0 = false;
        this.b0 = false;
        this.p0 = false;
        this.r0 = true;
        this.h = r3;
        this.c0 = r4;
        if (r4 == null) goto L5;
        this.g = r4.isGoldGame();
    L5:
        createView(r2);
    }

    private void B0() {
        com.yy.weight.bubble.g r0 = this.n0;
        if (r0 == null) goto L6;
        r0.dismiss();
        return;
    }

    private void H0() {
        final View r0 = findViewById(R.id.pk_tools_holder);
        if ((r0 instanceof YYPlaceHolderView) == true) goto L6;
        com.yy.base.logger.m.d("GameResultPagerNew", "initPkToolsBar not support", new Object[0]);
        C1();
        return;
    L6:
        ((com.yy.game.gamemodule.pkgame.tools.b) ServiceManagerProxy.d().U(com.yy.game.gamemodule.pkgame.tools.b.class)).AH((YYPlaceHolderView) r0, new com.yy.game.gamemodule.pkgame.gameresult.ui.q(this, r0));
    }

    private void H1() {
        com.yy.base.logger.m.l("GameResultPagerNew", "showPopWindow", new Object[0]);
        RelativePos r1 = new RelativePos(0, 0);
        r1.i(2);
        this.n0.s(this.N.getFollowView(), r1, 0, 0);
    }

    private void I0() {
        View r0 = View.inflate(getContext(), R.layout.top_bubble_layout, null);
        BubbleFrameLayout r1 = (BubbleFrameLayout) r0.findViewById(R.id.pop_container);
        r1.setFillColor(getContext().getResources().getColor(R.color.color_00d672));
        r1.setCornerRadius(w0.d(3.0f));
        com.yy.weight.bubble.g r2 = new com.yy.weight.bubble.g(r0, r1);
        this.n0 = r2;
        r2.k(5000);
        this.n0.m(false);
    }

    private boolean J0() {
        if (com.yy.appbase.abtest.newab.a.f.equals(com.yy.appbase.abtest.newab.d.B.getTest()) == true) goto L5;
    L7:
        return false;
    L5:
        if (d1.g("key_game_result_follow_guide", true) == false) goto L7;
        return true;
    }

    private boolean K0() {
        BubbleLinearLayout r0 = this.T;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.getVisibility() != 0) goto L7;
        return true;
    }

    private /* synthetic */ void L0(View r1) {
        C0();
    }

    private /* synthetic */ Unit M0(View r4) {
        com.yy.base.logger.m.l("GameResultPagerNew", "showReceiveToolsAtResult hide, show emoji bar", new Object[0]);
        r4.setVisibility(8);
        C1();
        return null;
    }

    private /* synthetic */ void N0() {
        if (this.N.getFollowView().getVisibility() == 0) goto L5;
        return;
    L5:
        if (this.r0 == true) goto L7;
        return;
    L7:
        H1();
        d1.u("key_game_result_follow_guide", false);
    }

    private /* synthetic */ void O0() {
        this.E.setVisibility(0);
        DyResLoader.a.k(this.E, com.yy.game.a.z, new b(this));
    }

    private void O1() {
        ObjectAnimator r0 = com.yy.base.ani.g.b(this.y, "scaleX", new float[]{0.0f, 1.3f, 1.0f});
        ObjectAnimator r1 = com.yy.base.ani.g.b(this.y, "scaleY", new float[]{0.0f, 1.3f, 1.0f});
        AnimatorSet r2 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r2, this, "");
        r2.setDuration(500);
        r2.playTogether(new Animator[]{r0, r1});
        r2.setInterpolator(new AccelerateDecelerateInterpolator());
        r0.addUpdateListener(new k(this));
        r2.start();
    }

    private void P0(boolean r2, int r3) {
        com.yy.base.taskexecutor.u.X(new f(this, r2, r3), 1000);
    }

    private void P1() {
        this.y.post(new l(this));
    }

    private void Q0() {
        SVGAImageView r0 = this.E;
        if (r0 == null) goto L6;
        r0.A();
        this.E.setOnClickListener(new c(this));
        return;
    }

    private void Q1() {
        post(new d(this));
    }

    private void U0() {
    }

    public static /* synthetic */ Unit f0(r r0, View r1) {
        return r0.M0(r1);
    }

    public static /* synthetic */ void g0(r r0) {
        r0.O0();
    }

    private com.yy.hiyo.dyres.inner.d getLikeGuideResource() {
        if (com.yy.appbase.abtest.newab.a.f.equals(com.yy.appbase.abtest.newab.d.B.getTest()) == false) goto L7;
        return com.yy.game.a.B;
    L7:
        return com.yy.game.a.A;
    }

    private com.yy.hiyo.dyres.inner.d getLikeResource() {
        if (com.yy.appbase.abtest.newab.a.f.equals(com.yy.appbase.abtest.newab.d.B.getTest()) == false) goto L7;
        return com.yy.game.a.C;
    L7:
        return com.yy.game.a.D;
    }

    public static /* synthetic */ void h0(r r0) {
        r0.N0();
    }

    public static /* synthetic */ void i0(r r0, View r1) {
        r0.L0(r1);
    }

    static /* synthetic */ boolean j0(r r0) {
        return r0.b0;
    }

    static /* synthetic */ boolean k0(r r0, boolean r1) {
        r0.b0 = r1;
        return r1;
    }

    static /* synthetic */ com.yy.hiyo.dyres.inner.d m0(r r0) {
        return r0.getLikeGuideResource();
    }

    static /* synthetic */ YYFrameLayout n0(r r0) {
        return r0.k0;
    }

    static /* synthetic */ LinearLayout.LayoutParams o0(r r0) {
        return r0.m0;
    }

    static /* synthetic */ ViewFlipper p0(r r0) {
        return r0.d0;
    }

    static /* synthetic */ YYLinearLayout q0(r r0) {
        return r0.f0;
    }

    static /* synthetic */ void r0(r r0) {
        r0.Q0();
    }

    private void t0(LinearLayout r4) {
        LinearLayout.LayoutParams r0 = new LinearLayout.LayoutParams(-2, -2);
        r0.setMargins(0, 0, 0, com.yy.appbase.f.r);
        r4.addView(this.l, r0);
    }

    private void v0(Context r7, LinearLayout r8) {
        this.k0 = new YYFrameLayout(r7);
        int r1 = com.yy.appbase.f.i;
        int r2 = com.yy.appbase.f.n;
        LinearLayout.LayoutParams r0 = new LinearLayout.LayoutParams(r1, r2);
        this.m0 = r0;
        int r3 = com.yy.appbase.f.B;
        r0.setMargins(-r3, 0, 0, r3);
        this.k0.setLayoutParams(this.m0);
        YYImageView r4 = new YYImageView(r7);
        this.l0 = r4;
        r4.setImageResource(R.drawable.icon_game_result_like);
        LinearLayout.LayoutParams r9 = new LinearLayout.LayoutParams(r1, r2);
        this.k0.addView(this.l0, r9);
        this.l0.setOnClickListener(new com.yy.game.gamemodule.pkgame.gameresult.ui.p(this));
        r8.addView(this.k0, this.m0);
        com.yy.game.gamemodule.pkgame.gameresult.l r10 = this.h;
        if (r10 == null) goto L6;
        r10.i2("like_show");
        return;
    }

    private boolean w0() {
        BubbleLinearLayout r0 = this.y;
        if (r0 == null) goto L7;
        if (r0.getVisibility() != 0) goto L7;
    L8:
        return true;
    L7:
        if (Y() == true) goto L8;
        return false;
    }

    private void x0() {
        if (this.O != null) goto L8;
        ViewStub r0 = (ViewStub) findViewById(R.id.viewstub_streak_win_area);
        if (r0 == null) goto L9;
        this.O = r0.inflate().findViewById(R.id.streak_win_area);
        this.I = (YYTextView) this.i.findViewById(R.id.tv_coin_tips);
        this.P = (TextView) this.O.findViewById(R.id.streak_count);
        this.Q = (TextView) this.O.findViewById(R.id.streak_text);
        return;
    L9:
        return;
    }

    private String z0(String r2, int r3) {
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

    protected void A0() {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void B1(String r3) {
        if (p1.E(r3) == false) goto L6;
        return;
    L6:
        if (this.T != null) goto L8;
        return;
    L8:
        if (this.U != null) goto L10;
        return;
    L10:
        if (w0() == false) goto L12;
        return;
    L12:
        if (this.V != null) goto L14;
        this.V = new Random();
    L14:
        String r4 = z0(r3, this.V.nextInt(2));
        if (p1.E(r4) == false) goto L17;
        return;
    L17:
        this.T.setArrowTo(this.N.getNameView());
        this.U.setText(r4);
        this.T.setVisibility(0);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.k
    public void C0() {
        this.h.C0();
    }

    protected void C1() {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ boolean C2() {
        return com.yy.game.gamemodule.pkgame.gameresult.m.d(this);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void D1(int r1) {
    }

    public void E0() {
        BubbleLinearLayout r0 = this.T;
        if (r0 == null) goto L6;
        r0.setVisibility(8);
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void E1() {
        if (J0() == false) goto L5;
        int r0 = 6000;
    L6:
        com.yy.base.taskexecutor.u.X(new com.yy.game.gamemodule.pkgame.gameresult.ui.o(this), r0);
        return;
    L5:
        r0 = 0;
        goto L6
    }

    public void F0() {
        this.M.setGameLikeVisibility(8);
        this.M.setAvatarEnable(false);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void F1(UserInfoKS r1, UserInfoKS r2, UserInfoKS r3, UserInfoKS r4) {
    }

    public void G0() {
        this.N.setGameLikeVisibility(0);
        this.N.X();
        this.y.setArrowTo(this.N.getNameView());
        this.z.setArrowTo(this.N.getNameView());
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void G1(boolean r2) {
        if (r2 == false) goto L5;
        this.w.setVisibility(8);
        this.x.setVisibility(8);
        return;
    L5:
        this.y.setVisibility(8);
        this.z.setVisibility(8);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.k
    public void I1(long r2) {
        com.yy.game.gamemodule.pkgame.gameresult.l r0 = this.h;
        if (r0 == null) goto L6;
        r0.I1(r2);
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void J1(boolean r2) {
        Z(getLikeResource(), false);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void K1() {
        ImageView r0 = this.W;
        if (r0 == null) goto L5;
        r0.setVisibility(0);
    L5:
        c0(this.A, this.W);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void L1(String r6, com.yy.hiyo.game.coins.a r7) {
        if (r7 == null) goto L17;
        x0();
        V0();
        int r1 = (int) (r7.b() - r7.a());
        int r0 = (int) r7.b();
        this.M.k0(r1, r0, (int) r7.a(), true);
        if (r7.e() == null) goto L9;
        if (r7.e().get(this.e0) == null) goto L9;
        int r2 = r7.e().get(this.e0).balance.intValue();
        int r3 = (int) (((long) r2) + r7.a());
        this.N.k0(r3, r2, (int) r7.a(), false);
    L9:
        if (r7.a() != 0) goto L13;
        this.M.m0(r6);
        return;
    L13:
        if (r7.a() >= 0) goto L15;
        this.K.setRotationY(180.0f);
    L15:
        DyResLoader.a.k(this.K, com.yy.game.a.x, new i(this));
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void M1() {
        TextView r0 = this.C;
        if (r0 == null) goto L6;
        r0.setVisibility(8);
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void M2(EmojiBean r1, int r2) {
        if (r2 != 0) goto L4;
        GameResultAvatarView r3 = this.M;
    L5:
        r3.h0(r1);
        return;
    L4:
        r3 = this.N;
        goto L5
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void R0(int r1) {
        com.yy.game.gamemodule.pkgame.gameresult.m.l(this, r1);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void R1() {
        TextView r0 = this.A;
        if (r0 == null) goto L6;
        r0.setEnabled(false);
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void R2(long r1) {
        com.yy.game.gamemodule.pkgame.gameresult.m.g(this, r1);
    }

    public void S0() {
        com.yy.base.taskexecutor.u.X(new u(this), 300);
    }

    public void S1() {
        post(new a(this));
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void U2() {
        if (e0.j() == false) goto L5;
        this.A.setTextSize(2, 15.0f);
    L6:
        this.C.setTextSize(2, 18.0f);
        this.A.setText(x0.k(R.string.game_result_play_with_real_people));
        this.A.setBackgroundResource(R.drawable.red_round_3_selector);
        this.C.setText(x0.k(R.string.game_result_practice_again));
        return;
    L5:
        this.A.setTextSize(2, 18.0f);
        goto L6
    }

    protected void V0() {
        RecycleImageView r0 = this.j;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.k != null) goto L7;
        return;
    L7:
        if (this.G == null) goto L22;
        RelativeLayout.LayoutParams r1 = (RelativeLayout.LayoutParams) r0.getLayoutParams();
        RelativeLayout.LayoutParams r2 = (RelativeLayout.LayoutParams) this.k.getLayoutParams();
        r1.topMargin = (int) (((double) (a1.f().e() - w0.d(234.0f))) * 0.15d);
        if (this.g == false) goto L13;
        return;
    L13:
        if (this.O == null) goto L15;
    L17:
        r1.height = w0.d(270.0f);
        float r3 = 41.0f;
    L18:
        r2.topMargin = w0.d(r3);
        this.k.setLayoutParams(r2);
        this.j.setLayoutParams(r1);
        return;
    L15:
        if (this.G.getVisibility() == 0) goto L17;
        r1.height = w0.d(235.0f);
        r3 = 5.0f;
        goto L18
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void W0() {
        if (K0() == false) goto L6;
        return;
    L6:
        if (this.g == false) goto L9;
        return;
    L9:
        if (com.yy.appbase.abtest.newab.a.f.equals(com.yy.appbase.abtest.newab.d.B.getTest()) == false) goto L11;
        return;
    L11:
        b0(this.N.getGameLikeView());
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.BaseResultPager
    protected void X() {
        if (com.yy.appbase.abtest.newab.a.f.equals(com.yy.appbase.abtest.newab.d.B.getTest()) == true) goto L5;
        super.X();
        return;
    L5:
        if (this.d == null) goto L7;
        return;
    L7:
        if (this.k0 == null) goto L12;
        YYSvgaImageView r0 = new YYSvgaImageView(getContext());
        this.d = r0;
        this.k0.addView(r0, new RelativeLayout.LayoutParams(com.yy.appbase.f.i, com.yy.appbase.f.n));
        this.d.setCallback(new v(this));
        this.d.setLoops(1);
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void X0(GameInfo r1, List r2) {
        com.yy.game.gamemodule.pkgame.gameresult.m.o(this, r1, r2);
    }

    public void Y0(UserInfoKS r3, UserInfoKS r4) {
        if (r4 == null) goto L4;
        this.e0 = Long.valueOf(r4.uid);
    L4:
        this.M.u0(r3);
        this.N.u0(r4);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void Z0() {
        com.yy.base.taskexecutor.u.X(new h(this), 500);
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
    public void c3(int r1) {
    }

    public void createView(Context r10) {
        View r0 = View.inflate(r10, getLayoutId(), null);
        this.i = r0;
        r0.setPadding(0, x0.d(R.dimen.ver_game_result_top_padding), 0, 0);
        SVGAImageView r1 = (SVGAImageView) this.i.findViewById(R.id.svg_coin_success);
        this.f901J = r1;
        r1.setFillMode(SVGAImageView.FillMode.Forward);
        this.f901J.setClearsAfterStop(false);
        addView(this.i, new ViewGroup.LayoutParams(-1, -1));
        this.S = (RecycleImageView) findViewById(R.id.icon_pk);
        this.j = (RecycleImageView) this.i.findViewById(R.id.game_result_top_bg);
        this.k = this.i.findViewById(R.id.layout_user);
        if (this.l != null) goto L5;
        this.l = this.h.sm();
    L5:
        View r2 = this.l;
        if (r2 != null) goto L8;
    L10:
        this.l = this.h.sm();
        this.q0 = this.i.findViewById(R.id.btnContainer);
        this.A = (TextView) this.i.findViewById(R.id.btn_join);
        this.B = (TextView) this.i.findViewById(R.id.btn_join_tmp);
        TextView r3 = this.A;
        FontUtils.FontType r4 = FontUtils.FontType.WenYueXinQingNianTi;
        r3.setTypeface(FontUtils.b(r4));
        this.A.setStateListAnimator(x0.j(R.animator.result_btn_selector));
        this.A.setOnClickListener(new j(this));
        this.C = (TextView) this.i.findViewById(R.id.btn_change_op);
        if (this.h.K2() == null) goto L13;
        boolean r5 = this.h.K2().isSupportRank;
    L14:
        TextView r7 = this.C;
        if (r5 == false) goto L17;
        String r8 = x0.k(R.string.btn_game_result_match_other);
    L18:
        r7.setText(r8);
        this.C.setStateListAnimator(x0.j(R.animator.result_btn_selector));
        this.C.setOnClickListener(new o(this, r5));
        this.C.setTypeface(FontUtils.b(r4));
        YYTextView r6 = (YYTextView) this.i.findViewById(R.id.btn_match_other);
        this.D = r6;
        r6.setStateListAnimator(x0.j(R.animator.result_btn_selector));
        this.D.setOnClickListener(new p(this));
        this.D.setTypeface(FontUtils.b(r4));
        u0(r10);
        this.m = this.h.gc();
        RelativeLayout.LayoutParams r11 = new RelativeLayout.LayoutParams(-1, -2);
        r11.addRule(10);
        r11.setMargins(0, x0.d(R.dimen.ver_game_result_top_padding), 0, 0);
        addView(this.m, r11);
        SVGAImageView r12 = (SVGAImageView) this.i.findViewById(R.id.svga_new_result);
        this.G = r12;
        r12.setClearsAfterStop(false);
        this.H = (RecycleImageView) this.i.findViewById(R.id.img_back);
        this.E = (SVGAImageView) this.i.findViewById(R.id.svg_like);
        this.F = (SVGAImageView) this.i.findViewById(R.id.svg_like_success);
        this.v = (YYRelativeLayout) findViewById(R.id.fl_im_other_container);
        this.u = (YYFrameLayout) findViewById(R.id.fl_im_my_container);
        this.n = (YYTextView) this.v.findViewById(R.id.game_result_im1_tv);
        this.o = (YYTextView) this.v.findViewById(R.id.game_result_im2_tv);
        this.p = (YYTextView) this.u.findViewById(R.id.game_result_im1_tv);
        this.q = (YYTextView) this.u.findViewById(R.id.game_result_im2_tv);
        this.r = (RecycleImageView) this.v.findViewById(R.id.game_img);
        this.t = (RecycleImageView) this.v.findViewById(R.id.game_img_2);
        this.s = (RecycleImageView) this.u.findViewById(R.id.game_img);
        this.y = (BubbleLinearLayout) this.v.findViewById(R.id.msg_layout_1);
        this.z = (BubbleLinearLayout) this.v.findViewById(R.id.msg_layout_2);
        this.w = (LinearLayout) this.u.findViewById(R.id.msg_layout_1);
        this.x = (LinearLayout) this.u.findViewById(R.id.msg_layout_2);
        this.W = (ImageView) findViewById(R.id.iv_game_result_light);
        this.R = (TextView) findViewById(R.id.tv_continue);
        BubbleLinearLayout r13 = (BubbleLinearLayout) findViewById(R.id.fl_user_leave_tip_container);
        this.T = r13;
        this.U = (YYTextView) r13.findViewById(R.id.user_leave_tip_text);
        this.R.setTypeface(FontUtils.b(r4));
        this.R.setOnClickListener(new q(this));
        this.R.setVisibility(8);
        this.M = (GameResultAvatarView) findViewById(R.id.layout_mine);
        this.N = (GameResultAvatarView) findViewById(R.id.layout_other);
        this.M.setUICallback(this);
        this.N.setUICallback(this);
        this.K = (SVGAImageView) findViewById(R.id.game_coins_svga);
        this.j0 = (YYFrameLayout) this.i.findViewById(R.id.btn_change_op_layout);
        F0();
        G0();
        I0();
        DyResLoader r14 = DyResLoader.a;
        r14.k(this.F, com.yy.game.a.r, new C0906r(this));
        if (this.g == false) goto L21;
        r14.c(com.yy.game.a.w, new s(this));
        n1();
        this.i.setBackgroundColor(x0.b(R.color.color_coins_game_bg));
        r14.c(DR.bg_game_coins_result, new t(this));
        this.C.setText(x0.k(R.string.btn_game_result_match_other));
        U0();
        this.N.c0();
        this.M.c0();
        this.N.setCoinsEnable(false);
        this.h.i2("change_match_but_show");
    L21:
        H0();
        return;
    L17:
        r8 = x0.k(R.string.more_game);
        goto L18
    L13:
        r5 = false;
        goto L14
    L8:
        if ((r2.getParent() instanceof ViewGroup) == false) goto L10;
        ((ViewGroup) this.l.getParent()).removeView(this.l);
        goto L10
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void d1() {
        d0();
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void e1(int r4, int r5) {
        com.yy.base.logger.m.l("GameResultPagerNew", "my score: %d,other score: %d", new Object[]{Integer.valueOf(r4), Integer.valueOf(r5)});
        com.yy.game.gamemodule.pkgame.gameresult.l r0 = this.h;
        if (r0 == null) goto L17;
        GameResultBean r1 = r0.getResult();
        if (r1 != null) goto L8;
        return;
    L8:
        if (r1.isDraw() == false) goto L11;
        this.M.q0(r4, this.g);
        this.N.q0(r5, this.g);
        return;
    L11:
        if (com.yy.base.utils.r.f(r1.getWinners()) == false) goto L13;
    L15:
        this.M.r0(r4, this.g);
        this.N.t0(r5, this.g);
        return;
    L13:
        if (r1.getWinners().contains(String.valueOf(com.yy.appbase.account.b.n())) == false) goto L15;
        this.M.t0(r4, this.g);
        this.N.r0(r5, this.g);
        return;
    }

    protected int getLayoutId() {
        if (this.g == false) goto L6;
        return R.layout.game_coin_result_layout_new;
    L6:
        return R.layout.game_result_layout_new;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.BaseResultPager
    public View getOtherBtnLikeView() {
        YYImageView r0 = this.l0;
        if (r0 == null) goto L6;
        return r0;
    L6:
        return this.N.f;
    }

    public GameResultBean getResult() {
        com.yy.game.gamemodule.pkgame.gameresult.l r0 = this.h;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getResult();
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.BaseResultPager, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ boolean h2(String r1) {
        return com.yy.game.gamemodule.pkgame.gameresult.m.e(this, r1);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.k
    public void i2(String r2) {
        com.yy.game.gamemodule.pkgame.gameresult.l r0 = this.h;
        if (r0 == null) goto L6;
        r0.i2(r2);
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void k1(boolean r2) {
        YYFrameLayout r0 = this.j0;
        if (r2 == false) goto L5;
        int r3 = 8;
    L6:
        r0.setVisibility(r3);
        return;
    L5:
        r3 = 0;
        goto L6
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.k
    public void k2(ViewGroup r11, int r12) {
        if (r12 != 0) goto L4;
        return;
    L4:
        if (r11 != null) goto L6;
        return;
    L6:
        ViewStub r0 = (ViewStub) r11.findViewById(R.id.tv_score_flipper_stub);
        if (r0 == null) goto L22;
        this.d0 = (ViewFlipper) r0.inflate();
        if (r12 < 1) goto L11;
        int r13 = r12 - 1;
    L12:
        int r2 = x0.b(R.color.color_white);
        Typeface r3 = FontUtils.b(FontUtils.FontType.CaptainAmerica);
        int r4 = 0;
    L14:
        if (r4 >= 2) goto L17;
        YYTextView r6 = new YYTextView(getContext());
        r6.setTypeface(r3);
        r6.setTextColor(r2);
        r6.setGravity(17);
        r6.setText(String.valueOf(r13 + r4));
        r6.setTextSize(2, 50.0f);
        r6.setIncludeFontPadding(false);
        r6.setMaxLines(1);
        TextViewCompat.h(r6, 26, 50, 1, 2);
        r6.setShadowLayer(5.0f, 0.0f, 4.0f, x0.b(R.color.game_result_win_shadow));
        this.d0.addView(r6);
        r4 = r4 + 1;
        goto L14
    L17:
        if (r11.findViewById(R.id.tv_score) == null) goto L19;
        r11.findViewById(R.id.tv_score).setVisibility(4);
    L19:
        this.d0.setFlipInterval(600);
        this.d0.setInAnimation(getContext(), R.anim.text_flip_in);
        this.d0.setOutAnimation(getContext(), R.anim.text_flip_out);
        this.d0.getInAnimation().setAnimationListener(new m(this));
        this.d0.startFlipping();
        return;
    L11:
        r13 = 0;
        goto L12
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.k
    public void l0(long r2) {
        com.yy.game.gamemodule.pkgame.gameresult.l r0 = this.h;
        if (r0 == null) goto L6;
        r0.l0(r2);
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void l1(int r3) {
        if (this.h.E8() == false) goto L6;
        this.C.setVisibility(0);
        this.R.setVisibility(8);
        return;
    L6:
        IGameService.GAME_FROM.FROM_MATCH.value();
        this.C.setVisibility(0);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void m2(GameDef.PKGameInviteStatus r8) {
        this.A.setEnabled(true);
        if (this.h.E8() == false) goto L6;
        U2();
        return;
    L6:
        this.A.setTextSize(2, 20.0f);
        this.C.setTextSize(2, 20.0f);
        if (r8 != GameDef.PKGameInviteStatus.JOIN_GAME) goto L10;
        this.B.setText(x0.k(R.string.joingame));
        this.B.setBackgroundResource(R.drawable.green_round_3);
        this.B.setVisibility(0);
        ObjectAnimator r9 = com.yy.base.ani.g.b(this.B, "alpha", new float[]{0.0f, 1.0f});
        ObjectAnimator r0 = com.yy.base.ani.g.b(this.A, "alpha", new float[]{1.0f, 0.0f});
        ObjectAnimator r2 = com.yy.base.ani.g.b(this.B, "scaleY", new float[]{0.8f, 1.0f});
        ObjectAnimator r3 = com.yy.base.ani.g.b(this.A, "scaleY", new float[]{1.0f, 0.8f});
        ObjectAnimator r4 = com.yy.base.ani.g.b(this.B, "scaleX", new float[]{0.8f, 1.0f});
        ObjectAnimator r1 = com.yy.base.ani.g.b(this.A, "scaleX", new float[]{1.0f, 0.8f});
        AnimatorSet r5 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r5, this, "");
        r5.play(r9).with(r0).with(r2).with(r3).with(r4).with(r1);
        r5.setDuration(150);
        r5.addListener(new g(this));
        r5.start();
        return;
    L10:
        if (r8 != GameDef.PKGameInviteStatus.JOIN_OTHER_GAME) goto L13;
        com.yy.base.logger.m.o();
        this.A.setText(x0.k(R.string.joingame));
        this.A.setBackgroundResource(R.drawable.green_round_3);
        return;
    L13:
        if (r8 != GameDef.PKGameInviteStatus.PLAY_AGAIN) goto L17;
        this.A.setText(x0.k(R.string.play_again));
        TextView r10 = this.A;
        int r6 = R.drawable.red_round_3_selector;
    L15:
        r10.setBackgroundResource(r6);
        return;
    L17:
        if (r8 != GameDef.PKGameInviteStatus.WAIT_OPPOENT) goto L22;
        d0();
        this.A.setEnabled(false);
        this.A.setText(x0.k(R.string.wait_for_oppent));
        r10 = this.A;
        r6 = R.drawable.gary_round_3;
        goto L15
    }

    protected void n1() {
        RelativeLayout.LayoutParams r0 = (RelativeLayout.LayoutParams) this.j.getLayoutParams();
        r0.height = w0.d(300.0f);
        r0.topMargin = w0.d(47.0f);
        r0.leftMargin = 0;
        r0.rightMargin = 0;
        this.j.setLayoutParams(r0);
        RelativeLayout.LayoutParams r1 = (RelativeLayout.LayoutParams) this.H.getLayoutParams();
        r1.topMargin = -w0.d(10.0f);
        this.H.setLayoutParams(r1);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void n3(boolean r1, String r2, List r3) {
        com.yy.game.gamemodule.pkgame.gameresult.m.n(this, r1, r2, r3);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void o1() {
        com.yy.game.gamemodule.pkgame.gameresult.m.f(this);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.k
    public void o2() {
        com.yy.framework.core.v.r().a(com.yy.hiyo.game.a.C1819a.h);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewFlipper r0 = this.d0;
        if (r0 == null) goto L6;
        r0.stopFlipping();
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void onHidden() {
        this.r0 = false;
        U();
        B0();
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
        if (r1 == false) goto L6;
        S1();
        Q1();
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void onShow() {
        this.r0 = true;
        S1();
        if (J0() == false) goto L6;
        com.yy.base.taskexecutor.u.X(new com.yy.game.gamemodule.pkgame.gameresult.ui.n(this), 1000);
        return;
    }

    public void p1(LinkedList<GameResultMsgBean> r9) {
        if (r9 != null) goto L4;
        return;
    L4:
        if (r9.size() <= 0) goto L48;
        U();
        E0();
        if (r9.size() != 1) goto L22;
        this.z.setVisibility(8);
        GameResultMsgBean r10 = r9.get(0);
        if (p1.G(r10.b()) == false) goto L11;
        this.r.setVisibility(0);
        com.yy.base.imageloader.g.Q(this.r, r10.b());
    L13:
        if (TextUtils.isEmpty(r10.b()) == false) goto L15;
        YYTextView r0 = this.n;
        CharSequence r1 = EmojiManager.INSTANCE.getExpressionString(r10.a().toString());
    L16:
        r0.setText(r1);
        O1();
        this.y.setVisibility(0);
        int r11 = r10.a().length();
        RelativeLayout.LayoutParams r2 = (RelativeLayout.LayoutParams) this.y.getLayoutParams();
        if (r11 >= 5) goto L19;
        r2.rightMargin = 0;
    L20:
        this.y.setLayoutParams(r2);
        return;
    L19:
        r2.rightMargin = -w0.d(40.0f);
        goto L20
    L15:
        r0 = this.n;
        r1 = r10.a();
        goto L16
    L11:
        this.r.setVisibility(8);
        goto L13
    L22:
        if (r9.size() != 2) goto L47;
        this.v.setVisibility(0);
        GameResultMsgBean r3 = r9.get(1);
        if (p1.G(r3.b()) == false) goto L26;
        this.r.setVisibility(0);
        com.yy.base.imageloader.g.Q(this.r, r3.b());
    L28:
        if (TextUtils.isEmpty(r3.b()) == false) goto L30;
        YYTextView r4 = this.n;
        CharSequence r6 = EmojiManager.INSTANCE.getExpressionString(r3.a().toString());
    L31:
        r4.setText(r6);
        RelativeLayout.LayoutParams r5 = (RelativeLayout.LayoutParams) this.y.getLayoutParams();
        if (r3.a().length() >= 5) goto L34;
        r5.rightMargin = 0;
    L35:
        this.y.setLayoutParams(r5);
        RelativeLayout.LayoutParams r7 = (RelativeLayout.LayoutParams) this.z.getLayoutParams();
        if (r9.get(0).a().length() >= 5) goto L38;
        r7.rightMargin = 0;
    L39:
        this.z.setLayoutParams(r7);
        if (TextUtils.isEmpty(r9.get(0).b()) == false) goto L42;
        this.t.setVisibility(8);
        this.o.setText(EmojiManager.INSTANCE.getExpressionString(r9.get(0).a().toString()));
    L43:
        this.y.setVisibility(0);
        this.z.setVisibility(0);
        O1();
        P1();
        return;
    L42:
        this.t.setVisibility(0);
        this.o.setText(r9.get(0).a());
        com.yy.base.imageloader.g.Q(this.t, r9.get(0).b());
        goto L43
    L38:
        r7.rightMargin = -w0.d(40.0f);
        goto L39
    L34:
        r5.rightMargin = -w0.d(40.0f);
        goto L35
    L30:
        r4 = this.n;
        r6 = r3.a();
        goto L31
    L26:
        this.r.setVisibility(8);
        goto L28
    L47:
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void r1(boolean r2) {
        this.N.o0(r2);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public CharSequence s1(GameDef.PKGameInviteStatus r3, String r4) {
        if (r3 != GameDef.PKGameInviteStatus.JOIN_GAME) goto L7;
        this.p0 = true;
        A0();
        return x0.k(R.string.letplayagain);
    L7:
        if (r3 != GameDef.PKGameInviteStatus.JOIN_OTHER_GAME) goto L11;
        this.p0 = true;
        A0();
        return Html.fromHtml("<font color=\"#ffffff\">" + x0.k(R.string.play_antnother) + "</font> <font color=\"#fff000\">" + r4 + "</font>");
    L11:
        if (r3 != GameDef.PKGameInviteStatus.PLAY_AGAIN) goto L14;
        return null;
    L14:
        if (r3 == GameDef.PKGameInviteStatus.WAIT_OPPOENT) goto L16;
        return null;
    L16:
        return x0.k(R.string.ready);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void setPlayAgainEnable(boolean r3) {
        this.A.setEnabled(false);
        this.B.setEnabled(false);
        if (r3 == true) goto L6;
        this.A.setBackgroundResource(R.drawable.shape_bg_btn_play_again_disable);
        this.B.setBackgroundResource(R.drawable.shape_bg_btn_play_again_disable);
        return;
    }

    protected void setTopBg(Bitmap r2) {
        this.j.setImageBitmap(r2);
        this.j.setBackgroundToNull();
    }

    protected void t1(YYImageView r1, int r2) {
        r1.setVisibility(r2);
    }

    protected void u0(Context r4) {
        if (com.yy.appbase.abtest.newab.a.f.equals(com.yy.appbase.abtest.newab.d.B.getTest()) == false) goto L5;
        ViewGroup.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -1);
        YYLinearLayout r2 = new YYLinearLayout(r4);
        this.o0 = r2;
        r2.setOrientation(0);
        this.o0.setGravity(81);
        addView(this.o0, r0);
        t0(this.o0);
        v0(r4, this.o0);
    L6:
        com.yy.game.gamemodule.pkgame.gameresult.l r5 = this.h;
        if (r5 == null) goto L10;
        r5.i2("emoji_show");
        return;
    L10:
        return;
    L5:
        RelativeLayout.LayoutParams r6 = new RelativeLayout.LayoutParams(-2, -2);
        r6.addRule(12);
        r6.addRule(14);
        r6.setMargins(0, 0, 0, com.yy.appbase.f.r);
        addView(this.l, r6);
        goto L6
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void u2(int r4, int r5, int r6) {
        this.f0 = (YYLinearLayout) this.i.findViewById(R.id.ll_mpl_energy);
        this.g0 = (YYTextView) this.i.findViewById(R.id.tv_mpl_energy);
        this.i0 = (YYTextView) this.i.findViewById(R.id.tv_mpl_win_or_lose);
        this.h0 = (YYImageView) this.i.findViewById(R.id.iv_mpl_energy);
        this.g0.setVisibility(0);
        this.g0.setText("x" + r6);
        if (r5 != 2) goto L5;
        this.h0.setImageResource(R.drawable.ico_mpl_rupee);
    L5:
        if (r4 == 0) goto L7;
        this.f0.setVisibility(8);
    L8:
        M1();
        return;
    L7:
        com.yy.base.taskexecutor.u.W(new n(this));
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
    public void x1(GameDef.GameResult r8, boolean r9, int r10) {
        int r0 = this.h.a2();
        if (r8 != GameDef.GameResult.GAME_WIN) goto L15;
        this.H.setVisibility(0);
        com.yy.base.imageloader.g.P(this.H, R.drawable.game_result_record_banner_win);
        if (c1.a() == false) goto L11;
        if (r9 == false) goto L10;
        SVGAImageView r11 = this.G;
        if (r11 == null) goto L10;
        r11.setVisibility(0);
    L10:
        com.yy.base.taskexecutor.u.X(new e(this, r9, r10), 1000);
    L11:
        if (r0 < 1) goto L38;
        if (r9 == true) goto L38;
        x0();
        this.L.d();
        this.O.setBackgroundResource(R.drawable.streak_win_bk);
        this.P.setVisibility(0);
        this.P.setText(String.valueOf(r0 + 1));
        this.Q.setText(R.string.winning_streak);
    L38:
        V0();
        return;
    L15:
        if (r8 != GameDef.GameResult.GAME_LOSE) goto L27;
        this.H.setVisibility(0);
        com.yy.base.imageloader.g.P(this.H, R.drawable.game_result_record_banner_lose);
        if (c1.a() == false) goto L23;
        if (r9 == false) goto L22;
        SVGAImageView r12 = this.G;
        if (r12 == null) goto L22;
        r12.setVisibility(0);
    L22:
        P0(r9, r10);
    L23:
        if (r0 <= 1) goto L38;
        if (r9 == true) goto L38;
    L25:
        x0();
        this.L.d();
        this.O.setBackgroundResource(R.drawable.streak_lose_bk);
        this.P.setVisibility(8);
        this.Q.setText(R.string.losing_streak);
        goto L38
    L27:
        if (r8 != GameDef.GameResult.GAME_DRAW) goto L38;
        com.yy.base.logger.m.o();
        this.H.setVisibility(0);
        com.yy.base.imageloader.g.P(this.H, R.drawable.game_result_record_banner_tie);
        if (c1.a() == false) goto L35;
        if (r9 == false) goto L34;
        SVGAImageView r13 = this.G;
        if (r13 == null) goto L34;
        r13.setVisibility(0);
    L34:
        P0(r9, r10);
    L35:
        if (r9 == true) goto L38;
        if (r0 <= 1) goto L38;
        goto L38
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void y0(int r1) {
        com.yy.game.gamemodule.pkgame.gameresult.m.j(this, r1);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ boolean y1() {
        return com.yy.game.gamemodule.pkgame.gameresult.m.c(this);
    }

    public void z2(LinkedList<GameResultMsgBean> r5) {
        if (this.g == false) goto L6;
        this.M.b0();
    L6:
        if (r5.size() != 1) goto L9;
        this.x.setVisibility(8);
        GameResultMsgBean r6 = r5.get(0);
        this.p.setText(EmojiManager.INSTANCE.getExpressionString(r6.a().toString()));
        O1();
        this.w.setVisibility(0);
        return;
    L9:
        if (r5.size() != 2) goto L13;
        this.u.setVisibility(0);
        GameResultMsgBean r0 = r5.get(1);
        YYTextView r1 = this.p;
        EmojiManager r3 = EmojiManager.INSTANCE;
        r1.setText(r3.getExpressionString(r0.a().toString()));
        this.q.setText(r3.getExpressionString(r5.get(0).a().toString()));
        this.w.setVisibility(0);
        this.x.setVisibility(0);
        O1();
        P1();
        return;
    }
}
