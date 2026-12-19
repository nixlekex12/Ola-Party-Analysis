package com.yy.hiyo.voice.base.roomvoice;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.base.logger.m;
import com.yy.hiyo.proto.r;
import common.Header;
import ikxd.room.HeartbeatReq;
import ikxd.room.HeartbeatRes;
import ikxd.room.JoinRoomReq;
import ikxd.room.JoinRoomRes;
import ikxd.room.LeaveRoomReq;
import ikxd.room.LeaveRoomRes;
import ikxd.room.MicOperateReq;
import ikxd.room.MicOperateRes;
import ikxd.room.Room;
import ikxd.room.StatusNotify;
import ikxd.room.Uri;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes9.dex */
public class d implements com.yy.hiyo.proto.callback.f<Room> {
    private final ConcurrentHashMap<String, AbsVoiceRoom> a;

    class a extends com.yy.hiyo.proto.callback.d<Room> {
        final /* synthetic */ AbsVoiceRoom d;
        final /* synthetic */ d f;

        a(d r1, AbsVoiceRoom r2) {
            this.f = r1;
            this.d = r2;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((Room) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, String r4, int r5) {
            m.l("RoomDataModel", "join room req,retryWhenTimeout:%b, reason:%s, code;%d", new Object[]{Boolean.valueOf(r3), r4, Integer.valueOf(r5)});
            return true;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            m.l("RoomDataModel", "join room req,retryWhenTimeout:%b", new Object[]{Boolean.valueOf(r4)});
            return true;
        }

        public void m(@Nullable Room r4) {
            m.l("RoomDataModel", "join room req,onResponse:%s", new Object[]{r4});
            d.a(this.f, this.d, r4);
        }
    }

    class b extends com.yy.hiyo.proto.callback.d<Room> {
        final /* synthetic */ AbsVoiceRoom d;
        final /* synthetic */ d f;

        b(d r1, AbsVoiceRoom r2) {
            this.f = r1;
            this.d = r2;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((Room) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, String r3, int r4) {
            m.l("RoomDataModel", "leave room req, error room:%s", new Object[]{this.d.mSessionId});
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            m.l("RoomDataModel", "leave room req, timeout room:%s", new Object[]{this.d.mSessionId});
            return false;
        }

        public void m(@Nullable Room r4) {
            m.l("RoomDataModel", "leave room req, onResponse room:%s", new Object[]{this.d});
            d.b(this.f, this.d, r4);
        }
    }

    class c extends com.yy.hiyo.proto.callback.d<Room> {
        final /* synthetic */ AbsVoiceRoom d;
        final /* synthetic */ d f;

        c(d r1, AbsVoiceRoom r2) {
            this.f = r1;
            this.d = r2;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((Room) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, String r3, int r4) {
            m.l("RoomDataModel", "micOperate req, error room:%s", new Object[]{this.d.mSessionId});
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            m.l("RoomDataModel", "micOperate req, error room:%s", new Object[]{this.d.mSessionId});
            return false;
        }

        public void m(@Nullable Room r4) {
            m.l("RoomDataModel", "micOperate req, onResponse room:%s", new Object[]{this.d.mSessionId});
            d.c(this.f, this.d, r4);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.voice.base.roomvoice.d$d, reason: collision with other inner class name */
    class C2439d extends com.yy.hiyo.proto.callback.d<Room> {
        final /* synthetic */ AbsVoiceRoom d;
        final /* synthetic */ d f;

        C2439d(d r1, AbsVoiceRoom r2) {
            this.f = r1;
            this.d = r2;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((Room) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, String r3, int r4) {
            m.l("RoomDataModel", "Heartbeat req, error room:%s", new Object[]{this.d.mSessionId});
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            m.l("RoomDataModel", "Heartbeat req, error room:%s", new Object[]{this.d.mSessionId});
            return false;
        }

        public void m(@Nullable Room r3) {
            d.d(this.f, this.d, r3);
        }
    }

    public d(ConcurrentHashMap<String, AbsVoiceRoom> r1) {
        this.a = r1;
        r.o().B(this);
    }

    static /* synthetic */ void a(d r0, AbsVoiceRoom r1, Room r2) {
        r0.h(r1, r2);
    }

    static /* synthetic */ void b(d r0, AbsVoiceRoom r1, Room r2) {
        r0.i(r1, r2);
    }

    static /* synthetic */ void c(d r0, AbsVoiceRoom r1, Room r2) {
        r0.j(r1, r2);
    }

    static /* synthetic */ void d(d r0, AbsVoiceRoom r1, Room r2) {
        r0.l(r1, r2);
    }

    private void h(AbsVoiceRoom r6, Room r7) {
        if (r7 == null) goto L13;
        if (r6 == null) goto L13;
        String r2 = r7.session;
        Uri r3 = r7.uri;
        if (r3 != Uri.kUriJoinRoomRes) goto L11;
        JoinRoomRes r0 = r7.join_room_res;
        if (this.a.get(r2) != r6) goto L15;
        r6.onJoinRoomRes(r0, r7.version.longValue());
        return;
    L15:
        return;
    L11:
        m.d("RoomDataModel", "onJoinRoomRes proto response error uri:%d, room: %s", new Object[]{r3, r7});
        return;
    L13:
        m.d("RoomDataModel", "onJoinRoomRes proto response error", new Object[0]);
    }

    private void i(AbsVoiceRoom r7, Room r8) {
        if (r8 == null) goto L20;
        if (r7 == null) goto L20;
        String r2 = r8.session;
        Uri r3 = r8.uri;
        if (r3 != Uri.kUriLeaveRoomRes) goto L18;
        LeaveRoomRes r4 = r8.leave_room_res;
        if (TextUtils.isEmpty(r2) == false) goto L11;
    L17:
        m.d("RoomDataModel", "onJoinRoomRes can not found room for session id: %s", new Object[]{r2});
        return;
    L11:
        if (this.a.containsKey(r2) == false) goto L17;
        if (this.a.get(r2) == null) goto L17;
        if (this.a.get(r2) != r7) goto L22;
        r7.onLeaveRoomRes(r4, r8.version.longValue());
        return;
    L22:
        return;
    L18:
        m.d("RoomDataModel", "onJoinRoomRes proto response error uri:%d, room: %s", new Object[]{r3, r8});
        return;
    L20:
        m.d("RoomDataModel", "onJoinRoomRes proto response error, room is null", new Object[0]);
    }

    private void j(AbsVoiceRoom r7, Room r8) {
        if (r8 == null) goto L20;
        if (r7 == null) goto L20;
        String r2 = r8.session;
        Uri r3 = r8.uri;
        if (r3 != Uri.kUriMicOperateRes) goto L18;
        MicOperateRes r4 = r8.mic_operate_res;
        if (TextUtils.isEmpty(r2) == false) goto L11;
    L17:
        m.d("RoomDataModel", "onJoinRoomRes can not found room for session id: %s", new Object[]{r2});
        return;
    L11:
        if (this.a.containsKey(r2) == false) goto L17;
        if (this.a.get(r2) == null) goto L17;
        if (this.a.get(r2) != r7) goto L22;
        r7.onMicOperateRes(r4, r8.version.longValue());
        return;
    L22:
        return;
    L18:
        m.d("RoomDataModel", "onJoinRoomRes proto response error uri:%d, room: %s", new Object[]{r3, r8});
        return;
    L20:
        m.d("RoomDataModel", "onMicOperateRes proto response error, room is null", new Object[0]);
    }

    private void l(AbsVoiceRoom r9, Room r10) {
        if (r10 == null) goto L20;
        if (r9 == null) goto L20;
        String r2 = r10.session;
        if (r10.uri != Uri.kUriHeartbeatRes) goto L18;
        HeartbeatRes r3 = r10.heartbeat_res;
        com.yy.base.featurelog.d.b("FTVoice", "onRoomHeartbeatRes Voice Sdk = " + r3.voice_sdk, new Object[0]);
        if (TextUtils.isEmpty(r2) == false) goto L11;
    L17:
        m.d("RoomDataModel", "onRoomHeartbeatRes can not found room for session id: %s", new Object[]{r2});
        return;
    L11:
        if (this.a.containsKey(r2) == false) goto L17;
        if (this.a.get(r2) == null) goto L17;
        if (this.a.get(r2) != r9) goto L22;
        r9.onRoomHeartbeatRes(r3, r10.version.longValue());
        return;
    L22:
        return;
    L18:
        m.d("RoomDataModel", "onRoomHeartbeatRes proto response error uri, room: %s", new Object[]{r10});
        return;
    L20:
        m.d("RoomDataModel", "onRoomHeartbeatRes proto response error, room is null", new Object[0]);
    }

    private void m(Room r7) {
        String r0 = r7.session;
        Uri r1 = r7.uri;
        if (r1 != Uri.kUriStatusNotify) goto L10;
        StatusNotify r2 = r7.status_notify;
        if (TextUtils.isEmpty(r0) == true) goto L9;
        AbsVoiceRoom r3 = this.a.get(r0);
        if (r3 == null) goto L9;
        r3.onRoomNotify(r2, r7.version.longValue());
        return;
    L9:
        m.d("RoomDataModel", "onRoomNotify can not found room for session id: %s", new Object[]{r0});
        return;
    L10:
        m.d("RoomDataModel", "onRoomNotify proto response error uri:%d, room: %s", new Object[]{r1, r7});
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ long Yz() {
        return com.yy.hiyo.proto.notify.a.c(this);
    }

    public void e(AbsVoiceRoom r4, boolean r5) {
        if (r4 != null) goto L4;
        return;
    L4:
        m.l("RoomDataModel", "join room req,room:%s, mic:%b", new Object[]{r4.mSessionId, Boolean.valueOf(r5)});
        Header r0 = r.o().l("ikxd_room_d");
        r.o().G(new Room.Builder().header(r0).uri(Uri.kUriJoinRoomReq).session(r4.mSessionId).join_room_req(new JoinRoomReq.Builder().mic(Boolean.valueOf(r5)).build()).build(), new a(this, r4));
    }

    public void f(AbsVoiceRoom r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        m.l("RoomDataModel", "leave room req,room:%s", new Object[]{r4});
        Header r0 = r.o().l("ikxd_room_d");
        r.o().G(new Room.Builder().header(r0).uri(Uri.kUriLeaveRoomReq).session(r4.mSessionId).leave_room_req(new LeaveRoomReq.Builder().build()).build(), new b(this, r4));
    }

    public void g(AbsVoiceRoom r4, boolean r5) {
        m.l("RoomDataModel", "micOperateReq:%s!", new Object[]{r4.mSessionId});
        Header r0 = r.o().l("ikxd_room_d");
        r.o().G(new Room.Builder().header(r0).uri(Uri.kUriMicOperateReq).session(r4.mSessionId).mic_operate_req(new MicOperateReq.Builder().mic(Boolean.valueOf(r5)).build()).build(), new c(this, r4));
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ boolean g0() {
        return com.yy.hiyo.proto.callback.e.a(this);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public String h1() {
        return "ikxd_room_d";
    }

    public void k(@NonNull Room r1) {
        m(r1);
    }

    public void n(AbsVoiceRoom r4) {
        m.l("RoomDataModel", "roomHeartbeatReq:%s!", new Object[]{r4.mSessionId});
        Header r0 = r.o().l("ikxd_room_d");
        r.o().G(new Room.Builder().header(r0).uri(Uri.kUriHeartbeatReq).session(r4.mSessionId).heartbeat_req(new HeartbeatReq.Builder().build()).build(), new C2439d(this, r4));
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ boolean od() {
        return com.yy.hiyo.proto.notify.a.a(this);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* bridge */ /* synthetic */ void u(@NonNull Object r1) {
        k((Room) r1);
    }

    @Override // com.yy.hiyo.proto.notify.b
    public /* synthetic */ Class zJ() {
        return com.yy.hiyo.proto.notify.a.b(this);
    }
}
