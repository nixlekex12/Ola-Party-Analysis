package com.yy.hiyo.channel.module.roomgamematch;

import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.kvomodule.e;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.a0;
import com.yy.appbase.service.callback.z;
import com.yy.appbase.service.g0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.j;
import com.yy.hiyo.channel.component.seat.seattip.SeatTipsPresenter;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.mvp.base.callback.n;
import com.yy.yylite.commonbase.hiido.i;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class GameMatchPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.module.roomgamematch.a.b {

    @NotNull
    public static final a o = null;
    private long h;

    @NotNull
    private String i;
    private long j;
    private boolean k;
    private int l;

    @NotNull
    private com.yy.hiyo.channel.module.roomgamematch.a m;

    @NotNull
    private final Function0<Unit> n;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements a0 {
        final /* synthetic */ GameMatchPresenter a;

        b(GameMatchPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r2, @Nullable String r3, @Nullable String r4) {
            m.d("GameMatchPresenter", "getUserInfo fail msg: " + r3 + ", response: " + r4, new Object[0]);
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r4, @Nullable List<UserInfoKS> r5) {
            StringBuilder r0 = new StringBuilder();
            r0.append("getUserInfo success id: ");
            r0.append(r4);
            r0.append(", userInfoKSList: ");
            if (r5 == null) goto L5;
            Integer r6 = Integer.valueOf(r5.size());
        L6:
            r0.append(r6);
            m.d("GameMatchPresenter", r0.toString(), new Object[0]);
            if (r5 != null) goto L9;
        L12:
            boolean r7 = true;
        L13:
            if (r7 == true) goto L16;
            GameMatchPresenter.nf(this.a, r5.get(0));
            return;
        L16:
            return;
        L9:
            if (r5.isEmpty() == true) goto L12;
            r7 = false;
            goto L13
        L5:
            r6 = null;
            goto L6
        }

        @Override // com.yy.appbase.service.callback.a0
        public /* synthetic */ int id() {
            return z.a(this);
        }
    }

    static {
        o = new a(null);
    }

    public GameMatchPresenter() {
        this.i = "";
        this.k = true;
        this.m = new com.yy.hiyo.channel.module.roomgamematch.a(this);
        this.n = new GameMatchPresenter$taskRunnable$1(this);
    }

    public static /* synthetic */ void jf(Function0 r0) {
        rf(r0);
    }

    public static /* synthetic */ void kf(GameMatchPresenter r0) {
        xf(r0);
    }

    public static final /* synthetic */ boolean lf(GameMatchPresenter r0) {
        return r0.k;
    }

    public static final /* synthetic */ boolean mf(GameMatchPresenter r0) {
        return r0.qf();
    }

    public static final /* synthetic */ void nf(GameMatchPresenter r0, UserInfoKS r1) {
        r0.uf(r1);
    }

    public static final /* synthetic */ void pf(GameMatchPresenter r0) {
        r0.zf();
    }

    private final boolean qf() {
        if (Intrinsics.c(getChannel().R2().yf().getId(), "nihuawocai_yn") == false) goto L6;
        return true;
    L6:
        return false;
    }

    private static final void rf(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke();
    }

    private final void sf() {
        UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(this.j);
        Intrinsics.checkNotNullExpressionValue(r0, "getService(\n            …     ).getUserInfo(myUid)");
        long r1 = Ze().dynamicInfo.onlines;
        if (r1 <= 1) goto L5;
        vf(2, this.h);
        String r4 = x0.l(R.string.tips_my_match_game_enter_room_not_no_seat, new Object[]{r0.nick, this.i});
    L6:
        m.l("GameMatchPresenter", "pushPublicScreenTips count: " + r1, new Object[0]);
        BaseImMsg r2 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().i0(r0.nick, this.j, "", r4);
        j r3 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r3 == null) goto L10;
        r3.b8(r2);
        return;
    L10:
        return;
    L5:
        vf(3, this.h);
        r4 = x0.k(R.string.tips_my_match_game_enter_empty_room);
        goto L6
    }

    private final void tf(long r4) {
        m.l("GameMatchPresenter", "pushUserEnterPublicScreenTips", new Object[0]);
        if (getChannel().T2().Fa(this.j) == false) goto L6;
        ((com.yy.appbase.kvomodule.module.c) e.i(com.yy.appbase.kvomodule.module.c.class)).p(r4, new b(this));
        return;
    }

    private final void uf(UserInfoKS r11) {
        m.l("GameMatchPresenter", "pushUserEnterPublicScreenTips", new Object[0]);
        if (getChannel().T2().Fa(this.j) == false) goto L14;
        String r1 = r11.nick;
        Intrinsics.checkNotNullExpressionValue(r1, "userInfo.nick");
        if (r1.length() <= 0) goto L7;
        boolean r2 = true;
    L8:
        if (r2 == false) goto L12;
        BaseImMsg r0 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8().i0(r11.nick, r11.uid, r11.avatar, x0.l(R.string.tips_target_match_game_enter_room, new Object[]{r11.nick}));
        j r3 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r3 == null) goto L12;
        r3.b8(r0);
    L12:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "guest_hi_show").p("guest_uid", String.valueOf(r11.uid)));
        return;
    L7:
        r2 = false;
        goto L8
    }

    private final void vf(int r4, long r5) {
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "roomin_hi_show").p("hi_type", String.valueOf(r4)).p("playeruid", String.valueOf(r5)));
    }

    private static final void xf(GameMatchPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.n.invoke();
    }

    private final void yf() {
        m.l("GameMatchPresenter", "showBubbleEnterTips", new Object[0]);
        UserInfoKS r1 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(this.j);
        Intrinsics.checkNotNullExpressionValue(r1, "getService(\n            …     ).getUserInfo(myUid)");
        ((SeatTipsPresenter) getPresenter(SeatTipsPresenter.class)).sf(this.h, x0.l(R.string.tips_my_match_game_enter_room_on_seat, new Object[]{r1.nick}), 2);
        vf(1, this.h);
    }

    private final void zf() {
        long r0 = com.yy.appbase.account.b.n();
        this.j = r0;
        if (r0 <= 0) goto L9;
        m.l("GameMatchPresenter", "showEnterTips target: " + this.h, new Object[0]);
        if (getChannel().T2().Fa(this.h) == false) goto L7;
        yf();
        return;
    L7:
        sf();
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        this.k = false;
    }

    @Override // com.yy.hiyo.channel.module.roomgamematch.a.b
    public void a7(long r1) {
        tf(r1);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void la(@Nullable com.yy.hiyo.channel.cbase.c r2) {
        super.la(r2);
        this.m.a();
        this.k = true;
        final Function0<Unit> r3 = this.n;
        u.Y(new com.yy.hiyo.channel.module.roomgamematch.b(r3));
    }

    public final void wf(long r3, @NotNull String r5, int r6) {
        Intrinsics.checkNotNullParameter(r5, "nickName");
        this.h = r3;
        this.i = r5;
        this.l = r6;
        m.l("GameMatchPresenter", "setEnterParam target: " + r3 + ", nickName: " + r5, new Object[0]);
        if (r6 != EnterParam.e.d) goto L5;
        u.X(n.f(this, new c(this)), 2000);
    L5:
        this.m.b(getChannel());
    }
}
