package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GoldCoinExchangeWorth extends AndroidMessage<GoldCoinExchangeWorth, Builder> {
    public static final ProtoAdapter<GoldCoinExchangeWorth> ADAPTER = null;
    public static final Parcelable.Creator<GoldCoinExchangeWorth> CREATOR = null;
    public static final String DEFAULT_EXCHANGE_RATE = "";
    public static final String DEFAULT_SYMBOL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String exchange_rate;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String symbol;

    public static final class Builder extends Message.Builder<GoldCoinExchangeWorth, Builder> {
        public String exchange_rate;
        public String symbol;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GoldCoinExchangeWorth build() {
            return new GoldCoinExchangeWorth(this.symbol, this.exchange_rate, super.buildUnknownFields());
        }

        public Builder exchange_rate(String r1) {
            this.exchange_rate = r1;
            return this;
        }

        public Builder symbol(String r1) {
            this.symbol = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GoldCoinExchangeWorth> r0 = ProtoAdapter.newMessageAdapter(GoldCoinExchangeWorth.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GoldCoinExchangeWorth(String r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GoldCoinExchangeWorth(String r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.symbol = r2;
        this.exchange_rate = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GoldCoinExchangeWorth) == true) goto L8;
        return false;
    L8:
        GoldCoinExchangeWorth r6 = (GoldCoinExchangeWorth) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.symbol, r6.symbol) == false) goto L15;
        if (Internal.equals(this.exchange_rate, r6.exchange_rate) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.symbol;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.exchange_rate;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.symbol = this.symbol;
        r0.exchange_rate = this.exchange_rate;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
