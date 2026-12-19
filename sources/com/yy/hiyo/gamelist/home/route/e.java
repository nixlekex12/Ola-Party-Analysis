package com.yy.hiyo.gamelist.home.route;

import android.os.Message;
import android.text.TextUtils;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.utils.r;
import com.yy.framework.core.v;
import com.yy.hiyo.gamelist.home.adapter.item.favourite.FavoriteModuleData;
import com.yy.hiyo.gamelist.home.adapter.item.room.RoomCategoryPartData;
import com.yy.hiyo.gamelist.home.adapter.module.AModuleData;
import com.yy.hiyo.gamelist.home.tag.GameCategoryListModuleData;
import com.yy.hiyo.newchannellist.TabType;
import net.ihago.rec.srv.home.TabTypeEnum;
import net.ihago.rec.srv.home.TabUIType;

/* JADX INFO: loaded from: classes8.dex */
public class e extends a {
    public e() {
    }

    @Override // com.yy.hiyo.gamelist.home.route.a
    public boolean a(com.yy.hiyo.gamelist.base.bean.d r7) {
        if ((r7 instanceof AModuleData) == false) goto L10;
        long r2 = ((AModuleData) r7).tabUiType;
        if (r2 != TabUIType.TabUITypeBannerRoom.getValue()) goto L7;
        return false;
    L7:
        if (r2 == TabUIType.TabUITypeTags.getValue()) goto L12;
        return true;
    L12:
        return false;
    L10:
        return false;
    }

    @Override // com.yy.hiyo.gamelist.home.route.a
    public void d(com.yy.hiyo.gamelist.base.bean.d r9) {
        AModuleData r1 = (AModuleData) r9;
        if (TextUtils.isEmpty(r1.jumpUri) == true) goto L9;
        i0 r10 = (i0) ServiceManagerProxy.c().U(i0.class);
        if (r1.tabUiType != TabUIType.TabUITypeChannelClientEntrance.getValue()) goto L7;
        r10.oe(r1.jumpUri, 2);
        return;
    L7:
        String r0 = r1.jumpUri;
    L8:
        r10.nO(r0);
        return;
    L9:
        boolean r4 = true;
        if ((r9 instanceof RoomCategoryPartData) == false) goto L22;
        com.yy.hiyo.newhome.v5.d r2 = (com.yy.hiyo.newhome.v5.d) ServiceManagerProxy.getService(com.yy.hiyo.newhome.v5.d.class);
        if (r2 != null) goto L14;
        return;
    L14:
        if (((RoomCategoryPartData) r9).getToTab() == 5) goto L18;
        r4 = false;
    L18:
        if (r4 == false) goto L20;
        TabType r3 = TabType.LIVE;
    L21:
        r2.m5(r3, null);
        return;
    L20:
        r3 = TabType.HOT;
        goto L21
    L22:
        TabTypeEnum r5 = r1.typeEnum;
        if (r5 != TabTypeEnum.TabFriendInRoom) goto L26;
        v.r().a(com.yy.hiyo.channel.b.C);
        return;
    L26:
        if (r5 != TabTypeEnum.TabHot_3_19) goto L28;
    L43:
        r10 = (i0) ServiceManagerProxy.getService(i0.class);
        if (r10 == null) goto L56;
        r0 = "hago://game/page/categories?gid=" + r1.itemId;
        goto L8
    L56:
        return;
    L28:
        if (r5 == TabTypeEnum.TabNewbieMustPlay_3_19) goto L43;
        if ((r1 instanceof GameCategoryListModuleData) == true) goto L43;
        if ((r9 instanceof FavoriteModuleData) == false) goto L35;
        v.r().e(com.yy.appbase.a.m.d, ((FavoriteModuleData) r9).getDataCenter());
        return;
    L35:
        AModuleData r11 = r1.morePageData();
        if (r11 != null) goto L38;
        return;
    L38:
        if (r.t(r11.tagIds) != 1) goto L42;
        String r12 = r11.tagIds.get(0);
        i0 r6 = (i0) ServiceManagerProxy.getService(i0.class);
        if (r6 == null) goto L53;
        r6.nO(String.format("hago://game/page/categories?gid=%s&tid=%s", new Object[]{r1.itemId, r12}));
        return;
    L53:
        return;
    L42:
        Message r7 = Message.obtain();
        r7.what = com.yy.framework.core.d.SHOW_HOME_ITEM_ENTRANCE;
        r7.obj = r11;
        v.r().v(r7);
    }
}
