package com.yy.hiyo.channel.component.bottombar.toolsItem.items;

import android.text.TextUtils;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.ic;
import com.yy.hiyo.channel.base.bean.TeamUpGameInfoBean;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.service.m1;
import com.yy.hiyo.channel.plugins.voiceroom.plugin.teamup.ITeamUpPresenter;
import com.yy.hiyo.game.base.bean.GameInfo;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class q extends com.yy.hiyo.channel.component.bottombar.toolsItem.a {

    @NotNull
    public static final a e = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.callback.b<Boolean> {
        final /* synthetic */ q a;

        b(q r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            q.s(this.a);
        }

        public void a(@Nullable Boolean r1, @NotNull Object... r2) {
            Intrinsics.checkNotNullParameter(r2, "ext");
            q.s(this.a);
        }
    }

    static {
        e = new a(null);
    }

    public q() {
    }

    public static final /* synthetic */ void s(q r0) {
        r0.w();
    }

    private final com.yy.hiyo.channel.base.bean.e t() {
        com.yy.hiyo.channel.cbase.module.teamup.a.a.k(i().e(), u(), v());
        com.yy.hiyo.channel.base.bean.e r0 = new com.yy.hiyo.channel.base.bean.e(this, c(), false, 4, null);
        String r1 = com.yy.base.utils.x0.k(R.string.title_bottom_add_game_card);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.title_bottom_add_game_card)");
        r0.C(r1);
        if (i().R2().yf().mode != 400) goto L5;
        r0.s(R.drawable.icon_bottom_add_game_card);
        r0.D(com.yy.base.utils.i.e("#80ffffff"));
    L6:
        return r0;
    L5:
        r0.s(R.drawable.icon_bottom_add_game_card_base);
        goto L6
    }

    private final String u() {
        String r0 = i().R2().yf().getPluginId();
        Intrinsics.checkNotNullExpressionValue(r0, "channel.pluginService.cu…                .pluginId");
        return r0;
    }

    private final void w() {
        com.yy.base.event.kvo.list.a<TeamUpGameInfoBean> r1 = ((m1) ServiceManagerProxy.getService(m1.class)).a().getGameInfoList();
        if (r1 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L28;
        com.yy.hiyo.channel.base.service.plugin.a r3 = i().R2();
        if (r3 == null) goto L15;
        ChannelPluginData r4 = r3.yf();
        if (r4 == null) goto L15;
        String r5 = r4.getPluginId();
    L17:
        if (TextUtils.isEmpty(r5) == false) goto L24;
        List<GameInfo> r6 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getCreateRoomOuterGameList();
        if (r6 == null) goto L23;
        GameInfo r7 = r6.get(0);
        if (r7 == null) goto L23;
        r5 = r7.gid;
    L23:
        r5 = null;
    L24:
        ITeamUpPresenter r0 = (ITeamUpPresenter) k(ITeamUpPresenter.class);
        if (r5 != null) goto L27;
        r5 = "";
    L27:
        ITeamUpPresenter.uf(r0, r5, false, 2, null);
    L29:
        l();
        return;
    L15:
        r5 = null;
        goto L17
    L28:
        ((ITeamUpPresenter) k(ITeamUpPresenter.class)).vf();
        goto L29
    L5:
        if (r1.isEmpty() == true) goto L8;
        r2 = false;
        goto L9
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.GAME_CARD;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.service.r1
    public void e(@NotNull com.yy.hiyo.mvp.base.h r2, @NotNull com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r3) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super.e(r2, r3);
        if (i().R2().yf().mode != 400) goto L5;
    L6:
        ic.b r4 = ic.b.a();
        if (r4 == null) goto L15;
        ic.c r5 = r4.a();
        if (r5 != null) goto L11;
        return;
    L11:
        if (r5.b() == false) goto L17;
        r3.onSuccess(t());
        return;
    L17:
        return;
    L15:
        return;
    L5:
        if (i().R2().yf().mode == 1) goto L6;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.bean.j0
    public void f(@NotNull com.yy.hiyo.channel.base.bean.e r4) {
        Intrinsics.checkNotNullParameter(r4, "bottomItemBean");
        super.f(r4);
        com.yy.base.logger.m.l("GameCardEvent", "GameCardEvent onClick", new Object[0]);
        ((m1) ServiceManagerProxy.getService(m1.class)).qg(com.yy.appbase.account.b.n(), new b(this));
        com.yy.hiyo.channel.cbase.module.teamup.a.a.j(i().e(), u(), v());
    }

    @NotNull
    public final String v() {
        return String.valueOf(i().t3().d4());
    }
}
