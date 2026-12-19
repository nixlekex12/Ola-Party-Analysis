package com.yy.hiyo.component.publicscreen.msg;

import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class GrabPacketMsg extends BaseImMsg implements com.yy.hiyo.channel.cbase.publicscreen.msg.d {

    @Nullable
    private com.yy.hiyo.wallet.base.revenue.redpacket.room.c packetMsg;

    public GrabPacketMsg() {
    }

    public /* bridge */ /* synthetic */ String getLocalType() {
        return com.yy.hiyo.channel.cbase.publicscreen.msg.c.a(this);
    }

    @Nullable
    public final com.yy.hiyo.wallet.base.revenue.redpacket.room.c getPacketMsg() {
        return this.packetMsg;
    }

    @Override // com.yy.hiyo.channel.publicscreen.BaseImMsg
    @Nullable
    public CharSequence getSessionTips() {
        return null;
    }

    public final void setPacketMsg(@Nullable com.yy.hiyo.wallet.base.revenue.redpacket.room.c r1) {
        this.packetMsg = r1;
    }
}
