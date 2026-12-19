package net.ihago.money.api.couples;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetPriceInfoRes extends AndroidMessage<GetPriceInfoRes, Builder> {
    public static final ProtoAdapter<GetPriceInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetPriceInfoRes> CREATOR = null;
    public static final Long DEFAULT_DECLARATION_LEN = null;
    public static final Long DEFAULT_GIFT_AMOUNT = null;
    public static final Long DEFAULT_GIFT_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long declaration_len;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long gift_amount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long gift_id;

    @WireField(adapter = "net.ihago.money.api.couples.PriceInfo#ADAPTER", tag = 10)
    public final PriceInfo info;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetPriceInfoRes, Builder> {
        public long declaration_len;
        public long gift_amount;
        public long gift_id;
        public PriceInfo info;
        public Result result;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetPriceInfoRes build() {
            return new GetPriceInfoRes(this.result, this.info, Long.valueOf(this.gift_id), Long.valueOf(this.gift_amount), Long.valueOf(this.declaration_len), super.buildUnknownFields());
        }

        public Builder declaration_len(Long r3) {
            this.declaration_len = r3.longValue();
            return this;
        }

        public Builder gift_amount(Long r3) {
            this.gift_amount = r3.longValue();
            return this;
        }

        public Builder gift_id(Long r3) {
            this.gift_id = r3.longValue();
            return this;
        }

        public Builder info(PriceInfo r1) {
            this.info = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetPriceInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetPriceInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GIFT_ID = 0L;
        DEFAULT_GIFT_AMOUNT = 0L;
        DEFAULT_DECLARATION_LEN = 0L;
    }

    public GetPriceInfoRes(Result r8, PriceInfo r9, Long r10, Long r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetPriceInfoRes(Result r2, PriceInfo r3, Long r4, Long r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.info = r3;
        this.gift_id = r4;
        this.gift_amount = r5;
        this.declaration_len = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPriceInfoRes) == true) goto L8;
        return false;
    L8:
        GetPriceInfoRes r6 = (GetPriceInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.info, r6.info) == false) goto L21;
        if (Internal.equals(this.gift_id, r6.gift_id) == false) goto L21;
        if (Internal.equals(this.gift_amount, r6.gift_amount) == false) goto L21;
        if (Internal.equals(this.declaration_len, r6.declaration_len) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        PriceInfo r6 = this.info;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.gift_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.gift_amount;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.declaration_len;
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
        r0.result = this.result;
        r0.info = this.info;
        r0.gift_id = this.gift_id.longValue();
        r0.gift_amount = this.gift_amount.longValue();
        r0.declaration_len = this.declaration_len.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
