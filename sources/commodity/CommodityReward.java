package commodity;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class CommodityReward extends AndroidMessage<CommodityReward, Builder> {
    public static final ProtoAdapter<CommodityReward> ADAPTER = null;
    public static final Parcelable.Creator<CommodityReward> CREATOR = null;
    public static final Long DEFAULT_COMMODITY_ID = null;
    public static final CommodityType DEFAULT_COMMODITY_TYPE = null;
    public static final Long DEFAULT_COUNT = null;
    public static final Long DEFAULT_EXPIRE_SECOND = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _commodity_type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long commodity_id;

    @WireField(adapter = "commodity.CommodityType#ADAPTER", tag = 2)
    public final CommodityType commodity_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long expire_second;

    public static final class Builder extends Message.Builder<CommodityReward, Builder> {
        private int _commodity_type_value;
        public long commodity_id;
        public CommodityType commodity_type;
        public long count;
        public long expire_second;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._commodity_type_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CommodityReward build() {
            return new CommodityReward(this.commodity_type, this._commodity_type_value, Long.valueOf(this.commodity_id), Long.valueOf(this.count), Long.valueOf(this.expire_second), super.buildUnknownFields());
        }

        public Builder commodity_id(Long r3) {
            this.commodity_id = r3.longValue();
            return this;
        }

        public Builder commodity_type(CommodityType r2) {
            this.commodity_type = r2;
            if (r2 == CommodityType.UNRECOGNIZED) goto L5;
            this._commodity_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder count(Long r3) {
            this.count = r3.longValue();
            return this;
        }

        public Builder expire_second(Long r3) {
            this.expire_second = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CommodityReward> r0 = ProtoAdapter.newMessageAdapter(CommodityReward.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_COMMODITY_TYPE = CommodityType.CommodityTypeNone;
        DEFAULT_COMMODITY_ID = 0L;
        DEFAULT_COUNT = 0L;
        DEFAULT_EXPIRE_SECOND = 0L;
    }

    public CommodityReward(CommodityType r8, int r9, Long r10, Long r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public CommodityReward(CommodityType r2, int r3, Long r4, Long r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        DEFAULT_COMMODITY_TYPE.getValue();
        this.commodity_type = r2;
        this._commodity_type_value = r3;
        this.commodity_id = r4;
        this.count = r5;
        this.expire_second = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CommodityReward) == true) goto L8;
        return false;
    L8:
        CommodityReward r6 = (CommodityReward) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.commodity_type, r6.commodity_type) == false) goto L21;
        if (Internal.equals(Integer.valueOf(this._commodity_type_value), Integer.valueOf(r6._commodity_type_value)) == false) goto L21;
        if (Internal.equals(this.commodity_id, r6.commodity_id) == false) goto L21;
        if (Internal.equals(this.count, r6.count) == false) goto L21;
        if (Internal.equals(this.expire_second, r6.expire_second) == false) goto L21;
        return true;
    }

    public final int getCommodity_typeValue() {
        return this._commodity_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        CommodityType r2 = this.commodity_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._commodity_type_value) * 37;
        Long r6 = this.commodity_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.count;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.expire_second;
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
        r0.commodity_type = this.commodity_type;
        Builder.access$002(r0, this._commodity_type_value);
        r0.commodity_id = this.commodity_id.longValue();
        r0.count = this.count.longValue();
        r0.expire_second = this.expire_second.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
