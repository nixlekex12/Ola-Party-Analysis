package com.yy.hiyo.wallet.redpacket.room.bro;

import androidx.annotation.NonNull;
import com.yy.base.logger.m;
import com.yy.hiyo.proto.callback.e;
import com.yy.hiyo.proto.callback.f;
import com.yy.hiyo.proto.r;
import net.ihago.money.api.redpacket.PacketNotify;
import net.ihago.money.api.redpacket.RainNotify;
import net.ihago.money.api.redpacket.RoomMsgNotify;
import net.ihago.money.api.redpacket.Uri;
import net.ihago.money.api.redpacket.UserGrabNotify;
import net.ihago.money.api.redpacket.UserJoinNotify;

/* JADX INFO: loaded from: classes9.dex */
public class c {
    private com.yy.hiyo.wallet.redpacket.room.bro.a a;
    private f<PacketNotify> b;

    class a implements f<PacketNotify> {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NonNull PacketNotify r6) {
            m.l("FTRedPacketBro", "mPacketNotify", new Object[0]);
            Uri r1 = r6.uri;
            if (r1 != Uri.UriRainNotify) goto L7;
            RainNotify r7 = r6.rain_notify;
            m.l("FTRedPacketBro", "mPacketNotify rainNotify roomId: %s", new Object[]{r7.roomid});
            c r0 = this.a;
            String r2 = r7.roomid;
            Object r8 = r7;
        L5:
            c.a(r0, r2, r8);
            return;
        L7:
            if (r1 != Uri.UriUserJoinNotify) goto L10;
            UserJoinNotify r9 = r6.user_join_notify;
            m.l("FTRedPacketBro", "mPacketNotify joinNotify roomId: %s", new Object[]{r9.roomid});
            r0 = this.a;
            r2 = r9.roomid;
            r8 = r9;
            goto L5
        L10:
            if (r1 != Uri.UriRoomMsgNotify) goto L13;
            RoomMsgNotify r10 = r6.room_msg_notify;
            m.l("FTRedPacketBro", "mPacketNotify msgNotify roomId: %s", new Object[]{r10.roomid});
            r0 = this.a;
            r2 = r10.roomid;
            r8 = r10;
            goto L5
        L13:
            if (r1 != Uri.UriUserGrabNotify) goto L16;
            UserGrabNotify r11 = r6.user_grab_notify;
            m.l("FTRedPacketBro", "mPacketNotify userGrabNotify roomId: %s", new Object[]{r11.roomid});
            r0 = this.a;
            r2 = r11.roomid;
            r8 = r11;
            goto L5
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public String h1() {
            return "net.ihago.money.api.redpacket";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(@NonNull Object r1) {
            a((PacketNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    public c(com.yy.hiyo.wallet.redpacket.room.bro.a r2) {
        this.b = new a(this);
        this.a = r2;
        r.o().B(this.b);
    }

    static /* synthetic */ void a(c r0, String r1, Object r2) {
        r0.b(r1, r2);
    }

    private <T> void b(String r2, T r3) {
        if (this.a == null) goto L6;
        b r0 = new b(r2, r3);
        this.a.b(r0);
        return;
    }
}
