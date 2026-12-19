package com.yy.hiyo.channel.component.bottombar.toolsItem.items;

import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.t4;
import com.yy.hiyo.channel.base.bean.ToolsID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class r extends com.yy.hiyo.channel.component.bottombar.toolsItem.a {

    public static final class a implements com.yy.appbase.callback.b<Boolean> {
        a() {
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Boolean r1, Object[] r2) {
            a(r1.booleanValue(), r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(boolean r1, @NotNull Object... r2) {
            Intrinsics.checkNotNullParameter(r2, "ext");
        }
    }

    public r() {
    }

    private final com.yy.hiyo.channel.base.bean.e s() {
        com.yy.hiyo.channel.base.bean.e r6 = new com.yy.hiyo.channel.base.bean.e(this, c(), false, 4, null);
        String r0 = com.yy.base.utils.x0.k(R.string.title_bottom_add_game_rank);
        Intrinsics.checkNotNullExpressionValue(r0, "getString(R.string.title_bottom_add_game_rank)");
        r6.C(r0);
        r6.s(R.drawable.icon_game_rank_tool);
        return r6;
    }

    private final void t(String r6) {
        String r0 = String.valueOf(i().t().baseInfo.firstType);
        String r1 = String.valueOf(i().t().baseInfo.secondType);
        com.yy.yylite.commonbase.hiido.a r2 = com.yy.yylite.commonbase.hiido.a.o().d("20023779");
        if (r2 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r3 = r2.p("function_id", "toolbar_wins_rank_click");
        if (r3 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r7 = r3.p("room_id", r6);
        if (r7 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r8 = r7.p("firstType", r0);
        if (r8 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r9 = r8.p("secondType", r1);
    L12:
        com.yy.yylite.commonbase.hiido.i.O(r9);
        return;
    L11:
        r9 = null;
        goto L12
    }

    private final void u(String r6) {
        String r0 = String.valueOf(i().t().baseInfo.firstType);
        String r1 = String.valueOf(i().t().baseInfo.secondType);
        com.yy.yylite.commonbase.hiido.a r2 = com.yy.yylite.commonbase.hiido.a.o().d("20023779");
        if (r2 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r3 = r2.p("function_id", "toolbar_wins_rank_show");
        if (r3 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r7 = r3.p("room_id", r6);
        if (r7 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r8 = r7.p("firstType", r0);
        if (r8 == null) goto L11;
        com.yy.yylite.commonbase.hiido.a r9 = r8.p("secondType", r1);
    L12:
        com.yy.yylite.commonbase.hiido.i.O(r9);
        return;
    L11:
        r9 = null;
        goto L12
    }

    @Override // com.yy.hiyo.channel.base.service.r1
    @NotNull
    public ToolsID c() {
        return ToolsID.GAME_RANK;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.service.r1
    public void e(@NotNull com.yy.hiyo.mvp.base.h r2, @NotNull com.yy.appbase.push.pushhiido.a<com.yy.hiyo.channel.base.bean.e> r3) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super.e(r2, r3);
        if (t4.b.a() == false) goto L6;
        r3.onSuccess(s());
        u(i().e());
        return;
    }

    @Override // com.yy.hiyo.channel.component.bottombar.toolsItem.a, com.yy.hiyo.channel.base.bean.j0
    public void f(@NotNull com.yy.hiyo.channel.base.bean.e r4) {
        Intrinsics.checkNotNullParameter(r4, "bottomItemBean");
        super.f(r4);
        com.yy.hiyo.game.service.q r5 = (com.yy.hiyo.game.service.q) ServiceManagerProxy.getService(com.yy.hiyo.game.service.q.class);
        String r0 = i().e();
        Intrinsics.checkNotNullExpressionValue(r0, "channel.channelId");
        r5.ej(r0, null, new a());
        t(i().e());
    }
}
