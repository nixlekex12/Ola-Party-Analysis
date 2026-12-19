package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import commodity.CommodityType;
import common.Page;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ListCommodityTabReq extends AndroidMessage<ListCommodityTabReq, Builder> {
    public static final ProtoAdapter<ListCommodityTabReq> ADAPTER = null;
    public static final Parcelable.Creator<ListCommodityTabReq> CREATOR = null;
    public static final CommodityType DEFAULT_COMMODITY_TYPE = null;
    public static final Long DEFAULT_UPDATE_TIME_ORDER = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _commodity_type_value;

    @WireField(adapter = "commodity.CommodityType#ADAPTER", tag = 2)
    public final CommodityType commodity_type;

    @WireField(adapter = "common.Page#ADAPTER", tag = 1)
    public final Page page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long update_time_order;

    public static final class Builder extends Message.Builder<ListCommodityTabReq, Builder> {
        private int _commodity_type_value;
        public CommodityType commodity_type;
        public Page page;
        public long update_time_order;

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
        public ListCommodityTabReq build() {
            return new ListCommodityTabReq(this.page, this.commodity_type, this._commodity_type_value, Long.valueOf(this.update_time_order), super.buildUnknownFields());
        }

        public Builder commodity_type(CommodityType r2) {
            this.commodity_type = r2;
            if (r2 == CommodityType.UNRECOGNIZED) goto L5;
            this._commodity_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder update_time_order(Long r3) {
            this.update_time_order = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ListCommodityTabReq> r0 = ProtoAdapter.newMessageAdapter(ListCommodityTabReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_COMMODITY_TYPE = CommodityType.CommodityTypeNone;
        DEFAULT_UPDATE_TIME_ORDER = 0L;
    }

    public ListCommodityTabReq(Page r7, CommodityType r8, int r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public ListCommodityTabReq(Page r2, CommodityType r3, int r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        DEFAULT_COMMODITY_TYPE.getValue();
        this.page = r2;
        this.commodity_type = r3;
        this._commodity_type_value = r4;
        this.update_time_order = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ListCommodityTabReq) == true) goto L8;
        return false;
    L8:
        ListCommodityTabReq r6 = (ListCommodityTabReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.page, r6.page) == false) goto L19;
        if (Internal.equals(this.commodity_type, r6.commodity_type) == false) goto L19;
        if (Internal.equals(Integer.valueOf(this._commodity_type_value), Integer.valueOf(r6._commodity_type_value)) == false) goto L19;
        if (Internal.equals(this.update_time_order, r6.update_time_order) == false) goto L19;
        return true;
    }

    public final int getCommodity_typeValue() {
        return this._commodity_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Page r2 = this.page;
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
        Long r9 = this.update_time_order;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.page = this.page;
        r0.commodity_type = this.commodity_type;
        Builder.access$002(r0, this._commodity_type_value);
        r0.update_time_order = this.update_time_order.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
