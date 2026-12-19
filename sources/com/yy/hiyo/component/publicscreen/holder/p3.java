package com.yy.hiyo.component.publicscreen.holder;

import android.view.View;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.cbase.publicscreen.msg.IndieGameMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.singlegame.indie.IndieGamePlayContext;
import com.yy.hiyo.game.base.widget.GameDownloadingView;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class p3 extends e<IndieGameMsg> {

    @NotNull
    public static final a z = null;

    @NotNull
    private final RecycleImageView s;

    @NotNull
    private final YYTextView t;

    @NotNull
    private final YYTextView u;

    @NotNull
    private final YYTextView v;

    @NotNull
    private final GameDownloadingView w;

    @NotNull
    private final YYTextView x;

    @Nullable
    private GameInfo y;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        z = new a(null);
    }

    public p3(@NotNull View r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r5, "view");
        super(r5, r6);
        View r7 = this.itemView.findViewById(R.id.iv_game_icon);
        Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.id.iv_game_icon)");
        this.s = (RecycleImageView) r7;
        View r8 = this.itemView.findViewById(R.id.tv_game_name);
        Intrinsics.checkNotNullExpressionValue(r8, "itemView.findViewById(R.id.tv_game_name)");
        this.t = (YYTextView) r8;
        View r9 = this.itemView.findViewById(R.id.tv_desc);
        Intrinsics.checkNotNullExpressionValue(r9, "itemView.findViewById(R.id.tv_desc)");
        this.u = (YYTextView) r9;
        View r10 = this.itemView.findViewById(R.id.btn_join);
        Intrinsics.checkNotNullExpressionValue(r10, "itemView.findViewById(R.id.btn_join)");
        YYTextView r11 = (YYTextView) r10;
        this.v = r11;
        View r12 = this.itemView.findViewById(R.id.downloadingView);
        Intrinsics.checkNotNullExpressionValue(r12, "itemView.findViewById(R.id.downloadingView)");
        GameDownloadingView r13 = (GameDownloadingView) r12;
        this.w = r13;
        View r0 = this.itemView.findViewById(R.id.tv_downloading);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.tv_downloading)");
        this.x = (YYTextView) r0;
        r13.setMarkBackground(-2631721);
        r13.setBgSrc(null);
        r13.setType(2);
        r13.setProgressBarWidth(com.scwang.smartrefresh.layout.util.b.b(60.0f));
        r13.setProgressBarHeight(com.scwang.smartrefresh.layout.util.b.b(15.0f));
        r13.setBorderRadius(2);
        r13.setDefaultProgressBarWidth(com.scwang.smartrefresh.layout.util.b.b(60.0f));
        r13.setPauseImgSize(com.scwang.smartrefresh.layout.util.b.b(15.0f));
        r13.setProgressBarDrawable(R.drawable.download_progress_drawable_ffc102_d7d7d7);
        r13.setPauseTextVisibility(8);
        r13.setProgressShow(true);
        r13.setDownloadViewType(2);
        r11.setOnClickListener(new m3(this));
    }

    public static /* synthetic */ void i0(p3 r0, View r1) {
        l0(r0, r1);
    }

    public static /* synthetic */ void j0(Runnable r0, GameInfo r1, com.yy.hiyo.game.service.bean.j r2) {
        r0(r0, r1, r2);
    }

    public static /* synthetic */ void k0(com.yy.hiyo.channel.cbase.publicscreen.msg.e r0, p3 r1, GameInfo r2) {
        o0(r0, r1, r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void l0(final p3 r7, View r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        final com.yy.hiyo.channel.cbase.publicscreen.msg.e r1 = ((IndieGameMsg) r7.E()).getInviteData();
        com.yy.hiyo.game.service.i r2 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
        if (r1 == null) goto L5;
        String r3 = r1.a();
    L6:
        final GameInfo r4 = r2.getGameInfoByGid(r3);
        if (r4 != null) goto L9;
        return;
    L9:
        boolean r5 = ((IGameService) ServiceManagerProxy.getService(IGameService.class)).ry(r4);
        com.yy.base.logger.m.l("GameLobbyMatchHolder", "click game inviteData:" + r1 + ", gInfo:" + r4 + ", gameVaild:" + r5, new Object[0]);
        if (r5 == true) goto L15;
        ((IndieGameMsg) r7.E()).setHasClickGame(true);
        r7.w.setGameInfo(r4);
        if (r7.w.isDownloading() == true) goto L20;
        com.yy.weight.extensions.k.Y(r7.w);
        com.yy.weight.extensions.k.E(r7.v);
        r7.y = r4;
        r7.q.e("GameDownloadInfo", r4.downloadInfo);
        ((IGameService) ServiceManagerProxy.getService(IGameService.class)).Wf(r4, GameDownloadInfo.DownloadType.no_pause);
        return;
    L20:
        return;
    L15:
        com.yy.weight.extensions.k.Y(r7.v);
        r7.w.setGameInfo(r4);
        final Runnable r0 = new n3(r1, r7, r4);
        if (((com.yy.hiyo.game.service.f) ServiceManagerProxy.getService(com.yy.hiyo.game.service.f.class)).isPlaying() == false) goto L18;
        ((com.yy.hiyo.game.service.f) ServiceManagerProxy.getService(com.yy.hiyo.game.service.f.class)).eM(new o3(r0));
        return;
    L18:
        r0.run();
        return;
    L5:
        r3 = null;
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void n0(Integer r6, GameInfo r7) {
        int r0 = R.string.title_play_with_me;
        if (r6 == null) goto L11;
        if (r6.intValue() != 2) goto L11;
        com.yy.weight.extensions.k.Y(this.v);
        com.yy.weight.extensions.k.E(this.x);
        YYTextView r8 = this.v;
        int r3 = R.string.btn_enter;
    L8:
        r8.setText(r3);
        this.v.setTextColor(com.yy.base.utils.x0.b(R.color.white));
        this.v.setBackgroundResource(R.drawable.bg_yellow_24_corner);
        YYTextView r9 = this.u;
    L9:
        r9.setText(r0);
    L23:
        this.w.setGameInfo(r7);
        if (this.y == null) goto L27;
        this.q.b("GameDownloadInfo");
        this.y = null;
    L27:
        if (((IndieGameMsg) E()).getHasClickGame() == false) goto L31;
        if (r7 == null) goto L32;
        this.y = r7;
        this.q.e("GameDownloadInfo", r7.downloadInfo);
        return;
    L32:
        return;
    L31:
        return;
    L11:
        if (r6 == null) goto L17;
        if (r6.intValue() != 3) goto L17;
        com.yy.weight.extensions.k.Y(this.v);
        com.yy.weight.extensions.k.E(this.x);
        r8 = this.v;
        r3 = R.string.join;
    L17:
        if (r6 != null) goto L20;
    L22:
        com.yy.base.logger.m.d("GameLobbyMatchHolder", "handleState() error,state:" + r6, new Object[0]);
        goto L23
    L20:
        if (r6.intValue() != 1) goto L22;
        com.yy.weight.extensions.k.E(this.v);
        com.yy.weight.extensions.k.E(this.x);
        r9 = this.u;
        r0 = R.string.error_team_game_invalid;
        goto L9
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void o0(com.yy.hiyo.channel.cbase.publicscreen.msg.e r3, p3 r4, GameInfo r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "$gameInfoByGid");
        IndieGamePlayContext.Builder r0 = new IndieGamePlayContext.Builder(GameContextDef$JoinFrom.FROM_INDIE_GAME_INVITE);
        String r1 = "";
        if (r3 == null) goto L6;
        String r2 = r3.c();
        if (r2 == null) goto L6;
    L7:
        IndieGamePlayContext.Builder r6 = r0.roomId(r2);
        if (r3 == null) goto L11;
        String r7 = r3.b();
        if (r7 == null) goto L11;
    L12:
        IndieGamePlayContext r8 = r6.payload(r7).build();
        r8.addExtendValue("extend_channel_id", ((IndieGameMsg) r4.E()).getCid());
        ((com.yy.hiyo.game.service.f) ServiceManagerProxy.getService(com.yy.hiyo.game.service.f.class)).Yx(r5, r8);
        com.yy.yylite.commonbase.hiido.a r9 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "game_invite_card_click");
        String r10 = r5.gid;
        if (r10 == null) goto L16;
        r1 = r10;
    L16:
        com.yy.yylite.commonbase.hiido.i.O(r9.p("gid", r1));
        return;
    L11:
        r7 = "";
    L6:
        r2 = "";
        goto L7
    }

    private static final void r0(Runnable r0, GameInfo r1, com.yy.hiyo.game.service.bean.j r2) {
        Intrinsics.checkNotNullParameter(r0, "$enterGame");
        com.yy.hiyo.channel.base.l r3 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r3 == null) goto L7;
        com.yy.hiyo.channel.base.service.j r4 = r3.T0();
        if (r4 == null) goto L7;
        EnterParam r5 = r4.v();
    L8:
        if (r5 == null) goto L11;
        r5.forceExitGame = true;
    L11:
        com.yy.base.taskexecutor.u.X(r0, 500);
        return;
    L7:
        r5 = null;
        goto L8
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        m0((IndieGameMsg) r1, r2);
    }

    public void m0(@Nullable IndieGameMsg r9, int r10) {
        super.A(r9, r10);
        com.yy.hiyo.game.service.i r11 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
        String r0 = "";
        String r1 = null;
        if (r11 == null) goto L11;
        if (r9 == null) goto L9;
        com.yy.hiyo.channel.cbase.publicscreen.msg.e r2 = r9.getInviteData();
        if (r2 == null) goto L9;
        String r3 = r2.a();
        if (r3 == null) goto L9;
    L10:
        GameInfo r12 = r11.getGameInfoByGid(r3);
    L12:
        RecycleImageView r4 = this.s;
        if (r12 == null) goto L15;
        String r5 = r12.getIconUrl();
    L16:
        if (r5 != null) goto L18;
        r5 = "";
    L18:
        com.yy.base.imageloader.g.R(r4, r5, R.drawable.icon_game_default);
        YYTextView r6 = this.t;
        if (r12 == null) goto L23;
        String r7 = r12.getGname();
        if (r7 == null) goto L23;
        r0 = r7;
    L23:
        r6.setText(r0);
        this.w.setGameInfo(r12);
        long r8 = com.yy.hiyo.component.publicscreen.j.r0();
        if (r9 == null) goto L26;
        long r13 = r9.getTs();
    L27:
        int r14 = 1;
        if ((r8 - (r13 * ((long) 1000))) >= 1200000) goto L45;
        com.yy.hiyo.game.service.f r15 = (com.yy.hiyo.game.service.f) ServiceManagerProxy.getService(com.yy.hiyo.game.service.f.class);
        boolean r16 = false;
        if (r15 == null) goto L39;
        if (r9 == null) goto L37;
        com.yy.hiyo.channel.cbase.publicscreen.msg.e r17 = r9.getInviteData();
        if (r17 == null) goto L37;
        r1 = r17.c();
    L37:
        if (r15.ab(r1) != true) goto L39;
        r16 = true;
    L39:
        if (r16 == true) goto L45;
        if (this.i == false) goto L44;
        r14 = 2;
        goto L45
    L44:
        r14 = 3;
    L45:
        n0(Integer.valueOf(r14), r12);
        return;
    L26:
        r13 = 0;
        goto L27
    L15:
        r5 = null;
    L9:
        r3 = "";
        goto L10
    L11:
        r12 = null;
        goto L12
    }

    @KvoMethodAnnotation(name = "state", sourceClass = GameDownloadInfo.class, thread = 1)
    public final void onDownloadStateChanged(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        if (r3.o() != GameDownloadInfo.DownloadState.download_start) goto L6;
        com.yy.weight.extensions.k.Y(this.w);
        this.w.setProgressShow(true);
        com.yy.weight.extensions.k.J(this.v);
        return;
    L6:
        if (r3.o() != GameDownloadInfo.DownloadState.download_finish) goto L10;
        com.yy.weight.extensions.k.E(this.w);
        com.yy.weight.extensions.k.Y(this.v);
        return;
    }
}
