package com.yy.game.gamemodule.pkgame.gameresult.ui;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.data.relation.Relation;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.game.wight.GameEmotionAnimView;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.game.framework.bean.EmojiBean;
import com.yy.hiyo.relation.base.follow.view.FollowView;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes5.dex */
public class GameResultAvatarView extends YYRelativeLayout {
    private Context a;
    protected com.yy.game.gamemodule.pkgame.gameresult.k b;
    RecycleImageView c;
    protected CircleImageView d;
    YYImageView f;
    YYFrameLayout g;
    YYTextView h;
    YYTextView i;
    View j;
    YYTextView k;
    YYTextView l;
    private FollowView m;
    YYPlaceHolderView n;
    int o;
    int p;
    int q;
    private View r;
    private YYTextView s;
    private GameEmotionAnimView t;
    private YYImageView u;
    private View v;
    protected View w;
    private YYTextView x;
    boolean y;

    class a implements View.OnClickListener {
        final /* synthetic */ GameResultAvatarView a;

        a(GameResultAvatarView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r1) {
            this.a.b.C0();
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ GameResultAvatarView a;

        b(GameResultAvatarView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r4) {
            Object r5 = this.a.d.getTag();
            com.yy.game.gamemodule.pkgame.gameresult.k r0 = this.a.b;
            if (r0 != null) goto L5;
        L7:
            StatisContent r6 = new StatisContent();
            r6.h("act", "hagoperf");
            r6.f("ifield", 1);
            r6.h("sfield", com.yy.base.guid.a.a().a());
            r6.h("perftype", "r_head_click");
            com.yy.yylite.commonbase.hiido.i.M(r6);
            return;
        L5:
            if ((r5 instanceof UserInfoKS) == false) goto L7;
            r0.l0(((UserInfoKS) r5).uid);
            goto L7
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ GameResultAvatarView a;

        c(GameResultAvatarView r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            this.a.b.o2();
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023779").p("function_id", "my_cions_click"));
        }
    }

    class d implements com.yy.hiyo.relation.base.follow.view.a {
        final /* synthetic */ String a;
        final /* synthetic */ UserInfoKS b;
        final /* synthetic */ GameResultAvatarView c;

        d(GameResultAvatarView r1, String r2, UserInfoKS r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.hiyo.relation.base.follow.view.a
        public boolean a(RelationInfo r4) {
            if (r4.isFollow() == true) goto L5;
            com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
            String r2 = "follow_click";
        L6:
            com.yy.yylite.commonbase.hiido.i.O(r5.p("function_id", r2).p("follow_enter_type", this.a));
            GameResultAvatarView.U(this.c, x0.k(R.string.im_follow_msg), this.b);
            return false;
        L5:
            r5 = com.yy.yylite.commonbase.hiido.a.o().d("20028823");
            r2 = "no_follow_click";
            goto L6
        }
    }

    class e implements Runnable {
        final /* synthetic */ View a;
        final /* synthetic */ GameResultAvatarView b;

        e(GameResultAvatarView r1, View r2) {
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

    class f extends AnimatorListenerAdapter {
        final /* synthetic */ boolean a;
        final /* synthetic */ GameResultAvatarView b;

        f(GameResultAvatarView r1, boolean r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r3) {
            super.onAnimationEnd(r3);
            if (this.a == false) goto L6;
            long r0 = ((com.yy.hiyo.coins.base.g) ServiceManagerProxy.d().U(com.yy.hiyo.coins.base.g.class)).CL().gameCoinCount;
            this.b.k.setText(String.valueOf(r0));
            return;
        }
    }

    class g implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ GameResultAvatarView a;

        g(GameResultAvatarView r1) {
            this.a = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator r2) {
            this.a.k.setText(r2.getAnimatedValue().toString());
        }
    }

    public GameResultAvatarView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.a = r1;
        this.q = w0.d(35.0f);
        W();
    }

    public static /* synthetic */ void S(GameResultAvatarView r0, RelationInfo r1, Relation r2) {
        r0.g0(r1, r2);
    }

    public static /* synthetic */ void T(String r0, UserInfoKS r1) {
        f0(r0, r1);
    }

    static /* synthetic */ void U(GameResultAvatarView r0, String r1, UserInfoKS r2) {
        r0.i0(r1, r2);
    }

    private View V(YYPlaceHolderView r4) {
        View r0 = View.inflate(getContext(), R.layout.layout_game_result_follow, null);
        if ((r0 instanceof FollowView) == false) goto L8;
        FollowView r1 = (FollowView) r0;
        if (r4 == null) goto L7;
        r4.c(r0);
        r1.Cc();
        ViewGroup.LayoutParams r5 = r1.getLayoutParams();
        r5.width = w0.d(24.0f);
        r5.height = w0.d(18.0f);
        r1.setLayoutParams(r5);
    L7:
        return r1;
    L8:
        return null;
    }

    private static /* synthetic */ void f0(String r8, UserInfoKS r9) {
        Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> r10 = com.yy.hiyo.im.n.a.J(r8, r9.uid, r9.avatar, r9.nick, null, false);
        ((com.yy.hiyo.im.r) ServiceManagerProxy.d().U(com.yy.hiyo.im.r.class)).wx().c((com.yy.hiyo.im.base.m) r10.first, (ImMessageDBBean) r10.second, null);
    }

    private /* synthetic */ void g0(RelationInfo r2, Relation r3) {
        if (r2.isFollow() == true) goto L6;
        this.m.setClickable(true);
    L9:
        this.y = true;
        return;
    L6:
        if (this.y == true) goto L8;
        this.m.setVisibility(8);
    L8:
        this.m.setClickable(false);
        goto L9
    }

    private void i0(final String r2, final UserInfoKS r3) {
        u.q(new com.yy.game.gamemodule.pkgame.gameresult.ui.d(r2, r3));
    }

    private void p0(int r3, int r4, int r5, int r6, boolean r7) {
        YYTextView r0 = this.h;
        if (r0 != null) goto L5;
    L7:
        if (r7 == false) goto L9;
        this.u.setVisibility(0);
        this.u.setImageResource(R.drawable.game_result_lose);
        this.d.setBorderWidth(0);
    L12:
        RecycleImageView r8 = this.c;
        if (r8 == null) goto L16;
        r8.setVisibility(8);
        return;
    L16:
        return;
    L9:
        CircleImageView r9 = this.d;
        if (r9 == null) goto L12;
        r9.setBorderColor(x0.b(r6));
        goto L12
    L5:
        if (this.g == null) goto L7;
        r0.setText(String.valueOf(r3));
        this.g.setBackgroundResource(r4);
        this.h.setShadowLayer(5.0f, 0.0f, 8.0f, x0.b(r5));
        goto L7
    }

    protected void W() {
        View.inflate(this.a, getLayoutId(), this);
        this.r = findViewById(R.id.layout_coin_limit);
        this.s = (YYTextView) findViewById(R.id.tv_limit);
        this.c = (RecycleImageView) findViewById(R.id.iv_crown);
        this.g = (YYFrameLayout) findViewById(R.id.tv_score_bg);
        this.h = (YYTextView) findViewById(R.id.tv_score);
        this.j = findViewById(R.id.layout_coins);
        this.u = (YYImageView) findViewById(R.id.iv_ring);
        this.k = (YYTextView) findViewById(R.id.tv_coins_num);
        FontUtils.d(this.h, FontUtils.b(FontUtils.FontType.CaptainAmerica));
        this.i = (YYTextView) findViewById(R.id.tv_user_name);
        this.l = (YYTextView) findViewById(R.id.tv_coins_change_num);
        this.d = (CircleImageView) findViewById(R.id.img_avtor);
        this.w = findViewById(R.id.rl_avtor);
        this.x = (YYTextView) findViewById(R.id.tv_left);
        this.f = (YYImageView) findViewById(R.id.iv_btn_like);
        this.v = findViewById(R.id.layout_name);
        this.t = (GameEmotionAnimView) findViewById(R.id.emotion);
        this.n = (YYPlaceHolderView) findViewById(R.id.followPlace);
        YYTextView r0 = this.l;
        FontUtils.FontType r1 = FontUtils.FontType.WenYueXinQingNianTi;
        r0.setTypeface(FontUtils.b(r1));
        this.k.setTypeface(FontUtils.b(r1));
        this.f.setVisibility(8);
        d0(V(this.n));
        this.f.setOnClickListener(new a(this));
        this.d.setOnClickListener(new b(this));
        this.j.setOnClickListener(new c(this));
    }

    public void X() {
        YYImageView r0 = this.f;
        ((View) r0.getParent()).post(new e(this, r0));
    }

    public void Y(int[] r2) {
        this.d.getLocationInWindow(r2);
    }

    public void Z(int[] r2) {
        this.i.getLocationInWindow(r2);
    }

    public void b0() {
        this.r.setVisibility(8);
    }

    public void c0() {
        this.g.setVisibility(8);
    }

    public void d0(View r2) {
        if ((r2 instanceof FollowView) == false) goto L6;
        this.m = (FollowView) r2;
        return;
    }

    public FollowView getFollowView() {
        return this.m;
    }

    public int getGameLikeHeight() {
        return this.f.getHeight();
    }

    public View getGameLikeView() {
        return this.f;
    }

    public int getGameLikeWidth() {
        return this.f.getWidth();
    }

    public int getHeadHeight() {
        return this.d.getHeight();
    }

    public int getHeadWidth() {
        return this.d.getWidth();
    }

    protected int getLayoutId() {
        return R.layout.game_result_content_new;
    }

    public int getNameHeight() {
        return this.i.getHeight();
    }

    public View getNameView() {
        return this.i;
    }

    public int getNameWidth() {
        return this.i.getWidth();
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void h0(EmojiBean r2) {
        GameEmotionAnimView r0 = this.t;
        if (r0 == null) goto L6;
        r0.qc(r2);
        return;
    }

    protected void j0(String r2) {
        this.l.setText(r2);
    }

    public void k0(int r2, int r3, int r4, boolean r5) {
        this.o = r2;
        this.p = r3;
        this.j.setVisibility(0);
        this.l.setVisibility(0);
        if (r5 == false) goto L10;
        if (r4 == 0) goto L10;
        String r6 = String.valueOf(r4);
        if (r4 >= 0) goto L8;
        this.l.setTextColor(x0.b(R.color.font_black_op_26));
    L9:
        j0(r6);
    L11:
        this.k.setText(String.valueOf(r2));
        return;
    L8:
        r6 = "+" + r6;
    L10:
        this.l.setVisibility(8);
        goto L11
    }

    public void m0(String r3) {
        if (x0.k(R.string.tips_up_to_limit).equals(r3) == false) goto L6;
        this.r.setVisibility(0);
        this.s.setText(r3);
        return;
    }

    public void n0(boolean r4) {
        ValueAnimator r0 = com.yy.base.ani.h.ofInt(new int[]{this.o, this.p});
        r0.setDuration(1000);
        r0.addListener(new f(this, r4));
        r0.addUpdateListener(new g(this));
        com.yy.base.ani.a.c(r0, this, "");
        r0.start();
    }

    public void o0(boolean r2) {
        YYTextView r0 = this.x;
        if (r2 == false) goto L5;
        int r3 = 0;
    L6:
        r0.setVisibility(r3);
        return;
    L5:
        r3 = 8;
        goto L6
    }

    public void q0(int r7, boolean r8) {
        p0(r7, R.drawable.game_result_record_score_tie, R.color.game_result_tie_shadow, R.color.game_result_tie_avatar_border_color, r8);
    }

    public void r0(int r7, boolean r8) {
        p0(r7, R.drawable.game_result_record_score_lose, R.color.game_result_lose_shadow, R.color.game_result_lose_avatar_border_color, r8);
    }

    public void setAvatarEnable(boolean r2) {
        this.d.setEnabled(r2);
    }

    public void setCoinsEnable(boolean r2) {
        this.j.setEnabled(r2);
    }

    public void setGameLikeEnable(boolean r2) {
        this.f.setEnabled(r2);
    }

    public void setGameLikeVisibility(int r3) {
        if (com.yy.appbase.abtest.newab.a.f.equals(com.yy.appbase.abtest.newab.d.B.getTest()) == false) goto L5;
        this.m.setVisibility(r3);
        this.f.setVisibility(8);
    L7:
        if (this.b != null) goto L9;
        return;
    L9:
        if (this.f.getVisibility() != 0) goto L13;
        this.b.i2("like_show");
        return;
    L13:
        return;
    L5:
        this.m.setVisibility(8);
        this.f.setVisibility(r3);
        goto L7
    }

    public void setUICallback(com.yy.game.gamemodule.pkgame.gameresult.k r1) {
        this.b = r1;
    }

    public void t0(int r2, boolean r3) {
        this.b.k2(this, r2);
        if (this.h == null) goto L8;
        YYFrameLayout r4 = this.g;
        if (r4 == null) goto L8;
        r4.setBackgroundResource(R.drawable.game_result_record_score_win);
    L8:
        if (r3 == false) goto L10;
        this.u.setVisibility(0);
        this.u.setImageResource(R.drawable.game_result_win);
        this.d.setBorderWidth(0);
    L13:
        RecycleImageView r5 = this.c;
        if (r5 == null) goto L17;
        r5.setVisibility(0);
        return;
    L17:
        return;
    L10:
        CircleImageView r6 = this.d;
        if (r6 == null) goto L13;
        r6.setBorderColor(x0.b(R.color.game_result_win_avatar_border_color));
        goto L13
    }

    public void u0(UserInfoKS r5) {
        this.i.setText(r5.nick);
        com.yy.base.imageloader.g.R(this.d, r5.avatar + x1.s(75), com.yy.appbase.ui.utils.b.a(r5.sex));
        this.d.setTag(r5);
        FollowView r0 = this.m;
        if (r0 == null) goto L8;
        r0.setFollowStatusListener(new com.yy.game.gamemodule.pkgame.gameresult.ui.c(this));
        String r1 = String.valueOf(25);
        this.m.setClickInterceptor(new d(this, r1, r5));
        if (com.yy.appbase.abtest.newab.a.f.equals(com.yy.appbase.abtest.newab.d.B.getTest()) == false) goto L9;
        this.m.lc(r5.uid, com.yy.hiyo.relation.base.follow.c.a.b(r1));
        return;
    L9:
        return;
    }
}
