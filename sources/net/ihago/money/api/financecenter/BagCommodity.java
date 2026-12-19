package net.ihago.money.api.financecenter;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import commodity.CommodityType;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BagCommodity extends AndroidMessage<BagCommodity, Builder> {
    public static final ProtoAdapter<BagCommodity> ADAPTER = null;
    public static final Parcelable.Creator<BagCommodity> CREATOR = null;
    public static final Long DEFAULT_COMMODITY_ID = null;
    public static final CommodityType DEFAULT_COMMODITY_TYPE = null;
    public static final Long DEFAULT_COUNT = null;
    public static final Long DEFAULT_EXPIRE_AT = null;
    public static final Long DEFAULT_FIRST_ACHIEVE_TS = null;
    public static final String DEFAULT_ID = "";
    public static final Long DEFAULT_LAST_ACHIEVE_TS = null;
    public static final Long DEFAULT_NEAREST_EXPIRE_AT = null;
    public static final Long DEFAULT_NEAREST_EXPIRE_COUNT = null;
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
    public final Long expire_at;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long first_achieve_ts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long last_achieve_ts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long nearest_expire_at;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long nearest_expire_count;

    public static final class Builder extends Message.Builder<BagCommodity, Builder> {
        private int _commodity_type_value;
        public long commodity_id;
        public CommodityType commodity_type;
        public long count;
        public long expire_at;
        public long first_achieve_ts;
        public String id;
        public long last_achieve_ts;
        public long nearest_expire_at;
        public long nearest_expire_count;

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
        public BagCommodity build() {
            return new BagCommodity(this.id, this.commodity_type, this._commodity_type_value, Long.valueOf(this.commodity_id), Long.valueOf(this.count), Long.valueOf(this.expire_at), Long.valueOf(this.first_achieve_ts), Long.valueOf(this.last_achieve_ts), Long.valueOf(this.nearest_expire_at), Long.valueOf(this.nearest_expire_count), super.buildUnknownFields());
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

        public Builder expire_at(Long r3) {
            this.expire_at = r3.longValue();
            return this;
        }

        public Builder first_achieve_ts(Long r3) {
            this.first_achieve_ts = r3.longValue();
            return this;
        }

        public Builder id(String r1) {
            this.id = r1;
            return this;
        }

        public Builder last_achieve_ts(Long r3) {
            this.last_achieve_ts = r3.longValue();
            return this;
        }

        public Builder nearest_expire_at(Long r3) {
            this.nearest_expire_at = r3.longValue();
            return this;
        }

        public Builder nearest_expire_count(Long r3) {
            this.nearest_expire_count = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<BagCommodity> r0 = ProtoAdapter.newMessageAdapter(BagCommodity.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_COMMODITY_TYPE = CommodityType.CommodityTypeNone;
        DEFAULT_COMMODITY_ID = 0L;
        DEFAULT_COUNT = 0L;
        DEFAULT_EXPIRE_AT = 0L;
        DEFAULT_FIRST_ACHIEVE_TS = 0L;
        DEFAULT_LAST_ACHIEVE_TS = 0L;
        DEFAULT_NEAREST_EXPIRE_AT = 0L;
        DEFAULT_NEAREST_EXPIRE_COUNT = 0L;
    }

    public BagCommodity(String r13, CommodityType r14, int r15, Long r16, Long r17, Long r18, Long r19, Long r20, Long r21, Long r22) {
        this(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, ByteString.EMPTY);
    }

    public BagCommodity(String r2, CommodityType r3, int r4, Long r5, Long r6, Long r7, Long r8, Long r9, Long r10, Long r11, ByteString r12) {
        super(ADAPTER, r12);
        DEFAULT_COMMODITY_TYPE.getValue();
        this.id = r2;
        this.commodity_type = r3;
        this._commodity_type_value = r4;
        this.commodity_id = r5;
        this.count = r6;
        this.expire_at = r7;
        this.first_achieve_ts = r8;
        this.last_achieve_ts = r9;
        this.nearest_expire_at = r10;
        this.nearest_expire_count = r11;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BagCommodity) == true) goto L8;
        return false;
    L8:
        BagCommodity r6 = (BagCommodity) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L31:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L31;
        if (Internal.equals(this.commodity_type, r6.commodity_type) == false) goto L31;
        if (Internal.equals(Integer.valueOf(this._commodity_type_value), Integer.valueOf(r6._commodity_type_value)) == false) goto L31;
        if (Internal.equals(this.commodity_id, r6.commodity_id) == false) goto L31;
        if (Internal.equals(this.count, r6.count) == false) goto L31;
        if (Internal.equals(this.expire_at, r6.expire_at) == false) goto L31;
        if (Internal.equals(this.first_achieve_ts, r6.first_achieve_ts) == false) goto L31;
        if (Internal.equals(this.last_achieve_ts, r6.last_achieve_ts) == false) goto L31;
        if (Internal.equals(this.nearest_expire_at, r6.nearest_expire_at) == false) goto L31;
        if (Internal.equals(this.nearest_expire_count, r6.nearest_expire_count) == false) goto L31;
        return true;
    }

    public final int getCommodity_typeValue() {
        return this._commodity_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L41;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        CommodityType r6 = this.commodity_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._commodity_type_value) * 37;
        Long r9 = this.commodity_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.count;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.expire_at;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.first_achieve_ts;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.last_achieve_ts;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.nearest_expire_at;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.nearest_expire_count;
        if (r27 == null) goto L39;
        r3 = r27.hashCode();
    L39:
        int r28 = r26 + r3;
        this.hashCode = r28;
        return r28;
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
    L41:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.id = this.id;
        r0.commodity_type = this.commodity_type;
        Builder.access$002(r0, this._commodity_type_value);
        r0.commodity_id = this.commodity_id.longValue();
        r0.count = this.count.longValue();
        r0.expire_at = this.expire_at.longValue();
        r0.first_achieve_ts = this.first_achieve_ts.longValue();
        r0.last_achieve_ts = this.last_achieve_ts.longValue();
        r0.nearest_expire_at = this.nearest_expire_at.longValue();
        r0.nearest_expire_count = this.nearest_expire_count.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
