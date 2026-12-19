package ikxd.room;

import android.os.Parcelable;
import com.huawei.hms.api.ConnectionResult;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class Room extends AndroidMessage<Room, Builder> {
    public static final ProtoAdapter<Room> ADAPTER = null;
    public static final Parcelable.Creator<Room> CREATOR = null;
    public static final String DEFAULT_SESSION = "";
    public static final Uri DEFAULT_URI = null;
    public static final Long DEFAULT_VERSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "ikxd.room.ChangeToBackgroundReq#ADAPTER", tag = 20)
    public final ChangeToBackgroundReq change_to_background_req;

    @WireField(adapter = "ikxd.room.ChangeToBackgroundRes#ADAPTER", tag = 21)
    public final ChangeToBackgroundRes change_to_background_res;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "ikxd.room.HeartbeatReq#ADAPTER", tag = 11)
    public final HeartbeatReq heartbeat_req;

    @WireField(adapter = "ikxd.room.HeartbeatRes#ADAPTER", tag = 12)
    public final HeartbeatRes heartbeat_res;

    @WireField(adapter = "ikxd.room.JoinRoomReq#ADAPTER", tag = 15)
    public final JoinRoomReq join_room_req;

    @WireField(adapter = "ikxd.room.JoinRoomRes#ADAPTER", tag = 16)
    public final JoinRoomRes join_room_res;

    @WireField(adapter = "ikxd.room.LeaveRoomReq#ADAPTER", tag = 17)
    public final LeaveRoomReq leave_room_req;

    @WireField(adapter = "ikxd.room.LeaveRoomRes#ADAPTER", tag = 18)
    public final LeaveRoomRes leave_room_res;

    @WireField(adapter = "ikxd.room.MicOperateReq#ADAPTER", tag = 13)
    public final MicOperateReq mic_operate_req;

    @WireField(adapter = "ikxd.room.MicOperateRes#ADAPTER", tag = 14)
    public final MicOperateRes mic_operate_res;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String session;

    @WireField(adapter = "ikxd.room.StatusNotify#ADAPTER", tag = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final StatusNotify status_notify;

    @WireField(adapter = "ikxd.room.Uri#ADAPTER", tag = 2)
    public final Uri uri;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long version;

    public static final class Builder extends Message.Builder<Room, Builder> {
        private int _uri_value;
        public ChangeToBackgroundReq change_to_background_req;
        public ChangeToBackgroundRes change_to_background_res;
        public Header header;
        public HeartbeatReq heartbeat_req;
        public HeartbeatRes heartbeat_res;
        public JoinRoomReq join_room_req;
        public JoinRoomRes join_room_res;
        public LeaveRoomReq leave_room_req;
        public LeaveRoomRes leave_room_res;
        public MicOperateReq mic_operate_req;
        public MicOperateRes mic_operate_res;
        public String session;
        public StatusNotify status_notify;
        public Uri uri;
        public long version;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._uri_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Room build() {
            return new Room(this.header, this.uri, this._uri_value, this.session, Long.valueOf(this.version), this.heartbeat_req, this.heartbeat_res, this.mic_operate_req, this.mic_operate_res, this.join_room_req, this.join_room_res, this.leave_room_req, this.leave_room_res, this.status_notify, this.change_to_background_req, this.change_to_background_res, super.buildUnknownFields());
        }

        public Builder change_to_background_req(ChangeToBackgroundReq r1) {
            this.change_to_background_req = r1;
            return this;
        }

        public Builder change_to_background_res(ChangeToBackgroundRes r1) {
            this.change_to_background_res = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder heartbeat_req(HeartbeatReq r1) {
            this.heartbeat_req = r1;
            return this;
        }

        public Builder heartbeat_res(HeartbeatRes r1) {
            this.heartbeat_res = r1;
            return this;
        }

        public Builder join_room_req(JoinRoomReq r1) {
            this.join_room_req = r1;
            return this;
        }

        public Builder join_room_res(JoinRoomRes r1) {
            this.join_room_res = r1;
            return this;
        }

        public Builder leave_room_req(LeaveRoomReq r1) {
            this.leave_room_req = r1;
            return this;
        }

        public Builder leave_room_res(LeaveRoomRes r1) {
            this.leave_room_res = r1;
            return this;
        }

        public Builder mic_operate_req(MicOperateReq r1) {
            this.mic_operate_req = r1;
            return this;
        }

        public Builder mic_operate_res(MicOperateRes r1) {
            this.mic_operate_res = r1;
            return this;
        }

        public Builder session(String r1) {
            this.session = r1;
            return this;
        }

        public Builder status_notify(StatusNotify r1) {
            this.status_notify = r1;
            return this;
        }

        public Builder uri(Uri r2) {
            this.uri = r2;
            if (r2 == Uri.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }

        public Builder version(Long r3) {
            this.version = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<Room> r0 = ProtoAdapter.newMessageAdapter(Room.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = Uri.kUriNone;
        DEFAULT_VERSION = 0L;
    }

    public Room(Header r19, Uri r20, int r21, String r22, Long r23, HeartbeatReq r24, HeartbeatRes r25, MicOperateReq r26, MicOperateRes r27, JoinRoomReq r28, JoinRoomRes r29, LeaveRoomReq r30, LeaveRoomRes r31, StatusNotify r32, ChangeToBackgroundReq r33, ChangeToBackgroundRes r34) {
        this(r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, ByteString.EMPTY);
    }

    public Room(Header r4, Uri r5, int r6, String r7, Long r8, HeartbeatReq r9, HeartbeatRes r10, MicOperateReq r11, MicOperateRes r12, JoinRoomReq r13, JoinRoomRes r14, LeaveRoomReq r15, LeaveRoomRes r16, StatusNotify r17, ChangeToBackgroundReq r18, ChangeToBackgroundRes r19, ByteString r20) {
        super(ADAPTER, r20);
        DEFAULT_URI.getValue();
        this.header = r4;
        this.uri = r5;
        this._uri_value = r6;
        this.session = r7;
        this.version = r8;
        this.heartbeat_req = r9;
        this.heartbeat_res = r10;
        this.mic_operate_req = r11;
        this.mic_operate_res = r12;
        this.join_room_req = r13;
        this.join_room_res = r14;
        this.leave_room_req = r15;
        this.leave_room_res = r16;
        this.status_notify = r17;
        this.change_to_background_req = r18;
        this.change_to_background_res = r19;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Room) == true) goto L8;
        return false;
    L8:
        Room r6 = (Room) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L43:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L43;
        if (Internal.equals(this.uri, r6.uri) == false) goto L43;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L43;
        if (Internal.equals(this.session, r6.session) == false) goto L43;
        if (Internal.equals(this.version, r6.version) == false) goto L43;
        if (Internal.equals(this.heartbeat_req, r6.heartbeat_req) == false) goto L43;
        if (Internal.equals(this.heartbeat_res, r6.heartbeat_res) == false) goto L43;
        if (Internal.equals(this.mic_operate_req, r6.mic_operate_req) == false) goto L43;
        if (Internal.equals(this.mic_operate_res, r6.mic_operate_res) == false) goto L43;
        if (Internal.equals(this.join_room_req, r6.join_room_req) == false) goto L43;
        if (Internal.equals(this.join_room_res, r6.join_room_res) == false) goto L43;
        if (Internal.equals(this.leave_room_req, r6.leave_room_req) == false) goto L43;
        if (Internal.equals(this.leave_room_res, r6.leave_room_res) == false) goto L43;
        if (Internal.equals(this.status_notify, r6.status_notify) == false) goto L43;
        if (Internal.equals(this.change_to_background_req, r6.change_to_background_req) == false) goto L43;
        if (Internal.equals(this.change_to_background_res, r6.change_to_background_res) == false) goto L43;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L65;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Uri r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._uri_value) * 37;
        String r9 = this.session;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.version;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        HeartbeatReq r15 = this.heartbeat_req;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        HeartbeatRes r18 = this.heartbeat_res;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        MicOperateReq r21 = this.mic_operate_req;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        MicOperateRes r24 = this.mic_operate_res;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        JoinRoomReq r27 = this.join_room_req;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        JoinRoomRes r30 = this.join_room_res;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        LeaveRoomReq r33 = this.leave_room_req;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        LeaveRoomRes r36 = this.leave_room_res;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        StatusNotify r39 = this.status_notify;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        ChangeToBackgroundReq r42 = this.change_to_background_req;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        ChangeToBackgroundRes r45 = this.change_to_background_res;
        if (r45 == null) goto L63;
        r3 = r45.hashCode();
    L63:
        int r46 = r44 + r3;
        this.hashCode = r46;
        return r46;
    L59:
        r43 = 0;
        goto L60
    L55:
        r40 = 0;
        goto L56
    L51:
        r37 = 0;
        goto L52
    L47:
        r34 = 0;
        goto L48
    L43:
        r31 = 0;
        goto L44
    L39:
        r28 = 0;
        goto L40
    L35:
        r25 = 0;
        goto L36
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L65:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.header = this.header;
        r0.uri = this.uri;
        Builder.access$002(r0, this._uri_value);
        r0.session = this.session;
        r0.version = this.version.longValue();
        r0.heartbeat_req = this.heartbeat_req;
        r0.heartbeat_res = this.heartbeat_res;
        r0.mic_operate_req = this.mic_operate_req;
        r0.mic_operate_res = this.mic_operate_res;
        r0.join_room_req = this.join_room_req;
        r0.join_room_res = this.join_room_res;
        r0.leave_room_req = this.leave_room_req;
        r0.leave_room_res = this.leave_room_res;
        r0.status_notify = this.status_notify;
        r0.change_to_background_req = this.change_to_background_req;
        r0.change_to_background_res = this.change_to_background_res;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
