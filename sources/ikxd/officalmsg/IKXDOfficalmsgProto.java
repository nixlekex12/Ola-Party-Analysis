package ikxd.officalmsg;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class IKXDOfficalmsgProto extends AndroidMessage<IKXDOfficalmsgProto, Builder> {
    public static final ProtoAdapter<IKXDOfficalmsgProto> ADAPTER = null;
    public static final Parcelable.Creator<IKXDOfficalmsgProto> CREATOR = null;
    public static final Uri DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "ikxd.officalmsg.SlipGameMsgReq#ADAPTER", tag = 10)
    public final SlipGameMsgReq slip_game_msg_req;

    @WireField(adapter = "ikxd.officalmsg.SlipGameMsgRes#ADAPTER", tag = 11)
    public final SlipGameMsgRes slip_game_msg_res;

    @WireField(adapter = "ikxd.officalmsg.Uri#ADAPTER", tag = 2)
    public final Uri uri;

    public static final class Builder extends Message.Builder<IKXDOfficalmsgProto, Builder> {
        private int _uri_value;
        public Header header;
        public SlipGameMsgReq slip_game_msg_req;
        public SlipGameMsgRes slip_game_msg_res;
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
        public IKXDOfficalmsgProto build() {
            return new IKXDOfficalmsgProto(this.header, this.uri, this._uri_value, this.slip_game_msg_req, this.slip_game_msg_res, super.buildUnknownFields());
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder slip_game_msg_req(SlipGameMsgReq r1) {
            this.slip_game_msg_req = r1;
            return this;
        }

        public Builder slip_game_msg_res(SlipGameMsgRes r1) {
            this.slip_game_msg_res = r1;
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
        ProtoAdapter<IKXDOfficalmsgProto> r0 = ProtoAdapter.newMessageAdapter(IKXDOfficalmsgProto.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = Uri.kUriNone;
    }

    public IKXDOfficalmsgProto(Header r8, Uri r9, int r10, SlipGameMsgReq r11, SlipGameMsgRes r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public IKXDOfficalmsgProto(Header r2, Uri r3, int r4, SlipGameMsgReq r5, SlipGameMsgRes r6, ByteString r7) {
        super(ADAPTER, r7);
        DEFAULT_URI.getValue();
        this.header = r2;
        this.uri = r3;
        this._uri_value = r4;
        this.slip_game_msg_req = r5;
        this.slip_game_msg_res = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof IKXDOfficalmsgProto) == true) goto L8;
        return false;
    L8:
        IKXDOfficalmsgProto r6 = (IKXDOfficalmsgProto) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L21;
        if (Internal.equals(this.uri, r6.uri) == false) goto L21;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L21;
        if (Internal.equals(this.slip_game_msg_req, r6.slip_game_msg_req) == false) goto L21;
        if (Internal.equals(this.slip_game_msg_res, r6.slip_game_msg_res) == false) goto L21;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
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
        SlipGameMsgReq r9 = this.slip_game_msg_req;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        SlipGameMsgRes r12 = this.slip_game_msg_res;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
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
        r0.slip_game_msg_req = this.slip_game_msg_req;
        r0.slip_game_msg_res = this.slip_game_msg_res;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
