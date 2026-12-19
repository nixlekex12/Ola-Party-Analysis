package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import commodity.CommodityType;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BatchSyncCommodityTabReq extends AndroidMessage<BatchSyncCommodityTabReq, Builder> {
    public static final ProtoAdapter<BatchSyncCommodityTabReq> ADAPTER = null;
    public static final Parcelable.Creator<BatchSyncCommodityTabReq> CREATOR = null;
    public static final CommodityType DEFAULT_COMMODITY_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _commodity_type_value;

    @WireField(adapter = "commodity.CommodityType#ADAPTER", tag = 2)
    public final CommodityType commodity_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> tab_ids;

    public static final class Builder extends Message.Builder<BatchSyncCommodityTabReq, Builder> {
        private int _commodity_type_value;
        public CommodityType commodity_type;
        public List<Long> tab_ids;

        public Builder() {
            this.tab_ids = Internal.newMutableList();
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
        public BatchSyncCommodityTabReq build() {
            return new BatchSyncCommodityTabReq(this.tab_ids, this.commodity_type, this._commodity_type_value, super.buildUnknownFields());
        }

        public Builder commodity_type(CommodityType r2) {
            this.commodity_type = r2;
            if (r2 == CommodityType.UNRECOGNIZED) goto L5;
            this._commodity_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder tab_ids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.tab_ids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BatchSyncCommodityTabReq> r0 = ProtoAdapter.newMessageAdapter(BatchSyncCommodityTabReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_COMMODITY_TYPE = CommodityType.CommodityTypeNone;
    }

    public BatchSyncCommodityTabReq(List<Long> r2, CommodityType r3, int r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public BatchSyncCommodityTabReq(List<Long> r2, CommodityType r3, int r4, ByteString r5) {
        super(ADAPTER, r5);
        this._commodity_type_value = DEFAULT_COMMODITY_TYPE.getValue();
        this.tab_ids = Internal.immutableCopyOf("tab_ids", r2);
        this.commodity_type = r3;
        this._commodity_type_value = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BatchSyncCommodityTabReq) == true) goto L8;
        return false;
    L8:
        BatchSyncCommodityTabReq r6 = (BatchSyncCommodityTabReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (this.tab_ids.equals(r6.tab_ids) == false) goto L17;
        if (Internal.equals(this.commodity_type, r6.commodity_type) == false) goto L17;
        if (Internal.equals(Integer.valueOf(this._commodity_type_value), Integer.valueOf(r6._commodity_type_value)) == false) goto L17;
        return true;
    }

    public final int getCommodity_typeValue() {
        return this._commodity_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((unknownFields().hashCode() * 37) + this.tab_ids.hashCode()) * 37;
        CommodityType r2 = this.commodity_type;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this._commodity_type_value;
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.tab_ids = Internal.copyOf(this.tab_ids);
        r0.commodity_type = this.commodity_type;
        Builder.access$002(r0, this._commodity_type_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
