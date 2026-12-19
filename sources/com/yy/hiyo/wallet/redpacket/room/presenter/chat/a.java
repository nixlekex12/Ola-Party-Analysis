package com.yy.hiyo.wallet.redpacket.room.presenter.chat;

import android.graphics.Color;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.d;
import com.yy.hiyo.wallet.redpacket.room.presenter.c;
import com.yy.weight.span.ChainSpan;
import com.yy.weight.span.f;
import java.util.Iterator;
import net.ihago.money.api.redpacket.PacketInfo;
import net.ihago.money.api.redpacket.RoomMsgNotify;
import net.ihago.money.api.redpacket.UserGrabNotify;
import net.ihago.money.api.redpacket.UserJoinNotify;

/* JADX INFO: loaded from: classes9.dex */
public class a implements c {
    private d a;
    private com.yy.hiyo.wallet.base.revenue.redpacket.room.c.InterfaceC2468c b;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.redpacket.room.presenter.chat.a$a, reason: collision with other inner class name */
    class C2546a implements com.yy.base.callback.a<Spannable> {
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.redpacket.room.c.b a;
        final /* synthetic */ a b;

        C2546a(a r1, com.yy.hiyo.wallet.base.revenue.redpacket.room.c.b r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(Spannable r3) {
            a.a(this.b, r3, this.a);
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Spannable r1) {
            a(r1);
        }
    }

    class b implements com.yy.base.callback.a<Spannable> {
        final /* synthetic */ com.yy.hiyo.wallet.base.revenue.redpacket.room.c.b a;
        final /* synthetic */ a b;

        b(a r1, com.yy.hiyo.wallet.base.revenue.redpacket.room.c.b r2) {
            this.b = r1;
            this.a = r2;
        }

        public void a(Spannable r3) {
            a.a(this.b, r3, this.a);
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Spannable r1) {
            a(r1);
        }
    }

    public a() {
    }

    static /* synthetic */ void a(a r0, Spannable r1, com.yy.hiyo.wallet.base.revenue.redpacket.room.c.b r2) {
        r0.d(r1, r2);
    }

    private void d(Spannable r1, com.yy.hiyo.wallet.base.revenue.redpacket.room.c.b r2) {
        r2.l(r1);
        d r3 = this.a;
        if (r3 == null) goto L6;
        r3.b().m9(r2.h());
        return;
    }

    private void e(com.yy.hiyo.wallet.base.revenue.redpacket.room.c.b r6, int r7, String r8) {
        String r1 = p1.o("%s  >", new Object[]{x0.k(R.string.btn_packet_chat_detail)});
        ChainSpan.L().append(x0.l(r7, new Object[]{r8})).d().d().e().w(r1, new Object[]{f.d().e(13).c(Color.parseColor("#FFFED77A")).b()}).g().y(new b(this, r6)).build();
    }

    private com.yy.hiyo.wallet.base.revenue.redpacket.room.c.b f(PacketInfo r5, int r6) {
        String r0 = r5.sender_avatar;
        if (r6 != 2) goto L5;
        long r1 = 0;
    L7:
        return com.yy.hiyo.wallet.base.revenue.redpacket.room.c.h().j(r0).i(R.drawable.icon_packet_chat).m(r5.id).n(r6).o(r1).k(this.b);
    L5:
        r1 = r5.sender.longValue();
        goto L7
    }

    private String g(PacketInfo r1) {
        return r1.sender_nick;
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.c
    public void b(Object r7) {
        if ((r7 instanceof RoomMsgNotify) == false) goto L7;
        PacketInfo r8 = ((RoomMsgNotify) r7).packet_info;
    L5:
        k(r8);
        return;
    L7:
        if ((r7 instanceof UserJoinNotify) == false) goto L20;
        UserJoinNotify r9 = (UserJoinNotify) r7;
        Iterator<PacketInfo> r0 = r9.packets.iterator();
    L10:
        if (r0.hasNext() == false) goto L15;
        PacketInfo r1 = r0.next();
        m.l("FTRedPacketMsgPresenter", "onReceiveBro join list packetId: %s", new Object[]{r1.id});
        if (com.yy.hiyo.wallet.redpacket.a.a(r1) == true) goto L13;
        j(r1);
        goto L10
    L13:
        k(r1);
        goto L10
    L15:
        m.l("FTRedPacketMsgPresenter", "onReceiveBro join RecPacket packetId: %s", new Object[]{r9.rec_packet.id});
        boolean r2 = com.yy.hiyo.wallet.redpacket.a.a(r9.rec_packet);
        r8 = r9.rec_packet;
        if (r2 == true) goto L5;
        j(r8);
        return;
    L20:
        if ((r7 instanceof UserGrabNotify) == false) goto L31;
        i((UserGrabNotify) r7);
        return;
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.c
    public void c(d r1) {
        this.a = r1;
    }

    public void h(PacketInfo r5) {
        if (r5 != null) goto L6;
        m.d("FTRedPacketMsgPresenter", "gotPacketMsg PacketInfo is null", new Object[0]);
        return;
    L6:
        m.l("FTRedPacketMsgPresenter", "gotPacketMsg packetId: %s", new Object[]{r5.id});
        e(f(r5, 2), R.string.short_summary_packet_got, g(r5));
        d r6 = this.a;
        if (r6 != null) goto L9;
        String r7 = "";
    L10:
        com.yy.hiyo.wallet.prop.gift.statis.a.X(r7);
        return;
    L9:
        r7 = r6.c();
        goto L10
    }

    public void i(UserGrabNotify r7) {
        m.l("FTRedPacketMsgPresenter", "grabMyPacket packetId: %s", new Object[]{r7.packet_id});
        com.yy.hiyo.wallet.base.revenue.redpacket.room.c.b r1 = com.yy.hiyo.wallet.base.revenue.redpacket.room.c.h().j(r7.winner_avatar).i(R.drawable.icon_packet_chat).m(r7.packet_id).n(4).o(r7.winner_uid.longValue()).k(this.b);
        ChainSpan.L().append(x0.l(R.string.summary_grab_my_packet, new Object[]{r7.winner_nick, r7.sender_nick})).y(new C2546a(this, r1)).build();
        d r8 = this.a;
        if (r8 != null) goto L5;
        String r9 = "";
    L6:
        com.yy.hiyo.wallet.prop.gift.statis.a.W(r9);
        return;
    L5:
        r9 = r8.c();
        goto L6
    }

    public void j(PacketInfo r6) {
        if (r6 != null) goto L6;
        m.d("FTRedPacketMsgPresenter", "packetRainFinish PacketInfo is null", new Object[0]);
        return;
    L6:
        m.l("FTRedPacketMsgPresenter", "packetRainFinish packetId: %s", new Object[]{r6.id});
        e(f(r6, 1), R.string.short_summary_packet_rain_finish, g(r6));
        d r7 = this.a;
        if (r7 != null) goto L9;
        String r8 = "";
    L10:
        com.yy.hiyo.wallet.prop.gift.statis.a.V(r8);
        return;
    L9:
        r8 = r7.c();
        goto L10
    }

    public void k(PacketInfo r6) {
        if (r6 != null) goto L5;
    L19:
        m.d("FTRedPacketMsgPresenter", "remainPacketChatMsg PacketInfo is null", new Object[0]);
        return;
    L5:
        if (this.a == null) goto L19;
        com.yy.hiyo.wallet.base.revenue.redpacket.room.c.InterfaceC2468c r2 = this.b;
        if (r2 != null) goto L10;
    L13:
        m.l("FTRedPacketMsgPresenter", "remainPacketChatMsg packetId: %s", new Object[]{r6.id});
        com.yy.hiyo.wallet.base.revenue.redpacket.room.c.b r0 = f(r6, 3);
        r0.l(new SpannableStringBuilder(x0.l(R.string.short_summary_sending_packet, new Object[]{g(r6)})));
        this.a.b().m9(r0.h());
        d r7 = this.a;
        if (r7 != null) goto L16;
        String r8 = "";
    L17:
        com.yy.hiyo.wallet.prop.gift.statis.a.b0(r8);
        return;
    L16:
        r8 = r7.c();
        goto L17
    L10:
        if (r2.e(r6.id) == false) goto L13;
        m.l("FTRedPacketMsgPresenter", "remainPacketChatMsg had grab packet, packetId: %s", new Object[]{r6.id});
    }

    public void l(com.yy.hiyo.wallet.base.revenue.redpacket.room.c.InterfaceC2468c r1) {
        this.b = r1;
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.c
    public /* synthetic */ void onDestroy() {
        com.yy.hiyo.wallet.redpacket.room.presenter.b.a(this);
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.c
    public /* synthetic */ void onPause() {
        com.yy.hiyo.wallet.redpacket.room.presenter.b.b(this);
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.c
    public /* synthetic */ void t(ViewGroup r1) {
        com.yy.hiyo.wallet.redpacket.room.presenter.b.d(this, r1);
    }
}
