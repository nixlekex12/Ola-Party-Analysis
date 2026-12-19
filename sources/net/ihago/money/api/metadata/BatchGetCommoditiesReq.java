package net.ihago.money.api.metadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BatchGetCommoditiesReq extends AndroidMessage<BatchGetCommoditiesReq, Builder> {
    public static final ProtoAdapter<BatchGetCommoditiesReq> ADAPTER = null;
    public static final Parcelable.Creator<BatchGetCommoditiesReq> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.metadata.CommoditySpecified#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<CommoditySpecified> commodities;

    @WireField(adapter = "net.ihago.money.api.metadata.CommodityFilter#ADAPTER", tag = 2)
    public final CommodityFilter filter;

    public static final class Builder extends Message.Builder<BatchGetCommoditiesReq, Builder> {
        public List<CommoditySpecified> commodities;
        public CommodityFilter filter;

        public Builder() {
            this.commodities = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BatchGetCommoditiesReq build() {
            return new BatchGetCommoditiesReq(this.commodities, this.filter, super.buildUnknownFields());
        }

        public Builder commodities(List<CommoditySpecified> r1) {
            Internal.checkElementsNotNull(r1);
            this.commodities = r1;
            return this;
        }

        public Builder filter(CommodityFilter r1) {
            this.filter = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BatchGetCommoditiesReq> r0 = ProtoAdapter.newMessageAdapter(BatchGetCommoditiesReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public BatchGetCommoditiesReq(List<CommoditySpecified> r2, CommodityFilter r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public BatchGetCommoditiesReq(List<CommoditySpecified> r2, CommodityFilter r3, ByteString r4) {
        super(ADAPTER, r4);
        this.commodities = Internal.immutableCopyOf("commodities", r2);
        this.filter = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BatchGetCommoditiesReq) == true) goto L8;
        return false;
    L8:
        BatchGetCommoditiesReq r6 = (BatchGetCommoditiesReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.commodities.equals(r6.commodities) == false) goto L15;
        if (Internal.equals(this.filter, r6.filter) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((unknownFields().hashCode() * 37) + this.commodities.hashCode()) * 37;
        CommodityFilter r2 = this.filter;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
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
        r0.commodities = Internal.copyOf(this.commodities);
        r0.filter = this.filter;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
