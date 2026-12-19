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
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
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
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class b extends BaseResultPager implements com.yy.game.gamemodule.pkgame.gameresult.n {
    YYTextView A;
    YYTextView B;
    YYTextView C;
    RecycleImageView D;
    RecycleImageView E;
    RecycleImageView F;
    RecycleImageView G;
    RecycleImageView H;
    YYFrameLayout I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    YYRelativeLayout f896J;
    LinearLayout K;
    LinearLayout L;
    BubbleLinearLayout M;
    BubbleLinearLayout N;
    YYTextView O;
    YYTextView P;
    private GameEmotionAnimView Q;
    private GameEmotionAnimView R;
    private GameEmotionAnimView S;
    private GameEmotionAnimView T;
    TextView U;
    TextView V;
    TextView W;
    SVGAImageView a0;
    SVGAImageView b0;
    SVGAImageView c0;
    SVGAImageView d0;
    RecycleImageView e0;
    View f0;
    com.yy.game.gamemodule.pkgame.gameresult.l g;
    TextView g0;
    private View h;
    TextView h0;
    View i;
    TextView i0;
    View j;
    boolean j0;
    ViewGroup k;
    boolean k0;
    ViewGroup l;
    List<Runnable> l0;
    ViewGroup m;
    private ImageView m0;
    ViewGroup n;
    private View n0;
    HeadFrameImageView o;
    private View o0;
    HeadFrameImageView p;
    private boolean p0;
    HeadFrameImageView q;
    HeadFrameImageView r;
    RecycleImageView s;
    RecycleImageView t;
    RecycleImageView u;
    RecycleImageView v;
    YYTextView w;
    YYTextView x;
    YYLinearLayout y;
    YYTextView z;

    class a implements View.OnClickListener {
        final /* synthetic */ b a;

        /* JADX INFO: renamed from: com.yy.game.gamemodule.pkgame.gameresult.ui.b$a$a, reason: collision with other inner class name */
        class RunnableC0900a implements Runnable {
            final /* synthetic */ a a;

            RunnableC0900a(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.a.g.PH(!x0.k(R.string.joingame).equals(this.a.a.U.getText().toString()));
            }
        }

        a(b r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            if (b.f0(this.a, new RunnableC0900a(this)) == false) goto L5;
            return;
        L5:
            this.a.g.PH(!x0.k(R.string.joingame).equals(this.a.U.getText().toString()));
        }
    }

    /* JADX INFO: renamed from: com.yy.game.gamemodule.pkgame.gameresult.ui.b$b, reason: collision with other inner class name */
    class ViewOnClickListenerC0901b implements View.OnClickListener {
        final /* synthetic */ b a;

        ViewOnClickListenerC0901b(b r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r4) {
            Object r5 = this.a.r.getTag();
            com.yy.game.gamemodule.pkgame.gameresult.l r0 = this.a.g;
            if (r0 != null) goto L5;
            return;
        L5:
            if ((r5 instanceof UserInfoKS) == false) goto L9;
            r0.l0(((UserInfoKS) r5).uid);
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ b a;

        c(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.Z(com.yy.game.a.A, true);
        }
    }

    class d implements Runnable {
        final /* synthetic */ b a;

        d(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            int[] r1 = new int[2];
            this.a.p.getLocationInWindow(r1);
            int r2 = w0.d(150.0f);
            int r3 = ((r1[1] + this.a.p.getHeight()) - w0.d(5.0f)) + w0.d(25.0f);
            int r6 = a1.f().m() - (a1.f().m() / 2);
            RelativeLayout.LayoutParams r7 = (RelativeLayout.LayoutParams) this.a.f896J.getLayoutParams();
            r7.width = r2;
            r7.topMargin = r3;
            r7.leftMargin = r6;
            r7.addRule(9);
            this.a.f896J.setLayoutParams(r7);
            int[] r4 = new int[2];
            this.a.o.getLocationInWindow(r4);
            int r5 = ((r4[0] + (this.a.o.getWidth() / 2)) - w0.d(15.0f)) * 2;
            int r0 = ((r4[1] + this.a.o.getHeight()) - w0.d(5.0f)) + w0.d(25.0f);
            int r8 = w0.d(15.0f);
            RelativeLayout.LayoutParams r9 = (RelativeLayout.LayoutParams) this.a.I.getLayoutParams();
            r9.width = r5;
            r9.topMargin = r0;
            r9.leftMargin = r8;
            this.a.I.setLayoutParams(r9);
            this.a.x0();
        }
    }

    class e implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ b a;

        e(b r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r1) {
            b.g0(this.a);
        }
    }

    class f implements View.OnClickListener {
        final /* synthetic */ b a;

        f(b r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            this.a.a0.I();
            this.a.a0.setVisibility(8);
        }
    }

    class g implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ b a;

        g(b r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r3) {
            com.yy.base.logger.m.d("GameResult2V2Page", "updateResultBG error:" + r3, new Object[0]);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r3) {
            com.yy.base.logger.m.l("GameResult2V2Page", "updateResultBG onFinished", new Object[0]);
            this.a.c0.A();
        }
    }

    class h implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ int b;
        final /* synthetic */ b c;

        class a implements com.yy.framework.core.ui.svga.a {
            final /* synthetic */ h a;

            a(h r1) {
                this.a = r1;
            }

            @Override // com.yy.framework.core.ui.svga.a
            public void onFailed(Exception r3) {
                com.yy.base.logger.m.d("GameResult2V2Page", "new register err:" + r3, new Object[0]);
            }

            @Override // com.yy.framework.core.ui.svga.a
            public void onFinished(z r5) {
                com.yy.base.logger.m.l("GameResult2V2Page", "updateResultBG new register onFinished", new Object[0]);
                h r0 = this.a;
                if (r0.c.d0 == null) goto L10;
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
                this.a.c.d0.setImageDrawable(new com.opensource.svgaplayer.h(r5, r1));
            L8:
                this.a.c.d0.A();
                return;
            }
        }

        h(b r1, boolean r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a == false) goto L15;
            SVGAImageView r0 = this.c.d0;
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

    class i implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ b a;

        i(b r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r2) {
            com.yy.base.logger.m.e("GameResult2V2Page", r2);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r3) {
            com.yy.base.logger.m.l("GameResult2V2Page", "updateResultBG onFinished", new Object[0]);
            this.a.c0.A();
        }
    }

    class j implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ b a;

        j(b r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r2) {
            com.yy.base.logger.m.e("GameResult2V2Page", r2);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r3) {
            com.yy.base.logger.m.l("GameResult2V2Page", "updateResultBG onFinished", new Object[0]);
            this.a.c0.A();
        }
    }

    class k implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ int b;
        final /* synthetic */ b c;

        class a implements com.yy.framework.core.ui.svga.a {
            final /* synthetic */ k a;

            a(k r1) {
                this.a = r1;
            }

            @Override // com.yy.framework.core.ui.svga.a
            public void onFailed(Exception r3) {
                com.yy.base.logger.m.d("GameResult2V2Page", "newRegisterNotWin err:" + r3, new Object[0]);
            }

            @Override // com.yy.framework.core.ui.svga.a
            public void onFinished(z r5) {
                com.yy.base.logger.m.l("GameResult2V2Page", "updateResultBG new register onFinished", new Object[0]);
                k r0 = this.a;
                if (r0.c.d0 == null) goto L10;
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
                this.a.c.d0.setImageDrawable(new com.opensource.svgaplayer.h(r5, r1));
            L8:
                this.a.c.d0.A();
                return;
            }
        }

        k(b r1, boolean r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a == false) goto L15;
            SVGAImageView r0 = this.c.d0;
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

    class l implements Animator.AnimatorListener {
        final /* synthetic */ b a;

        l(b r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            this.a.U.setText(x0.k(R.string.joingame));
            this.a.U.setBackgroundResource(R.drawable.green_round_3);
            this.a.U.setScaleX(1.0f);
            this.a.U.setScaleY(1.0f);
            this.a.U.setAlpha(1.0f);
            this.a.V.setVisibility(8);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r1) {
        }
    }

    class m implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ b a;

        m(b r1) {
            this.a = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator r1) {
            this.a.M.invalidate();
        }
    }

    class n implements Runnable {
        final /* synthetic */ b a;

        class a implements ValueAnimator.AnimatorUpdateListener {
            final /* synthetic */ n a;

            a(n r1) {
                this.a = r1;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator r1) {
                this.a.a.N.invalidate();
            }
        }

        n(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.M.getHeight() <= 0) goto L5;
            int r0 = this.a.M.getHeight();
        L6:
            ObjectAnimator r1 = com.yy.base.ani.g.b(this.a.N, "translationY", new float[]{0.0f, r0});
            ObjectAnimator r2 = com.yy.base.ani.g.b(this.a.N, "alpha", new float[]{1.0f, 0.3f});
            AnimatorSet r3 = com.yy.base.ani.f.a();
            com.yy.base.ani.a.c(r3, this.a.N, "");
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

    class o implements Runnable {
        final /* synthetic */ LinkedList a;
        final /* synthetic */ b b;

        o(b r1, LinkedList r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.p1(this.a);
        }
    }

    class p implements Animator.AnimatorListener {
        final /* synthetic */ b a;

        p(b r1) {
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
            this.a.w.setVisibility(0);
            this.a.O.setVisibility(0);
            this.a.P.setVisibility(0);
            View r4 = b.i0(this.a);
            if (b.h0(this.a) == false) goto L5;
            r0 = 8;
        L5:
            r4.setVisibility(r0);
        }
    }

    class q implements Animator.AnimatorListener {
        final /* synthetic */ b a;

        q(b r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            b r3 = this.a;
            r3.k0 = false;
            List<Runnable> r4 = r3.l0;
            if (r4 != null) goto L5;
            return;
        L5:
            if (r4.isEmpty() == true) goto L20;
            Iterator<Runnable> r5 = this.a.l0.iterator();
        L8:
            if (r5.hasNext() == false) goto L12;
            Runnable r0 = r5.next();
            if (r0 == null) goto L8;
            r0.run();
            goto L8
        L12:
            this.a.l0.clear();
            return;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r1) {
        }
    }

    class r implements View.OnClickListener {
        final /* synthetic */ b a;

        r(b r1) {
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

    class s implements View.OnClickListener {
        final /* synthetic */ b a;

        s(b r1) {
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

    class t implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ b a;

        t(b r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r1) {
        }
    }

    class u implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ b b;

        u(b r1, View r2) {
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

    class v implements View.OnClickListener {
        final /* synthetic */ b a;

        v(b r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.g.C0();
        }
    }

    class w implements View.OnClickListener {
        final /* synthetic */ b a;

        w(b r1) {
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

    class x implements View.OnClickListener {
        final /* synthetic */ b a;

        x(b r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r4) {
            Object r5 = this.a.p.getTag();
            com.yy.game.gamemodule.pkgame.gameresult.l r0 = this.a.g;
            if (r0 != null) goto L5;
            return;
        L5:
            if ((r5 instanceof UserInfoKS) == false) goto L9;
            r0.l0(((UserInfoKS) r5).uid);
            return;
        }
    }

    class y implements View.OnClickListener {
        final /* synthetic */ b a;

        y(b r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r4) {
            Object r5 = this.a.q.getTag();
            com.yy.game.gamemodule.pkgame.gameresult.l r0 = this.a.g;
            if (r0 != null) goto L5;
            return;
        L5:
            if ((r5 instanceof UserInfoKS) == false) goto L9;
            r0.l0(((UserInfoKS) r5).uid);
            return;
        }
    }

    public b(Context r2, com.yy.game.gamemodule.pkgame.gameresult.l r3) {
        super(r2);
        this.j0 = true;
        this.l0 = new ArrayList();
        this.p0 = false;
        this.g = r3;
        createView(r2);
    }

    private void A0(boolean r5) {
        RecycleImageView r0 = this.s;
        int r1 = 0;
        if (r5 == false) goto L5;
        int r3 = 0;
    L6:
        r0.setVisibility(r3);
        RecycleImageView r2 = this.t;
        if (r5 == false) goto L9;
        int r4 = 0;
    L10:
        r2.setVisibility(r4);
        RecycleImageView r6 = this.u;
        if (r5 == false) goto L13;
        int r7 = 8;
    L14:
        r6.setVisibility(r7);
        RecycleImageView r8 = this.v;
        if (r5 == false) goto L17;
        r1 = 8;
    L17:
        r8.setVisibility(r1);
        this.o.getCircleImageView().setBorderColor(x0.b(R.color.game_head_bg_blue));
        this.p.getCircleImageView().setBorderColor(x0.b(R.color.game_head_bg_blue));
        this.q.getCircleImageView().setBorderColor(x0.b(R.color.game_head_bg_read));
        this.r.getCircleImageView().setBorderColor(x0.b(R.color.game_head_bg_read));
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

    static /* synthetic */ boolean f0(b r0, Runnable r1) {
        return r0.t0(r1);
    }

    static /* synthetic */ void g0(b r0) {
        r0.r0();
    }

    static /* synthetic */ boolean h0(b r0) {
        return r0.p0;
    }

    static /* synthetic */ View i0(b r0) {
        return r0.o0;
    }

    private void j0() {
        if (this.f0 != null) goto L8;
        ViewStub r0 = (ViewStub) findViewById(R.id.viewstub_streak_win_area);
        if (r0 == null) goto L9;
        View r1 = r0.inflate().findViewById(R.id.streak_win_area);
        this.f0 = r1;
        this.g0 = (TextView) r1.findViewById(R.id.streak_count);
        this.h0 = (TextView) this.f0.findViewById(R.id.streak_text);
        return;
    L9:
        return;
    }

    private void k0(View r3) {
        ((View) r3.getParent()).post(new u(this, r3));
    }

    private void o0() {
        View r0 = this.h;
        if (r0 == null) goto L6;
        ViewGroup r1 = (ViewGroup) r0.findViewById(R.id.layout_target0);
        this.m = r1;
        r1.findViewById(R.id.tv_user_name).setVisibility(8);
        this.m.findViewById(R.id.img_like).setVisibility(8);
        this.u = (RecycleImageView) this.m.findViewById(R.id.iv_crown);
        this.S = (GameEmotionAnimView) this.m.findViewById(R.id.emotion);
        this.u.setVisibility(8);
        this.q = (HeadFrameImageView) this.m.findViewById(R.id.img_avtor);
        YYTextView r2 = (YYTextView) this.h.findViewById(R.id.tv_vs);
        this.x = r2;
        FontUtils.d(r2, FontUtils.b(FontUtils.FontType.WenYueXinQingNianTi));
        this.q.setOnClickListener(new y(this));
        return;
    }

    private void p0() {
        View r0 = this.h;
        if (r0 == null) goto L6;
        ViewGroup r1 = (ViewGroup) r0.findViewById(R.id.layout_target1);
        this.n = r1;
        r1.findViewById(R.id.tv_user_name).setVisibility(8);
        this.n.findViewById(R.id.img_like).setVisibility(8);
        this.v = (RecycleImageView) this.n.findViewById(R.id.iv_crown);
        this.T = (GameEmotionAnimView) this.n.findViewById(R.id.emotion);
        this.v.setVisibility(8);
        HeadFrameImageView r2 = (HeadFrameImageView) this.n.findViewById(R.id.img_avtor);
        this.r = r2;
        r2.setOnClickListener(new ViewOnClickListenerC0901b(this));
        return;
    }

    private void q0(boolean r2, int r3) {
        com.yy.base.taskexecutor.u.X(new k(this, r2, r3), 1000);
    }

    private void r0() {
        SVGAImageView r0 = this.a0;
        if (r0 == null) goto L6;
        r0.A();
        this.a0.setOnClickListener(new f(this));
        return;
    }

    private boolean t0(Runnable r4) {
        if (this.j0 == false) goto L8;
        this.j0 = false;
        this.k0 = true;
        w0();
    L5:
        this.l0.add(r4);
        return true;
    L8:
        if (this.k0 == true) goto L5;
        return false;
    }

    private void u0() {
        ObjectAnimator r0 = com.yy.base.ani.g.b(this.M, "scaleX", new float[]{0.0f, 1.3f, 1.0f});
        ObjectAnimator r1 = com.yy.base.ani.g.b(this.M, "scaleY", new float[]{0.0f, 1.3f, 1.0f});
        AnimatorSet r2 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r2, this, "");
        r2.setDuration(500);
        r2.playTogether(new Animator[]{r0, r1});
        r2.setInterpolator(new AccelerateDecelerateInterpolator());
        r0.addUpdateListener(new m(this));
        r2.start();
    }

    private void v0() {
        this.M.post(new n(this));
    }

    private void w0() {
        ObjectAnimator r1 = com.yy.base.ani.g.b(this.y, "translationX", new float[]{0.0f, a1.f().m() / 2.0f});
        ObjectAnimator r3 = com.yy.base.ani.g.b(this.y, "alpha", new float[]{1.0f, 0.0f});
        long r9 = 460;
        r1.setDuration(r9);
        r3.setDuration(r9);
        ObjectAnimator r7 = com.yy.base.ani.g.b(this.k, "translationX", new float[]{0.0f, w0.d(62.0f)});
        r7.setDuration(r9);
        com.yy.base.ani.g.b(this.o, "scaleX", new float[]{1.0f, 1.2f}).setDuration(r9);
        com.yy.base.ani.g.b(this.o, "scaleY", new float[]{1.0f, 1.2f}).setDuration(r9);
        ObjectAnimator r0 = ObjectAnimator.ofFloat(this.l, "translationX", new float[]{0.0f, w0.d(107.0f)});
        r0.setDuration(r9);
        com.yy.base.ani.g.b(this.p, "scaleX", new float[]{1.0f, 1.2f}).setDuration(r9);
        com.yy.base.ani.g.b(this.p, "scaleY", new float[]{1.0f, 1.2f}).setDuration(r9);
        ObjectAnimator r4 = com.yy.base.ani.g.b(this.w, "alpha", new float[]{0.0f, 1.0f});
        ObjectAnimator r5 = com.yy.base.ani.g.b(this.O, "alpha", new float[]{0.0f, 1.0f});
        ObjectAnimator r2 = com.yy.base.ani.g.b(this.P, "alpha", new float[]{0.0f, 1.0f});
        r4.addListener(new p(this));
        long r8 = 300;
        r4.setDuration(r8);
        r5.setDuration(r8);
        r2.setDuration(r8);
        AnimatorSet r6 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r6, this, "");
        r6.play(r1).with(r3).with(r7).with(r0).after(160).with(r4).with(r5).with(r2);
        r6.addListener(new q(this));
        r6.start();
    }

    private void z0() {
        post(new d(this));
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
        DyResLoader.a.k(this.a0, com.yy.game.a.z, new e(this));
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void F1(UserInfoKS r5, UserInfoKS r6, UserInfoKS r7, UserInfoKS r8) {
        if (r5 == null) goto L10;
        YYTextView r1 = this.O;
        if (r1 == null) goto L7;
        r1.setText(r5.nick);
    L7:
        HeadFrameImageView r2 = this.o;
        if (r2 == null) goto L10;
        com.yy.base.imageloader.g.R(r2.getCircleImageView(), r5.avatar + x1.s(75), com.yy.appbase.ui.utils.b.a(r5.sex));
        this.o.setTag(r5);
    L10:
        if (r6 == null) goto L17;
        YYTextView r9 = this.P;
        if (r9 == null) goto L14;
        r9.setText(r6.nick);
    L14:
        HeadFrameImageView r10 = this.p;
        if (r10 == null) goto L17;
        com.yy.base.imageloader.g.R(r10.getCircleImageView(), r6.avatar + x1.s(75), com.yy.appbase.ui.utils.b.a(r6.sex));
        this.p.setTag(r6);
    L17:
        if (r7 == null) goto L21;
        HeadFrameImageView r11 = this.q;
        if (r11 == null) goto L21;
        com.yy.base.imageloader.g.R(r11.getCircleImageView(), r7.avatar + x1.s(75), com.yy.appbase.ui.utils.b.a(r7.sex));
        this.q.setTag(r7);
    L21:
        if (r8 == null) goto L26;
        HeadFrameImageView r12 = this.r;
        if (r12 == null) goto L27;
        com.yy.base.imageloader.g.R(r12.getCircleImageView(), r8.avatar + x1.s(75), com.yy.appbase.ui.utils.b.a(r8.sex));
        this.r.setTag(r8);
        return;
    L27:
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void G1(boolean r2) {
        if (r2 == false) goto L5;
        this.K.setVisibility(8);
        this.L.setVisibility(8);
        return;
    L5:
        this.M.setVisibility(8);
        this.N.setVisibility(8);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void J1(boolean r2) {
        Z(com.yy.game.a.D, false);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void K1() {
        ImageView r0 = this.m0;
        if (r0 == null) goto L5;
        r0.setVisibility(0);
    L5:
        c0(this.U, this.m0);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void L1(String r1, com.yy.hiyo.game.coins.a r2) {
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

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void R0(int r1) {
        com.yy.game.gamemodule.pkgame.gameresult.m.l(this, r1);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void R1() {
        TextView r0 = this.U;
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
        com.yy.base.taskexecutor.u.X(new c(this), 300);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void U2() {
        if (e0.j() == false) goto L5;
        this.U.setTextSize(2, 15.0f);
    L6:
        this.W.setTextSize(2, 18.0f);
        this.U.setText(x0.k(R.string.game_result_play_with_real_people));
        this.U.setBackgroundResource(R.drawable.red_round_3_selector);
        this.W.setText(x0.k(R.string.game_result_practice_again));
        return;
    L5:
        this.U.setTextSize(2, 18.0f);
        goto L6
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void W0() {
        b0(this.H);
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
        HeadFrameImageView r0 = this.p;
        if (r0 == null) goto L6;
        r0.setHeadFrame(this.g.A(r3));
        return;
    }

    public void createView(Context r9) {
        View r10 = View.inflate(r9, R.layout.game_result_2v2_layout, null);
        this.h = r10;
        r10.setPadding(0, x0.d(R.dimen.ver_game_result_top_padding), 0, 0);
        addView(this.h, new ViewGroup.LayoutParams(-1, -1));
        if (this.i != null) goto L5;
        this.i = this.g.sm();
    L5:
        View r11 = this.i;
        if (r11 != null) goto L8;
    L10:
        this.i = this.g.sm();
        RelativeLayout.LayoutParams r12 = new RelativeLayout.LayoutParams(-2, -2);
        r12.addRule(12);
        r12.addRule(14);
        r12.setMargins(0, 0, 0, x0.d(R.dimen.game_express_bottom));
        this.U = (TextView) this.h.findViewById(R.id.btn_join);
        this.V = (TextView) this.h.findViewById(R.id.btn_join_tmp);
        TextView r4 = this.U;
        FontUtils.FontType r5 = FontUtils.FontType.WenYueXinQingNianTi;
        r4.setTypeface(FontUtils.b(r5));
        this.U.setStateListAnimator(x0.j(R.animator.result_btn_selector));
        this.U.setOnClickListener(new a(this));
        TextView r6 = (TextView) this.h.findViewById(R.id.btn_change_op);
        this.W = r6;
        r6.setText(x0.k(R.string.more_game));
        this.W.setStateListAnimator(x0.j(R.animator.result_btn_selector));
        this.W.setOnClickListener(new r(this));
        this.W.setTypeface(FontUtils.b(r5));
        addView(this.i, r12);
        this.j = this.g.gc();
        RelativeLayout.LayoutParams r13 = new RelativeLayout.LayoutParams(-1, -2);
        r13.addRule(10);
        r13.setMargins(0, x0.d(R.dimen.ver_game_result_top_padding), 0, 0);
        addView(this.j, r13);
        this.c0 = (SVGAImageView) this.h.findViewById(R.id.svg_back);
        SVGAImageView r14 = (SVGAImageView) this.h.findViewById(R.id.svga_new_result);
        this.d0 = r14;
        r14.setClearsAfterStop(false);
        this.e0 = (RecycleImageView) this.h.findViewById(R.id.img_back);
        this.a0 = (SVGAImageView) this.h.findViewById(R.id.svg_like);
        this.b0 = (SVGAImageView) this.h.findViewById(R.id.svg_like_success);
        this.c0.setFillMode(SVGAImageView.FillMode.Forward);
        this.c0.setClearsAfterStop(false);
        this.f896J = (YYRelativeLayout) findViewById(R.id.fl_im_other_container);
        this.I = (YYFrameLayout) findViewById(R.id.fl_im_my_container);
        this.z = (YYTextView) this.f896J.findViewById(R.id.game_result_im1_tv);
        this.A = (YYTextView) this.f896J.findViewById(R.id.game_result_im2_tv);
        this.B = (YYTextView) this.I.findViewById(R.id.game_result_im1_tv);
        this.C = (YYTextView) this.I.findViewById(R.id.game_result_im2_tv);
        this.D = (RecycleImageView) this.f896J.findViewById(R.id.game_img);
        this.F = (RecycleImageView) this.f896J.findViewById(R.id.game_img_2);
        this.E = (RecycleImageView) this.I.findViewById(R.id.game_img);
        this.M = (BubbleLinearLayout) this.f896J.findViewById(R.id.msg_layout_1);
        this.N = (BubbleLinearLayout) this.f896J.findViewById(R.id.msg_layout_2);
        this.K = (LinearLayout) this.I.findViewById(R.id.msg_layout_1);
        this.L = (LinearLayout) this.I.findViewById(R.id.msg_layout_2);
        this.i0 = (TextView) findViewById(R.id.tv_continue);
        this.m0 = (ImageView) findViewById(R.id.iv_game_result_light);
        this.i0.setTypeface(FontUtils.b(r5));
        this.i0.setOnClickListener(new s(this));
        this.i0.setVisibility(8);
        this.y = (YYLinearLayout) this.h.findViewById(R.id.ll_target);
        m0();
        n0();
        o0();
        p0();
        DyResLoader.a.k(this.b0, com.yy.game.a.r, new t(this));
        return;
    L8:
        if ((r11.getParent() instanceof ViewGroup) == false) goto L10;
        ((ViewGroup) this.i.getParent()).removeView(this.i);
        goto L10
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
        return this.H;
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
        if (this.g.E8() == false) goto L6;
        this.W.setVisibility(0);
        this.i0.setVisibility(8);
        return;
    L6:
        IGameService.GAME_FROM.FROM_MATCH.value();
        this.W.setVisibility(0);
    }

    public void m0() {
        View r0 = this.h;
        if (r0 == null) goto L6;
        ViewGroup r1 = (ViewGroup) r0.findViewById(R.id.layout_mine);
        this.k = r1;
        this.O = (YYTextView) r1.findViewById(R.id.tv_user_name);
        View r2 = this.k.findViewById(R.id.v_gap);
        this.n0 = r2;
        r2.setVisibility(8);
        HeadFrameImageView r3 = (HeadFrameImageView) this.k.findViewById(R.id.img_avtor);
        this.o = r3;
        r3.setPivotX(0.5f);
        this.o.setPivotY(0.0f);
        this.s = (RecycleImageView) this.k.findViewById(R.id.iv_crown);
        this.G = (RecycleImageView) this.k.findViewById(R.id.img_like);
        this.Q = (GameEmotionAnimView) this.k.findViewById(R.id.emotion);
        this.O.setVisibility(8);
        this.G.setVisibility(8);
        YYTextView r4 = (YYTextView) this.h.findViewById(R.id.tv_and);
        this.w = r4;
        r4.setVisibility(4);
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void m2(GameDef.PKGameInviteStatus r8) {
        this.U.setEnabled(true);
        if (this.g.E8() == false) goto L6;
        U2();
        return;
    L6:
        this.U.setTextSize(2, 20.0f);
        this.W.setTextSize(2, 20.0f);
        if (r8 != GameDef.PKGameInviteStatus.JOIN_GAME) goto L10;
        this.V.setText(x0.k(R.string.joingame));
        this.V.setBackgroundResource(R.drawable.green_round_3);
        this.V.setVisibility(0);
        ObjectAnimator r9 = com.yy.base.ani.g.b(this.V, "alpha", new float[]{0.0f, 1.0f});
        ObjectAnimator r0 = com.yy.base.ani.g.b(this.U, "alpha", new float[]{1.0f, 0.0f});
        ObjectAnimator r2 = com.yy.base.ani.g.b(this.V, "scaleY", new float[]{0.8f, 1.0f});
        ObjectAnimator r3 = com.yy.base.ani.g.b(this.U, "scaleY", new float[]{1.0f, 0.8f});
        ObjectAnimator r4 = com.yy.base.ani.g.b(this.V, "scaleX", new float[]{0.8f, 1.0f});
        ObjectAnimator r1 = com.yy.base.ani.g.b(this.U, "scaleX", new float[]{1.0f, 0.8f});
        AnimatorSet r5 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r5, this, "");
        r5.play(r9).with(r0).with(r2).with(r3).with(r4).with(r1);
        r5.setDuration(150);
        r5.addListener(new l(this));
        r5.start();
        return;
    L10:
        if (r8 != GameDef.PKGameInviteStatus.JOIN_OTHER_GAME) goto L13;
        com.yy.base.logger.m.o();
        this.U.setText(x0.k(R.string.joingame));
        this.U.setBackgroundResource(R.drawable.green_round_3);
        return;
    L13:
        if (r8 != GameDef.PKGameInviteStatus.PLAY_AGAIN) goto L17;
        this.U.setText(x0.k(R.string.play_again));
        TextView r10 = this.U;
        int r6 = R.drawable.red_round_3_selector;
    L15:
        r10.setBackgroundResource(r6);
        return;
    L17:
        if (r8 != GameDef.PKGameInviteStatus.WAIT_OPPOENT) goto L22;
        d0();
        this.U.setEnabled(false);
        this.U.setText(x0.k(R.string.wait_for_oppent));
        r10 = this.U;
        r6 = R.drawable.gary_round_3;
        goto L15
    }

    public void n0() {
        View r0 = this.h;
        if (r0 == null) goto L6;
        ViewGroup r1 = (ViewGroup) r0.findViewById(R.id.layout_other);
        this.l = r1;
        this.P = (YYTextView) r1.findViewById(R.id.tv_user_name);
        View r2 = this.l.findViewById(R.id.v_gap);
        this.o0 = r2;
        r2.setVisibility(8);
        HeadFrameImageView r3 = (HeadFrameImageView) this.l.findViewById(R.id.img_avtor);
        this.p = r3;
        r3.setPivotX(0.5f);
        this.p.setPivotY(0.0f);
        this.t = (RecycleImageView) this.l.findViewById(R.id.iv_crown);
        this.H = (RecycleImageView) this.l.findViewById(R.id.iv_btn_like);
        this.R = (GameEmotionAnimView) this.l.findViewById(R.id.emotion);
        this.H.setVisibility(0);
        this.H.setOnClickListener(new v(this));
        this.p.setOnClickListener(new w(this));
        k0(this.H);
        this.M.setArrowTo(this.P);
        this.N.setArrowTo(this.P);
        this.P.setVisibility(8);
        this.p.setOnClickListener(new x(this));
        return;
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
        com.yy.weight.bubble.g r0 = this.a;
        if (r0 == null) goto L6;
        r0.dismiss();
        return;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
        z0();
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
        if (t0(new o(this, r8)) == false) goto L9;
        return;
    L9:
        U();
        if (r8.size() != 1) goto L24;
        this.N.setVisibility(8);
        GameResultMsgBean r9 = r8.get(0);
        if (p1.G(r9.b()) == false) goto L14;
        this.D.setVisibility(0);
        com.yy.base.imageloader.g.Q(this.D, r9.b());
    L16:
        if (TextUtils.isEmpty(r9.b()) == false) goto L18;
        YYTextView r0 = this.z;
        CharSequence r1 = EmojiManager.INSTANCE.getExpressionString(r9.a().toString());
    L19:
        r0.setText(r1);
        u0();
        this.M.setVisibility(0);
        int r10 = r9.a().length();
        RelativeLayout.LayoutParams r2 = (RelativeLayout.LayoutParams) this.M.getLayoutParams();
        if (r10 >= 5) goto L22;
        r2.rightMargin = 0;
    L22:
        this.M.setLayoutParams(r2);
        return;
    L18:
        r0 = this.z;
        r1 = r9.a();
        goto L19
    L14:
        this.D.setVisibility(8);
        goto L16
    L24:
        if (r8.size() != 2) goto L49;
        this.f896J.setVisibility(0);
        GameResultMsgBean r3 = r8.get(1);
        if (p1.G(r3.b()) == false) goto L28;
        this.D.setVisibility(0);
        com.yy.base.imageloader.g.Q(this.D, r3.b());
    L30:
        if (TextUtils.isEmpty(r3.b()) == false) goto L32;
        YYTextView r4 = this.z;
        CharSequence r5 = EmojiManager.INSTANCE.getExpressionString(r3.a().toString());
    L33:
        r4.setText(r5);
        RelativeLayout.LayoutParams r6 = (RelativeLayout.LayoutParams) this.M.getLayoutParams();
        if (r3.a().length() >= 5) goto L36;
        r6.rightMargin = 0;
    L37:
        this.M.setLayoutParams(r6);
        RelativeLayout.LayoutParams r7 = (RelativeLayout.LayoutParams) this.N.getLayoutParams();
        if (r8.get(0).a().length() >= 5) goto L40;
        r7.rightMargin = 0;
    L41:
        this.N.setLayoutParams(r7);
        if (TextUtils.isEmpty(r8.get(0).b()) == false) goto L44;
        this.F.setVisibility(8);
        this.A.setText(EmojiManager.INSTANCE.getExpressionString(r8.get(0).a().toString()));
    L45:
        this.M.setVisibility(0);
        this.N.setVisibility(0);
        u0();
        v0();
        return;
    L44:
        this.F.setVisibility(0);
        this.A.setText(r8.get(0).a());
        com.yy.base.imageloader.g.Q(this.F, r8.get(0).b());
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
        this.D.setVisibility(8);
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

    void x0() {
        int[] r1 = new int[2];
        this.H.getLocationInWindow(r1);
        int r2 = r1[0] - ((this.b0.getWidth() / 2) - (this.H.getWidth() / 2));
        int r0 = r1[1] - ((this.b0.getHeight() - this.H.getHeight()) - w0.d(5.0f));
        RelativeLayout.LayoutParams r3 = (RelativeLayout.LayoutParams) this.b0.getLayoutParams();
        if (this.P.getWidth() <= 200) goto L5;
        float r4 = 9.0f;
    L6:
        r3.topMargin = r0 - w0.d(r4);
        r3.leftMargin = r2;
        this.b0.setLayoutParams(r3);
        return;
    L5:
        r4 = 10.0f;
        goto L6
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void x1(GameDef.GameResult r9, boolean r10, int r11) {
        int r0 = this.g.a2();
        GameDef.GameResult r1 = GameDef.GameResult.GAME_WIN;
        if (r9 != r1) goto L5;
        boolean r4 = true;
    L6:
        A0(r4);
        if (r9 != r1) goto L16;
        if (c1.a() == false) goto L11;
        this.c0.setVisibility(0);
        DyResLoader.a.k(this.c0, com.yy.game.a.I, new g(this));
        com.yy.base.taskexecutor.u.X(new h(this, r10, r11), 1000);
    L12:
        if (r0 < 1) goto L33;
        if (r10 == true) goto L34;
        j0();
        this.f0.setBackgroundResource(R.drawable.streak_win_bk);
        this.g0.setVisibility(0);
        this.g0.setText(String.valueOf(r0 + 1));
        this.h0.setText(R.string.winning_streak);
        return;
    L34:
        return;
    L33:
        return;
    L11:
        this.e0.setVisibility(0);
        com.yy.base.imageloader.g.P(this.e0, R.drawable.game_win);
        goto L12
    L16:
        if (r9 != GameDef.GameResult.GAME_LOSE) goto L25;
        if (c1.a() == false) goto L20;
        this.c0.setVisibility(0);
        DyResLoader.a.k(this.c0, com.yy.game.a.n, new i(this));
        q0(r10, r11);
    L21:
        if (r0 <= 1) goto L36;
        if (r10 == true) goto L37;
    L23:
        j0();
        this.f0.setBackgroundResource(R.drawable.streak_lose_bk);
        this.g0.setVisibility(8);
        this.h0.setText(R.string.losing_streak);
        return;
    L37:
        return;
    L36:
        return;
    L20:
        this.e0.setVisibility(0);
        com.yy.base.imageloader.g.P(this.e0, R.drawable.game_lose);
        goto L21
    L25:
        if (r9 != GameDef.GameResult.GAME_DRAW) goto L39;
        com.yy.base.logger.m.o();
        if (c1.a() == false) goto L29;
        this.c0.setVisibility(0);
        DyResLoader.a.k(this.c0, com.yy.game.a.j, new j(this));
        q0(r10, r11);
    L30:
        if (r10 == true) goto L40;
        if (r0 > 1) goto L23;
        return;
    L40:
        return;
    L29:
        this.e0.setVisibility(0);
        com.yy.base.imageloader.g.P(this.e0, R.drawable.game_tie);
        goto L30
    L39:
        return;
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
        this.L.setVisibility(8);
        GameResultMsgBean r6 = r5.get(0);
        this.B.setText(EmojiManager.INSTANCE.getExpressionString(r6.a().toString()));
        u0();
        this.K.setVisibility(0);
        return;
    L6:
        if (r5.size() != 2) goto L10;
        this.I.setVisibility(0);
        GameResultMsgBean r0 = r5.get(1);
        YYTextView r1 = this.B;
        EmojiManager r3 = EmojiManager.INSTANCE;
        r1.setText(r3.getExpressionString(r0.a().toString()));
        this.C.setText(r3.getExpressionString(r5.get(0).a().toString()));
        this.K.setVisibility(0);
        this.L.setVisibility(0);
        u0();
        v0();
        return;
    }
}
