package net.ihago.money.api.dressup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class DressSale extends AndroidMessage<DressSale, Builder> {
    public static final ProtoAdapter<DressSale> ADAPTER = null;
    public static final Parcelable.Creator<DressSale> CREATOR = null;
    public static final Long DEFAULT_DOWN_TS = null;
    public static final Long DEFAULT_STOCK = null;
    public static final Long DEFAULT_UP_TS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long down_ts;

    @WireField(adapter = "net.ihago.money.api.dressup.DressItem#ADAPTER", tag = 1)
    public final DressItem item;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long stock;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long up_ts;

    public static final class Builder extends Message.Builder<DressSale, Builder> {
        public long down_ts;
        public DressItem item;
        public long stock;
        public long up_ts;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public DressSale build() {
            return new DressSale(this.item, Long.valueOf(this.stock), Long.valueOf(this.up_ts), Long.valueOf(this.down_ts), super.buildUnknownFields());
        }

        public Builder down_ts(Long r3) {
            this.down_ts = r3.longValue();
            return this;
        }

        public Builder item(DressItem r1) {
            this.item = r1;
            return this;
        }

        public Builder stock(Long r3) {
            this.stock = r3.longValue();
            return this;
        }

        public Builder up_ts(Long r3) {
            this.up_ts = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<DressSale> r0 = ProtoAdapter.newMessageAdapter(DressSale.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_STOCK = 0L;
        DEFAULT_UP_TS = 0L;
        DEFAULT_DOWN_TS = 0L;
    }

    public DressSale(DressItem r7, Long r8, Long r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public DressSale(DressItem r2, Long r3, Long r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.item = r2;
        this.stock = r3;
        this.up_ts = r4;
        this.down_ts = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof DressSale) == true) goto L8;
        return false;
    L8:
        DressSale r6 = (DressSale) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.item, r6.item) == false) goto L19;
        if (Internal.equals(this.stock, r6.stock) == false) goto L19;
        if (Internal.equals(this.up_ts, r6.up_ts) == false) goto L19;
        if (Internal.equals(this.down_ts, r6.down_ts) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        DressItem r2 = this.item;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.stock;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.up_ts;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.down_ts;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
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
        r0.stock = this.stock.longValue();
        r0.up_ts = this.up_ts.longValue();
        r0.down_ts = this.down_ts.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
