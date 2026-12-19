package com.yy.hiyo.module.homepage.returnuser;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;
import net.ihago.act.api.returnusers.ActionInfo;
import net.ihago.act.api.returnusers.ActionType;

/* JADX INFO: loaded from: classes8.dex */
public class j extends YYRelativeLayout implements View.OnClickListener {
    private RoundImageView a;
    private YYImageView b;
    private YYImageView c;
    private View d;
    private CircleImageView f;
    private View g;
    private RoundImageView h;
    private YYTextView i;
    private YYTextView j;
    private YYTextView k;
    private View l;
    private YYImageView m;
    private YYTextView n;
    private View o;
    private RoundImageView p;
    private CircleImageView q;
    private YYTextView r;
    private YYTextView s;
    private View t;
    private com.yy.hiyo.module.homepage.returnuser.a u;
    private Runnable v;
    private Runnable w;
    private ValueAnimator x;

    class a implements Animator.AnimatorListener {
        final /* synthetic */ j a;

        a(j r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r3) {
            u.X(j.V(this.a), 3000);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r1) {
        }
    }

    public j(Context r3) {
        super(r3);
        this.v = new g(this);
        this.w = new h(this);
        LayoutInflater.from(r3).inflate(R.layout.view_return_user_layout, this);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        initView();
    }

    public static /* synthetic */ void S(j r0, ValueAnimator r1) {
        r0.X(r1);
    }

    public static /* synthetic */ void T(j r0) {
        r0.W();
    }

    public static /* synthetic */ void U(j r0) {
        r0.Y();
    }

    static /* synthetic */ Runnable V(j r0) {
        return r0.w;
    }

    private void W() {
        this.s.setVisibility(8);
    }

    private /* synthetic */ void X(ValueAnimator r2) {
        float r3 = ((Float) r2.getAnimatedValue()).floatValue();
        if (Float.isNaN(r3) == false) goto L5;
        return;
    L5:
        if (Float.isInfinite(r3) == true) goto L10;
        this.s.setScaleX(r3);
        this.s.setScaleY(r3);
        return;
    }

    private void Y() {
        this.s.setVisibility(0);
        this.s.setText(x0.k(R.string.tips_return_user_channel_bubble_text));
        ValueAnimator r0 = com.yy.base.ani.h.ofFloat(new float[]{0.01f, 1.0f}).setDuration(600);
        this.x = r0;
        com.yy.base.ani.a.c(r0, this, "");
        this.x.addUpdateListener(new i(this));
        this.x.addListener(new a(this));
        this.x.start();
    }

    private void Z(ActionInfo r5) {
        this.d.setVisibility(0);
        if (r.e(r5.room_id) == false) goto L5;
        this.f.setImageResource(R.drawable.ic_return_user_channel_list);
        this.i.setVisibility(4);
    L6:
        this.m.setVisibility(0);
        this.m.setImageResource(R.drawable.ic_return_user_diamond);
        this.n.setText("+" + r5.diamonds);
        this.a.setImageResource(R.drawable.bg_return_user_title_channel);
        this.j.setText(x0.k(R.string.tips_return_user_welcome_back));
        this.k.setText(x0.k(R.string.tips_return_user_diamond_channel));
        this.r.setText(x0.k(R.string.btn_return_user_get_award_to_channel));
        return;
    L5:
        com.yy.base.imageloader.g.Q(this.f, r5.avatar);
        this.i.setText(r5.room_invite_name);
        u.X(this.v, 2000);
        goto L6
    }

    private void b0(ActionInfo r3) {
        this.a.setImageResource(R.drawable.bg_return_user_title_channel);
        this.d.setVisibility(0);
        if (r.e(r3.room_id) == false) goto L5;
        this.f.setImageResource(R.drawable.ic_return_user_channel_list);
        this.i.setVisibility(4);
    L6:
        this.j.setText(x0.k(R.string.tips_return_user_welcome_back));
        this.k.setText(x0.k(R.string.tips_return_user_normal_channel));
        this.l.setVisibility(8);
        this.r.setText(x0.k(R.string.btn_return_user_to_channel));
        return;
    L5:
        com.yy.base.imageloader.g.Q(this.f, r3.avatar);
        this.i.setText(r3.room_invite_name);
        u.X(this.v, 2000);
        goto L6
    }

    private void c0(ActionInfo r5, GameInfo r6) {
        this.g.setVisibility(0);
        if (r.e(r6.getIconUrl()) == false) goto L5;
        String r0 = r6.getImIconUrl();
    L6:
        com.yy.base.imageloader.g.Q(this.h, r0);
        this.i.setText(r6.getGname());
        this.m.setVisibility(0);
        this.m.setImageResource(R.drawable.ico_gold_coins_s);
        this.n.setText("+" + r5.coins);
        this.a.setImageResource(R.drawable.bg_return_user_title_game);
        this.j.setText(x0.k(R.string.tips_return_user_welcome_back));
        this.k.setText(p1.p(x0.k(R.string.tips_return_user_coins_game), new Object[]{r6.getGname()}));
        this.r.setText(x0.k(R.string.btn_return_user_get_award_to_game));
        return;
    L5:
        r0 = r6.getIconUrl();
        goto L6
    }

    private void d0(ActionInfo r5, GameInfo r6) {
        this.a.setImageResource(R.drawable.bg_return_user_title_game);
        this.g.setVisibility(0);
        if (r6 != null) goto L7;
        setVisibility(8);
        return;
    L7:
        if (r.e(r6.getIconUrl()) == false) goto L9;
        String r1 = r6.getImIconUrl();
    L10:
        com.yy.base.imageloader.g.Q(this.h, r1);
        this.i.setText(r6.getGname());
        this.j.setText(x0.k(R.string.tips_return_user_welcome_back));
        this.k.setText(p1.p(x0.k(R.string.tips_return_user_normal_game), new Object[]{r6.getGname()}));
        this.l.setVisibility(8);
        this.r.setText(x0.k(R.string.btn_return_user_to_game));
        return;
    L9:
        r1 = r6.getIconUrl();
        goto L10
    }

    private void f0(ActionInfo r3) {
        this.a.setImageResource(R.drawable.bg_return_user_title_game);
        this.c.setImageResource(R.drawable.ic_return_user_coins);
        this.c.setVisibility(0);
        this.i.setText(x0.k(R.string.tips_return_user_coin) + " +" + r3.coins);
        this.l.setVisibility(8);
        this.j.setText(x0.k(R.string.tips_return_user_welcome_back));
        this.k.setText(x0.k(R.string.tips_return_user_go_to_mall));
        if (r3.coins.intValue() <= 0) goto L5;
        YYTextView r4 = this.r;
        int r0 = R.string.btn_return_user_award_to_mall;
    L6:
        r4.setText(x0.k(r0));
        return;
    L5:
        r4 = this.r;
        r0 = R.string.btn_return_user_to_mall;
        goto L6
    }

    private void initView() {
        this.a = (RoundImageView) findViewById(R.id.iv_title_bg);
        this.b = (YYImageView) findViewById(R.id.iv_close);
        this.i = (YYTextView) findViewById(R.id.tv_tip);
        this.j = (YYTextView) findViewById(R.id.tv_title);
        this.k = (YYTextView) findViewById(R.id.tv_desc);
        this.l = findViewById(R.id.ll_coins);
        this.m = (YYImageView) findViewById(R.id.iv_coins);
        this.n = (YYTextView) findViewById(R.id.tv_coins);
        this.k = (YYTextView) findViewById(R.id.tv_desc);
        this.o = findViewById(R.id.ll_btn);
        this.p = (RoundImageView) findViewById(R.id.iv_round_btn);
        this.q = (CircleImageView) findViewById(R.id.iv_circle_btn);
        this.r = (YYTextView) findViewById(R.id.tv_btn);
        this.c = (YYImageView) findViewById(R.id.iv_head_pic);
        this.d = findViewById(R.id.fl_head_circle);
        this.f = (CircleImageView) findViewById(R.id.iv_user_head_circle);
        this.g = findViewById(R.id.fl_head_rectangle);
        this.h = (RoundImageView) findViewById(R.id.iv_user_head_rectangle);
        this.s = (YYTextView) findViewById(R.id.tv_bubble);
        this.t = findViewById(R.id.fl_close);
        this.b.setOnClickListener(this);
        this.t.setOnClickListener(this);
        this.o.setOnClickListener(this);
    }

    public void g0(int r3, ActionInfo r4, GameInfo r5) {
        if (r4 != null) goto L5;
    L30:
        setVisibility(8);
        return;
    L5:
        if (r3 == ActionType.kActionTypeNone.getValue()) goto L30;
        if (r3 != ActionType.kActionTypeMall.getValue()) goto L11;
        f0(r4);
        return;
    L11:
        if (r3 != ActionType.kActionTypeGame.getValue()) goto L13;
    L14:
        if (r5 != null) goto L16;
    L20:
        if (r3 == ActionType.kActionTypeChannel.getValue()) goto L26;
        if (r3 == ActionType.kActionTypeChannelDiamond.getValue()) goto L26;
        setVisibility(8);
        return;
    L26:
        if (r4.diamonds.intValue() <= 0) goto L28;
        Z(r4);
        return;
    L28:
        b0(r4);
        return;
    L16:
        if (r4.coins.intValue() <= 0) goto L18;
        c0(r4, r5);
        return;
    L18:
        d0(r4, r5);
        return;
    L13:
        if (r3 != ActionType.kActionTypeGameCoin.getValue()) goto L20;
        goto L14
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View r3) {
        com.yy.hiyo.module.homepage.returnuser.a r0 = this.u;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r3 != this.b) goto L8;
    L13:
        r0.onClose();
        return;
    L8:
        if (r3 == this.t) goto L13;
        if (r3 != this.o) goto L15;
        r0.d();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        u.Y(this.v);
        ValueAnimator r0 = this.x;
        if (r0 == null) goto L5;
        r0.cancel();
        this.x = null;
    L5:
        u.Y(this.w);
    }

    public void setIReturnViewCallback(com.yy.hiyo.module.homepage.returnuser.a r1) {
        this.u = r1;
    }
}
