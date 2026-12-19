package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import commodity.CommodityType;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CreateUGCCommodityReq extends AndroidMessage<CreateUGCCommodityReq, Builder> {
    public static final ProtoAdapter<CreateUGCCommodityReq> ADAPTER = null;
    public static final Parcelable.Creator<CreateUGCCommodityReq> CREATOR = null;
    public static final Long DEFAULT_BASE_COMMODITY_ID = null;
    public static final CommodityType DEFAULT_COMMODITY_TYPE = null;
    public static final Long DEFAULT_UNIT_VALUE = null;
    public static final Long DEFAULT_VALUE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _commodity_type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long base_commodity_id;

    @WireField(adapter = "commodity.CommodityType#ADAPTER", tag = 1)
    public final CommodityType commodity_type;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.Resource#ADAPTER", tag = 5)
    public final Resource icon;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.UGCInfo#ADAPTER", tag = 10)
    public final UGCInfo ugc_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long unit_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long value;

    public static final class Builder extends Message.Builder<CreateUGCCommodityReq, Builder> {
        private int _commodity_type_value;
        public long base_commodity_id;
        public CommodityType commodity_type;
        public Resource icon;
        public UGCInfo ugc_info;
        public long unit_value;
        public long value;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._commodity_type_value = r1;
            return r1;
        }

        public Builder base_commodity_id(Long r3) {
            this.base_commodity_id = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CreateUGCCommodityReq build() {
            return new CreateUGCCommodityReq(this.commodity_type, this._commodity_type_value, Long.valueOf(this.base_commodity_id), Long.valueOf(this.value), Long.valueOf(this.unit_value), this.icon, this.ugc_info, super.buildUnknownFields());
        }

        public Builder commodity_type(CommodityType r2) {
            this.commodity_type = r2;
            if (r2 == CommodityType.UNRECOGNIZED) goto L5;
            this._commodity_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder icon(Resource r1) {
            this.icon = r1;
            return this;
        }

        public Builder ugc_info(UGCInfo r1) {
            this.ugc_info = r1;
            return this;
        }

        public Builder unit_value(Long r3) {
            this.unit_value = r3.longValue();
            return this;
        }

        public Builder value(Long r3) {
            this.value = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CreateUGCCommodityReq> r0 = ProtoAdapter.newMessageAdapter(CreateUGCCommodityReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_COMMODITY_TYPE = CommodityType.CommodityTypeNone;
        DEFAULT_BASE_COMMODITY_ID = 0L;
        DEFAULT_VALUE = 0L;
        DEFAULT_UNIT_VALUE = 0L;
    }

    public CreateUGCCommodityReq(CommodityType r10, int r11, Long r12, Long r13, Long r14, Resource r15, UGCInfo r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public CreateUGCCommodityReq(CommodityType r2, int r3, Long r4, Long r5, Long r6, Resource r7, UGCInfo r8, ByteString r9) {
        super(ADAPTER, r9);
        DEFAULT_COMMODITY_TYPE.getValue();
        this.commodity_type = r2;
        this._commodity_type_value = r3;
        this.base_commodity_id = r4;
        this.value = r5;
        this.unit_value = r6;
        this.icon = r7;
        this.ugc_info = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CreateUGCCommodityReq) == true) goto L8;
        return false;
    L8:
        CreateUGCCommodityReq r6 = (CreateUGCCommodityReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.commodity_type, r6.commodity_type) == false) goto L25;
        if (Internal.equals(Integer.valueOf(this._commodity_type_value), Integer.valueOf(r6._commodity_type_value)) == false) goto L25;
        if (Internal.equals(this.base_commodity_id, r6.base_commodity_id) == false) goto L25;
        if (Internal.equals(this.value, r6.value) == false) goto L25;
        if (Internal.equals(this.unit_value, r6.unit_value) == false) goto L25;
        if (Internal.equals(this.icon, r6.icon) == false) goto L25;
        if (Internal.equals(this.ugc_info, r6.ugc_info) == false) goto L25;
        return true;
    }

    public final int getCommodity_typeValue() {
        return this._commodity_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        CommodityType r2 = this.commodity_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._commodity_type_value) * 37;
        Long r6 = this.base_commodity_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.value;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.unit_value;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Resource r15 = this.icon;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        UGCInfo r18 = this.ugc_info;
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
        r0.commodity_type = this.commodity_type;
        Builder.access$002(r0, this._commodity_type_value);
        r0.base_commodity_id = this.base_commodity_id.longValue();
        r0.value = this.value.longValue();
        r0.unit_value = this.unit_value.longValue();
        r0.icon = this.icon;
        r0.ugc_info = this.ugc_info;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
