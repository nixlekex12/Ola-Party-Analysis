package com.yy.game.module.matchgame.ui;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.LayoutRes;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.kvo.HeadFrameType;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.o;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.game.module.gameroom.ui.BallTwinkleProgressBar;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.game.base.DR;
import com.yy.hiyo.game.base.bean.GameDef;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.weight.bubble.BubbleTextView;
import com.yy.weight.bubble.RelativePos;
import com.yy.weight.image.RoundImageView;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class a extends YYFrameLayout implements com.yy.hiyo.game.framework.match.c {
    private boolean A;
    public com.yy.weight.bubble.g B;
    private View C;
    private View D;
    protected RecycleImageView E;
    private ImageView F;
    private ImageView G;
    private YYImageView H;
    private ViewStub I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private TextView f905J;
    private TextView K;
    private RoundImageView L;
    private TextView M;
    private Runnable N;
    public com.yy.hiyo.game.framework.match.d a;
    public View b;
    public ViewGroup c;
    public ViewGroup d;
    private HeadFrameImageView f;
    protected HeadFrameImageView g;
    private TextView h;
    private TextView i;
    private TextView j;
    private ProgressBar k;
    private TextView l;
    private ProgressBar m;
    public YYImageView n;
    public TextView o;
    public TextView p;
    private BallTwinkleProgressBar q;
    private View r;
    public BubbleTextView s;
    public TextView t;
    public SVGAImageView u;
    public FrameLayout v;
    public TextView w;
    public RoundImageView x;
    private LinearLayout y;
    public boolean z;

    /* JADX INFO: renamed from: com.yy.game.module.matchgame.ui.a$a, reason: collision with other inner class name */
    class C0985a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ a a;

        /* JADX INFO: renamed from: com.yy.game.module.matchgame.ui.a$a$a, reason: collision with other inner class name */
        class C0986a implements com.opensource.svgaplayer.e {
            final /* synthetic */ C0985a a;

            C0986a(C0985a r1) {
                this.a = r1;
            }

            @Override // com.opensource.svgaplayer.e
            public void b(int r1, double r2) {
                if (r1 != 30) goto L8;
                TextView r3 = this.a.a.w;
                if (r3 == null) goto L9;
                r3.setVisibility(0);
                a r4 = this.a.a;
                r4.Kc(r4.w);
                return;
            L9:
                return;
            }

            @Override // com.opensource.svgaplayer.e
            public void d() {
            }

            @Override // com.opensource.svgaplayer.e
            public void onFinished() {
                a r0 = this.a.a;
                r0.z = true;
                FrameLayout r1 = r0.v;
                if (r1 == null) goto L5;
                r1.setVisibility(8);
            L5:
                com.yy.hiyo.game.framework.match.d r2 = this.a.a.a;
                if (r2 == null) goto L9;
                r2.Xl();
                return;
            }

            @Override // com.opensource.svgaplayer.e
            public void onPause() {
            }
        }

        C0985a(a r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r2) {
            a r3 = this.a;
            r3.z = true;
            FrameLayout r4 = r3.v;
            if (r4 == null) goto L5;
            r4.setVisibility(8);
        L5:
            com.yy.hiyo.game.framework.match.d r5 = this.a.a;
            if (r5 == null) goto L9;
            r5.Xl();
            return;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r2) {
            this.a.u.setCallback(new C0986a(this));
            this.a.u.A();
        }
    }

    class b implements Runnable {
        final /* synthetic */ TextView a;
        final /* synthetic */ ProgressBar b;
        final /* synthetic */ a c;

        b(a r1, TextView r2, ProgressBar r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.xc(this.c, this.a, this.b, -1);
        }
    }

    class c implements Animator.AnimatorListener {
        final /* synthetic */ float a;
        final /* synthetic */ a b;

        c(a r1, float r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r3) {
            a r4 = this.b;
            a.gc(r4, r4.w, this.a);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r1) {
        }
    }

    class d implements Animator.AnimatorListener {
        final /* synthetic */ float a;
        final /* synthetic */ a b;

        d(a r1, float r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r3) {
            a r4 = this.b;
            a.gc(r4, r4.w, this.a);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r1) {
        }
    }

    class e implements Animator.AnimatorListener {
        final /* synthetic */ View a;
        final /* synthetic */ a b;

        e(a r1, View r2) {
            this.b = r1;
            this.a = r2;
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
        public void onAnimationStart(Animator r2) {
            this.a.setVisibility(0);
        }
    }

    class f implements View.OnClickListener {
        final /* synthetic */ a a;

        f(a r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            m.l("AllGameMatchPager", "mBtnCancel cancel", new Object[0]);
            this.a.a.q7(3);
        }
    }

    class g implements ViewStub.OnInflateListener {
        final /* synthetic */ a a;

        /* JADX INFO: renamed from: com.yy.game.module.matchgame.ui.a$g$a, reason: collision with other inner class name */
        class ViewOnClickListenerC0987a implements View.OnClickListener {
            final /* synthetic */ g a;

            ViewOnClickListenerC0987a(g r1) {
                this.a = r1;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View r2) {
                com.yy.hiyo.game.framework.match.d r3 = this.a.a.a;
                if (r3 == null) goto L6;
                r3.Gu(true);
                return;
            }
        }

        class b implements View.OnClickListener {
            final /* synthetic */ g a;

            b(g r1) {
                this.a = r1;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View r2) {
                com.yy.hiyo.game.framework.match.d r3 = this.a.a.a;
                if (r3 == null) goto L6;
                r3.Gu(false);
                return;
            }
        }

        g(a r1) {
            this.a = r1;
        }

        @Override // android.view.ViewStub.OnInflateListener
        public void onInflate(ViewStub r2, View r3) {
            a.hc(this.a, (RoundImageView) r3.findViewById(R.id.gameIconIv));
            a.jc(this.a, (TextView) r3.findViewById(R.id.inviteTipTv));
            a.mc(this.a, (TextView) r3.findViewById(R.id.rejectTv));
            a.qc(this.a, (TextView) r3.findViewById(R.id.acceptTv));
            a.pc(this.a).setOnClickListener(new ViewOnClickListenerC0987a(this));
            a.lc(this.a).setOnClickListener(new b(this));
        }
    }

    class h implements Runnable {
        final /* synthetic */ a a;

        h(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.d != null) goto L5;
            return;
        L5:
            RelativePos r0 = new RelativePos(0, 0);
            r0.i(2);
            a r1 = this.a;
            com.yy.weight.bubble.g r2 = r1.B;
            if (r2 == null) goto L9;
            r2.s(r1.d, r0, w0.d(20.0f), -10);
            return;
        }
    }

    class i implements com.yy.hiyo.dyres.api.b {
        final /* synthetic */ a a;

        i(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void a(@NotNull String r3) {
            if (r.e(r3) == true) goto L10;
            Bitmap r4 = o.c(r3, com.yy.base.imageloader.d.b(), false);
            if (r4 != null) goto L8;
            m.l("AllGameMatchPager", "DyResLoader.bg_game_coins_result bitmap is null", new Object[0]);
            return;
        L8:
            BitmapDrawable r0 = new BitmapDrawable(r4);
            a.uc(this.a).setBackgroundDrawable(r0);
            return;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void onFailed(@NotNull String r3) {
            m.d("AllGameMatchPager", r3, new Object[0]);
        }
    }

    class j implements com.yy.hiyo.dyres.api.b {
        final /* synthetic */ a a;

        j(a r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void a(@NotNull String r3) {
            if (r.e(r3) == true) goto L10;
            Bitmap r4 = o.c(r3, com.yy.base.imageloader.d.b(), false);
            if (r4 != null) goto L8;
            m.l("AllGameMatchPager", "DyResLoader.bg_coins_match bitmap is null", new Object[0]);
            return;
        L8:
            BitmapDrawable r0 = new BitmapDrawable(r4);
            a.wc(this.a).setBackgroundDrawable(r0);
            return;
        }

        @Override // com.yy.hiyo.dyres.api.b
        public void onFailed(@NotNull String r3) {
            m.d("AllGameMatchPager", r3, new Object[0]);
        }
    }

    public a(Context r2, com.yy.hiyo.game.framework.match.d r3, boolean r4) {
        super(r2);
        this.N = new h(this);
        this.a = r3;
        this.A = r4;
        createView(r2);
    }

    private void Ac(View r10, float r11) {
        if (this.z == false) goto L5;
        return;
    L5:
        ObjectAnimator r1 = com.yy.base.ani.g.b(r10, "translationY", new float[]{r11 - w0.d(150.0f), (r11 - w0.d(150.0f)) + w0.d(20.0f)});
        ObjectAnimator r12 = com.yy.base.ani.g.b(r10, "translationY", new float[]{(r11 - w0.d(150.0f)) + w0.d(20.0f), r11 - w0.d(150.0f)});
        AnimatorSet r2 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r2, this, "");
        r12.setDuration(500);
        r12.setInterpolator(new LinearInterpolator());
        r1.setDuration(500);
        r1.setInterpolator(new LinearInterpolator());
        r2.playSequentially(new Animator[]{r1, r12});
        r2.start();
        r12.addListener(new d(this, r11));
    }

    private void Cc() {
        SVGAImageView r0 = this.u;
        if (r0 == null) goto L6;
        DyResLoader.a.k(r0, com.yy.game.a.N, new C0985a(this));
        return;
    }

    private void Nc(TextView r3, ProgressBar r4, int r5) {
        if (r3 == null) goto L14;
        if (r4 == null) goto L17;
        if (r5 >= 0) goto L7;
    L12:
        r4.setVisibility(8);
        r3.setVisibility(8);
        return;
    L7:
        if (r5 > r4.getMax()) goto L12;
        r4.setVisibility(0);
        r3.setVisibility(0);
        r4.setProgress(r5);
        r3.setText(r5 + "%");
        if (r5 != r4.getMax()) goto L15;
        postDelayed(new b(this, r3, r4), 1000);
        return;
    L15:
        return;
    L17:
        return;
    }

    private void Oc(UserInfoKS r4, TextView r5, HeadFrameImageView r6) {
        if (r4 != null) goto L4;
        return;
    L4:
        r6.setVisibility(0);
        com.yy.base.imageloader.g.R(r6.getCircleImageView(), r4.avatar + x1.s(75), com.yy.appbase.ui.utils.b.a(r4.sex));
        if (com.yy.appbase.extensions.f.m(r4, false) == false) goto L7;
    L11:
        r5.setText(r4.nick);
        r5.setVisibility(0);
        return;
    L7:
        if (r4.sex != 0) goto L9;
        int r7 = R.drawable.ico_match_girl;
    L10:
        Drawable r8 = x0.e(r7);
        int r1 = w0.d(12.0f);
        r8.setBounds(0, 0, r1, r1);
        r5.setCompoundDrawablesRelative(r8, null, null, null);
        goto L11
    L9:
        r7 = R.drawable.ico_match_boy;
        goto L10
    }

    static /* synthetic */ void gc(a r0, View r1, float r2) {
        r0.Ac(r1, r2);
    }

    static /* synthetic */ RoundImageView hc(a r0, RoundImageView r1) {
        r0.L = r1;
        return r1;
    }

    static /* synthetic */ TextView jc(a r0, TextView r1) {
        r0.M = r1;
        return r1;
    }

    static /* synthetic */ TextView lc(a r0) {
        return r0.f905J;
    }

    static /* synthetic */ TextView mc(a r0, TextView r1) {
        r0.f905J = r1;
        return r1;
    }

    static /* synthetic */ TextView pc(a r0) {
        return r0.K;
    }

    static /* synthetic */ TextView qc(a r0, TextView r1) {
        r0.K = r1;
        return r1;
    }

    static /* synthetic */ View uc(a r0) {
        return r0.D;
    }

    static /* synthetic */ LinearLayout wc(a r0) {
        return r0.y;
    }

    static /* synthetic */ void xc(a r0, TextView r1, ProgressBar r2, int r3) {
        r0.Nc(r1, r2, r3);
    }

    @Override // com.yy.hiyo.game.framework.match.c
    public void A8(int r3) {
        Nc(this.j, this.k, r3);
        this.o.setText(getResources().getString(R.string.game_match_title_downloading_content));
    }

    @Override // com.yy.hiyo.game.framework.match.c
    public void Bb(int r5) {
        Nc(this.l, this.m, r5);
        this.o.setText(getResources().getString(R.string.game_match_title_download_waiting_content, new Object[]{this.i.getText()}));
    }

    public void Bc() {
        this.n.setOnClickListener(new f(this));
        ViewStub r0 = this.I;
        if (r0 == null) goto L6;
        r0.setOnInflateListener(new g(this));
        return;
    }

    @Override // com.yy.hiyo.game.framework.match.c
    public void C9(int r3) {
        YYImageView r0 = this.H;
        if (r0 == null) goto L6;
        r0.setVisibility(0);
        this.H.setImageResource(r3);
        RelativeLayout.LayoutParams r4 = (RelativeLayout.LayoutParams) this.n.getLayoutParams();
        r4.bottomMargin = w0.d(80.0f);
        this.n.setLayoutParams(r4);
        return;
    }

    public void Ec(View r14) {
        if (this.A == false) goto L5;
        ObjectAnimator r0 = com.yy.base.ani.g.b(r14, "translationX", new float[]{0.0f, -w0.d(20.0f)});
        ObjectAnimator r15 = com.yy.base.ani.g.b(r14, "translationX", new float[]{-w0.d(20.0f), w0.d(20.0f)});
        AnimatorSet r6 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r6, this, "");
        r0.setDuration(80);
        r0.setInterpolator(new LinearInterpolator());
        r15.setDuration(280);
        r15.setInterpolator(new LinearInterpolator());
        r6.playSequentially(new Animator[]{r0, r15});
        r6.start();
        ViewGroup.MarginLayoutParams r16 = (ViewGroup.MarginLayoutParams) this.h.getLayoutParams();
        r16.rightMargin = w0.d(16.0f);
        this.h.setLayoutParams(r16);
        return;
    L5:
        ObjectAnimator r1 = com.yy.base.ani.g.b(r14, "translationX", new float[]{0.0f, w0.d(30.0f)});
        ObjectAnimator r17 = com.yy.base.ani.g.b(r14, "translationX", new float[]{w0.d(30.0f), -w0.d(0.0f)});
        AnimatorSet r7 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r7, this, "");
        r1.setDuration(80);
        r1.setInterpolator(new LinearInterpolator());
        r17.setDuration(280);
        r17.setInterpolator(new LinearInterpolator());
        r7.playSequentially(new Animator[]{r1, r17});
        r7.start();
    }

    public void Fc(View r7) {
        ObjectAnimator r1 = com.yy.base.ani.g.b(r7, "scaleX", new float[]{0.0f, 1.0f});
        ObjectAnimator r2 = com.yy.base.ani.g.b(r7, "scaleY", new float[]{0.0f, 1.0f});
        AnimatorSet r3 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r3, this, "");
        r3.setDuration(360);
        r3.playTogether(new Animator[]{r1, r2});
        r3.setStartDelay(80);
        r3.addListener(new e(this, r7));
        r3.start();
    }

    public void Ic() {
        u.Y(this.N);
    }

    @Override // com.yy.hiyo.game.framework.match.c
    public void J9(boolean r2, int r3) {
        View r0 = this.C;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r2 == false) goto L13;
        if (r3 <= 0) goto L13;
        ((TextView) r0.findViewById(R.id.tv_coins_entry)).setText(String.valueOf(r3));
        this.D.setBackgroundColor(x0.b(R.color.color_coins_game_bg));
        DyResLoader r4 = DyResLoader.a;
        r4.c(DR.bg_game_coins_result, new i(this));
        LinearLayout r5 = this.y;
        if (r5 == null) goto L11;
        FrameLayout.LayoutParams r6 = (FrameLayout.LayoutParams) r5.getLayoutParams();
        r6.topMargin = w0.d(13.0f);
        r4.c(com.yy.game.a.f, new j(this));
    L11:
        this.p.setBackgroundResource(0);
        this.r.setBackgroundResource(R.drawable.coins_match_circle);
        this.F.setVisibility(0);
        this.G.setVisibility(0);
        this.o.setTextColor(x0.b(R.color.white));
        return;
    L13:
        r0.setVisibility(8);
    }

    public void Jc(View r14) {
        if (this.A == false) goto L5;
        ObjectAnimator r0 = com.yy.base.ani.g.b(r14, "translationX", new float[]{0.0f, w0.d(20.0f)});
        ObjectAnimator r15 = com.yy.base.ani.g.b(r14, "translationX", new float[]{w0.d(20.0f), -w0.d(20.0f)});
        AnimatorSet r6 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r6, this, "");
        r0.setDuration(80);
        r0.setInterpolator(new LinearInterpolator());
        r15.setDuration(280);
        r15.setInterpolator(new LinearInterpolator());
        r6.playSequentially(new Animator[]{r0, r15});
        r6.start();
        ViewGroup.MarginLayoutParams r16 = (ViewGroup.MarginLayoutParams) this.i.getLayoutParams();
        r16.leftMargin = w0.d(16.0f);
        this.i.setLayoutParams(r16);
        return;
    L5:
        ObjectAnimator r1 = com.yy.base.ani.g.b(r14, "translationX", new float[]{0.0f, -w0.d(30.0f)});
        ObjectAnimator r17 = com.yy.base.ani.g.b(r14, "translationX", new float[]{-w0.d(30.0f), w0.d(0.0f)});
        AnimatorSet r7 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r7, this, "");
        r1.setDuration(80);
        r1.setInterpolator(new LinearInterpolator());
        r17.setDuration(280);
        r17.setInterpolator(new LinearInterpolator());
        r7.playSequentially(new Animator[]{r1, r17});
        r7.start();
    }

    public void Kc(View r15) {
        r15.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        float r1 = this.u.getY() - this.u.getMeasuredHeight();
        ObjectAnimator r3 = com.yy.base.ani.g.b(r15, "alpha", new float[]{0.0f, 1.0f});
        ObjectAnimator r4 = com.yy.base.ani.g.b(r15, "scaleY", new float[]{0.3f, 1.0f});
        ObjectAnimator r5 = com.yy.base.ani.g.b(r15, "scaleX", new float[]{0.3f, 1.0f});
        ObjectAnimator r6 = ObjectAnimator.ofFloat(r15, "translationY", new float[]{r1, r1 - w0.d(150.0f)});
        ObjectAnimator r10 = com.yy.base.ani.g.b(r15, "translationY", new float[]{r1 - w0.d(150.0f), (r1 - w0.d(150.0f)) + w0.d(20.0f)});
        ObjectAnimator r16 = com.yy.base.ani.g.b(r15, "translationY", new float[]{(r1 - w0.d(150.0f)) + w0.d(20.0f), r1 - w0.d(150.0f)});
        AnimatorSet r7 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r7, this, "");
        r16.setDuration(500);
        r16.setInterpolator(new LinearInterpolator());
        r10.setDuration(500);
        r10.setInterpolator(new LinearInterpolator());
        r7.playTogether(new Animator[]{r3, r5, r4});
        r7.playSequentially(new Animator[]{r6, r10, r16});
        r16.addListener(new c(this, r1));
        r7.start();
    }

    public void Mc(int r3) {
        HeadFrameImageView r0 = this.g;
        if (r0 == null) goto L6;
        r0.setHeadFrame(this.a.A(r3));
        return;
    }

    @Override // com.yy.hiyo.game.framework.match.c
    public /* synthetic */ void R0(int r1) {
        com.yy.hiyo.game.framework.match.b.c(this, r1);
    }

    @Override // com.yy.hiyo.game.framework.match.c
    public void T3() {
        mb();
        this.g.setVisibility(0);
        com.yy.hiyo.game.framework.match.d r0 = this.a;
        if (r0 != null) goto L5;
    L9:
        Ec(this.c);
        Jc(this.d);
        if (this.A == true) goto L12;
        Fc(this.x);
        return;
    L12:
        this.x.setVisibility(8);
        return;
    L5:
        if (r0.YF() == true) goto L9;
        YYImageView r1 = this.n;
        if (r1 == null) goto L9;
        r1.setVisibility(8);
        goto L9
    }

    @Override // com.yy.hiyo.game.framework.match.c
    public void Ta(UserInfoKS r3) {
        if (this.c != null) goto L5;
        return;
    L5:
        Oc(r3, this.h, this.f);
    }

    @Override // com.yy.hiyo.game.framework.match.c
    public void Y1() {
        Ic();
        com.yy.weight.bubble.g r0 = this.B;
        if (r0 == null) goto L5;
        r0.dismiss();
    L5:
        this.B = null;
    }

    public void createView(Context r5) {
        View r0 = View.inflate(r5, getLayoutId(), this);
        this.b = r0;
        this.D = r0.findViewById(R.id.rl_bg);
        RecycleImageView r1 = (RecycleImageView) this.b.findViewById(R.id.imgBg);
        this.E = r1;
        DyResLoader.a.g(r1, getBgRes(), false);
        this.c = (ViewGroup) this.b.findViewById(R.id.mylayout);
        this.d = (ViewGroup) this.b.findViewById(R.id.otherlayout);
        this.f = (HeadFrameImageView) this.c.findViewById(R.id.img_head);
        this.g = (HeadFrameImageView) this.d.findViewById(R.id.img_head);
        this.h = (TextView) this.c.findViewById(R.id.tv_user_name);
        this.i = (TextView) this.d.findViewById(R.id.tv_user_name);
        this.j = (TextView) this.c.findViewById(R.id.downloadingTv);
        this.k = (ProgressBar) this.c.findViewById(R.id.downloadingPb);
        this.l = (TextView) this.d.findViewById(R.id.downloadingTv);
        this.m = (ProgressBar) this.d.findViewById(R.id.downloadingPb);
        TextView r2 = this.j;
        FontUtils.FontType r3 = FontUtils.FontType.HagoNumber;
        FontUtils.d(r2, FontUtils.b(r3));
        FontUtils.d(this.l, FontUtils.b(r3));
        this.n = (YYImageView) this.b.findViewById(R.id.btn_cancel);
        TextView r4 = (TextView) this.b.findViewById(R.id.tv_title);
        this.p = r4;
        FontUtils.d(r4, FontUtils.b(FontUtils.FontType.HagoTitle));
        this.t = (TextView) this.b.findViewById(R.id.tv_game_players);
        com.yy.hiyo.game.framework.match.d r6 = this.a;
        if (r6 != null) goto L5;
    L13:
        TextView r7 = this.p;
        FontUtils.FontType r8 = FontUtils.FontType.WenYueXinQingNianTi;
        r7.setTypeface(FontUtils.b(r8));
        this.o = (TextView) this.b.findViewById(R.id.tv_match_status);
        View r9 = LayoutInflater.from(r5).inflate(R.layout.game_match_tips, null);
        BubbleTextView r10 = (BubbleTextView) r9.findViewById(R.id.tv_game_match_tips);
        this.s = r10;
        r10.setFillColor(x0.b(R.color.game_im_pop_color));
        this.s.setCornerRadius(w0.d(3.0f));
        com.yy.weight.bubble.g r11 = new com.yy.weight.bubble.g(r9, this.s);
        this.B = r11;
        r11.m(false);
        this.B.l(false);
        this.x = (RoundImageView) this.b.findViewById(R.id.img_pk_icon);
        this.q = (BallTwinkleProgressBar) this.d.findViewById(R.id.prossgress_match);
        this.r = this.d.findViewById(R.id.layout_match_bar);
        this.u = (SVGAImageView) this.b.findViewById(R.id.svg_match_tips);
        this.v = (FrameLayout) this.b.findViewById(R.id.fl_match_tips);
        this.w = (TextView) this.b.findViewById(R.id.tv_match_tips);
        this.C = this.b.findViewById(R.id.ll_gold_game_flag);
        this.y = (LinearLayout) this.b.findViewById(R.id.ll_match_bg);
        this.F = (ImageView) this.c.findViewById(R.id.iv_coins_frame);
        this.G = (ImageView) this.d.findViewById(R.id.iv_coins_frame);
        this.H = (YYImageView) this.b.findViewById(R.id.iv_activity_banner);
        TextView r12 = this.w;
        if (r12 == null) goto L16;
        r12.setTypeface(Typeface.defaultFromStyle(1));
        this.w.setTypeface(FontUtils.b(r8));
    L16:
        View r13 = this.r;
        if (r13 == null) goto L19;
        r13.setVisibility(0);
    L19:
        this.g.setVisibility(8);
        this.F.setVisibility(8);
        this.G.setVisibility(8);
        SVGAImageView r14 = this.u;
        if (r14 == null) goto L22;
        r14.setFillMode(SVGAImageView.FillMode.Forward);
        this.u.setClearsAfterStop(false);
    L22:
        this.I = (ViewStub) this.b.findViewById(R.id.layout_match_invite);
        Bc();
        TextView r15 = this.h;
        if (r15 == null) goto L25;
        r15.setEllipsize(TextUtils.TruncateAt.END);
    L25:
        TextView r16 = this.i;
        if (r16 == null) goto L29;
        r16.setEllipsize(TextUtils.TruncateAt.END);
    L29:
        if (this.A == false) goto L38;
        com.yy.hiyo.game.framework.match.d r17 = this.a;
        if (r17 != null) goto L33;
        this.v.setVisibility(8);
        goto L38
    L33:
        if (r17.Bq() == false) goto L38;
        FrameLayout r18 = this.v;
        if (r18 == null) goto L38;
        r18.setVisibility(0);
        Cc();
    L38:
        com.yy.base.event.kvo.a.a(((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p0(), this, "onMyHeadFrameTypeUpdate");
        return;
    L5:
        if (r6.n7() == true) goto L7;
        this.t.setTypeface(FontUtils.b(FontUtils.FontType.WenYueXinQingNianTi));
        goto L13
    L7:
        TextView r19 = this.h;
        if (r19 == null) goto L10;
        r19.setTextColor(x0.b(R.color.black_0b0505));
    L10:
        TextView r20 = this.i;
        if (r20 == null) goto L13;
        r20.setTextColor(x0.b(R.color.black_0b0505));
        goto L13
    }

    protected com.yy.hiyo.dyres.inner.d getBgRes() {
        return com.yy.hiyo.game.framework.f.c;
    }

    @LayoutRes
    protected int getLayoutId() {
        com.yy.hiyo.game.framework.match.d r0 = this.a;
        if (r0 != null) goto L5;
        return R.layout.match_game_team_layout;
    L5:
        if (r0.n7() == false) goto L10;
        return R.layout.match_game_team_layout_new;
    L10:
        return R.layout.match_game_team_layout;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.game.framework.match.c
    public /* synthetic */ boolean j7() {
        return com.yy.hiyo.game.framework.match.b.d(this);
    }

    @Override // com.yy.hiyo.game.framework.match.c
    public void m2(UserInfoKS r3) {
        if (this.d != null) goto L5;
        return;
    L5:
        Oc(r3, this.i, this.g);
    }

    @Override // com.yy.hiyo.game.framework.match.c
    public void m8(GameInfo r3, CharSequence r4, long r5) {
        ViewStub r0 = this.I;
        if (r0 == null) goto L6;
        r0.setVisibility(0);
    L6:
        if (this.L == null) goto L11;
        String r1 = r3.getIconUrl();
        if (p1.E(r1) == false) goto L10;
        r1 = r3.getImIconUrl();
    L10:
        com.yy.base.imageloader.g.Q(this.L, r1 + x1.s(60));
    L11:
        TextView r6 = this.M;
        if (r6 == null) goto L15;
        r6.setText(r4);
    L15:
        if (this.K == null) goto L18;
        this.K.setText(getResources().getString(R.string.accept) + "(" + (r5 / 1000) + "s)");
        return;
    }

    @Override // com.yy.hiyo.game.framework.match.c
    public void mb() {
        BallTwinkleProgressBar r0 = this.q;
        if (r0 == null) goto L6;
        r0.i();
        this.r.setVisibility(8);
        return;
    }

    @KvoMethodAnnotation(name = "headFrameType", sourceClass = HeadFrameType.class)
    public void onMyHeadFrameTypeUpdate(com.yy.base.event.kvo.b r3) {
        if (this.f == null) goto L6;
        int r4 = (int) ((HeadFrameType) r3.t()).headFrameType;
        this.f.setHeadFrame(this.a.A(r4));
        return;
    }

    @Override // com.yy.hiyo.game.framework.match.c
    public void p7(GameInfo r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (this.p == null) goto L10;
        String r0 = r5.getGname();
        if (p1.E(r0) == false) goto L8;
        r0 = "";
    L8:
        this.p.setText(r0.toUpperCase());
    L10:
        if (this.t != null) goto L12;
        return;
    L12:
        if (r5.getGameMode() != 7) goto L16;
        TextView r6 = this.t;
        int r1 = R.string.short_title_match_game_2v2_type;
    L14:
        r6.setText(x0.k(r1));
        return;
    L16:
        if (r5.getPlayerCount() <= 0) goto L18;
        this.t.setText(x0.l(R.string.team_match_player_count, new Object[]{Integer.valueOf(r5.getPlayerCount())}));
        return;
    L18:
        r6 = this.t;
        r1 = R.string.short_title_match_game_type;
        goto L14
    }

    @Override // com.yy.hiyo.game.framework.match.c
    public void q9() {
        this.z = true;
        com.yy.weight.bubble.g r0 = this.B;
        if (r0 == null) goto L6;
        r0.dismiss();
        return;
    }

    @Override // com.yy.hiyo.game.framework.match.c
    public void qb() {
        View r0 = this.r;
        if (r0 == null) goto L6;
        r0.setVisibility(0);
        this.g.setVisibility(4);
        this.i.setVisibility(8);
        this.q.h();
        return;
    }

    @Override // com.yy.hiyo.game.framework.match.c
    public /* bridge */ /* synthetic */ void setMatchAnimEndListener(com.yy.base.callback.a r1) {
        com.yy.hiyo.game.framework.match.b.a(this, r1);
    }

    @Override // com.yy.hiyo.game.framework.match.c
    public void t8(GameDef.MatchStatus r3, String r4) {
        if (r3.equals(GameDef.MatchStatus.MATCHING) == false) goto L6;
        this.o.setText(r4);
        return;
    L6:
        if (r3.equals(GameDef.MatchStatus.MATCHING_SUCCESS) == false) goto L16;
        this.o.setText(x0.k(R.string.team_match_success));
        if (r.e(r4) == false) goto L11;
        return;
    L11:
        if (this.A == true) goto L13;
        r4 = r4.replace("#999999", "#ffffff").replace("#ff4a6d", "#fff45c");
    L13:
        this.s.setText(Html.fromHtml(r4));
        u.X(this.N, 360);
        return;
    }

    @Override // com.yy.hiyo.game.framework.match.c
    public void u7() {
        ViewStub r0 = this.I;
        if (r0 == null) goto L6;
        r0.setVisibility(8);
        return;
    }

    @Override // com.yy.hiyo.game.framework.match.c
    public /* synthetic */ void y0(int r1) {
        com.yy.hiyo.game.framework.match.b.b(this, r1);
    }
}
