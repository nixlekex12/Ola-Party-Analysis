package com.yy.hiyo.channel.component.textgroup.gameplay;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.DecodeFormat;
import com.hiyo.hgimage.api.ImageData;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.opensource.svgaplayer.z;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.base.service.v0;
import com.yy.hiyo.channel.base.service.w0;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.msg.ChallengeResultMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameChallengeMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameLobbyMatchMsg;
import com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.ChallengePresenter;
import com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.GameLobbyPresenter;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.channel.x2;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.proto.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.teamBattle.GetChannelTeamNumReq;
import net.ihago.channel.srv.teamBattle.GetChannelTeamNumRes;
import net.ihago.channel.srv.teamBattle.TeamNotify;
import net.ihago.channel.srv.teamBattle.Uri;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class GameEntrancePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e, t {

    @NotNull
    public static final a r = null;

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    private SVGAImageView h;

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    private YYTextView i;

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    private com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.ui.c j;

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    private FrameLayout k;

    @Nullable
    private v0.b l;

    @SuppressLint({"StaticFieldLeak"})
    @Nullable
    private Group m;
    private boolean n;

    @NotNull
    private String o;

    @NotNull
    private c p;

    @NotNull
    private e q;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements v0.b {
        final /* synthetic */ GameEntrancePresenter a;

        b(GameEntrancePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public /* synthetic */ void Hb(BaseImMsg r1, long r2, String r4) {
            w0.f(this, r1, r2, r4);
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public /* synthetic */ void He(BaseImMsg r1, BaseImMsg r2, int r3) {
            w0.e(this, r1, r2, r3);
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public /* synthetic */ void S(boolean r1) {
            w0.d(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public /* synthetic */ boolean Ud(String r1, BaseImMsg r2) {
            return w0.a(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public /* synthetic */ void W(BaseImMsg r1, int r2) {
            w0.g(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public /* synthetic */ void af(String r1, long r2) {
            w0.i(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public /* synthetic */ void lg(String r1, String r2) {
            w0.c(this, r1, r2);
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public /* synthetic */ boolean y(int r1) {
            return w0.b(this, r1);
        }

        @Override // com.yy.hiyo.channel.base.service.v0.b
        public void ye(@Nullable BaseImMsg r2) {
            GameEntrancePresenter.kf(this.a, r2);
        }
    }

    public static final class c implements com.yy.hiyo.channel.cbase.context.pagelifecycle.b {
        final /* synthetic */ GameEntrancePresenter a;

        c(GameEntrancePresenter r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(GameEntrancePresenter r0) {
            b(r0);
        }

        private static final void b(GameEntrancePresenter r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            GameEntrancePresenter.mf(r1);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void I4() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.b(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void T7() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.g(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void g6() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.a(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void i3() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.f(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void l() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.c(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void onDetach() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.d(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public /* synthetic */ void onHidden() {
            com.yy.hiyo.channel.cbase.context.pagelifecycle.a.e(this);
        }

        @Override // com.yy.hiyo.channel.cbase.context.pagelifecycle.b
        public void onShown() {
            com.yy.base.logger.m.l("GameEntrancePresenter", "onShown", new Object[0]);
            final GameEntrancePresenter r1 = this.a;
            u.X(new com.yy.hiyo.channel.component.textgroup.gameplay.a(r1), 1000);
            EnterParam r2 = new EnterParam();
            com.yy.hiyo.channel.cbase.context.c r3 = (com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext();
            if (r3 == null) goto L7;
            EnterParam r4 = r3.F7();
            if (r4 == null) goto L7;
            EnterParam r5 = (EnterParam) r4.getExtra("bring_to_front_params", r2);
        L8:
            if (r5 != null) goto L10;
        L12:
            if (r5 != null) goto L14;
            return;
        L14:
            if (r5.subPage != 1) goto L19;
            ((GameLobbyPresenter) this.a.getPresenter(GameLobbyPresenter.class)).fg();
            return;
        L19:
            return;
        L10:
            if (r5.subPage != 2) goto L12;
            com.yy.base.logger.m.l("GameEntrancePresenter", "sendStreakCard", new Object[0]);
            ((ChallengePresenter) this.a.getPresenter(ChallengePresenter.class)).Cf();
            return;
        L7:
            r5 = null;
            goto L8
        }
    }

    public static final class d implements com.yy.base.imageloader.g.d {
        final /* synthetic */ SVGADynamicEntity a;

        d(SVGADynamicEntity r1) {
            this.a = r1;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@NotNull Bitmap r3) {
            Intrinsics.checkNotNullParameter(r3, "bitmap");
            this.a.n(r3, "img_27");
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            com.yy.base.imageloader.k.b(this, r1, r2, r3);
        }
    }

    public static final class e implements com.yy.hiyo.proto.callback.f<TeamNotify> {
        final /* synthetic */ GameEntrancePresenter a;

        e(GameEntrancePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull TeamNotify r4) {
            Intrinsics.checkNotNullParameter(r4, "notify");
            if (r4.uri == Uri.UriTeamNumNotify) goto L5;
            return;
        L5:
            if (Intrinsics.c(r4.teamNumUpdate.cid, ((com.yy.hiyo.channel.cbase.context.c) this.a.getMvpContext()).getChannel().e()) == false) goto L9;
            GameEntrancePresenter r0 = this.a;
            Long r5 = r4.teamNumUpdate.num;
            Intrinsics.checkNotNullExpressionValue(r5, "notify.teamNumUpdate.num");
            GameEntrancePresenter.pf(r0, r5.longValue());
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.channel.srv.teamBattle";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((TeamNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    public static final class f extends com.yy.hiyo.proto.callback.k<GetChannelTeamNumRes> {
        final /* synthetic */ GameEntrancePresenter g;

        f(GameEntrancePresenter r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetChannelTeamNumRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r2, int r3) {
            super.u(r2, r3);
            com.yy.base.logger.m.l("GameEntrancePresenter", "requestAllTeamNum onError " + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetChannelTeamNumRes) r1, r2, r4);
        }

        public void x(@NotNull GetChannelTeamNumRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.w(r3, r4, r6);
            com.yy.base.logger.m.l("GameEntrancePresenter", "requestAllTeamNum onResponse " + r4, new Object[0]);
            if (q(r4) == false) goto L8;
            GameEntrancePresenter r5 = this.g;
            Long r7 = r3.num;
            Intrinsics.checkNotNullExpressionValue(r7, "message.num");
            GameEntrancePresenter.pf(r5, r7.longValue());
            Long r8 = r3.num;
            Intrinsics.checkNotNullExpressionValue(r8, "message.num");
            if (r8.longValue() <= 0) goto L9;
            GameEntrancePresenter.nf(this.g, null);
            return;
        L9:
            return;
        }
    }

    public static final class g implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ String a;
        final /* synthetic */ GameEntrancePresenter b;

        g(String r1, GameEntrancePresenter r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r4) {
            if (r4 == null) goto L18;
            String r0 = this.a;
            GameEntrancePresenter r1 = this.b;
            if (p1.G(r0) == false) goto L10;
            SVGADynamicEntity r2 = new SVGADynamicEntity();
            if (r0 == null) goto L10;
            GameEntrancePresenter.lf(r1, r0, r2);
            com.opensource.svgaplayer.h r3 = new com.opensource.svgaplayer.h(r4, r2);
            SVGAImageView r5 = GameEntrancePresenter.jf(r1);
            if (r5 == null) goto L10;
            r5.setImageDrawable(r3);
        L10:
            SVGAImageView r6 = GameEntrancePresenter.jf(r1);
            if (r6 == null) goto L13;
            r6.A();
        L13:
            SVGAImageView r7 = GameEntrancePresenter.jf(r1);
            if (r7 == null) goto L19;
            r7.setClearsAfterStop(false);
            return;
        L19:
            return;
        }
    }

    static {
        r = new a(null);
    }

    public GameEntrancePresenter() {
        this.n = true;
        this.o = "";
        com.yy.framework.core.z.i().p(com.yy.appbase.notify.a.v, this);
        this.p = new c(this);
        this.q = new e(this);
    }

    private final void Af() {
        r.o().S(this.q);
    }

    private final void Bf(long r4) {
        com.yy.base.logger.m.l("GameEntrancePresenter", "updateEntranceNum " + r4, new Object[0]);
        if (r4 <= 0) goto L9;
        YYTextView r0 = this.i;
        if (r0 == null) goto L8;
        r0.setText(String.valueOf(r4));
    L8:
        xf();
        com.yy.hiyo.channel.plugins.voiceroom.common.gamelobby.j.a.e(e(), getChannel().t3().d4());
        return;
    L9:
        Group r5 = this.m;
        if (r5 == null) goto L15;
        r5.setVisibility(8);
        return;
    }

    public static final /* synthetic */ SVGAImageView jf(GameEntrancePresenter r0) {
        return r0.h;
    }

    public static final /* synthetic */ void kf(GameEntrancePresenter r0, BaseImMsg r1) {
        r0.sf(r1);
    }

    public static final /* synthetic */ void lf(GameEntrancePresenter r0, String r1, SVGADynamicEntity r2) {
        r0.tf(r1, r2);
    }

    public static final /* synthetic */ void mf(GameEntrancePresenter r0) {
        r0.wf();
    }

    public static final /* synthetic */ void nf(GameEntrancePresenter r0, String r1) {
        r0.zf(r1);
    }

    public static final /* synthetic */ void pf(GameEntrancePresenter r0, long r1) {
        r0.Bf(r1);
    }

    private final v0.b rf() {
        v0.b r0 = this.l;
        if (r0 == null) goto L6;
        Intrinsics.e(r0);
        return r0;
    L6:
        b r1 = new b(this);
        this.l = r1;
        return r1;
    }

    private final void sf(BaseImMsg r9) {
        if ((r9 instanceof ChallengeResultMsg) == false) goto L5;
        yf((ChallengeResultMsg) r9);
        com.yy.base.logger.m.l("ChallengePresenter", "onReceiveMsg challenge result", new Object[0]);
        return;
    L5:
        String r3 = null;
        if ((r9 instanceof GameChallengeMsg) == false) goto L12;
        GameChallengeMsg r10 = (GameChallengeMsg) r9;
        if (r10.getSponsorUid() != com.yy.appbase.account.b.n()) goto L10;
        this.o = r10.getTeamId();
    L10:
        zf(null);
        com.yy.base.logger.m.l("ChallengePresenter", "onReceiveMsg challenge msg", new Object[0]);
        return;
    L12:
        if ((r9 instanceof GameLobbyMatchMsg) == false) goto L25;
        String r11 = ((GameLobbyMatchMsg) r9).getGid();
        c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L18;
        com.yy.hiyo.game.service.i r1 = (com.yy.hiyo.game.service.i) r0.U(com.yy.hiyo.game.service.i.class);
        if (r1 == null) goto L18;
        GameInfo r12 = r1.getGameInfoByGid(r11);
    L19:
        if (r12 == null) goto L21;
        r3 = r12.getIconUrl();
    L21:
        zf(r3);
        return;
    L18:
        r12 = null;
        goto L19
    }

    private final void tf(String r3, SVGADynamicEntity r4) {
        ImageData.a r5 = com.yy.base.imageloader.g.t0(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), r3, new d(r4));
        int r6 = com.yy.appbase.f.e;
        r5.y(r6, r6).u(DecodeFormat.PREFER_ARGB_8888).C(new com.bumptech.glide.load.resource.bitmap.e[]{new com.yy.base.imageloader.transform.b()}).m();
    }

    private final void vf() {
        r.o().B(this.q);
    }

    private final void wf() {
        if (this.n == true) goto L6;
        com.yy.base.logger.m.l("GameEntrancePresenter", "requestAllTeamNum false return!", new Object[0]);
        return;
    L6:
        com.yy.base.logger.m.l("GameEntrancePresenter", "requestAllTeamNum", new Object[0]);
        GetChannelTeamNumReq r0 = new GetChannelTeamNumReq.Builder().cid(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getChannel().e()).build();
        r.o().N(e(), r0, new f(this));
    }

    private final void xf() {
        if (this.n == true) goto L6;
        com.yy.base.logger.m.l("GameEntrancePresenter", "showEntrance false return!", new Object[0]);
        return;
    L6:
        Group r0 = this.m;
        if (r0 != null) goto L9;
    L11:
        boolean r1 = false;
    L12:
        if (r1 == false) goto L18;
        Group r2 = this.m;
        if (r2 == null) goto L19;
        r2.setVisibility(0);
        return;
    L19:
        return;
    L18:
        return;
    L9:
        if (r0.getVisibility() != 8) goto L11;
        r1 = true;
        goto L12
    }

    private final void zf(String r5) {
        com.yy.base.logger.m.l("GameEntrancePresenter", "startSvga", new Object[0]);
        if (this.n == true) goto L6;
        com.yy.base.logger.m.l("GameEntrancePresenter", "startSvga false return!", new Object[0]);
        return;
    L6:
        xf();
        DyResLoader r0 = DyResLoader.a;
        SVGAImageView r1 = this.h;
        com.yy.hiyo.dyres.inner.d r2 = x2.j;
        Intrinsics.checkNotNullExpressionValue(r2, "game_entrance");
        r0.k(r1, r2, new g(r5, this));
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        vf();
        return;
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable y r4) {
        if (r4 != null) goto L5;
    L7:
        boolean r5 = false;
    L8:
        if (r5 == false) goto L13;
        boolean r6 = com.yy.base.utils.network.g.N(com.yy.base.g.b);
        com.yy.base.logger.m.l("GameEntrancePresenter", "notify " + r6, new Object[0]);
        if (r6 == false) goto L14;
        wf();
        return;
    L14:
        return;
    L13:
        return;
    L5:
        if (r4.a != com.yy.appbase.notify.a.v) goto L7;
        r5 = true;
        goto L8
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        SVGAImageView r0 = this.h;
        if (r0 == null) goto L5;
        r0.I();
    L5:
        Af();
        e0 r1 = getChannel();
        if (r1 == null) goto L11;
        v0 r2 = r1.u3();
        if (r2 == null) goto L12;
        r2.Fc(rf());
        return;
    L12:
        return;
    }

    public final boolean qf() {
        return this.n;
    }

    public final void uf(@Nullable BaseImMsg r1) {
        sf(r1);
    }

    public final void yf(@NotNull ChallengeResultMsg r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        if (this.n == true) goto L6;
        com.yy.base.logger.m.l("GameEntrancePresenter", "startAnim false return!", new Object[0]);
        return;
    L6:
        AbsChannelWindow r0 = ef();
        com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.ui.c r1 = null;
        if (r0 == null) goto L9;
        ViewGroup r2 = r0.getBaseLayer();
    L10:
        com.yy.hiyo.channel.cbase.context.c r3 = (com.yy.hiyo.channel.cbase.context.c) getMvpContext();
        if (r3 == null) goto L40;
        FragmentActivity r4 = r3.getContext();
        if (r4 != null) goto L15;
        return;
    L15:
        if (this.k != null) goto L23;
        this.k = new YYFrameLayout(r4);
        FrameLayout.LayoutParams r6 = new FrameLayout.LayoutParams(-1, -1);
        FrameLayout r7 = this.k;
        if (r7 == null) goto L20;
        r7.setLayoutParams(r6);
    L20:
        if (r2 == null) goto L23;
        r2.addView(this.k);
    L23:
        if (this.j != null) goto L36;
        com.yy.hiyo.channel.cbase.context.c r8 = (com.yy.hiyo.channel.cbase.context.c) getMvpContext();
        if (r8 == null) goto L29;
        FragmentActivity r9 = r8.getContext();
        if (r9 == null) goto L29;
        Intrinsics.checkNotNullExpressionValue(r9, "it");
        r1 = new com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.ui.c(r9);
    L29:
        this.j = r1;
        if (r1 == null) goto L33;
        r1.setVisibility(8);
    L33:
        FrameLayout r10 = this.k;
        if (r10 == null) goto L36;
        r10.addView(this.j);
    L36:
        com.yy.hiyo.channel.component.textgroup.gameplay.tabchallenge.ui.c r11 = this.j;
        if (r11 == null) goto L42;
        r11.r3(r5);
        return;
    L42:
        return;
    L40:
        return;
    L9:
        r2 = null;
        goto L10
    }
}
