package net.ihago.ymicro.srv.ypush;

import android.os.Parcelable;
import com.huawei.hms.api.ConnectionResult;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CommonNotice extends AndroidMessage<CommonNotice, Builder> {
    public static final ProtoAdapter<CommonNotice> ADAPTER = null;
    public static final Parcelable.Creator<CommonNotice> CREATOR = null;
    public static final ByteString DEFAULT_PAYLOAD = null;
    public static final PayloadType DEFAULT_PAYLOADTYPE = null;
    public static final String DEFAULT_SNAME = "";
    public static final Long DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _payloadtype_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", tag = 20)
    public final ByteString payload;

    @WireField(adapter = "net.ihago.ymicro.srv.ypush.PayloadType#ADAPTER", tag = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final PayloadType payloadtype;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String sname;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long uri;

    public static final class Builder extends Message.Builder<CommonNotice, Builder> {
        private int _payloadtype_value;
        public ByteString payload;
        public PayloadType payloadtype;
        public String sname;
        public long uri;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._payloadtype_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CommonNotice build() {
            return new CommonNotice(this.sname, Long.valueOf(this.uri), this.payloadtype, this._payloadtype_value, this.payload, super.buildUnknownFields());
        }

        public Builder payload(ByteString r1) {
            this.payload = r1;
            return this;
        }

        public Builder payloadtype(PayloadType r2) {
            this.payloadtype = r2;
            if (r2 == PayloadType.UNRECOGNIZED) goto L5;
            this._payloadtype_value = r2.getValue();
        L5:
            return this;
        }

        public Builder sname(String r1) {
            this.sname = r1;
            return this;
        }

        public Builder uri(Long r3) {
            this.uri = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CommonNotice> r0 = ProtoAdapter.newMessageAdapter(CommonNotice.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = 0L;
        DEFAULT_PAYLOADTYPE = PayloadType.PAYLOAD_TYPE_PB;
        DEFAULT_PAYLOAD = ByteString.EMPTY;
    }

    public CommonNotice(String r8, Long r9, PayloadType r10, int r11, ByteString r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public CommonNotice(String r2, Long r3, PayloadType r4, int r5, ByteString r6, ByteString r7) {
        super(ADAPTER, r7);
        DEFAULT_PAYLOADTYPE.getValue();
        this.sname = r2;
        this.uri = r3;
        this.payloadtype = r4;
        this._payloadtype_value = r5;
        this.payload = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CommonNotice) == true) goto L8;
        return false;
    L8:
        CommonNotice r6 = (CommonNotice) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.sname, r6.sname) == false) goto L21;
        if (Internal.equals(this.uri, r6.uri) == false) goto L21;
        if (Internal.equals(this.payloadtype, r6.payloadtype) == false) goto L21;
        if (Internal.equals(Integer.valueOf(this._payloadtype_value), Integer.valueOf(r6._payloadtype_value)) == false) goto L21;
        if (Internal.equals(this.payload, r6.payload) == false) goto L21;
        return true;
    }

    public final int getPayloadtypeValue() {
        return this._payloadtype_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.sname;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        PayloadType r9 = this.payloadtype;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this._payloadtype_value) * 37;
        ByteString r12 = this.payload;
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
        r0.sname = this.sname;
        r0.uri = this.uri.longValue();
        r0.payloadtype = this.payloadtype;
        Builder.access$002(r0, this._payloadtype_value);
        r0.payload = this.payload;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
