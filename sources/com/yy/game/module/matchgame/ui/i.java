package com.yy.game.module.matchgame.ui;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.game.module.gameroom.ui.BallTwinkleProgressBar;
import com.yy.hiyo.game.base.bean.GameDef;
import com.yy.weight.bubble.BubbleTextView;
import com.yy.weight.bubble.RelativePos;
import com.yy.weight.image.RoundImageView;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class i extends com.yy.game.module.matchgame.ui.a implements com.yy.game.module.matchgame.a {
    private HeadFrameImageView O;
    private HeadFrameImageView P;
    private HeadFrameImageView Q;
    private HeadFrameImageView R;
    private RecycleImageView S;
    private RecycleImageView T;
    private RecycleImageView U;
    private RecycleImageView V;
    private BallTwinkleProgressBar W;
    private BallTwinkleProgressBar a0;
    private BallTwinkleProgressBar b0;
    private YYRelativeLayout c0;
    private YYRelativeLayout d0;
    private YYRelativeLayout e0;
    public YYRelativeLayout f0;
    Runnable g0;
    private View h0;
    Runnable i0;

    class a implements Runnable {
        final /* synthetic */ i a;

        a(i r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.Vc();
        }
    }

    class b implements View.OnClickListener {
        final /* synthetic */ i a;

        b(i r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r3) {
            m.l("AllGameMatchPager", "mBtnCancel cancel", new Object[0]);
            this.a.a.q7(3);
        }
    }

    class c implements Runnable {
        final /* synthetic */ i a;

        c(i r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            RelativePos r0 = new RelativePos(0, 0);
            r0.i(2);
            i r1 = this.a;
            com.yy.weight.bubble.g r2 = r1.B;
            if (r2 == null) goto L6;
            r2.s(i.Sc(r1), r0, w0.d(20.0f), -10);
            return;
        }
    }

    public i(Context r1, com.yy.hiyo.game.framework.match.d r2, boolean r3) {
        super(r1, r2, r3);
        this.i0 = new c(this);
    }

    private void Cc() {
        a r0 = new a(this);
        this.g0 = r0;
        u.X(r0, 2000);
    }

    static /* synthetic */ HeadFrameImageView Sc(i r0) {
        return r0.P;
    }

    private void Tc() {
        ViewGroup r0 = (ViewGroup) this.b.findViewById(R.id.mylayout);
        this.c = r0;
        this.O = (HeadFrameImageView) r0.findViewById(R.id.img_left_head);
        this.P = (HeadFrameImageView) this.c.findViewById(R.id.img_right_head);
        this.S = (RecycleImageView) this.c.findViewById(R.id.img_left_sex);
        this.T = (RecycleImageView) this.c.findViewById(R.id.img_right_sex);
        this.c0 = (YYRelativeLayout) this.c.findViewById(R.id.layout_match_bar);
        this.W = (BallTwinkleProgressBar) this.c.findViewById(R.id.prossgress_match);
    }

    private void Uc() {
        ViewGroup r0 = (ViewGroup) this.b.findViewById(R.id.otherlayout);
        this.d = r0;
        this.Q = (HeadFrameImageView) r0.findViewById(R.id.img_left_head);
        this.R = (HeadFrameImageView) this.d.findViewById(R.id.img_right_head);
        this.U = (RecycleImageView) this.d.findViewById(R.id.img_left_sex);
        this.V = (RecycleImageView) this.d.findViewById(R.id.img_right_sex);
        YYRelativeLayout r1 = (YYRelativeLayout) this.d.findViewById(R.id.layout_match_bar_left);
        this.d0 = r1;
        this.a0 = (BallTwinkleProgressBar) r1.findViewById(R.id.prossgress_match_left);
        YYRelativeLayout r2 = (YYRelativeLayout) this.d.findViewById(R.id.layout_match_bar_right);
        this.e0 = r2;
        this.b0 = (BallTwinkleProgressBar) r2.findViewById(R.id.prossgress_match_right);
    }

    @Override // com.yy.game.module.matchgame.ui.a
    public void Bc() {
        this.n.setOnClickListener(new b(this));
    }

    @Override // com.yy.game.module.matchgame.ui.a, com.yy.hiyo.game.framework.match.c
    public void C9(int r1) {
    }

    @Override // com.yy.game.module.matchgame.ui.a
    public void Ec(View r9) {
        ObjectAnimator r1 = com.yy.base.ani.g.b(r9, "translationX", new float[]{0.0f, w0.d(20.0f)});
        ObjectAnimator r10 = com.yy.base.ani.g.b(r9, "translationX", new float[]{w0.d(20.0f), -w0.d(0.0f)});
        AnimatorSet r3 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r3, this, "");
        r1.setDuration(80);
        r1.setInterpolator(new LinearInterpolator());
        r10.setDuration(280);
        r10.setInterpolator(new LinearInterpolator());
        r3.playSequentially(new Animator[]{r1, r10});
        r3.start();
    }

    @Override // com.yy.game.module.matchgame.ui.a
    public void Ic() {
        u.Y(this.i0);
    }

    @Override // com.yy.game.module.matchgame.ui.a
    public void Jc(View r9) {
        ObjectAnimator r1 = com.yy.base.ani.g.b(r9, "translationX", new float[]{0.0f, -w0.d(20.0f)});
        ObjectAnimator r10 = com.yy.base.ani.g.b(r9, "translationX", new float[]{-w0.d(20.0f), w0.d(0.0f)});
        AnimatorSet r3 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r3, this, "");
        r1.setDuration(80);
        r1.setInterpolator(new LinearInterpolator());
        r10.setDuration(280);
        r10.setInterpolator(new LinearInterpolator());
        r3.playSequentially(new Animator[]{r1, r10});
        r3.start();
    }

    @Override // com.yy.game.module.matchgame.ui.a, com.yy.hiyo.game.framework.match.c
    public void T3() {
        mb();
        ad(true);
        Yc(true);
        YYImageView r0 = this.n;
        if (r0 == null) goto L5;
        r0.setVisibility(8);
    L5:
        Ec(this.c);
        Jc(this.d);
        Fc(this.x);
    }

    @Override // com.yy.game.module.matchgame.ui.a, com.yy.hiyo.game.framework.match.c
    public void Ta(UserInfoKS r4) {
        HeadFrameImageView r0 = this.O;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.S == null) goto L14;
        com.yy.base.imageloader.g.R(r0.getCircleImageView(), r4.avatar + x1.s(75), com.yy.appbase.ui.utils.b.a(r4.sex));
        RecycleImageView r1 = this.S;
        if (r4.sex != 0) goto L10;
        int r5 = R.drawable.badge_female;
    L11:
        com.yy.base.imageloader.g.P(r1, r5);
        return;
    L10:
        r5 = R.drawable.badge_male;
        goto L11
    }

    public synchronized void Vc() {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.z == true) goto L11;
        this.z = true;     // Catch: Throwable -> L13
        YYRelativeLayout r0 = this.f0;     // Catch: Throwable -> L13
        if (r0 == null) goto L8;
        r0.setVisibility(8);     // Catch: Throwable -> L13
    L8:
        com.yy.hiyo.game.framework.match.d r1 = this.a;     // Catch: Throwable -> L13
        if (r1 == null) goto L11;
        r1.Xl();     // Catch: Throwable -> L13
    L11:
        monitor-exit(this);
    }

    @Override // com.yy.game.module.matchgame.a
    public void W8(UserInfoKS r4) {
        BallTwinkleProgressBar r0 = this.W;
        if (r0 == null) goto L8;
        if (this.c0 == null) goto L8;
        r0.i();
        this.c0.setVisibility(8);
    L8:
        if (this.P != null) goto L10;
        return;
    L10:
        if (this.T == null) goto L19;
        Yc(true);
        com.yy.base.imageloader.g.R(this.P.getCircleImageView(), r4.avatar + x1.s(75), com.yy.appbase.ui.utils.b.a(r4.sex));
        RecycleImageView r1 = this.T;
        if (r4.sex != 0) goto L15;
        int r5 = R.drawable.badge_female;
    L16:
        com.yy.base.imageloader.g.P(r1, r5);
        return;
    L15:
        r5 = R.drawable.badge_male;
        goto L16
    }

    public void Yc(boolean r3) {
        HeadFrameImageView r0 = this.P;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.T == null) goto L12;
        if (r3 == false) goto L8;
        int r4 = 0;
    L9:
        r0.setVisibility(r4);
        this.T.setVisibility(r4);
        return;
    L8:
        r4 = 8;
        goto L9
    }

    @Override // com.yy.game.module.matchgame.a
    public void Z0(boolean r3) {
        if (r3 == false) goto L9;
        BallTwinkleProgressBar r4 = this.W;
        if (r4 == null) goto L15;
        if (this.c0 == null) goto L15;
        r4.i();
        this.c0.setVisibility(8);
    L15:
        if (this.a0 == null) goto L20;
        YYRelativeLayout r5 = this.d0;
        if (r5 == null) goto L20;
        r5.setVisibility(0);
        this.a0.h();
    L20:
        if (this.b0 == null) goto L25;
        YYRelativeLayout r6 = this.e0;
        if (r6 == null) goto L26;
        r6.setVisibility(0);
        this.b0.h();
        return;
    L26:
        return;
    L25:
        return;
    L9:
        BallTwinkleProgressBar r7 = this.W;
        if (r7 == null) goto L15;
        if (this.c0 == null) goto L15;
        r7.h();
        this.c0.setVisibility(0);
        goto L15
    }

    public boolean ad(boolean r4) {
        HeadFrameImageView r0 = this.Q;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (this.U != null) goto L7;
        return false;
    L7:
        if (this.R != null) goto L9;
        return false;
    L9:
        if (this.V == null) goto L18;
        if (r4 == false) goto L12;
        r0.setVisibility(0);
        this.U.setVisibility(0);
        this.R.setVisibility(0);
        this.V.setVisibility(0);
    L13:
        return true;
    L12:
        r0.setVisibility(8);
        this.U.setVisibility(8);
        this.R.setVisibility(8);
        this.V.setVisibility(8);
        goto L13
    L18:
        return false;
    }

    @Override // com.yy.game.module.matchgame.ui.a
    public void createView(Context r3) {
        this.b = View.inflate(r3, R.layout.match_game_2v2_layout, this);
        Tc();
        Uc();
        this.h0 = this.b.findViewById(R.id.bg_view);
        this.n = (YYImageView) this.b.findViewById(R.id.btn_cancel);
        this.p = (TextView) this.b.findViewById(R.id.tv_title);
        TextView r0 = (TextView) this.b.findViewById(R.id.tv_game_players);
        this.t = r0;
        r0.setTypeface(FontUtils.b(FontUtils.FontType.WenYueXinQingNianTi));
        this.p.setTypeface(FontUtils.b(FontUtils.FontType.HagoTitle));
        this.o = (TextView) this.b.findViewById(R.id.tv_match_status);
        View r4 = LayoutInflater.from(r3).inflate(R.layout.game_match_tips, null);
        BubbleTextView r1 = (BubbleTextView) r4.findViewById(R.id.tv_game_match_tips);
        this.s = r1;
        r1.setFillColor(x0.b(R.color.game_im_pop_color));
        this.s.setCornerRadius(w0.d(3.0f));
        com.yy.weight.bubble.g r2 = new com.yy.weight.bubble.g(r4, this.s);
        this.B = r2;
        r2.m(false);
        this.B.l(false);
        this.x = (RoundImageView) this.b.findViewById(R.id.img_pk_icon);
        this.u = (SVGAImageView) this.b.findViewById(R.id.svg_match_tips);
        this.f0 = (YYRelativeLayout) this.b.findViewById(R.id.fl_match_tips);
        this.u.setFillMode(SVGAImageView.FillMode.Forward);
        this.u.setClearsAfterStop(false);
        Bc();
        com.yy.hiyo.game.framework.match.d r5 = this.a;
        if (r5 != null) goto L5;
        this.f0.setVisibility(8);
        return;
    L5:
        if (r5.Bq() == false) goto L9;
        this.f0.setVisibility(0);
        Cc();
        return;
    }

    @Override // com.yy.game.module.matchgame.ui.a, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.game.module.matchgame.a
    public void l3(List<UserInfoKS> r10) {
        if (ad(true) == true) goto L5;
        return;
    L5:
        if (r10 != null) goto L7;
        return;
    L7:
        if (r10.size() <= 0) goto L27;
        int r1 = 0;
        Iterator<UserInfoKS> r11 = r10.iterator();
    L10:
        if (r11.hasNext() == false) goto L28;
        UserInfoKS r2 = r11.next();
        int r3 = R.drawable.badge_female;
        if (r1 != 0) goto L18;
        com.yy.base.imageloader.g.R(this.Q.getCircleImageView(), r2.avatar + x1.s(75), com.yy.appbase.ui.utils.b.a(r2.sex));
        RecycleImageView r5 = this.U;
        if (r2.sex == 0) goto L17;
    L16:
        r3 = R.drawable.badge_male;
    L17:
        com.yy.base.imageloader.g.P(r5, r3);
    L22:
        r1 = r1 + 1;
        goto L10
    L18:
        if (r1 != 1) goto L22;
        com.yy.base.imageloader.g.R(this.R.getCircleImageView(), r2.avatar + x1.s(75), com.yy.appbase.ui.utils.b.a(r2.sex));
        r5 = this.V;
        if (r2.sex != 0) goto L16;
    L28:
        return;
    }

    @Override // com.yy.game.module.matchgame.ui.a, com.yy.hiyo.game.framework.match.c
    public void mb() {
        BallTwinkleProgressBar r0 = this.W;
        if (r0 != null) goto L5;
    L7:
        BallTwinkleProgressBar r1 = this.a0;
        if (r1 != null) goto L10;
    L12:
        BallTwinkleProgressBar r2 = this.b0;
        if (r2 != null) goto L15;
        return;
    L15:
        if (this.e0 == null) goto L19;
        r2.i();
        this.e0.setVisibility(8);
        return;
    L19:
        return;
    L10:
        if (this.d0 == null) goto L12;
        r1.i();
        this.d0.setVisibility(8);
        goto L12
    L5:
        if (this.c0 == null) goto L7;
        r0.i();
        this.c0.setVisibility(8);
        goto L7
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        u.Y(this.g0);
    }

    @Override // com.yy.game.module.matchgame.ui.a, com.yy.hiyo.game.framework.match.c
    public /* bridge */ /* synthetic */ void setMatchAnimEndListener(com.yy.base.callback.a r1) {
        com.yy.hiyo.game.framework.match.b.a(this, r1);
    }

    @Override // com.yy.game.module.matchgame.ui.a, com.yy.hiyo.game.framework.match.c
    public void t8(GameDef.MatchStatus r3, String r4) {
        if (r3.equals(GameDef.MatchStatus.MATCHING) == false) goto L6;
        this.o.setText(r4);
        return;
    L6:
        if (r3.equals(GameDef.MatchStatus.MATCHING_SUCCESS) == false) goto L10;
        this.o.setText(x0.k(R.string.team_match_success));
        String r5 = r4.replace("#999999", "#ffffff").replace("#ff4a6d", "#fff45c");
        this.s.setText(Html.fromHtml(r5));
        u.X(this.i0, 360);
        return;
    }
}
