package ikxd.cproxy;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class CProxy extends AndroidMessage<CProxy, Builder> {
    public static final ProtoAdapter<CProxy> ADAPTER = null;
    public static final Parcelable.Creator<CProxy> CREATOR = null;
    public static final Uri DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "ikxd.cproxy.HeartbeatReq#ADAPTER", tag = 16)
    public final HeartbeatReq heartbeat_req;

    @WireField(adapter = "ikxd.cproxy.HeartbeatRes#ADAPTER", tag = 17)
    public final HeartbeatRes heartbeat_res;

    @WireField(adapter = "ikxd.cproxy.JoinRoomReq#ADAPTER", tag = 12)
    public final JoinRoomReq join_room_req;

    @WireField(adapter = "ikxd.cproxy.JoinRoomRes#ADAPTER", tag = 13)
    public final JoinRoomRes join_room_res;

    @WireField(adapter = "ikxd.cproxy.LeaveRoomReq#ADAPTER", tag = 14)
    public final LeaveRoomReq leave_room_req;

    @WireField(adapter = "ikxd.cproxy.LeaveRoomRes#ADAPTER", tag = 15)
    public final LeaveRoomRes leave_room_res;

    @WireField(adapter = "ikxd.cproxy.ProbeNotify#ADAPTER", tag = 18)
    public final ProbeNotify probe_notify;

    @WireField(adapter = "ikxd.cproxy.ToastNotify#ADAPTER", tag = 11)
    public final ToastNotify toast_notify;

    @WireField(adapter = "ikxd.cproxy.Uri#ADAPTER", tag = 2)
    public final Uri uri;

    public static final class Builder extends Message.Builder<CProxy, Builder> {
        private int _uri_value;
        public Header header;
        public HeartbeatReq heartbeat_req;
        public HeartbeatRes heartbeat_res;
        public JoinRoomReq join_room_req;
        public JoinRoomRes join_room_res;
        public LeaveRoomReq leave_room_req;
        public LeaveRoomRes leave_room_res;
        public ProbeNotify probe_notify;
        public ToastNotify toast_notify;
        public Uri uri;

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
        public CProxy build() {
            return new CProxy(this.header, this.uri, this._uri_value, this.toast_notify, this.join_room_req, this.join_room_res, this.leave_room_req, this.leave_room_res, this.heartbeat_req, this.heartbeat_res, this.probe_notify, super.buildUnknownFields());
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

        public Builder probe_notify(ProbeNotify r1) {
            this.probe_notify = r1;
            return this;
        }

        public Builder toast_notify(ToastNotify r1) {
            this.toast_notify = r1;
            return this;
        }

        public Builder uri(Uri r2) {
            this.uri = r2;
            if (r2 == Uri.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<CProxy> r0 = ProtoAdapter.newMessageAdapter(CProxy.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = Uri.kUriNone;
    }

    public CProxy(Header r14, Uri r15, int r16, ToastNotify r17, JoinRoomReq r18, JoinRoomRes r19, LeaveRoomReq r20, LeaveRoomRes r21, HeartbeatReq r22, HeartbeatRes r23, ProbeNotify r24) {
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, ByteString.EMPTY);
    }

    public CProxy(Header r2, Uri r3, int r4, ToastNotify r5, JoinRoomReq r6, JoinRoomRes r7, LeaveRoomReq r8, LeaveRoomRes r9, HeartbeatReq r10, HeartbeatRes r11, ProbeNotify r12, ByteString r13) {
        super(ADAPTER, r13);
        DEFAULT_URI.getValue();
        this.header = r2;
        this.uri = r3;
        this._uri_value = r4;
        this.toast_notify = r5;
        this.join_room_req = r6;
        this.join_room_res = r7;
        this.leave_room_req = r8;
        this.leave_room_res = r9;
        this.heartbeat_req = r10;
        this.heartbeat_res = r11;
        this.probe_notify = r12;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CProxy) == true) goto L8;
        return false;
    L8:
        CProxy r6 = (CProxy) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L33:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L33;
        if (Internal.equals(this.uri, r6.uri) == false) goto L33;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L33;
        if (Internal.equals(this.toast_notify, r6.toast_notify) == false) goto L33;
        if (Internal.equals(this.join_room_req, r6.join_room_req) == false) goto L33;
        if (Internal.equals(this.join_room_res, r6.join_room_res) == false) goto L33;
        if (Internal.equals(this.leave_room_req, r6.leave_room_req) == false) goto L33;
        if (Internal.equals(this.leave_room_res, r6.leave_room_res) == false) goto L33;
        if (Internal.equals(this.heartbeat_req, r6.heartbeat_req) == false) goto L33;
        if (Internal.equals(this.heartbeat_res, r6.heartbeat_res) == false) goto L33;
        if (Internal.equals(this.probe_notify, r6.probe_notify) == false) goto L33;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L45;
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
        ToastNotify r9 = this.toast_notify;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        JoinRoomReq r12 = this.join_room_req;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        JoinRoomRes r15 = this.join_room_res;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        LeaveRoomReq r18 = this.leave_room_req;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        LeaveRoomRes r21 = this.leave_room_res;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        HeartbeatReq r24 = this.heartbeat_req;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        HeartbeatRes r27 = this.heartbeat_res;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        ProbeNotify r30 = this.probe_notify;
        if (r30 == null) goto L43;
        r3 = r30.hashCode();
    L43:
        int r31 = r29 + r3;
        this.hashCode = r31;
        return r31;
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
    L45:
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
        r0.toast_notify = this.toast_notify;
        r0.join_room_req = this.join_room_req;
        r0.join_room_res = this.join_room_res;
        r0.leave_room_req = this.leave_room_req;
        r0.leave_room_res = this.leave_room_res;
        r0.heartbeat_req = this.heartbeat_req;
        r0.heartbeat_res = this.heartbeat_res;
        r0.probe_notify = this.probe_notify;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
