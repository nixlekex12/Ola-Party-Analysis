package com.yy.hiyo.gamelist.home.route;

import android.util.Pair;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.appbase.service.i0;
import com.yy.base.utils.o0;
import com.yy.base.utils.p1;
import com.yy.base.utils.t1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.gamelist.base.bean.GameExtraInfo;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import com.yy.hiyo.gamelist.home.adapter.item.coingradegame.CoinGradeItemData;
import com.yy.hiyo.gamelist.home.adapter.item.favorite.FavoriteItemData;
import com.yy.hiyo.gamelist.home.adapter.item.mygame.MyGameItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.webservice.WebEnvSettings;

/* JADX INFO: loaded from: classes8.dex */
public class g extends a {
    public g() {
    }

    @Override // com.yy.hiyo.gamelist.home.route.a
    public boolean a(com.yy.hiyo.gamelist.base.bean.d r2) {
        if ((r2 instanceof AGameItemData) == true) goto L5;
    L7:
        return false;
    L5:
        if (((AGameItemData) r2).dataType == 3) goto L7;
        return true;
    }

    @Override // com.yy.hiyo.gamelist.home.route.a
    public void d(com.yy.hiyo.gamelist.base.bean.d r17) {
        AGameItemData r2 = (AGameItemData) r17;
        int r3 = p1.V(((com.yy.hiyo.gamelist.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.gamelist.base.service.b.class)).k().currentSubTabId());
        String r5 = "0";
        int r8 = 3;
        if (r2.useJumpUri() == false) goto L5;
    L64:
        String r0 = r2.jumpUri;
        Pair[] r1 = new Pair[3];
        r1[0] = new Pair("first_ent_type", "12");
        r1[1] = new Pair("second_ent_type", r3 + "");
        if (r2.moduleData == null) goto L68;
        r5 = r2.moduleData.tabId + "";
    L68:
        r1[2] = new Pair("third_ent_type", r5);
        ((i0) ServiceManagerProxy.c().U(i0.class)).nO(t1.b(r0, o0.a(r1)));
        return;
    L5:
        if (r2.isHagoUri() == true) goto L64;
        if (r2.getGid() == null) goto L73;
        GameInfo r4 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r2.getGid());
        if ("danzhu".equals(r2.getGid()) == false) goto L15;
        if (r2.moduleData == null) goto L15;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60133217").p("function_id", "game_icon_exposure").p("uid", com.yy.appbase.account.b.n() + "").p("game_id", "danzhu").p("exposure_position", "3").p("exposure_click", "1"));
    L15:
        if (r4 == null) goto L62;
        int r6 = r4.getGameMode();
        if (r6 == 0) goto L53;
        if (r6 == 2) goto L48;
        if (r6 == 3) goto L48;
        if ((r17 instanceof FavoriteItemData) == true) goto L25;
        r8 = 1;
    L25:
        if (r4.downloadInfo.isDownloading() == false) goto L27;
        r4.downloadInfo.pause();
        goto L73
    L27:
        GameExtraInfo r7 = new GameExtraInfo();
        r7.setAutoStart(false);
        r7.setFrom(r8);
        r7.setEntranceView(r17.getItemView());
        r7.setGameFirstEntType(12);
        r7.setGameSecondEntType(r3);
        AModuleData r9 = r2.moduleData;
        if (r9 != null) goto L30;
        int r10 = 0;
    L31:
        r7.setGameThirdEntType(r10);
        if ((r17 instanceof CoinGradeItemData) == false) goto L34;
        r7.setCoinGradeInfo(((CoinGradeItemData) r17).getCoinGradeInfo());
    L34:
        boolean r11 = r17 instanceof MyGameItemData;
        if (r11 == true) goto L37;
    L39:
        r7.setFirstEntType(FirstEntType.GAME_TAB.getValue());
        AModuleData r12 = r2.moduleData;
        if (r12 == null) goto L42;
        r7.setSecEntType(String.valueOf(r12.tabId));
    L42:
        r7.setOpenGameSource(r2.gameOpenSource);
        r7.recommendToken = r2.recommendToken;
        c().startGame(r4.gid, r7);
        if (r11 == false) goto L73;
        boolean r13 = ((com.yy.hiyo.gamelist.base.service.mygame.a) ServiceManagerProxy.getService(com.yy.hiyo.gamelist.base.service.mygame.a.class)).rJ(r4.gid);
        com.yy.yylite.commonbase.hiido.a r14 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "game_start_click").p("gid", r4.gid);
        if (r13 == false) goto L47;
        r5 = "1";
    L47:
        com.yy.yylite.commonbase.hiido.i.O(r14.p("if_collect_game", r5));
        goto L73
    L37:
        if (r4.isGoldMode() == false) goto L39;
        r7.setCoinGradeInfo(((com.yy.hiyo.coins.base.g) ServiceManagerProxy.getService(com.yy.hiyo.coins.base.g.class)).kK());
        goto L39
    L30:
        r10 = (int) r9.tabId;
    L48:
        com.yy.hiyo.gamelist.home.listener.c r15 = c();
        AModuleData r16 = r2.moduleData;
        if (r16 != null) goto L51;
        boolean r18 = false;
        int r19 = 0;
    L52:
        r15.enterGameMiddlePage(r4, r18, r3, r19);
        goto L73
    L51:
        r19 = (int) r16.tabId;
        r18 = false;
        goto L52
    L53:
        h0 r20 = (h0) ServiceManagerProxy.getService(h0.class);
        if (r20 == null) goto L73;
        String r21 = r2.jumpUri;
        if (p1.E(r21) == false) goto L59;
        r21 = r4.getJumpUri();
    L59:
        if (p1.E(r21) == true) goto L61;
        ((com.yy.hiyo.game.kvomodule.b) com.yy.appbase.kvomodule.e.i(com.yy.hiyo.game.kvomodule.b.class)).r0(r2.getGid(), r4);
        WebEnvSettings r22 = new WebEnvSettings();
        r22.originUrl = r21;
        r22.url = b(r21);
        r22.backBtnResId = R.drawable.nav_back_white;
        r22.usePageTitle = false;
        r22.isFullScreen = true;
        r22.disablePullRefresh = true;
        r20.loadUrl(r22);
        return;
    L61:
        com.yy.base.logger.m.w("NewGameRoute", "onHomeCardClicked MODE_NONE jumpUrl is null, gid: %s", new Object[]{r2.getGid()});
        return;
    L62:
        com.yy.base.logger.m.d("NewGameRoute", "game info null, %s", new Object[]{r2});
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.tips_game_not_support), 0);
        ((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).fetchHomeGameStatics(true);
        return;
    }
}
