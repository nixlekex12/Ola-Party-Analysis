package ikxd.gameproxy;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GameProxy extends AndroidMessage<GameProxy, Builder> {
    public static final ProtoAdapter<GameProxy> ADAPTER = null;
    public static final Parcelable.Creator<GameProxy> CREATOR = null;
    public static final Uri DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "ikxd.gameproxy.GameDataNotify#ADAPTER", tag = 13)
    public final GameDataNotify game_data_notify;

    @WireField(adapter = "ikxd.gameproxy.GameDataReq#ADAPTER", tag = 11)
    public final GameDataReq game_data_req;

    @WireField(adapter = "ikxd.gameproxy.GameDataRes#ADAPTER", tag = 12)
    public final GameDataRes game_data_res;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "ikxd.gameproxy.Uri#ADAPTER", tag = 2)
    public final Uri uri;

    public static final class Builder extends Message.Builder<GameProxy, Builder> {
        private int _uri_value;
        public GameDataNotify game_data_notify;
        public GameDataReq game_data_req;
        public GameDataRes game_data_res;
        public Header header;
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
        public GameProxy build() {
            return new GameProxy(this.header, this.uri, this._uri_value, this.game_data_req, this.game_data_res, this.game_data_notify, super.buildUnknownFields());
        }

        public Builder game_data_notify(GameDataNotify r1) {
            this.game_data_notify = r1;
            return this;
        }

        public Builder game_data_req(GameDataReq r1) {
            this.game_data_req = r1;
            return this;
        }

        public Builder game_data_res(GameDataRes r1) {
            this.game_data_res = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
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
        ProtoAdapter<GameProxy> r0 = ProtoAdapter.newMessageAdapter(GameProxy.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = Uri.kUriNone;
    }

    public GameProxy(Header r9, Uri r10, int r11, GameDataReq r12, GameDataRes r13, GameDataNotify r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GameProxy(Header r2, Uri r3, int r4, GameDataReq r5, GameDataRes r6, GameDataNotify r7, ByteString r8) {
        super(ADAPTER, r8);
        DEFAULT_URI.getValue();
        this.header = r2;
        this.uri = r3;
        this._uri_value = r4;
        this.game_data_req = r5;
        this.game_data_res = r6;
        this.game_data_notify = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameProxy) == true) goto L8;
        return false;
    L8:
        GameProxy r6 = (GameProxy) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L23;
        if (Internal.equals(this.uri, r6.uri) == false) goto L23;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L23;
        if (Internal.equals(this.game_data_req, r6.game_data_req) == false) goto L23;
        if (Internal.equals(this.game_data_res, r6.game_data_res) == false) goto L23;
        if (Internal.equals(this.game_data_notify, r6.game_data_notify) == false) goto L23;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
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
        GameDataReq r9 = this.game_data_req;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        GameDataRes r12 = this.game_data_res;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        GameDataNotify r15 = this.game_data_notify;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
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
    L25:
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
        r0.game_data_req = this.game_data_req;
        r0.game_data_res = this.game_data_res;
        r0.game_data_notify = this.game_data_notify;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
