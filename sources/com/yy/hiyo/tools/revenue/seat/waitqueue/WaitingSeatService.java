package com.yy.hiyo.tools.revenue.seat.waitqueue;

import biz.UserInfo;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.base.event.kvo.list.KvoPageList;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.channel.cbase.model.data.WaitingSeatKvoData;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import common.Page;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.room.srv.micqueue.GetConfigReq;
import net.ihago.room.srv.micqueue.GetConfigRes;
import net.ihago.room.srv.micqueue.QueueGetReq;
import net.ihago.room.srv.micqueue.QueueGetRes;
import net.ihago.room.srv.micqueue.QueueJoinNotify;
import net.ihago.room.srv.micqueue.QueueJoinReq;
import net.ihago.room.srv.micqueue.QueueJoinRes;
import net.ihago.room.srv.micqueue.QueueMemberDelNotify;
import net.ihago.room.srv.micqueue.QueueMemberDelReq;
import net.ihago.room.srv.micqueue.QueueMemberDelRes;
import net.ihago.room.srv.micqueue.QueueNotify;
import net.ihago.room.srv.micqueue.QueueResortReq;
import net.ihago.room.srv.micqueue.QueueResortRes;
import net.ihago.room.srv.micqueue.ResortGiftQueueItem;
import net.ihago.room.srv.micqueue.RoomMicQueueSwitchNotify;
import net.ihago.room.srv.micqueue.SetAutomaticOnMicReq;
import net.ihago.room.srv.micqueue.SetAutomaticOnMicRes;
import net.ihago.room.srv.micqueue.TurnOnOffRoomMicQueueReq;
import net.ihago.room.srv.micqueue.TurnOnOffRoomMicQueueRes;
import net.ihago.room.srv.micqueue.Uri;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class WaitingSeatService extends com.yy.hiyo.channel.service.seat.b {

    @NotNull
    public static final a g = null;

    @NotNull
    private final kotlin.j d;

    @NotNull
    private final f f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[Uri.values().length];
            r0[Uri.kUriQueueJoin.ordinal()] = 1;     // Catch: NoSuchFieldError -> L12
        L21:
            r0[Uri.kUriQueueMemberDel.ordinal()] = 2;     // Catch: NoSuchFieldError -> L13
        L31:
            r0[Uri.kUriQueueResort.ordinal()] = 3;     // Catch: NoSuchFieldError -> L14
        L23:
            r0[Uri.kUriGiftQueueChange.ordinal()] = 4;     // Catch: NoSuchFieldError -> L15
        L25:
            r0[Uri.kUriOnSeatSwitchChange.ordinal()] = 5;     // Catch: NoSuchFieldError -> L16
        L19:
            r0[Uri.kUriRoomMicQueueOnOff.ordinal()] = 6;     // Catch: NoSuchFieldError -> L17
        L27:
            r0[Uri.kUriQueueClear.ordinal()] = 7;     // Catch: NoSuchFieldError -> L18
        L10:
            a = r0;
        }
    }

    public static final class c extends com.yy.hiyo.proto.callback.d<QueueMemberDelRes> {
        final /* synthetic */ long d;
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> f;

        c(long r1, com.yy.appbase.callback.b<Boolean> r3) {
            this.d = r1;
            this.f = r3;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(QueueMemberDelRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull QueueMemberDelRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.l(r3, r4, r6);
            m.l("PickMeSeatWaitingService", "delQueue onResponse code " + r4 + " uid " + this.d, new Object[0]);
            if (r.u(r4) == false) goto L7;
            com.yy.appbase.callback.b<Boolean> r5 = this.f;
            if (r5 == null) goto L11;
            r5.O1(Boolean.TRUE, new Object[0]);
            return;
        L11:
            return;
        L7:
            com.yy.appbase.callback.b<Boolean> r7 = this.f;
            if (r7 == null) goto L13;
            r7.W8((int) r4, "", new Object[0]);
            return;
        }
    }

    public static final class d extends com.yy.hiyo.proto.callback.d<QueueGetRes> {
        final /* synthetic */ boolean d;
        final /* synthetic */ WaitingSeatService f;
        final /* synthetic */ Page g;
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> h;

        d(boolean r1, WaitingSeatService r2, Page r3, com.yy.appbase.callback.b<Boolean> r4) {
            this.d = r1;
            this.f = r2;
            this.g = r3;
            this.h = r4;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(QueueGetRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull QueueGetRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            super.l(r4, r5, r7);
            m.l("PickMeSeatWaitingService", "getWaitingQueue onResponse code " + r5 + " isReqSelfJoined " + this.d, new Object[0]);
            if (r.u(r5) == true) goto L5;
            com.yy.appbase.callback.b<Boolean> r6 = this.h;
            if (r6 == null) goto L16;
            r6.W8((int) r5, "", new Object[0]);
            return;
        L16:
            return;
        L5:
            if (this.d == false) goto L7;
            WaitingSeatKvoData r8 = WaitingSeatService.Wh(this.f);
            Boolean r9 = r4.is_uid_joined;
            Intrinsics.checkNotNullExpressionValue(r9, "message.is_uid_joined");
            r8.setJoined(r9.booleanValue());
        L7:
            WaitingSeatService.bi(this.f, r4, this.g);
            com.yy.appbase.callback.b<Boolean> r10 = this.h;
            if (r10 == null) goto L14;
            r10.O1(Boolean.TRUE, new Object[0]);
            return;
        }
    }

    public static final class e extends com.yy.hiyo.proto.callback.d<QueueJoinRes> {
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> d;

        e(com.yy.appbase.callback.b<Boolean> r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(QueueJoinRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull QueueJoinRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.l(r3, r4, r6);
            m.l("PickMeSeatWaitingService", "joinQueue onResponse code " + r4, new Object[0]);
            if (r.u(r4) == false) goto L7;
            com.yy.appbase.callback.b<Boolean> r5 = this.d;
            if (r5 == null) goto L11;
            r5.O1(Boolean.TRUE, new Object[0]);
            return;
        L11:
            return;
        L7:
            com.yy.appbase.callback.b<Boolean> r7 = this.d;
            if (r7 == null) goto L13;
            r7.W8((int) r4, "", new Object[0]);
            return;
        }
    }

    @SourceDebugExtension
    public static final class f implements com.yy.hiyo.proto.callback.f<QueueNotify> {
        final /* synthetic */ WaitingSeatService a;

        f(WaitingSeatService r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull QueueNotify r5) {
            Intrinsics.checkNotNullParameter(r5, "notify");
            m.l("PickMeSeatWaitingService", "onNotify uri  " + r5.uris, new Object[0]);
            List<Uri> r0 = r5.uris;
            Intrinsics.checkNotNullExpressionValue(r0, "notify.uris");
            WaitingSeatService r1 = this.a;
            Iterator<T> r2 = r0.iterator();
        L4:
            if (r2.hasNext() == false) goto L6;
            Uri r3 = (Uri) r2.next();
            Intrinsics.checkNotNullExpressionValue(r3, "it");
            WaitingSeatService.Zh(r1, r3, r5);
            goto L4
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.room.srv.makefriend";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((QueueNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    public static final class g extends k<TurnOnOffRoomMicQueueRes> {
        g() {
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((TurnOnOffRoomMicQueueRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            m.l("PickMeSeatWaitingService", "reqTurnOnOrOffMicQueue onError: " + r4 + ", " + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((TurnOnOffRoomMicQueueRes) r1, r2, r4);
        }

        public void x(@NotNull TurnOnOffRoomMicQueueRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            m.l("PickMeSeatWaitingService", "reqTurnOnOrOffMicQueue: " + r3, new Object[0]);
        }
    }

    public static final class h extends k<SetAutomaticOnMicRes> {
        final /* synthetic */ Function1<Boolean, Unit> g;

        /* JADX WARN: Multi-variable type inference failed */
        h(Function1<? super Boolean, Unit> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((SetAutomaticOnMicRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            this.g.invoke(Boolean.FALSE);
            m.l("PickMeSeatWaitingService", "setAutomaticOnMic onError: " + r4 + ", " + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((SetAutomaticOnMicRes) r1, r2, r4);
        }

        public void x(@NotNull SetAutomaticOnMicRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            super.w(r2, r3, r5);
            this.g.invoke(Boolean.valueOf(r.u(r3)));
            m.l("PickMeSeatWaitingService", "setAutomaticOnMic: " + r3, new Object[0]);
        }
    }

    public static final class i extends com.yy.hiyo.proto.callback.d<QueueResortRes> {
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> d;

        i(com.yy.appbase.callback.b<Boolean> r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(QueueResortRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull QueueResortRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.l(r3, r4, r6);
            m.l("PickMeSeatWaitingService", "sortQueue onResponse code " + r4, new Object[0]);
            if (r.u(r4) == false) goto L7;
            com.yy.appbase.callback.b<Boolean> r5 = this.d;
            if (r5 == null) goto L11;
            r5.O1(Boolean.TRUE, new Object[0]);
            return;
        L11:
            return;
        L7:
            com.yy.appbase.callback.b<Boolean> r7 = this.d;
            if (r7 == null) goto L13;
            r7.W8((int) r4, "", new Object[0]);
            return;
        }
    }

    public static final class j extends k<GetConfigRes> {
        final /* synthetic */ WaitingSeatService g;

        j(WaitingSeatService r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetConfigRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            m.l("PickMeSeatWaitingService", "getConfig onError code:" + r4 + ' ' + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetConfigRes) r1, r2, r4);
        }

        public void x(@NotNull GetConfigRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            super.w(r4, r5, r7);
            boolean r0 = false;
            m.l("PickMeSeatWaitingService", "getConfig onResponse code " + r5 + ' ' + r4.is_queue_white_room, new Object[0]);
            if (r.u(r5) == false) goto L12;
            WaitingSeatKvoData r6 = WaitingSeatService.Wh(this.g);
            WaitingSeatService r8 = this.g;
            Boolean r9 = r4.is_queue_white_room;
            Intrinsics.checkNotNullExpressionValue(r9, "message.is_queue_white_room");
            r6.setWhiteRoom(r9.booleanValue());
            if (r6.isWhiteRoom() == false) goto L11;
            Boolean r10 = r4.turn_on_mic_queue;
            Intrinsics.checkNotNullExpressionValue(r10, "message.turn_on_mic_queue");
            if (r10.booleanValue() == false) goto L9;
        L10:
            r0 = true;
            goto L11
        L9:
            if (WaitingSeatService.Th(r8).R2().yf().mode == 13) goto L10;
        L11:
            r6.setQueueSeatConfig(new com.yy.hiyo.channel.cbase.model.data.a(r0, 0));
            Long r11 = r4.jump_queue_least_diamond;
            Intrinsics.checkNotNullExpressionValue(r11, "message.jump_queue_least_diamond");
            r6.setWaitingJumpQueueMinValue(r11.longValue());
            return;
        L12:
            m.d("PickMeSeatWaitingService", "getConfig onError code:" + r5, new Object[0]);
        }
    }

    static {
        g = new a(null);
    }

    public WaitingSeatService(@NotNull com.yy.hiyo.channel.base.service.j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        super(r2);
        this.d = kotlin.k.b(WaitingSeatService$pickMeSeatWaitingKvoData$2.INSTANCE);
        f r3 = new f(this);
        this.f = r3;
        r.o().B(r3);
        A1();
    }

    public static final /* synthetic */ com.yy.hiyo.channel.base.service.j Th(WaitingSeatService r0) {
        return r0.a;
    }

    public static final /* synthetic */ WaitingSeatKvoData Wh(WaitingSeatService r0) {
        return r0.ci();
    }

    public static final /* synthetic */ void Zh(WaitingSeatService r0, Uri r1, QueueNotify r2) {
        r0.gi(r1, r2);
    }

    public static final /* synthetic */ void bi(WaitingSeatService r0, QueueGetRes r1, Page r2) {
        r0.ki(r1, r2);
    }

    private final WaitingSeatKvoData ci() {
        return (WaitingSeatKvoData) this.d.getValue();
    }

    private final void fi(Page r5, boolean r6, com.yy.appbase.callback.b<Boolean> r7) {
        QueueGetReq r0 = new QueueGetReq.Builder().page(r5).ret_uid_joined(Boolean.valueOf(r6)).build();
        r.o().I(this.a.e(), r0, new d(r6, this, r5, r7));
    }

    private final void gi(Uri r7, QueueNotify r8) {
        boolean r1 = false;
        switch(b.a[r7.ordinal()]) {
            case 1: goto L37;
            case 2: goto L15;
            case 3: goto L14;
            case 4: goto L13;
            case 5: goto L12;
            case 6: goto L6;
            case 7: goto L5;
            default: goto L4;
        };
    L4:
        m.l("PickMeSeatWaitingService", "unKnow uri: " + r7, new Object[0]);
        return;
    L5:
        ToastUtils.l(com.yy.base.g.b, R.string.tools_waiting_seat_clear_list);
        t1().setTotalSize(0);
        return;
    L6:
        RoomMicQueueSwitchNotify r9 = r8.room_mic_queue_switch_notify;
        WaitingSeatKvoData r10 = t1();
        if (r10.isWhiteRoom() == false) goto L11;
        Boolean r3 = r9.is_room_mic_queue_on;
        Intrinsics.checkNotNullExpressionValue(r3, "notifyData.is_room_mic_queue_on");
        if (r3.booleanValue() == false) goto L11;
        r1 = true;
    L11:
        Long r11 = r9.operator;
        Intrinsics.checkNotNullExpressionValue(r11, "notifyData.operator");
        r10.setQueueSeatConfig(new com.yy.hiyo.channel.cbase.model.data.a(r1, r11.longValue()));
        return;
    L12:
        t1().setAutoInviteSeatDown(!r8.automatic_on_seat_switch_notify.forbid_automatic_seat.booleanValue());
        return;
    L13:
        List<ResortGiftQueueItem> r12 = r8.resort_gift_change_notify.items;
        Intrinsics.checkNotNullExpressionValue(r12, "notify.resort_gift_change_notify.items");
        Long r13 = r8.resort_gift_change_notify.current_top_gift;
        Intrinsics.checkNotNullExpressionValue(r13, "notify.resort_gift_change_notify.current_top_gift");
        hi(r12, r13.longValue());
        return;
    L14:
        QueueGetRes r14 = r8.queue_resort_notify.first_page;
        Intrinsics.checkNotNullExpressionValue(r14, "notify.queue_resort_notify.first_page");
        Page r15 = new Page.Builder().build();
        Intrinsics.checkNotNullExpressionValue(r15, "Builder().build()");
        ki(r14, r15);
        ci().setTotalSize(ci().getTotalSize() + 1);
        return;
    L15:
        com.yy.base.event.kvo.list.a<com.yy.hiyo.channel.cbase.model.bean.c> r16 = ci().getWaitingList().datas;
        Intrinsics.checkNotNullExpressionValue(r16, "pickMeSeatWaitingKvoData.waitingList.datas");
        Iterator<com.yy.hiyo.channel.cbase.model.bean.c> r17 = r16.iterator();
    L16:
        Object r4 = null;
        if (r17.hasNext() == false) goto L26;
        com.yy.hiyo.channel.cbase.model.bean.c r0 = r17.next();
        com.yy.hiyo.channel.cbase.model.bean.c r5 = r0;
        QueueMemberDelNotify r6 = r8.queue_member_del_notify;
        if (r6 == null) goto L24;
        UserInfo r18 = r6.user;
        if (r18 == null) goto L24;
        r4 = r18.uid;
    L24:
        if (Intrinsics.c(r4, r5.b().uid) == false) goto L16;
        r4 = r0;
    L26:
        com.yy.hiyo.channel.cbase.model.bean.c r19 = (com.yy.hiyo.channel.cbase.model.bean.c) r4;
        if (r19 == null) goto L57;
        Long r20 = r19.b().uid;
        long r21 = com.yy.appbase.account.b.n();
        if (r20 != null) goto L32;
    L34:
        ci().getWaitingList().datas.remove(r19);
        ci().setTotalSize(ci().getTotalSize() - 1);
        if (ci().getWaitingJumpQueueGiftInfo().containsKey(r19.b().uid) == false) goto L58;
        ci().getWaitingJumpQueueGiftInfo().remove(r19.b().uid);
        return;
    L58:
        return;
    L32:
        if (r20.longValue() != r21) goto L34;
        ci().setJoined(false);
        goto L34
    L57:
        return;
    L37:
        QueueJoinNotify r22 = r8.queue_join_notify;
        if (r22 == null) goto L60;
        UserInfo r23 = r22.user;
        if (r23 == null) goto L61;
        ci().getWaitingList().datas.add(new com.yy.hiyo.channel.cbase.model.bean.c(r23, this.a.t3().j1(com.yy.appbase.account.b.n()), 0));
        ci().setTotalSize(ci().getTotalSize() + 1);
        ci().setAddUserQueue(ci().getAddUserQueue() + 1);
        Long r24 = r23.uid;
        long r2 = com.yy.appbase.account.b.n();
        if (r24 != null) goto L45;
        return;
    L45:
        if (r24.longValue() != r2) goto L62;
        ci().setJoined(true);
        return;
    L62:
        return;
    L61:
        return;
    }

    private final void hi(List<ResortGiftQueueItem> r8, long r9) {
        m.l("PickMeSeatWaitingService", "updateJumpQueueGiftInfo: " + r8.size(), new Object[0]);
        if (r9 <= ci().getCurTopGiftValue()) goto L5;
        ci().setCurTopGiftValue(r9);
    L5:
        Iterator<T> r10 = r8.iterator();
    L7:
        if (r10.hasNext() == false) goto L17;
        ResortGiftQueueItem r11 = (ResortGiftQueueItem) r10.next();
        WaitingSeatKvoData r12 = ci();
        if (r12.getWaitingJumpQueueGiftInfo().containsKey(r11.uid) == false) goto L16;
        Long r0 = r12.getWaitingJumpQueueGiftInfo().get(r11.uid);
        if (r0 == null) goto L13;
        long r3 = r0.longValue();
    L14:
        Long r1 = r11.new_gift_diamond;
        Intrinsics.checkNotNullExpressionValue(r1, "it.new_gift_diamond");
        if (r1.longValue() <= r3) goto L7;
    L13:
        r3 = 0;
    L16:
        Map<Long, Long> r13 = r12.getWaitingJumpQueueGiftInfo();
        Long r2 = r11.uid;
        Intrinsics.checkNotNullExpressionValue(r2, "it.uid");
        Long r14 = r11.new_gift_diamond;
        Intrinsics.checkNotNullExpressionValue(r14, "it.new_gift_diamond");
        r13.put(r2, r14);
        goto L7
    }

    private final void ki(QueueGetRes r13, Page r14) {
        ArrayList r1 = new ArrayList();
        List<UserInfo> r0 = r13.users;
        if (r0 == null) goto L13;
        Iterator<T> r2 = r0.iterator();
    L6:
        if (r2.hasNext() == false) goto L13;
        UserInfo r3 = (UserInfo) r2.next();
        boolean r4 = this.a.t3().j1(com.yy.appbase.account.b.n());
        long r5 = 0;
        if (r13.gift_for_resort.containsKey(r3.uid) == false) goto L12;
        Long r6 = r13.gift_for_resort.get(r3.uid);
        if (r6 == null) goto L12;
        r5 = r6.longValue();
    L12:
        Intrinsics.checkNotNullExpressionValue(r3, "it");
        r1.add(new com.yy.hiyo.channel.cbase.model.bean.c(r3, r4, r5));
    L13:
        KvoPageList<com.yy.hiyo.channel.cbase.model.bean.c> r7 = ci().getWaitingList();
        Long r8 = r13.page.snap;
        Intrinsics.checkNotNullExpressionValue(r8, "message.page.snap");
        long r9 = r8.longValue();
        Long r10 = r13.page.limit;
        Intrinsics.checkNotNullExpressionValue(r10, "message.page.limit");
        long r11 = r10.longValue();
        Long r12 = r13.page.total;
        Intrinsics.checkNotNullExpressionValue(r12, "message.page.total");
        long r15 = r12.longValue();
        Long r16 = r14.offset;
        Intrinsics.checkNotNullExpressionValue(r16, "page.offset");
        long r17 = r16.longValue();
        Long r18 = r13.page.offset;
        Intrinsics.checkNotNullExpressionValue(r18, "message.page.offset");
        r7.combineList(r1, r9, r11, r15, r17, r18.longValue());
        WaitingSeatKvoData r19 = ci();
        r19.setTotalSize((int) r13.page.total.longValue());
        Long r20 = r13.current_top_gift;
        Intrinsics.checkNotNullExpressionValue(r20, "message.current_top_gift");
        r19.setCurTopGiftValue(r20.longValue());
        Map<Long, Long> r21 = r13.gift_for_resort;
        Intrinsics.checkNotNullExpressionValue(r21, "message.gift_for_resort");
        Iterator<Map.Entry<Long, Long>> r22 = r21.entrySet().iterator();
    L15:
        if (r22.hasNext() == false) goto L17;
        Map.Entry<Long, Long> r23 = r22.next();
        Map<Long, Long> r24 = r19.getWaitingJumpQueueGiftInfo();
        Long r25 = r23.getKey();
        Intrinsics.checkNotNullExpressionValue(r25, "it.key");
        Long r26 = r23.getValue();
        Intrinsics.checkNotNullExpressionValue(r26, "it.value");
        r24.put(r25, r26);
        goto L15
    L17:
        r19.setAutoInviteSeatDown(!r13.forbid_automatic_seat.booleanValue());
    }

    @Override // com.yy.hiyo.channel.service.seat.a
    public void A1() {
        GetConfigReq r0 = new GetConfigReq.Builder().plugin_type(Integer.valueOf(this.a.R2().yf().mode)).build();
        r.o().I(this.a.e(), r0, new j(this));
    }

    @Override // com.yy.hiyo.channel.service.seat.a
    public boolean Jc() {
        return this.a.t3().j1(com.yy.appbase.account.b.n());
    }

    @Override // com.yy.hiyo.channel.service.seat.a
    public void Jd(long r2, long r4, long r6, @Nullable com.yy.appbase.callback.b<Boolean> r8) {
        QueueResortReq r3 = new QueueResortReq.Builder().after_uid(Long.valueOf(r4)).sort_uid(Long.valueOf(r2)).sort_id(Long.valueOf(r6)).build();
        r.o().I(this.a.e(), r3, new i(r8));
    }

    @Override // com.yy.hiyo.channel.service.seat.b
    public boolean Nh() {
        int r0 = this.a.R2().yf().mode;
        if (r0 != 10) goto L5;
    L32:
        return true;
    L5:
        if (r0 == 11) goto L32;
        if (r0 == 12) goto L32;
        if (r0 == 17) goto L32;
        if (r0 == 100) goto L32;
        if (r0 == 101) goto L32;
        if (r0 == 102) goto L32;
        if (r0 == 200) goto L32;
        if (r0 == 300) goto L32;
        if (r0 == 400) goto L32;
        if (r0 == 21) goto L32;
        if (r0 == 22) goto L32;
        if (r0 == 103) goto L32;
        if (r0 == 104) goto L32;
        return false;
    }

    @Override // com.yy.hiyo.channel.service.seat.a
    public void R3(boolean r4) {
        TurnOnOffRoomMicQueueReq r5 = new TurnOnOffRoomMicQueueReq.Builder().turn_on_mic_queue(Boolean.valueOf(r4)).plugin_type(Integer.valueOf(this.a.R2().yf().mode)).build();
        r.o().I(this.a.e(), r5, new g());
    }

    @Override // com.yy.hiyo.channel.service.seat.a
    public void S6(int r3, @Nullable com.yy.appbase.callback.b<Boolean> r4) {
        if (ci().getJoined() == true) goto L6;
        m.l("PickMeSeatWaitingService", "unJoinQueue fail! please joined", new Object[0]);
        return;
    L6:
        l4(com.yy.appbase.account.b.n(), r3, r4);
    }

    @Override // com.yy.hiyo.channel.service.seat.a
    public void Tf(@Nullable com.yy.appbase.callback.b<Boolean> r3) {
        Page r0 = new Page.Builder().build();
        Intrinsics.checkNotNullExpressionValue(r0, "Builder().build()");
        fi(r0, true, r3);
    }

    @Override // com.yy.hiyo.channel.service.seat.a
    public void l4(long r4, int r6, @Nullable com.yy.appbase.callback.b<Boolean> r7) {
        QueueMemberDelReq r8 = new QueueMemberDelReq.Builder().del_reason(Integer.valueOf(r6)).uid(Long.valueOf(r4)).build();
        r.o().I(this.a.e(), r8, new c(r4, r7));
    }

    @Override // com.yy.hiyo.channel.service.a, com.yy.hiyo.channel.base.service.pluginservice.a, com.yy.hiyo.channel.base.service.f
    public void onDestroy() {
        super.onDestroy();
        r.o().S(this.f);
    }

    @Override // com.yy.hiyo.channel.service.seat.a
    public void p1(@Nullable com.yy.appbase.callback.b<Boolean> r5) {
        KvoPageList<com.yy.hiyo.channel.cbase.model.bean.c> r0 = ci().getWaitingList();
        Page r1 = new Page.Builder().limit(Long.valueOf(r0.limit)).offset(Long.valueOf(r0.offset)).snap(Long.valueOf(r0.snapshot)).total(Long.valueOf(r0.total)).build();
        Intrinsics.checkNotNullExpressionValue(r1, "Builder().limit(list.lim…total(list.total).build()");
        fi(r1, false, r5);
    }

    @Override // com.yy.hiyo.channel.service.seat.a
    public void qe(@NotNull com.yy.hiyo.channel.cbase.model.bean.c r11, @Nullable com.yy.appbase.callback.b<Boolean> r12) {
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.DATA);
        Long r13 = r11.b().uid;
        Intrinsics.checkNotNullExpressionValue(r13, "data.userInfo.uid");
        com.yy.hiyo.channel.service.seat.a.C1770a.a(this, r13.longValue(), 0, 1, null, 8, null);
    }

    @Override // com.yy.hiyo.channel.service.seat.a
    public void re(boolean r4, @NotNull Function1<? super Boolean, Unit> r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        SetAutomaticOnMicReq r6 = new SetAutomaticOnMicReq.Builder().isForbid(Boolean.valueOf(r4)).plugin_type(Integer.valueOf(this.a.R2().yf().mode)).build();
        r.o().I(this.a.e(), r6, new h(r5));
    }

    @Override // com.yy.hiyo.channel.service.seat.a
    @NotNull
    public WaitingSeatKvoData t1() {
        return ci();
    }

    @Override // com.yy.hiyo.channel.service.seat.a
    public void y1(@Nullable com.yy.appbase.callback.b<Boolean> r5) {
        if (ci().getJoined() == false) goto L6;
        m.l("PickMeSeatWaitingService", "joinQueue fail! please unJoined", new Object[0]);
        return;
    L6:
        QueueJoinReq r0 = new QueueJoinReq.Builder().build();
        r.o().I(this.a.e(), r0, new e(r5));
    }
}
