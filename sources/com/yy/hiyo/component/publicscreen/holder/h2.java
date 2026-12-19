package com.yy.hiyo.component.publicscreen.holder;

import android.os.Message;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameLobbyMatchMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.widget.GameDownloadingView;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class h2 extends e<GameLobbyMatchMsg> {

    @NotNull
    public static final a N = null;

    @Nullable
    private Integer A;

    @Nullable
    private GameInfo B;
    private long C;
    private long D;

    @NotNull
    private CircleImageView E;

    @NotNull
    private CircleImageView F;

    @NotNull
    private RecycleImageView G;

    @NotNull
    private YYFrameLayout H;

    @NotNull
    private YYFrameLayout I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @NotNull
    private YYLinearLayout f962J;
    private YYTextView K;
    private View L;

    @Nullable
    private Integer M;

    @NotNull
    private final RecycleImageView s;

    @NotNull
    private final YYTextView t;

    @NotNull
    private final YYTextView u;

    @NotNull
    private final YYTextView v;

    @Nullable
    private final YYTextView w;

    @NotNull
    private final GameDownloadingView x;

    @NotNull
    private final YYTextView y;

    @NotNull
    private final ConstraintLayout z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        N = new a(null);
    }

    public h2(@NotNull View r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r5, "itemView");
        super(r5, r6);
        View r7 = r5.findViewById(R.id.iv_game_icon);
        Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.id.iv_game_icon)");
        this.s = (RecycleImageView) r7;
        View r8 = r5.findViewById(R.id.tv_game_name);
        Intrinsics.checkNotNullExpressionValue(r8, "itemView.findViewById(R.id.tv_game_name)");
        this.t = (YYTextView) r8;
        View r9 = r5.findViewById(R.id.tv_desc);
        Intrinsics.checkNotNullExpressionValue(r9, "itemView.findViewById(R.id.tv_desc)");
        this.u = (YYTextView) r9;
        View r10 = r5.findViewById(R.id.btn_join);
        Intrinsics.checkNotNullExpressionValue(r10, "itemView.findViewById(R.id.btn_join)");
        this.v = (YYTextView) r10;
        this.w = (YYTextView) r5.findViewById(R.id.btn_match);
        View r11 = r5.findViewById(R.id.downloadingView);
        Intrinsics.checkNotNullExpressionValue(r11, "itemView.findViewById(R.id.downloadingView)");
        GameDownloadingView r12 = (GameDownloadingView) r11;
        this.x = r12;
        View r0 = r5.findViewById(R.id.tv_downloading);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.tv_downloading)");
        this.y = (YYTextView) r0;
        View r1 = r5.findViewById(R.id.root_view);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.root_view)");
        this.z = (ConstraintLayout) r1;
        View r2 = r5.findViewById(R.id.cv_player_self);
        Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.cv_player_self)");
        this.E = (CircleImageView) r2;
        View r3 = r5.findViewById(R.id.cv_player_other);
        Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById(R.id.cv_player_other)");
        this.F = (CircleImageView) r3;
        View r4 = r5.findViewById(R.id.iv_vs);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.iv_vs)");
        this.G = (RecycleImageView) r4;
        View r13 = r5.findViewById(R.id.fl_player_self);
        Intrinsics.checkNotNullExpressionValue(r13, "itemView.findViewById(R.id.fl_player_self)");
        this.H = (YYFrameLayout) r13;
        View r14 = r5.findViewById(R.id.fl_player_other);
        Intrinsics.checkNotNullExpressionValue(r14, "itemView.findViewById(R.id.fl_player_other)");
        this.I = (YYFrameLayout) r14;
        View r15 = r5.findViewById(R.id.ll_player_multi_header);
        Intrinsics.checkNotNullExpressionValue(r15, "itemView.findViewById(R.id.ll_player_multi_header)");
        this.f962J = (YYLinearLayout) r15;
        this.K = (YYTextView) r5.findViewById(R.id.tv_win_count);
        this.L = r5.findViewById(R.id.bg_content);
        this.M = 1;
        r12.setMarkBackground(-2631721);
        r12.setBgSrc(null);
        r12.setType(2);
        r12.setProgressBarWidth(com.yy.base.utils.w0.d(60.0f));
        r12.setProgressBarHeight(com.yy.base.utils.w0.d(15.0f));
        r12.setBorderRadius(2);
        r12.setDefaultProgressBarWidth(com.yy.base.utils.w0.d(60.0f));
        r12.setPauseImgSize(com.yy.base.utils.w0.d(15.0f));
        r12.setProgressBarDrawable(R.drawable.download_progress_drawable_ffc102_d7d7d7);
        r12.setPauseTextVisibility(8);
        r12.setProgressShow(true);
        r12.setDownloadViewType(2);
    }

    public static /* synthetic */ void i0(h2 r0, View r1) {
        m0(r0, r1);
    }

    public static /* synthetic */ void j0(h2 r0, View r1) {
        n0(r0, r1);
    }

    private final void k0() {
        GameInfo r0 = this.B;
        if (r0 == null) goto L8;
        GameDownloadInfo r1 = r0.downloadInfo;
        if (r1 == null) goto L9;
        this.q.e("GameDownloadInfo", r1);
        this.x.setGameInfo(this.B);
        return;
    L9:
        return;
    }

    private static final void m0(h2 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.r0() == false) goto L5;
        return;
    L5:
        Integer r4 = r2.A;
        if (r4 != null) goto L9;
    L11:
        Message r5 = Message.obtain();
        Integer r1 = r2.M;
        if (r1 != null) goto L15;
    L17:
        int r0 = -1;
    L18:
        r5.what = r0;
        r5.obj = r2.E();
        Intrinsics.checkNotNullExpressionValue(r5, "with(Message.obtain()) {…   this\n                }");
        com.yy.hiyo.component.publicscreen.callback.e r6 = r2.d;
        if (r6 == null) goto L22;
        r6.b(r5);
        return;
    L22:
        return;
    L15:
        if (1 != r1.intValue()) goto L17;
        r0 = com.yy.hiyo.channel.base.bean.a.C;
        goto L18
    L9:
        if (r4.intValue() != 3) goto L11;
    }

    private static final void n0(h2 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.r0() == false) goto L5;
        return;
    L5:
        Integer r4 = r2.A;
        if (r4 != null) goto L9;
    L11:
        Message r5 = Message.obtain();
        Integer r0 = r2.A;
        if (r0 != null) goto L15;
    L17:
        int r1 = com.yy.hiyo.channel.base.bean.a.B;
    L18:
        r5.what = r1;
        r5.obj = r2.E();
        Intrinsics.checkNotNullExpressionValue(r5, "with(Message.obtain()) {…   this\n                }");
        com.yy.hiyo.component.publicscreen.callback.e r6 = r2.d;
        if (r6 == null) goto L22;
        r6.b(r5);
        return;
    L22:
        return;
    L15:
        if (r0.intValue() != 1) goto L17;
        r1 = com.yy.hiyo.channel.base.bean.a.A;
        goto L18
    L9:
        if (r4.intValue() != 3) goto L11;
    }

    private final void o0(Integer r9) {
        int r1 = R.drawable.bg_yellow_24_corner;
        if (r9 == null) goto L13;
        if (r9.intValue() != 0) goto L13;
        com.yy.weight.extensions.k.E(this.v);
        YYTextView r10 = this.w;
        if (r10 == null) goto L10;
        com.yy.weight.extensions.k.E(r10);
    L10:
        com.yy.weight.extensions.k.E(this.I);
        com.yy.weight.extensions.k.E(this.H);
        com.yy.weight.extensions.k.E(this.G);
        com.yy.weight.extensions.k.E(this.f962J);
        com.yy.weight.extensions.k.E(this.x);
        com.yy.weight.extensions.k.E(this.y);
        this.v.setText(R.string.join);
        YYTextView r11 = this.v;
        int r2 = com.yy.base.utils.x0.b(R.color.white);
    L11:
        r11.setTextColor(r2);
        this.v.setBackgroundResource(r1);
        this.u.setText(R.string.tips_group_game_invite_invalid);
        return;
    L13:
        if (r9 == null) goto L28;
        if (r9.intValue() != 1) goto L28;
        Integer r12 = this.A;
        if (r12 != null) goto L21;
    L23:
        com.yy.weight.extensions.k.Y(this.v);
        YYTextView r13 = this.w;
        if (r13 == null) goto L26;
        com.yy.weight.extensions.k.E(r13);
    L26:
        com.yy.weight.extensions.k.E(this.I);
        com.yy.weight.extensions.k.E(this.H);
        com.yy.weight.extensions.k.E(this.G);
        com.yy.weight.extensions.k.E(this.f962J);
        com.yy.weight.extensions.k.E(this.x);
        com.yy.weight.extensions.k.E(this.y);
        this.v.setText(R.string.join);
        this.v.setTextColor(com.yy.base.utils.x0.b(R.color.white));
        this.v.setBackgroundResource(R.drawable.bg_yellow_24_corner);
        return;
    L21:
        if (r12.intValue() != 3) goto L23;
        return;
    L28:
        if (r9 != null) goto L31;
    L52:
        r1 = R.drawable.shape_appeal_bg_disable;
        r2 = -1;
        if (r9 == null) goto L62;
        if (r9.intValue() != 3) goto L62;
        com.yy.weight.extensions.k.E(this.v);
        YYTextView r14 = this.w;
        if (r14 == null) goto L60;
        com.yy.weight.extensions.k.E(r14);
    L60:
        com.yy.weight.extensions.k.E(this.I);
        com.yy.weight.extensions.k.E(this.H);
        com.yy.weight.extensions.k.E(this.f962J);
        com.yy.weight.extensions.k.E(this.G);
        com.yy.weight.extensions.k.E(this.x);
        com.yy.weight.extensions.k.E(this.y);
        this.v.setClickable(false);
        this.v.setText(R.string.btn_invalid);
        r11 = this.v;
    L62:
        if (r9 == null) goto L78;
        if (r9.intValue() != 4) goto L78;
        com.yy.weight.extensions.k.E(this.v);
        YYTextView r15 = this.w;
        if (r15 == null) goto L69;
        com.yy.weight.extensions.k.E(r15);
    L69:
        com.yy.weight.extensions.k.E(this.f962J);
        Integer r16 = this.M;
        if (r16 != null) goto L73;
    L75:
        com.yy.weight.extensions.k.Y(this.G);
        com.yy.weight.extensions.k.E(this.x);
        com.yy.weight.extensions.k.E(this.y);
        this.v.setClickable(false);
        this.v.setText(R.string.btn_invalid);
        this.v.setTextColor(-1);
        this.v.setBackgroundResource(R.drawable.shape_appeal_bg_disable);
        YYTextView r17 = this.u;
        int r0 = R.string.short_tips_gameing;
    L76:
        r17.setText(com.yy.base.utils.x0.k(r0));
        return;
    L73:
        if (r16.intValue() != 1) goto L75;
        com.yy.weight.extensions.k.Y(this.I);
        com.yy.weight.extensions.k.Y(this.H);
    L78:
        if (r9 != null) goto L81;
    L92:
        com.yy.base.logger.m.d("GameLobbyMatchHolder", "handleState() error,state:" + r9, new Object[0]);
        return;
    L81:
        if (r9.intValue() != 5) goto L92;
        com.yy.weight.extensions.k.E(this.v);
        YYTextView r18 = this.w;
        if (r18 == null) goto L85;
        com.yy.weight.extensions.k.E(r18);
    L85:
        com.yy.weight.extensions.k.E(this.f962J);
        Integer r19 = this.M;
        if (r19 != null) goto L89;
    L91:
        com.yy.weight.extensions.k.Y(this.G);
        com.yy.weight.extensions.k.E(this.x);
        com.yy.weight.extensions.k.E(this.y);
        this.v.setClickable(false);
        this.v.setText(R.string.btn_invalid);
        this.v.setTextColor(-1);
        this.v.setBackgroundResource(R.drawable.shape_appeal_bg_disable);
        r17 = this.u;
        r0 = R.string.short_tips_game_over;
        goto L76
    L89:
        if (r19.intValue() != 1) goto L91;
        com.yy.weight.extensions.k.Y(this.I);
        com.yy.weight.extensions.k.Y(this.H);
        com.yy.weight.extensions.k.E(this.f962J);
        goto L91
    L31:
        if (r9.intValue() != 2) goto L52;
        Integer r20 = this.A;
        if (r20 != null) goto L36;
    L38:
        com.yy.weight.extensions.k.Y(this.v);
        if (this.i == false) goto L48;
        Integer r21 = this.M;
        if (r21 == null) goto L48;
        if (1 != r21.intValue()) goto L48;
        YYTextView r22 = this.w;
        if (r22 == null) goto L51;
        com.yy.weight.extensions.k.Y(r22);
    L51:
        com.yy.weight.extensions.k.E(this.f962J);
        com.yy.weight.extensions.k.E(this.I);
        com.yy.weight.extensions.k.E(this.H);
        com.yy.weight.extensions.k.E(this.G);
        com.yy.weight.extensions.k.E(this.x);
        com.yy.weight.extensions.k.E(this.y);
        this.v.setText(R.string.btn_quit);
        this.v.setTextColor(com.yy.base.utils.x0.b(R.color.color_ffc102));
        this.v.setBackgroundResource(R.drawable.bg_ffc102_stroke_corner);
        return;
    L48:
        YYTextView r23 = this.w;
        if (r23 == null) goto L51;
        com.yy.weight.extensions.k.E(r23);
        goto L51
    L36:
        if (r20.intValue() != 3) goto L38;
    }

    private final boolean r0() {
        long r0 = System.currentTimeMillis();
        if ((r0 - this.D) < 800) goto L5;
        boolean r2 = false;
    L6:
        this.D = r0;
        return r2;
    L5:
        r2 = true;
        goto L6
    }

    private final void s0() {
        long r0 = this.C;
        long r2 = com.yy.appbase.account.b.n();
        ConstraintLayout r1 = this.z;
        if (r0 != r2) goto L5;
        int r3 = R.drawable.bg_game_lobby_match_msg_my;
    L6:
        r1.setBackgroundResource(r3);
        return;
    L5:
        r3 = R.drawable.bg_game_lobby_match_msg;
        goto L6
    }

    private final void t0(GameLobbyMatchMsg r5) {
        if (r5.getWinCount() <= 0) goto L5;
        this.K.setText(com.yy.base.utils.x0.l(R.string.game_match_win_count_title, new Object[]{Integer.valueOf(r5.getWinCount())}));
        this.K.setVisibility(0);
        this.L.setVisibility(0);
        return;
    L5:
        this.K.setVisibility(8);
        this.L.setVisibility(8);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        l0((GameLobbyMatchMsg) r1, r2);
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    @NotNull
    protected View[] F() {
        View r1 = this.itemView;
        Intrinsics.checkNotNullExpressionValue(r1, "itemView");
        return new View[]{r1};
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.e, com.yy.hiyo.component.publicscreen.holder.d
    public void destroy() {
        super.destroy();
        this.q.a();
    }

    public void l0(@Nullable GameLobbyMatchMsg r5, int r6) {
        super.A(r5, r6);
        if (r5 == null) goto L20;
        com.yy.appbase.service.c0 r1 = ServiceManagerProxy.d();
        Integer r2 = null;
        if (r1 == null) goto L9;
        com.yy.hiyo.game.service.i r3 = (com.yy.hiyo.game.service.i) r1.U(com.yy.hiyo.game.service.i.class);
        if (r3 == null) goto L9;
        GameInfo r4 = r3.getGameInfoByGid(r5.getGid());
    L10:
        if (r4 == null) goto L12;
        r2 = Integer.valueOf(r4.getGameMode());
    L12:
        this.M = r2;
        this.u.setText(r5.getDesc());
        this.A = Integer.valueOf(r5.getMatchState());
        this.C = r5.getOwnerUid();
        o0(Integer.valueOf(r5.getMatchState()));
        if (r4 == null) goto L15;
        this.B = r4;
        com.yy.base.imageloader.g.Q(this.s, r4.getIconUrl());
        this.t.setText(r4.getGname());
        k0();
    L16:
        YYTextView r7 = this.w;
        if (r7 == null) goto L19;
        r7.setOnClickListener(new f2(this));
    L19:
        this.v.setOnClickListener(new g2(this));
        this.q.e(RemoteMessageConst.MessageBody.MSG, r5);
        t0(r5);
        s0();
        return;
    L15:
        com.yy.base.logger.m.d("GameLobbyMatchHolder", "gameInfo is invalid,gid:" + r5.getGid(), new Object[0]);
    L9:
        r4 = null;
        goto L10
    L20:
        com.yy.base.logger.m.d("GameLobbyMatchHolder", "GameLobbyMatchMsg is null", new Object[0]);
    }

    @KvoMethodAnnotation(name = "state", sourceClass = GameDownloadInfo.class, thread = 1)
    public final void onDownloadStateChanged(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        if (r3.o() != GameDownloadInfo.DownloadState.download_start) goto L6;
        com.yy.weight.extensions.k.Y(this.x);
        com.yy.weight.extensions.k.Y(this.y);
        com.yy.weight.extensions.k.E(this.v);
        com.yy.weight.extensions.k.E(this.F);
        com.yy.weight.extensions.k.E(this.E);
        com.yy.weight.extensions.k.E(this.G);
        return;
    L6:
        if (r3.o() != GameDownloadInfo.DownloadState.download_finish) goto L10;
        o0(this.A);
        return;
    }

    @KvoMethodAnnotation(name = "matchState", sourceClass = GameLobbyMatchMsg.class, thread = 1)
    public final void onStateChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        Integer r3 = (Integer) r2.o();
        this.A = r3;
        o0(r3);
        s0();
    }

    @KvoMethodAnnotation(name = "matchUserList", sourceClass = GameLobbyMatchMsg.class, thread = 1)
    public final void onUserHeaderChange(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        Integer r0 = this.M;
        if (r0 != null) goto L6;
        return;
    L6:
        if (r0.intValue() == 1) goto L8;
        return;
    L8:
        ArrayList r5 = (ArrayList) r4.o();
        if (r5 != null) goto L11;
        return;
    L11:
        if (r5.size() > 0) goto L13;
        return;
    L13:
        if (r5.size() <= 1) goto L15;
        this.E.setTag(((com.yy.hiyo.channel.cbase.publicscreen.a) r5.get(1)).b());
        com.yy.base.imageloader.g.Q(this.E, ((com.yy.hiyo.channel.cbase.publicscreen.a) r5.get(1)).a());
    L15:
        this.F.setTag(((com.yy.hiyo.channel.cbase.publicscreen.a) r5.get(0)).b());
        com.yy.base.imageloader.g.Q(this.F, ((com.yy.hiyo.channel.cbase.publicscreen.a) r5.get(0)).a());
    }
}
