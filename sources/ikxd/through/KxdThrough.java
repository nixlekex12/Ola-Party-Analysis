package ikxd.through;

import android.os.Parcelable;
import com.google.android.gms.location.LocationRequest;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class KxdThrough extends AndroidMessage<KxdThrough, Builder> {
    public static final ProtoAdapter<KxdThrough> ADAPTER = null;
    public static final Parcelable.Creator<KxdThrough> CREATOR = null;
    public static final Uri DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _uri_value;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "ikxd.through.SendMessageNotify#ADAPTER", tag = LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY)
    public final SendMessageNotify send_message_notify;

    @WireField(adapter = "ikxd.through.SendMessageReq#ADAPTER", tag = 100)
    public final SendMessageReq send_message_req;

    @WireField(adapter = "ikxd.through.SendMessageRes#ADAPTER", tag = 101)
    public final SendMessageRes send_message_res;

    @WireField(adapter = "ikxd.through.Uri#ADAPTER", tag = 2)
    public final Uri uri;

    @WireField(adapter = "ikxd.through.WebMessageNotify#ADAPTER", tag = LocationRequest.PRIORITY_NO_POWER)
    public final WebMessageNotify web_message_notify;

    @WireField(adapter = "ikxd.through.WebMessageReq#ADAPTER", tag = 103)
    public final WebMessageReq web_message_req;

    @WireField(adapter = "ikxd.through.WebMessageRes#ADAPTER", tag = LocationRequest.PRIORITY_LOW_POWER)
    public final WebMessageRes web_message_res;

    public static final class Builder extends Message.Builder<KxdThrough, Builder> {
        private int _uri_value;
        public Header header;
        public SendMessageNotify send_message_notify;
        public SendMessageReq send_message_req;
        public SendMessageRes send_message_res;
        public Uri uri;
        public WebMessageNotify web_message_notify;
        public WebMessageReq web_message_req;
        public WebMessageRes web_message_res;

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
        public KxdThrough build() {
            return new KxdThrough(this.header, this.uri, this._uri_value, this.send_message_req, this.send_message_res, this.send_message_notify, this.web_message_req, this.web_message_res, this.web_message_notify, super.buildUnknownFields());
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder send_message_notify(SendMessageNotify r1) {
            this.send_message_notify = r1;
            return this;
        }

        public Builder send_message_req(SendMessageReq r1) {
            this.send_message_req = r1;
            return this;
        }

        public Builder send_message_res(SendMessageRes r1) {
            this.send_message_res = r1;
            return this;
        }

        public Builder uri(Uri r2) {
            this.uri = r2;
            if (r2 == Uri.UNRECOGNIZED) goto L5;
            this._uri_value = r2.getValue();
        L5:
            return this;
        }

        public Builder web_message_notify(WebMessageNotify r1) {
            this.web_message_notify = r1;
            return this;
        }

        public Builder web_message_req(WebMessageReq r1) {
            this.web_message_req = r1;
            return this;
        }

        public Builder web_message_res(WebMessageRes r1) {
            this.web_message_res = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<KxdThrough> r0 = ProtoAdapter.newMessageAdapter(KxdThrough.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = Uri.kUriSendMessageReq;
    }

    public KxdThrough(Header r12, Uri r13, int r14, SendMessageReq r15, SendMessageRes r16, SendMessageNotify r17, WebMessageReq r18, WebMessageRes r19, WebMessageNotify r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public KxdThrough(Header r2, Uri r3, int r4, SendMessageReq r5, SendMessageRes r6, SendMessageNotify r7, WebMessageReq r8, WebMessageRes r9, WebMessageNotify r10, ByteString r11) {
        super(ADAPTER, r11);
        DEFAULT_URI.getValue();
        this.header = r2;
        this.uri = r3;
        this._uri_value = r4;
        this.send_message_req = r5;
        this.send_message_res = r6;
        this.send_message_notify = r7;
        this.web_message_req = r8;
        this.web_message_res = r9;
        this.web_message_notify = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof KxdThrough) == true) goto L8;
        return false;
    L8:
        KxdThrough r6 = (KxdThrough) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L29;
        if (Internal.equals(this.uri, r6.uri) == false) goto L29;
        if (Internal.equals(Integer.valueOf(this._uri_value), Integer.valueOf(r6._uri_value)) == false) goto L29;
        if (Internal.equals(this.send_message_req, r6.send_message_req) == false) goto L29;
        if (Internal.equals(this.send_message_res, r6.send_message_res) == false) goto L29;
        if (Internal.equals(this.send_message_notify, r6.send_message_notify) == false) goto L29;
        if (Internal.equals(this.web_message_req, r6.web_message_req) == false) goto L29;
        if (Internal.equals(this.web_message_res, r6.web_message_res) == false) goto L29;
        if (Internal.equals(this.web_message_notify, r6.web_message_notify) == false) goto L29;
        return true;
    }

    public final int getUriValue() {
        return this._uri_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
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
        SendMessageReq r9 = this.send_message_req;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        SendMessageRes r12 = this.send_message_res;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        SendMessageNotify r15 = this.send_message_notify;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        WebMessageReq r18 = this.web_message_req;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        WebMessageRes r21 = this.web_message_res;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        WebMessageNotify r24 = this.web_message_notify;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
        this.hashCode = r25;
        return r25;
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
    L37:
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
        r0.send_message_req = this.send_message_req;
        r0.send_message_res = this.send_message_res;
        r0.send_message_notify = this.send_message_notify;
        r0.web_message_req = this.web_message_req;
        r0.web_message_res = this.web_message_res;
        r0.web_message_notify = this.web_message_notify;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
