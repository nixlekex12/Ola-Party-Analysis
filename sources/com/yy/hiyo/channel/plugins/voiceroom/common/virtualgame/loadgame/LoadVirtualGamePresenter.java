package com.yy.hiyo.channel.plugins.voiceroom.common.virtualgame.loadgame;

import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.o;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.bean.Party3dData;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.module.game.IGamePlayPresenter;
import com.yy.hiyo.channel.component.virtualretry.VirtualRetryPresenter;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.channelgame.IRoomGameListCallback;
import com.yy.hiyo.game.base.gamemode.GameMvp;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.callback.n;
import com.yy.hiyo.mvp.base.h;
import com.yy.mediaservice.x;
import com.yy.weight.YYPlaceHolderView;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.theme3d.GetThemesRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public abstract class LoadVirtualGamePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e {

    @NotNull
    public static final a p = null;

    @Nullable
    private com.yy.hiyo.channel.plugins.voiceroom.common.virtualgame.loadgame.b h;

    @Nullable
    private YYImageView i;

    @Nullable
    private GameMvp.IPresenter j;

    @NotNull
    private final com.yy.base.event.kvo.helper.a k;

    @Nullable
    private com.yy.hiyo.channel.guide.callback.c l;
    private boolean m;

    @Nullable
    private com.yy.appbase.permission.helper.a n;

    @NotNull
    private e o;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements n {
        final /* synthetic */ int a;
        final /* synthetic */ com.yy.base.callback.a<Boolean> b;

        b(int r1, com.yy.base.callback.a<Boolean> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.game.service.callback.n
        public void onLeave() {
            m.l("LoadVirtualGamePresenter", "exitGame success, handle mini or exit channel leaveCode:" + this.a, new Object[0]);
            this.b.onResponse(Boolean.TRUE);
        }
    }

    public static final class c implements com.yy.hiyo.channel.guide.composequeue.b {
        final /* synthetic */ LoadVirtualGamePresenter a;

        c(LoadVirtualGamePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.guide.composequeue.b
        public long a() {
            return 0;
        }

        @Override // com.yy.hiyo.channel.cbase.guide.queue.b
        public void b(@NotNull com.yy.hiyo.channel.cbase.guide.queue.a r2) {
            Intrinsics.checkNotNullParameter(r2, "task");
            LoadVirtualGamePresenter.mf(this.a);
        }

        @Override // com.yy.hiyo.channel.guide.composequeue.b
        public void c() {
        }

        @Override // com.yy.hiyo.channel.guide.composequeue.b
        @NotNull
        public String getId() {
            return com.yy.hiyo.channel.guide.manager.c.a.h();
        }
    }

    public static final class d implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ LoadVirtualGamePresenter a;

        d(LoadVirtualGamePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            com.yy.hiyo.channel.guide.callback.c r3 = LoadVirtualGamePresenter.kf(this.a);
            if (r3 == null) goto L5;
            r3.b();
        L5:
            LoadVirtualGamePresenter.nf(this.a, null);
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            com.yy.hiyo.channel.guide.callback.c r3 = LoadVirtualGamePresenter.kf(this.a);
            if (r3 == null) goto L5;
            r3.b();
        L5:
            LoadVirtualGamePresenter.nf(this.a, null);
        }
    }

    public static final class e implements com.yy.hiyo.channel.component.virtualretry.a {
        final /* synthetic */ LoadVirtualGamePresenter a;

        e(LoadVirtualGamePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.virtualretry.a
        public void a() {
            this.a.Ff(2, "");
            m.l("VirtualRetryPresenter", "onRetryClick", new Object[0]);
            ((VirtualRetryPresenter) this.a.getPresenter(VirtualRetryPresenter.class)).tf(false);
        }
    }

    @SourceDebugExtension
    public static final class f implements IRoomGameListCallback {
        final /* synthetic */ Ref$ObjectRef<GameInfo> a;
        final /* synthetic */ LoadVirtualGamePresenter b;
        final /* synthetic */ int c;
        final /* synthetic */ String d;

        @SourceDebugExtension
        public static final class a implements com.yy.appbase.callback.b<GetThemesRes> {
            final /* synthetic */ Ref$ObjectRef<GameInfo> a;
            final /* synthetic */ LoadVirtualGamePresenter b;
            final /* synthetic */ int c;
            final /* synthetic */ String d;

            a(Ref$ObjectRef<GameInfo> r1, LoadVirtualGamePresenter r2, int r3, String r4) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // com.yy.appbase.callback.b
            public /* bridge */ /* synthetic */ void O1(GetThemesRes r1, Object[] r2) {
                a(r1, r2);
            }

            @Override // com.yy.appbase.callback.b
            public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
                Intrinsics.checkNotNullParameter(r3, "ext");
                LoadVirtualGamePresenter.lf(this.b, "2");
                this.b.sf();
            }

            /* JADX WARN: Type inference failed for: r4v4, types: [T, com.yy.hiyo.game.base.bean.GameInfo] */
            public void a(@Nullable GetThemesRes r3, @NotNull Object... r4) {
                Intrinsics.checkNotNullParameter(r4, "ext");
                Ref$ObjectRef<GameInfo> r5 = this.a;
                r5.element = ((com.duowan.hago.virtualscenelist.base.c) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.c.class)).em(this.b.cf());
                GameInfo r6 = this.a.element;
                if (r6 == null) goto L5;
                LoadVirtualGamePresenter r7 = this.b;
                int r0 = this.c;
                Intrinsics.e(r6);
                r7.Gf(r0, r6, this.d);
                return;
            L5:
                LoadVirtualGamePresenter.lf(this.b, "1");
                this.b.sf();
            }
        }

        f(Ref$ObjectRef<GameInfo> r1, LoadVirtualGamePresenter r2, int r3, String r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.hiyo.game.base.channelgame.IRoomGameListCallback
        public void onSuccess(int r6) {
            ((com.duowan.hago.virtualscenelist.base.c) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.c.class)).GI(new a(this.a, this.b, this.c, this.d), "", false);
        }
    }

    static {
        p = new a(null);
    }

    public LoadVirtualGamePresenter() {
        this.k = new com.yy.base.event.kvo.helper.a(this);
        this.m = true;
        this.o = new e(this);
    }

    private final void Af(String r4) {
        i.I("virtualGame/startGame", 0, r4);
    }

    private final void Bf() {
        com.yy.hiyo.channel.guide.callback.c r0 = this.l;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == false) goto L10;
    L17:
        m.l("LoadVirtualGamePresenter", "resumeRemoteAudio return nextDialogCallback is null", new Object[0]);
        return;
    L10:
        if (getChannel().M2().a().getLoadGameCompleted() == false) goto L17;
        if (this.n != null) goto L15;
        this.n = new d(this);
    L15:
        getChannel().D3().a6(this.n);
        return;
    L5:
        if (r0.a() != true) goto L7;
        goto L7
    }

    private final void Hf() {
        m.l("LoadVirtualGamePresenter", "unBindObserver", new Object[0]);
        this.k.a();
    }

    public static /* synthetic */ void jf(LoadVirtualGamePresenter r0) {
        tf(r0);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.guide.callback.c kf(LoadVirtualGamePresenter r0) {
        return r0.l;
    }

    public static final /* synthetic */ void lf(LoadVirtualGamePresenter r0, String r1) {
        r0.Af(r1);
    }

    public static final /* synthetic */ void mf(LoadVirtualGamePresenter r0) {
        r0.Bf();
    }

    public static final /* synthetic */ void nf(LoadVirtualGamePresenter r0, com.yy.hiyo.channel.guide.callback.c r1) {
        r0.l = r1;
    }

    private final void pf() {
        m.l("LoadVirtualGamePresenter", "bindObserver", new Object[0]);
        this.k.d(getChannel().M2().a());
    }

    private static final void tf(LoadVirtualGamePresenter r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r4.isDestroyed() == true) goto L6;
        v.r().d(com.yy.appbase.a.d.g, 1, -1, r4.getChannel().e());
        return;
    }

    private final void vf(String r4, n r5, int r6) {
        m.l("LoadVirtualGamePresenter", "exitGame", new Object[0]);
        GameMvp.IPresenter r0 = this.j;
        if (r0 == null) goto L6;
        r0.exit3DGame(r4, r5, r6);
        return;
    }

    private final void zf() {
        if (this.j != null) goto L6;
        this.j = (GameMvp.IPresenter) ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getPresenter(IGamePlayPresenter.class);
        return;
    }

    public final void Cf() {
        if (this.m == false) goto L22;
        this.m = false;
        GameInfo r1 = ((com.duowan.hago.virtualscenelist.base.c) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.c.class)).em(cf());
        StringBuilder r2 = new StringBuilder();
        r2.append("setDefaultBg ");
        String r3 = null;
        if (r1 == null) goto L7;
        String r4 = r1.getBgPicUrl();
    L8:
        r2.append(r4);
        m.l("LoadVirtualGamePresenter", r2.toString(), new Object[0]);
        YYImageView r0 = this.i;
        if (r0 == null) goto L12;
        r0.setAlpha(0.5f);
    L12:
        if (r1 == null) goto L15;
        r3 = r1.getBgPicUrl();
    L15:
        if (TextUtils.isEmpty(r3) == false) goto L19;
        YYImageView r5 = this.i;
        if (r5 == null) goto L23;
        r5.setImageResource(R.drawable.bg_3d_party);
        return;
    L23:
        return;
    L19:
        if (r1 == null) goto L25;
        g.s0(this.i, r1.getBgPicUrl()).y(o.i(), o.h()).m();
        return;
    L25:
        return;
    L7:
        r4 = null;
        goto L8
    }

    protected final void Df(@Nullable YYImageView r1) {
        this.i = r1;
    }

    public final void Ef(boolean r3) {
        qf(bf());
        YYImageView r0 = this.i;
        if (r0 == null) goto L9;
        if (r3 == false) goto L7;
        int r1 = 0;
    L8:
        r0.setVisibility(r1);
        goto L9
    L7:
        r1 = 8;
    L9:
        if (r3 == false) goto L15;
        YYImageView r4 = this.i;
        if (r4 == null) goto L16;
        r4.setAlpha(1.0f);
        return;
    L16:
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [T, com.yy.hiyo.game.base.bean.GameInfo] */
    public void Ff(int r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "loadingToast");
        pf();
        com.yy.base.logger.o.b r0 = com.yy.hiyo.channel.base.utils.c.c(e());
        if (r0 == null) goto L5;
        r0.a("start3DGame", new Object[0]);
    L5:
        ((VirtualRetryPresenter) getPresenter(VirtualRetryPresenter.class)).qf();
        Ref$ObjectRef r1 = new Ref$ObjectRef();
        r1.element = ((com.duowan.hago.virtualscenelist.base.c) ServiceManagerProxy.getService(com.duowan.hago.virtualscenelist.base.c.class)).em(cf());
        m.l("LoadVirtualGamePresenter", "startGame " + r1.element, new Object[0]);
        T r2 = r1.element;
        if (r2 == 0) goto L8;
        Intrinsics.e(r2);
        Gf(r5, (GameInfo) r2, r6);
        return;
    L8:
        Ef(true);
        ((IGameService) ServiceManagerProxy.getService(IGameService.class)).Lj().requestInVoiceRoomGameList(new f(r1, this, r5, r6));
    }

    public final void Gf(int r8, @NotNull GameInfo r9, @NotNull String r10) {
        Intrinsics.checkNotNullParameter(r9, "gameInfo");
        Intrinsics.checkNotNullParameter(r10, "loadingToast");
        com.yy.hiyo.virtualmetaboltbase.d r0 = (com.yy.hiyo.virtualmetaboltbase.d) ServiceManagerProxy.getService(com.yy.hiyo.virtualmetaboltbase.d.class);
        StringBuilder r1 = new StringBuilder();
        r1.append(e());
        String r2 = r9.gid;
        if (r2 != null) goto L5;
        r2 = "";
    L5:
        r1.append(r2);
        r0.setSessionId(r1.toString());
        Ef(false);
        com.yy.hiyo.channel.plugins.voiceroom.common.virtualgame.loadgame.b r3 = this.h;
        if (r3 == null) goto L11;
        zf();
        GameMvp.IPresenter r4 = this.j;
        if (r4 == null) goto L12;
        r4.start3DGame(ef().getPanelLayer(), r3, r9, r8, r10);
        return;
    L12:
        return;
    }

    @KvoMethodAnnotation(name = "kvo_party_3d_leave_game_code", sourceClass = Party3dData.class)
    public final void handleLeaveGameCode(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "eventIntent");
        int r6 = getChannel().M2().Ue();
        m.l("LoadVirtualGamePresenter", "leaveGameCode:" + r6, new Object[0]);
        if (r6 != (-1)) goto L9;
        m.l("LoadVirtualGamePresenter", "load game error, showRetryView true", new Object[0]);
        ((VirtualRetryPresenter) getPresenter(VirtualRetryPresenter.class)).tf(true);
        com.yy.hiyo.channel.plugins.voiceroom.common.virtualgame.loadgame.b r7 = this.h;
        if (r7 == null) goto L7;
        r7.removeAllViews();
    L7:
        Af("2");
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        zf();
        pf();
        ((VirtualRetryPresenter) r2.getPresenter(VirtualRetryPresenter.class)).rf(this.o);
        this.l = ((com.yy.hiyo.channel.guide.manager.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.guide.manager.b.class)).e2(new c(this));
    }

    @KvoMethodAnnotation(name = "kvo_party_3d_in_game_completed", sourceClass = Party3dData.class)
    public final void loadGameCompleted(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "eventIntent");
        if (getChannel().M2().a().getLoadGameCompleted() == false) goto L9;
        m.l("LoadVirtualGamePresenter", "loadGameCompleted showRetryView false", new Object[0]);
        ((VirtualRetryPresenter) getPresenter(VirtualRetryPresenter.class)).tf(false);
        com.yy.mediaservice.room.a r5 = ((x) ServiceManagerProxy.getService(x.class)).Ji();
        if (r5 == null) goto L7;
        r5.L();
    L7:
        Bf();
        Af("0");
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.h = null;
        this.i = null;
        this.n = null;
        Hf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    public abstract void qf(@Nullable com.yy.hiyo.channel.cbase.c r1);

    public abstract void rf(@NotNull String r1);

    public final void sf() {
        Ef(true);
        ToastUtils.n(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), x0.k(R.string.short_tips_not_support_game_scene));
        u.X(new com.yy.hiyo.channel.plugins.voiceroom.common.virtualgame.loadgame.a(this), 2000);
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        if ((r4 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        com.yy.hiyo.channel.plugins.voiceroom.common.virtualgame.loadgame.b r0 = new com.yy.hiyo.channel.plugins.voiceroom.common.virtualgame.loadgame.b(r1);
        this.h = r0;
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.voiceroom.common.virtualgame.loadgame.VirtualGameContainer");
        ((YYPlaceHolderView) r4).c(r0);
    }

    public final void uf(@NotNull com.yy.base.callback.a<Boolean> r6, int r7) {
        Intrinsics.checkNotNullParameter(r6, "callback");
        String r0 = yf();
        rf(r0);
        GameMvp.IPresenter r1 = this.j;
        if (r1 != null) goto L6;
        m.l("LoadVirtualGamePresenter", "exitGame mGamePresenter is null, exit channel", new Object[0]);
        r6.onResponse(Boolean.TRUE);
        return;
    L6:
        boolean r4 = true;
        if (r1 != null) goto L9;
    L11:
        r4 = false;
    L12:
        if (r4 == false) goto L15;
        vf(r0, new b(r7, r6), r7);
        return;
    L15:
        ((VirtualRetryPresenter) getPresenter(VirtualRetryPresenter.class)).pf();
        m.l("LoadVirtualGamePresenter", "exitGame is not playing", new Object[0]);
        r6.onResponse(Boolean.TRUE);
        return;
    L9:
        if (r1.isGaming() != true) goto L11;
        goto L11
    }

    @Nullable
    protected final YYImageView wf() {
        return this.i;
    }

    @NotNull
    public abstract String xf();

    @NotNull
    public final String yf() {
        return e() + xf();
    }
}
