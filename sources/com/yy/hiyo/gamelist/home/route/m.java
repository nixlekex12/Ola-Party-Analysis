package com.yy.hiyo.gamelist.home.route;

import android.os.Message;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.gamelist.home.adapter.item.roomgamematch.RoomGameMatchItem;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class m extends a {
    public m() {
    }

    @Override // com.yy.hiyo.gamelist.home.route.a
    public boolean a(@Nullable com.yy.hiyo.gamelist.base.bean.d r5) {
        if (r5 != null) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (r2 == true) goto L24;
        if (r5 != null) goto L11;
    L13:
        boolean r3 = false;
    L14:
        if (r3 == true) goto L25;
        if (r5 != null) goto L17;
    L19:
        boolean r6 = false;
    L20:
        if (r6 == true) goto L26;
        return false;
    L26:
        return true;
    L17:
        if (r5.getItemType() != 20042) goto L19;
        r6 = true;
        goto L20
    L25:
        return true;
    L11:
        if (r5.getItemType() != 20041) goto L13;
        r3 = true;
        goto L14
    L24:
        return true;
    L5:
        if (r5.getItemType() != 10011) goto L7;
        r2 = true;
        goto L8
    }

    @Override // com.yy.hiyo.gamelist.home.route.a
    public void d(@Nullable com.yy.hiyo.gamelist.base.bean.d r8) {
        if (r8 == null) goto L4;
        Integer r0 = Integer.valueOf(r8.getItemType());
    L6:
        if (r0 != null) goto L9;
    L12:
        boolean r1 = true;
        if (r0 == null) goto L19;
        if (r0.intValue() != 20042) goto L19;
    L25:
        if (r1 == false) goto L28;
        v.r().e(com.yy.appbase.a.m.e, new com.yy.hiyo.gamelist.home.roogamematch.f.a());
        com.yy.yylite.commonbase.hiido.a r9 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "more_click");
    L11:
        com.yy.yylite.commonbase.hiido.i.O(r9);
        return;
    L28:
        return;
    L19:
        if (r0 != null) goto L22;
    L24:
        r1 = false;
        goto L25
    L22:
        if (r0.intValue() != 10011) goto L24;
    L9:
        if (r0.intValue() != 20041) goto L12;
        Intrinsics.f(r8, "null cannot be cast to non-null type com.yy.hiyo.gamelist.home.adapter.item.roomgamematch.RoomGameMatchItem");
        RoomGameMatchItem r10 = (RoomGameMatchItem) r8;
        com.yy.hiyo.gamelist.home.roogamematch.bean.c r2 = r10.getRoomGamePlayerItem();
        String r3 = r2.b();
        Message r4 = Message.obtain();
        r4.what = com.yy.appbase.a.d.f;
        EnterParam r5 = EnterParam.obtain(r3, EnterParam.e.d);
        r5.roomGameMatchUid = r2.i();
        r5.roomGameMatchAvatar = r2.j();
        r5.roomGameMatchNick = r2.k();
        r4.obj = r5;
        v.r().v(r4);
        r9 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "player_avatar_click").p("roomid", r2.b()).p("playeruid", String.valueOf(r2.i())).p("playerplace", String.valueOf(r10.getAdapterPos())).p("playergid", r2.g());
        goto L11
    L4:
        r0 = null;
        goto L6
    }
}
