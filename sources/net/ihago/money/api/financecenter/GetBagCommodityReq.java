package net.ihago.money.api.financecenter;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import commodity.CommodityType;
import commodity.EntityType;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetBagCommodityReq extends AndroidMessage<GetBagCommodityReq, Builder> {
    public static final ProtoAdapter<GetBagCommodityReq> ADAPTER = null;
    public static final Parcelable.Creator<GetBagCommodityReq> CREATOR = null;
    public static final String DEFAULT_APP_NAME = "";
    public static final Long DEFAULT_COMMODITY_ID = null;
    public static final CommodityType DEFAULT_COMMODITY_TYPE = null;
    public static final String DEFAULT_ENTITY_ID = "";
    public static final EntityType DEFAULT_ENTITY_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _commodity_type_value;
    private int _entity_type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String app_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long commodity_id;

    @WireField(adapter = "commodity.CommodityType#ADAPTER", tag = 4)
    public final CommodityType commodity_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String entity_id;

    @WireField(adapter = "commodity.EntityType#ADAPTER", tag = 2)
    public final EntityType entity_type;

    public static final class Builder extends Message.Builder<GetBagCommodityReq, Builder> {
        private int _commodity_type_value;
        private int _entity_type_value;
        public String app_name;
        public long commodity_id;
        public CommodityType commodity_type;
        public String entity_id;
        public EntityType entity_type;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._entity_type_value = r1;
            return r1;
        }

        static /* synthetic */ int access$102(Builder r0, int r1) {
            r0._commodity_type_value = r1;
            return r1;
        }

        public Builder app_name(String r1) {
            this.app_name = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetBagCommodityReq build() {
            return new GetBagCommodityReq(this.app_name, this.entity_type, this._entity_type_value, this.entity_id, this.commodity_type, this._commodity_type_value, Long.valueOf(this.commodity_id), super.buildUnknownFields());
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

        public Builder entity_id(String r1) {
            this.entity_id = r1;
            return this;
        }

        public Builder entity_type(EntityType r2) {
            this.entity_type = r2;
            if (r2 == EntityType.UNRECOGNIZED) goto L5;
            this._entity_type_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<GetBagCommodityReq> r0 = ProtoAdapter.newMessageAdapter(GetBagCommodityReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ENTITY_TYPE = EntityType.EntityTypeNone;
        DEFAULT_COMMODITY_TYPE = CommodityType.CommodityTypeNone;
        DEFAULT_COMMODITY_ID = 0L;
    }

    public GetBagCommodityReq(String r10, EntityType r11, int r12, String r13, CommodityType r14, int r15, Long r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GetBagCommodityReq(String r2, EntityType r3, int r4, String r5, CommodityType r6, int r7, Long r8, ByteString r9) {
        super(ADAPTER, r9);
        this._entity_type_value = DEFAULT_ENTITY_TYPE.getValue();
        DEFAULT_COMMODITY_TYPE.getValue();
        this.app_name = r2;
        this.entity_type = r3;
        this._entity_type_value = r4;
        this.entity_id = r5;
        this.commodity_type = r6;
        this._commodity_type_value = r7;
        this.commodity_id = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetBagCommodityReq) == true) goto L8;
        return false;
    L8:
        GetBagCommodityReq r6 = (GetBagCommodityReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.app_name, r6.app_name) == false) goto L25;
        if (Internal.equals(this.entity_type, r6.entity_type) == false) goto L25;
        if (Internal.equals(Integer.valueOf(this._entity_type_value), Integer.valueOf(r6._entity_type_value)) == false) goto L25;
        if (Internal.equals(this.entity_id, r6.entity_id) == false) goto L25;
        if (Internal.equals(this.commodity_type, r6.commodity_type) == false) goto L25;
        if (Internal.equals(Integer.valueOf(this._commodity_type_value), Integer.valueOf(r6._commodity_type_value)) == false) goto L25;
        if (Internal.equals(this.commodity_id, r6.commodity_id) == false) goto L25;
        return true;
    }

    public final int getCommodity_typeValue() {
        return this._commodity_type_value;
    }

    public final int getEntity_typeValue() {
        return this._entity_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.app_name;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        EntityType r6 = this.entity_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._entity_type_value) * 37;
        String r9 = this.entity_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        CommodityType r12 = this.commodity_type;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this._commodity_type_value) * 37;
        Long r15 = this.commodity_id;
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
        r0.app_name = this.app_name;
        r0.entity_type = this.entity_type;
        Builder.access$002(r0, this._entity_type_value);
        r0.entity_id = this.entity_id;
        r0.commodity_type = this.commodity_type;
        Builder.access$102(r0, this._commodity_type_value);
        r0.commodity_id = this.commodity_id.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
