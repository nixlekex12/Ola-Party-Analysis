package com.yy.hiyo.gamelist.home.route;

import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.appbase.service.i0;
import com.yy.appbase.thirdreport.ThirdTrackEvent;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.base.utils.t1;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.gamelist.home.adapter.item.AGameItemData;
import com.yy.hiyo.gamelist.home.adapter.item.AItemData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.adapter.module.banner.BannerItemData;
import com.yy.hiyo.gamelist.home.adapter.module.coin.CoinBannerItemData;
import com.yy.webservice.WebEnvSettings;

/* JADX INFO: loaded from: classes8.dex */
public class k extends a {
    public k() {
    }

    @Override // com.yy.hiyo.gamelist.home.route.a
    public boolean a(com.yy.hiyo.gamelist.base.bean.d r3) {
        if (r3.getItemType() != 20000) goto L5;
    L12:
        return true;
    L5:
        if ((r3 instanceof AGameItemData) == false) goto L11;
        AGameItemData r4 = (AGameItemData) r3;
        if (r4.dataType != 3) goto L11;
        if (r4.useJumpUri() == true) goto L12;
    L11:
        return false;
    }

    @Override // com.yy.hiyo.gamelist.home.route.a
    public void d(com.yy.hiyo.gamelist.base.bean.d r7) {
        boolean r0 = r7 instanceof AGameItemData;
        String r1 = "";
        if (r0 == false) goto L6;
        String r2 = ((AGameItemData) r7).jumpUri;
    L20:
        if (r.e(r2) == false) goto L22;
        return;
    L22:
        if (com.yy.base.env.a.b(r2) == false) goto L30;
        String r3 = t1.a(r2, "in_ddl_source", "GAME_TAB");
        if (r0 == false) goto L29;
        AModuleData r4 = ((AGameItemData) r7).moduleData;
        if (r4 == null) goto L29;
        if (r4 == null) goto L29;
        r3 = t1.a(r3, "dl_param_1", r4.tabId + "");
    L29:
        ((i0) ServiceManagerProxy.d().U(i0.class)).nO(r3);
    L32:
        if ((r7 instanceof CoinBannerItemData) == false) goto L34;
        com.yy.hiyo.gamelist.home.adapter.module.coin.b.a.a(((CoinBannerItemData) r7).itemId);
    L38:
        com.yy.appbase.thirdreport.h.a.f(new ThirdTrackEvent(ThirdTrackEvent.m));
        return;
    L34:
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "game_click");
        if ((r7 instanceof AItemData) == false) goto L37;
        r1 = ((AItemData) r7).contentId;
    L37:
        com.yy.yylite.commonbase.hiido.i.O(r5.p("gid", r1));
        goto L38
    L30:
        WebEnvSettings r6 = new WebEnvSettings();
        r6.originUrl = r2;
        r6.url = b(r2);
        r6.backBtnResId = R.drawable.nav_back_white;
        r6.usePageTitle = false;
        r6.isFullScreen = true;
        r6.disablePullRefresh = true;
        ((h0) ServiceManagerProxy.d().U(h0.class)).loadUrl(r6);
        goto L32
    L6:
        if ((r7 instanceof BannerItemData) == false) goto L18;
        BannerItemData r8 = (BannerItemData) r7;
        String r9 = r8.jumpUri;
        if (p1.E(r9) == false) goto L14;
        com.yy.hiyo.game.service.i r10 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
        if (r10 == null) goto L14;
        GameInfo r11 = r10.getGameInfoByGid(r8.itemId);
        if (r11 == null) goto L14;
        r9 = r11.getJumpUri();
        r8.jumpUri = r9;
    L14:
        GameInfo r12 = r8.buildGameInfo();
        if (r12 == null) goto L17;
        ((com.yy.hiyo.game.kvomodule.b) com.yy.appbase.kvomodule.e.i(com.yy.hiyo.game.kvomodule.b.class)).r0(r12.getGid(), r12);
    L17:
        r2 = r9;
        goto L20
    L18:
        r2 = "";
        goto L20
    }
}
