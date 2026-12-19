package net.ihago.money.api.metadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import commodity.CommodityType;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CommoditySpecified extends AndroidMessage<CommoditySpecified, Builder> {
    public static final ProtoAdapter<CommoditySpecified> ADAPTER = null;
    public static final Parcelable.Creator<CommoditySpecified> CREATOR = null;
    public static final Long DEFAULT_COMMODITY_ID = null;
    public static final CommodityType DEFAULT_COMMODITY_TYPE = null;
    public static final Long DEFAULT_VERSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _commodity_type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long commodity_id;

    @WireField(adapter = "commodity.CommodityType#ADAPTER", tag = 1)
    public final CommodityType commodity_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long version;

    public static final class Builder extends Message.Builder<CommoditySpecified, Builder> {
        private int _commodity_type_value;
        public long commodity_id;
        public CommodityType commodity_type;
        public long version;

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
        public CommoditySpecified build() {
            return new CommoditySpecified(this.commodity_type, this._commodity_type_value, Long.valueOf(this.commodity_id), Long.valueOf(this.version), super.buildUnknownFields());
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

        public Builder version(Long r3) {
            this.version = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CommoditySpecified> r0 = ProtoAdapter.newMessageAdapter(CommoditySpecified.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_COMMODITY_TYPE = CommodityType.CommodityTypeNone;
        DEFAULT_COMMODITY_ID = 0L;
        DEFAULT_VERSION = 0L;
    }

    public CommoditySpecified(CommodityType r7, int r8, Long r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public CommoditySpecified(CommodityType r2, int r3, Long r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        DEFAULT_COMMODITY_TYPE.getValue();
        this.commodity_type = r2;
        this._commodity_type_value = r3;
        this.commodity_id = r4;
        this.version = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CommoditySpecified) == true) goto L8;
        return false;
    L8:
        CommoditySpecified r6 = (CommoditySpecified) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.commodity_type, r6.commodity_type) == false) goto L19;
        if (Internal.equals(Integer.valueOf(this._commodity_type_value), Integer.valueOf(r6._commodity_type_value)) == false) goto L19;
        if (Internal.equals(this.commodity_id, r6.commodity_id) == false) goto L19;
        if (Internal.equals(this.version, r6.version) == false) goto L19;
        return true;
    }

    public final int getCommodity_typeValue() {
        return this._commodity_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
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
        Long r9 = this.version;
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
        r0.commodity_type = this.commodity_type;
        Builder.access$002(r0, this._commodity_type_value);
        r0.commodity_id = this.commodity_id.longValue();
        r0.version = this.version.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
