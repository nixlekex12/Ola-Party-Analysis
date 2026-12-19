package com.yy.game.gamemodule.pkgame.gameresult.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.text.Html;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.LayoutInflater;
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
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.transition.AutoTransition;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.kvo.HeadFrameType;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.c1;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.game.gamemodule.pkgame.gameresult.GameResultTipsManager;
import com.yy.game.wight.GameEmotionAnimView;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.emotion.base.emoji.EmojiManager;
import com.yy.hiyo.game.base.BarrageInfo;
import com.yy.hiyo.game.base.DR;
import com.yy.hiyo.game.base.bean.GameDef;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.framework.bean.EmojiBean;
import com.yy.hiyo.game.framework.bean.GameCooperationRank;
import com.yy.hiyo.game.framework.bean.GameResultMsgBean;
import com.yy.hiyo.game.service.IGameService;
import com.yy.weight.bubble.BubbleLinearLayout;
import com.yy.weight.bubble.RelativePos;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class j extends BaseResultPager implements com.yy.game.gamemodule.pkgame.gameresult.n {
    private TextView A;
    private YYImageView A0;
    private LinearLayout B;
    private LinearLayout C;
    private GameEmotionAnimView D;
    private GameEmotionAnimView E;
    private TextView F;
    private TextView G;
    private TextView H;
    private RecycleImageView I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private View f899J;
    private TextView K;
    private TextView L;
    private YYRelativeLayout M;
    private RecycleImageView N;
    private SVGAImageView O;
    private SVGAImageView P;
    private SVGAImageView Q;
    private SVGAImageView R;
    private com.yy.weight.bubble.g S;
    private BubbleLinearLayout T;
    private YYTextView U;
    private Random V;
    private ImageView W;
    private YYTextView a0;
    private SVGAImageView b0;
    private com.yy.game.gamemodule.pkgame.gameresult.a c0;
    private boolean d0;
    private SVGAImageView e0;
    private int f0;
    private boolean g;
    private YYTextView g0;
    private View h;
    private YYTextView h0;
    private com.yy.game.gamemodule.pkgame.gameresult.l i;
    private YYConstraintLayout i0;
    private TextView j;
    private YYTextView j0;
    private TextView k;
    private YYTextView k0;
    private TextView l;
    private View l0;
    private ViewGroup m;
    private View m0;
    private ViewGroup n;
    private boolean n0;
    private HeadFrameImageView o;
    private GameInfo o0;
    private HeadFrameImageView p;
    private RecycleImageView p0;
    private View q;
    private RecycleImageView q0;
    private View r;
    private long r0;
    private TextView s;
    private RecycleImageView s0;
    private TextView t;
    private RecycleImageView t0;
    private RecycleImageView u;
    private YYImageView u0;
    private RecycleImageView v;
    private YYImageView v0;
    private LinearLayout w;
    private View w0;
    private LinearLayout x;
    private YYTextView x0;
    private FrameLayout y;
    private YYTextView y0;
    private TextView z;
    private YYImageView z0;

    class a implements Runnable {
        final /* synthetic */ j a;

        a(j r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.Z(com.yy.game.a.A, true);
        }
    }

    class a0 implements View.OnClickListener {
        final /* synthetic */ j a;

        a0(j r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            j.I0(this.a);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023779").p("function_id", "my_cions_click"));
        }
    }

    class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ j a;

        class a extends com.yy.base.taskexecutor.u.i {
            final /* synthetic */ Exception a;
            final /* synthetic */ b b;

            a(b r1, Exception r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (j.K0(this.b.a) != null) goto L5;
                return;
            L5:
                j.K0(this.b.a).setVisibility(0);
                com.yy.base.imageloader.g.P(j.K0(this.b.a), R.drawable.game_win);
                com.yy.base.logger.m.e("GameResultLandPager", this.a);
            }
        }

        b(j r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r2) {
            com.yy.base.taskexecutor.u.W(new a(this, r2));
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(com.opensource.svgaplayer.z r3) {
            com.yy.base.logger.m.l("GameResultLandPager", "updateResultBG onFinished", new Object[0]);
            j.J0(this.a).A();
        }
    }

    class b0 implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ TextView b;
        final /* synthetic */ j c;

        b0(j r1, boolean r2, TextView r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.yy.appbase.util.u.j(this.c) == false) goto L5;
            return;
        L5:
            ViewGroup r0 = (ViewGroup) j.H0(this.c).getParent();
            int r1 = w0.d(50.0f);
            int r2 = (r0.getWidth() - j.H0(this.c).getRight()) - r1;
            if (this.a == false) goto L8;
            int r3 = w0.d(64.0f);
        L9:
            int r4 = r2 - r3;
            this.b.setMaxWidth(r4);
            return;
        L8:
            r3 = 10;
            goto L9
        }
    }

    class c implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ int b;
        final /* synthetic */ j c;

        class a implements com.yy.framework.core.ui.svga.a {
            final /* synthetic */ c a;

            a(c r1) {
                this.a = r1;
            }

            @Override // com.yy.framework.core.ui.svga.a
            public void onFailed(Exception r2) {
                com.yy.base.logger.m.e("GameResultLandPager", r2);
            }

            @Override // com.yy.framework.core.ui.svga.a
            public void onFinished(com.opensource.svgaplayer.z r5) {
                com.yy.base.logger.m.l("GameResultLandPager", "updateResultBG new register onFinished", new Object[0]);
                if (j.i0(this.a.c) == null) goto L10;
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
                j.i0(this.a.c).setImageDrawable(new com.opensource.svgaplayer.h(r5, r0));
            L8:
                j.i0(this.a.c).A();
                return;
            }
        }

        c(j r1, boolean r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a == true) goto L5;
            return;
        L5:
            if (j.i0(this.c) == null) goto L16;
            int r0 = this.b;
            if (r0 != 0) goto L10;
            com.yy.hiyo.dyres.inner.d r1 = com.yy.game.a.q;
        L13:
            DyResLoader.a.k(j.i0(this.c), r1, new a(this));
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

    class d implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ j a;

        class a extends com.yy.base.taskexecutor.u.i {
            final /* synthetic */ Exception a;
            final /* synthetic */ d b;

            a(d r1, Exception r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (j.K0(this.b.a) != null) goto L5;
                return;
            L5:
                j.K0(this.b.a).setVisibility(0);
                com.yy.base.imageloader.g.P(j.K0(this.b.a), R.drawable.game_lose);
                com.yy.base.logger.m.e("GameResultLandPager", this.a);
            }
        }

        d(j r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r2) {
            com.yy.base.taskexecutor.u.W(new a(this, r2));
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(com.opensource.svgaplayer.z r3) {
            com.yy.base.logger.m.l("GameResultLandPager", "updateResultBG onFinished", new Object[0]);
            j.J0(this.a).A();
        }
    }

    class e implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ j a;

        class a extends com.yy.base.taskexecutor.u.i {
            final /* synthetic */ Exception a;
            final /* synthetic */ e b;

            a(e r1, Exception r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (j.K0(this.b.a) != null) goto L5;
                return;
            L5:
                j.K0(this.b.a).setVisibility(0);
                com.yy.base.imageloader.g.P(j.K0(this.b.a), R.drawable.game_tie);
                com.yy.base.logger.m.e("GameResultLandPager", this.a);
            }
        }

        e(j r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r2) {
            com.yy.base.taskexecutor.u.W(new a(this, r2));
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(com.opensource.svgaplayer.z r3) {
            if (j.J0(this.a) == null) goto L6;
            com.yy.base.logger.m.l("GameResultLandPager", "updateResultBG onFinished", new Object[0]);
            j.J0(this.a).A();
            return;
        }
    }

    class f implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ int b;
        final /* synthetic */ j c;

        class a implements com.yy.framework.core.ui.svga.a {
            final /* synthetic */ f a;

            a(f r1) {
                this.a = r1;
            }

            @Override // com.yy.framework.core.ui.svga.a
            public void onFailed(Exception r2) {
                com.yy.base.logger.m.e("GameResultLandPager", r2);
            }

            @Override // com.yy.framework.core.ui.svga.a
            public void onFinished(com.opensource.svgaplayer.z r5) {
                com.yy.base.logger.m.l("GameResultLandPager", "updateResultBG new register onFinished", new Object[0]);
                if (j.i0(this.a.c) == null) goto L10;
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
                j.i0(this.a.c).setImageDrawable(new com.opensource.svgaplayer.h(r5, r0));
            L8:
                j.i0(this.a.c).A();
                return;
            }
        }

        f(j r1, boolean r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a == true) goto L5;
            return;
        L5:
            if (j.i0(this.c) == null) goto L16;
            int r0 = this.b;
            if (r0 != 0) goto L10;
            com.yy.hiyo.dyres.inner.d r1 = com.yy.game.a.p;
        L13:
            DyResLoader.a.k(j.i0(this.c), r1, new a(this));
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

    class g implements Runnable {
        final /* synthetic */ j a;

        g(j r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (j.j0(this.a).getHeight() <= 0) goto L5;
            int r0 = j.j0(this.a).getHeight();
        L7:
            if (j.k0(this.a).getVisibility() != 8) goto L9;
            r0 = w0.d(40.0f);
        L9:
            ObjectAnimator r1 = com.yy.base.ani.g.b(j.m0(this.a), "translationY", new float[]{0.0f, r0});
            ObjectAnimator r2 = com.yy.base.ani.g.b(j.m0(this.a), "alpha", new float[]{1.0f, 0.3f});
            AnimatorSet r3 = com.yy.base.ani.f.a();
            com.yy.base.ani.a.c(r3, this.a, "");
            r3.setDuration(300);
            r3.playTogether(new Animator[]{r1, r2});
            r3.start();
            return;
        L5:
            r0 = w0.d(40.0f);
            goto L7
        }
    }

    class h implements Animator.AnimatorListener {
        final /* synthetic */ j a;

        h(j r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            j.h0(this.a).setText(x0.k(R.string.joingame));
            j.h0(this.a).setBackgroundResource(R.drawable.green_round_3);
            j.h0(this.a).setScaleX(1.0f);
            j.h0(this.a).setScaleY(1.0f);
            j.h0(this.a).setAlpha(1.0f);
            j.n0(this.a).setVisibility(8);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r1) {
        }
    }

    class i implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ j a;

        i(j r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(com.opensource.svgaplayer.z r1) {
            j.o0(this.a);
        }
    }

    /* JADX INFO: renamed from: com.yy.game.gamemodule.pkgame.gameresult.ui.j$j, reason: collision with other inner class name */
    class ViewOnClickListenerC0904j implements View.OnClickListener {
        final /* synthetic */ j a;

        ViewOnClickListenerC0904j(j r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            j.p0(this.a).I();
            j.p0(this.a).setVisibility(8);
        }
    }

    class k implements View.OnClickListener {
        final /* synthetic */ j a;

        k(j r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            if (j.f0(this.a) == false) goto L5;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023779").p("function_id", "play_again_pop_click"));
        L5:
            j.u0(this.a).PH(!x0.k(R.string.joingame).equals(j.h0(this.a).getText().toString()));
        }
    }

    class l implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ j b;

        l(j r1, View r2) {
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

    class m implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ j b;

        m(j r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            j.q0(this.b).setVisibility(0);
            j.r0(this.b).setText(this.a);
            RelativePos r0 = new RelativePos(2, 0);
            j.t0(this.b).s(j.H0(this.b), r0, 10, 0);
        }
    }

    class n implements Runnable {
        final /* synthetic */ j a;

        n(j r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            String r0 = GameResultTipsManager.Instance.getPlayAgainTips();
            if (TextUtils.isEmpty(r0) == false) goto L5;
            return;
        L5:
            if (j.h0(this.a) == null) goto L9;
            j.g0(this.a, true);
            j.h0(this.a).setText(r0);
            this.a.K1();
            return;
        }
    }

    class o implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ String a;
        final /* synthetic */ com.yy.hiyo.game.coins.a b;
        final /* synthetic */ j c;

        class a implements com.opensource.svgaplayer.e {
            final /* synthetic */ o a;

            a(o r1) {
                this.a = r1;
            }

            @Override // com.opensource.svgaplayer.e
            public void b(int r1, double r2) {
                if (r1 == 56) goto L5;
                return;
            L5:
                if (j.w0(this.a.c) == true) goto L9;
                j.x0(this.a.c, true);
                o r3 = this.a;
                r3.c.S1(r3.a);
                o r4 = this.a;
                j.z0(r4.c, r4.b);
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

        o(j r1, String r2, com.yy.hiyo.game.coins.a r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(com.opensource.svgaplayer.z r3) {
            if (j.v0(this.c) == null) goto L6;
            j.v0(this.c).A();
            j.x0(this.c, false);
            ((com.yy.hiyo.game.service.e) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.e.class)).play("coinEnterPool");
            com.yy.base.logger.m.l("GameResultLandPager", "showCoinResult start svga", new Object[0]);
            j.v0(this.c).setCallback(new a(this));
            return;
        }
    }

    class p extends AnimatorListenerAdapter {
        final /* synthetic */ String a;
        final /* synthetic */ int b;
        final /* synthetic */ j c;

        p(j r1, String r2, int r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            super.onAnimationEnd(r2);
            j.A0(this.c).setText(this.a);
            j.B0(this.c, this.b);
        }
    }

    class q implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ String a;
        final /* synthetic */ j b;

        q(j r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator r4) {
            j.A0(this.b).setText(this.a + r4.getAnimatedValue().toString());
        }
    }

    class r extends AnimatorListenerAdapter {
        final /* synthetic */ boolean a;
        final /* synthetic */ YYTextView b;
        final /* synthetic */ j c;

        r(j r1, boolean r2, YYTextView r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r3) {
            super.onAnimationEnd(r3);
            if (this.a == false) goto L6;
            long r0 = ((com.yy.hiyo.coins.base.g) ServiceManagerProxy.d().U(com.yy.hiyo.coins.base.g.class)).CL().gameCoinCount;
            this.b.setText(String.valueOf(r0));
            return;
        }
    }

    class s implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ YYTextView a;
        final /* synthetic */ j b;

        s(j r1, YYTextView r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator r2) {
            this.a.setText(r2.getAnimatedValue().toString());
        }
    }

    class t extends AnimatorListenerAdapter {
        final /* synthetic */ String a;
        final /* synthetic */ j b;

        t(j r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            super.onAnimationEnd(r2);
            j.A0(this.b).setVisibility(8);
            this.b.O1(this.a);
        }
    }

    class u implements View.OnClickListener {
        final /* synthetic */ boolean a;
        final /* synthetic */ j b;

        u(j r1, boolean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (j.E0(this.b) == false) goto L6;
        L4:
            j.u0(this.b).vB();
            return;
        L6:
            if (j.u0(this.b).E8() == false) goto L10;
            j.u0(this.b).xh();
            return;
        L10:
            if (this.a == true) goto L4;
            j.u0(this.b).BK();
            j.u0(this.b).i2("more_game");
        }
    }

    class v implements com.yy.hiyo.dyres.api.b {
        final /* synthetic */ j a;

        v(j r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void a(@NotNull String r3) {
            if (com.yy.base.utils.r.e(r3) == true) goto L10;
            Bitmap r4 = com.yy.base.imageloader.o.c(r3, com.yy.base.imageloader.d.b(), false);
            if (r4 != null) goto L8;
            com.yy.base.logger.m.l("GameResultLandPager", "DyResLoader.game_result_avatar bitmap is null", new Object[0]);
            return;
        L8:
            j.F0(this.a).setImageBitmap(r4);
            j.F0(this.a).setVisibility(0);
            return;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void onFailed(@NotNull String r3) {
            com.yy.base.logger.m.d("GameResultLandPager", r3, new Object[0]);
        }
    }

    class w implements com.yy.hiyo.dyres.api.b {
        final /* synthetic */ j a;

        w(j r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void a(@NotNull String r3) {
            if (com.yy.base.utils.r.e(r3) == true) goto L10;
            Bitmap r4 = com.yy.base.imageloader.o.c(r3, com.yy.base.imageloader.d.b(), false);
            if (r4 != null) goto L8;
            com.yy.base.logger.m.l("GameResultLandPager", "DyResLoader.bg_game_coins_result_land bitmap is null", new Object[0]);
            return;
        L8:
            BitmapDrawable r0 = new BitmapDrawable(r4);
            j.G0(this.a).setBackgroundDrawable(r0);
            return;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void onFailed(@NotNull String r3) {
            com.yy.base.logger.m.d("GameResultLandPager", r3, new Object[0]);
        }
    }

    class x implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ j a;

        x(j r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(com.opensource.svgaplayer.z r1) {
        }
    }

    class y implements View.OnClickListener {
        final /* synthetic */ j a;

        y(j r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            j.u0(this.a).C0();
        }
    }

    class z implements View.OnClickListener {
        final /* synthetic */ j a;

        z(j r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r4) {
            if (j.u0(this.a) == null) goto L8;
            Object r5 = j.H0(this.a).getTag();
            if ((r5 instanceof UserInfoKS) == false) goto L9;
            j.u0(this.a).l0(((UserInfoKS) r5).uid);
            return;
        L9:
            return;
        }
    }

    public j(Context r2, com.yy.game.gamemodule.pkgame.gameresult.l r3, GameInfo r4) {
        super(r2);
        this.c0 = new com.yy.game.gamemodule.pkgame.gameresult.a();
        this.d0 = false;
        this.i = r3;
        this.o0 = r4;
        if (r4 == null) goto L5;
        this.g = r4.isGoldGame();
    L5:
        createView(r2);
    }

    static /* synthetic */ YYTextView A0(j r0) {
        return r0.h0;
    }

    static /* synthetic */ void B0(j r0, int r1) {
        r0.P1(r1);
    }

    private void C1() {
        SVGAImageView r0 = this.O;
        if (r0 == null) goto L6;
        r0.A();
        this.O.setOnClickListener(new ViewOnClickListenerC0904j(this));
        return;
    }

    static /* synthetic */ boolean E0(j r0) {
        return r0.g;
    }

    static /* synthetic */ RecycleImageView F0(j r0) {
        return r0.p0;
    }

    static /* synthetic */ View G0(j r0) {
        return r0.h;
    }

    static /* synthetic */ HeadFrameImageView H0(j r0) {
        return r0.p;
    }

    private void H1(String r7) {
        String r2 = r7.substring(0, 2);
        int r3 = Math.abs(p1.V(r7));
        ValueAnimator r0 = com.yy.base.ani.h.ofInt(new int[]{0, r3});
        r0.setDuration(700);
        r0.addListener(new p(this, r7, r3));
        r0.addUpdateListener(new q(this, r2));
        com.yy.base.ani.a.c(r0, this, "");
        r0.start();
    }

    static /* synthetic */ void I0(j r0) {
        r0.Q0();
    }

    static /* synthetic */ SVGAImageView J0(j r0) {
        return r0.Q;
    }

    static /* synthetic */ RecycleImageView K0(j r0) {
        return r0.I;
    }

    private boolean L0() {
        LinearLayout r0 = this.x;
        if (r0 == null) goto L7;
        if (r0.getVisibility() != 0) goto L7;
    L8:
        return true;
    L7:
        if (Y() == true) goto L8;
        return false;
    }

    private void M0() {
        if (this.f899J != null) goto L8;
        ViewStub r0 = (ViewStub) findViewById(R.id.viewstub_streak_win_area);
        if (r0 == null) goto L9;
        this.f899J = r0.inflate().findViewById(R.id.streak_win_area);
        this.a0 = (YYTextView) this.h.findViewById(R.id.tv_coin_tips);
        this.K = (TextView) this.f899J.findViewById(R.id.streak_count);
        this.L = (TextView) this.f899J.findViewById(R.id.streak_text);
        return;
    L9:
        return;
    }

    private void N0(View r3) {
        ((View) r3.getParent()).post(new l(this, r3));
    }

    @NonNull
    private ObjectAnimator O0(View r5, int r6) {
        return com.yy.base.ani.g.d(r5, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.TRANSLATION_Y, new float[]{0 - r6})});
    }

    private String P0(String r2, int r3) {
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

    private void P1(int r4) {
        if (ServiceManagerProxy.getService(com.yy.hiyo.coins.base.g.class) == null) goto L8;
        String r5 = ((com.yy.hiyo.coins.base.g) ServiceManagerProxy.getService(com.yy.hiyo.coins.base.g.class)).aG(r4);
        if (p1.G(r5) == false) goto L9;
        this.j0.setText(r5);
        AutoTransition r6 = new AutoTransition();
        r6.r(300);
        androidx.transition.x.a(this, r6);
        androidx.constraintlayout.widget.b r7 = new androidx.constraintlayout.widget.b();
        r7.l(this.i0);
        r7.j(R.id.tv_coins_change_num, 4);
        r7.j(R.id.tv_coins_change_num, 3);
        r7.n(R.id.tv_coins_change_num, 3, R.id.tv_coins_fake, 3);
        r7.L(R.id.tv_coin_worth, 0);
        r7.d(this.i0);
        return;
    L9:
        return;
    }

    private void Q0() {
        com.yy.framework.core.v.r().a(com.yy.hiyo.game.a.C1819a.h);
    }

    private void Q1(com.yy.hiyo.game.coins.a r6) {
        int r1 = (int) (r6.b() - r6.a());
        int r0 = (int) r6.b();
        U1(this.k0, r1, r0, true);
        if (r6.e() != null) goto L5;
        return;
    L5:
        if (r6.e().get(Long.valueOf(this.r0)) == null) goto L9;
        int r2 = r6.e().get(Long.valueOf(this.r0)).balance.intValue();
        int r7 = (int) (((long) r2) + r6.a());
        U1(this.g0, r7, r2, false);
        return;
    }

    private void V0() {
        View r0 = this.h;
        if (r0 == null) goto L12;
        ViewGroup r1 = (ViewGroup) r0.findViewById(R.id.layout_mine);
        this.m = r1;
        this.k = (TextView) r1.findViewById(R.id.tv_user_name);
        this.o = (HeadFrameImageView) this.m.findViewById(R.id.img_avtor);
        this.D = (GameEmotionAnimView) this.m.findViewById(R.id.left_emotion);
        this.h0 = (YYTextView) this.m.findViewById(R.id.tv_coins_change_num);
        this.i0 = (YYConstraintLayout) this.m.findViewById(R.id.layout_coin_change);
        this.j0 = (YYTextView) this.m.findViewById(R.id.tv_coin_worth);
        this.k0 = (YYTextView) this.m.findViewById(R.id.tv_coins_num);
        this.t0 = (RecycleImageView) this.m.findViewById(R.id.iv_crown);
        this.u0 = (YYImageView) this.m.findViewById(R.id.iv_ring);
        YYTextView r2 = (YYTextView) this.m.findViewById(R.id.tv_coins_fake);
        this.w0 = this.m.findViewById(R.id.layout_coin_limit);
        this.x0 = (YYTextView) this.m.findViewById(R.id.tv_limit);
        this.m0 = this.m.findViewById(R.id.layout_coins);
        if (r2 == null) goto L7;
        r2.setTypeface(FontUtils.b(FontUtils.FontType.WenYueXinQingNianTi));
    L7:
        YYTextView r3 = this.h0;
        FontUtils.FontType r4 = FontUtils.FontType.WenYueXinQingNianTi;
        r3.setTypeface(FontUtils.b(r4));
        this.k0.setTypeface(FontUtils.b(r4));
        YYTextView r5 = this.j0;
        if (r5 == null) goto L10;
        r5.setTypeface(FontUtils.b(r4));
    L10:
        this.h0.setOnClickListener(new a0(this));
        this.z0 = (YYImageView) this.m.findViewById(R.id.iv_shot_3d);
        return;
    }

    private void Z1() {
        ObjectAnimator r0 = com.yy.base.ani.g.b(this.w, "scaleX", new float[]{0.0f, 1.3f, 1.0f});
        ObjectAnimator r1 = com.yy.base.ani.g.b(this.w, "scaleY", new float[]{0.0f, 1.3f, 1.0f});
        AnimatorSet r2 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r2, this, "");
        r2.setDuration(500);
        r2.playTogether(new Animator[]{r0, r1});
        r2.setInterpolator(new AccelerateDecelerateInterpolator());
        r2.start();
    }

    private void a2() {
        this.w.post(new g(this));
    }

    private void c2(TextView r2, boolean r3, long r4) {
        if (this.p == null) goto L8;
        if (r2 == null) goto L9;
        postDelayed(new b0(this, r3, r2), r4);
        return;
    L9:
        return;
    }

    private void createView(Context r11) {
        View r0 = View.inflate(r11, R.layout.game_result_layout_land, null);
        this.h = r0;
        this.M = (YYRelativeLayout) r0.findViewById(R.id.layout_user);
        YYConstraintLayout r1 = (YYConstraintLayout) this.h.findViewById(R.id.layout_mine);
        YYConstraintLayout r2 = (YYConstraintLayout) this.h.findViewById(R.id.layout_other);
        if (this.g == false) goto L5;
        LayoutInflater.from(r11).inflate(R.layout.game_coin_result_content_left_land, r1);
        LayoutInflater r3 = LayoutInflater.from(r11);
        int r4 = R.layout.game_coin_result_content_right_land;
    L6:
        r3.inflate(r4, r2);
        addView(this.h, new ViewGroup.LayoutParams(-1, -1));
        SVGAImageView r5 = (SVGAImageView) this.h.findViewById(R.id.svg_coin_success);
        this.b0 = r5;
        SVGAImageView.FillMode r6 = SVGAImageView.FillMode.Forward;
        r5.setFillMode(r6);
        this.b0.setClearsAfterStop(false);
        this.w = (LinearLayout) this.h.findViewById(R.id.game_result_im1_ll);
        this.u = (RecycleImageView) this.h.findViewById(R.id.game_result_im1_iv);
        this.x = (LinearLayout) this.h.findViewById(R.id.game_result_im2_ll);
        this.v = (RecycleImageView) this.h.findViewById(R.id.game_result_im2_iv);
        if (this.q != null) goto L9;
        this.q = this.i.DD();
    L9:
        this.f0 = w0.d(35.0f);
        View r7 = this.q;
        if (r7 != null) goto L12;
    L14:
        this.q = this.i.DD();
        this.F = (TextView) this.h.findViewById(R.id.btn_join);
        this.G = (TextView) this.h.findViewById(R.id.btn_join_tmp);
        TextView r8 = this.F;
        FontUtils.FontType r9 = FontUtils.FontType.WenYueXinQingNianTi;
        r8.setTypeface(FontUtils.b(r9));
        this.F.setStateListAnimator(x0.j(R.animator.result_btn_selector));
        this.F.setOnClickListener(new k(this));
        TextView r10 = (TextView) this.h.findViewById(R.id.tv_score);
        this.j = r10;
        r10.setTypeface(FontUtils.b(FontUtils.FontType.DINMittelschriftAlternate));
        this.H = (TextView) this.h.findViewById(R.id.btn_change_op);
        SVGAImageView r12 = (SVGAImageView) this.h.findViewById(R.id.svg_back);
        this.Q = r12;
        r12.setFillMode(r6);
        this.Q.setClearsAfterStop(false);
        SVGAImageView r13 = (SVGAImageView) this.h.findViewById(R.id.svga_new_result);
        this.R = r13;
        r13.setClearsAfterStop(false);
        this.I = (RecycleImageView) this.h.findViewById(R.id.img_back);
        this.O = (SVGAImageView) this.h.findViewById(R.id.svg_like);
        this.P = (SVGAImageView) this.h.findViewById(R.id.svg_like_success);
        this.z = (TextView) this.h.findViewById(R.id.game_result_mine_im1_tv);
        this.A = (TextView) this.h.findViewById(R.id.game_result_mine_im2_tv);
        this.B = (LinearLayout) this.h.findViewById(R.id.game_result_mine_im1_ll);
        this.C = (LinearLayout) this.h.findViewById(R.id.game_result_mine_im2_ll);
        this.s = (TextView) findViewById(R.id.game_result_im1_tv);
        this.t = (TextView) findViewById(R.id.game_result_im2_tv);
        this.y = (FrameLayout) findViewById(R.id.fl_mine_im_container);
        this.W = (ImageView) findViewById(R.id.iv_game_result_light);
        if (this.i.K2() == null) goto L17;
        boolean r14 = this.i.K2().isSupportRank;
    L18:
        TextView r15 = this.H;
        if (r14 == false) goto L21;
        String r16 = x0.k(R.string.btn_game_result_match_other);
    L22:
        r15.setText(r16);
        this.e0 = (SVGAImageView) this.h.findViewById(R.id.game_coins_svga);
        this.p0 = (RecycleImageView) this.h.findViewById(R.id.bg_game_result_avatar);
        this.q0 = (RecycleImageView) this.h.findViewById(R.id.icon_pk);
        this.H.setStateListAnimator(x0.j(R.animator.result_btn_selector));
        this.H.setOnClickListener(new u(this, r14));
        this.H.setTypeface(FontUtils.b(r9));
        this.r = this.i.gc();
        RelativeLayout.LayoutParams r17 = new RelativeLayout.LayoutParams(-2, -2);
        r17.addRule(10);
        r17.setMargins(0, x0.d(R.dimen.ver_game_result_top_padding), 0, 0);
        RelativeLayout.LayoutParams r18 = new RelativeLayout.LayoutParams(-2, -2);
        r18.addRule(11);
        this.r.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        r18.setMargins(0, this.r.getMeasuredHeight() + w0.d(30.0f), w0.d(15.0f), 0);
        addView(this.r, r17);
        addView(this.q, r18);
        V0();
        n1();
        ConstraintLayout.LayoutParams r19 = (ConstraintLayout.LayoutParams) this.p.getLayoutParams();
        ConstraintLayout.LayoutParams r20 = (ConstraintLayout.LayoutParams) this.o.getLayoutParams();
        if (this.g == false) goto L29;
        DyResLoader r21 = DyResLoader.a;
        r21.c(com.yy.game.a.w, new v(this));
        this.h.setBackgroundColor(x0.b(R.color.color_coins_game_bg));
        r21.c(DR.bg_game_coins_result_land, new w(this));
        this.q0.setVisibility(0);
        this.j.setVisibility(8);
        this.H.setText(x0.k(R.string.btn_game_result_match_other));
        float r22 = w0.d(128.0f);
        int r23 = w0.d(66.0f);
        float r24 = w0.g(r11);
        float r25 = w0.j(r11);
        if (r24 <= r25) goto L27;
        float r26 = r22 / r25;
    L28:
        r20.A = r26;
        r19.A = r26;
        int r27 = w0.d(50.0f);
        ((ViewGroup.MarginLayoutParams) r20).rightMargin = r27;
        ((ViewGroup.MarginLayoutParams) r19).leftMargin = r27;
        this.o.setLayoutParams(r20);
        this.p.setLayoutParams(r19);
        this.p.Ec(r23, 0);
        this.o.Ec(r23, 0);
        ViewStub r28 = (ViewStub) findViewById(R.id.viewstub_streak_win_area);
        FrameLayout.LayoutParams r29 = (FrameLayout.LayoutParams) r28.getLayoutParams();
        r29.topMargin = w0.d(30.0f);
        r28.setLayoutParams(r29);
        this.i.i2("change_match_but_show");
    L30:
        View r110 = LayoutInflater.from(r11).inflate(R.layout.game_result_user_leave_tip_land_layout, null);
        this.T = (BubbleLinearLayout) r110.findViewById(R.id.user_leave_tip_layout);
        this.U = (YYTextView) r110.findViewById(R.id.user_leave_tip_text);
        com.yy.weight.bubble.g r30 = new com.yy.weight.bubble.g(r110, this.T);
        this.S = r30;
        r30.l(false);
        this.S.m(false);
        this.S.setClippingEnabled(false);
        com.yy.base.event.kvo.a.a(((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p0(), this, "onMyHeadFrameTypeUpdate");
        DyResLoader.a.k(this.P, com.yy.game.a.r, new x(this));
        return;
    L27:
        r26 = r22 / r24;
        goto L28
    L29:
        int r31 = (int) (w0.d(80.0f) + ((this.h.findViewById(R.id.ll_operation_bottom).getY() - w0.d(80.0f)) / 2.0f));
        FrameLayout.LayoutParams r32 = (FrameLayout.LayoutParams) this.M.getLayoutParams();
        r32.topMargin = r31;
        this.M.setLayoutParams(r32);
        goto L30
    L21:
        r16 = x0.k(R.string.more_game);
        goto L22
    L17:
        r14 = false;
        goto L18
    L12:
        if ((r7.getParent() instanceof ViewGroup) == false) goto L14;
        ((ViewGroup) this.q.getParent()).removeView(this.q);
        goto L14
    L5:
        LayoutInflater.from(r11).inflate(R.layout.game_result_content_left_land, r1);
        r3 = LayoutInflater.from(r11);
        r4 = R.layout.game_result_content_right_land;
        goto L6
    }

    static /* synthetic */ boolean f0(j r0) {
        return r0.d0;
    }

    static /* synthetic */ boolean g0(j r0, boolean r1) {
        r0.d0 = r1;
        return r1;
    }

    static /* synthetic */ TextView h0(j r0) {
        return r0.F;
    }

    static /* synthetic */ SVGAImageView i0(j r0) {
        return r0.R;
    }

    static /* synthetic */ LinearLayout j0(j r0) {
        return r0.w;
    }

    static /* synthetic */ RecycleImageView k0(j r0) {
        return r0.v;
    }

    static /* synthetic */ LinearLayout m0(j r0) {
        return r0.x;
    }

    static /* synthetic */ TextView n0(j r0) {
        return r0.G;
    }

    private void n1() {
        View r0 = this.h;
        if (r0 == null) goto L6;
        ViewGroup r1 = (ViewGroup) r0.findViewById(R.id.layout_other);
        this.n = r1;
        this.l = (TextView) r1.findViewById(R.id.tv_user_name);
        this.p = (HeadFrameImageView) this.n.findViewById(R.id.img_avtor);
        RecycleImageView r2 = (RecycleImageView) this.n.findViewById(R.id.iv_btn_like);
        this.N = r2;
        r2.setVisibility(0);
        this.g0 = (YYTextView) this.n.findViewById(R.id.tv_coins_num);
        this.v0 = (YYImageView) this.n.findViewById(R.id.iv_ring);
        this.l0 = this.n.findViewById(R.id.layout_coins);
        this.s0 = (RecycleImageView) this.n.findViewById(R.id.iv_crown);
        this.y0 = (YYTextView) this.h.findViewById(R.id.tv_left);
        this.g0.setTypeface(FontUtils.b(FontUtils.FontType.WenYueXinQingNianTi));
        this.E = (GameEmotionAnimView) this.n.findViewById(R.id.right_emotion);
        this.N.setOnClickListener(new y(this));
        this.p.setOnClickListener(new z(this));
        this.A0 = (YYImageView) this.n.findViewById(R.id.iv_shot_3d);
        N0(this.N);
        return;
    }

    static /* synthetic */ void o0(j r0) {
        r0.C1();
    }

    static /* synthetic */ SVGAImageView p0(j r0) {
        return r0.O;
    }

    static /* synthetic */ BubbleLinearLayout q0(j r0) {
        return r0.T;
    }

    static /* synthetic */ YYTextView r0(j r0) {
        return r0.U;
    }

    static /* synthetic */ com.yy.weight.bubble.g t0(j r0) {
        return r0.S;
    }

    private void t1(boolean r2, int r3) {
        com.yy.base.taskexecutor.u.X(new f(this, r2, r3), 1000);
    }

    static /* synthetic */ com.yy.game.gamemodule.pkgame.gameresult.l u0(j r0) {
        return r0.i;
    }

    static /* synthetic */ SVGAImageView v0(j r0) {
        return r0.e0;
    }

    static /* synthetic */ boolean w0(j r0) {
        return r0.n0;
    }

    static /* synthetic */ boolean x0(j r0, boolean r1) {
        r0.n0 = r1;
        return r1;
    }

    static /* synthetic */ void z0(j r0, com.yy.hiyo.game.coins.a r1) {
        r0.Q1(r1);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void B1(String r4) {
        if (p1.E(r4) == false) goto L6;
        return;
    L6:
        if (this.S != null) goto L8;
        return;
    L8:
        if (this.U != null) goto L10;
        return;
    L10:
        if (L0() == false) goto L12;
        return;
    L12:
        if (this.V != null) goto L14;
        this.V = new Random();
    L14:
        String r5 = P0(r4, this.V.nextInt(2));
        if (p1.E(r5) == false) goto L17;
        return;
    L17:
        postDelayed(new m(this, r5), 1000);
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
        DyResLoader.a.k(this.O, com.yy.game.a.z, new i(this));
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void F1(UserInfoKS r1, UserInfoKS r2, UserInfoKS r3, UserInfoKS r4) {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void G1(boolean r2) {
        if (r2 == false) goto L5;
        View r3 = this.y;
    L6:
        r3.setVisibility(8);
        return;
    L5:
        this.w.setVisibility(8);
        r3 = this.x;
        goto L6
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void J1(boolean r2) {
        U0();
        Z(com.yy.game.a.D, false);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void K1() {
        ImageView r0 = this.W;
        if (r0 == null) goto L5;
        r0.setVisibility(0);
    L5:
        c0(this.F, this.W);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void L1(String r8, com.yy.hiyo.game.coins.a r9) {
        com.yy.base.logger.m.l("GameResultLandPager", "showCoinResult", new Object[0]);
        if (r9 == null) goto L31;
        M0();
        this.m0.setVisibility(0);
        this.l0.setVisibility(0);
        this.k0.setText(String.valueOf(r9.b()));
        if (r9.e() == null) goto L10;
        if (r9.e().get(Long.valueOf(this.r0)) == null) goto L10;
        this.g0.setText(String.valueOf(com.yy.base.utils.r.p(r9.e().get(Long.valueOf(this.r0)).balance)));
    L10:
        if (r9.a() == 0) goto L23;
        String r1 = String.valueOf(r9.a());
        if (r9.a() < 0) goto L14;
        r1 = "+" + r1;
    L19:
        this.h0.setVisibility(0);
        if (this.g == false) goto L23;
        this.i0.setVisibility(0);
        H1(r1);
        goto L23
    L14:
        if (this.g == false) goto L16;
        YYTextView r2 = this.h0;
        int r5 = -1;
    L17:
        r2.setTextColor(r5);
        goto L19
    L16:
        r2 = this.h0;
        r5 = x0.b(R.color.font_black_op_26);
    L23:
        if (r9.a() != 0) goto L27;
        O1(r8);
        return;
    L27:
        if (r9.a() >= 0) goto L29;
        this.e0.setRotationY(180.0f);
    L29:
        DyResLoader.a.k(this.e0, com.yy.game.a.x, new o(this, r8, r9));
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void M1() {
        TextView r0 = this.H;
        if (r0 == null) goto L6;
        r0.setVisibility(8);
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void M2(EmojiBean r1, int r2) {
        if (r2 != 0) goto L6;
        GameEmotionAnimView r3 = this.D;
        if (r3 == null) goto L10;
    L8:
        r3.qc(r1);
        return;
    L10:
        return;
    L6:
        r3 = this.E;
        if (r3 != null) goto L8;
    }

    public void O1(String r3) {
        if (x0.k(R.string.tips_up_to_limit).equals(r3) == false) goto L6;
        this.w0.setVisibility(0);
        this.x0.setText(r3);
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void R0(int r1) {
        com.yy.game.gamemodule.pkgame.gameresult.m.l(this, r1);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void R1() {
        TextView r0 = this.F;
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
        com.yy.base.taskexecutor.u.X(new a(this), 300);
    }

    public void S1(String r4) {
        if (this.g == false) goto L5;
        return;
    L5:
        ObjectAnimator r0 = O0(this.h0, this.f0);
        r0.addListener(new t(this, r4));
        r0.setDuration(200).start();
    }

    public void U0() {
        com.yy.weight.bubble.g r0 = this.S;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isShowing() == false) goto L9;
        this.S.dismiss();
        return;
    }

    public void U1(YYTextView r3, int r4, int r5, boolean r6) {
        if (r3 != null) goto L4;
        return;
    L4:
        ValueAnimator r7 = com.yy.base.ani.h.ofInt(new int[]{r4, r5});
        r7.setDuration(1000);
        r7.addListener(new r(this, r6, r3));
        r7.addUpdateListener(new s(this, r3));
        com.yy.base.ani.a.c(r7, this, "");
        r7.start();
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void U2() {
        this.F.setTextSize(2, 18.0f);
        this.H.setTextSize(2, 18.0f);
        this.F.setText(x0.k(R.string.game_result_play_with_real_people));
        this.F.setBackgroundResource(R.drawable.red_round_3_selector);
        this.H.setText(x0.k(R.string.game_result_practice_again));
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void W0() {
        if (this.g == false) goto L5;
        return;
    L5:
        b0(this.N);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void X0(GameInfo r1, List r2) {
        com.yy.game.gamemodule.pkgame.gameresult.m.o(this, r1, r2);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void Y0(UserInfoKS r6, UserInfoKS r7) {
        if (r6 == null) goto L9;
        String r2 = r6.avatar;
        com.yy.appbase.extensions.f.j(r6);
        this.z0.setVisibility(8);
        this.o.setVisibility(0);
        if (TextUtils.isEmpty(r2) == true) goto L7;
        com.yy.base.imageloader.g.R(this.o.getCircleImageView(), r2 + x1.s(w0.d(66.0f)), com.yy.appbase.ui.utils.b.a(r6.sex));
    L8:
        this.k.setText(r6.nick);
        this.o.setTag(r6);
        goto L9
    L7:
        com.yy.base.logger.m.d("GameResultLandPager", "updateUserInfo avatar is null", new Object[0]);
    L9:
        if (r7 == null) goto L17;
        this.r0 = r7.uid;
        this.l.setText(r7.nick);
        String r8 = r7.avatar;
        if (com.yy.appbase.extensions.f.f(r7) == true) goto L13;
    L15:
        com.yy.appbase.extensions.f.j(r7);
        this.A0.setVisibility(8);
        this.p.setVisibility(0);
        com.yy.base.imageloader.g.R(this.p.getCircleImageView(), r8 + x1.s(75), com.yy.appbase.ui.utils.b.a(r7.sex));
        this.p.setTag(r7);
        return;
    L13:
        if (p1.G(r7.avatar3d) == false) goto L15;
        r8 = r7.avatar3d;
        goto L15
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void Z0() {
        com.yy.base.taskexecutor.u.X(new n(this), 500);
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
        r0.setHeadFrame(this.i.A(r3));
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void d1() {
        d0();
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void e1(int r3, int r4) {
        this.j.setText(String.valueOf(r3) + " : " + String.valueOf(r4));
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.BaseResultPager
    public View getOtherBtnLikeView() {
        return this.N;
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
        TextView r0 = this.H;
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
        if (this.i.E8() == false) goto L7;
        this.H.setVisibility(0);
        return;
    L7:
        if (r3 != IGameService.GAME_FROM.FROM_MATCH.value()) goto L10;
        this.H.setVisibility(0);
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void m2(GameDef.PKGameInviteStatus r8) {
        this.F.setEnabled(true);
        if (this.i.E8() == false) goto L6;
        U2();
        return;
    L6:
        this.F.setTextSize(2, 20.0f);
        this.H.setTextSize(2, 20.0f);
        if (r8 != GameDef.PKGameInviteStatus.JOIN_GAME) goto L10;
        this.G.setText(x0.k(R.string.joingame));
        this.G.setBackgroundResource(R.drawable.green_round_3);
        this.G.setVisibility(0);
        ObjectAnimator r9 = com.yy.base.ani.g.b(this.G, "alpha", new float[]{0.0f, 1.0f});
        ObjectAnimator r0 = com.yy.base.ani.g.b(this.F, "alpha", new float[]{1.0f, 0.0f});
        ObjectAnimator r2 = com.yy.base.ani.g.b(this.G, "scaleY", new float[]{0.8f, 1.0f});
        ObjectAnimator r3 = com.yy.base.ani.g.b(this.F, "scaleY", new float[]{1.0f, 0.8f});
        ObjectAnimator r4 = com.yy.base.ani.g.b(this.G, "scaleX", new float[]{0.8f, 1.0f});
        ObjectAnimator r1 = com.yy.base.ani.g.b(this.F, "scaleX", new float[]{1.0f, 0.8f});
        AnimatorSet r5 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r5, this, "");
        r5.play(r9).with(r0).with(r2).with(r3).with(r4).with(r1);
        r5.setDuration(150);
        r5.addListener(new h(this));
        r5.start();
        return;
    L10:
        if (r8 != GameDef.PKGameInviteStatus.JOIN_OTHER_GAME) goto L18;
        if (com.yy.base.logger.m.o() == false) goto L14;
    L16:
        this.F.setText(x0.k(R.string.joingame));
        this.F.setBackgroundResource(R.drawable.green_round_3);
        return;
    L14:
        if (com.yy.base.logger.m.o() == true) goto L16;
        com.yy.base.logger.m.o();
        goto L16
    L18:
        if (r8 != GameDef.PKGameInviteStatus.PLAY_AGAIN) goto L22;
        this.F.setText(x0.k(R.string.play_again));
        TextView r10 = this.F;
        int r6 = R.drawable.red_round_3_selector;
    L20:
        r10.setBackgroundResource(r6);
        return;
    L22:
        if (r8 != GameDef.PKGameInviteStatus.WAIT_OPPOENT) goto L27;
        d0();
        this.F.setEnabled(false);
        this.F.setText(x0.k(R.string.wait_for_oppent));
        r10 = this.F;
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
        com.yy.weight.bubble.g r0 = this.S;
        if (r0 == null) goto L6;
        r0.dismiss();
        return;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
    }

    @KvoMethodAnnotation(name = "headFrameType", sourceClass = HeadFrameType.class)
    public void onMyHeadFrameTypeUpdate(com.yy.base.event.kvo.b r3) {
        if (this.o == null) goto L6;
        int r4 = (int) ((HeadFrameType) r3.t()).headFrameType;
        this.o.setHeadFrame(this.i.A(r4));
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void onShow() {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void p1(LinkedList<GameResultMsgBean> r10) {
        if (r10 != null) goto L4;
        return;
    L4:
        if (r10.size() <= 0) goto L47;
        U();
        U0();
        if (r10.size() != 1) goto L19;
        GameResultMsgBean r11 = r10.get(0);
        if (r11 == null) goto L43;
        c2(this.s, true ^ TextUtils.isEmpty(r11.b()), 0);
        if (TextUtils.isEmpty(r11.b()) == false) goto L13;
        TextView r0 = this.s;
        CharSequence r1 = EmojiManager.INSTANCE.getExpressionString(r11.a().toString());
    L14:
        r0.setText(r1);
        Z1();
        this.w.setVisibility(0);
        this.x.setVisibility(8);
        if (TextUtils.isEmpty(r11.b()) == true) goto L17;
        this.u.setVisibility(0);
        com.yy.base.imageloader.g.Q(this.u, r11.b());
        return;
    L17:
        this.u.setVisibility(8);
        return;
    L13:
        r0 = this.s;
        r1 = r11.a();
        goto L14
    L43:
        return;
    L19:
        if (r10.size() != 2) goto L46;
        GameResultMsgBean r2 = r10.get(0);
        if (r2 == null) goto L30;
        c2(this.t, !TextUtils.isEmpty(r2.b()), 0);
        if (TextUtils.isEmpty(r2.b()) == false) goto L25;
        TextView r6 = this.t;
        CharSequence r7 = EmojiManager.INSTANCE.getExpressionString(r2.a().toString());
    L26:
        r6.setText(r7);
        if (TextUtils.isEmpty(r2.b()) == true) goto L29;
        this.v.setVisibility(0);
        com.yy.base.imageloader.g.Q(this.v, r2.b());
        goto L30
    L29:
        this.v.setVisibility(8);
        goto L30
    L25:
        r6 = this.t;
        r7 = r2.a();
    L30:
        GameResultMsgBean r12 = r10.get(1);
        if (r12 == null) goto L40;
        c2(this.s, true ^ TextUtils.isEmpty(r12.b()), 0);
        if (TextUtils.isEmpty(r12.b()) == false) goto L35;
        TextView r3 = this.s;
        CharSequence r4 = EmojiManager.INSTANCE.getExpressionString(r12.a().toString());
    L36:
        r3.setText(r4);
        if (TextUtils.isEmpty(r12.b()) == true) goto L39;
        this.u.setVisibility(0);
        com.yy.base.imageloader.g.Q(this.u, r12.b());
        goto L40
    L39:
        this.u.setVisibility(8);
        goto L40
    L35:
        r3 = this.s;
        r4 = r12.a();
    L40:
        Z1();
        a2();
        this.w.setVisibility(0);
        this.x.setVisibility(0);
        return;
    L46:
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void r1(boolean r2) {
        YYTextView r0 = this.y0;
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
        this.F.setEnabled(r2);
        this.G.setEnabled(r2);
        if (r2 == true) goto L6;
        this.F.setBackgroundResource(R.drawable.shape_bg_btn_play_again_disable);
        this.G.setBackgroundResource(R.drawable.shape_bg_btn_play_again_disable);
        return;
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
    public void x1(GameDef.GameResult r17, boolean r18, int r19) {
        int r4 = this.i.a2();
        this.Q.setVisibility(8);
        this.I.setVisibility(8);
        if (r17 != GameDef.GameResult.GAME_WIN) goto L16;
        if (this.g == false) goto L8;
        this.I.setVisibility(0);
        this.t0.setVisibility(0);
        this.u0.setVisibility(0);
        this.u0.setBackgroundResource(R.drawable.game_result_win);
        this.v0.setBackgroundResource(R.drawable.game_result_lose);
        this.v0.setVisibility(0);
        com.yy.base.imageloader.g.P(this.I, R.drawable.game_result_record_banner_win);
        this.l0.setBackgroundResource(R.drawable.game_coin_result_lose_coin_bg);
        this.m0.setBackgroundResource(R.drawable.game_coin_result_win_coin_bg);
        this.k0.setTextColor(-8633067);
        this.g0.setTextColor(-13421773);
    L11:
        if (r4 < 1) goto L39;
        if (r18 == true) goto L40;
        M0();
        this.c0.d();
        this.f899J.setBackgroundResource(R.drawable.streak_win_bk);
        this.K.setVisibility(0);
        this.K.setText(String.valueOf(r4 + 1));
        TextView r1 = this.L;
        int r2 = R.string.winning_streak;
    L14:
        r1.setText(r2);
        return;
    L40:
        return;
    L39:
        return;
    L8:
        if (c1.a() == false) goto L10;
        this.Q.setVisibility(0);
        DyResLoader.a.k(this.Q, com.yy.game.a.f893J, new b(this));
        com.yy.base.taskexecutor.u.X(new c(this, r18, r19), 1000);
        goto L11
    L10:
        this.I.setVisibility(0);
        com.yy.base.imageloader.g.P(this.I, R.drawable.game_win);
        goto L11
    L16:
        if (r17 != GameDef.GameResult.GAME_LOSE) goto L28;
        if (this.g == false) goto L21;
        this.I.setVisibility(0);
        this.s0.setVisibility(0);
        this.v0.setVisibility(0);
        this.v0.setBackgroundResource(R.drawable.game_result_win);
        this.u0.setBackgroundResource(R.drawable.game_result_lose);
        this.u0.setVisibility(0);
        com.yy.base.imageloader.g.P(this.I, R.drawable.game_result_record_banner_lose);
        this.l0.setBackgroundResource(R.drawable.game_coin_result_win_coin_bg);
        this.m0.setBackgroundResource(R.drawable.game_coin_result_lose_coin_bg);
        this.k0.setTextColor(-13421773);
        this.g0.setTextColor(-8633067);
    L24:
        if (r4 <= 1) goto L42;
        if (r18 == true) goto L43;
    L26:
        M0();
        this.c0.d();
        this.f899J.setBackgroundResource(R.drawable.streak_lose_bk);
        this.K.setVisibility(8);
        r1 = this.L;
        r2 = R.string.losing_streak;
        goto L14
    L43:
        return;
    L42:
        return;
    L21:
        if (c1.a() == false) goto L23;
        this.Q.setVisibility(0);
        DyResLoader.a.k(this.Q, com.yy.game.a.o, new d(this));
        t1(r18, r19);
        goto L24
    L23:
        this.I.setVisibility(0);
        com.yy.base.imageloader.g.P(this.I, R.drawable.game_lose);
        goto L24
    L28:
        if (r17 != GameDef.GameResult.GAME_DRAW) goto L44;
        com.yy.base.logger.m.o();
        if (this.g == false) goto L33;
        this.I.setVisibility(0);
        this.v0.setVisibility(0);
        this.u0.setVisibility(0);
        this.v0.setBackgroundResource(R.drawable.game_result_win);
        this.u0.setBackgroundResource(R.drawable.game_result_win);
        com.yy.base.imageloader.g.P(this.I, R.drawable.game_result_record_banner_tie);
        this.l0.setBackgroundResource(R.drawable.game_coin_result_win_coin_bg);
        this.m0.setBackgroundResource(R.drawable.game_coin_result_win_coin_bg);
        this.k0.setTextColor(-8633067);
        this.g0.setTextColor(-8633067);
    L36:
        if (r18 == true) goto L45;
        if (r4 > 1) goto L26;
        return;
    L45:
        return;
    L33:
        if (c1.a() == false) goto L35;
        this.Q.setVisibility(0);
        DyResLoader.a.k(this.Q, com.yy.game.a.k, new e(this));
        t1(r18, r19);
        goto L36
    L35:
        this.I.setVisibility(0);
        com.yy.base.imageloader.g.P(this.I, R.drawable.game_tie);
        goto L36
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
        if (r5 != null) goto L5;
        return;
    L5:
        if (this.g == false) goto L7;
        this.w0.setVisibility(8);
    L7:
        this.y.setVisibility(0);
        if (r5.size() != 1) goto L11;
        this.C.setVisibility(8);
        GameResultMsgBean r6 = r5.get(0);
        this.z.setText(r6.a());
        Z1();
        this.B.setVisibility(0);
        return;
    L11:
        if (r5.size() != 2) goto L15;
        GameResultMsgBean r0 = r5.get(1);
        this.z.setText(r0.a());
        this.A.setText(r5.get(0).a());
        this.B.setVisibility(0);
        this.C.setVisibility(0);
        Z1();
        a2();
        return;
    }
}
