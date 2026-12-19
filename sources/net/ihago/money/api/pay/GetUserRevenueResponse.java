package net.ihago.money.api.pay;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetUserRevenueResponse extends AndroidMessage<GetUserRevenueResponse, Builder> {
    public static final ProtoAdapter<GetUserRevenueResponse> ADAPTER = null;
    public static final Parcelable.Creator<GetUserRevenueResponse> CREATOR = null;
    public static final Long DEFAULT_AMOUNT = null;
    public static final Integer DEFAULT_CODE = null;
    public static final Long DEFAULT_SEQUENCE = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long amount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long sequence;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<GetUserRevenueResponse, Builder> {
        public long amount;
        public int code;
        public long sequence;
        public long uid;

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
        public GetUserRevenueResponse build() {
            return new GetUserRevenueResponse(Long.valueOf(this.uid), Long.valueOf(this.sequence), Long.valueOf(this.amount), Integer.valueOf(this.code), super.buildUnknownFields());
        }

        public Builder code(Integer r1) {
            this.code = r1.intValue();
            return this;
        }

        public Builder sequence(Long r3) {
            this.sequence = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserRevenueResponse> r0 = ProtoAdapter.newMessageAdapter(GetUserRevenueResponse.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_SEQUENCE = 0L;
        DEFAULT_AMOUNT = 0L;
        DEFAULT_CODE = 0;
    }

    public GetUserRevenueResponse(Long r7, Long r8, Long r9, Integer r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetUserRevenueResponse(Long r2, Long r3, Long r4, Integer r5, ByteString r6) {
        super(ADAPTER, r6);
        this.uid = r2;
        this.sequence = r3;
        this.amount = r4;
        this.code = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserRevenueResponse) == true) goto L8;
        return false;
    L8:
        GetUserRevenueResponse r6 = (GetUserRevenueResponse) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L19;
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L19;
        if (Internal.equals(this.amount, r6.amount) == false) goto L19;
        if (Internal.equals(this.code, r6.code) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.sequence;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.amount;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.code;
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
        r0.uid = this.uid.longValue();
        r0.sequence = this.sequence.longValue();
        r0.amount = this.amount.longValue();
        r0.code = this.code.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
