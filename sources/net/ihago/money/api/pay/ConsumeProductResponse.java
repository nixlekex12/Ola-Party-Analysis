package net.ihago.money.api.pay;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ConsumeProductResponse extends AndroidMessage<ConsumeProductResponse, Builder> {
    public static final ProtoAdapter<ConsumeProductResponse> ADAPTER = null;
    public static final Parcelable.Creator<ConsumeProductResponse> CREATOR = null;
    public static final Integer DEFAULT_CODE = null;
    public static final String DEFAULT_EXTERNORDERID = "";
    public static final String DEFAULT_MESSAGE = "";
    public static final Long DEFAULT_ORDERID = null;
    public static final Integer DEFAULT_RET = null;
    public static final String DEFAULT_SEQID = "";
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String externOrderId;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long orderId;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer ret;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String seqId;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long uid;

    public static final class Builder extends Message.Builder<ConsumeProductResponse, Builder> {
        public int code;
        public String externOrderId;
        public String message;
        public long orderId;
        public int ret;
        public String seqId;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ConsumeProductResponse build() {
            return new ConsumeProductResponse(Integer.valueOf(this.ret), Long.valueOf(this.uid), this.externOrderId, Integer.valueOf(this.code), this.message, Long.valueOf(this.orderId), this.seqId, super.buildUnknownFields());
        }

        public Builder code(Integer r1) {
            this.code = r1.intValue();
            return this;
        }

        public Builder externOrderId(String r1) {
            this.externOrderId = r1;
            return this;
        }

        public Builder message(String r1) {
            this.message = r1;
            return this;
        }

        public Builder orderId(Long r3) {
            this.orderId = r3.longValue();
            return this;
        }

        public Builder ret(Integer r1) {
            this.ret = r1.intValue();
            return this;
        }

        public Builder seqId(String r1) {
            this.seqId = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ConsumeProductResponse> r0 = ProtoAdapter.newMessageAdapter(ConsumeProductResponse.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RET = 0;
        DEFAULT_UID = 0L;
        DEFAULT_CODE = 0;
        DEFAULT_ORDERID = 0L;
    }

    public ConsumeProductResponse(Integer r10, Long r11, String r12, Integer r13, String r14, Long r15, String r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public ConsumeProductResponse(Integer r2, Long r3, String r4, Integer r5, String r6, Long r7, String r8, ByteString r9) {
        super(ADAPTER, r9);
        this.ret = r2;
        this.uid = r3;
        this.externOrderId = r4;
        this.code = r5;
        this.message = r6;
        this.orderId = r7;
        this.seqId = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ConsumeProductResponse) == true) goto L8;
        return false;
    L8:
        ConsumeProductResponse r6 = (ConsumeProductResponse) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.ret, r6.ret) == false) goto L25;
        if (Internal.equals(this.uid, r6.uid) == false) goto L25;
        if (Internal.equals(this.externOrderId, r6.externOrderId) == false) goto L25;
        if (Internal.equals(this.code, r6.code) == false) goto L25;
        if (Internal.equals(this.message, r6.message) == false) goto L25;
        if (Internal.equals(this.orderId, r6.orderId) == false) goto L25;
        if (Internal.equals(this.seqId, r6.seqId) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.ret;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.externOrderId;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.code;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.message;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.orderId;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.seqId;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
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
    L33:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.ret = this.ret.intValue();
        r0.uid = this.uid.longValue();
        r0.externOrderId = this.externOrderId;
        r0.code = this.code.intValue();
        r0.message = this.message;
        r0.orderId = this.orderId.longValue();
        r0.seqId = this.seqId;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
