package com.yy.hiyo.gamelist.home.adapter;

import androidx.annotation.NonNull;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.common.internal.RequestManager;
import com.yy.hiyo.gamelist.home.adapter.item.bbsdiscoverpeople.BbsDiscoverPeopleItemPresenter;
import com.yy.hiyo.gamelist.home.adapter.item.bbspost.BbsPostItemMorePresenter;
import com.yy.hiyo.gamelist.home.adapter.item.bbspost.h;
import com.yy.hiyo.gamelist.home.adapter.item.gamecategory.GameCategoryPresenter;
import com.yy.hiyo.gamelist.home.adapter.item.room.i;
import com.yy.hiyo.gamelist.home.adapter.item.room.m;
import com.yy.hiyo.gamelist.home.adapter.item.room.p;
import com.yy.hiyo.gamelist.home.adapter.item.room.r;
import com.yy.hiyo.gamelist.home.adapter.item.room.u;
import com.yy.hiyo.gamelist.home.adapter.module.partygame.j;
import com.yy.hiyo.gamelist.home.data.parse.BbsTagItemPresenter;
import com.yy.hiyo.gamelist.home.data.parse.FlipperEntryPresenter;
import com.yy.hiyo.gamelist.home.data.parse.n;
import com.yy.hiyo.gamelist.home.data.parse.v;
import com.yy.hiyo.gamelist.home.data.parse.w0;
import com.yy.hiyo.gamelist.home.data.parse.y0;
import com.yy.hiyo.gamelist.home.tag.k;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class a {
    private static final Map<Integer, Class<? extends com.yy.hiyo.gamelist.home.adapter.item.a>> a = null;

    static {
        HashMap r12 = new HashMap();
        a = r12;
        r12.put(Integer.valueOf(HwBuildEx.VersionCodes.CUR_DEVELOPMENT), com.yy.hiyo.gamelist.home.adapter.module.banner.a.class);
        r12.put(10001, com.yy.hiyo.gamelist.home.adapter.module.grid.b.class);
        r12.put(10002, com.yy.hiyo.gamelist.home.adapter.module.linear.e.class);
        r12.put(10003, com.yy.hiyo.gamelist.home.adapter.module.grid.sub.a.class);
        r12.put(10004, com.yy.hiyo.gamelist.home.adapter.module.linear.sub.a.class);
        r12.put(10005, com.yy.hiyo.gamelist.home.adapter.module.mix.b.class);
        r12.put(10006, com.yy.hiyo.gamelist.home.adapter.module.coin.a.class);
        r12.put(10029, com.yy.hiyo.gamelist.home.adapter.module.coingradegame.a.class);
        r12.put(10007, h.class);
        r12.put(10008, com.yy.hiyo.gamelist.home.adapter.module.horizon.b.class);
        r12.put(10009, com.yy.hiyo.gamelist.home.adapter.module.coinnew.f.class);
        r12.put(10010, com.yy.hiyo.gamelist.home.adapter.module.linear.a.class);
        r12.put(10023, com.yy.hiyo.gamelist.home.adapter.item.follower.b.class);
        r12.put(Integer.valueOf(RequestManager.NOTIFY_CONNECT_SUCCESS), com.yy.hiyo.gamelist.home.adapter.module.horizon.f.class);
        r12.put(Integer.valueOf(RequestManager.NOTIFY_CONNECT_FAILED), w0.class);
        r12.put(10014, n.class);
        r12.put(10015, com.yy.hiyo.gamelist.home.adapter.item.big.c.class);
        r12.put(10016, com.yy.hiyo.gamelist.home.adapter.item.listentogether.e.class);
        r12.put(10017, com.yy.hiyo.gamelist.home.adapter.module.rubygame.b.class);
        r12.put(10018, com.yy.hiyo.gamelist.home.adapter.item.bbsdiscoverpeople.a.class);
        r12.put(10019, com.yy.hiyo.gamelist.home.adapter.module.videogame.b.class);
        r12.put(10024, com.yy.hiyo.gamelist.home.adapter.module.minirank.b.class);
        r12.put(10025, p.class);
        r12.put(10026, p.class);
        r12.put(10027, k.class);
        r12.put(10028, com.yy.hiyo.gamelist.home.adapter.module.gamewithuser.module.b.class);
        r12.put(10030, com.yy.hiyo.gamelist.home.adapter.module.recommend.e.class);
        r12.put(20001, com.yy.hiyo.gamelist.home.adapter.item.friend.a.class);
        r12.put(20002, r.class);
        r12.put(20022, r.class);
        r12.put(20044, i.class);
        r12.put(20045, i.class);
        r12.put(20003, com.yy.hiyo.gamelist.home.adapter.item.tag.a.class);
        r12.put(20004, com.yy.hiyo.gamelist.home.adapter.item.single.b.class);
        r12.put(20007, com.yy.hiyo.gamelist.home.adapter.item.quarter.c.class);
        r12.put(20008, com.yy.hiyo.gamelist.home.adapter.item.discovery.d.class);
        r12.put(20009, com.yy.hiyo.gamelist.home.adapter.item.pwf.b.class);
        r12.put(20011, com.yy.hiyo.gamelist.home.adapter.item.ad.a.class);
        r12.put(30000, com.yy.hiyo.gamelist.home.adapter.item.nosupport.a.class);
        r12.put(29999, com.yy.hiyo.gamelist.home.adapter.item.space.a.class);
        r12.put(20013, com.yy.hiyo.gamelist.home.adapter.item.more.h.class);
        r12.put(20014, com.yy.hiyo.gamelist.home.adapter.item.favorite.a.class);
        r12.put(20047, com.yy.hiyo.gamelist.home.adapter.item.favorite.a.class);
        r12.put(20015, com.yy.hiyo.gamelist.home.adapter.item.room.game.c.class);
        r12.put(20017, com.yy.hiyo.gamelist.home.adapter.item.socialmedia.a.class);
        r12.put(20018, com.yy.hiyo.gamelist.home.adapter.item.topgame.a.class);
        r12.put(20019, com.yy.hiyo.gamelist.home.adapter.item.bannergame.b.class);
        r12.put(20020, BbsTagItemPresenter.class);
        r12.put(20049, BbsTagItemPresenter.class);
        r12.put(20021, com.yy.hiyo.gamelist.home.adapter.item.bbspost.g.class);
        r12.put(20027, com.yy.hiyo.gamelist.home.adapter.item.bbspost.g.class);
        r12.put(20050, com.yy.hiyo.gamelist.home.adapter.item.bbspost.g.class);
        r12.put(20023, FlipperEntryPresenter.class);
        r12.put(20024, FlipperEntryPresenter.class);
        r12.put(20025, BbsPostItemMorePresenter.class);
        r12.put(20030, y0.class);
        r12.put(20033, com.yy.hiyo.gamelist.home.adapter.item.quarter.c.class);
        r12.put(20035, GameCategoryPresenter.class);
        r12.put(20036, com.yy.hiyo.gamelist.home.adapter.item.rank.b.class);
        r12.put(20037, v.class);
        r12.put(20038, com.yy.hiyo.gamelist.home.adapter.item.big.b.class);
        r12.put(20034, com.yy.hiyo.gamelist.home.adapter.item.single.b.class);
        r12.put(20040, u.class);
        r12.put(20043, u.class);
        r12.put(20041, com.yy.hiyo.gamelist.home.adapter.item.roomgamematch.a.class);
        r12.put(20042, com.yy.hiyo.gamelist.home.adapter.item.roomgamematch.d.class);
        r12.put(20005, com.yy.hiyo.gamelist.home.adapter.item.gamecard.c.class);
        r12.put(20028, com.yy.hiyo.gamelist.home.adapter.item.listentogether.d.class);
        r12.put(20046, com.yy.hiyo.gamelist.home.adapter.item.rubygame.b.class);
        r12.put(20048, BbsDiscoverPeopleItemPresenter.class);
        r12.put(20051, com.yy.hiyo.gamelist.home.adapter.item.videogame.c.class);
        r12.put(20052, com.yy.hiyo.gamelist.home.adapter.item.gameevaluate.c.class);
        r12.put(10020, j.class);
        r12.put(20053, com.yy.hiyo.gamelist.home.adapter.item.follower.a.class);
        r12.put(20055, com.yy.hiyo.gamelist.home.adapter.item.follower.a.class);
        r12.put(20054, com.yy.hiyo.gamelist.home.adapter.item.follower.a.class);
        r12.put(20056, com.yy.hiyo.gamelist.home.adapter.item.minirank.b.class);
        r12.put(20057, m.class);
        r12.put(20059, m.class);
        r12.put(20058, m.class);
        r12.put(20060, com.yy.hiyo.gamelist.home.adapter.module.gamewithuser.item.b.class);
        r12.put(20061, com.yy.hiyo.gamelist.home.adapter.item.mygame.b.class);
        r12.put(20062, com.yy.hiyo.gamelist.home.adapter.item.coingradegame.a.class);
        r12.put(20063, com.yy.hiyo.gamelist.home.adapter.item.operategame.a.class);
        r12.put(20064, com.yy.hiyo.gamelist.home.adapter.item.withfriends.d.class);
        r12.put(20065, com.yy.hiyo.gamelist.home.adapter.item.gamegrowth.b.class);
        r12.put(29998, com.yy.hiyo.gamelist.home.nativead.d.class);
    }

    @NonNull
    public static <T extends com.yy.hiyo.gamelist.home.adapter.item.a> T a(int r3) {
        Class<? extends com.yy.hiyo.gamelist.home.adapter.item.a> r0 = a.get(Integer.valueOf(r3));
        if (r0 != null) goto L12;
    L10:
        com.yy.base.logger.m.d("FTHomePage.List HomeItemFactory", "createItemPresenter presenter is null with type: %d", new Object[]{Integer.valueOf(r3)});
        return new com.yy.hiyo.gamelist.home.adapter.item.nosupport.a();
    L12:
        return (T) r0.newInstance();
    L8:
        e = move-exception;
        com.yy.base.logger.m.e("FTHomePage.List HomeItemFactory", e);
        goto L10
    }
}
