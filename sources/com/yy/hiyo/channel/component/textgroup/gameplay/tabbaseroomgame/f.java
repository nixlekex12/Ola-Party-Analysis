package com.yy.hiyo.channel.component.textgroup.gameplay.tabbaseroomgame;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.u;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.s;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.utils.y0;
import com.yy.hiyo.channel.base.bean.BaseRoomGameData;
import com.yy.hiyo.channel.base.bean.ChannelPermissionData;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.cbase.context.ChannelPageContext;
import com.yy.hiyo.channel.component.textgroup.gameplay.BaseGamePresenter;
import com.yy.hiyo.channel.component.textgroup.gameplay.GamePlayTabPresenter;
import com.yy.hiyo.channel.component.textgroup.gameplay.l;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.yylite.commonbase.hiido.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends BaseGamePresenter {

    @NotNull
    public static final a j = null;

    @Nullable
    private final ChannelPageContext<com.yy.hiyo.channel.cbase.c> c;

    @NotNull
    private l d;

    @NotNull
    private Runnable e;

    @Nullable
    private com.yy.hiyo.channel.component.textgroup.gameplay.tabbaseroomgame.a f;

    @Nullable
    private u<y0<ChannelPermissionData>> g;

    @Nullable
    private LiveData<y0<ChannelPermissionData>> h;

    @NotNull
    private b i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements g {
        final /* synthetic */ f a;

        public static final class a implements com.yy.appbase.callback.b<Boolean> {
            a() {
            }

            @Override // com.yy.appbase.callback.b
            public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
                a(r1, r2);
            }

            @Override // com.yy.appbase.callback.b
            public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
                Intrinsics.checkNotNullParameter(r3, "ext");
            }

            public void a(@Nullable Boolean r1, @NotNull Object... r2) {
                Intrinsics.checkNotNullParameter(r2, "ext");
            }
        }

        b(f r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.textgroup.gameplay.tabbaseroomgame.g
        public boolean a() {
            ChannelPageContext<com.yy.hiyo.channel.cbase.c> r0 = this.a.o();
            if (r0 == null) goto L9;
            e0 r1 = r0.getChannel();
            if (r1 == null) goto L9;
            d1 r2 = r1.t3();
            if (r2 == null) goto L9;
            return r2.O(com.yy.appbase.account.b.n());
        L9:
            return false;
        }

        @Override // com.yy.hiyo.channel.component.textgroup.gameplay.tabbaseroomgame.g
        public void b(@NotNull GameInfo r4) {
            Intrinsics.checkNotNullParameter(r4, "info");
            m.l("BaseRoomGameTabPresenter", "onClickGame " + r4, new Object[0]);
            i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "base_game_click").p("base_gid", r4.gid));
            ChannelPageContext<com.yy.hiyo.channel.cbase.c> r0 = this.a.o();
            if (r0 == null) goto L9;
            e0 r1 = r0.getChannel();
            if (r1 == null) goto L9;
            com.yy.hiyo.channel.base.service.c r2 = r1.W2();
            if (r2 == null) goto L9;
            r2.T(r4.gid, new a());
        L9:
            this.a.n().run();
        }
    }

    static {
        j = new a(null);
    }

    public f(@Nullable ChannelPageContext<com.yy.hiyo.channel.cbase.c> r2, @NotNull l r3, @NotNull Runnable r4) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        Intrinsics.checkNotNullParameter(r4, "hideCallback");
        this.c = r2;
        this.d = r3;
        this.e = r4;
        this.i = new b(this);
    }

    public static /* synthetic */ void g(f r0, y0 r1) {
        j(r0, r1);
    }

    public static /* synthetic */ void h(f r0, y0 r1) {
        k(r0, r1);
    }

    private final void i() {
        com.yy.hiyo.channel.base.l r1 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        ChannelPageContext<com.yy.hiyo.channel.cbase.c> r2 = this.c;
        if (r2 == null) goto L7;
        e0 r3 = r2.getChannel();
        if (r3 == null) goto L7;
        String r4 = r3.e();
    L8:
        BaseRoomGameData r5 = r1.tm(r4).W2().Pf(null);
        if (r5 == null) goto L11;
        com.yy.base.event.kvo.a.a(r5, this, "onDataChange");
    L11:
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (this.g != null) goto L14;
        this.g = new d(this);
    L14:
        LiveData<y0<ChannelPermissionData>> r6 = r0.HI(true, true, true, "");
        this.h = r6;
        if (r6 == null) goto L18;
        u<y0<ChannelPermissionData>> r7 = this.g;
        Intrinsics.e(r7);
        r6.k(r7);
        return;
    L18:
        return;
    L7:
        r4 = null;
        goto L8
    }

    private static final void j(final f r1, final y0 r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.base.taskexecutor.u.W(new e(r1, r2));
    }

    private static final void k(f r1, y0 r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.channel.component.textgroup.gameplay.tabbaseroomgame.a r0 = r1.m();
        if (r0 == null) goto L9;
        if (r2 == null) goto L6;
        ChannelPermissionData r3 = (ChannelPermissionData) r2.a();
    L7:
        r0.u(r3, r1.l());
        return;
    L6:
        r3 = null;
        goto L7
    }

    private final com.yy.hiyo.channel.component.textgroup.gameplay.tabbaseroomgame.a.d l() {
        c0 r0 = ServiceManagerProxy.d();
        Intrinsics.e(r0);
        s r1 = (s) r0.U(s.class);
        boolean r2 = r1.Wx();
        List<GameInfo> r3 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getInVoiceRoomGameInfoList();
        boolean r4 = false;
        if (r3 == null) goto L22;
        Iterator<GameInfo> r5 = r3.iterator();
        boolean r6 = false;
    L6:
        if (r5.hasNext() == false) goto L24;
        GameInfo r7 = r5.next();
        if (r7 == null) goto L6;
        if (r7.isHide() == true) goto L6;
        if (r2 == false) goto L17;
        if (r1.oI(r7.gid) == true) goto L6;
    L17:
        if (Intrinsics.c("ktv", r7.gid) == true) goto L18;
        if (Intrinsics.c("pickme", r7.gid) == false) goto L6;
        r6 = true;
        goto L6
    L18:
        r4 = true;
    L24:
        return new com.yy.hiyo.channel.component.textgroup.gameplay.tabbaseroomgame.a.d(r4, r6);
    L22:
        r6 = false;
        goto L24
    }

    @Override // com.yy.hiyo.channel.component.textgroup.gameplay.BaseGamePresenter
    public void d(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "gameId");
    }

    @Nullable
    public com.yy.hiyo.channel.component.textgroup.gameplay.tabbaseroomgame.a m() {
        if (this.f != null) goto L10;
        ChannelPageContext<com.yy.hiyo.channel.cbase.c> r0 = this.c;
        if (r0 == null) goto L10;
        if (r0.getContext() == null) goto L10;
        b r1 = this.i;
        FragmentActivity r2 = this.c.getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "mMvpContext.context");
        this.f = new com.yy.hiyo.channel.component.textgroup.gameplay.tabbaseroomgame.a(r1, r2);
    L10:
        return this.f;
    }

    @NotNull
    public final Runnable n() {
        return this.e;
    }

    @Nullable
    public final ChannelPageContext<com.yy.hiyo.channel.cbase.c> o() {
        return this.c;
    }

    @KvoMethodAnnotation(name = "game_list", sourceClass = BaseRoomGameData.class)
    public final void onDataChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        Object r3 = r2.n(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(r3, "eventIntent.caseNewValue…RoomGameData.GameData>())");
        List<BaseRoomGameData.b> r4 = (List) r3;
        com.yy.hiyo.channel.component.textgroup.gameplay.tabbaseroomgame.a r0 = this.f;
        if (r0 == null) goto L6;
        r0.s(r4);
        return;
    }

    public final void p() {
        ChannelPageContext<com.yy.hiyo.channel.cbase.c> r0 = this.c;
        if (r0 == null) goto L9;
        e0 r1 = r0.getChannel();
        if (r1 == null) goto L9;
        com.yy.hiyo.channel.base.service.c r2 = r1.W2();
        if (r2 == null) goto L9;
        BaseRoomGameData r3 = r2.Ac();
    L10:
        if (r3 == null) goto L12;
        com.yy.base.event.kvo.a.h(r3, this, "game_list");
    L12:
        LiveData<y0<ChannelPermissionData>> r4 = this.h;
        if (r4 != null) goto L15;
        return;
    L15:
        if (this.g == null) goto L19;
        Intrinsics.e(r4);
        u<y0<ChannelPermissionData>> r5 = this.g;
        Intrinsics.e(r5);
        r4.o(r5);
        return;
    L19:
        return;
    L9:
        r3 = null;
        goto L10
    }

    public final void q() {
        i();
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "public_channel_game_panel_show"));
    }

    public final void r(@NotNull GamePlayTabPresenter r2) {
        Intrinsics.checkNotNullParameter(r2, "gamePlayTabPresenter");
    }
}
