package net.ihago.money.api.privilegemall;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Price extends AndroidMessage<Price, Builder> {
    public static final ProtoAdapter<Price> ADAPTER = null;
    public static final Parcelable.Creator<Price> CREATOR = null;
    public static final Integer DEFAULT_DISCOUNT = null;
    public static final Integer DEFAULT_EXTRA_ORIGIN_PRIZE = null;
    public static final Integer DEFAULT_EXTRA_PRICE = null;
    public static final Integer DEFAULT_PRICE = null;
    public static final Integer DEFAULT_REAL_PRICE = null;
    public static final Integer DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer discount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer extra_origin_prize;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer extra_price;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer price;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer real_price;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer type;

    public static final class Builder extends Message.Builder<Price, Builder> {
        public int discount;
        public int extra_origin_prize;
        public int extra_price;
        public int price;
        public int real_price;
        public int type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Price build() {
            return new Price(Integer.valueOf(this.type), Integer.valueOf(this.real_price), Integer.valueOf(this.price), Integer.valueOf(this.discount), Integer.valueOf(this.extra_price), Integer.valueOf(this.extra_origin_prize), super.buildUnknownFields());
        }

        public Builder discount(Integer r1) {
            this.discount = r1.intValue();
            return this;
        }

        public Builder extra_origin_prize(Integer r1) {
            this.extra_origin_prize = r1.intValue();
            return this;
        }

        public Builder extra_price(Integer r1) {
            this.extra_price = r1.intValue();
            return this;
        }

        public Builder price(Integer r1) {
            this.price = r1.intValue();
            return this;
        }

        public Builder real_price(Integer r1) {
            this.real_price = r1.intValue();
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<Price> r0 = ProtoAdapter.newMessageAdapter(Price.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = 0;
        DEFAULT_REAL_PRICE = 0;
        DEFAULT_PRICE = 0;
        DEFAULT_DISCOUNT = 0;
        DEFAULT_EXTRA_PRICE = 0;
        DEFAULT_EXTRA_ORIGIN_PRIZE = 0;
    }

    public Price(Integer r9, Integer r10, Integer r11, Integer r12, Integer r13, Integer r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public Price(Integer r2, Integer r3, Integer r4, Integer r5, Integer r6, Integer r7, ByteString r8) {
        super(ADAPTER, r8);
        this.type = r2;
        this.real_price = r3;
        this.price = r4;
        this.discount = r5;
        this.extra_price = r6;
        this.extra_origin_prize = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Price) == true) goto L8;
        return false;
    L8:
        Price r6 = (Price) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.type, r6.type) == false) goto L23;
        if (Internal.equals(this.real_price, r6.real_price) == false) goto L23;
        if (Internal.equals(this.price, r6.price) == false) goto L23;
        if (Internal.equals(this.discount, r6.discount) == false) goto L23;
        if (Internal.equals(this.extra_price, r6.extra_price) == false) goto L23;
        if (Internal.equals(this.extra_origin_prize, r6.extra_origin_prize) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.real_price;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.price;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.discount;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.extra_price;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.extra_origin_prize;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
    L23:
        r16 = 0;
        goto L24
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L29:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.type = this.type.intValue();
        r0.real_price = this.real_price.intValue();
        r0.price = this.price.intValue();
        r0.discount = this.discount.intValue();
        r0.extra_price = this.extra_price.intValue();
        r0.extra_origin_prize = this.extra_origin_prize.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
