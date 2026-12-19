package com.yy.hiyo.channel.plugins.general.playpannel;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.u;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.BaseRoomGameContext;
import com.yy.hiyo.channel.base.bean.GroupPlayData;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.service.h1;
import com.yy.hiyo.channel.base.service.o0;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.channel.component.seat.SeatPresenter;
import com.yy.hiyo.channel.component.seat.bean.SeatItem;
import com.yy.hiyo.channel.plugins.general.seat.voiceseat.ChannelGroupVoiceSeatPresenter;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.RoundImageView;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class GroupPlayMiniPanelPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.cbase.context.e {

    @NotNull
    public static final a t = null;
    private boolean h;

    @Nullable
    private h i;

    @NotNull
    private final kotlin.j j;
    private int k;
    private int l;
    private int m;
    private int n;

    @NotNull
    private final kotlin.j o;

    @NotNull
    private final kotlin.j p;

    @NotNull
    private final kotlin.j q;

    @SuppressLint({"ClickableViewAccessibility"})
    @NotNull
    private final View.OnTouchListener r;

    @NotNull
    private final u<List<SeatItem>> s;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements t {
        final /* synthetic */ RoundImageView a;

        b(RoundImageView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r3, long r4) {
            com.yy.base.logger.m.d("GroupPlayMiniPanelPresenter", "onError " + r3 + ", " + r4, new Object[0]);
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r5) {
            Intrinsics.checkNotNullParameter(r5, "userInfo");
            com.yy.base.logger.m.l("GroupPlayMiniPanelPresenter", "onUISuccess", new Object[0]);
            com.yy.base.imageloader.g.Q(this.a, r5.get(0).avatar + x1.s(75));
        }
    }

    static {
        t = new a(null);
    }

    public GroupPlayMiniPanelPresenter() {
        this.h = true;
        this.j = kotlin.k.b(new GroupPlayMiniPanelPresenter$mBinder$2(this));
        this.o = kotlin.k.b(new GroupPlayMiniPanelPresenter$seatService$2(this));
        this.p = kotlin.k.b(new GroupPlayMiniPanelPresenter$groupPlayService$2(this));
        this.q = kotlin.k.b(new GroupPlayMiniPanelPresenter$gamePlayService$2(this));
        this.r = new d(this);
        this.s = new e(this);
    }

    private final void Af(int r4) {
        h r0 = this.i;
        View r1 = null;
        if (r0 == null) goto L7;
        View r2 = r0.getMiniRoot();
        if (r2 == null) goto L7;
        ViewGroup.LayoutParams r3 = r2.getLayoutParams();
    L9:
        if ((r3 instanceof ViewGroup.MarginLayoutParams) == false) goto L23;
        h r5 = this.i;
        if (r5 == null) goto L15;
        View r6 = r5.getMiniRoot();
        if (r6 == null) goto L15;
        ViewGroup.LayoutParams r7 = r6.getLayoutParams();
    L16:
        Intrinsics.f(r7, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams r8 = (ViewGroup.MarginLayoutParams) r7;
        r8.topMargin = r4;
        h r9 = this.i;
        if (r9 == null) goto L19;
        r1 = r9.getMiniRoot();
    L19:
        if (r1 == null) goto L24;
        r1.setLayoutParams(r8);
        return;
    L24:
        return;
    L15:
        r7 = null;
        goto L16
    L23:
        return;
    L7:
        r3 = null;
        goto L9
    }

    private final void Bf() {
        com.yy.base.logger.m.l("GroupPlayMiniPanelPresenter", "unBindObserver", new Object[0]);
        rf().a();
    }

    private final void Cf() {
        com.yy.base.logger.m.l("GroupPlayMiniPanelPresenter", "updatePanelStatus", new Object[0]);
        boolean r1 = qf().a().getMIsPannelSpread();
        List<m1> r2 = tf().Af();
        BaseRoomGameContext r3 = pf().B6();
        RoundImageView r4 = null;
        if (r3 == null) goto L5;
        Boolean r5 = Boolean.valueOf(r3.getGamePlaying());
    L7:
        if (r1 == false) goto L9;
    L156:
        h r0 = this.i;
        if (r0 == null) goto L164;
        r0.setVisibility(8);
        return;
    L164:
        return;
    L9:
        if ((!r2.isEmpty()) == true) goto L13;
        if (Intrinsics.c(r5, Boolean.TRUE) == false) goto L156;
    L13:
        if (uf() == true) goto L156;
        h r6 = this.i;
        if (r6 == null) goto L18;
        r6.setVisibility(0);
    L18:
        h r7 = this.i;
        if (r7 == null) goto L22;
        r7.post(new f(this));
    L22:
        if ((!r2.isEmpty()) == false) goto L45;
        if (Intrinsics.c(r5, Boolean.FALSE) == false) goto L45;
        h r8 = this.i;
        if (r8 == null) goto L28;
        YYTextView r9 = r8.getTipView();
    L29:
        if (r9 == null) goto L32;
        r9.setText(x0.k(R.string.mini_panel_voice));
    L32:
        h r10 = this.i;
        if (r10 == null) goto L37;
        YYTextView r11 = r10.getTipView();
        if (r11 == null) goto L37;
        r11.setTextColor(com.yy.base.utils.i.e("#00BD99"));
    L37:
        h r12 = this.i;
        if (r12 == null) goto L40;
        RecycleImageView r13 = r12.getTipIconView();
    L41:
        com.yy.base.imageloader.g.P(r13, R.drawable.ico_mini_panel_voice);
        h r14 = this.i;
        if (r14 == null) goto L64;
        r14.getTipIconView();
    L64:
        if ((!r2.isEmpty()) == true) goto L68;
        if (Intrinsics.c(r5, Boolean.TRUE) == true) goto L68;
        return;
    L68:
        if (r2.size() <= 1) goto L100;
        h r15 = this.i;
        if (r15 == null) goto L72;
        YYTextView r16 = r15.getOnlineNumView();
    L73:
        if (r16 == null) goto L76;
        r16.setVisibility(0);
    L76:
        h r17 = this.i;
        if (r17 == null) goto L79;
        RoundImageView r18 = r17.getFirstAvatarView();
    L80:
        if (r18 == null) goto L83;
        r18.setVisibility(0);
    L83:
        h r19 = this.i;
        if (r19 == null) goto L86;
        RoundImageView r20 = r19.getSecondAvatarView();
    L87:
        if (r20 == null) goto L90;
        r20.setVisibility(0);
    L90:
        long r21 = r2.get(0).b;
        h r22 = this.i;
        if (r22 == null) goto L93;
        RoundImageView r23 = r22.getFirstAvatarView();
    L94:
        xf(r21, r23);
        long r24 = r2.get(1).b;
        h r25 = this.i;
        if (r25 == null) goto L97;
        RoundImageView r26 = r25.getSecondAvatarView();
    L98:
        xf(r24, r26);
    L126:
        h r27 = this.i;
        if (r27 == null) goto L129;
        YYTextView r28 = r27.getOnlineNumView();
    L130:
        if (r28 == null) goto L134;
        r28.setText(String.valueOf(r2.size()));
    L134:
        if (r2.isEmpty() == false) goto L162;
        h r29 = this.i;
        if (r29 == null) goto L138;
        YYTextView r30 = r29.getOnlineNumView();
    L139:
        if (r30 == null) goto L142;
        r30.setVisibility(8);
    L142:
        h r31 = this.i;
        if (r31 == null) goto L145;
        RoundImageView r32 = r31.getFirstAvatarView();
    L146:
        if (r32 == null) goto L149;
        r32.setVisibility(8);
    L149:
        h r33 = this.i;
        if (r33 == null) goto L152;
        r4 = r33.getSecondAvatarView();
    L152:
        if (r4 == null) goto L163;
        r4.setVisibility(8);
        return;
    L163:
        return;
    L145:
        r32 = null;
        goto L146
    L138:
        r30 = null;
        goto L139
    L162:
        return;
    L129:
        r28 = null;
        goto L130
    L97:
        r26 = null;
        goto L98
    L93:
        r23 = null;
        goto L94
    L86:
        r20 = null;
        goto L87
    L79:
        r18 = null;
        goto L80
    L72:
        r16 = null;
        goto L73
    L100:
        if (r2.size() != 1) goto L126;
        h r34 = this.i;
        if (r34 == null) goto L104;
        YYTextView r35 = r34.getOnlineNumView();
    L105:
        if (r35 == null) goto L108;
        r35.setVisibility(0);
    L108:
        h r36 = this.i;
        if (r36 == null) goto L111;
        RoundImageView r37 = r36.getFirstAvatarView();
    L112:
        if (r37 == null) goto L115;
        r37.setVisibility(0);
    L115:
        long r38 = r2.get(0).b;
        h r39 = this.i;
        if (r39 == null) goto L118;
        RoundImageView r40 = r39.getFirstAvatarView();
    L119:
        xf(r38, r40);
        h r41 = this.i;
        if (r41 == null) goto L122;
        RoundImageView r42 = r41.getSecondAvatarView();
    L123:
        if (r42 == null) goto L126;
        r42.setVisibility(8);
        goto L126
    L122:
        r42 = null;
        goto L123
    L118:
        r40 = null;
        goto L119
    L111:
        r37 = null;
        goto L112
    L104:
        r35 = null;
        goto L105
    L40:
        r13 = null;
        goto L41
    L28:
        r9 = null;
    L45:
        if (Intrinsics.c(r5, Boolean.TRUE) == false) goto L64;
        h r43 = this.i;
        if (r43 == null) goto L49;
        YYTextView r44 = r43.getTipView();
    L50:
        if (r44 == null) goto L53;
        r44.setText(x0.k(R.string.mini_panel_game));
    L53:
        h r45 = this.i;
        if (r45 == null) goto L58;
        YYTextView r46 = r45.getTipView();
        if (r46 == null) goto L58;
        r46.setTextColor(com.yy.base.utils.i.e("#FFBA0B"));
    L58:
        h r47 = this.i;
        if (r47 == null) goto L61;
        RecycleImageView r48 = r47.getTipIconView();
    L62:
        com.yy.base.imageloader.g.P(r48, R.drawable.ico_mini_panel_game);
        goto L64
    L61:
        r48 = null;
        goto L62
    L49:
        r44 = null;
        goto L50
    L5:
        r5 = null;
        goto L7
    }

    private static final void Df(GroupPlayMiniPanelPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.zf();
    }

    public static /* synthetic */ boolean jf(GroupPlayMiniPanelPresenter r0, View r1, MotionEvent r2) {
        return vf(r0, r1, r2);
    }

    public static /* synthetic */ void kf(UserInfoKS r0, RoundImageView r1) {
        yf(r0, r1);
    }

    public static /* synthetic */ void lf(GroupPlayMiniPanelPresenter r0) {
        Df(r0);
    }

    public static /* synthetic */ void mf(GroupPlayMiniPanelPresenter r0, List r1) {
        wf(r0, r1);
    }

    private final void nf() {
        com.yy.base.logger.m.l("GroupPlayMiniPanelPresenter", "bindObserver", new Object[0]);
        rf().d(qf().a());
        rf().d(pf().B6());
    }

    private final com.yy.hiyo.channel.base.service.c pf() {
        return (com.yy.hiyo.channel.base.service.c) this.q.getValue();
    }

    private final o0 qf() {
        return (o0) this.p.getValue();
    }

    private final com.yy.base.event.kvo.helper.a rf() {
        return (com.yy.base.event.kvo.helper.a) this.j.getValue();
    }

    private final h1 tf() {
        return (h1) this.o.getValue();
    }

    private final boolean uf() {
        EnterParam r0 = getChannel().v();
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == true) goto L10;
    L14:
        return false;
    L10:
        if (getChannel().t().baseInfo.isFamily() == true) goto L14;
        if (qf().a().getMFirstCreate() == false) goto L14;
        return true;
    L5:
        if (r0.entry != 23) goto L7;
        r1 = true;
        goto L8
    }

    private static final boolean vf(GroupPlayMiniPanelPresenter r5, View r6, MotionEvent r7) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        int r0 = 0;
        if (r5.qf().a().getMIsPannelSpread() == false) goto L5;
        return false;
    L5:
        int r8 = r7.getAction() & 255;
        if (r8 == 0) goto L43;
        if (r8 != 1) goto L9;
        int r9 = ((int) r7.getRawX()) - r5.l;
        int r10 = ((int) r7.getRawY()) - r5.m;
        if (Math.abs(r9) <= ViewConfiguration.getTouchSlop()) goto L39;
    L49:
        return true;
    L39:
        if (Math.abs(r10) > ViewConfiguration.getTouchSlop()) goto L49;
        if (r5.qf().a().getMIsPannelSpread() == true) goto L49;
        r5.qf().Z(true);
        goto L49
    L9:
        if (r8 != 2) goto L49;
        int r11 = ((int) r7.getRawY()) - r5.k;
        h r2 = r5.i;
        if (r2 == null) goto L16;
        View r3 = r2.getMiniRoot();
        if (r3 == null) goto L16;
        int r4 = r3.getTop();
    L17:
        int r12 = r11 + r4;
        int r13 = w0.d(0.0f);
        h r14 = r5.i;
        if (r14 == null) goto L20;
        int r15 = r14.getMoveMaxTop();
    L22:
        if (e0.i() == false) goto L28;
        if (r13 > r12) goto L26;
        if (r12 > r15) goto L26;
        r0 = 1;
    L26:
        if (r0 == 0) goto L35;
        r5.Af(r12);
    L35:
        r5.k = (int) r7.getRawY();
        goto L49
    L28:
        if (r12 < 0) goto L35;
        if (r12 <= r15) goto L31;
        r12 = r15;
    L31:
        if (r12 < r13) goto L34;
        r13 = r12;
    L34:
        r5.Af(r13);
        goto L35
    L20:
        r15 = 0;
    L16:
        r4 = 0;
        goto L17
    L43:
        BottomPresenter r16 = (BottomPresenter) r5.getPresenter(BottomPresenter.class);
        if (r16 == null) goto L48;
        Rect r17 = r16.gg();
        if (r17 == null) goto L48;
        r0 = r17.top;
    L48:
        r5.n = r0;
        r5.k = (int) r7.getRawY();
        r5.l = (int) r7.getRawX();
        r5.m = (int) r7.getRawY();
        goto L49
    }

    private static final void wf(GroupPlayMiniPanelPresenter r0, List r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Cf();
    }

    private final void xf(long r8, final RoundImageView r10) {
        final UserInfoKS r1 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r8);
        Intrinsics.checkNotNullExpressionValue(r1, "getService(IUserInfoServ…ss.java).getUserInfo(uid)");
        if (r1.ver <= 0) goto L5;
        com.yy.base.taskexecutor.u.W(new g(r1, r10));
        return;
    L5:
        ((g0) ServiceManagerProxy.getService(g0.class)).EB(r8, new b(r10));
    }

    private static final void yf(UserInfoKS r3, RoundImageView r4) {
        Intrinsics.checkNotNullParameter(r3, "$userInfoKS");
        com.yy.base.logger.m.l("GroupPlayMiniPanelPresenter", "onUISuccess", new Object[0]);
        com.yy.base.imageloader.g.Q(r4, r3.avatar + x1.s(75));
    }

    private final void zf() {
        int r0 = 0;
        com.yy.base.logger.m.l("GroupPlayMiniPanelPresenter", "setDefaultPosition", new Object[0]);
        if (this.h == false) goto L9;
        this.h = false;
        h r1 = this.i;
        if (r1 == null) goto L7;
        r0 = r1.getDefaultTop();
    L7:
        Af(r0);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.base.logger.m.l("GroupPlayMiniPanelPresenter", "onDestroy", new Object[0]);
        this.h = false;
        Bf();
        ((SeatPresenter) getPresenter(SeatPresenter.class)).U8().o(this.s);
    }

    @Nullable
    public final h sf() {
        return this.i;
    }

    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "container");
        if ((r4 instanceof YYPlaceHolderView) == true) goto L5;
        return;
    L5:
        com.yy.base.logger.m.l("GroupPlayMiniPanelPresenter", "setContainer", new Object[0]);
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        h r0 = new h(r1);
        this.i = r0;
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.general.playpannel.GroupPlayMiniPanelView");
        ((YYPlaceHolderView) r4).c(r0);
        h r5 = this.i;
        if (r5 == null) goto L10;
        View r6 = r5.getMiniRoot();
        if (r6 == null) goto L10;
        r6.setOnTouchListener(this.r);
    L10:
        this.h = true;
        h r7 = this.i;
        if (r7 == null) goto L14;
        r7.setVisibility(8);
    L14:
        nf();
        Cf();
        ((ChannelGroupVoiceSeatPresenter) getPresenter(ChannelGroupVoiceSeatPresenter.class)).U8().j(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).G2(), this.s);
    }

    @KvoMethodAnnotation(name = "kvo_first_create_channel_group", sourceClass = GroupPlayData.class)
    public final void updateFirstCreatePanel(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        if (r3.i() == false) goto L5;
        return;
    L5:
        Boolean r4 = (Boolean) r3.o();
        if (r4 == null) goto L9;
        com.yy.base.logger.m.l("GroupPlayMiniPanelPresenter", "first_create_channel_group:" + r4.booleanValue(), new Object[0]);
        Cf();
        return;
    }

    @KvoMethodAnnotation(name = "game_playing", sourceClass = BaseRoomGameContext.class)
    public final void updateGamePanelMode(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        if (r3.i() == false) goto L5;
        return;
    L5:
        Boolean r4 = (Boolean) r3.o();
        if (r4 != null) goto L8;
        return;
    L8:
        if (r4.booleanValue() == true) goto L10;
    L12:
        com.yy.base.logger.m.l("GroupPlayMiniPanelPresenter", "GAME_PLAYING:" + r4.booleanValue(), new Object[0]);
        Cf();
        return;
    L10:
        if (qf().a().getMIsPannelSpread() == true) goto L12;
        qf().Z(true);
        goto L12
    }

    @KvoMethodAnnotation(name = "kvo_channel_group_panel_spread_status", sourceClass = GroupPlayData.class)
    public final void updatePlayPannelVisible(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        if (r3.i() == false) goto L5;
        return;
    L5:
        Boolean r4 = (Boolean) r3.o();
        if (r4 == null) goto L9;
        com.yy.base.logger.m.l("GroupPlayMiniPanelPresenter", "panel_spread_status:" + r4.booleanValue(), new Object[0]);
        Cf();
        return;
    }
}
