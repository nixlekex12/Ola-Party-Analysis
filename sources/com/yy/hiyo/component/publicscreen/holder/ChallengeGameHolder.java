package com.yy.hiyo.component.publicscreen.holder;

import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.cbase.publicscreen.msg.ChallengeLv;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameChallengeMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.widge.BaseUserTitleView;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.widget.GameDownloadingView;
import com.yy.hiyo.game.service.IGameService;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class ChallengeGameHolder extends e<GameChallengeMsg> {

    @NotNull
    public static final a L = null;

    @Nullable
    private Group A;

    @Nullable
    private GameChallengeMsg B;

    @Nullable
    private View C;

    @Nullable
    private CircleImageView D;

    @Nullable
    private YYTextView E;

    @Nullable
    private BaseUserTitleView F;

    @Nullable
    private View G;
    private boolean H;
    private long I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @Nullable
    private UserInfoKS f961J;

    @NotNull
    private final kotlin.j K;
    private boolean s;

    @Nullable
    private RecyclerView t;

    @Nullable
    private GridLayoutManager u;

    @Nullable
    private YYTextView v;
    private boolean w;

    @Nullable
    private GameInfo x;

    @Nullable
    private YYTextView y;

    @Nullable
    private GameDownloadingView z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends BaseItemBinder<com.yy.hiyo.channel.component.textgroup.gameplay.viewholder.a, com.yy.hiyo.channel.component.textgroup.gameplay.viewholder.b> {
        b() {
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return q(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return q(r1, r2);
        }

        @NotNull
        protected com.yy.hiyo.channel.component.textgroup.gameplay.viewholder.b q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = k(r3, r4, R.layout.item_challenge_game_img);
            Intrinsics.checkNotNullExpressionValue(r5, "createItemView(inflater,….item_challenge_game_img)");
            return new com.yy.hiyo.channel.component.textgroup.gameplay.viewholder.b(r5);
        }
    }

    static {
        L = new a(null);
    }

    public ChallengeGameHolder(@NotNull View r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, r4);
        this.H = true;
        this.K = kotlin.k.b(ChallengeGameHolder$adapter$2.INSTANCE);
        j0(this, r3);
        this.t = (RecyclerView) r3.findViewById(R.id.rc_game);
        this.F = (BaseUserTitleView) r3.findViewById(R.id.butv_c);
        this.G = r3.findViewById(R.id.ll_challenge);
        this.y = (YYTextView) r3.findViewById(R.id.tv_c_func);
        this.C = r3.findViewById(R.id.ll_gaming);
        this.E = (YYTextView) r3.findViewById(R.id.tv_c_tips);
        this.D = (CircleImageView) r3.findViewById(R.id.avatar);
        GridLayoutManager r5 = new GridLayoutManager(r3.getContext(), 4);
        this.u = r5;
        RecyclerView r0 = this.t;
        if (r0 == null) goto L6;
        r0.setLayoutManager(r5);
    L6:
        this.v = (YYTextView) r3.findViewById(R.id.tv_streak_num);
        s0();
        View.OnClickListener r6 = new x(this);
        YYTextView r7 = this.y;
        if (r7 == null) goto L10;
        r7.setOnClickListener(r6);
        return;
    }

    public static /* synthetic */ void i0(ChallengeGameHolder r0, View r1) {
        k0(r0, r1);
    }

    private static final void j0(ChallengeGameHolder r3, View r4) {
        r3.z = (GameDownloadingView) r4.findViewById(R.id.gdv_c);
        r3.A = (Group) r4.findViewById(R.id.group_download);
        GameDownloadingView r5 = r3.z;
        if (r5 == null) goto L5;
        r5.setMarkBackground(-2631721);
    L5:
        GameDownloadingView r6 = r3.z;
        if (r6 == null) goto L8;
        r6.setBgSrc(null);
    L8:
        GameDownloadingView r7 = r3.z;
        if (r7 == null) goto L11;
        r7.setType(2);
    L11:
        GameDownloadingView r8 = r3.z;
        if (r8 == null) goto L14;
        r8.setProgressBarWidth(com.yy.base.utils.w0.d(60.0f));
    L14:
        GameDownloadingView r9 = r3.z;
        if (r9 == null) goto L17;
        r9.setProgressBarHeight(com.yy.base.utils.w0.d(15.0f));
    L17:
        GameDownloadingView r10 = r3.z;
        if (r10 == null) goto L20;
        r10.setBorderRadius(2);
    L20:
        GameDownloadingView r11 = r3.z;
        if (r11 == null) goto L23;
        r11.setDefaultProgressBarWidth(com.yy.base.utils.w0.d(60.0f));
    L23:
        GameDownloadingView r12 = r3.z;
        if (r12 == null) goto L26;
        r12.setPauseImgSize(com.yy.base.utils.w0.d(60.0f));
    L26:
        GameDownloadingView r13 = r3.z;
        if (r13 == null) goto L29;
        r13.setProgressBarDrawable(R.drawable.download_progress_drawable_ffc102_d7d7d7);
    L29:
        GameDownloadingView r14 = r3.z;
        if (r14 == null) goto L32;
        r14.setPauseTextVisibility(8);
    L32:
        GameDownloadingView r15 = r3.z;
        if (r15 == null) goto L35;
        r15.setProgressShow(true);
    L35:
        GameDownloadingView r16 = r3.z;
        if (r16 == null) goto L39;
        r16.setDownloadViewType(2);
        return;
    }

    private static final void k0(ChallengeGameHolder r6, View r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        long r0 = System.currentTimeMillis();
        if ((r0 - r6.I) >= 1000) goto L5;
        return;
    L5:
        r6.I = r0;
        if (r6.d == null) goto L9;
        Message r8 = Message.obtain();
        r8.what = com.yy.hiyo.channel.base.bean.a.D;
        r8.obj = r6.E();
        com.yy.hiyo.component.publicscreen.callback.e r9 = r6.d;
        Intrinsics.e(r9);
        r9.b(r8);
        return;
    }

    private final void l0() {
        GameInfo r0 = this.x;
        if (r0 == null) goto L10;
        GameDownloadInfo r1 = r0.downloadInfo;
        if (r1 == null) goto L11;
        this.q.e("GameDownloadInfo", r1);
        GameDownloadingView r2 = this.z;
        if (r2 == null) goto L12;
        r2.setGameInfo(this.x);
        return;
    L12:
        return;
    L11:
        return;
    }

    private final void n0(GameDownloadInfo.DownloadState r6) {
        Group r7 = this.A;
        if (r7 == null) goto L5;
        com.yy.weight.extensions.k.E(r7);
    L5:
        YYTextView r8 = this.y;
        if (r8 == null) goto L8;
        com.yy.weight.extensions.k.Y(r8);
    L8:
        boolean r9 = false;
        com.yy.base.logger.m.l("ChallengeGameHolder", "downLoadSuccess", new Object[0]);
        GameChallengeMsg r0 = this.B;
        if (r0 != null) goto L11;
    L13:
        if (r9 == false) goto L19;
        GameChallengeMsg r10 = this.B;
        if (r10 == null) goto L18;
        r10.setChallengeState(2);
    L18:
        u0();
    L23:
        GameChallengeMsg r11 = this.B;
        if (r11 == null) goto L27;
        x0(r11.getChallengeState());
        return;
    L27:
        return;
    L19:
        GameChallengeMsg r12 = this.B;
        if (r12 == null) goto L23;
        r12.setChallengeState(5);
        goto L23
    L11:
        if (r0.getSponsorUid() != com.yy.appbase.account.b.n()) goto L13;
        r9 = true;
        goto L13
    }

    private final me.drakeet.multitype.f o0() {
        return (me.drakeet.multitype.f) this.K.getValue();
    }

    private final int r0() {
        UserInfoKS r0 = this.f961J;
        boolean r1 = true;
        if (r0 != null) goto L5;
    L7:
        r1 = false;
    L8:
        if (r1 == false) goto L10;
        return R.drawable.icon_avatar_default_male;
    L10:
        return R.drawable.icon_avatar_default_female;
    L5:
        if (r0.sex != 1) goto L7;
        goto L7
    }

    private final void s0() {
        RecyclerView r0 = this.t;
        if (r0 == null) goto L5;
        RecyclerView.Adapter r1 = r0.getAdapter();
    L6:
        if (r1 != null) goto L12;
        o0().w(com.yy.hiyo.channel.component.textgroup.gameplay.viewholder.a.class, new b());
        RecyclerView r2 = this.t;
        if (r2 == null) goto L13;
        r2.setAdapter(o0());
        return;
    L13:
        return;
    L12:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final void t0(Long r5) {
        String r0 = null;
        if (r5 == null) goto L7;
        long r1 = r5.longValue();
        com.yy.appbase.kvomodule.module.c r6 = (com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class);
        if (r6 == null) goto L7;
        UserInfoKS r7 = r6.p(r1, null);
    L8:
        this.f961J = r7;
        int r8 = r0();
        CircleImageView r2 = this.D;
        StringBuilder r3 = new StringBuilder();
        UserInfoKS r4 = this.f961J;
        if (r4 == null) goto L11;
        r0 = r4.avatar;
    L11:
        r3.append(r0);
        r3.append(com.yy.base.utils.x1.s(75));
        com.yy.base.imageloader.g.R(r2, r3.toString(), r8);
        return;
    L7:
        r7 = null;
        goto L8
    }

    private final void u0() {
        if (this.d == null) goto L6;
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.channel.base.bean.a.G;
        r0.obj = E();
        com.yy.hiyo.component.publicscreen.callback.e r1 = this.d;
        Intrinsics.e(r1);
        r1.b(r0);
        this.H = false;
        return;
    }

    private final void v0(GameInfo r3) {
        if (r3 == null) goto L9;
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L10;
        IGameService r1 = (IGameService) r0.U(IGameService.class);
        if (r1 == null) goto L11;
        r1.Wf(r3, GameDownloadInfo.DownloadType.no_pause);
        return;
    L11:
        return;
    L10:
        return;
    }

    private final void w0() {
        Group r0 = this.A;
        if (r0 == null) goto L5;
        com.yy.weight.extensions.k.E(r0);
    L5:
        GameInfo r1 = this.x;
        if (r1 != null) goto L8;
        return;
    L8:
        if (r1.downloadInfo != null) goto L10;
        return;
    L10:
        if (this.w == false) goto L15;
        this.w = false;
        this.q.b("GameDownloadInfo");
        return;
    }

    private final void x0(int r11) {
        View r0 = this.C;
        if (r0 == null) goto L6;
        r0.setVisibility(8);
    L6:
        YYTextView r1 = this.y;
        boolean r2 = false;
        if (r1 == null) goto L10;
        r1.setVisibility(0);
    L10:
        YYTextView r3 = this.E;
        if (r3 == null) goto L15;
        r3.setText(com.yy.base.utils.x0.k(R.string.tips_pk_invite));
    L15:
        if (r11 != 1) goto L17;
        YYTextView r12 = this.E;
        if (r12 == null) goto L98;
        r12.setText(com.yy.base.utils.x0.k(R.string.tips_error_game_invalid));
    L98:
        w0();
        GameChallengeMsg r13 = this.B;
        if (r13 != null) goto L101;
    L103:
        YYTextView r14 = this.y;
        if (r2 == false) goto L115;
        if (r14 == null) goto L108;
        r14.setText(com.yy.base.utils.x0.k(R.string.short_tips_cancel_challenge));
    L108:
        YYTextView r15 = this.y;
        if (r15 == null) goto L111;
        r15.setBackgroundResource(R.drawable.shape_ffc102_24dp_ffffff);
    L111:
        YYTextView r16 = this.y;
        if (r16 == null) goto L114;
        r16.setTextColor(com.yy.base.utils.x0.b(R.color.color_ffc102));
    L114:
        u0();
        return;
    L115:
        if (r14 == null) goto L128;
        r14.setVisibility(8);
        return;
    L128:
        return;
    L101:
        if (r13.getSponsorUid() != com.yy.appbase.account.b.n()) goto L103;
        r2 = true;
        goto L103
    L17:
        if (r11 != 2) goto L19;
        YYTextView r17 = this.y;
        if (r17 == null) goto L87;
        r17.setText(com.yy.base.utils.x0.k(R.string.short_tips_cancel_challenge));
    L87:
        YYTextView r18 = this.y;
        if (r18 == null) goto L90;
        r18.setBackgroundResource(R.drawable.shape_ffc102_24dp_ffffff);
    L90:
        YYTextView r19 = this.y;
        if (r19 == null) goto L93;
        r19.setTextColor(com.yy.base.utils.x0.b(R.color.color_ffc102));
    L93:
        u0();
    L82:
        w0();
        return;
    L19:
        if (r11 != 3) goto L21;
        View r110 = this.C;
        if (r110 == null) goto L78;
        r110.setVisibility(0);
    L78:
        YYTextView r111 = this.y;
        if (r111 == null) goto L82;
        r111.setVisibility(8);
        goto L82
    L21:
        if (r11 != 4) goto L23;
        YYTextView r112 = this.y;
        if (r112 == null) goto L70;
        r112.setVisibility(8);
    L70:
        YYTextView r113 = this.E;
        if (r113 == null) goto L82;
        r113.setText(com.yy.base.utils.x0.k(R.string.short_tips_expired));
        goto L82
    L23:
        if (r11 == 5) goto L48;
        GameChallengeMsg r114 = this.B;
        if (r114 != null) goto L27;
    L29:
        boolean r115 = false;
    L30:
        if (r115 == true) goto L120;
        GameChallengeMsg r116 = this.B;
        if (r116 != null) goto L34;
    L36:
        if (r2 == false) goto L121;
        GameChallengeMsg r117 = this.B;
        if (r117 == null) goto L40;
        GameInfo r118 = r117.getGameInfo();
    L41:
        v0(r118);
        YYTextView r119 = this.y;
        if (r119 == null) goto L44;
        com.yy.weight.extensions.k.E(r119);
    L44:
        Group r120 = this.A;
        if (r120 == null) goto L122;
        com.yy.weight.extensions.k.Y(r120);
        return;
    L122:
        return;
    L40:
        r118 = null;
        goto L41
    L121:
        return;
    L34:
        if (r116.getSponsorUid() != com.yy.appbase.account.b.n()) goto L36;
        r2 = true;
        goto L36
    L120:
        return;
    L27:
        if (r114.getGameValid() != true) goto L29;
        r115 = true;
        goto L30
    L48:
        if (this.s == false) goto L56;
        YYTextView r121 = this.y;
        if (r121 == null) goto L52;
        com.yy.weight.extensions.k.E(r121);
    L52:
        Group r122 = this.A;
        if (r122 == null) goto L119;
        com.yy.weight.extensions.k.Y(r122);
        return;
    L119:
        return;
    L56:
        YYTextView r123 = this.y;
        if (r123 == null) goto L60;
        r123.setText(com.yy.base.utils.x0.k(R.string.join));
    L60:
        YYTextView r124 = this.y;
        if (r124 == null) goto L63;
        r124.setBackgroundResource(R.drawable.bg_yellow_24_corner);
    L63:
        YYTextView r125 = this.y;
        if (r125 == null) goto L124;
        r125.setTextColor(com.yy.base.utils.x0.b(R.color.white));
        return;
    }

    private final void y0(List<com.yy.hiyo.channel.component.textgroup.gameplay.viewholder.a> r3, int r4) {
        GridLayoutManager r0 = this.u;
        boolean r1 = false;
        if (r0 != null) goto L5;
    L7:
        if (r1 == true) goto L12;
        GridLayoutManager r2 = this.u;
        if (r2 == null) goto L12;
        r2.s(r4);
    L12:
        o0().y(r3);
        o0().notifyDataSetChanged();
        return;
    L5:
        if (r0.k() != r4) goto L7;
        r1 = true;
        goto L7
    }

    @Override // com.yy.hiyo.component.publicscreen.holder.d
    public /* bridge */ /* synthetic */ void A(BaseImMsg r1, int r2) {
        m0((GameChallengeMsg) r1, r2);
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

    public void m0(@Nullable GameChallengeMsg r8, int r9) {
        super.A(r8, r9);
        this.B = r8;
        ArrayList r10 = new ArrayList();
        int r0 = com.yy.appbase.f.m;
        if (r8 == null) goto L7;
        ChallengeLv r1 = r8.getChallengeLv();
        if (r1 == null) goto L7;
        r0 = r1.getIconSize();
    L7:
        int r2 = 0;
        if (r8 == null) goto L10;
        int r3 = r8.getWinStreakAll();
    L11:
        int r4 = 0;
    L12:
        String r5 = "";
        if (r4 >= r3) goto L28;
        if (r8 == null) goto L18;
        ChallengeLv r6 = r8.getChallengeLv();
        if (r6 == null) goto L18;
        int r7 = r6.getStreakDefaultIcon();
    L19:
        if (r8 == null) goto L21;
        int r11 = r8.getWinStreak();
    L22:
        if (r4 >= r11) goto L27;
        if (r8 == null) goto L27;
        ChallengeLv r12 = r8.getChallengeLv();
        if (r12 == null) goto L27;
        r7 = r12.getStreakIcon();
    L27:
        r10.add(new com.yy.hiyo.channel.component.textgroup.gameplay.viewholder.a(r7, "", r0));
        r4 = r4 + 1;
        goto L12
    L21:
        r11 = 0;
    L18:
        r7 = R.drawable.icon_7_streak_default;
        goto L19
    L28:
        if (r8 == null) goto L32;
        ChallengeLv r13 = r8.getChallengeLv();
        if (r13 == null) goto L32;
        y0(r10, r13.getSpanCount());
    L32:
        YYTextView r14 = this.v;
        String r15 = null;
        if (r14 == null) goto L40;
        Object[] r16 = new Object[1];
        if (r8 == null) goto L38;
        Integer r17 = Integer.valueOf(r8.getWinStreak());
    L39:
        r16[0] = r17;
        r14.setText(com.yy.base.utils.x0.l(R.string.short_tips_win_num, r16));
        goto L40
    L38:
        r17 = null;
    L40:
        if (r8 == null) goto L42;
        GameInfo r18 = r8.getGameInfo();
    L43:
        this.x = r18;
        if (r8 == null) goto L46;
        this.w = true;
        l0();
        this.q.e(RemoteMessageConst.MessageBody.MSG, r8);
    L46:
        if (r8 == null) goto L48;
        x0(r8.getChallengeState());
    L48:
        com.yy.hiyo.channel.cbase.channelhiido.a r19 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        if (r8 == null) goto L53;
        GameInfo r20 = r8.getGameInfo();
        if (r20 == null) goto L53;
        r15 = r20.gid;
    L53:
        if (r15 == null) goto L56;
        r5 = r15;
    L56:
        if (r8 == null) goto L58;
        int r21 = r8.getWinStreak();
    L59:
        if (r8 == null) goto L61;
        r2 = r8.getWinStreakAll();
    L61:
        r19.j1(r5, r21, r2);
        return;
    L58:
        r21 = 0;
        goto L59
    L42:
        r18 = null;
        goto L43
    L10:
        r3 = 0;
        goto L11
    }

    @KvoMethodAnnotation(name = "challengerUid", sourceClass = GameChallengeMsg.class, thread = 1)
    public final void onChallengeChange(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        com.yy.base.logger.m.l("ChallengeGameHolder", "onChallengeChange " + ((Number) r4.n(0L)).longValue() + " teamid: " + ((GameChallengeMsg) r4.t()).getTeamId() + " carid: " + ((GameChallengeMsg) r4.t()).getCardId(), new Object[0]);
        Long r5 = (Long) r4.o();
        if (r5 == null) goto L6;
        t0(r5);
        return;
    }

    @KvoMethodAnnotation(name = "challengeState", sourceClass = GameChallengeMsg.class, thread = 1)
    public final void onChange(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "event");
        com.yy.base.logger.m.l("ChallengeGameHolder", "onChange " + ((Number) r4.n(0)).intValue(), new Object[0]);
        Integer r5 = (Integer) r4.o();
        if (r5 == null) goto L6;
        x0(r5.intValue());
        return;
    }

    @KvoMethodAnnotation(name = "state", sourceClass = GameDownloadInfo.class, thread = 1)
    public final void onDownLoadSuccess(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "event");
        GameDownloadInfo.DownloadState r6 = (GameDownloadInfo.DownloadState) r5.o();
        GameChallengeMsg r0 = this.B;
        if (r0 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == true) goto L29;
        GameChallengeMsg r2 = this.B;
        if (r2 != null) goto L12;
    L14:
        boolean r3 = false;
    L15:
        if (r3 == false) goto L18;
        return;
    L18:
        if (r6 != GameDownloadInfo.DownloadState.download_start) goto L26;
        Group r7 = this.A;
        if (r7 == null) goto L22;
        com.yy.weight.extensions.k.Y(r7);
    L22:
        this.s = true;
        YYTextView r8 = this.y;
        if (r8 == null) goto L30;
        com.yy.weight.extensions.k.E(r8);
        return;
    L30:
        return;
    L26:
        if (r6 != GameDownloadInfo.DownloadState.download_finish) goto L32;
        this.s = false;
        Intrinsics.checkNotNullExpressionValue(r6, "it");
        n0(r6);
        return;
    L32:
        return;
    L12:
        if (r2.getChallengeState() != 3) goto L14;
        r3 = true;
        goto L15
    L29:
        return;
    L5:
        if (r0.getChallengeState() != 4) goto L7;
        r1 = true;
        goto L8
    }
}
