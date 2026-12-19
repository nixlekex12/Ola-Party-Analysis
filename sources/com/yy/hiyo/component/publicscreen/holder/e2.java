package com.yy.hiyo.component.publicscreen.holder;

import android.view.View;
import android.widget.TextView;
import com.live.party.R;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.GameChannelImgMsg;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.singlegame.indie.IndieGamePlayContext;
import com.yy.hiyo.game.base.widget.GameDownloadingView;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.bean.GameContextDef$JoinFrom;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class e2 extends e<GameChannelImgMsg> {
    static final /* synthetic */ kotlin.reflect.l<Object>[] E = null;

    @NotNull
    private final GameDownloadingView A;

    @NotNull
    private final YYTextView B;

    @NotNull
    private final TextView C;

    @Nullable
    private GameInfo D;

    @NotNull
    private final com.yy.appbase.util.w s;

    @NotNull
    private final com.yy.appbase.util.w t;

    @NotNull
    private final com.yy.appbase.util.w u;

    @NotNull
    private final com.yy.appbase.util.w v;

    @NotNull
    private final RecycleImageView w;

    @NotNull
    private final YYTextView x;

    @NotNull
    private final YYTextView y;

    @NotNull
    private final YYTextView z;

    static {
        E = new kotlin.reflect.l[]{kotlin.jvm.internal.z.i(new PropertyReference1Impl(e2.class, "gameCenterService", "getGameCenterService()Lcom/yy/hiyo/game/service/IGameCenterService;", 0)), kotlin.jvm.internal.z.i(new PropertyReference1Impl(e2.class, "channelService", "getChannelService()Lcom/yy/hiyo/channel/base/IChannelCenterService;", 0)), kotlin.jvm.internal.z.i(new PropertyReference1Impl(e2.class, "gameService", "getGameService()Lcom/yy/hiyo/game/service/IGameService;", 0)), kotlin.jvm.internal.z.i(new PropertyReference1Impl(e2.class, "gameInfoService", "getGameInfoService()Lcom/yy/hiyo/game/service/IGameInfoService;", 0))};
    }

    public e2(@NotNull View r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r5, "view");
        super(r5, r6);
        this.s = new com.yy.appbase.util.w(com.yy.hiyo.game.service.f.class);
        this.t = new com.yy.appbase.util.w(com.yy.hiyo.channel.base.l.class);
        this.u = new com.yy.appbase.util.w(IGameService.class);
        this.v = new com.yy.appbase.util.w(com.yy.hiyo.game.service.i.class);
        View r7 = this.itemView.findViewById(R.id.iv_game_icon);
        Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.id.iv_game_icon)");
        this.w = (RecycleImageView) r7;
        View r8 = this.itemView.findViewById(R.id.tv_game_name);
        Intrinsics.checkNotNullExpressionValue(r8, "itemView.findViewById(R.id.tv_game_name)");
        this.x = (YYTextView) r8;
        View r9 = this.itemView.findViewById(R.id.tv_desc);
        Intrinsics.checkNotNullExpressionValue(r9, "itemView.findViewById(R.id.tv_desc)");
        this.y = (YYTextView) r9;
        View r10 = this.itemView.findViewById(R.id.btn_join);
        Intrinsics.checkNotNullExpressionValue(r10, "itemView.findViewById(R.id.btn_join)");
        YYTextView r11 = (YYTextView) r10;
        this.z = r11;
        View r12 = this.itemView.findViewById(R.id.downloadingView);
        Intrinsics.checkNotNullExpressionValue(r12, "itemView.findViewById(R.id.downloadingView)");
        GameDownloadingView r13 = (GameDownloadingView) r12;
        this.A = r13;
        View r0 = this.itemView.findViewById(R.id.tv_downloading);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.tv_downloading)");
        this.B = (YYTextView) r0;
        View r1 = this.itemView.findViewById(R.id.tv_state);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.tv_state)");
        this.C = (TextView) r1;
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
        r11.setOnClickListener(new d2(this));
    }

    public static /* synthetic */ void i0(e2 r0, View r1) {
        l0(r0, r1);
    }

    public static /* synthetic */ void j0(com.yy.hiyo.component.publicscreen.msg.a r0, e2 r1, GameInfo r2) {
        u0(r0, r1, r2);
    }

    public static /* synthetic */ void k0(e2 r0, Runnable r1, GameInfo r2, com.yy.hiyo.game.service.bean.j r3) {
        v0(r0, r1, r2, r3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void l0(e2 r5, View r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        if (r5.r0() != null) goto L6;
        return;
    L6:
        if (r5.s0() != null) goto L8;
        return;
    L8:
        com.yy.hiyo.component.publicscreen.msg.a r7 = ((GameChannelImgMsg) r5.E()).getContentData();
        if (r7 != null) goto L11;
        return;
    L11:
        com.yy.hiyo.game.service.i r0 = r5.r0();
        Intrinsics.e(r0);
        GameInfo r1 = r0.getGameInfoByGid(r7.d());
        if (r1 != null) goto L14;
        return;
    L14:
        IGameService r2 = r5.s0();
        Intrinsics.e(r2);
        boolean r3 = r2.ry(r1);
        boolean r4 = false;
        com.yy.base.logger.m.l("GameChannelImgHolder", "click game:" + r7 + ", gInfo:" + r1, new Object[0]);
        if (r3 == true) goto L22;
        r5.A.setGameInfo(r1);
        if (r5.A.isDownloading() == true) goto L23;
        com.yy.weight.extensions.k.Y(r5.A);
        com.yy.weight.extensions.k.E(r5.z);
        r5.D = r1;
        r5.q.e("GameDownloadInfo", r1.downloadInfo);
        IGameService r8 = r5.s0();
        Intrinsics.e(r8);
        r8.Wf(r1, GameDownloadInfo.DownloadType.no_pause);
        GameChannelImgMsg r9 = (GameChannelImgMsg) r5.E();
        if (r9 == null) goto L23;
        r9.setDownloading(true);
    L23:
        com.yy.hiyo.component.publicscreen.msg.a r10 = ((GameChannelImgMsg) r5.E()).getContentData();
        if (r10 != null) goto L26;
    L28:
        if (r4 == false) goto L31;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "accept_fishing_game_click").p("gameid", r1.gid));
        return;
    L31:
        return;
    L26:
        if (r10.a() != 1) goto L28;
        r4 = true;
        goto L28
    L22:
        com.yy.weight.extensions.k.Y(r5.z);
        String r11 = r1.gid;
        Intrinsics.checkNotNullExpressionValue(r11, "gameInfoByGid.gid");
        r5.t0(r11);
        goto L23
    }

    private final com.yy.hiyo.channel.base.l n0() {
        return (com.yy.hiyo.channel.base.l) this.t.a(this, E[1]);
    }

    private final com.yy.hiyo.game.service.f o0() {
        return (com.yy.hiyo.game.service.f) this.s.a(this, E[0]);
    }

    private final com.yy.hiyo.game.service.i r0() {
        return (com.yy.hiyo.game.service.i) this.v.a(this, E[3]);
    }

    private final IGameService s0() {
        return (IGameService) this.u.a(this, E[2]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void t0(String r4) {
        final com.yy.hiyo.component.publicscreen.msg.a r0 = ((GameChannelImgMsg) E()).getContentData();
        com.yy.hiyo.game.service.i r1 = r0();
        if (r1 == null) goto L19;
        final GameInfo r5 = r1.getGameInfoByGid(r4);
        if (r5 == null) goto L22;
        final Runnable r2 = new b2(r0, this, r5);
        com.yy.hiyo.game.service.f r6 = o0();
        boolean r3 = true;
        if (r6 != null) goto L10;
    L12:
        r3 = false;
    L13:
        if (r3 == false) goto L17;
        com.yy.hiyo.game.service.f r7 = o0();
        if (r7 == null) goto L20;
        r7.eM(new c2(this, r2));
        return;
    L20:
        return;
    L17:
        r2.run();
        return;
    L10:
        if (r6.isPlaying() != true) goto L12;
    L22:
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void u0(com.yy.hiyo.component.publicscreen.msg.a r3, e2 r4, GameInfo r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Intrinsics.checkNotNullParameter(r5, "$gameInfoByGid");
        IndieGamePlayContext.Builder r0 = new IndieGamePlayContext.Builder(GameContextDef$JoinFrom.FROM_GAME_INNER_MSG);
        String r1 = "";
        if (r3 == null) goto L6;
        String r2 = r3.f();
        if (r2 == null) goto L6;
    L7:
        IndieGamePlayContext.Builder r6 = r0.payload(r2);
        if (r3 == null) goto L13;
        String r7 = r3.g();
        if (r7 == null) goto L13;
        r1 = r7;
    L13:
        IndieGamePlayContext r8 = r6.roomId(r1).build();
        r8.addExtendValue("extend_channel_id", ((GameChannelImgMsg) r4.E()).getCid());
        com.yy.hiyo.game.service.f r9 = r4.o0();
        if (r9 == null) goto L17;
        r9.Yx(r5, r8);
        return;
    L17:
        return;
    L6:
        r2 = "";
        goto L7
    }

    private static final void v0(e2 r0, Runnable r1, GameInfo r2, com.yy.hiyo.game.service.bean.j r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$enterGame");
        com.yy.hiyo.channel.base.l r4 = r0.n0();
        if (r4 == null) goto L7;
        com.yy.hiyo.channel.base.service.j r5 = r4.T0();
        if (r5 == null) goto L7;
        EnterParam r6 = r5.v();
    L8:
        if (r6 == null) goto L11;
        r6.forceExitGame = true;
    L11:
        com.yy.base.taskexecutor.u.X(r1, 500);
        return;
    L7:
        r6 = null;
        goto L8
    }

    private final void w0(boolean r2) {
        if (r2 == false) goto L4;
        this.B.setVisibility(0);
        com.yy.weight.extensions.k.Y(this.A);
        this.A.setProgressShow(true);
        com.yy.weight.extensions.k.J(this.z);
    L5:
        com.yy.weight.extensions.k.E(this.C);
        return;
    L4:
        this.B.setVisibility(8);
        com.yy.weight.extensions.k.E(this.A);
        com.yy.weight.extensions.k.Y(this.z);
        goto L5
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        m0((GameChannelImgMsg) r1, r2);
    }

    public void m0(@Nullable GameChannelImgMsg r6, int r7) {
        super.A(r6, r7);
        com.yy.hiyo.game.service.i r8 = r0();
        String r0 = null;
        if (r8 == null) goto L10;
        if (r6 == null) goto L8;
        com.yy.hiyo.component.publicscreen.msg.a r1 = r6.getContentData();
        if (r1 == null) goto L8;
        String r2 = r1.d();
    L9:
        GameInfo r9 = r8.getGameInfoByGid(r2);
    L11:
        RecycleImageView r3 = this.w;
        String r4 = "";
        if (r6 == null) goto L17;
        com.yy.hiyo.component.publicscreen.msg.a r5 = r6.getContentData();
        if (r5 == null) goto L17;
        String r10 = r5.e();
        if (r10 == null) goto L17;
    L18:
        com.yy.base.imageloader.g.R(r3, r10, R.drawable.icon_game_default);
        YYTextView r11 = this.x;
        if (r6 == null) goto L25;
        com.yy.hiyo.component.publicscreen.msg.a r12 = r6.getContentData();
        if (r12 == null) goto L25;
        String r13 = r12.h();
        if (r13 == null) goto L25;
    L26:
        r11.setText(r13);
        YYTextView r14 = this.y;
        if (r6 == null) goto L33;
        com.yy.hiyo.component.publicscreen.msg.a r15 = r6.getContentData();
        if (r15 == null) goto L33;
        String r16 = r15.c();
        if (r16 == null) goto L33;
        r4 = r16;
    L33:
        r14.setText(r4);
        YYTextView r17 = this.z;
        if (r6 == null) goto L40;
        com.yy.hiyo.component.publicscreen.msg.a r18 = r6.getContentData();
        if (r18 == null) goto L40;
        String r19 = r18.b();
        if (r19 == null) goto L40;
    L41:
        r17.setText(r19);
        this.A.setGameInfo(r9);
        if (r6 != null) goto L44;
    L46:
        boolean r20 = false;
    L47:
        if (r20 == false) goto L59;
        com.yy.hiyo.component.publicscreen.msg.a r21 = r6.getContentData();
        if (r21 == null) goto L51;
        r0 = r21.g();
    L51:
        if (r0 != null) goto L53;
    L56:
        boolean r22 = true;
    L57:
        if (r22 == true) goto L59;
        this.A.setVisibility(8);
        this.B.setVisibility(8);
        this.z.setVisibility(8);
        this.C.setVisibility(0);
        this.C.setText(com.yy.base.utils.x0.k(R.string.error_team_game_invalid));
        return;
    L53:
        if (r0.length() == 0) goto L56;
        r22 = false;
    L59:
        if (r9 == null) goto L65;
        GameDownloadInfo r23 = r9.downloadInfo;
        if (r23 == null) goto L65;
        if (r23.isDownloading() != true) goto L65;
        boolean r24 = true;
    L66:
        if (r24 == false) goto L74;
        if (r6 != null) goto L69;
    L71:
        boolean r25 = false;
    L72:
        if (r25 == false) goto L74;
        this.q.e("GameDownloadInfo", r9.downloadInfo);
        w0(true);
        return;
    L69:
        if (r6.getDownloading() != true) goto L71;
        r25 = true;
    L74:
        w0(false);
        return;
    L65:
        r24 = false;
        goto L66
    L44:
        if (r6.getExpired() != true) goto L46;
        r20 = true;
    L40:
        r19 = com.yy.base.utils.x0.k(R.string.join);
    L25:
        r13 = "";
    L17:
        r10 = "";
    L8:
        r2 = null;
        goto L9
    L10:
        r9 = null;
        goto L11
    }

    /* JADX WARN: Multi-variable type inference failed */
    @KvoMethodAnnotation(name = "state", sourceClass = GameDownloadInfo.class, thread = 1)
    public final void onDownloadStateChanged(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "event");
        boolean r2 = true;
        if (r5.o() != GameDownloadInfo.DownloadState.download_start) goto L6;
        w0(true);
        com.yy.weight.extensions.k.J(this.z);
        return;
    L6:
        if (r5.o() != GameDownloadInfo.DownloadState.download_finish) goto L21;
        w0(false);
        this.q.b("GameDownloadInfo");
        GameChannelImgMsg r1 = (GameChannelImgMsg) E();
        if (r1 != null) goto L10;
    L12:
        r2 = false;
    L13:
        if (r2 == false) goto L15;
        String r6 = ((GameDownloadInfo) r5.t()).gameId;
        Intrinsics.checkNotNullExpressionValue(r6, "event.source<GameDownloadInfo>().gameId");
        t0(r6);
    L15:
        GameChannelImgMsg r7 = (GameChannelImgMsg) E();
        if (r7 == null) goto L22;
        r7.setDownloading(false);
        return;
    L22:
        return;
    L10:
        if (r1.getDownloading() != true) goto L12;
    }
}
