package net.ihago.money.api.dressup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class LatestRecvLog extends AndroidMessage<LatestRecvLog, Builder> {
    public static final ProtoAdapter<LatestRecvLog> ADAPTER = null;
    public static final Parcelable.Creator<LatestRecvLog> CREATOR = null;
    public static final Long DEFAULT_PRICE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.dressup.DressItem#ADAPTER", tag = 1)
    public final DressItem item;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long price;

    @WireField(adapter = "net.ihago.money.api.dressup.DressSale#ADAPTER", tag = 10)
    public final DressSale sale_info;

    public static final class Builder extends Message.Builder<LatestRecvLog, Builder> {
        public DressItem item;
        public long price;
        public DressSale sale_info;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public LatestRecvLog build() {
            return new LatestRecvLog(this.item, Long.valueOf(this.price), this.sale_info, super.buildUnknownFields());
        }

        public Builder item(DressItem r1) {
            this.item = r1;
            return this;
        }

        public Builder price(Long r3) {
            this.price = r3.longValue();
            return this;
        }

        public Builder sale_info(DressSale r1) {
            this.sale_info = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<LatestRecvLog> r0 = ProtoAdapter.newMessageAdapter(LatestRecvLog.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PRICE = 0L;
    }

    public LatestRecvLog(DressItem r2, Long r3, DressSale r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public LatestRecvLog(DressItem r2, Long r3, DressSale r4, ByteString r5) {
        super(ADAPTER, r5);
        this.item = r2;
        this.price = r3;
        this.sale_info = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof LatestRecvLog) == true) goto L8;
        return false;
    L8:
        LatestRecvLog r6 = (LatestRecvLog) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.item, r6.item) == false) goto L17;
        if (Internal.equals(this.price, r6.price) == false) goto L17;
        if (Internal.equals(this.sale_info, r6.sale_info) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        DressItem r2 = this.item;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.price;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        DressSale r9 = this.sale_info;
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
        r0.item = this.item;
        r0.price = this.price.longValue();
        r0.sale_info = this.sale_info;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
