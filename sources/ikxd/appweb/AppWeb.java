package ikxd.appweb;

import android.os.Parcelable;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class AppWeb extends AndroidMessage<AppWeb, Builder> {
    public static final ProtoAdapter<AppWeb> ADAPTER = null;
    public static final Parcelable.Creator<AppWeb> CREATOR = null;
    public static final Uri DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "ikxd.appweb.GetGameKVReq#ADAPTER", tag = 23)
    public final GetGameKVReq get_game_kv_req;

    @WireField(adapter = "ikxd.appweb.GetGameKVRes#ADAPTER", tag = 24)
    public final GetGameKVRes get_game_kv_res;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "ikxd.appweb.NewGameKVNotify#ADAPTER", tag = AvailableCode.HMS_IS_SPOOF)
    public final NewGameKVNotify new_game_kv_notify;

    @WireField(adapter = "ikxd.appweb.TransMsgToServerReq#ADAPTER", tag = AvailableCode.USER_IGNORE_PREVIOUS_POPUP)
    public final TransMsgToServerReq trans_msg_to_server_req;

    @WireField(adapter = "ikxd.appweb.TransMsgToServerRes#ADAPTER", tag = AvailableCode.APP_IS_BACKGROUND_OR_LOCKED)
    public final TransMsgToServerRes trans_msg_to_server_res;

    @WireField(adapter = "ikxd.appweb.TransMsgToWebNotify#ADAPTER", tag = 30)
    public final TransMsgToWebNotify trans_msg_to_web_notify;

    @WireField(adapter = "ikxd.appweb.TransMsgToWebReq#ADAPTER", tag = AvailableCode.ERROR_ON_ACTIVITY_RESULT)
    public final TransMsgToWebReq trans_msg_to_web_req;

    @WireField(adapter = "ikxd.appweb.TransMsgToWebRes#ADAPTER", tag = AvailableCode.ERROR_NO_ACTIVITY)
    public final TransMsgToWebRes trans_msg_to_web_res;

    @WireField(adapter = "ikxd.appweb.Uri#ADAPTER", tag = 2)
    public final Uri uri;

    public static final class Builder extends Message.Builder<AppWeb, Builder> {
        private int _uri_value;
        public GetGameKVReq get_game_kv_req;
        public GetGameKVRes get_game_kv_res;
        public Header header;
        public NewGameKVNotify new_game_kv_notify;
        public TransMsgToServerReq trans_msg_to_server_req;
        public TransMsgToServerRes trans_msg_to_server_res;
        public TransMsgToWebNotify trans_msg_to_web_notify;
        public TransMsgToWebReq trans_msg_to_web_req;
        public TransMsgToWebRes trans_msg_to_web_res;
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
        public AppWeb build() {
            return new AppWeb(this.header, this.uri, this._uri_value, this.get_game_kv_req, this.get_game_kv_res, this.trans_msg_to_web_req, this.trans_msg_to_web_res, this.trans_msg_to_server_req, this.trans_msg_to_server_res, this.new_game_kv_notify, this.trans_msg_to_web_notify, super.buildUnknownFields());
        }

        public Builder get_game_kv_req(GetGameKVReq r1) {
            this.get_game_kv_req = r1;
            return this;
        }

        public Builder get_game_kv_res(GetGameKVRes r1) {
            this.get_game_kv_res = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder new_game_kv_notify(NewGameKVNotify r1) {
            this.new_game_kv_notify = r1;
            return this;
        }

        public Builder trans_msg_to_server_req(TransMsgToServerReq r1) {
            this.trans_msg_to_server_req = r1;
            return this;
        }

        public Builder trans_msg_to_server_res(TransMsgToServerRes r1) {
            this.trans_msg_to_server_res = r1;
            return this;
        }

        public Builder trans_msg_to_web_notify(TransMsgToWebNotify r1) {
            this.trans_msg_to_web_notify = r1;
            return this;
        }

        public Builder trans_msg_to_web_req(TransMsgToWebReq r1) {
            this.trans_msg_to_web_req = r1;
            return this;
        }

        public Builder trans_msg_to_web_res(TransMsgToWebRes r1) {
            this.trans_msg_to_web_res = r1;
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
        ProtoAdapter<AppWeb> r0 = ProtoAdapter.newMessageAdapter(AppWeb.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = Uri.kUriNone;
    }

    public AppWeb(Header r14, Uri r15, int r16, GetGameKVReq r17, GetGameKVRes r18, TransMsgToWebReq r19, TransMsgToWebRes r20, TransMsgToServerReq r21, TransMsgToServerRes r22, NewGameKVNotify r23, TransMsgToWebNotify r24) {
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, ByteString.EMPTY);
    }

    public AppWeb(Header r2, Uri r3, int r4, GetGameKVReq r5, GetGameKVRes r6, TransMsgToWebReq r7, TransMsgToWebRes r8, TransMsgToServerReq r9, TransMsgToServerRes r10, NewGameKVNotify r11, TransMsgToWebNotify r12, ByteString r13) {
        super(ADAPTER, r13);
        DEFAULT_URI.getValue();
        this.header = r2;
        this.uri = r3;
        this._uri_value = r4;
        this.get_game_kv_req = r5;
        this.get_game_kv_res = r6;
        this.trans_msg_to_web_req = r7;
        this.trans_msg_to_web_res = r8;
        this.trans_msg_to_server_req = r9;
        this.trans_msg_to_server_res = r10;
        this.new_game_kv_notify = r11;
        this.trans_msg_to_web_notify = r12;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AppWeb) == true) goto L8;
        return false;
    L8:
        AppWeb r6 = (AppWeb) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L33:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L33;
        if (Internal.equals(this.uri, r6.uri) == false) goto L33;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L33;
        if (Internal.equals(this.get_game_kv_req, r6.get_game_kv_req) == false) goto L33;
        if (Internal.equals(this.get_game_kv_res, r6.get_game_kv_res) == false) goto L33;
        if (Internal.equals(this.trans_msg_to_web_req, r6.trans_msg_to_web_req) == false) goto L33;
        if (Internal.equals(this.trans_msg_to_web_res, r6.trans_msg_to_web_res) == false) goto L33;
        if (Internal.equals(this.trans_msg_to_server_req, r6.trans_msg_to_server_req) == false) goto L33;
        if (Internal.equals(this.trans_msg_to_server_res, r6.trans_msg_to_server_res) == false) goto L33;
        if (Internal.equals(this.new_game_kv_notify, r6.new_game_kv_notify) == false) goto L33;
        if (Internal.equals(this.trans_msg_to_web_notify, r6.trans_msg_to_web_notify) == false) goto L33;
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
        GetGameKVReq r9 = this.get_game_kv_req;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        GetGameKVRes r12 = this.get_game_kv_res;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        TransMsgToWebReq r15 = this.trans_msg_to_web_req;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        TransMsgToWebRes r18 = this.trans_msg_to_web_res;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        TransMsgToServerReq r21 = this.trans_msg_to_server_req;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        TransMsgToServerRes r24 = this.trans_msg_to_server_res;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        NewGameKVNotify r27 = this.new_game_kv_notify;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        TransMsgToWebNotify r30 = this.trans_msg_to_web_notify;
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
        r0.get_game_kv_req = this.get_game_kv_req;
        r0.get_game_kv_res = this.get_game_kv_res;
        r0.trans_msg_to_web_req = this.trans_msg_to_web_req;
        r0.trans_msg_to_web_res = this.trans_msg_to_web_res;
        r0.trans_msg_to_server_req = this.trans_msg_to_server_req;
        r0.trans_msg_to_server_res = this.trans_msg_to_server_res;
        r0.new_game_kv_notify = this.new_game_kv_notify;
        r0.trans_msg_to_web_notify = this.trans_msg_to_web_notify;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
