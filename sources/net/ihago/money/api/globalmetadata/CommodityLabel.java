package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CommodityLabel extends AndroidMessage<CommodityLabel, Builder> {
    public static final ProtoAdapter<CommodityLabel> ADAPTER = null;
    public static final Parcelable.Creator<CommodityLabel> CREATOR = null;
    public static final Long DEFAULT_LABEL_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long label_id;

    public static final class Builder extends Message.Builder<CommodityLabel, Builder> {
        public long label_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CommodityLabel build() {
            return new CommodityLabel(Long.valueOf(this.label_id), super.buildUnknownFields());
        }

        public Builder label_id(Long r3) {
            this.label_id = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CommodityLabel> r0 = ProtoAdapter.newMessageAdapter(CommodityLabel.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LABEL_ID = 0L;
    }

    public CommodityLabel(Long r2) {
        this(r2, ByteString.EMPTY);
    }

    public CommodityLabel(Long r2, ByteString r3) {
        super(ADAPTER, r3);
        this.label_id = r2;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CommodityLabel) == true) goto L8;
        return false;
    L8:
        CommodityLabel r6 = (CommodityLabel) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (Internal.equals(this.label_id, r6.label_id) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.label_id;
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
        r0.label_id = this.label_id.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
