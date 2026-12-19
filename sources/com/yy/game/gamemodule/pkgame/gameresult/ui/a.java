package com.yy.game.gamemodule.pkgame.gameresult.ui;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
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
import android.widget.FrameLayout;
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
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.a1;
import com.yy.base.utils.c1;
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
import com.yy.weight.bubble.BubbleStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class a extends BaseResultPager implements com.yy.game.gamemodule.pkgame.gameresult.n {
    private YYTextView A;
    private YYTextView B;
    private YYTextView C;
    List<Runnable> D;
    private ImageView E;
    private View F;
    private View G;
    private YYTextView H;
    private YYTextView I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private BubbleLinearLayout f895J;
    private BubbleLinearLayout K;
    private LinearLayout L;
    private LinearLayout M;
    RecycleImageView N;
    RecycleImageView O;
    RecycleImageView P;
    private GameEmotionAnimView Q;
    private GameEmotionAnimView R;
    private GameEmotionAnimView S;
    private GameEmotionAnimView T;
    boolean U;
    boolean V;
    private boolean W;
    private View a0;
    private View b0;
    private TextView c0;
    private TextView d0;
    private TextView e0;
    private RecycleImageView f0;
    private View g;
    private View g0;
    private com.yy.game.gamemodule.pkgame.gameresult.l h;
    private TextView h0;
    private ViewGroup i;
    private TextView i0;
    private ViewGroup j;
    private SVGAImageView j0;
    private ViewGroup k;
    private SVGAImageView k0;
    private ViewGroup l;
    private SVGAImageView l0;
    HeadFrameImageView m;
    private SVGAImageView m0;
    HeadFrameImageView n;
    private ViewGroup n0;
    HeadFrameImageView o;
    private ViewGroup o0;
    HeadFrameImageView p;
    private YYTextView p0;
    private RecycleImageView q;
    private SVGAImageView q0;
    private RecycleImageView r;
    private com.yy.game.gamemodule.pkgame.gameresult.a r0;
    private RecycleImageView s;
    private boolean s0;
    private RecycleImageView t;
    private float t0;
    private RecycleImageView u;
    private float u0;
    private RecycleImageView v;
    private float v0;
    private YYTextView w;
    private YYTextView x;
    private YYLinearLayout y;
    private YYTextView z;

    /* JADX INFO: renamed from: com.yy.game.gamemodule.pkgame.gameresult.ui.a$a, reason: collision with other inner class name */
    class ViewOnClickListenerC0893a implements View.OnClickListener {
        final /* synthetic */ a a;

        /* JADX INFO: renamed from: com.yy.game.gamemodule.pkgame.gameresult.ui.a$a$a, reason: collision with other inner class name */
        class RunnableC0894a implements Runnable {
            final /* synthetic */ ViewOnClickListenerC0893a a;

            RunnableC0894a(ViewOnClickListenerC0893a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.u0(this.a.a).PH(!x0.k(R.string.joingame).equals(a.h0(this.a.a).getText().toString()));
            }
        }

        ViewOnClickListenerC0893a(a r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            if (a.f0(this.a) == false) goto L6;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023779").p("function_id", "play_again_pop_click"));
        L6:
            if (a.z0(this.a, new RunnableC0894a(this)) == false) goto L8;
            return;
        L8:
            a.u0(this.a).PH(!x0.k(R.string.joingame).equals(a.h0(this.a).getText().toString()));
        }
    }

    class b implements Runnable {
        final /* synthetic */ a a;

        b(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.Z(com.yy.game.a.A, true);
        }
    }

    class c implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ a a;

        /* JADX INFO: renamed from: com.yy.game.gamemodule.pkgame.gameresult.ui.a$c$a, reason: collision with other inner class name */
        class C0895a extends com.yy.base.taskexecutor.u.i {
            final /* synthetic */ Exception a;
            final /* synthetic */ c b;

            C0895a(c r1, Exception r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (a.k0(this.b.a) != null) goto L5;
                return;
            L5:
                a.k0(this.b.a).setVisibility(0);
                com.yy.base.imageloader.g.P(a.k0(this.b.a), R.drawable.game_win);
                com.yy.base.logger.m.e("GameResultLandPager", this.a);
            }
        }

        c(a r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r2) {
            com.yy.base.taskexecutor.u.W(new C0895a(this, r2));
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r3) {
            com.yy.base.logger.m.l("GameResultLandPager", "updateResultBG onFinished", new Object[0]);
            a.j0(this.a).A();
        }
    }

    class d implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ int b;
        final /* synthetic */ a c;

        /* JADX INFO: renamed from: com.yy.game.gamemodule.pkgame.gameresult.ui.a$d$a, reason: collision with other inner class name */
        class C0896a implements com.yy.framework.core.ui.svga.a {
            final /* synthetic */ d a;

            C0896a(d r1) {
                this.a = r1;
            }

            @Override // com.yy.framework.core.ui.svga.a
            public void onFailed(Exception r2) {
                com.yy.base.logger.m.e("GameResultLandPager", r2);
            }

            @Override // com.yy.framework.core.ui.svga.a
            public void onFinished(z r5) {
                com.yy.base.logger.m.l("GameResultLandPager", "updateResultBG new register onFinished", new Object[0]);
                if (a.m0(this.a.c) == null) goto L10;
                if (r5 != null) goto L6;
                return;
            L6:
                if (this.a.b != 0) goto L8;
                SVGADynamicEntity r0 = new SVGADynamicEntity();
                TextPaint r1 = new TextPaint();
                r1.setColor(-1);
                r1.setTextSize(w0.n(12.0f));
                r1.setTypeface(Typeface.create(Typeface.SANS_SERIF, 1));
                r0.r(x0.k(R.string.short_tips_first_win), r1, "hint");
                a.m0(this.a.c).setImageDrawable(new com.opensource.svgaplayer.h(r5, r0));
            L8:
                a.m0(this.a.c).A();
                return;
            }
        }

        d(a r1, boolean r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a == true) goto L5;
            return;
        L5:
            if (a.m0(this.c) == null) goto L16;
            int r0 = this.b;
            if (r0 != 0) goto L10;
            com.yy.hiyo.dyres.inner.d r1 = com.yy.game.a.q;
        L13:
            DyResLoader.a.k(a.m0(this.c), r1, new C0896a(this));
            return;
        L10:
            if (r0 != 1) goto L12;
            r1 = com.yy.game.a.H;
            goto L13
        L12:
            r1 = com.yy.game.a.L;
            goto L13
        }
    }

    class e implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ a a;

        /* JADX INFO: renamed from: com.yy.game.gamemodule.pkgame.gameresult.ui.a$e$a, reason: collision with other inner class name */
        class C0897a extends com.yy.base.taskexecutor.u.i {
            final /* synthetic */ Exception a;
            final /* synthetic */ e b;

            C0897a(e r1, Exception r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (a.k0(this.b.a) != null) goto L5;
                return;
            L5:
                a.k0(this.b.a).setVisibility(0);
                com.yy.base.imageloader.g.P(a.k0(this.b.a), R.drawable.game_lose);
                com.yy.base.logger.m.e("GameResultLandPager", this.a);
            }
        }

        e(a r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r2) {
            com.yy.base.taskexecutor.u.W(new C0897a(this, r2));
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r3) {
            com.yy.base.logger.m.l("GameResultLandPager", "updateResultBG onFinished", new Object[0]);
            a.j0(this.a).A();
        }
    }

    class f implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ a a;

        /* JADX INFO: renamed from: com.yy.game.gamemodule.pkgame.gameresult.ui.a$f$a, reason: collision with other inner class name */
        class C0898a extends com.yy.base.taskexecutor.u.i {
            final /* synthetic */ Exception a;
            final /* synthetic */ f b;

            C0898a(f r1, Exception r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (a.k0(this.b.a) != null) goto L5;
                return;
            L5:
                a.k0(this.b.a).setVisibility(0);
                com.yy.base.imageloader.g.P(a.k0(this.b.a), R.drawable.game_tie);
                com.yy.base.logger.m.e("GameResultLandPager", this.a);
            }
        }

        f(a r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r2) {
            com.yy.base.taskexecutor.u.W(new C0898a(this, r2));
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r3) {
            if (a.j0(this.a) == null) goto L6;
            com.yy.base.logger.m.l("GameResultLandPager", "updateResultBG onFinished", new Object[0]);
            a.j0(this.a).A();
            return;
        }
    }

    class g implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ int b;
        final /* synthetic */ a c;

        /* JADX INFO: renamed from: com.yy.game.gamemodule.pkgame.gameresult.ui.a$g$a, reason: collision with other inner class name */
        class C0899a implements com.yy.framework.core.ui.svga.a {
            final /* synthetic */ g a;

            C0899a(g r1) {
                this.a = r1;
            }

            @Override // com.yy.framework.core.ui.svga.a
            public void onFailed(Exception r2) {
                com.yy.base.logger.m.e("GameResultLandPager", r2);
            }

            @Override // com.yy.framework.core.ui.svga.a
            public void onFinished(z r5) {
                com.yy.base.logger.m.l("GameResultLandPager", "updateResultBG new register onFinished", new Object[0]);
                if (a.m0(this.a.c) == null) goto L10;
                if (r5 != null) goto L6;
                return;
            L6:
                if (this.a.b != 0) goto L8;
                SVGADynamicEntity r0 = new SVGADynamicEntity();
                TextPaint r1 = new TextPaint();
                r1.setColor(-1);
                r1.setTextSize(w0.n(12.0f));
                r1.setTypeface(Typeface.create(Typeface.SANS_SERIF, 1));
                r0.r(x0.k(R.string.short_tips_first_lost), r1, "hint");
                a.m0(this.a.c).setImageDrawable(new com.opensource.svgaplayer.h(r5, r0));
            L8:
                a.m0(this.a.c).A();
                return;
            }
        }

        g(a r1, boolean r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a == true) goto L5;
            return;
        L5:
            if (a.m0(this.c) == null) goto L16;
            int r0 = this.b;
            if (r0 != 0) goto L10;
            com.yy.hiyo.dyres.inner.d r1 = com.yy.game.a.p;
        L13:
            DyResLoader.a.k(a.m0(this.c), r1, new C0899a(this));
            return;
        L10:
            if (r0 != 1) goto L12;
            r1 = com.yy.game.a.G;
            goto L13
        L12:
            r1 = com.yy.game.a.K;
            goto L13
        }
    }

    class h implements Runnable {
        final /* synthetic */ LinkedList a;
        final /* synthetic */ a b;

        h(a r1, LinkedList r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.p1(this.a);
        }
    }

    class i implements Animator.AnimatorListener {
        final /* synthetic */ a a;

        i(a r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r3) {
            int r0 = 0;
            a.n0(this.a).setVisibility(0);
            a.o0(this.a).setVisibility(0);
            a.p0(this.a).setVisibility(0);
            View r4 = a.r0(this.a);
            if (a.q0(this.a) == false) goto L5;
            r0 = 8;
        L5:
            r4.setVisibility(r0);
        }
    }

    class j implements Animator.AnimatorListener {
        final /* synthetic */ a a;

        j(a r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            a r3 = this.a;
            r3.V = false;
            List<Runnable> r4 = r3.D;
            if (r4 != null) goto L5;
            return;
        L5:
            if (r4.isEmpty() == true) goto L20;
            Iterator<Runnable> r5 = this.a.D.iterator();
        L8:
            if (r5.hasNext() == false) goto L12;
            Runnable r0 = r5.next();
            if (r0 == null) goto L8;
            r0.run();
            goto L8
        L12:
            this.a.D.clear();
            return;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r1) {
        }
    }

    class k implements Runnable {
        final /* synthetic */ a a;

        k(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.t0(this.a).getHeight() <= 0) goto L5;
            int r0 = a.t0(this.a).getHeight();
        L7:
            if (a.G0(this.a).getVisibility() != 8) goto L9;
            r0 = w0.d(40.0f);
        L9:
            ObjectAnimator r1 = com.yy.base.ani.g.b(a.G0(this.a), "translationY", new float[]{0.0f, r0});
            ObjectAnimator r2 = com.yy.base.ani.g.b(a.G0(this.a), "alpha", new float[]{1.0f, 0.3f});
            AnimatorSet r3 = com.yy.base.ani.f.a();
            com.yy.base.ani.a.c(r3, a.G0(this.a), "");
            r3.setDuration(300);
            r3.playTogether(new Animator[]{r1, r2});
            r3.start();
            return;
        L5:
            r0 = w0.d(40.0f);
            goto L7
        }
    }

    class l implements Animator.AnimatorListener {
        final /* synthetic */ a a;

        l(a r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            a.h0(this.a).setText(x0.k(R.string.joingame));
            a.h0(this.a).setBackgroundResource(R.drawable.green_round_3);
            a.h0(this.a).setScaleX(1.0f);
            a.h0(this.a).setScaleY(1.0f);
            a.h0(this.a).setAlpha(1.0f);
            a.v0(this.a).setVisibility(8);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r1) {
        }
    }

    class m implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ a a;

        m(a r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r1) {
            a.w0(this.a);
        }
    }

    class n implements View.OnClickListener {
        final /* synthetic */ a a;

        n(a r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            a.x0(this.a).I();
            a.x0(this.a).setVisibility(8);
        }
    }

    class o implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ a b;

        o(a r1, View r2) {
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

    class p implements Runnable {
        final /* synthetic */ a a;

        p(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            String r0 = GameResultTipsManager.Instance.getPlayAgainTips();
            if (TextUtils.isEmpty(r0) == false) goto L5;
            return;
        L5:
            if (a.h0(this.a) == null) goto L9;
            a.g0(this.a, true);
            a.h0(this.a).setText(r0);
            this.a.K1();
            return;
        }
    }

    class q implements View.OnClickListener {
        final /* synthetic */ a a;

        q(a r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (a.u0(this.a).E8() == false) goto L6;
            a.u0(this.a).xh();
            return;
        L6:
            a.u0(this.a).BK();
            a.u0(this.a).i2("more_game");
        }
    }

    class r implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ a a;

        r(a r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r1) {
        }
    }

    class s implements View.OnClickListener {
        final /* synthetic */ a a;

        s(a r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            a.u0(this.a).C0();
        }
    }

    class t implements View.OnClickListener {
        final /* synthetic */ a a;

        t(a r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            StatisContent r4 = new StatisContent();
            r4.h("act", "hagoperf");
            r4.f("ifield", 1);
            r4.h("sfield", com.yy.base.guid.a.a().a());
            r4.h("perftype", "r_head_click");
            com.yy.yylite.commonbase.hiido.i.M(r4);
        }
    }

    class u implements View.OnClickListener {
        final /* synthetic */ a a;

        u(a r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r4) {
            Object r5 = this.a.n.getTag();
            if (a.u0(this.a) != null) goto L5;
            return;
        L5:
            if ((r5 instanceof UserInfoKS) == false) goto L9;
            a.u0(this.a).l0(((UserInfoKS) r5).uid);
            return;
        }
    }

    class v implements View.OnClickListener {
        final /* synthetic */ a a;

        v(a r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r4) {
            Object r5 = this.a.o.getTag();
            if (a.u0(this.a) != null) goto L5;
            return;
        L5:
            if ((r5 instanceof UserInfoKS) == false) goto L9;
            a.u0(this.a).l0(((UserInfoKS) r5).uid);
            return;
        }
    }

    class w implements View.OnClickListener {
        final /* synthetic */ a a;

        w(a r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r4) {
            Object r5 = this.a.p.getTag();
            if (a.u0(this.a) != null) goto L5;
            return;
        L5:
            if ((r5 instanceof UserInfoKS) == false) goto L9;
            a.u0(this.a).l0(((UserInfoKS) r5).uid);
            return;
        }
    }

    class x implements Runnable {
        final /* synthetic */ a a;

        x(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            int[] r1 = new int[2];
            this.a.n.getLocationInWindow(r1);
            int r2 = w0.d(150.0f);
            RelativeLayout.LayoutParams r3 = (RelativeLayout.LayoutParams) a.A0(this.a).getLayoutParams();
            float r4 = r1[0] + this.a.n.getWidth();
            if (a.B0(this.a) == r4) goto L5;
            r3.width = r2;
            a.E0(this.a, r4);
            a.A0(this.a).setTranslationX(a.F0(this.a).getTranslationX() - w0.d(10.0f));
            a.A0(this.a).setLayoutParams(r3);
            ViewGroup.MarginLayoutParams r5 = (ViewGroup.MarginLayoutParams) a.G0(this.a).getLayoutParams();
            r5.topMargin = w0.d(10.0f);
            a.G0(this.a).setLayoutParams(r5);
        L5:
            int[] r0 = new int[2];
            this.a.m.getLocationInWindow(r0);
            int r6 = r0[0] - w0.d(20.0f);
            float r7 = r6;
            if (a.H0(this.a) == r7) goto L8;
            RelativeLayout.LayoutParams r8 = (RelativeLayout.LayoutParams) a.J0(this.a).getLayoutParams();
            r8.width = r6;
            a.J0(this.a).setTranslationX(a.i0(this.a).getTranslationX() + w0.d(22.0f));
            a.J0(this.a).setLayoutParams(r8);
            a.I0(this.a, r7);
        L8:
            this.a.H1();
        }
    }

    public a(Context r3, com.yy.game.gamemodule.pkgame.gameresult.l r4) {
        super(r3);
        this.D = new ArrayList();
        this.U = true;
        this.V = false;
        this.W = false;
        this.r0 = new com.yy.game.gamemodule.pkgame.gameresult.a();
        this.s0 = false;
        this.t0 = 0.0f;
        this.u0 = 0.0f;
        this.v0 = 0.0f;
        this.h = r4;
        createView(r3);
    }

    static /* synthetic */ ViewGroup A0(a r0) {
        return r0.o0;
    }

    static /* synthetic */ float B0(a r0) {
        return r0.t0;
    }

    private void C1() {
        ObjectAnimator r1 = com.yy.base.ani.g.b(this.y, "translationX", new float[]{0.0f, a1.f().m() / 2.0f});
        ObjectAnimator r3 = com.yy.base.ani.g.b(this.y, "alpha", new float[]{1.0f, 0.0f});
        long r9 = 460;
        r1.setDuration(r9);
        r3.setDuration(r9);
        ObjectAnimator r7 = com.yy.base.ani.g.b(this.i, "translationX", new float[]{0.0f, w0.d(62.0f)});
        r7.setDuration(r9);
        com.yy.base.ani.g.b(this.m, "scaleX", new float[]{1.0f, 1.2f}).setDuration(r9);
        com.yy.base.ani.g.b(this.m, "scaleY", new float[]{1.0f, 1.2f}).setDuration(r9);
        ObjectAnimator r0 = ObjectAnimator.ofFloat(this.j, "translationX", new float[]{0.0f, w0.d(107.0f)});
        r0.setDuration(r9);
        com.yy.base.ani.g.b(this.n, "scaleX", new float[]{1.0f, 1.2f}).setDuration(r9);
        com.yy.base.ani.g.b(this.n, "scaleY", new float[]{1.0f, 1.2f}).setDuration(r9);
        ObjectAnimator r4 = com.yy.base.ani.g.b(this.w, "alpha", new float[]{0.0f, 1.0f});
        ObjectAnimator r5 = com.yy.base.ani.g.b(this.H, "alpha", new float[]{0.0f, 1.0f});
        ObjectAnimator r2 = com.yy.base.ani.g.b(this.I, "alpha", new float[]{0.0f, 1.0f});
        r4.addListener(new i(this));
        long r8 = 300;
        r4.setDuration(r8);
        r5.setDuration(r8);
        r2.setDuration(r8);
        AnimatorSet r6 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r6, this, "");
        r6.play(r1).with(r3).with(r7).with(r0).after(160).with(r4).with(r5).with(r2);
        r6.addListener(new j(this));
        r6.start();
    }

    static /* synthetic */ float E0(a r0, float r1) {
        r0.t0 = r1;
        return r1;
    }

    static /* synthetic */ ViewGroup F0(a r0) {
        return r0.j;
    }

    static /* synthetic */ BubbleLinearLayout G0(a r0) {
        return r0.K;
    }

    static /* synthetic */ float H0(a r0) {
        return r0.u0;
    }

    static /* synthetic */ float I0(a r0, float r1) {
        r0.u0 = r1;
        return r1;
    }

    static /* synthetic */ ViewGroup J0(a r0) {
        return r0.n0;
    }

    private void K0() {
        if (this.g0 != null) goto L8;
        ViewStub r0 = (ViewStub) findViewById(R.id.viewstub_streak_win_area);
        if (r0 == null) goto L9;
        this.g0 = r0.inflate().findViewById(R.id.streak_win_area);
        this.p0 = (YYTextView) this.g.findViewById(R.id.tv_coin_tips);
        this.h0 = (TextView) this.g0.findViewById(R.id.streak_count);
        this.i0 = (TextView) this.g0.findViewById(R.id.streak_text);
        return;
    L9:
        return;
    }

    private void L0(View r3) {
        ((View) r3.getParent()).post(new o(this, r3));
    }

    private void M0() {
        View r0 = this.g;
        if (r0 == null) goto L6;
        ViewGroup r1 = (ViewGroup) r0.findViewById(R.id.layout_mine);
        this.i = r1;
        this.H = (YYTextView) r1.findViewById(R.id.tv_user_name);
        View r2 = this.i.findViewById(R.id.v_gap);
        this.F = r2;
        r2.setVisibility(8);
        HeadFrameImageView r3 = (HeadFrameImageView) this.i.findViewById(R.id.img_avtor);
        this.m = r3;
        r3.setPivotX(0.5f);
        this.m.setPivotY(0.0f);
        this.q = (RecycleImageView) this.i.findViewById(R.id.iv_crown);
        this.u = (RecycleImageView) this.i.findViewById(R.id.img_like);
        this.Q = (GameEmotionAnimView) this.i.findViewById(R.id.emotion);
        this.H.setVisibility(8);
        this.u.setVisibility(8);
        YYTextView r4 = (YYTextView) this.g.findViewById(R.id.tv_and);
        this.w = r4;
        r4.setVisibility(4);
        return;
    }

    private void O0() {
        View r0 = this.g;
        if (r0 == null) goto L6;
        ViewGroup r1 = (ViewGroup) r0.findViewById(R.id.layout_target0);
        this.k = r1;
        r1.findViewById(R.id.tv_user_name).setVisibility(8);
        this.k.findViewById(R.id.img_like).setVisibility(8);
        this.s = (RecycleImageView) this.k.findViewById(R.id.iv_crown);
        this.S = (GameEmotionAnimView) this.k.findViewById(R.id.emotion);
        this.s.setVisibility(8);
        this.o = (HeadFrameImageView) this.k.findViewById(R.id.img_avtor);
        YYTextView r2 = (YYTextView) this.g.findViewById(R.id.tv_vs);
        this.x = r2;
        FontUtils.d(r2, FontUtils.b(FontUtils.FontType.WenYueXinQingNianTi));
        this.o.setOnClickListener(new v(this));
        return;
    }

    private void O1() {
        post(new x(this));
    }

    private void P0() {
        View r0 = this.g;
        if (r0 == null) goto L6;
        ViewGroup r1 = (ViewGroup) r0.findViewById(R.id.layout_target1);
        this.l = r1;
        r1.findViewById(R.id.tv_user_name).setVisibility(8);
        this.l.findViewById(R.id.img_like).setVisibility(8);
        this.t = (RecycleImageView) this.l.findViewById(R.id.iv_crown);
        this.T = (GameEmotionAnimView) this.l.findViewById(R.id.emotion);
        this.t.setVisibility(8);
        HeadFrameImageView r2 = (HeadFrameImageView) this.l.findViewById(R.id.img_avtor);
        this.p = r2;
        r2.setOnClickListener(new w(this));
        return;
    }

    private void P1(boolean r5) {
        RecycleImageView r0 = this.q;
        int r1 = 0;
        if (r5 == false) goto L5;
        int r3 = 0;
    L6:
        r0.setVisibility(r3);
        RecycleImageView r2 = this.r;
        if (r5 == false) goto L9;
        int r4 = 0;
    L10:
        r2.setVisibility(r4);
        RecycleImageView r6 = this.s;
        if (r5 == false) goto L13;
        int r7 = 8;
    L14:
        r6.setVisibility(r7);
        RecycleImageView r8 = this.t;
        if (r5 == false) goto L17;
        r1 = 8;
    L17:
        r8.setVisibility(r1);
        this.m.getCircleImageView().setBorderColor(x0.b(R.color.game_head_bg_blue));
        this.n.getCircleImageView().setBorderColor(x0.b(R.color.game_head_bg_blue));
        this.o.getCircleImageView().setBorderColor(x0.b(R.color.game_head_bg_read));
        this.p.getCircleImageView().setBorderColor(x0.b(R.color.game_head_bg_read));
        return;
    L13:
        r7 = 0;
        goto L14
    L9:
        r4 = 8;
        goto L10
    L5:
        r3 = 8;
        goto L6
    }

    private void Q0(boolean r2, int r3) {
        com.yy.base.taskexecutor.u.X(new g(this, r2, r3), 1000);
    }

    private void U0() {
        SVGAImageView r0 = this.j0;
        if (r0 == null) goto L6;
        r0.A();
        this.j0.setOnClickListener(new n(this));
        return;
    }

    private boolean V0(Runnable r4) {
        if (this.U == false) goto L8;
        this.U = false;
        this.V = true;
        C1();
    L5:
        this.D.add(r4);
        return true;
    L8:
        if (this.V == true) goto L5;
        return false;
    }

    private void createView(Context r10) {
        View r11 = View.inflate(r10, R.layout.game_result_2v2_layout_land, null);
        this.g = r11;
        addView(r11, new ViewGroup.LayoutParams(-1, -1));
        SVGAImageView r12 = (SVGAImageView) this.g.findViewById(R.id.svg_coin_success);
        this.q0 = r12;
        SVGAImageView.FillMode r0 = SVGAImageView.FillMode.Forward;
        r12.setFillMode(r0);
        this.q0.setClearsAfterStop(false);
        if (this.a0 != null) goto L5;
        this.a0 = this.h.DD();
    L5:
        View r13 = this.a0;
        if (r13 != null) goto L8;
    L10:
        this.a0 = this.h.DD();
        this.c0 = (TextView) this.g.findViewById(R.id.btn_join);
        this.d0 = (TextView) this.g.findViewById(R.id.btn_join_tmp);
        TextView r14 = this.c0;
        FontUtils.FontType r2 = FontUtils.FontType.WenYueXinQingNianTi;
        r14.setTypeface(FontUtils.b(r2));
        this.c0.setStateListAnimator(x0.j(R.animator.result_btn_selector));
        this.c0.setOnClickListener(new ViewOnClickListenerC0893a(this));
        this.e0 = (TextView) this.g.findViewById(R.id.btn_change_op);
        SVGAImageView r15 = (SVGAImageView) this.g.findViewById(R.id.svg_back);
        this.l0 = r15;
        r15.setFillMode(r0);
        this.l0.setClearsAfterStop(false);
        SVGAImageView r16 = (SVGAImageView) this.g.findViewById(R.id.svga_new_result);
        this.m0 = r16;
        r16.setClearsAfterStop(false);
        this.f0 = (RecycleImageView) this.g.findViewById(R.id.img_back);
        this.j0 = (SVGAImageView) this.g.findViewById(R.id.svg_like);
        this.k0 = (SVGAImageView) this.g.findViewById(R.id.svg_like_success);
        ViewGroup r17 = (ViewGroup) this.g.findViewById(R.id.fl_im_other_container);
        this.o0 = r17;
        r17.setPadding(0, 0, 0, 0);
        this.f895J = (BubbleLinearLayout) this.o0.findViewById(R.id.msg_layout_1);
        this.K = (BubbleLinearLayout) this.o0.findViewById(R.id.msg_layout_2);
        this.n0 = (ViewGroup) findViewById(R.id.fl_im_my_container);
        this.z = (YYTextView) this.o0.findViewById(R.id.game_result_im1_tv);
        this.A = (YYTextView) this.o0.findViewById(R.id.game_result_im2_tv);
        this.B = (YYTextView) this.n0.findViewById(R.id.game_result_im1_tv);
        this.C = (YYTextView) this.n0.findViewById(R.id.game_result_im2_tv);
        this.N = (RecycleImageView) this.o0.findViewById(R.id.game_img);
        this.P = (RecycleImageView) this.o0.findViewById(R.id.game_img_2);
        this.O = (RecycleImageView) this.n0.findViewById(R.id.game_img);
        this.f895J = (BubbleLinearLayout) this.o0.findViewById(R.id.msg_layout_1);
        this.K = (BubbleLinearLayout) this.o0.findViewById(R.id.msg_layout_2);
        BubbleLinearLayout r18 = this.f895J;
        BubbleStyle.ArrowDirection r7 = BubbleStyle.ArrowDirection.Left;
        r18.setArrowDirection(r7);
        this.K.setArrowDirection(r7);
        this.L = (LinearLayout) this.n0.findViewById(R.id.msg_layout_1);
        this.M = (LinearLayout) this.n0.findViewById(R.id.msg_layout_2);
        this.L.setBackgroundDrawable(x0.e(R.drawable.game_result_im_bg_land_left));
        this.M.setBackgroundDrawable(x0.e(R.drawable.game_result_im_bg_land_left));
        this.B = (YYTextView) findViewById(R.id.game_result_im1_tv);
        this.C = (YYTextView) findViewById(R.id.game_result_im2_tv);
        this.E = (ImageView) findViewById(R.id.iv_game_result_light);
        this.e0.setText(x0.k(R.string.more_game));
        this.y = (YYLinearLayout) this.g.findViewById(R.id.ll_target);
        this.e0.setStateListAnimator(x0.j(R.animator.result_btn_selector));
        this.e0.setOnClickListener(new q(this));
        this.e0.setTypeface(FontUtils.b(r2));
        this.b0 = this.h.gc();
        RelativeLayout.LayoutParams r19 = new RelativeLayout.LayoutParams(-2, -2);
        r19.addRule(10);
        r19.setMargins(0, x0.d(R.dimen.ver_game_result_top_padding), 0, 0);
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-2, -2);
        r3.addRule(11);
        int r1 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int r4 = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.b0.measure(r1, r4);
        r3.setMargins(0, this.b0.getMeasuredHeight() + w0.d(30.0f), w0.d(15.0f), 0);
        addView(this.b0, r19);
        addView(this.a0, r3);
        M0();
        N0();
        O0();
        P0();
        com.yy.base.event.kvo.a.a(((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p0(), this, "onMyHeadFrameTypeUpdate");
        DyResLoader.a.k(this.k0, com.yy.game.a.r, new r(this));
        return;
    L8:
        if ((r13.getParent() instanceof ViewGroup) == false) goto L10;
        ((ViewGroup) this.a0.getParent()).removeView(this.a0);
        goto L10
    }

    static /* synthetic */ boolean f0(a r0) {
        return r0.s0;
    }

    static /* synthetic */ boolean g0(a r0, boolean r1) {
        r0.s0 = r1;
        return r1;
    }

    static /* synthetic */ TextView h0(a r0) {
        return r0.c0;
    }

    static /* synthetic */ ViewGroup i0(a r0) {
        return r0.i;
    }

    static /* synthetic */ SVGAImageView j0(a r0) {
        return r0.l0;
    }

    static /* synthetic */ RecycleImageView k0(a r0) {
        return r0.f0;
    }

    static /* synthetic */ SVGAImageView m0(a r0) {
        return r0.m0;
    }

    static /* synthetic */ YYTextView n0(a r0) {
        return r0.w;
    }

    private void n1() {
        ObjectAnimator r0 = com.yy.base.ani.g.b(this.f895J, "scaleX", new float[]{0.0f, 1.3f, 1.0f});
        ObjectAnimator r1 = com.yy.base.ani.g.b(this.f895J, "scaleY", new float[]{0.0f, 1.3f, 1.0f});
        AnimatorSet r2 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r2, this.f895J, "");
        r2.setDuration(500);
        r2.playTogether(new Animator[]{r0, r1});
        r2.setInterpolator(new AccelerateDecelerateInterpolator());
        r2.start();
    }

    static /* synthetic */ YYTextView o0(a r0) {
        return r0.H;
    }

    static /* synthetic */ YYTextView p0(a r0) {
        return r0.I;
    }

    static /* synthetic */ boolean q0(a r0) {
        return r0.W;
    }

    static /* synthetic */ View r0(a r0) {
        return r0.G;
    }

    static /* synthetic */ BubbleLinearLayout t0(a r0) {
        return r0.f895J;
    }

    private void t1() {
        this.f895J.post(new k(this));
    }

    static /* synthetic */ com.yy.game.gamemodule.pkgame.gameresult.l u0(a r0) {
        return r0.h;
    }

    static /* synthetic */ TextView v0(a r0) {
        return r0.d0;
    }

    static /* synthetic */ void w0(a r0) {
        r0.U0();
    }

    static /* synthetic */ SVGAImageView x0(a r0) {
        return r0.j0;
    }

    static /* synthetic */ boolean z0(a r0, Runnable r1) {
        return r0.V0(r1);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void B1(String r1) {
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
        DyResLoader.a.k(this.j0, com.yy.game.a.z, new m(this));
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void F1(UserInfoKS r5, UserInfoKS r6, UserInfoKS r7, UserInfoKS r8) {
        if (r5 == null) goto L10;
        YYTextView r1 = this.H;
        if (r1 == null) goto L7;
        r1.setText(r5.nick);
    L7:
        HeadFrameImageView r2 = this.m;
        if (r2 == null) goto L10;
        com.yy.base.imageloader.g.R(r2.getCircleImageView(), r5.avatar + x1.s(75), com.yy.appbase.ui.utils.b.a(r5.sex));
        this.m.setTag(r5);
    L10:
        if (r6 == null) goto L17;
        YYTextView r9 = this.I;
        if (r9 == null) goto L14;
        r9.setText(r6.nick);
    L14:
        HeadFrameImageView r10 = this.n;
        if (r10 == null) goto L17;
        com.yy.base.imageloader.g.R(r10.getCircleImageView(), r6.avatar + x1.s(75), com.yy.appbase.ui.utils.b.a(r6.sex));
        this.n.setTag(r6);
    L17:
        if (r7 == null) goto L21;
        HeadFrameImageView r11 = this.o;
        if (r11 == null) goto L21;
        com.yy.base.imageloader.g.R(r11.getCircleImageView(), r7.avatar + x1.s(75), com.yy.appbase.ui.utils.b.a(r7.sex));
        this.o.setTag(r7);
    L21:
        if (r8 == null) goto L26;
        HeadFrameImageView r12 = this.p;
        if (r12 == null) goto L27;
        com.yy.base.imageloader.g.R(r12.getCircleImageView(), r8.avatar + x1.s(75), com.yy.appbase.ui.utils.b.a(r8.sex));
        this.p.setTag(r8);
        return;
    L27:
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void G1(boolean r2) {
        if (r2 == false) goto L5;
        this.L.setVisibility(8);
        this.M.setVisibility(8);
        return;
    L5:
        this.f895J.setVisibility(8);
        this.K.setVisibility(8);
    }

    void H1() {
        int[] r1 = new int[2];
        this.v.getLocationInWindow(r1);
        int r2 = r1[0] - ((this.k0.getWidth() / 2) - (this.v.getWidth() / 2));
        int r0 = r1[1] - ((this.k0.getHeight() - this.v.getHeight()) - w0.d(5.0f));
        FrameLayout.LayoutParams r3 = (FrameLayout.LayoutParams) this.k0.getLayoutParams();
        int r4 = this.I.getWidth();
        float r5 = r2;
        if (this.v0 != r5) goto L5;
        return;
    L5:
        if (r4 <= 200) goto L7;
        float r6 = 9.0f;
    L8:
        r3.topMargin = r0 - w0.d(r6);
        this.v0 = r5;
        r3.leftMargin = r2;
        this.k0.setLayoutParams(r3);
        return;
    L7:
        r6 = 10.0f;
        goto L8
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void J1(boolean r2) {
        Z(com.yy.game.a.D, false);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void K1() {
        ImageView r0 = this.E;
        if (r0 == null) goto L5;
        r0.setVisibility(0);
    L5:
        c0(this.c0, this.E);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void L1(String r13, com.yy.hiyo.game.coins.a r14) {
        if (r14 == null) goto L5;
        K0();
        this.r0.c(this.q0, this.p0, this.h0, this.i0, this.g0, r13, r14.c(), r14.a(), r14.b());
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void M1() {
        com.yy.game.gamemodule.pkgame.gameresult.m.a(this);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void M2(EmojiBean r2, int r3) {
        if (r3 != 0) goto L7;
        GameEmotionAnimView r4 = this.Q;
        if (r4 == null) goto L21;
    L5:
        r4.qc(r2);
        return;
    L21:
        return;
    L7:
        if (r3 != 1) goto L12;
        r4 = this.R;
        if (r4 != null) goto L5;
        return;
    L12:
        if (r3 != 2) goto L17;
        r4 = this.S;
        if (r4 != null) goto L5;
        return;
    L17:
        if (r3 != 3) goto L25;
        r4 = this.T;
        if (r4 != null) goto L5;
        return;
    }

    public void N0() {
        View r0 = this.g;
        if (r0 == null) goto L6;
        ViewGroup r1 = (ViewGroup) r0.findViewById(R.id.layout_other);
        this.j = r1;
        this.I = (YYTextView) r1.findViewById(R.id.tv_user_name);
        View r2 = this.j.findViewById(R.id.v_gap);
        this.G = r2;
        r2.setVisibility(8);
        HeadFrameImageView r3 = (HeadFrameImageView) this.j.findViewById(R.id.img_avtor);
        this.n = r3;
        r3.setPivotX(0.5f);
        this.n.setPivotY(0.0f);
        this.r = (RecycleImageView) this.j.findViewById(R.id.iv_crown);
        this.v = (RecycleImageView) this.j.findViewById(R.id.iv_btn_like);
        this.R = (GameEmotionAnimView) this.j.findViewById(R.id.emotion);
        this.v.setVisibility(0);
        this.v.setOnClickListener(new s(this));
        this.n.setOnClickListener(new t(this));
        L0(this.v);
        this.I.setVisibility(8);
        this.n.setOnClickListener(new u(this));
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void R0(int r1) {
        com.yy.game.gamemodule.pkgame.gameresult.m.l(this, r1);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void R1() {
        TextView r0 = this.c0;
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
        com.yy.base.taskexecutor.u.X(new b(this), 300);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void U2() {
        this.c0.setTextSize(2, 18.0f);
        this.e0.setTextSize(2, 18.0f);
        this.c0.setText(x0.k(R.string.game_result_play_with_real_people));
        this.c0.setBackgroundResource(R.drawable.red_round_3_selector);
        this.e0.setText(x0.k(R.string.game_result_practice_again));
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void W0() {
        b0(this.v);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void X0(GameInfo r1, List r2) {
        com.yy.game.gamemodule.pkgame.gameresult.m.o(this, r1, r2);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void Y0(UserInfoKS r1, UserInfoKS r2) {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void Z0() {
        com.yy.base.taskexecutor.u.X(new p(this), 500);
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
        HeadFrameImageView r0 = this.n;
        if (r0 == null) goto L6;
        r0.setHeadFrame(this.h.A(r3));
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void d1() {
        d0();
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void e1(int r1, int r2) {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.BaseResultPager
    public View getOtherBtnLikeView() {
        return this.v;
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
    public /* synthetic */ void k1(boolean r1) {
        com.yy.game.gamemodule.pkgame.gameresult.m.i(this, r1);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void l1(int r3) {
        if (this.h.E8() == false) goto L7;
        this.e0.setVisibility(0);
        return;
    L7:
        if (r3 != IGameService.GAME_FROM.FROM_MATCH.value()) goto L10;
        this.e0.setVisibility(0);
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void m2(GameDef.PKGameInviteStatus r8) {
        this.c0.setEnabled(true);
        if (this.h.E8() == false) goto L6;
        U2();
        return;
    L6:
        this.c0.setTextSize(2, 20.0f);
        this.e0.setTextSize(2, 20.0f);
        if (r8 != GameDef.PKGameInviteStatus.JOIN_GAME) goto L10;
        this.d0.setText(x0.k(R.string.joingame));
        this.d0.setBackgroundResource(R.drawable.green_round_3);
        this.d0.setVisibility(0);
        ObjectAnimator r9 = com.yy.base.ani.g.b(this.d0, "alpha", new float[]{0.0f, 1.0f});
        ObjectAnimator r0 = com.yy.base.ani.g.b(this.c0, "alpha", new float[]{1.0f, 0.0f});
        ObjectAnimator r2 = com.yy.base.ani.g.b(this.d0, "scaleY", new float[]{0.8f, 1.0f});
        ObjectAnimator r3 = com.yy.base.ani.g.b(this.c0, "scaleY", new float[]{1.0f, 0.8f});
        ObjectAnimator r4 = com.yy.base.ani.g.b(this.d0, "scaleX", new float[]{0.8f, 1.0f});
        ObjectAnimator r1 = com.yy.base.ani.g.b(this.c0, "scaleX", new float[]{1.0f, 0.8f});
        AnimatorSet r5 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r5, this, "");
        r5.play(r9).with(r0).with(r2).with(r3).with(r4).with(r1);
        r5.setDuration(150);
        r5.addListener(new l(this));
        r5.start();
        return;
    L10:
        if (r8 != GameDef.PKGameInviteStatus.JOIN_OTHER_GAME) goto L18;
        if (com.yy.base.logger.m.o() == false) goto L14;
    L16:
        this.c0.setText(x0.k(R.string.joingame));
        this.c0.setBackgroundResource(R.drawable.green_round_3);
        return;
    L14:
        if (com.yy.base.logger.m.o() == true) goto L16;
        com.yy.base.logger.m.o();
        goto L16
    L18:
        if (r8 != GameDef.PKGameInviteStatus.PLAY_AGAIN) goto L22;
        this.c0.setText(x0.k(R.string.play_again));
        TextView r10 = this.c0;
        int r6 = R.drawable.red_round_3_selector;
    L20:
        r10.setBackgroundResource(r6);
        return;
    L22:
        if (r8 != GameDef.PKGameInviteStatus.WAIT_OPPOENT) goto L27;
        d0();
        this.c0.setEnabled(false);
        this.c0.setText(x0.k(R.string.wait_for_oppent));
        r10 = this.c0;
        r6 = R.drawable.gary_round_3;
        goto L20
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void n3(boolean r1, String r2, List r3) {
        com.yy.game.gamemodule.pkgame.gameresult.m.n(this, r1, r2, r3);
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
        O1();
    }

    @KvoMethodAnnotation(name = "headFrameType", sourceClass = HeadFrameType.class)
    public void onMyHeadFrameTypeUpdate(com.yy.base.event.kvo.b r3) {
        if (this.m == null) goto L6;
        int r4 = (int) ((HeadFrameType) r3.t()).headFrameType;
        this.m.setHeadFrame(this.h.A(r4));
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void onShow() {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void p1(LinkedList<GameResultMsgBean> r8) {
        if (r8 != null) goto L4;
        return;
    L4:
        if (r8.size() > 0) goto L7;
        return;
    L7:
        if (V0(new h(this, r8)) == false) goto L9;
        return;
    L9:
        U();
        if (r8.size() != 1) goto L24;
        this.K.setVisibility(8);
        GameResultMsgBean r9 = r8.get(0);
        if (p1.G(r9.b()) == false) goto L14;
        this.N.setVisibility(0);
        com.yy.base.imageloader.g.Q(this.N, r9.b());
    L16:
        if (TextUtils.isEmpty(r9.b()) == false) goto L18;
        YYTextView r0 = this.z;
        CharSequence r1 = EmojiManager.INSTANCE.getExpressionString(r9.a().toString());
    L19:
        r0.setText(r1);
        n1();
        this.f895J.setVisibility(0);
        int r10 = r9.a().length();
        RelativeLayout.LayoutParams r2 = (RelativeLayout.LayoutParams) this.f895J.getLayoutParams();
        if (r10 >= 5) goto L22;
        r2.rightMargin = 0;
    L22:
        this.f895J.setLayoutParams(r2);
        return;
    L18:
        r0 = this.z;
        r1 = r9.a();
        goto L19
    L14:
        this.N.setVisibility(8);
        goto L16
    L24:
        if (r8.size() != 2) goto L49;
        this.o0.setVisibility(0);
        GameResultMsgBean r3 = r8.get(1);
        if (p1.G(r3.b()) == false) goto L28;
        this.N.setVisibility(0);
        com.yy.base.imageloader.g.Q(this.N, r3.b());
    L30:
        if (TextUtils.isEmpty(r3.b()) == false) goto L32;
        YYTextView r4 = this.z;
        CharSequence r5 = EmojiManager.INSTANCE.getExpressionString(r3.a().toString());
    L33:
        r4.setText(r5);
        RelativeLayout.LayoutParams r6 = (RelativeLayout.LayoutParams) this.f895J.getLayoutParams();
        if (r3.a().length() >= 5) goto L36;
        r6.rightMargin = 0;
    L37:
        this.f895J.setLayoutParams(r6);
        RelativeLayout.LayoutParams r7 = (RelativeLayout.LayoutParams) this.K.getLayoutParams();
        if (r8.get(0).a().length() >= 5) goto L40;
        r7.rightMargin = 0;
    L41:
        this.K.setLayoutParams(r7);
        if (TextUtils.isEmpty(r8.get(0).b()) == false) goto L44;
        this.P.setVisibility(8);
        this.A.setText(EmojiManager.INSTANCE.getExpressionString(r8.get(0).a().toString()));
    L45:
        this.f895J.setVisibility(0);
        this.K.setVisibility(0);
        n1();
        t1();
        return;
    L44:
        this.P.setVisibility(0);
        this.A.setText(r8.get(0).a());
        com.yy.base.imageloader.g.Q(this.P, r8.get(0).b());
        goto L45
    L40:
        r7.rightMargin = -w0.d(40.0f);
        goto L41
    L36:
        r6.rightMargin = -w0.d(40.0f);
        goto L37
    L32:
        r4 = this.z;
        r5 = r3.a();
        goto L33
    L28:
        this.N.setVisibility(8);
        goto L30
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void r1(boolean r1) {
        com.yy.game.gamemodule.pkgame.gameresult.m.k(this, r1);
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
    public /* bridge */ /* synthetic */ void setPlayAgainEnable(boolean r1) {
        com.yy.game.gamemodule.pkgame.gameresult.m.h(this, r1);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void u2(int r1, int r2, int r3) {
        com.yy.game.gamemodule.pkgame.gameresult.m.b(this, r1, r2, r3);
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
        int r0 = this.h.a2();
        GameDef.GameResult r1 = GameDef.GameResult.GAME_WIN;
        if (r9 != r1) goto L5;
        boolean r4 = true;
    L6:
        P1(r4);
        this.l0.setVisibility(8);
        this.f0.setVisibility(8);
        if (r9 != r1) goto L16;
        if (c1.a() == false) goto L11;
        this.l0.setVisibility(0);
        DyResLoader.a.k(this.l0, com.yy.game.a.f893J, new c(this));
        com.yy.base.taskexecutor.u.X(new d(this, r10, r11), 1000);
    L12:
        if (r0 < 1) goto L38;
        if (r10 == true) goto L39;
        K0();
        this.r0.d();
        this.g0.setBackgroundResource(R.drawable.streak_win_bk);
        this.h0.setVisibility(0);
        this.h0.setText(String.valueOf(r0 + 1));
        this.i0.setText(R.string.winning_streak);
        return;
    L39:
        return;
    L38:
        return;
    L11:
        this.f0.setVisibility(0);
        com.yy.base.imageloader.g.P(this.f0, R.drawable.game_win);
        goto L12
    L16:
        if (r9 != GameDef.GameResult.GAME_LOSE) goto L25;
        if (c1.a() == false) goto L20;
        this.l0.setVisibility(0);
        DyResLoader.a.k(this.l0, com.yy.game.a.o, new e(this));
        Q0(r10, r11);
    L21:
        if (r0 <= 1) goto L41;
        if (r10 == true) goto L42;
    L23:
        K0();
        this.r0.d();
        this.g0.setBackgroundResource(R.drawable.streak_lose_bk);
        this.h0.setVisibility(8);
        this.i0.setText(R.string.losing_streak);
        return;
    L42:
        return;
    L41:
        return;
    L20:
        this.f0.setVisibility(0);
        com.yy.base.imageloader.g.P(this.f0, R.drawable.game_lose);
        goto L21
    L25:
        if (r9 == GameDef.GameResult.GAME_DRAW) goto L27;
        return;
    L27:
        if (com.yy.base.logger.m.o() == true) goto L32;
        if (com.yy.base.logger.m.o() == true) goto L32;
        com.yy.base.logger.m.o();
    L32:
        if (c1.a() == false) goto L34;
        this.l0.setVisibility(0);
        DyResLoader.a.k(this.l0, com.yy.game.a.k, new f(this));
        Q0(r10, r11);
    L35:
        if (r10 == true) goto L45;
        if (r0 > 1) goto L23;
        return;
    L45:
        return;
    L34:
        this.f0.setVisibility(0);
        com.yy.base.imageloader.g.P(this.f0, R.drawable.game_tie);
        goto L35
    L5:
        r4 = false;
        goto L6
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
        this.M.setVisibility(8);
        GameResultMsgBean r6 = r5.get(0);
        this.B.setText(EmojiManager.INSTANCE.getExpressionString(r6.a().toString()));
        n1();
        this.L.setVisibility(0);
        return;
    L6:
        if (r5.size() != 2) goto L10;
        this.n0.setVisibility(0);
        GameResultMsgBean r0 = r5.get(1);
        YYTextView r1 = this.B;
        EmojiManager r3 = EmojiManager.INSTANCE;
        r1.setText(r3.getExpressionString(r0.a().toString()));
        this.C.setText(r3.getExpressionString(r5.get(0).a().toString()));
        this.L.setVisibility(0);
        this.M.setVisibility(0);
        n1();
        t1();
        return;
    }
}
