package net.ihago.money.api.pay;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ConsumeProductRequest extends AndroidMessage<ConsumeProductRequest, Builder> {
    public static final ProtoAdapter<ConsumeProductRequest> ADAPTER = null;
    public static final Parcelable.Creator<ConsumeProductRequest> CREATOR = null;
    public static final Long DEFAULT_AMOUNT = null;
    public static final Integer DEFAULT_CURRENCYTYPE = null;
    public static final String DEFAULT_EXPAND = "";
    public static final String DEFAULT_SEQID = "";
    public static final Long DEFAULT_UID = null;
    public static final String DEFAULT_USERIP = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long amount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer currencyType;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String expand;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String seqId;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String userIp;

    public static final class Builder extends Message.Builder<ConsumeProductRequest, Builder> {
        public long amount;
        public int currencyType;
        public String expand;
        public String seqId;
        public long uid;
        public String userIp;

        public Builder() {
        }

        public Builder amount(Long r3) {
            this.amount = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ConsumeProductRequest build() {
            return new ConsumeProductRequest(Long.valueOf(this.uid), Long.valueOf(this.amount), Integer.valueOf(this.currencyType), this.userIp, this.seqId, this.expand, super.buildUnknownFields());
        }

        public Builder currencyType(Integer r1) {
            this.currencyType = r1.intValue();
            return this;
        }

        public Builder expand(String r1) {
            this.expand = r1;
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

        public Builder userIp(String r1) {
            this.userIp = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ConsumeProductRequest> r0 = ProtoAdapter.newMessageAdapter(ConsumeProductRequest.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_AMOUNT = 0L;
        DEFAULT_CURRENCYTYPE = 0;
    }

    public ConsumeProductRequest(Long r9, Long r10, Integer r11, String r12, String r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public ConsumeProductRequest(Long r2, Long r3, Integer r4, String r5, String r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.uid = r2;
        this.amount = r3;
        this.currencyType = r4;
        this.userIp = r5;
        this.seqId = r6;
        this.expand = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ConsumeProductRequest) == true) goto L8;
        return false;
    L8:
        ConsumeProductRequest r6 = (ConsumeProductRequest) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L23;
        if (Internal.equals(this.amount, r6.amount) == false) goto L23;
        if (Internal.equals(this.currencyType, r6.currencyType) == false) goto L23;
        if (Internal.equals(this.userIp, r6.userIp) == false) goto L23;
        if (Internal.equals(this.seqId, r6.seqId) == false) goto L23;
        if (Internal.equals(this.expand, r6.expand) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.amount;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.currencyType;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.userIp;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.seqId;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.expand;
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
        r0.uid = this.uid.longValue();
        r0.amount = this.amount.longValue();
        r0.currencyType = this.currencyType.intValue();
        r0.userIp = this.userIp;
        r0.seqId = this.seqId;
        r0.expand = this.expand;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
