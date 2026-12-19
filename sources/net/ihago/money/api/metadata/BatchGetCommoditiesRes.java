package net.ihago.money.api.metadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import net.ihago.money.api.globalmetadata.Commodity;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BatchGetCommoditiesRes extends AndroidMessage<BatchGetCommoditiesRes, Builder> {
    public static final ProtoAdapter<BatchGetCommoditiesRes> ADAPTER = null;
    public static final Parcelable.Creator<BatchGetCommoditiesRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.metadata.CommoditySpecified#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<CommoditySpecified> cached_commodities;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.Commodity#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<Commodity> commodities;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<BatchGetCommoditiesRes, Builder> {
        public List<CommoditySpecified> cached_commodities;
        public List<Commodity> commodities;
        public Result result;

        public Builder() {
            this.commodities = Internal.newMutableList();
            this.cached_commodities = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BatchGetCommoditiesRes build() {
            return new BatchGetCommoditiesRes(this.result, this.commodities, this.cached_commodities, super.buildUnknownFields());
        }

        public Builder cached_commodities(List<CommoditySpecified> r1) {
            Internal.checkElementsNotNull(r1);
            this.cached_commodities = r1;
            return this;
        }

        public Builder commodities(List<Commodity> r1) {
            Internal.checkElementsNotNull(r1);
            this.commodities = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BatchGetCommoditiesRes> r0 = ProtoAdapter.newMessageAdapter(BatchGetCommoditiesRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public BatchGetCommoditiesRes(Result r2, List<Commodity> r3, List<CommoditySpecified> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public BatchGetCommoditiesRes(Result r2, List<Commodity> r3, List<CommoditySpecified> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.commodities = Internal.immutableCopyOf("commodities", r3);
        this.cached_commodities = Internal.immutableCopyOf("cached_commodities", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BatchGetCommoditiesRes) == true) goto L8;
        return false;
    L8:
        BatchGetCommoditiesRes r6 = (BatchGetCommoditiesRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.commodities.equals(r6.commodities) == false) goto L17;
        if (this.cached_commodities.equals(r6.cached_commodities) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((((r1 + r3) * 37) + this.commodities.hashCode()) * 37) + this.cached_commodities.hashCode();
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
        r0.result = this.result;
        r0.commodities = Internal.copyOf(this.commodities);
        r0.cached_commodities = Internal.copyOf(this.cached_commodities);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
