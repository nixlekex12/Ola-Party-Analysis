package com.yy.game.gamemodule.pkgame.gameresult.ui;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.Html;
import android.text.TextUtils;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.game.gamemodule.pkgame.gameresult.GameResultTipsManager;
import com.yy.game.wight.GameEmotionAnimView;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.emotion.base.emoji.EmojiManager;
import com.yy.hiyo.game.base.BarrageInfo;
import com.yy.hiyo.game.base.bean.GameDef;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.framework.bean.EmojiBean;
import com.yy.hiyo.game.framework.bean.GameCooperationRank;
import com.yy.hiyo.game.framework.bean.GameResultMsgBean;
import com.yy.hiyo.game.service.IGameService;
import com.yy.weight.image.RoundImageView;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class e extends BaseResultPager implements com.yy.game.gamemodule.pkgame.gameresult.n {
    private SVGAImageView A;
    private TextView B;
    private TextView C;
    private YYFrameLayout D;
    private YYFrameLayout E;
    private YYTextView F;
    private YYTextView G;
    private YYTextView H;
    private YYTextView I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private RecycleImageView f897J;
    private RecycleImageView K;
    private LinearLayout L;
    private LinearLayout M;
    private LinearLayout N;
    private LinearLayout O;
    private ImageView P;
    private boolean Q;
    private View g;
    private com.yy.game.gamemodule.pkgame.gameresult.l h;
    private TextView i;
    private TextView j;
    private TextView k;
    private ViewGroup l;
    private ViewGroup m;
    private RoundImageView n;
    private RoundImageView o;
    private View p;
    private View q;
    private GameEmotionAnimView r;
    private GameEmotionAnimView s;
    private TextView t;
    private TextView u;
    private TextView v;
    private RecycleImageView w;
    private RecycleImageView x;
    private SVGAImageView y;
    private SVGAImageView z;

    class a implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ e b;

        a(e r1, View r2) {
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

    class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ e a;

        b(e r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r1) {
            e.p0(this.a);
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ e a;

        c(e r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            e.q0(this.a).I();
            e.q0(this.a).setVisibility(8);
        }
    }

    class d implements Runnable {
        final /* synthetic */ e a;

        d(e r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            String r0 = GameResultTipsManager.Instance.getPlayAgainTips();
            if (TextUtils.isEmpty(r0) == false) goto L5;
            return;
        L5:
            if (e.h0(this.a) == null) goto L9;
            e.g0(this.a, true);
            e.h0(this.a).setText(r0);
            this.a.K1();
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.game.gamemodule.pkgame.gameresult.ui.e$e, reason: collision with other inner class name */
    class ViewOnClickListenerC0902e implements View.OnClickListener {
        final /* synthetic */ e a;

        ViewOnClickListenerC0902e(e r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            if (e.f0(this.a) == false) goto L5;
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023779").p("function_id", "play_again_pop_click"));
        L5:
            e.i0(this.a).PH(!x0.k(R.string.joingame).equals(e.h0(this.a).getText().toString()));
        }
    }

    class f implements View.OnClickListener {
        final /* synthetic */ e a;

        f(e r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r2) {
            if (e.i0(this.a).E8() == false) goto L6;
            e.i0(this.a).xh();
            return;
        L6:
            e.i0(this.a).BK();
            e.i0(this.a).i2("more_game");
        }
    }

    class g implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ e a;

        g(e r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r1) {
            if (e.j0(this.a) == null) goto L6;
            e.j0(this.a).A();
            return;
        }
    }

    class h implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ e a;

        h(e r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r1) {
        }
    }

    class i implements View.OnClickListener {
        final /* synthetic */ e a;

        i(e r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            e.i0(this.a).C0();
        }
    }

    class j implements View.OnClickListener {
        final /* synthetic */ e a;

        j(e r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r4) {
            if (e.i0(this.a) == null) goto L8;
            Object r5 = e.k0(this.a).getTag();
            if ((r5 instanceof UserInfoKS) == false) goto L9;
            e.i0(this.a).l0(((UserInfoKS) r5).uid);
            return;
        L9:
            return;
        }
    }

    class k implements Runnable {
        final /* synthetic */ e a;

        k(e r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (e.m0(this.a).getHeight() <= 0) goto L5;
            int r0 = e.m0(this.a).getHeight();
        L7:
            if (e.n0(this.a).getVisibility() != 8) goto L9;
            r0 = w0.d(40.0f);
        L9:
            ObjectAnimator r1 = com.yy.base.ani.g.b(e.n0(this.a), "translationY", new float[]{0.0f, r0});
            ObjectAnimator r2 = com.yy.base.ani.g.b(e.n0(this.a), "alpha", new float[]{1.0f, 0.3f});
            AnimatorSet r3 = com.yy.base.ani.f.a();
            com.yy.base.ani.a.c(r3, e.n0(this.a), "");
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
        final /* synthetic */ e a;

        l(e r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            e.h0(this.a).setText(x0.k(R.string.joingame));
            e.h0(this.a).setBackgroundResource(R.drawable.green_round_3);
            e.h0(this.a).setScaleX(1.0f);
            e.h0(this.a).setScaleY(1.0f);
            e.h0(this.a).setAlpha(1.0f);
            e.o0(this.a).setVisibility(8);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r1) {
        }
    }

    class m implements Runnable {
        final /* synthetic */ e a;

        m(e r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.Z(com.yy.game.a.A, true);
        }
    }

    public e(Context r1, com.yy.game.gamemodule.pkgame.gameresult.l r2) {
        super(r1);
        this.h = r2;
        createView(r1);
    }

    private void createView(Context r8) {
        View r9 = View.inflate(r8, R.layout.game_result_double_team_land, null);
        this.g = r9;
        r9.setPadding(0, x0.d(R.dimen.ver_game_result_top_padding), 0, 0);
        addView(this.g, new ViewGroup.LayoutParams(-1, -1));
        ((RecycleImageView) this.g.findViewById(R.id.layout_mine).findViewById(R.id.img_like)).setVisibility(8);
        TextView r10 = (TextView) this.g.findViewById(R.id.tv_score_tips);
        FontUtils.FontType r1 = FontUtils.FontType.WenYueXinQingNianTi;
        r10.setTypeface(FontUtils.b(r1));
        this.D = (YYFrameLayout) this.g.findViewById(R.id.fl_im_other_container);
        this.E = (YYFrameLayout) this.g.findViewById(R.id.fl_im_my_container);
        this.C = (TextView) this.g.findViewById(R.id.tv_game_result_score);
        TextView r11 = (TextView) this.g.findViewById(R.id.tv_game_result_rank);
        this.B = r11;
        r11.setTypeface(Typeface.defaultFromStyle(1));
        if (this.p != null) goto L5;
        this.p = this.h.DD();
    L5:
        View r12 = this.p;
        if (r12 != null) goto L8;
    L10:
        this.p = this.h.DD();
        this.t = (TextView) this.g.findViewById(R.id.btn_join);
        this.u = (TextView) this.g.findViewById(R.id.btn_join_tmp);
        this.t.setTypeface(FontUtils.b(r1));
        this.t.setStateListAnimator(x0.j(R.animator.result_btn_selector));
        this.t.setOnClickListener(new ViewOnClickListenerC0902e(this));
        TextView r13 = (TextView) this.g.findViewById(R.id.tv_team_and);
        this.i = r13;
        r13.setTypeface(FontUtils.b(FontUtils.FontType.DINMittelschriftAlternate));
        this.v = (TextView) this.g.findViewById(R.id.btn_change_op);
        this.y = (SVGAImageView) this.g.findViewById(R.id.svg_back);
        this.z = (SVGAImageView) this.g.findViewById(R.id.svg_like);
        this.A = (SVGAImageView) this.g.findViewById(R.id.svg_like_success);
        this.v.setText(x0.k(R.string.more_game));
        this.v.setStateListAnimator(x0.j(R.animator.result_btn_selector));
        this.v.setOnClickListener(new f(this));
        this.D = (YYFrameLayout) findViewById(R.id.fl_im_other_container);
        this.E = (YYFrameLayout) findViewById(R.id.fl_im_my_container);
        this.F = (YYTextView) this.D.findViewById(R.id.game_result_im1_tv);
        this.G = (YYTextView) this.D.findViewById(R.id.game_result_im2_tv);
        this.H = (YYTextView) this.E.findViewById(R.id.game_result_im1_tv);
        this.I = (YYTextView) this.E.findViewById(R.id.game_result_im2_tv);
        this.f897J = (RecycleImageView) this.D.findViewById(R.id.game_img);
        this.K = (RecycleImageView) this.D.findViewById(R.id.game_img_2);
        this.L = (LinearLayout) this.D.findViewById(R.id.msg_layout_1);
        this.M = (LinearLayout) this.D.findViewById(R.id.msg_layout_2);
        this.N = (LinearLayout) this.E.findViewById(R.id.msg_layout_1);
        this.O = (LinearLayout) this.E.findViewById(R.id.msg_layout_2);
        this.P = (ImageView) findViewById(R.id.iv_game_result_light);
        this.v.setTypeface(FontUtils.b(r1));
        this.q = this.h.gc();
        RelativeLayout.LayoutParams r14 = new RelativeLayout.LayoutParams(-2, -2);
        r14.addRule(10);
        r14.setMargins(0, x0.d(R.dimen.ver_game_result_top_padding), 0, 0);
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-2, -2);
        r0.addRule(11);
        int r2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int r3 = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.q.measure(r2, r3);
        r0.setMargins(0, this.q.getMeasuredHeight() + w0.d(30.0f), w0.d(15.0f), 0);
        addView(this.q, r14);
        addView(this.p, r0);
        t0();
        u0();
        DyResLoader r15 = DyResLoader.a;
        r15.k(this.y, com.yy.game.a.e0, new g(this));
        r15.k(this.A, com.yy.game.a.r, new h(this));
        return;
    L8:
        if ((r12.getParent() instanceof ViewGroup) == false) goto L10;
        ((ViewGroup) this.p.getParent()).removeView(this.p);
        goto L10
    }

    static /* synthetic */ boolean f0(e r0) {
        return r0.Q;
    }

    static /* synthetic */ boolean g0(e r0, boolean r1) {
        r0.Q = r1;
        return r1;
    }

    static /* synthetic */ TextView h0(e r0) {
        return r0.t;
    }

    static /* synthetic */ com.yy.game.gamemodule.pkgame.gameresult.l i0(e r0) {
        return r0.h;
    }

    static /* synthetic */ SVGAImageView j0(e r0) {
        return r0.y;
    }

    static /* synthetic */ RoundImageView k0(e r0) {
        return r0.o;
    }

    static /* synthetic */ LinearLayout m0(e r0) {
        return r0.L;
    }

    static /* synthetic */ LinearLayout n0(e r0) {
        return r0.M;
    }

    static /* synthetic */ TextView o0(e r0) {
        return r0.u;
    }

    static /* synthetic */ void p0(e r0) {
        r0.v0();
    }

    static /* synthetic */ SVGAImageView q0(e r0) {
        return r0.z;
    }

    private void r0(View r3) {
        ((View) r3.getParent()).post(new a(this, r3));
    }

    private void t0() {
        View r0 = this.g;
        if (r0 == null) goto L6;
        ViewGroup r1 = (ViewGroup) r0.findViewById(R.id.layout_mine);
        this.l = r1;
        this.j = (TextView) r1.findViewById(R.id.tv_user_name);
        this.n = (RoundImageView) this.l.findViewById(R.id.img_avtor);
        this.r = (GameEmotionAnimView) findViewById(R.id.emotion);
        RecycleImageView r2 = (RecycleImageView) this.l.findViewById(R.id.img_like);
        this.w = r2;
        r2.setVisibility(8);
        return;
    }

    private void u0() {
        View r0 = this.g;
        if (r0 == null) goto L6;
        ViewGroup r1 = (ViewGroup) r0.findViewById(R.id.layout_other);
        this.m = r1;
        this.k = (TextView) r1.findViewById(R.id.tv_user_name_right);
        this.o = (RoundImageView) this.m.findViewById(R.id.img_avtor_right);
        this.s = (GameEmotionAnimView) findViewById(R.id.emotion_right);
        RecycleImageView r2 = (RecycleImageView) this.m.findViewById(R.id.iv_btn_like);
        this.x = r2;
        r2.setVisibility(0);
        this.x.setOnClickListener(new i(this));
        this.o.setOnClickListener(new j(this));
        r0(this.x);
        return;
    }

    private void v0() {
        SVGAImageView r0 = this.z;
        if (r0 == null) goto L6;
        r0.A();
        this.z.setOnClickListener(new c(this));
        return;
    }

    private void w0() {
        ObjectAnimator r0 = com.yy.base.ani.g.b(this.L, "scaleX", new float[]{0.0f, 1.3f, 1.0f});
        ObjectAnimator r1 = com.yy.base.ani.g.b(this.L, "scaleY", new float[]{0.0f, 1.3f, 1.0f});
        AnimatorSet r2 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r2, this.L, "");
        r2.setDuration(500);
        r2.playTogether(new Animator[]{r0, r1});
        r2.setInterpolator(new AccelerateDecelerateInterpolator());
        r2.start();
    }

    private void x0() {
        this.L.post(new k(this));
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void B1(String r1) {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ boolean C2() {
        return com.yy.game.gamemodule.pkgame.gameresult.m.d(this);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void D1(int r3) {
        TextView r0 = this.C;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r3 != (-1)) goto L10;
        r0.setTypeface(FontUtils.b(FontUtils.FontType.WenYueXinQingNianTi));
        this.C.setTextSize(2, 20.0f);
        TextView r4 = this.C;
        int r1 = R.string.game_double_null_score;
    L8:
        r4.setText(x0.k(r1));
        return;
    L10:
        if (r3 != (-2)) goto L15;
        r0.setTypeface(FontUtils.b(FontUtils.FontType.CaptainAmerica));
        this.C.setTextSize(x0.d(R.dimen.double_game_result_score));
        this.C.setText("0");
        r4 = this.B;
        if (r4 == null) goto L16;
        r1 = R.string.tips_team_game_exit_hint;
        goto L8
    L16:
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void E1() {
        SVGAImageView r0 = this.z;
        if (r0 != null) goto L5;
        return;
    L5:
        DyResLoader.a.k(r0, com.yy.game.a.z, new b(this));
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void F1(UserInfoKS r1, UserInfoKS r2, UserInfoKS r3, UserInfoKS r4) {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void G1(boolean r2) {
        if (r2 == false) goto L5;
        this.N.setVisibility(8);
        LinearLayout r3 = this.O;
    L6:
        r3.setVisibility(8);
        return;
    L5:
        this.L.setVisibility(8);
        r3 = this.M;
        goto L6
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void J1(boolean r2) {
        Z(com.yy.game.a.D, false);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void K1() {
        ImageView r0 = this.P;
        if (r0 == null) goto L5;
        r0.setVisibility(0);
    L5:
        c0(this.t, this.P);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void L1(String r1, com.yy.hiyo.game.coins.a r2) {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void M1() {
        com.yy.game.gamemodule.pkgame.gameresult.m.a(this);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void M2(EmojiBean r1, int r2) {
        if (r2 != 0) goto L6;
        GameEmotionAnimView r3 = this.r;
        if (r3 == null) goto L10;
    L8:
        r3.qc(r1);
        return;
    L10:
        return;
    L6:
        r3 = this.s;
        if (r3 != null) goto L8;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void R0(int r1) {
        com.yy.game.gamemodule.pkgame.gameresult.m.l(this, r1);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void R1() {
        TextView r0 = this.t;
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
        u.X(new m(this), 300);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void U2() {
        this.t.setTextSize(2, 18.0f);
        this.v.setTextSize(2, 18.0f);
        this.t.setText(x0.k(R.string.game_result_play_with_real_people));
        this.t.setBackgroundResource(R.drawable.red_round_3_selector);
        this.v.setText(x0.k(R.string.game_result_practice_again));
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void W0() {
        b0(this.x);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public /* synthetic */ void X0(GameInfo r1, List r2) {
        com.yy.game.gamemodule.pkgame.gameresult.m.o(this, r1, r2);
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void Y0(UserInfoKS r6, UserInfoKS r7) {
        String r1 = "";
        if (r6 == null) goto L9;
        TextView r2 = this.j;
        if (com.yy.base.utils.r.e(r6.nick) == false) goto L7;
        String r3 = "";
    L8:
        r2.setText(r3);
        com.yy.base.imageloader.g.R(this.n, r6.avatar + x1.s(75), com.yy.appbase.ui.utils.b.a(r6.sex));
        this.n.setTag(r6);
        goto L9
    L7:
        r3 = r6.nick.trim();
    L9:
        if (r7 == null) goto L16;
        TextView r8 = this.k;
        if (com.yy.base.utils.r.e(r7.nick) == true) goto L14;
        r1 = r7.nick.trim();
    L14:
        r8.setText(r1);
        com.yy.base.imageloader.g.R(this.o, r7.avatar + x1.s(75), com.yy.appbase.ui.utils.b.a(r7.sex));
        this.o.setTag(r7);
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void Z0() {
        u.X(new d(this), 500);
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

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void d1() {
        d0();
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void e1(int r1, int r2) {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.ui.BaseResultPager
    public View getOtherBtnLikeView() {
        return this.x;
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
        this.v.setVisibility(0);
        return;
    L7:
        if (r3 != IGameService.GAME_FROM.FROM_MATCH.value()) goto L10;
        this.v.setVisibility(0);
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void m2(GameDef.PKGameInviteStatus r8) {
        this.t.setEnabled(true);
        if (this.h.E8() == false) goto L6;
        U2();
        return;
    L6:
        this.t.setTextSize(2, 20.0f);
        this.v.setTextSize(2, 20.0f);
        if (r8 != GameDef.PKGameInviteStatus.JOIN_GAME) goto L10;
        this.u.setText(x0.k(R.string.joingame));
        this.u.setBackgroundResource(R.drawable.green_round_3);
        this.u.setVisibility(0);
        ObjectAnimator r9 = com.yy.base.ani.g.b(this.u, "alpha", new float[]{0.0f, 1.0f});
        ObjectAnimator r0 = com.yy.base.ani.g.b(this.t, "alpha", new float[]{1.0f, 0.0f});
        ObjectAnimator r2 = com.yy.base.ani.g.b(this.u, "scaleY", new float[]{0.8f, 1.0f});
        ObjectAnimator r3 = com.yy.base.ani.g.b(this.t, "scaleY", new float[]{1.0f, 0.8f});
        ObjectAnimator r4 = com.yy.base.ani.g.b(this.u, "scaleX", new float[]{0.8f, 1.0f});
        ObjectAnimator r1 = com.yy.base.ani.g.b(this.t, "scaleX", new float[]{1.0f, 0.8f});
        AnimatorSet r5 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r5, this, "");
        r5.play(r9).with(r0).with(r2).with(r3).with(r4).with(r1);
        r5.setDuration(150);
        r5.addListener(new l(this));
        r5.start();
        return;
    L10:
        if (r8 != GameDef.PKGameInviteStatus.JOIN_OTHER_GAME) goto L16;
        if (com.yy.base.logger.m.o() == true) goto L14;
        com.yy.base.logger.m.o();
    L14:
        this.t.setText(x0.k(R.string.joingame));
        this.t.setBackgroundResource(R.drawable.green_round_3);
        return;
    L16:
        if (r8 != GameDef.PKGameInviteStatus.PLAY_AGAIN) goto L20;
        this.t.setText(x0.k(R.string.play_again));
        TextView r10 = this.t;
        int r6 = R.drawable.red_round_3_selector;
    L18:
        r10.setBackgroundResource(r6);
        return;
    L20:
        if (r8 != GameDef.PKGameInviteStatus.WAIT_OPPOENT) goto L25;
        d0();
        this.t.setEnabled(false);
        this.t.setText(x0.k(R.string.wait_for_oppent));
        r10 = this.t;
        r6 = R.drawable.gary_round_3;
        goto L18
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

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void onShow() {
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void p1(LinkedList<GameResultMsgBean> r6) {
        if (r6 != null) goto L4;
        return;
    L4:
        if (r6.size() <= 0) goto L40;
        U();
        if (r6.size() != 1) goto L18;
        this.M.setVisibility(8);
        GameResultMsgBean r7 = r6.get(0);
        if (p1.G(r7.b()) == false) goto L11;
        this.f897J.setVisibility(0);
        com.yy.base.imageloader.g.Q(this.f897J, r7.b());
    L13:
        if (TextUtils.isEmpty(r7.b()) == false) goto L15;
        YYTextView r0 = this.F;
        CharSequence r8 = EmojiManager.INSTANCE.getExpressionString(r7.a().toString());
    L16:
        r0.setText(r8);
        w0();
        this.L.setVisibility(0);
        return;
    L15:
        r0 = this.F;
        r8 = r7.a();
        goto L16
    L11:
        this.f897J.setVisibility(8);
        goto L13
    L18:
        if (r6.size() != 2) goto L39;
        this.D.setVisibility(0);
        GameResultMsgBean r1 = r6.get(1);
        if (p1.G(r1.b()) == false) goto L22;
        this.f897J.setVisibility(0);
        com.yy.base.imageloader.g.Q(this.f897J, r1.b());
    L24:
        if (TextUtils.isEmpty(r1.b()) == false) goto L26;
        YYTextView r2 = this.F;
        CharSequence r3 = EmojiManager.INSTANCE.getExpressionString(r1.a().toString());
    L27:
        r2.setText(r3);
        GameResultMsgBean r9 = r6.get(0);
        if (TextUtils.isEmpty(r9.b()) == false) goto L30;
        YYTextView r4 = this.G;
        CharSequence r5 = EmojiManager.INSTANCE.getExpressionString(r9.a().toString());
    L31:
        r4.setText(r5);
        if (TextUtils.isEmpty(r9.b()) == true) goto L34;
        this.K.setVisibility(0);
        com.yy.base.imageloader.g.Q(this.K, r9.b());
    L35:
        this.L.setVisibility(0);
        this.M.setVisibility(0);
        w0();
        x0();
        return;
    L34:
        this.K.setVisibility(8);
        goto L35
    L30:
        r4 = this.G;
        r5 = r9.a();
        goto L31
    L26:
        r2 = this.F;
        r3 = r1.a();
        goto L27
    L22:
        this.f897J.setVisibility(8);
        goto L24
    L39:
        return;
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
    public void v2(GameCooperationRank r4) {
        if (this.B != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r4.rankValue) == true) goto L9;
        com.yy.base.logger.m.l("GameResultDoubleLandPager", "updateScoreRank:" + r4.rankValue, new Object[0]);
        this.B.setText(r4.rankValue);
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void w1(int r3) {
        TextView r0 = this.C;
        if (r0 == null) goto L6;
        r0.setTypeface(FontUtils.b(FontUtils.FontType.CaptainAmerica));
        this.C.setTextSize(x0.d(R.dimen.double_game_result_score));
        this.C.setText(r3 + "");
        return;
    }

    @Override // com.yy.game.gamemodule.pkgame.gameresult.n
    public void x1(GameDef.GameResult r1, boolean r2, int r3) {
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
        if (r5.size() != 1) goto L8;
        this.O.setVisibility(8);
        GameResultMsgBean r6 = r5.get(0);
        this.H.setText(r6.a());
        w0();
        this.N.setVisibility(0);
        return;
    L8:
        if (r5.size() != 2) goto L12;
        this.E.setVisibility(0);
        GameResultMsgBean r0 = r5.get(1);
        this.H.setText(r0.a());
        this.I.setText(r5.get(0).a());
        this.N.setVisibility(0);
        this.O.setVisibility(0);
        w0();
        x0();
        return;
    }
}
