package com.yy.game.gamemodule.teamgame.teammatch.ui;

import android.animation.Animator;
import android.animation.AnimatorSet;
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
import com.yy.base.utils.e0;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.g0;
import com.yy.game.gamemodule.teamgame.teammatch.ui.component.lanscape.LandscapeBottomView;
import com.yy.game.gamemodule.teamgame.teammatch.ui.widget.BarrageInputView;
import com.yy.game.gamemodule.teamgame.teammatch.ui.widget.BarragePanelView;
import com.yy.game.gamemodule.teamgame.teammatch.ui.widget.InviteListView;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.game.base.teamgame.IInviteCallback;
import com.yy.hiyo.game.base.teamgame.InviteItem;
import com.yy.hiyo.game.base.widget.IMatchSuccessView;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class TeamMatchLandWindow extends AbsTeamMatchWindow {
    private Runnable A;
    private InviteListView B;
    private SVGAImageView C;
    private View D;
    private YYRelativeLayout E;
    private View F;
    private com.yy.game.gamemodule.teamgame.teammatch.ui.popview.b G;
    private SVGAImageView H;
    private View I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private View f903J;
    private boolean K;
    private boolean L;
    private boolean M;
    private Dialog N;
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
    private r t;
    private int u;
    private boolean v;
    private boolean w;
    private long x;
    private q y;
    private Animation z;

    class a implements Runnable {
        final /* synthetic */ TeamMatchLandWindow a;

        a(TeamMatchLandWindow r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.Cc();
            TeamMatchLandWindow.Sd(this.a, null);
        }
    }

    class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ TeamMatchLandWindow a;

        b(TeamMatchLandWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r1) {
            if (TeamMatchLandWindow.rd(this.a) == null) goto L6;
            TeamMatchLandWindow.rd(this.a).A();
            return;
        }
    }

    class c implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ TeamMatchLandWindow a;

        c(TeamMatchLandWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r4) {
            com.yy.base.logger.m.d("WereWolfWindow", "load svga failed: %s", new Object[]{r4.getMessage()});
            TeamMatchLandWindow.wd(this.a, false);
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r2) {
            if (r2 != null) goto L4;
            return;
        L4:
            if (TeamMatchLandWindow.sd(this.a) != null) goto L7;
            return;
        L7:
            if (TeamMatchLandWindow.vd(this.a) == 0) goto L9;
            return;
        L9:
            TeamMatchLandWindow.sd(this.a).setVisibility(0);
            TeamMatchLandWindow.sd(this.a).A();
            TeamMatchLandWindow.wd(this.a, true);
            if (TeamMatchLandWindow.pd(this.a) != null) goto L12;
            return;
        L12:
            if (TeamMatchLandWindow.pd(this.a).getVisibility() != 0) goto L17;
            TeamMatchLandWindow.pd(this.a).setVisibility(8);
            return;
        }
    }

    class d implements com.yy.base.imageloader.g.f {
        final /* synthetic */ TeamMatchLandWindow a;

        d(TeamMatchLandWindow r1) {
            this.a = r1;
        }

        public void a(Drawable r1, boolean r2, DataSource r3) {
            if (TeamMatchLandWindow.vd(this.a) == 0) goto L6;
            TeamMatchLandWindow.xd(this.a).setVisibility(8);
            return;
        L6:
            TeamMatchLandWindow.wd(this.a, true);
            if (TeamMatchLandWindow.pd(this.a) != null) goto L9;
            return;
        L9:
            if (TeamMatchLandWindow.pd(this.a).getVisibility() != 0) goto L13;
            TeamMatchLandWindow.pd(this.a).setVisibility(8);
            return;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r4) {
            com.yy.base.logger.m.d("WereWolfWindow", "load gif failed: %s", new Object[]{r4.getMessage()});
            TeamMatchLandWindow.wd(this.a, false);
            TeamMatchLandWindow.xd(this.a).setVisibility(8);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Drawable r1, boolean r2, DataSource r3) {
            a(r1, r2, r3);
        }
    }

    class e implements Runnable {
        final /* synthetic */ TeamMatchLandWindow a;

        e(TeamMatchLandWindow r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TeamMatchLandWindow.yd(this.a) == null) goto L6;
            TeamMatchLandWindow.yd(this.a).setRulesIconShow(TeamMatchLandWindow.zd(this.a));
            TeamMatchLandWindow.yd(this.a).setBackIconShow(true);
            return;
        }
    }

    class f implements Runnable {
        final /* synthetic */ TeamMatchLandWindow a;

        f(TeamMatchLandWindow r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TeamMatchLandWindow.yd(this.a) == null) goto L6;
            TeamMatchLandWindow.yd(this.a).setRulesIconShow(TeamMatchLandWindow.zd(this.a));
            TeamMatchLandWindow.yd(this.a).setBackIconShow(true);
        L6:
            if (TeamMatchLandWindow.Bd(this.a) == null) goto L9;
            TeamMatchLandWindow.Bd(this.a).setVisibility(8);
        L9:
            if (TeamMatchLandWindow.Cd(this.a) == null) goto L12;
            TeamMatchLandWindow.Cd(this.a).setVisibility(0);
            return;
        }
    }

    class g implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ TeamMatchLandWindow a;

        g(TeamMatchLandWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(z r1) {
            if (TeamMatchLandWindow.Gd(this.a) == null) goto L6;
            TeamMatchLandWindow.Gd(this.a).A();
            return;
        }
    }

    class h implements com.yy.base.imageloader.g.f {
        final /* synthetic */ TeamMatchLandWindow a;

        h(TeamMatchLandWindow r1) {
            this.a = r1;
        }

        public void a(Drawable r1, boolean r2, DataSource r3) {
            TeamMatchLandWindow.pd(this.a).setBackgroundDrawable(null);
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(Exception r1) {
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Drawable r1, boolean r2, DataSource r3) {
            a(r1, r2, r3);
        }
    }

    class i implements com.yy.game.gamemodule.teamgame.teammatch.ui.widget.a.d {
        final /* synthetic */ TeamMatchLandWindow a;

        i(TeamMatchLandWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.widget.a.d
        public int a(View r8) {
            int r0 = TeamMatchLandWindow.qd(this.a).getMeasuredWidth();
            return (int) ((((double) ((r0 - x0.d(R.dimen.right_invite_width)) - r8.getWidth())) - (((double) r0) * 0.1d)) - ((double) w0.d(10.0f)));
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.widget.a.d
        public int b(View r5) {
            if (e0.f() == false) goto L7;
            return (int) (((double) TeamMatchLandWindow.qd(this.a).getMeasuredWidth()) * 0.1d);
        L7:
            return (x0.d(R.dimen.right_invite_width) + r5.getWidth()) + w0.d(10.0f);
        }
    }

    class j implements com.yy.game.gamemodule.teamgame.teammatch.ui.base.c.a {
        final /* synthetic */ TeamMatchLandWindow a;

        j(TeamMatchLandWindow r1) {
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

    class k implements com.yy.game.gamemodule.teamgame.teammatch.ui.base.b.a {
        final /* synthetic */ TeamMatchLandWindow a;

        k(TeamMatchLandWindow r1) {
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

    class l implements com.yy.game.gamemodule.teamgame.teammatch.ui.base.a.InterfaceC0956a {
        final /* synthetic */ TeamMatchLandWindow a;

        l(TeamMatchLandWindow r1) {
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
            if (TeamMatchLandWindow.Dd(this.a).f().getParent() != null) goto L6;
            this.a.getExtLayer().addView(TeamMatchLandWindow.Dd(this.a).f(), -1, -1);
        L6:
            if (TeamMatchLandWindow.Dd(this.a).i() == true) goto L8;
            TeamMatchLandWindow.Dd(this.a).m(TeamMatchLandWindow.Kd(this.a).getChatBtn());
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
            TeamMatchLandWindow.Ld(this.a);
            TeamMatchLandWindow.Md(this.a);
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.base.a.InterfaceC0956a
        public void u2() {
            com.yy.game.gamemodule.teamgame.teammatch.module.b r0 = this.a.a;
            if (r0 == null) goto L6;
            r0.u2();
            return;
        }
    }

    class m implements BarrageInputView.b {
        final /* synthetic */ TeamMatchLandWindow a;

        m(TeamMatchLandWindow r1) {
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

    class n implements BarragePanelView.b {
        final /* synthetic */ TeamMatchLandWindow a;

        n(TeamMatchLandWindow r1) {
            this.a = r1;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.widget.BarragePanelView.b
        public void a() {
            TeamMatchLandWindow.Od(this.a);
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

    class o extends com.yy.appbase.util.n.a {
        final /* synthetic */ TeamMatchLandWindow k;

        o(TeamMatchLandWindow r1, View r2) {
            this.k = r1;
            super(r2);
        }

        @Override // com.yy.appbase.util.n.a
        public void d(boolean r4, int r5) {
            com.yy.base.logger.m.l("WereWolfWindow", "keyboard: isShowing = %b, height = %d", new Object[]{Boolean.valueOf(r4), Integer.valueOf(r5)});
            if (r4 == false) goto L6;
            return;
        L6:
            if (TeamMatchLandWindow.Pd(this.k) != null) goto L8;
        L10:
            TeamMatchLandWindow r6 = this.k;
            com.yy.appbase.util.n.c(r6, TeamMatchLandWindow.Qd(r6));
            return;
        L8:
            if (TeamMatchLandWindow.Pd(this.k).isShowing() == false) goto L10;
            TeamMatchLandWindow.Pd(this.k).dismiss();
            goto L10
        }
    }

    class p implements BarrageInputView.b {
        final /* synthetic */ BarrageInputView a;
        final /* synthetic */ TeamMatchLandWindow b;

        p(TeamMatchLandWindow r1, BarrageInputView r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.widget.BarrageInputView.b
        public void a(String r2, int r3) {
            com.yy.game.gamemodule.teamgame.teammatch.module.b r0 = this.b.a;
            if (r0 == null) goto L5;
            r0.ZA(r2, r3);
        L5:
            a0.b(TeamMatchLandWindow.Pd(this.b).getContext(), this.a.getEditText());
        }
    }

    class q implements Runnable {
        final /* synthetic */ TeamMatchLandWindow a;

        class a implements Runnable {
            final /* synthetic */ q a;

            a(q r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                TeamMatchLandWindow.Md(this.a.a);
            }
        }

        q(TeamMatchLandWindow r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TeamMatchLandWindow.Kd(this.a) != null) goto L5;
            return;
        L5:
            if (TeamMatchLandWindow.Kd(this.a).P() == false) goto L10;
            TeamMatchLandWindow.Kd(this.a).setMatchGuideVisible(true);
            d1.u("team_game_match_guide_shown", false);
            this.a.postDelayed(new a(this), 5000);
            return;
        }
    }

    class r implements Runnable {
        private int a;
        final /* synthetic */ TeamMatchLandWindow b;

        r(TeamMatchLandWindow r1) {
            this.b = r1;
        }

        public void a(int r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            TeamMatchLandWindow.Fd(this.b, this.a);
        }
    }

    public TeamMatchLandWindow(Context r1, g0 r2, AbstractWindow.WindowLayerType r3, String r4) {
        super(r1, r2, r3, r4);
        this.x = 300;
        createView(r1);
        re();
        setWindowType(106);
        setScreenOrientationType(0);
    }

    static /* synthetic */ com.yy.game.gamemodule.teamgame.teammatch.ui.base.b Bd(TeamMatchLandWindow r0) {
        return r0.h;
    }

    private void Be() {
        r r0 = this.t;
        if (r0 == null) goto L6;
        removeCallbacks(r0);
        return;
    }

    static /* synthetic */ com.yy.game.gamemodule.teamgame.teammatch.ui.base.d Cd(TeamMatchLandWindow r0) {
        return r0.i;
    }

    static /* synthetic */ com.yy.game.gamemodule.teamgame.teammatch.ui.widget.a Dd(TeamMatchLandWindow r0) {
        return r0.m;
    }

    private void De(int r5) {
        if (r5 != 1) goto L7;
        this.j.setMatching(true);
        this.j.setCenterBtnShow(false);
        this.I.setVisibility(4);
        if (this.f903J.getVisibility() != 0) goto L18;
    L6:
        this.f903J.setVisibility(8);
        return;
    L18:
        return;
    L7:
        this.j.setMatching(false);
        if (this.v == false) goto L15;
        this.j.setCenterBtnShow(true);
        if (this.L == false) goto L13;
        this.I.setVisibility(0);
    L13:
        if (this.K == false) goto L20;
        this.f903J.setVisibility(0);
        return;
    L20:
        return;
    L15:
        this.j.setCenterBtnShow(false);
        this.I.setVisibility(4);
        if (this.f903J.getVisibility() == 0) goto L6;
    }

    private void Ee(int r2) {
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

    static /* synthetic */ void Fd(TeamMatchLandWindow r0, int r1) {
        r0.Fe(r1);
    }

    private void Fe(int r6) {
        if (this.j != null) goto L5;
        return;
    L5:
        ue(String.format(x0.k(R.string.team_game_room_match_timer_tips), new Object[]{Integer.valueOf(r6)}), -1);
        if (r6 != 5) goto L8;
        this.j.E();
        this.j.I();
    L8:
        this.t.a(r6 + 1);
        postDelayed(this.t, 1000);
    }

    static /* synthetic */ SVGAImageView Gd(TeamMatchLandWindow r0) {
        return r0.C;
    }

    private void Ie(boolean r2) {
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

    static /* synthetic */ com.yy.game.gamemodule.teamgame.teammatch.ui.base.a Kd(TeamMatchLandWindow r0) {
        return r0.j;
    }

    static /* synthetic */ void Ld(TeamMatchLandWindow r0) {
        r0.oe();
    }

    static /* synthetic */ void Md(TeamMatchLandWindow r0) {
        r0.ce();
    }

    static /* synthetic */ void Od(TeamMatchLandWindow r0) {
        r0.se();
    }

    static /* synthetic */ Dialog Pd(TeamMatchLandWindow r0) {
        return r0.N;
    }

    static /* synthetic */ com.yy.appbase.util.n.a Qd(TeamMatchLandWindow r0) {
        return r0.s;
    }

    static /* synthetic */ Runnable Sd(TeamMatchLandWindow r0, Runnable r1) {
        r0.A = r1;
        return r1;
    }

    private void Ud(int r6) {
        com.yy.base.logger.m.l("WereWolfWindow", "changePage %d", new Object[]{Integer.valueOf(r6)});
        if (r6 == 0) goto L5;
        if (r6 != 1) goto L10;
        Vd();
    L17:
        if (this.v == true) goto L20;
        if (r6 != 2) goto L20;
        Ie(true);
    L21:
        this.u = r6;
        if (r6 == 0) goto L24;
        ze();
    L27:
        View r1 = this.F;
        if (r1 == null) goto L33;
        if (r6 != 1) goto L31;
        r1.setVisibility(0);
        return;
    L31:
        r1.setVisibility(8);
        return;
    L33:
        return;
    L24:
        if (this.M == true) goto L27;
        pe();
    L20:
        Ie(false);
        goto L21
    L10:
        if (r6 != 2) goto L17;
        int r2 = this.u;
        if (r2 != 1) goto L14;
        Zd();
        goto L17
    L14:
        if (r2 != 0) goto L17;
        be();
        goto L17
    L5:
        if (this.u != 1) goto L7;
        Wd();
        goto L17
    L7:
        Xd();
        goto L17
    }

    private void Vd() {
        if (this.u != 1) goto L5;
        return;
    L5:
        this.k.setRulesIconShow(false);
        this.k.setBackIconShow(false);
        de();
        xc();
        this.j.q();
        we();
        this.i.setVisibility(8);
        this.h.setVisibility(0);
        this.h.setNameShow(false);
        ie(1, true);
        De(1);
        Ee(1);
        xe();
    }

    private void Wd() {
        if (this.u != 1) goto L5;
        de();
        this.j.q();
    L5:
        Ae();
        De(0);
        Ee(0);
        ie(0, true);
        u.X(new f(this), this.x);
    }

    private void Xd() {
        if (this.u != 1) goto L5;
        de();
        this.j.q();
    L5:
        this.k.setRulesIconShow(this.w);
        this.k.setBackIconShow(true);
        this.h.setVisibility(8);
        this.i.setVisibility(0);
        Ae();
        De(0);
        Ee(0);
    }

    private void Zd() {
        de();
        this.j.q();
        this.i.setVisibility(8);
        this.h.setVisibility(0);
        this.h.setNameShow(true);
        Ae();
        ie(2, true);
        De(2);
        Ee(2);
        u.X(new e(this), this.x);
    }

    private void be() {
        this.k.setRulesIconShow(this.w);
        this.k.setBackIconShow(true);
        this.i.setVisibility(8);
        this.h.setVisibility(0);
        this.h.setNameShow(true);
        Ae();
        De(2);
        Ee(2);
        ie(2, false);
    }

    private void ce() {
        com.yy.game.gamemodule.teamgame.teammatch.ui.base.a r0 = this.j;
        if (r0 == null) goto L6;
        r0.setMatchGuideVisible(false);
        return;
    }

    private void createView(Context r4) {
        this.c = LayoutInflater.from(r4).inflate(R.layout.layout_team_room_land, getBaseLayer(), true);
        this.d = (RecycleImageView) findViewById(R.id.iv_bg);
        this.E = (YYRelativeLayout) this.c.findViewById(R.id.rl_container);
        this.f = (SVGAImageView) findViewById(R.id.svga_bg);
        this.g = (RecycleImageView) findViewById(R.id.gif_bg);
        this.k = (com.yy.game.gamemodule.teamgame.teammatch.ui.base.c) findViewById(R.id.view_top);
        this.h = (com.yy.game.gamemodule.teamgame.teammatch.ui.base.b) findViewById(R.id.view_seats);
        this.l = (IMatchSuccessView) findViewById(R.id.view_match_success);
        this.i = (com.yy.game.gamemodule.teamgame.teammatch.ui.base.d) findViewById(R.id.view_record);
        this.n = (BarrageShowView) findViewById(R.id.view_barrage_show);
        this.o = (BarrageInputView) findViewById(R.id.view_barrage_input);
        this.p = (TextView) findViewById(R.id.tv_status_tips);
        this.q = (TextView) findViewById(R.id.tv_waiting_host_tips);
        this.r = (TextView) findViewById(R.id.tv_mode_select_guide_tips);
        this.B = (InviteListView) findViewById(R.id.view_invite);
        this.C = (SVGAImageView) findViewById(R.id.svga_matching);
        this.D = findViewById(R.id.rl_main);
        View r5 = findViewById(R.id.iv_matching_cancel);
        LandscapeBottomView r0 = (LandscapeBottomView) findViewById(R.id.view_bottom);
        r0.setMatchingCancelView(r5);
        this.j = r0;
        SVGAImageView r6 = (SVGAImageView) findViewById(R.id.svg_coin_success);
        this.H = r6;
        r6.setFillMode(SVGAImageView.FillMode.Forward);
        this.H.setClearsAfterStop(false);
        View r7 = findViewById(R.id.entrance_guide);
        this.f903J = r7;
        r7.setOnClickListener(new com.yy.game.gamemodule.teamgame.teammatch.ui.b(this));
        View r8 = findViewById(R.id.game_group_entrance_layout);
        this.I = r8;
        r8.setOnClickListener(new com.yy.game.gamemodule.teamgame.teammatch.ui.c(this));
        com.yy.game.gamemodule.teamgame.teammatch.ui.widget.a r9 = new com.yy.game.gamemodule.teamgame.teammatch.ui.widget.a(getContext());
        this.m = r9;
        r9.j(new i(this));
    }

    private void de() {
        if (this.p != null) goto L5;
        return;
    L5:
        Be();
        this.p.setVisibility(8);
    }

    private /* synthetic */ void ee(View r2) {
        com.yy.game.gamemodule.teamgame.teammatch.module.b r3 = this.a;
        if (r3 == null) goto L6;
        r3.jH();
        this.a.ye();
        this.f903J.setVisibility(8);
        this.K = false;
        return;
    }

    private /* synthetic */ void fe(View r2) {
        com.yy.game.gamemodule.teamgame.teammatch.module.b r3 = this.a;
        if (r3 == null) goto L8;
        r3.jH();
        if (this.f903J.getVisibility() != 0) goto L9;
        this.a.ye();
        this.f903J.setVisibility(8);
        this.K = false;
        return;
    L9:
        return;
    }

    private void ge(String r4) {
        RecycleImageView r0 = this.g;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setVisibility(0);
        com.yy.base.imageloader.g.V(this.g, r4, null, null, new d(this));
    }

    private void he(String r3) {
        SVGAImageView r0 = this.f;
        if (r0 != null) goto L5;
        return;
    L5:
        com.yy.framework.core.ui.svga.i.l(r0, r3, new c(this));
    }

    private void ie(int r8, boolean r9) {
        int r0 = (int) this.B.getTranslationX();
        if (r8 != 1) goto L5;
        int r10 = this.B.getMeasuredWidth();
    L6:
        if (r0 != r10) goto L8;
        return;
    L8:
        if (r9 == false) goto L18;
        boolean r11 = e0.f();
        View r1 = this.D;
        float[] r3 = new float[1];
        if (r11 == false) goto L12;
        int r5 = r10 / 2;
    L13:
        r3[0] = r5;
        ObjectAnimator r2 = com.yy.base.ani.g.b(r1, "translationX", r3);
        InviteListView r4 = this.B;
        float[] r6 = new float[1];
        if (r11 == true) goto L17;
        r10 = -r10;
    L17:
        r6[0] = r10;
        ObjectAnimator r12 = com.yy.base.ani.g.b(r4, "translationX", r6);
        AnimatorSet r13 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r13, this.D, "");
        r13.setDuration(this.x);
        r13.playTogether(new Animator[]{r2, r12});
        r13.start();
        return;
    L12:
        r5 = (-r10) / 2;
        goto L13
    L18:
        float r14 = r10;
        this.D.setTranslationX(r14);
        this.B.setTranslationX(r14);
        return;
    L5:
        r10 = 0;
        goto L6
    }

    public static /* synthetic */ void kd(TeamMatchLandWindow r0, View r1) {
        r0.fe(r1);
    }

    public static /* synthetic */ void od(TeamMatchLandWindow r0, View r1) {
        r0.ee(r1);
    }

    private void oe() {
        q r0 = this.y;
        if (r0 != null) goto L5;
        return;
    L5:
        removeCallbacks(r0);
    }

    static /* synthetic */ RecycleImageView pd(TeamMatchLandWindow r0) {
        return r0.d;
    }

    private void pe() {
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
        if (this.M == false) goto L13;
        return;
    L13:
        if (r1.endsWith(".svga") == false) goto L16;
        he(r1);
        return;
    L16:
        if (r1.endsWith(".gif") == false) goto L22;
        ge(r1);
        return;
    L22:
        return;
    }

    static /* synthetic */ View qd(TeamMatchLandWindow r0) {
        return r0.c;
    }

    static /* synthetic */ SVGAImageView rd(TeamMatchLandWindow r0) {
        return r0.H;
    }

    private void re() {
        this.k.setUiCallback(new j(this));
        this.h.setUiCallback(new k(this));
        this.j.setUiCallback(new l(this));
        this.o.setUiCallback(new m(this));
        this.m.l(new n(this));
    }

    static /* synthetic */ SVGAImageView sd(TeamMatchLandWindow r0) {
        return r0.f;
    }

    private void se() {
        if (this.s != null) goto L5;
        this.s = new o(this, this);
    L5:
        com.yy.appbase.util.n.d(this, this.s);
        if (this.N != null) goto L8;
        BarrageInputView r0 = new BarrageInputView(getContext());
        this.N = new com.yy.game.gamemodule.teamgame.teammatch.ui.dialog.a(getContext(), r0);
        r0.setUiCallback(new p(this, r0));
    L8:
        this.N.show();
    }

    private void ue(String r3, int r4) {
        TextView r0 = this.p;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setVisibility(0);
        this.p.setTextColor(r4);
        this.p.setText(r3);
    }

    static /* synthetic */ int vd(TeamMatchLandWindow r0) {
        return r0.u;
    }

    static /* synthetic */ boolean wd(TeamMatchLandWindow r0, boolean r1) {
        r0.M = r1;
        return r1;
    }

    static /* synthetic */ RecycleImageView xd(TeamMatchLandWindow r0) {
        return r0.g;
    }

    private void xe() {
        if (this.t != null) goto L5;
        this.t = new r(this);
    L5:
        this.t.a(1);
        postDelayed(this.t, 1000);
    }

    static /* synthetic */ com.yy.game.gamemodule.teamgame.teammatch.ui.base.c yd(TeamMatchLandWindow r0) {
        return r0.k;
    }

    static /* synthetic */ boolean zd(TeamMatchLandWindow r0) {
        return r0.w;
    }

    private void ze() {
        SVGAImageView r0 = this.f;
        if (r0 != null) goto L5;
    L7:
        RecycleImageView r1 = this.g;
        if (r1 == null) goto L10;
        com.yy.base.imageloader.g.e(r1);
        this.g.setVisibility(8);
        this.M = false;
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
        this.M = false;
        goto L7
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public boolean Ac() {
        com.yy.game.gamemodule.teamgame.teammatch.ui.popview.b r0 = this.G;
        if (r0 == null) goto L9;
        if (r0.e() == false) goto L9;
        this.G.d();
        return true;
    L9:
        if (this.m.i() == false) goto L12;
        this.m.g(true);
        return true;
    L12:
        return false;
    }

    public void Ae() {
        this.C.setVisibility(8);
        this.C.I();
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
        Be();
        Ae();
        de();
        this.j.setVisibility(4);
        this.I.setVisibility(4);
        if (this.f903J.getVisibility() != 0) goto L5;
        this.f903J.setVisibility(8);
    L5:
        this.h.setVisibility(4);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void Ic(String r2, boolean r3, Drawable r4) {
        if (r3 == false) goto L4;
        this.d.setBackgroundDrawable(r4);
        return;
    L4:
        this.d.setBackgroundDrawable(r4);
        this.d.l(false);
        com.yy.base.imageloader.g.V(this.d, r2, r4, r4, new h(this));
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void Jc(String r2, String r3, int r4) {
        this.k.setTitle(r2);
        this.k.setMode(r3);
        int r5 = w0.j(getContext());
        int r6 = w0.g(getContext());
        if (r5 > r6) goto L6;
        r5 = r6;
    L6:
        int r7 = ((r5 - x0.d(R.dimen.right_invite_width)) - (w0.d(20.0f) * 2)) / 6;
        this.h.x5(r4, r7);
        int r8 = this.h.getSeatItemWidth();
        if (r4 >= 6) goto L10;
        int r9 = (r8 * r4) + w0.d(10.0f);
    L13:
        this.h.getView().getLayoutParams().width = r9;
        return;
    L10:
        if (r4 <= 12) goto L12;
        r4 = 12;
    L12:
        int r10 = ((r4 + 1) / 2) * r8;
        r9 = w0.d(10.0f) + r10;
        goto L13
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
        this.I.setVisibility(0);
        this.L = true;
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void Oc() {
        this.f903J.setVisibility(0);
        this.K = true;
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
        Be();
        Ae();
        ue(x0.k(R.string.team_game_room_match_success), -16126);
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
        this.A = new a(this);
    L8:
        u.X(this.A, 5000);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void ad() {
        com.yy.base.logger.m.l("WereWolfWindow", "set currentPage matching", new Object[0]);
        oe();
        a0.a((Activity) getContext());
        Ud(1);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void bd() {
        com.yy.base.logger.m.l("WereWolfWindow", "set currentPage user info", new Object[0]);
        oe();
        Ud(0);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void cd() {
        com.yy.base.logger.m.l("WereWolfWindow", "set currentPage team", new Object[0]);
        Ud(2);
        if (d1.g("team_game_match_guide_shown", true) == true) goto L5;
        return;
    L5:
        if (this.y != null) goto L7;
        this.y = new q(this);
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
        SVGAImageView r0 = this.H;
        if (r0 == null) goto L6;
        r0.setVisibility(0);
        DyResLoader.a.k(this.H, com.yy.game.a.F, new b(this));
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
        super.onDetached();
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
        this.I.setVisibility(4);
        if (this.f903J.getVisibility() != 0) goto L19;
        this.f903J.setVisibility(8);
    L19:
        if (this.u != 2) goto L21;
        Ie(true);
        return;
    L21:
        Ie(false);
        return;
    L5:
        if (this.u == 1) goto L12;
        this.j.setCenterBtnShow(true);
        if (this.L == false) goto L10;
        this.I.setVisibility(0);
    L10:
        if (this.K == false) goto L21;
        this.f903J.setVisibility(0);
        goto L21
    L12:
        this.j.setCenterBtnShow(false);
        this.I.setVisibility(4);
        if (this.f903J.getVisibility() != 0) goto L21;
        this.f903J.setVisibility(8);
        goto L21
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void setInviteCallback(IInviteCallback r2) {
        this.B.setCallback(r2);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void setInviteDatas(List<InviteItem> r2) {
        this.B.setDatas(r2);
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void setInviteListTotalGone(boolean r2) {
        InviteListView r0 = this.B;
        if (r0 == null) goto L6;
        r0.setTotalGone(r2);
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
    public void uc(Context r3, int r4) {
        if (this.E == null) goto L7;
        if (r3 == null) goto L8;
        this.F = LayoutInflater.from(r3).inflate(R.layout.layout_gold_matcher_entry, null);
        RelativeLayout.LayoutParams r5 = new RelativeLayout.LayoutParams(-2, -2);
        r5.addRule(14);
        r5.addRule(12);
        r5.bottomMargin = w0.d(20.0f);
        this.F.setLayoutParams(r5);
        ((TextView) this.F.findViewById(R.id.tv_coins_entry)).setText(String.valueOf(r4));
        this.E.addView(this.F);
        this.F.setVisibility(8);
        return;
    L8:
        return;
    }

    public void we() {
        this.C.setVisibility(0);
        DyResLoader.a.k(this.C, com.yy.game.a.O, new g(this));
    }

    @Override // com.yy.game.gamemodule.teamgame.teammatch.ui.AbsTeamMatchWindow
    public void xc() {
        com.yy.game.gamemodule.teamgame.teammatch.ui.widget.a r0 = this.m;
        if (r0 != null) goto L5;
    L7:
        Dialog r1 = this.N;
        if (r1 != null) goto L10;
        return;
    L10:
        if (r1.isShowing() == false) goto L14;
        this.N.dismiss();
        return;
    L14:
        return;
    L5:
        if (r0.i() == false) goto L7;
        this.m.g(false);
        goto L7
    }
}
