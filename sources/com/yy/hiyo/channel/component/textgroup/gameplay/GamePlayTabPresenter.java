package com.yy.hiyo.channel.component.textgroup.gameplay;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.h0;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.e0;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.ChallengeGameTabPresenter;
import com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.ChallengePresenter;
import com.yy.hiyo.channel.component.textgroup.gameplay.tabteamup.TeamUpGameTabPresenter;
import com.yy.hiyo.channel.plugins.general.innerpresenter.GameOpenChannelPresenter;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class GamePlayTabPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, ChannelPageContext<com.yy.hiyo.channel.cbase.c>> implements m {

    @NotNull
    public static final a s = null;

    @Nullable
    private RelativeLayout.LayoutParams h;

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    private com.yy.framework.core.ui.l i;

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    private com.yy.hiyo.channel.component.textgroup.gameplay.d j;

    @Nullable
    private TeamUpGameTabPresenter k;

    @Nullable
    private com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.d l;

    @Nullable
    private ChallengeGameTabPresenter m;

    @Nullable
    private l n;

    @Nullable
    private com.yy.hiyo.channel.component.textgroup.gameplay.tabteam.d o;

    @Nullable
    private com.yy.hiyo.channel.component.textgroup.gameplay.tabbaseroomgame.f p;
    private boolean q;

    @NotNull
    private final ArrayList<com.yy.hiyo.channel.component.play.common.b> r;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.framework.core.ui.l.f {
        final /* synthetic */ GamePlayTabPresenter a;
        final /* synthetic */ boolean b;
        final /* synthetic */ boolean c;

        public static final class a implements com.yy.hiyo.channel.base.callback.m<List<? extends String>> {
            final /* synthetic */ GamePlayTabPresenter a;

            a(GamePlayTabPresenter r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.base.callback.m
            public void a(long r1, @NotNull String r3) {
                Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            }

            public void b(@Nullable List<String> r4) {
                com.yy.hiyo.channel.component.textgroup.gameplay.d r0 = GamePlayTabPresenter.rf(this.a);
                if (r0 == null) goto L5;
                r0.B3(r4, true);
            L5:
                com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.j.a.f(1, this.a.e(), this.a.getChannel().t3().d4());
            }

            @Override // com.yy.hiyo.channel.base.callback.m
            public /* bridge */ /* synthetic */ void onSuccess(List<? extends String> r1) {
                b(r1);
            }
        }

        b(GamePlayTabPresenter r1, boolean r2, boolean r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void N8(@NotNull com.yy.framework.core.ui.l r1, boolean r2) {
            Intrinsics.checkNotNullParameter(r1, "panel");
            GamePlayTabPresenter.uf(this.a);
            com.yy.hiyo.channel.component.textgroup.gameplay.d r3 = GamePlayTabPresenter.rf(this.a);
            if (r3 == null) goto L7;
            r3.setRepeat(false);
            return;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void t3(@Nullable com.yy.framework.core.ui.l r3) {
            super.t3(r3);
            GamePlayTabPresenter.tf(this.a, this.b, this.c);
            ((ChallengePresenter) this.a.getPresenter(ChallengePresenter.class)).wf(new a(this.a));
        }
    }

    public static final class c implements n {
        final /* synthetic */ GamePlayTabPresenter a;

        c(GamePlayTabPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.textgroup.gameplay.n
        public void a(int r4) {
            com.yy.hiyo.channel.component.play.common.b r5 = (com.yy.hiyo.channel.component.play.common.b) r.k0(GamePlayTabPresenter.sf(this.a), r4);
            if (r5 == null) goto L5;
            int r6 = r5.c;
        L6:
            if (r6 == (-1)) goto L9;
            com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.j.a.f(r6, this.a.e(), this.a.getChannel().t3().d4());
            return;
        L9:
            return;
        L5:
            r6 = -1;
            goto L6
        }
    }

    public static final class d implements n {
        final /* synthetic */ GamePlayTabPresenter a;

        d(GamePlayTabPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.textgroup.gameplay.n
        public void a(int r4) {
            com.yy.hiyo.channel.component.play.common.b r5 = (com.yy.hiyo.channel.component.play.common.b) r.k0(GamePlayTabPresenter.sf(this.a), r4);
            if (r5 == null) goto L5;
            int r6 = r5.c;
        L6:
            if (r6 == (-1)) goto L9;
            com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.j.a.f(r6, this.a.e(), this.a.getChannel().t3().d4());
            return;
        L9:
            return;
        L5:
            r6 = -1;
            goto L6
        }
    }

    public static final class e implements com.yy.hiyo.channel.base.callback.m<List<? extends String>> {
        final /* synthetic */ GamePlayTabPresenter a;

        e(GamePlayTabPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.callback.m
        public void a(long r1, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        }

        public void b(@Nullable List<String> r4) {
            com.yy.hiyo.channel.component.textgroup.gameplay.d r0 = GamePlayTabPresenter.rf(this.a);
            if (r0 == null) goto L5;
            r0.B3(r4, true);
        L5:
            com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.j r5 = com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.j.a;
            r5.f(1, this.a.e(), this.a.getChannel().t3().d4());
            r5.a(this.a.e(), this.a.getChannel().t3().d4());
            r5.k(this.a.e(), this.a.getChannel().t3().d4());
        }

        @Override // com.yy.hiyo.channel.base.callback.m
        public /* bridge */ /* synthetic */ void onSuccess(List<? extends String> r1) {
            b(r1);
        }
    }

    static {
        s = new a(null);
    }

    public GamePlayTabPresenter() {
        this.r = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.d Af() {
        if (this.l != null) goto L8;
        com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.d r0 = new com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.d((ChannelPageContext) getMvpContext(), new com.yy.hiyo.channel.component.textgroup.gameplay.e(this));
        this.l = r0;
        if (this.n == null) goto L8;
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.PkGameListPresenter");
        r0.s(this);
    L8:
        return this.l;
    }

    private static final void Bf(GamePlayTabPresenter r1, String r2, com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.indiegame.bean.a r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        l r4 = r1.n;
        if (r4 == null) goto L6;
        r4.a(r2, r3);
        return;
    }

    private final List<com.yy.hiyo.channel.component.play.common.b> Cf(boolean r10, boolean r11) {
        ArrayList r0 = new ArrayList();
        if (this.q == true) goto L33;
        View r3 = null;
        if (com.yy.base.env.a.e() == false) goto L7;
    L15:
        if (r10 == true) goto L33;
        if (wf() == null) goto L20;
        com.yy.hiyo.channel.component.textgroup.gameplay.tabbaseroomgame.f r12 = wf();
        Intrinsics.e(r12);
        r0.add(new com.yy.hiyo.channel.component.play.common.b(r12.m(), x0.k(R.string.title_interactive)));
    L20:
        if (com.yy.base.env.a.e() == true) goto L33;
        com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.d r13 = Af();
        if (r13 == null) goto L24;
        View r14 = r13.l();
    L25:
        com.yy.hiyo.channel.component.play.common.b r15 = new com.yy.hiyo.channel.component.play.common.b(r14, x0.k(R.string.short_tips_tab_1v1));
        r15.c = 1;
        r0.add(r15);
        com.yy.hiyo.channel.component.textgroup.gameplay.tabteam.d r16 = Df();
        if (r16 == null) goto L28;
        View r17 = r16.k();
    L29:
        com.yy.hiyo.channel.component.play.common.b r18 = new com.yy.hiyo.channel.component.play.common.b(r17, x0.k(R.string.short_tips_tab_team));
        r18.c = 2;
        r0.add(r18);
        ChallengeGameTabPresenter r19 = zf();
        if (r19 == null) goto L32;
        r3 = r19.g();
    L32:
        com.yy.hiyo.channel.component.play.common.b r110 = new com.yy.hiyo.channel.component.play.common.b(r3, x0.k(R.string.short_tips_tab_challenge));
        r110.c = 3;
        r0.add(r110);
        goto L33
    L28:
        r17 = null;
        goto L29
    L24:
        r14 = null;
        goto L25
    L7:
        if (getChannel().s3().c4() == false) goto L15;
        TeamUpGameTabPresenter r4 = Ff();
        if (r4 == null) goto L11;
        View r5 = r4.r();
    L12:
        com.yy.hiyo.channel.component.play.common.b r1 = new com.yy.hiyo.channel.component.play.common.b(r5, x0.l(R.string.create_team_up_default_title, new Object[]{""}));
        r1.c = 5;
        r0.add(r1);
        TeamUpGameTabPresenter r2 = Ff();
        if (r2 == null) goto L15;
        r2.x(r11);
        goto L15
    L11:
        r5 = null;
    L33:
        this.r.clear();
        this.r.addAll(r0);
        return r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final com.yy.hiyo.channel.component.textgroup.gameplay.tabteam.d Df() {
        if (this.o != null) goto L8;
        com.yy.hiyo.channel.component.textgroup.gameplay.tabteam.d r0 = new com.yy.hiyo.channel.component.textgroup.gameplay.tabteam.d((ChannelPageContext) getMvpContext(), new h(this));
        this.o = r0;
        if (this.n == null) goto L8;
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.component.textgroup.gameplay.tabteam.TeamGameTabPresenter");
        r0.s(this);
    L8:
        return this.o;
    }

    private static final void Ef(GamePlayTabPresenter r1, String r2, com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.indiegame.bean.a r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        l r4 = r1.n;
        if (r4 == null) goto L6;
        r4.a(r2, r3);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final TeamUpGameTabPresenter Ff() {
        if (this.k != null) goto L6;
        this.k = new TeamUpGameTabPresenter((ChannelPageContext) getMvpContext());
    L6:
        return this.k;
    }

    private final void Hf() {
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L7;
        h0 r1 = (h0) r0.U(h0.class);
        if (r1 == null) goto L7;
        r1.sw(UriProvider.m1(e()), "");
    L7:
        com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.j.a.j(e(), getChannel().t3().d4(), 1);
    }

    private final void If(boolean r2, boolean r3) {
        if (this.q == true) goto L22;
        com.yy.hiyo.channel.component.textgroup.gameplay.tabbaseroomgame.f r0 = wf();
        if (r0 == null) goto L8;
        r0.q();
    L8:
        if (getChannel().s3().c4() == false) goto L12;
        TeamUpGameTabPresenter r1 = Ff();
        if (r1 == null) goto L12;
        r1.w(r2, r3);
    L12:
        com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.d r4 = Af();
        if (r4 == null) goto L15;
        r4.p();
    L15:
        com.yy.hiyo.channel.component.textgroup.gameplay.tabteam.d r5 = Df();
        if (r5 == null) goto L18;
        r5.o();
    L18:
        ChallengeGameTabPresenter r6 = zf();
        if (r6 == null) goto L23;
        r6.k();
        return;
    L23:
        return;
    }

    private final void Jf() {
        this.i = null;
        com.yy.hiyo.channel.component.textgroup.gameplay.d r1 = this.j;
        if (r1 == null) goto L5;
        r1.H3();
    L5:
        this.j = null;
    }

    public static /* synthetic */ void Nf(GamePlayTabPresenter r1, boolean r2, boolean r3, boolean r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r2 = false;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r3 = false;
    L9:
        if ((r5 & 4) == 0) goto L11;
        r4 = false;
    L11:
        r1.Mf(r2, r3, r4);
    }

    private static final void Of(GamePlayTabPresenter r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Hf();
    }

    private static final void Qf(GamePlayTabPresenter r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Hf();
    }

    private static final void Rf(GamePlayTabPresenter r0, ViewGroup r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$container");
        com.yy.hiyo.channel.component.textgroup.gameplay.d r3 = r0.j;
        if (r3 == null) goto L6;
        r1.removeView(r3);
        return;
    }

    public static /* synthetic */ void jf(GamePlayTabPresenter r0, String r1, com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.indiegame.bean.a r2) {
        xf(r0, r1, r2);
    }

    public static /* synthetic */ void kf(GamePlayTabPresenter r0, View r1) {
        Of(r0, r1);
    }

    public static /* synthetic */ void lf(GamePlayTabPresenter r0) {
        yf(r0);
    }

    public static /* synthetic */ void mf(GamePlayTabPresenter r0, View r1) {
        Qf(r0, r1);
    }

    public static /* synthetic */ void nf(GamePlayTabPresenter r0, String r1, com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.indiegame.bean.a r2) {
        Bf(r0, r1, r2);
    }

    public static /* synthetic */ void pf(GamePlayTabPresenter r0, ViewGroup r1, View r2) {
        Rf(r0, r1, r2);
    }

    public static /* synthetic */ void qf(GamePlayTabPresenter r0, String r1, com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.indiegame.bean.a r2) {
        Ef(r0, r1, r2);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.textgroup.gameplay.d rf(GamePlayTabPresenter r0) {
        return r0.j;
    }

    public static final /* synthetic */ ArrayList sf(GamePlayTabPresenter r0) {
        return r0.r;
    }

    public static final /* synthetic */ void tf(GamePlayTabPresenter r0, boolean r1, boolean r2) {
        r0.If(r1, r2);
    }

    public static final /* synthetic */ void uf(GamePlayTabPresenter r0) {
        r0.Jf();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void vf(boolean r4, boolean r5) {
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -2);
        this.h = r0;
        r0.addRule(12);
        com.yy.appbase.ui.panel.a r1 = new com.yy.appbase.ui.panel.a(((ChannelPageContext) getMvpContext()).getContext());
        this.i = r1;
        r1.setShowAnim(r1.createBottomShowAnimation());
        com.yy.framework.core.ui.l r2 = this.i;
        if (r2 == null) goto L8;
        if (r2 == null) goto L6;
        Animation r3 = r2.createBottomHideAnimation();
    L7:
        r2.setHideAnim(r3);
        goto L8
    L6:
        r3 = null;
    L8:
        com.yy.framework.core.ui.l r6 = this.i;
        if (r6 == null) goto L12;
        r6.setListener(new b(this, r4, r5));
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final com.yy.hiyo.channel.component.textgroup.gameplay.tabbaseroomgame.f wf() {
        if (getChannel().t3().O(com.yy.appbase.account.b.n()) == true) goto L7;
        return null;
    L7:
        if (this.p != null) goto L9;
        com.yy.hiyo.channel.component.textgroup.gameplay.tabbaseroomgame.f r0 = new com.yy.hiyo.channel.component.textgroup.gameplay.tabbaseroomgame.f((ChannelPageContext) getMvpContext(), new f(this), new g(this));
        this.p = r0;
        r0.r(this);
    L9:
        com.yy.hiyo.channel.component.textgroup.gameplay.tabbaseroomgame.f r1 = this.p;
        Intrinsics.e(r1);
        return r1;
    }

    private static final void xf(GamePlayTabPresenter r1, String r2, com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.indiegame.bean.a r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        l r4 = r1.n;
        if (r4 == null) goto L6;
        r4.a(r2, r3);
        return;
    }

    private static final void yf(GamePlayTabPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Gf();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final ChallengeGameTabPresenter zf() {
        if (this.m != null) goto L6;
        this.m = new ChallengeGameTabPresenter((ChannelPageContext) getMvpContext());
    L6:
        return this.m;
    }

    public final void Gf() {
        AbsChannelWindow r0 = ef();
        if (r0 == null) goto L7;
        e0 r1 = r0.getPanelLayer();
        if (r1 == null) goto L7;
        r1.jc(this.i, false);
    L7:
        AbsChannelWindow r2 = ef();
        if (r2 == null) goto L13;
        e0 r3 = r2.getPanelLayer();
        if (r3 == null) goto L13;
        r3.lc();
    L13:
        if (this.q == true) goto L31;
        com.yy.hiyo.channel.component.textgroup.gameplay.tabbaseroomgame.f r4 = wf();
        if (r4 == null) goto L18;
        r4.p();
    L18:
        if (getChannel().s3().c4() == false) goto L22;
        TeamUpGameTabPresenter r5 = Ff();
        if (r5 == null) goto L22;
        r5.v();
    L22:
        com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.d r6 = Af();
        if (r6 == null) goto L25;
        r6.o();
    L25:
        ChallengeGameTabPresenter r7 = zf();
        if (r7 == null) goto L28;
        r7.j();
    L28:
        com.yy.hiyo.channel.component.textgroup.gameplay.tabteam.d r8 = Df();
        if (r8 == null) goto L31;
        r8.n();
    L31:
        Jf();
    }

    public final void Kf(@NotNull com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.indiegame.bean.a r2) {
        Intrinsics.checkNotNullParameter(r2, "mode");
    }

    public final void Lf(@NotNull l r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.n = r2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Mf(boolean r2, boolean r3, boolean r4) {
        vf(r2, r4);
        ChannelPageContext r5 = (ChannelPageContext) getMvpContext();
        if (r5 == null) goto L7;
        FragmentActivity r6 = r5.getContext();
        if (r6 == null) goto L7;
        com.yy.hiyo.channel.component.textgroup.gameplay.d r0 = new com.yy.hiyo.channel.component.textgroup.gameplay.d(r6);
    L8:
        this.j = r0;
        this.q = ((GameOpenChannelPresenter) getPresenter(GameOpenChannelPresenter.class)).jf();
        com.yy.hiyo.channel.component.textgroup.gameplay.d r7 = this.j;
        if (r7 == null) goto L11;
        r7.setTabItemList(Cf(r2, r3));
    L11:
        com.yy.hiyo.channel.component.textgroup.gameplay.d r8 = this.j;
        if (r8 == null) goto L14;
        r8.z3(new c(this));
    L14:
        com.yy.hiyo.channel.component.textgroup.gameplay.d r9 = this.j;
        if (r9 == null) goto L19;
        CircleImageView r10 = r9.getAvatar();
        if (r10 == null) goto L19;
        r10.setOnClickListener(new i(this));
    L19:
        com.yy.framework.core.ui.l r11 = this.i;
        if (r11 == null) goto L22;
        r11.setContent(this.j, this.h);
    L22:
        AbsChannelWindow r12 = ef();
        if (r12 == null) goto L28;
        e0 r13 = r12.getPanelLayer();
        if (r13 == null) goto L29;
        r13.xc(this.i, true);
        return;
    L29:
        return;
    L28:
        return;
    L7:
        r0 = null;
        goto L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Pf(@NotNull final ViewGroup r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "container");
        ChannelPageContext r0 = (ChannelPageContext) getMvpContext();
        if (r0 == null) goto L7;
        FragmentActivity r1 = r0.getContext();
        if (r1 == null) goto L7;
        com.yy.hiyo.channel.component.textgroup.gameplay.d r2 = new com.yy.hiyo.channel.component.textgroup.gameplay.d(r1);
    L8:
        this.j = r2;
        this.q = ((GameOpenChannelPresenter) getPresenter(GameOpenChannelPresenter.class)).jf();
        com.yy.hiyo.channel.component.textgroup.gameplay.d r3 = this.j;
        if (r3 == null) goto L11;
        r3.setTabItemList(Cf(false, false));
    L11:
        com.yy.hiyo.channel.component.textgroup.gameplay.d r6 = this.j;
        if (r6 == null) goto L14;
        r6.z3(new d(this));
    L14:
        com.yy.hiyo.channel.component.textgroup.gameplay.d r7 = this.j;
        if (r7 == null) goto L19;
        CircleImageView r8 = r7.getAvatar();
        if (r8 == null) goto L19;
        r8.setOnClickListener(new j(this));
    L19:
        com.yy.hiyo.channel.component.textgroup.gameplay.d r9 = this.j;
        if (r9 == null) goto L22;
        r9.J3(new k(this, r4));
    L22:
        com.yy.hiyo.channel.component.textgroup.gameplay.d r10 = this.j;
        if (r10 == null) goto L25;
        r4.addView(r10);
    L25:
        If(false, r5);
        ((ChallengePresenter) getPresenter(ChallengePresenter.class)).wf(new e(this));
        return;
    L7:
        r2 = null;
        goto L8
    }

    @Override // com.yy.hiyo.channel.component.textgroup.gameplay.m
    public void m2(int r4, @NotNull String r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "gameId");
        int r0 = 0;
        com.yy.base.logger.m.l("GamePlayTabPresenter", "findGuideGame gameID: " + r5, new Object[0]);
        if (r4 == 1) goto L16;
        if (r4 != 2) goto L6;
        com.yy.hiyo.channel.component.textgroup.gameplay.tabteam.d r7 = this.o;
        if (r7 == null) goto L12;
        r7.r(r6);
    L12:
        com.yy.hiyo.channel.component.textgroup.gameplay.tabteam.d r8 = this.o;
        if (r8 == null) goto L15;
        r8.q(r6);
    L15:
        r0 = 1;
    L22:
        com.yy.hiyo.channel.component.textgroup.gameplay.d r9 = this.j;
        if (r9 == null) goto L25;
        r9.setCurrentTab(r0);
    L25:
        d1.u("key_channel_game_high_light", true);
        return;
    L6:
        if (r4 != 3) goto L22;
        r0 = 2;
        goto L22
    L16:
        com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.d r10 = this.l;
        if (r10 == null) goto L19;
        r10.r(r6);
    L19:
        com.yy.hiyo.channel.component.textgroup.gameplay.gameinvite.d r11 = this.l;
        if (r11 == null) goto L22;
        r11.q(r6);
        goto L22
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        Gf();
        com.yy.hiyo.channel.component.textgroup.gameplay.tabteam.d r0 = Df();
        if (r0 == null) goto L6;
        r0.p();
        return;
    }
}
