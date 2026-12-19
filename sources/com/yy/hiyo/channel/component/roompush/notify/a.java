package com.yy.hiyo.channel.component.roompush.notify;

import com.yy.base.utils.p1;
import net.ihago.money.api.broadcast.MoneyBroadCast;

/* JADX INFO: loaded from: classes6.dex */
public class a extends com.yy.hiyo.mvp.base.b<MoneyBroadCast> {
    private String h;

    public a(String r1) {
        this.h = r1;
    }

    @Override // com.yy.hiyo.proto.notify.b
    public String h1() {
        return "net.ihago.money.api.broadcast";
    }

    @Override // com.yy.hiyo.mvp.base.b
    protected /* bridge */ /* synthetic */ boolean i(MoneyBroadCast r1) {
        return j(r1);
    }

    protected boolean j(MoneyBroadCast r5) {
        if (r5 != null) goto L5;
    L21:
        return false;
    L5:
        if (r5.header.__isDefaultInstance() == true) goto L21;
        if (r5.roomid_online.__isDefaultInstance() == true) goto L13;
        if (p1.k(this.h, r5.header.roomid) == false) goto L13;
        return true;
    L13:
        if (r5.all_room_online.__isDefaultInstance() == true) goto L16;
        return true;
    L16:
        if (r5.svga_broadcast.__isDefaultInstance() == true) goto L19;
        return true;
    L19:
        if (r5.svga_broadcast_new.__isDefaultInstance() == true) goto L21;
        return true;
    }
}
