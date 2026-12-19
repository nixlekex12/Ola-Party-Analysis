package com.yy.hiyo.component.publicscreen.holder;

import android.graphics.Color;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.GameLobbyResultMsg;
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
public final class j2 extends e<GameLobbyResultMsg> {

    @NotNull
    public static final a M = null;

    @Nullable
    private GameInfo A;
    private long B;
    private long C;

    @NotNull
    private CircleImageView D;

    @NotNull
    private CircleImageView E;

    @NotNull
    private RecycleImageView F;

    @NotNull
    private YYFrameLayout G;

    @NotNull
    private YYFrameLayout H;

    @NotNull
    private RecycleImageView I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @NotNull
    private RecycleImageView f963J;

    @NotNull
    private CircleImageView K;

    @NotNull
    private CircleImageView L;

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

    @NotNull
    private final ConstraintLayout y;

    @Nullable
    private Integer z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        M = new a(null);
    }

    public j2(@NotNull View r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "itemView");
        super(r4, r5);
        View r6 = r4.findViewById(R.id.iv_game_icon);
        Intrinsics.checkNotNullExpressionValue(r6, "itemView.findViewById(R.id.iv_game_icon)");
        this.s = (RecycleImageView) r6;
        View r7 = r4.findViewById(R.id.tv_game_name);
        Intrinsics.checkNotNullExpressionValue(r7, "itemView.findViewById(R.id.tv_game_name)");
        this.t = (YYTextView) r7;
        View r8 = r4.findViewById(R.id.tv_desc);
        Intrinsics.checkNotNullExpressionValue(r8, "itemView.findViewById(R.id.tv_desc)");
        this.u = (YYTextView) r8;
        View r9 = r4.findViewById(R.id.btn_join);
        Intrinsics.checkNotNullExpressionValue(r9, "itemView.findViewById(R.id.btn_join)");
        this.v = (YYTextView) r9;
        View r10 = r4.findViewById(R.id.downloadingView);
        Intrinsics.checkNotNullExpressionValue(r10, "itemView.findViewById(R.id.downloadingView)");
        GameDownloadingView r11 = (GameDownloadingView) r10;
        this.w = r11;
        View r0 = r4.findViewById(R.id.tv_downloading);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.tv_downloading)");
        this.x = (YYTextView) r0;
        View r1 = r4.findViewById(R.id.root_view);
        Intrinsics.checkNotNullExpressionValue(r1, "itemView.findViewById(R.id.root_view)");
        this.y = (ConstraintLayout) r1;
        View r2 = r4.findViewById(R.id.cv_player_self);
        Intrinsics.checkNotNullExpressionValue(r2, "itemView.findViewById(R.id.cv_player_self)");
        this.D = (CircleImageView) r2;
        View r3 = r4.findViewById(R.id.cv_player_other);
        Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById(R.id.cv_player_other)");
        this.E = (CircleImageView) r3;
        View r12 = r4.findViewById(R.id.iv_vs);
        Intrinsics.checkNotNullExpressionValue(r12, "itemView.findViewById(R.id.iv_vs)");
        this.F = (RecycleImageView) r12;
        View r13 = r4.findViewById(R.id.fl_player_self);
        Intrinsics.checkNotNullExpressionValue(r13, "itemView.findViewById(R.id.fl_player_self)");
        this.G = (YYFrameLayout) r13;
        View r14 = r4.findViewById(R.id.fl_player_other);
        Intrinsics.checkNotNullExpressionValue(r14, "itemView.findViewById(R.id.fl_player_other)");
        this.H = (YYFrameLayout) r14;
        View r15 = r4.findViewById(R.id.iv_player_self_winner);
        Intrinsics.checkNotNullExpressionValue(r15, "itemView.findViewById(R.id.iv_player_self_winner)");
        this.I = (RecycleImageView) r15;
        View r16 = r4.findViewById(R.id.iv_player_other_winner);
        Intrinsics.checkNotNullExpressionValue(r16, "itemView.findViewById(R.id.iv_player_other_winner)");
        this.f963J = (RecycleImageView) r16;
        View r17 = r4.findViewById(R.id.iv_player_other_bg);
        Intrinsics.checkNotNullExpressionValue(r17, "itemView.findViewById(R.id.iv_player_other_bg)");
        this.K = (CircleImageView) r17;
        View r18 = r4.findViewById(R.id.iv_player_self_bg);
        Intrinsics.checkNotNullExpressionValue(r18, "itemView.findViewById(R.id.iv_player_self_bg)");
        this.L = (CircleImageView) r18;
        r11.setMarkBackground(-2631721);
        r11.setBgSrc(null);
        r11.setType(2);
        r11.setProgressBarWidth(com.yy.base.utils.w0.d(60.0f));
        r11.setProgressBarHeight(com.yy.base.utils.w0.d(15.0f));
        r11.setBorderRadius(2);
        r11.setDefaultProgressBarWidth(com.yy.base.utils.w0.d(60.0f));
        r11.setPauseImgSize(com.yy.base.utils.w0.d(15.0f));
        r11.setProgressBarDrawable(R.drawable.download_progress_drawable_ffc102_d7d7d7);
        r11.setPauseTextVisibility(8);
        r11.setProgressShow(true);
        r11.setDownloadViewType(2);
    }

    public static /* synthetic */ void i0(j2 r0, View r1) {
        l0(r0, r1);
    }

    private final void j0() {
        GameInfo r0 = this.A;
        if (r0 == null) goto L8;
        GameDownloadInfo r1 = r0.downloadInfo;
        if (r1 == null) goto L9;
        this.q.e("GameDownloadInfo", r1);
        this.w.setGameInfo(this.A);
        return;
    L9:
        return;
    }

    private static final void l0(j2 r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.n0() == false) goto L5;
        return;
    L5:
        Integer r4 = r2.z;
        if (r4 != null) goto L9;
    L11:
        Message r5 = Message.obtain();
        Integer r0 = r2.z;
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

    private final void m0(Integer r7) {
        if (r7 == null) goto L16;
        if (r7.intValue() != 1) goto L16;
        Integer r8 = this.z;
        if (r8 != null) goto L11;
    L13:
        com.yy.weight.extensions.k.Y(this.v);
        com.yy.weight.extensions.k.E(this.H);
        com.yy.weight.extensions.k.E(this.G);
        com.yy.weight.extensions.k.E(this.F);
        com.yy.weight.extensions.k.E(this.w);
        com.yy.weight.extensions.k.E(this.x);
        this.v.setText(R.string.join);
        this.v.setTextColor(com.yy.base.utils.x0.b(R.color.white));
        YYTextView r9 = this.v;
        int r0 = R.drawable.shape_gold_present_btn_bg;
    L14:
        r9.setBackgroundResource(r0);
        return;
    L11:
        if (r8.intValue() != 3) goto L13;
        return;
    L16:
        if (r7 == null) goto L28;
        if (r7.intValue() != 2) goto L28;
        Integer r10 = this.z;
        if (r10 != null) goto L24;
    L26:
        com.yy.weight.extensions.k.Y(this.v);
        com.yy.weight.extensions.k.E(this.H);
        com.yy.weight.extensions.k.E(this.G);
        com.yy.weight.extensions.k.E(this.F);
        com.yy.weight.extensions.k.E(this.w);
        com.yy.weight.extensions.k.E(this.x);
        this.v.setText(R.string.btn_quit);
        this.v.setTextColor(com.yy.base.utils.x0.b(R.color.color_ffc102));
        r9 = this.v;
        r0 = R.drawable.bg_corner_ffc102;
        goto L14
    L24:
        if (r10.intValue() != 3) goto L26;
        return;
    L28:
        if (r7 == null) goto L34;
        if (r7.intValue() != 3) goto L34;
        com.yy.weight.extensions.k.E(this.v);
        com.yy.weight.extensions.k.Y(this.H);
        com.yy.weight.extensions.k.Y(this.G);
        com.yy.weight.extensions.k.Y(this.F);
        com.yy.weight.extensions.k.E(this.w);
        com.yy.weight.extensions.k.E(this.x);
        this.v.setClickable(false);
        this.v.setText(R.string.btn_invalid);
        this.v.setTextColor(-1);
        this.v.setBackgroundResource(R.drawable.shape_appeal_bg_disable);
        this.u.setText(R.string.tips_group_game_invite_invalid);
        return;
    L34:
        if (r7 == null) goto L41;
        if (r7.intValue() != 4) goto L41;
        com.yy.weight.extensions.k.E(this.v);
        com.yy.weight.extensions.k.Y(this.H);
        com.yy.weight.extensions.k.Y(this.G);
        com.yy.weight.extensions.k.Y(this.F);
        com.yy.weight.extensions.k.E(this.w);
        com.yy.weight.extensions.k.E(this.x);
        this.v.setClickable(false);
        this.v.setText(R.string.btn_invalid);
        this.v.setTextColor(-1);
        this.v.setBackgroundResource(R.drawable.shape_appeal_bg_disable);
        YYTextView r11 = this.u;
        int r1 = R.string.short_tips_gameing;
    L39:
        r11.setText(com.yy.base.utils.x0.k(r1));
        return;
    L41:
        if (r7 != null) goto L44;
    L46:
        com.yy.base.logger.m.d("GameLobbyMatchHolder", "handleState() error,state:" + r7, new Object[0]);
        return;
    L44:
        if (r7.intValue() != 5) goto L46;
        com.yy.weight.extensions.k.E(this.v);
        com.yy.weight.extensions.k.Y(this.H);
        com.yy.weight.extensions.k.Y(this.G);
        com.yy.weight.extensions.k.Y(this.F);
        com.yy.weight.extensions.k.E(this.w);
        com.yy.weight.extensions.k.E(this.x);
        this.v.setClickable(false);
        this.v.setText(R.string.btn_invalid);
        this.v.setTextColor(-1);
        this.v.setBackgroundResource(R.drawable.shape_appeal_bg_disable);
        r11 = this.u;
        r1 = R.string.short_tips_game_over;
        goto L39
    }

    private final boolean n0() {
        long r0 = System.currentTimeMillis();
        if ((r0 - this.C) < 800) goto L5;
        boolean r2 = false;
    L6:
        this.C = r0;
        return r2;
    L5:
        r2 = true;
        goto L6
    }

    private final void o0() {
        long r0 = this.B;
        long r2 = com.yy.appbase.account.b.n();
        ConstraintLayout r1 = this.y;
        if (r0 != r2) goto L5;
        int r3 = R.drawable.bg_game_lobby_match_msg_my;
    L6:
        r1.setBackgroundResource(r3);
        return;
    L5:
        r3 = R.drawable.bg_game_lobby_match_msg;
        goto L6
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        k0((GameLobbyResultMsg) r1, r2);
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

    public void k0(@Nullable GameLobbyResultMsg r4, int r5) {
        super.A(r4, r5);
        if (r4 == null) goto L15;
        com.yy.appbase.service.c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L9;
        com.yy.hiyo.game.service.i r2 = (com.yy.hiyo.game.service.i) r1.U(com.yy.hiyo.game.service.i.class);
        if (r2 == null) goto L9;
        GameInfo r3 = r2.getGameInfoByGid(r4.getGid());
    L10:
        this.z = Integer.valueOf(r4.getMatchState());
        m0(Integer.valueOf(r4.getMatchState()));
        if (r3 == null) goto L13;
        this.A = r3;
        com.yy.base.imageloader.g.Q(this.s, r3.getIconUrl());
        this.t.setText(r3.getGname());
        j0();
    L14:
        this.v.setOnClickListener(new i2(this));
        this.q.e(RemoteMessageConst.MessageBody.MSG, r4);
        o0();
        return;
    L13:
        com.yy.base.logger.m.d("GameLobbyMatchHolder", "gameInfo is invalid,gid:" + r4.getGid(), new Object[0]);
    L9:
        r3 = null;
        goto L10
    L15:
        com.yy.base.logger.m.d("GameLobbyMatchHolder", "GameLobbyMatchMsg is null", new Object[0]);
    }

    @KvoMethodAnnotation(name = "state", sourceClass = GameDownloadInfo.class, thread = 1)
    public final void onDownloadStateChanged(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        if (r3.i() == false) goto L6;
        return;
    L6:
        if (r3.o() != GameDownloadInfo.DownloadState.download_start) goto L9;
        com.yy.weight.extensions.k.Y(this.w);
        com.yy.weight.extensions.k.Y(this.x);
        com.yy.weight.extensions.k.E(this.v);
        com.yy.weight.extensions.k.E(this.E);
        com.yy.weight.extensions.k.E(this.D);
        com.yy.weight.extensions.k.E(this.F);
        return;
    L9:
        if (r3.o() != GameDownloadInfo.DownloadState.download_finish) goto L13;
        m0(this.z);
        return;
    }

    @KvoMethodAnnotation(name = "otherHeader", sourceClass = GameLobbyResultMsg.class, thread = 1)
    public final void onOtherHeaderChange(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        GameInfo r0 = this.A;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == true) goto L10;
        return;
    L10:
        Object r5 = r4.n("");
        Intrinsics.checkNotNullExpressionValue(r5, "event.caseNewValue(\"\")");
        CircleImageView r2 = this.E;
        com.yy.base.imageloader.g.Q(r2, (String) r5);
        return;
    L5:
        if (r0.getGameMode() != 1) goto L7;
        goto L7
    }

    @KvoMethodAnnotation(name = "selfHeader", sourceClass = GameLobbyResultMsg.class, thread = 1)
    public final void onSelfHeaderChange(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        GameInfo r0 = this.A;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == true) goto L10;
        return;
    L10:
        Object r5 = r4.n("");
        Intrinsics.checkNotNullExpressionValue(r5, "event.caseNewValue(\"\")");
        CircleImageView r2 = this.D;
        com.yy.base.imageloader.g.Q(r2, (String) r5);
        return;
    L5:
        if (r0.getGameMode() != 1) goto L7;
        goto L7
    }

    @KvoMethodAnnotation(name = "matchState", sourceClass = GameLobbyResultMsg.class, thread = 1)
    public final void onStateChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        Integer r3 = (Integer) r2.o();
        this.z = r3;
        m0(r3);
        o0();
    }

    @KvoMethodAnnotation(name = "windUidList", sourceClass = GameLobbyResultMsg.class, thread = 1)
    public final void onWindUidChange(@NotNull com.yy.base.event.kvo.b r8) {
        Intrinsics.checkNotNullParameter(r8, "event");
        GameInfo r0 = this.A;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == true) goto L10;
        return;
    L10:
        ArrayList r9 = (ArrayList) r8.o();
        if (r9 != null) goto L13;
    L19:
        com.yy.weight.extensions.k.Y(this.I);
        com.yy.weight.extensions.k.Y(this.f963J);
        com.yy.base.imageloader.g.P(this.I, R.drawable.game_lobby_pingju);
        com.yy.base.imageloader.g.P(this.f963J, R.drawable.game_lobby_pingju);
        this.D.setBorderColor(Color.parseColor("#A7C2FF"));
        this.D.setBorderWidth(com.yy.base.utils.w0.d(1.0f));
        com.yy.weight.extensions.k.Y(this.L);
        com.yy.base.imageloader.g.P(this.L, R.color.color_a7c2ff);
        ViewGroup.LayoutParams r10 = this.D.getLayoutParams();
        r10.width = com.yy.base.utils.w0.d(21.0f);
        r10.height = com.yy.base.utils.w0.d(21.0f);
        this.E.setBorderWidth(com.yy.base.utils.w0.d(0.0f));
        ViewGroup.LayoutParams r11 = this.E.getLayoutParams();
        this.E.setBorderColor(Color.parseColor("#A7C2FF"));
        this.E.setBorderWidth(com.yy.base.utils.w0.d(1.0f));
        r11.width = com.yy.base.utils.w0.d(22.0f);
        r11.height = com.yy.base.utils.w0.d(22.0f);
        com.yy.weight.extensions.k.Y(this.K);
        com.yy.base.imageloader.g.P(this.K, R.color.color_a7c2ff);
        return;
    L13:
        if (r9.size() == 0) goto L19;
        if (r9.size() <= 0) goto L21;
        com.yy.weight.extensions.k.Y(this.I);
        this.D.setBorderColor(Color.parseColor("#ffffff"));
        this.D.setBorderWidth(com.yy.base.utils.w0.d(1.0f));
        com.yy.weight.extensions.k.Y(this.L);
        com.yy.base.imageloader.g.P(this.L, R.color.color_ffc102);
        ViewGroup.LayoutParams r12 = this.D.getLayoutParams();
        r12.width = com.yy.base.utils.w0.d(21.0f);
        r12.height = com.yy.base.utils.w0.d(21.0f);
        this.E.setBorderWidth(com.yy.base.utils.w0.d(0.0f));
        ViewGroup.LayoutParams r13 = this.E.getLayoutParams();
        r13.width = com.yy.base.utils.w0.d(22.0f);
        r13.height = com.yy.base.utils.w0.d(22.0f);
        com.yy.weight.extensions.k.E(this.f963J);
        com.yy.weight.extensions.k.E(this.K);
        return;
    L21:
        return;
    L5:
        if (r0.getGameMode() != 1) goto L7;
        goto L7
    }
}
