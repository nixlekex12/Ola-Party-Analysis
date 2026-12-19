package net.ihago.money.api.aipack;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PriceInfo extends AndroidMessage<PriceInfo, Builder> {
    public static final ProtoAdapter<PriceInfo> ADAPTER = null;
    public static final Parcelable.Creator<PriceInfo> CREATOR = null;
    public static final String DEFAULT_CURRENCY_SYMBOL = "";
    public static final Float DEFAULT_ORIGIN_PRICE = null;
    public static final Float DEFAULT_PRICE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String currency_symbol;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 3)
    public final Float origin_price;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 2)
    public final Float price;

    public static final class Builder extends Message.Builder<PriceInfo, Builder> {
        public String currency_symbol;
        public float origin_price;
        public float price;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PriceInfo build() {
            return new PriceInfo(this.currency_symbol, Float.valueOf(this.price), Float.valueOf(this.origin_price), super.buildUnknownFields());
        }

        public Builder currency_symbol(String r1) {
            this.currency_symbol = r1;
            return this;
        }

        public Builder origin_price(Float r1) {
            this.origin_price = r1.floatValue();
            return this;
        }

        public Builder price(Float r1) {
            this.price = r1.floatValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PriceInfo> r0 = ProtoAdapter.newMessageAdapter(PriceInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Float r1 = Float.valueOf(0.0f);
        DEFAULT_PRICE = r1;
        DEFAULT_ORIGIN_PRICE = r1;
    }

    public PriceInfo(String r2, Float r3, Float r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public PriceInfo(String r2, Float r3, Float r4, ByteString r5) {
        super(ADAPTER, r5);
        this.currency_symbol = r2;
        this.price = r3;
        this.origin_price = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PriceInfo) == true) goto L8;
        return false;
    L8:
        PriceInfo r6 = (PriceInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.currency_symbol, r6.currency_symbol) == false) goto L17;
        if (Internal.equals(this.price, r6.price) == false) goto L17;
        if (Internal.equals(this.origin_price, r6.origin_price) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.currency_symbol;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Float r6 = this.price;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Float r9 = this.origin_price;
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
        r0.currency_symbol = this.currency_symbol;
        r0.price = this.price.floatValue();
        r0.origin_price = this.origin_price.floatValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
