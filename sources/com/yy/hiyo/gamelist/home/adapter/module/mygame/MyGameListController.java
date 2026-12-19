package com.yy.hiyo.gamelist.home.adapter.module.mygame;

import android.content.Context;
import android.os.Message;
import android.view.View;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.hiyo.coins.base.g;
import com.yy.hiyo.game.base.bean.CoinGradeInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.gamelist.base.service.mygame.MyGameModuleData;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class MyGameListController extends k {

    @NotNull
    private final com.yy.base.event.kvo.helper.a a;

    @NotNull
    private final j b;

    @Nullable
    private MyGameListWindow c;

    public MyGameListController(@Nullable m r1) {
        super(r1);
        this.a = new com.yy.base.event.kvo.helper.a(this);
        this.b = kotlin.k.b(MyGameListController$mMyGameService$2.INSTANCE);
    }

    private final com.yy.hiyo.gamelist.base.service.mygame.a uO() {
        return (com.yy.hiyo.gamelist.base.service.mygame.a) this.b.getValue();
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r3) {
        super.handleMessage(r3);
        if (r3 == null) goto L5;
        Integer r4 = Integer.valueOf(r3.what);
    L6:
        int r0 = com.yy.framework.core.d.OPEN_MY_GAME_LIST_WINDOW;
        if (r4 != null) goto L10;
        return;
    L10:
        if (r4.intValue() != r0) goto L13;
        Context r1 = getEnvironment().getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "environment.context");
        MyGameListWindow r5 = new MyGameListWindow(r1, this);
        this.c = r5;
        this.mWindowMgr.r(r5, true);
        return;
    L13:
        return;
    L5:
        r4 = null;
        goto L6
    }

    public final void n() {
        this.mWindowMgr.p(true, this.c);
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(@Nullable AbstractWindow r2) {
        super.onWindowAttach(r2);
        this.a.d(uO().a());
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        this.a.a();
        if (Intrinsics.c(this.c, r2) == false) goto L6;
        this.c = null;
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(@Nullable AbstractWindow r3) {
        super.onWindowShown(r3);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "my_games_details_show"));
    }

    public final void tO(@NotNull View r3, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r3, "view");
        Intrinsics.checkNotNullParameter(r4, "iconUrl");
        Intrinsics.checkNotNullParameter(r5, "gid");
        com.yy.hiyo.gamelist.base.bean.a r0 = new com.yy.hiyo.gamelist.base.bean.a(3, r3, r4, r5);
        com.yy.hiyo.gamelist.base.service.a r6 = (com.yy.hiyo.gamelist.base.service.a) ServiceManagerProxy.getService(com.yy.hiyo.gamelist.base.service.a.class);
        if (r6 == null) goto L6;
        r6.gb(r0);
        return;
    }

    @KvoMethodAnnotation(name = "myGames", sourceClass = MyGameModuleData.class)
    public final void updateMyGameList(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        com.yy.base.event.kvo.list.a r3 = (com.yy.base.event.kvo.list.a) r2.o();
        if (r3 == null) goto L8;
        MyGameListWindow r0 = this.c;
        if (r0 == null) goto L9;
        r0.Ec(r3);
        return;
    L9:
        return;
    }

    public final void vO(@NotNull String r6) {
        Intrinsics.checkNotNullParameter(r6, "gid");
        String r1 = com.yy.base.env.a.a() + "game/jumpGame?gameId=" + r6;
        GameInfo r2 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r6);
        boolean r3 = true;
        int r4 = 0;
        if (r2 != null) goto L5;
    L7:
        r3 = false;
    L8:
        if (r3 == false) goto L13;
        CoinGradeInfo r5 = ((g) ServiceManagerProxy.getService(g.class)).kK();
        StringBuilder r7 = new StringBuilder();
        r7.append(r1);
        r7.append("&coinGrade=");
        if (r5 == null) goto L12;
        r4 = r5.getGradType();
    L12:
        r7.append(r4);
        r1 = r7.toString();
    L13:
        ((i0) getServiceManager().U(i0.class)).nO(r1);
        boolean r8 = uO().rJ(r6);
        com.yy.yylite.commonbase.hiido.a r9 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "game_start_click").p("gid", r6);
        if (r8 == false) goto L16;
        String r0 = "1";
    L17:
        i.O(r9.p("if_collect_game", r0));
        return;
    L16:
        r0 = "0";
        goto L17
    L5:
        if (r2.isGoldMode() != true) goto L7;
        goto L7
    }
}
