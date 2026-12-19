package net.ihago.ymicro.api.hmmatch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BuyMatchCountReq extends AndroidMessage<BuyMatchCountReq, Builder> {
    public static final ProtoAdapter<BuyMatchCountReq> ADAPTER = null;
    public static final Parcelable.Creator<BuyMatchCountReq> CREATOR = null;
    public static final Integer DEFAULT_BUY_TYPE = null;
    public static final Long DEFAULT_LEVEL_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer buy_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long level_id;

    public static final class Builder extends Message.Builder<BuyMatchCountReq, Builder> {
        public int buy_type;
        public long level_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BuyMatchCountReq build() {
            return new BuyMatchCountReq(Long.valueOf(this.level_id), Integer.valueOf(this.buy_type), super.buildUnknownFields());
        }

        public Builder buy_type(Integer r1) {
            this.buy_type = r1.intValue();
            return this;
        }

        public Builder level_id(Long r3) {
            this.level_id = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<BuyMatchCountReq> r0 = ProtoAdapter.newMessageAdapter(BuyMatchCountReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LEVEL_ID = 0L;
        DEFAULT_BUY_TYPE = 0;
    }

    public BuyMatchCountReq(Long r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public BuyMatchCountReq(Long r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.level_id = r2;
        this.buy_type = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BuyMatchCountReq) == true) goto L8;
        return false;
    L8:
        BuyMatchCountReq r6 = (BuyMatchCountReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.level_id, r6.level_id) == false) goto L15;
        if (Internal.equals(this.buy_type, r6.buy_type) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.level_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.buy_type;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.level_id = this.level_id.longValue();
        r0.buy_type = this.buy_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
