package com.yy.game.gamemodule.teamgame.teammatch.ui;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.widget.barrage.BarrageShowView;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.a0;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.g0;
import com.yy.game.gamemodule.teamgame.teammatch.ui.widget.BarrageInputView;
import com.yy.game.gamemodule.teamgame.teammatch.ui.widget.BarragePanelView;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.game.base.teamgame.IInviteCallback;
import com.yy.hiyo.game.base.teamgame.InviteItem;
import com.yy.hiyo.game.base.widget.IMatchSuccessView;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class TeamMatchWindow extends AbsTeamMatchWindow implements com.yy.appbase.room.b {
    private Runnable A;
    private com.yy.game.gamemodule.teamgame.teammatch.ui.popview.a B;
    private SVGAImageView C;
    private View D;
    private YYRelativeLayout E;
    private SVGAImageView F;
    private boolean G;
    private View H;
    private View I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f904J;
    private boolean K;
    private Dialog L;
    private View c;
    private RecycleImageView d;
    private SVGAImageView f;
    private RecycleImageView g;
    private com.yy.game.gamemodule.teamgame.teammatch.ui.base.b h;
    private com.yy.game.gamemodule.teamgame.teammatch.ui.base.d i;
    private com.yy.game.gamemodule.teamgame.teammatch.ui.base.a j;
    private com.yy.game.gamemodule.teamgame.teammatch.ui.base.c k;
    private IMatchSuccessView l;
    private com.yy.game.gamemodule.teamgame.teammatch.ui.widget.a m;
    private BarrageShowView n;
    private BarrageInputView o;
    private TextView p;
    private TextView q;
    private TextView r;
    private com.yy.appbase.util.n.a s;
    private o t;
    private int u;
    private boolean v;
    private boolean w;
    private long x;
    private n y;
    private Animation z;

    class a implements com.yy.base.imageloader.g.f {
        final /* synthetic */ TeamMatchWindow a;

        a(TeamMatchWindow r1) {
            this.a = r1;
        }

        public void a(Drawable r1, boolean r2, DataSource r3) {
            if (TeamMatchWindow.rd(this.a) == 0) goto L6;
            TeamMatchWindow.vd(this.a).setVisibility(8);
            return;
        L6:
            TeamMatchWindow.sd(this.a, true);
            if (TeamMatchWindow.pd(this.a) != null) goto L9;
            return;
        L9:
            if (TeamMatchWindow.pd(this.a).getVisibility() != 0) goto L13;
            TeamMatchWindow.pd(this.a).setVisibility(8);
            return;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r4) {
            com.yy.base.logger.m.d("WereWolfWindow", "load gif failed: %s", new Object[]{r4.getMessage()});
            TeamMatchWindow.sd(this.a, false);
            TeamMatchWindow.vd(this.a).setVisibility(8);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Drawable r1, boolean r2, DataSource r3) {
            a(r1, r2, r3);
        }
    }

    class b implements Runnable {
        final /* synthetic */ TeamMatchWindow a;

        b(TeamMatchWindow r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.Cc();
            TeamMatchWindow.wd(this.a, null);
        }
    }

    class c implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ TeamMatchWindow a;

        c(TeamMatchWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r1) {
            if (TeamMatchWindow.xd(this.a) == null) goto L6;
            TeamMatchWindow.xd(this.a).A();
            return;
        }
    }

    class d implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ TeamMatchWindow a;

        d(TeamMatchWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r1) {
            if (TeamMatchWindow.zd(this.a) == null) goto L6;
            TeamMatchWindow.zd(this.a).A();
            return;
        }
    }

    class e implements com.yy.base.imageloader.g.f {
        final /* synthetic */ TeamMatchWindow a;

        e(TeamMatchWindow r1) {
            this.a = r1;
        }

        public void a(Drawable r1, boolean r2, DataSource r3) {
            TeamMatchWindow.pd(this.a).setBackgroundDrawable(null);
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r1) {
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Drawable r1, boolean r2, DataSource r3) {
            a(r1, r2, r3);
        }
    }

    class f implements com.yy.game.gamemodule.teamgame.teammatch.ui.base.c.a {
        final /* synthetic */ TeamMatchWindow a;

        f(TeamMatchWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.c.a
        public void a() {
            com.yy.game.gamemodule.teamgame.teammatch.module.b r0 = this.a.a;
            if (r0 == null) goto L6;
            r0.A0();
            this.a.Ec();
            return;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.c.a
        public void b() {
            this.a.Ec();
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.c.a
        public void c() {
            com.yy.game.gamemodule.teamgame.teammatch.module.b r0 = this.a.a;
            if (r0 == null) goto L6;
            r0.TD();
            return;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.c.a
        public void d() {
            com.yy.game.gamemodule.teamgame.teammatch.module.b r0 = this.a.a;
            if (r0 == null) goto L6;
            r0.v();
            return;
        }
    }

    class g implements com.yy.game.gamemodule.teamgame.teammatch.ui.base.b.a {
        final /* synthetic */ TeamMatchWindow a;

        g(TeamMatchWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.b.a
        public void U1(int r2) {
            com.yy.game.gamemodule.teamgame.teammatch.module.b r0 = this.a.a;
            if (r0 == null) goto L6;
            r0.U1(r2);
            return;
        }
    }

    class h implements com.yy.game.gamemodule.teamgame.teammatch.ui.base.a.InterfaceC0956a {
        final /* synthetic */ TeamMatchWindow a;

        h(TeamMatchWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.a.InterfaceC0956a
        public void a() {
            com.yy.game.gamemodule.teamgame.teammatch.module.b r0 = this.a.a;
            if (r0 == null) goto L6;
            r0.tc();
            return;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.a.InterfaceC0956a
        public void a3() {
            com.yy.game.gamemodule.teamgame.teammatch.module.b r0 = this.a.a;
            if (r0 == null) goto L6;
            r0.a3();
            return;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.a.InterfaceC0956a
        public void b() {
            if (TeamMatchWindow.qd(this.a).f().getParent() != null) goto L6;
            this.a.getExtLayer().addView(TeamMatchWindow.qd(this.a).f(), -1, -1);
        L6:
            if (TeamMatchWindow.qd(this.a).i() == true) goto L8;
            TeamMatchWindow.qd(this.a).m(TeamMatchWindow.Bd(this.a).getChatBtn());
        L8:
            com.yy.game.gamemodule.teamgame.teammatch.module.b r0 = this.a.a;
            if (r0 == null) goto L12;
            r0.il();
            return;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.a.InterfaceC0956a
        public void d() {
            com.yy.game.gamemodule.teamgame.teammatch.module.b r0 = this.a.a;
            if (r0 == null) goto L5;
            r0.aN();
        L5:
            TeamMatchWindow.Cd(this.a);
            TeamMatchWindow.Dd(this.a);
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.a.InterfaceC0956a
        public void u2() {
            com.yy.game.gamemodule.teamgame.teammatch.module.b r0 = this.a.a;
            if (r0 == null) goto L6;
            r0.u2();
            return;
        }
    }

    class i implements BarrageInputView.b {
        final /* synthetic */ TeamMatchWindow a;

        i(TeamMatchWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.widget.BarrageInputView.b
        public void a(String r2, int r3) {
            com.yy.game.gamemodule.teamgame.teammatch.module.b r0 = this.a.a;
            if (r0 == null) goto L5;
            r0.ZA(r2, r3);
        L5:
            a0.a((Activity) this.a.getContext());
        }
    }

    class j implements BarragePanelView.b {
        final /* synthetic */ TeamMatchWindow a;

        j(TeamMatchWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.widget.BarragePanelView.b
        public void a() {
            TeamMatchWindow.Fd(this.a);
            com.yy.game.gamemodule.teamgame.teammatch.module.b r0 = this.a.a;
            if (r0 == null) goto L6;
            r0.I8();
            return;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.widget.BarragePanelView.b
        public void b(String r2, int r3) {
            com.yy.game.gamemodule.teamgame.teammatch.module.b r0 = this.a.a;
            if (r0 == null) goto L6;
            r0.Z4(r2, r3);
            return;
        }
    }

    class k extends com.yy.appbase.util.n.a {
        final /* synthetic */ TeamMatchWindow k;

        k(TeamMatchWindow r1, View r2) {
            this.k = r1;
            super(r2);
        }

        @Override // com.yy.appbase.util.n.a
        public void d(boolean r4, int r5) {
            com.yy.base.logger.m.l("WereWolfWindow", "keyboard: isShowing = %b, height = %d", new Object[]{Boolean.valueOf(r4), Integer.valueOf(r5)});
            if (r4 == false) goto L6;
            return;
        L6:
            if (TeamMatchWindow.Gd(this.k) != null) goto L8;
        L10:
            TeamMatchWindow.Kd(this.k, false);
            TeamMatchWindow r6 = this.k;
            com.yy.appbase.util.n.c(r6, TeamMatchWindow.Ld(r6));
            return;
        L8:
            if (TeamMatchWindow.Gd(this.k).isShowing() == false) goto L10;
            TeamMatchWindow.Gd(this.k).dismiss();
            goto L10
        }
    }

    class l implements BarrageInputView.b {
        final /* synthetic */ BarrageInputView a;
        final /* synthetic */ TeamMatchWindow b;

        l(TeamMatchWindow r1, BarrageInputView r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.widget.BarrageInputView.b
        public void a(String r2, int r3) {
            com.yy.game.gamemodule.teamgame.teammatch.module.b r0 = this.b.a;
            if (r0 == null) goto L5;
            r0.ZA(r2, r3);
        L5:
            a0.b(TeamMatchWindow.Gd(this.b).getContext(), this.a.getEditText());
        }
    }

    class m implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ TeamMatchWindow a;

        m(TeamMatchWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r4) {
            com.yy.base.logger.m.d("WereWolfWindow", "load svga failed: %s", new Object[]{r4.getMessage()});
            TeamMatchWindow.sd(this.a, false);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r2) {
            if (r2 != null) goto L4;
            return;
        L4:
            if (TeamMatchWindow.Md(this.a) != null) goto L7;
            return;
        L7:
            if (TeamMatchWindow.rd(this.a) == 0) goto L9;
            return;
        L9:
            TeamMatchWindow.Md(this.a).setVisibility(0);
            TeamMatchWindow.Md(this.a).A();
            TeamMatchWindow.sd(this.a, true);
            if (TeamMatchWindow.pd(this.a) != null) goto L12;
            return;
        L12:
            if (TeamMatchWindow.pd(this.a).getVisibility() != 0) goto L17;
            TeamMatchWindow.pd(this.a).setVisibility(8);
            return;
        }
    }

    class n implements Runnable {
        final /* synthetic */ TeamMatchWindow a;

        class a implements Runnable {
            final /* synthetic */ n a;

            a(n r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                TeamMatchWindow.Dd(this.a.a);
            }
        }

        n(TeamMatchWindow r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TeamMatchWindow.Bd(this.a) != null) goto L5;
            return;
        L5:
            if (TeamMatchWindow.Bd(this.a).P() == false) goto L10;
            TeamMatchWindow.Bd(this.a).setMatchGuideVisible(true);
            d1.u("team_game_match_guide_shown", false);
            this.a.postDelayed(new a(this), 5000);
            return;
        }
    }

    class o implements Runnable {
        private int a;
        final /* synthetic */ TeamMatchWindow b;

        o(TeamMatchWindow r1) {
            this.b = r1;
        }

        public void a(int r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            TeamMatchWindow.yd(this.b, this.a);
        }
    }

    public TeamMatchWindow(Context r1, g0 r2, AbstractWindow.WindowLayerType r3, String r4) {
        super(r1, r2, r3, r4);
        this.x = 300;
        createView(r1);
        he();
        setWindowType(106);
    }

    private void Ae(boolean r2) {
        RelativeLayout.LayoutParams r0 = (RelativeLayout.LayoutParams) this.H.getLayoutParams();
        if (r2 == false) goto L5;
        float r3 = 35.0f;
    L6:
        r0.bottomMargin = w0.d(r3);
        this.H.setLayoutParams(r0);
        return;
    L5:
        r3 = 70.0f;
        goto L6
    }

    static /* synthetic */ com.yy.game.gamemodule.teamgame.teammatch.ui.base.a Bd(TeamMatchWindow r0) {
        return r0.j;
    }

    private void Be(int r6) {
        if (this.j != null) goto L5;
        return;
    L5:
        oe(String.format(x0.k(R.string.team_game_room_match_timer_tips), new Object[]{Integer.valueOf(r6)}), -1);
        if (r6 != 5) goto L8;
        this.j.E();
        this.j.I();
    L8:
        this.t.a(r6 + 1);
        postDelayed(this.t, 1000);
    }

    static /* synthetic */ void Cd(TeamMatchWindow r0) {
        r0.fe();
    }

    static /* synthetic */ void Dd(TeamMatchWindow r0) {
        r0.Wd();
    }

    private void De(boolean r2) {
        if (r2 == false) goto L4;
        TextView r3 = this.q;
        int r0 = 0;
    L5:
        r3.setVisibility(r0);
        return;
    L4:
        r3 = this.q;
        r0 = 8;
        goto L5
    }

    static /* synthetic */ void Fd(TeamMatchWindow r0) {
        r0.ie();
    }

    static /* synthetic */ Dialog Gd(TeamMatchWindow r0) {
        return r0.L;
    }

    static /* synthetic */ void Kd(TeamMatchWindow r0, boolean r1) {
        r0.Vd(r1);
    }

    static /* synthetic */ com.yy.appbase.util.n.a Ld(TeamMatchWindow r0) {
        return r0.s;
    }

    static /* synthetic */ SVGAImageView Md(TeamMatchWindow r0) {
        return r0.f;
    }

    private void Od(int r6) {
        com.yy.base.logger.m.l("WereWolfWindow", "changePage %d", new Object[]{Integer.valueOf(r6)});
        if (r6 != 0) goto L5;
        Qd();
    L14:
        if (this.v == true) goto L17;
        if (r6 != 2) goto L17;
        De(true);
    L18:
        this.u = r6;
        if (r6 == 0) goto L21;
        se();
    L24:
        View r1 = this.D;
        if (r1 == null) goto L30;
        if (r6 != 1) goto L28;
        r1.setVisibility(0);
        return;
    L28:
        r1.setVisibility(8);
        return;
    L30:
        return;
    L21:
        if (this.G == true) goto L24;
        ge();
    L17:
        De(false);
        goto L18
    L5:
        if (r6 != 1) goto L7;
        Pd();
        goto L14
    L7:
        if (r6 != 2) goto L14;
        int r2 = this.u;
        if (r2 != 1) goto L11;
        Sd();
        goto L14
    L11:
        if (r2 != 0) goto L14;
        Ud();
        goto L14
    }

    private void Pd() {
        if (this.u != 1) goto L5;
        return;
    L5:
        this.k.setRulesIconShow(false);
        this.k.setBackIconShow(false);
        Xd();
        xc();
        this.j.q();
        pe();
        this.i.setVisibility(8);
        this.h.setVisibility(0);
        Ae(true);
        this.h.setNameShow(false);
        ee(1, true);
        xe(1);
        ze(1);
        re();
    }

    private void Qd() {
        if (this.u != 1) goto L5;
        Xd();
        this.j.q();
    L5:
        this.k.setRulesIconShow(this.w);
        this.k.setBackIconShow(true);
        this.h.setVisibility(4);
        Ae(false);
        this.i.setVisibility(0);
        ue();
        xe(0);
        ze(0);
    }

    private void Sd() {
        this.k.setRulesIconShow(this.w);
        this.k.setBackIconShow(true);
        Xd();
        this.j.q();
        this.i.setVisibility(8);
        this.h.setVisibility(0);
        Ae(true);
        this.h.setNameShow(true);
        ue();
        ee(2, true);
        xe(2);
        ze(2);
    }

    private void Ud() {
        this.k.setRulesIconShow(this.w);
        this.k.setBackIconShow(true);
        this.i.setVisibility(8);
        this.h.setVisibility(0);
        Ae(true);
        this.h.setNameShow(true);
        ue();
        xe(2);
        ze(2);
        ee(2, false);
    }

    private void Vd(boolean r2) {
        FrameLayout.LayoutParams r0 = (FrameLayout.LayoutParams) this.c.getLayoutParams();
        if (r2 == false) goto L5;
        int r3 = getHeight();
    L6:
        r0.height = r3;
        this.c.setLayoutParams(r0);
        return;
    L5:
        r3 = -1;
        goto L6
    }

    private void Wd() {
        com.yy.game.gamemodule.teamgame.teammatch.ui.base.a r0 = this.j;
        if (r0 == null) goto L6;
        r0.setMatchGuideVisible(false);
        return;
    }

    private void Xd() {
        if (this.p != null) goto L5;
        return;
    L5:
        we();
        this.p.setVisibility(8);
    }

    private /* synthetic */ void Zd(View r2) {
        com.yy.game.gamemodule.teamgame.teammatch.module.b r3 = this.a;
        if (r3 == null) goto L6;
        r3.jH();
        this.a.ye();
        this.I.setVisibility(8);
        this.f904J = false;
        return;
    }

    private /* synthetic */ void be(View r2) {
        com.yy.game.gamemodule.teamgame.teammatch.module.b r3 = this.a;
        if (r3 == null) goto L8;
        r3.jH();
        if (this.I.getVisibility() != 0) goto L9;
        this.a.ye();
        this.I.setVisibility(8);
        this.f904J = false;
        return;
    L9:
        return;
    }

    private void ce(String r4) {
        RecycleImageView r0 = this.g;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setVisibility(0);
        com.yy.base.imageloader.g.V(this.g, r4, null, null, new a(this));
    }

    private void createView(Context r4) {
        View r5 = LayoutInflater.from(r4).inflate(R.layout.layout_werewolf_room, getBaseLayer(), true);
        this.c = r5;
        this.E = (YYRelativeLayout) r5.findViewById(R.id.rl_container);
        this.d = (RecycleImageView) findViewById(R.id.iv_bg);
        this.f = (SVGAImageView) findViewById(R.id.svga_bg);
        this.g = (RecycleImageView) findViewById(R.id.gif_bg);
        this.k = (com.yy.game.gamemodule.teamgame.teammatch.ui.base.c) findViewById(R.id.view_top);
        this.h = (com.yy.game.gamemodule.teamgame.teammatch.ui.base.b) findViewById(R.id.view_seats);
        this.i = (com.yy.game.gamemodule.teamgame.teammatch.ui.base.d) findViewById(R.id.view_record);
        this.j = (com.yy.game.gamemodule.teamgame.teammatch.ui.base.a) findViewById(R.id.view_bottom);
        this.n = (BarrageShowView) findViewById(R.id.view_barrage_show);
        this.o = (BarrageInputView) findViewById(R.id.view_barrage_input);
        this.p = (TextView) findViewById(R.id.tv_status_tips);
        this.q = (TextView) findViewById(R.id.tv_waiting_host_tips);
        this.C = (SVGAImageView) findViewById(R.id.svga_matching);
        this.r = (TextView) findViewById(R.id.tv_mode_select_guide_tips);
        this.m = new com.yy.game.gamemodule.teamgame.teammatch.ui.widget.a(getContext());
        SVGAImageView r6 = (SVGAImageView) findViewById(R.id.svg_coin_success);
        this.F = r6;
        r6.setFillMode(SVGAImageView.FillMode.Forward);
        this.F.setClearsAfterStop(false);
        this.l = (IMatchSuccessView) findViewById(R.id.view_match_success);
        View r7 = findViewById(R.id.entrance_guide);
        this.I = r7;
        r7.setOnClickListener(new com.yy.game.gamemodule.teamgame.teammatch.ui.d(this));
        View r8 = findViewById(R.id.game_group_entrance_layout);
        this.H = r8;
        r8.setOnClickListener(new com.yy.game.gamemodule.teamgame.teammatch.ui.e(this));
    }

    private void de(String r3) {
        SVGAImageView r0 = this.f;
        if (r0 != null) goto L5;
        return;
    L5:
        com.yy.framework.core.ui.svga.i.l(r0, r3, new m(this));
    }

    private void ee(int r9, boolean r10) {
        View r0 = this.h.getView();
        int r1 = (int) r0.getTranslationY();
        if (r9 != 1) goto L10;
        int r11 = ((getMeasuredHeight() - r0.getMeasuredHeight()) / 2) - r0.getTop();
        if (r1 != r11) goto L7;
        return;
    L7:
        if (r10 == false) goto L9;
        ObjectAnimator r12 = com.yy.base.ani.g.b(r0, "translationY", new float[]{r11});
    L15:
        r12.setDuration(this.x).start();
        return;
    L9:
        float r13 = r11;
    L17:
        r0.setTranslationY(r13);
        return;
    L10:
        if (r9 != 2) goto L19;
        if (r1 != 0) goto L13;
        return;
    L13:
        if (r10 == false) goto L16;
        r12 = com.yy.base.ani.g.b(r0, "translationY", new float[]{0});
        goto L15
    L16:
        r13 = 0;
        goto L17
    }

    private void fe() {
        n r0 = this.y;
        if (r0 != null) goto L5;
        return;
    L5:
        removeCallbacks(r0);
    }

    private void ge() {
        com.yy.game.gamemodule.teamgame.teammatch.module.b r0 = this.a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (p1.E(r0.Yq()) == true) goto L23;
        String r1 = this.a.Yq();
        com.yy.base.logger.m.l("WereWolfWindow", "setGameMiddlePageBackground svga url: %s", new Object[]{r1});
        if (p1.E(r1) == false) goto L10;
        return;
    L10:
        if (this.G == false) goto L13;
        return;
    L13:
        if (r1.endsWith(".svga") == false) goto L16;
        de(r1);
        return;
    L16:
        if (r1.endsWith(".gif") == false) goto L22;
        ce(r1);
        return;
    L22:
        return;
    }

    private void he() {
        this.k.setUiCallback(new f(this));
        this.h.setUiCallback(new g(this));
        this.j.setUiCallback(new h(this));
        this.o.setUiCallback(new i(this));
        this.m.l(new j(this));
    }

    private void ie() {
        if (this.s != null) goto L5;
        this.s = new k(this, this);
    L5:
        com.yy.appbase.util.n.d(this, this.s);
        if (this.L != null) goto L8;
        BarrageInputView r0 = new BarrageInputView(getContext());
        this.L = new com.yy.game.gamemodule.teamgame.teammatch.ui.dialog.a(getContext(), r0);
        r0.setUiCallback(new l(this, r0));
    L8:
        Vd(true);
        this.L.show();
    }

    public static /* synthetic */ void kd(TeamMatchWindow r0, View r1) {
        r0.be(r1);
    }

    public static /* synthetic */ void od(TeamMatchWindow r0, View r1) {
        r0.Zd(r1);
    }

    private void oe(String r3, int r4) {
        TextView r0 = this.p;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setVisibility(0);
        this.p.setTextColor(r4);
        this.p.setText(r3);
    }

    static /* synthetic */ RecycleImageView pd(TeamMatchWindow r0) {
        return r0.d;
    }

    static /* synthetic */ com.yy.game.gamemodule.teamgame.teammatch.ui.widget.a qd(TeamMatchWindow r0) {
        return r0.m;
    }

    static /* synthetic */ int rd(TeamMatchWindow r0) {
        return r0.u;
    }

    private void re() {
        if (this.t != null) goto L5;
        this.t = new o(this);
    L5:
        this.t.a(1);
        postDelayed(this.t, 1000);
    }

    static /* synthetic */ boolean sd(TeamMatchWindow r0, boolean r1) {
        r0.G = r1;
        return r1;
    }

    private void se() {
        SVGAImageView r0 = this.f;
        if (r0 != null) goto L5;
    L7:
        RecycleImageView r1 = this.g;
        if (r1 == null) goto L10;
        com.yy.base.imageloader.g.e(r1);
        this.g.setVisibility(8);
        this.G = false;
    L10:
        RecycleImageView r2 = this.d;
        if (r2 != null) goto L13;
        return;
    L13:
        if (r2.getVisibility() != 8) goto L17;
        this.d.setVisibility(0);
        return;
    L17:
        return;
    L5:
        if (r0.m() == false) goto L7;
        this.f.I();
        this.f.setVisibility(8);
        this.G = false;
        goto L7
    }

    static /* synthetic */ RecycleImageView vd(TeamMatchWindow r0) {
        return r0.g;
    }

    static /* synthetic */ Runnable wd(TeamMatchWindow r0, Runnable r1) {
        r0.A = r1;
        return r1;
    }

    private void we() {
        o r0 = this.t;
        if (r0 == null) goto L6;
        removeCallbacks(r0);
        return;
    }

    static /* synthetic */ SVGAImageView xd(TeamMatchWindow r0) {
        return r0.F;
    }

    private void xe(int r5) {
        if (r5 != 1) goto L8;
        this.j.setMatching(true);
        this.j.setCenterBtnShow(false);
        this.H.setVisibility(4);
        if (this.I.getVisibility() != 0) goto L7;
        this.I.setVisibility(8);
    L7:
        this.j.setInviteViewShow(false);
        return;
    L8:
        this.j.setMatching(false);
        this.j.setInviteViewShow(true);
        if (this.v == false) goto L16;
        this.j.setCenterBtnShow(true);
        if (this.K == false) goto L14;
        this.H.setVisibility(0);
    L14:
        if (this.f904J == false) goto L21;
        this.I.setVisibility(0);
        return;
    L21:
        return;
    L16:
        this.j.setCenterBtnShow(false);
        this.H.setVisibility(4);
        if (this.I.getVisibility() != 0) goto L23;
        this.I.setVisibility(8);
        return;
    }

    static /* synthetic */ void yd(TeamMatchWindow r0, int r1) {
        r0.Be(r1);
    }

    static /* synthetic */ SVGAImageView zd(TeamMatchWindow r0) {
        return r0.C;
    }

    private void ze(int r2) {
        if (r2 != 2) goto L5;
        com.yy.game.gamemodule.teamgame.teammatch.ui.base.a r3 = this.j;
        boolean r0 = true;
    L6:
        r3.setBarrageBtnShow(r0);
        return;
    L5:
        r3 = this.j;
        r0 = false;
        goto L6
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public boolean Ac() {
        com.yy.game.gamemodule.teamgame.teammatch.ui.popview.a r0 = this.B;
        if (r0 == null) goto L9;
        if (r0.e() == false) goto L9;
        this.B.d();
        return true;
    L9:
        if (this.m.i() == false) goto L12;
        this.m.g(true);
        return true;
    L12:
        return false;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void Bc() {
        com.yy.game.gamemodule.teamgame.teammatch.ui.base.a r0 = this.j;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.q();
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void Cc() {
        if (this.r != null) goto L5;
        return;
    L5:
        Runnable r0 = this.A;
        if (r0 == null) goto L8;
        u.Y(r0);
    L8:
        Animation r1 = this.z;
        if (r1 == null) goto L11;
        r1.cancel();
    L11:
        this.r.setVisibility(8);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void Ec() {
        this.k.D();
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void Fc() {
        we();
        ue();
        Xd();
        this.j.setVisibility(4);
        this.H.setVisibility(4);
        if (this.I.getVisibility() != 0) goto L5;
        this.I.setVisibility(8);
    L5:
        this.h.setVisibility(4);
        Ae(false);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void Ic(String r2, boolean r3, Drawable r4) {
        if (r3 == false) goto L4;
        this.d.setBackgroundDrawable(r4);
        return;
    L4:
        this.d.setBackgroundDrawable(r4);
        this.d.l(false);
        com.yy.base.imageloader.g.T(this.d, r2, 0, 0, new e(this));
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void Jc(String r2, String r3, int r4) {
        this.k.setTitle(r2);
        this.k.setMode(r3);
        this.h.x5(r4, 0);
        this.h.getView().getLayoutParams().width = (this.h.getSeatItemWidth() * 4) + w0.d(10.0f);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void Kc(String r2, int r3) {
        this.i.R(r2, r3);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void Mc(String r3, String r4, int r5) {
        this.n.jc(com.yy.appbase.widget.barrage.a.d().a(r3).d(r4).b(r5).c());
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void Nc() {
        this.H.setVisibility(0);
        this.K = true;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void Oc() {
        this.I.setVisibility(0);
        this.f904J = true;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void Sc() {
        com.yy.game.gamemodule.teamgame.teammatch.ui.base.a r0 = this.j;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.I();
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void Tc() {
        this.j.i();
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void Uc() {
        we();
        ue();
        oe(x0.k(R.string.team_game_room_match_success), -16126);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void Vc(List<UserInfoKS> r3) {
        this.l.setVisibility(0);
        this.l.setData(r3);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void Yc() {
        TextView r0 = this.r;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setVisibility(0);
        ScaleAnimation r1 = new ScaleAnimation(0.0f, 1.0f, 0.0f, 1.0f, 1, 0.5f, 1, 0.0f);
        this.z = r1;
        r1.setDuration(200);
        this.z.setInterpolator(new AccelerateDecelerateInterpolator());
        this.r.setAnimation(this.z);
        this.z.start();
        if (this.A != null) goto L8;
        this.A = new b(this);
    L8:
        u.X(this.A, 5000);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void ad() {
        com.yy.base.logger.m.l("WereWolfWindow", "set currentPage matching", new Object[0]);
        fe();
        a0.a((Activity) getContext());
        Od(1);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void bd() {
        com.yy.base.logger.m.l("WereWolfWindow", "set currentPage user info", new Object[0]);
        fe();
        Od(0);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void cd() {
        com.yy.base.logger.m.l("WereWolfWindow", "set currentPage team", new Object[0]);
        Od(2);
        if (d1.g("team_game_match_guide_shown", true) == true) goto L5;
        return;
    L5:
        if (this.y != null) goto L7;
        this.y = new n(this);
    L7:
        postDelayed(this.y, 20000);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void dd() {
        this.j.v();
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void ed() {
        this.k.k();
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void gd() {
        SVGAImageView r0 = this.F;
        if (r0 == null) goto L6;
        r0.setVisibility(0);
        DyResLoader.a.k(this.F, com.yy.game.a.F, new c(this));
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public int getPageType() {
        return this.u;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void hd(String r8, long r9, long r11, boolean r13) {
        com.yy.game.gamemodule.teamgame.teammatch.ui.base.c r0 = this.k;
        if (r0 == null) goto L6;
        r0.l(r8, r9, r11, r13);
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void id(boolean r2) {
        com.yy.game.gamemodule.teamgame.teammatch.ui.base.c r0 = this.k;
        if (r0 == null) goto L6;
        r0.K(r2);
        return;
    }

    @Override // com.yy.framework.core.ui.r
    public void onAttach() {
        this.n.xc(2);
        super.onAttach();
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        this.n.clear();
        this.k.D();
        we();
        super.onDetached();
    }

    public void pe() {
        this.C.setVisibility(0);
        DyResLoader.a.k(this.C, com.yy.game.a.O, new d(this));
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void setDefaultBarrages(List<String> r2) {
        this.m.k(r2);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void setHasRulesEnter(boolean r2) {
        this.w = r2;
        this.k.setRulesIconShow(r2);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void setHomeOwner(boolean r5) {
        this.v = r5;
        if (r5 == true) goto L5;
        this.j.setCenterBtnShow(false);
        this.H.setVisibility(4);
        if (this.I.getVisibility() != 0) goto L19;
        this.I.setVisibility(8);
    L19:
        if (this.u != 2) goto L21;
        De(true);
        return;
    L21:
        De(false);
        return;
    L5:
        if (this.u == 1) goto L12;
        this.j.setCenterBtnShow(true);
        if (this.K == false) goto L10;
        this.H.setVisibility(0);
    L10:
        if (this.f904J == false) goto L21;
        this.I.setVisibility(0);
        goto L21
    L12:
        this.j.setCenterBtnShow(false);
        this.H.setVisibility(4);
        if (this.I.getVisibility() != 0) goto L21;
        this.I.setVisibility(8);
        goto L21
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void setInviteCallback(IInviteCallback r2) {
        this.j.setInviteCallback(r2);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void setInviteDatas(List<InviteItem> r2) {
        this.j.setInviteDatas(r2);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void setInviteListTotalGone(boolean r2) {
        com.yy.game.gamemodule.teamgame.teammatch.ui.base.a r0 = this.j;
        if (r0 == null) goto L6;
        r0.setInviteTotalGone(r2);
        return;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void setMatchGuideShow(boolean r2) {
        com.yy.game.gamemodule.teamgame.teammatch.ui.base.a r0 = this.j;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setMatchGuideVisible(r2);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void setModeClickEnable(boolean r2) {
        this.k.setModeClickEnable(r2);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void setModeClickable(boolean r2) {
        this.k.setModeClickable(r2);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void setPlayCount(int r2) {
        this.i.setPlayCount(r2);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void setSeatUnready(int r3) {
        if (this.u != 1) goto L5;
        this.h.setSeatMatching(r3);
        return;
    L5:
        this.h.setSeatNone(r3);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void setWinCount(int r2) {
        this.i.setWinCount(r2);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void tb(int r2, UserInfoKS r3) {
        this.h.tb(r2, r3);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void uc(Context r4, int r5) {
        if (this.E == null) goto L7;
        if (r4 == null) goto L8;
        this.D = LayoutInflater.from(r4).inflate(R.layout.layout_gold_matcher_entry, null);
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-2, -2);
        r0.addRule(14);
        r0.topMargin = (((w0.g(r4) - this.h.getView().getMeasuredHeight()) / 2) + this.h.getView().getMeasuredHeight()) + w0.d(35.0f);
        this.D.setLayoutParams(r0);
        ((TextView) this.D.findViewById(R.id.tv_coins_entry)).setText(String.valueOf(r5));
        this.E.addView(this.D);
        this.D.setVisibility(8);
        return;
    L8:
        return;
    }

    public void ue() {
        this.C.setVisibility(8);
        this.C.I();
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void xc() {
        com.yy.game.gamemodule.teamgame.teammatch.ui.widget.a r0 = this.m;
        if (r0 != null) goto L5;
    L7:
        Dialog r1 = this.L;
        if (r1 != null) goto L10;
        return;
    L10:
        if (r1.isShowing() == false) goto L14;
        this.L.dismiss();
        return;
    L14:
        return;
    L5:
        if (r0.i() == false) goto L7;
        this.m.g(false);
        goto L7
    }
}
