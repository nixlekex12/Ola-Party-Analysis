package com.yy.hiyo.wallet.redpacket.room.presenter.grab;

import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.logger.m;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.wallet.base.revenue.redpacket.room.bean.d;
import com.yy.hiyo.wallet.redpacket.room.presenter.c;
import com.yy.hiyo.wallet.redpacket.room.presenter.e;
import java.util.HashMap;
import java.util.Map;
import net.ihago.money.api.redpacket.Code;
import net.ihago.money.api.redpacket.GetPacketInfoReq;
import net.ihago.money.api.redpacket.GetPacketInfoRes;
import net.ihago.money.api.redpacket.GrabOrigin;
import net.ihago.money.api.redpacket.GrabPacketReq;
import net.ihago.money.api.redpacket.GrabPacketRes;
import net.ihago.money.api.redpacket.PacketInfo;

/* JADX INFO: loaded from: classes9.dex */
public class a implements c {
    private d a;
    private final Map<String, GrabPacketState> b;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.redpacket.room.presenter.grab.a$a, reason: collision with other inner class name */
    class C2551a extends k<GrabPacketRes> {
        final /* synthetic */ com.yy.appbase.callback.b g;
        final /* synthetic */ GrabOrigin h;
        final /* synthetic */ a i;

        C2551a(a r1, com.yy.appbase.callback.b r2, GrabOrigin r3) {
            this.i = r1;
            this.g = r2;
            this.h = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((GrabPacketRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r4, int r5) {
            super.u(r4, r5);
            m.d("FTRedPacketGrabPresenter", "reqGrabPacket onError code: %d, reason: %s", new Object[]{Integer.valueOf(r5), r4});
            com.yy.appbase.callback.b r6 = this.g;
            if (r6 == null) goto L6;
            r6.W8(-10001, r4, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((GrabPacketRes) r1, r2, r4);
        }

        public void x(@NonNull GrabPacketRes r7, long r8, String r10) {
            super.w(r7, r8, r10);
            boolean r1 = true;
            m.l("FTRedPacketGrabPresenter", "reqGrabPacket onResponse code: %d, msg: %s, packet: %s, getCurGot: %b, getLastGot: %b", new Object[]{Long.valueOf(r8), r10, r7.packet_info.id, r7.cur_got, r7.last_got});
            if (r.u(r8) == false) goto L5;
        L12:
            a.a(this.i, r7);
            if (this.g != null) goto L15;
            return;
        L15:
            if (r7.cur_got.booleanValue() == false) goto L17;
        L22:
            e r11 = new e(r7.packet_info, r7.winners, r7.share_info, r7.cur_got.booleanValue());
            if (r8 == Code.CodePacketNoRemain.getValue()) goto L26;
            r1 = false;
        L26:
            r11.f(r1);
            this.g.O1(r11, new Object[0]);
            return;
        L17:
            if (this.h == GrabOrigin.RoomMsg) goto L22;
            if (r8 == Code.CodePacketNoRemain.getValue()) goto L22;
            this.g.W8(-10001, r10, new Object[0]);
            return;
        L5:
            if (r8 == Code.CodePacketIsExpired.getValue()) goto L12;
            if (r8 == Code.CodePacketNoRemain.getValue()) goto L12;
            com.yy.appbase.callback.b r9 = this.g;
            if (r9 == null) goto L28;
            r9.W8(-10001, r10, new Object[0]);
            return;
        }
    }

    class b extends k<GetPacketInfoRes> {
        final /* synthetic */ com.yy.appbase.callback.b g;
        final /* synthetic */ a h;

        b(a r1, com.yy.appbase.callback.b r2) {
            this.h = r1;
            this.g = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((GetPacketInfoRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(String r5, int r6) {
            super.u(r5, r6);
            m.d("FTRedPacketGrabPresenter", "reqPacketResult onError code: %d, reason: %s", new Object[]{Integer.valueOf(r6), r5});
            com.yy.appbase.callback.b r0 = this.g;
            if (r0 == null) goto L6;
            r0.W8(r6, r5, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((GetPacketInfoRes) r1, r2, r4);
        }

        public void x(@NonNull GetPacketInfoRes r5, long r6, String r8) {
            super.w(r5, r6, r8);
            m.l("FTRedPacketGrabPresenter", "reqPacketResult onResponse code: %d, msg: %s, packetId: %s", new Object[]{Long.valueOf(r6), r8, r5.packet_info.id});
            if (r.u(r6) == false) goto L5;
        L12:
            a.d(this.h, r5.packet_info);
            if (this.g == null) goto L18;
            this.g.O1(new e(r5.packet_info, r5.winners, r5.share_info, false), new Object[0]);
            return;
        L18:
            return;
        L5:
            if (r6 == Code.CodePacketIsExpired.getValue()) goto L12;
            if (r6 == Code.CodePacketNoRemain.getValue()) goto L12;
            com.yy.appbase.callback.b r7 = this.g;
            if (r7 == null) goto L16;
            r7.W8((int) r6, r8, new Object[0]);
            return;
        }
    }

    public a() {
        this.b = new HashMap();
    }

    static /* synthetic */ void a(a r0, GrabPacketRes r1) {
        r0.k(r1);
    }

    static /* synthetic */ void d(a r0, PacketInfo r1) {
        r0.l(r1);
    }

    private boolean g(String r2) {
        if (e(r2).a() != GrabPacketState.GrabState.success) goto L5;
        return true;
    L5:
        return false;
    }

    private void i(String r5, GrabOrigin r6, com.yy.appbase.callback.b<e> r7) {
        if (this.a != null) goto L6;
        m.d("FTRedPacketGrabPresenter", "reqGrabPacket mPacketParam is null", new Object[0]);
        return;
    L6:
        UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        GrabPacketReq r8 = new GrabPacketReq.Builder().sequence(Long.valueOf(System.currentTimeMillis())).packet_id(r5).origin(r6).nick(r0.nick).avatar(r0.avatar).build();
        r.o().N(this.a.c(), r8, new C2551a(this, r7, r6));
    }

    private void j(String r4, com.yy.appbase.callback.b<e> r5) {
        if (this.a != null) goto L6;
        m.d("FTRedPacketGrabPresenter", "reqPacketResult mPacketParam is null", new Object[0]);
        return;
    L6:
        GetPacketInfoReq r6 = new GetPacketInfoReq.Builder().packet_id(r4).sequence(Long.valueOf(System.currentTimeMillis())).build();
        r.o().N(this.a.c(), r6, new b(this, r5));
    }

    private void k(GrabPacketRes r3) {
        GrabPacketState r0 = e(r3.packet_info.id);
        if (r3.cur_got.booleanValue() == false) goto L5;
    L8:
        GrabPacketState.GrabState r1 = GrabPacketState.GrabState.success;
    L9:
        r0.b(r1);
        l(r3.packet_info);
        return;
    L5:
        if (r3.last_got.booleanValue() == true) goto L8;
        r1 = GrabPacketState.GrabState.miss;
        goto L9
    }

    private void l(PacketInfo r3) {
        GrabPacketState r0 = e(r3.id);
        if (r3.remain_seconds.intValue() > 0) goto L7;
        GrabPacketState.PacketSate r4 = GrabPacketState.PacketSate.over;
    L5:
        r0.c(r4);
        return;
    L7:
        if (r3.current.intValue() < r3.total.intValue()) goto L9;
        r4 = GrabPacketState.PacketSate.finish;
        goto L5
    L9:
        r4 = GrabPacketState.PacketSate.remain;
        goto L5
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.c
    public /* synthetic */ void b(Object r1) {
        com.yy.hiyo.wallet.redpacket.room.presenter.b.c(this, r1);
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.c
    public void c(d r1) {
        this.a = r1;
    }

    @NonNull
    public GrabPacketState e(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L7;
        return new GrabPacketState(r3);
    L7:
        if (this.b.containsKey(r3) == true) goto L9;
        GrabPacketState r0 = new GrabPacketState(r3);
        this.b.put(r3, r0);
        return r0;
    L9:
        return this.b.get(r3);
    }

    public void f(String r5, GrabOrigin r6, com.yy.appbase.callback.b<e> r7) {
        boolean r0 = g(r5);
        m.l("FTRedPacketGrabPresenter", "grabPacket packetId: %s, origin: %s, hadGrab: %b", new Object[]{r5, r6, Boolean.valueOf(r0)});
        if (r0 == false) goto L5;
        j(r5, r7);
        return;
    L5:
        i(r5, r6, r7);
    }

    public void h(String r4, com.yy.appbase.callback.b<e> r5) {
        m.l("FTRedPacketGrabPresenter", "grabPacket packetId: %s", new Object[]{r4});
        j(r4, r5);
    }

    @Override // com.yy.hiyo.wallet.redpacket.room.presenter.c
    public void onDestroy() {
        this.b.clear();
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
