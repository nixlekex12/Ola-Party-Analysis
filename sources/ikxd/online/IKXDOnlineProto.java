package ikxd.online;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class IKXDOnlineProto extends AndroidMessage<IKXDOnlineProto, Builder> {
    public static final ProtoAdapter<IKXDOnlineProto> ADAPTER = null;
    public static final Parcelable.Creator<IKXDOnlineProto> CREATOR = null;
    public static final Uri DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "ikxd.online.HeartBeatReq#ADAPTER", tag = 5)
    public final HeartBeatReq heartbeat_req;

    @WireField(adapter = "ikxd.online.HeartBeatRes#ADAPTER", tag = 6)
    public final HeartBeatRes heartbeat_res;

    @WireField(adapter = "ikxd.online.Uri#ADAPTER", tag = 2)
    public final Uri uri;

    @WireField(adapter = "ikxd.online.GetUserStatusReq#ADAPTER", tag = 3)
    public final GetUserStatusReq user_online_status_req;

    @WireField(adapter = "ikxd.online.GetUserStatusRes#ADAPTER", tag = 4)
    public final GetUserStatusRes user_online_status_res;

    public static final class Builder extends Message.Builder<IKXDOnlineProto, Builder> {
        private int _uri_value;
        public Header header;
        public HeartBeatReq heartbeat_req;
        public HeartBeatRes heartbeat_res;
        public Uri uri;
        public GetUserStatusReq user_online_status_req;
        public GetUserStatusRes user_online_status_res;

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
        public IKXDOnlineProto build() {
            return new IKXDOnlineProto(this.header, this.uri, this._uri_value, this.user_online_status_req, this.user_online_status_res, this.heartbeat_req, this.heartbeat_res, super.buildUnknownFields());
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder heartbeat_req(HeartBeatReq r1) {
            this.heartbeat_req = r1;
            return this;
        }

        public Builder heartbeat_res(HeartBeatRes r1) {
            this.heartbeat_res = r1;
            return this;
        }

        public Builder uri(Uri r2) {
            this.uri = r2;
            if (r2 == Uri.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }

        public Builder user_online_status_req(GetUserStatusReq r1) {
            this.user_online_status_req = r1;
            return this;
        }

        public Builder user_online_status_res(GetUserStatusRes r1) {
            this.user_online_status_res = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<IKXDOnlineProto> r0 = ProtoAdapter.newMessageAdapter(IKXDOnlineProto.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = Uri.kOnlineUriNone;
    }

    public IKXDOnlineProto(Header r10, Uri r11, int r12, GetUserStatusReq r13, GetUserStatusRes r14, HeartBeatReq r15, HeartBeatRes r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public IKXDOnlineProto(Header r2, Uri r3, int r4, GetUserStatusReq r5, GetUserStatusRes r6, HeartBeatReq r7, HeartBeatRes r8, ByteString r9) {
        super(ADAPTER, r9);
        DEFAULT_URI.getValue();
        this.header = r2;
        this.uri = r3;
        this._uri_value = r4;
        this.user_online_status_req = r5;
        this.user_online_status_res = r6;
        this.heartbeat_req = r7;
        this.heartbeat_res = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof IKXDOnlineProto) == true) goto L8;
        return false;
    L8:
        IKXDOnlineProto r6 = (IKXDOnlineProto) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L25;
        if (Internal.equals(this.uri, r6.uri) == false) goto L25;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L25;
        if (Internal.equals(this.user_online_status_req, r6.user_online_status_req) == false) goto L25;
        if (Internal.equals(this.user_online_status_res, r6.user_online_status_res) == false) goto L25;
        if (Internal.equals(this.heartbeat_req, r6.heartbeat_req) == false) goto L25;
        if (Internal.equals(this.heartbeat_res, r6.heartbeat_res) == false) goto L25;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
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
        GetUserStatusReq r9 = this.user_online_status_req;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        GetUserStatusRes r12 = this.user_online_status_res;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        HeartBeatReq r15 = this.heartbeat_req;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        HeartBeatRes r18 = this.heartbeat_res;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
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
    L29:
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
        r0.user_online_status_req = this.user_online_status_req;
        r0.user_online_status_res = this.user_online_status_res;
        r0.heartbeat_req = this.heartbeat_req;
        r0.heartbeat_res = this.heartbeat_res;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
