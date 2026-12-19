package net.ihago.money.api.dressup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PriceItem extends AndroidMessage<PriceItem, Builder> {
    public static final ProtoAdapter<PriceItem> ADAPTER = null;
    public static final Parcelable.Creator<PriceItem> CREATOR = null;
    public static final Long DEFAULT_COUPON_DISCOUNT = null;
    public static final Float DEFAULT_COUPON_DISCOUNT_FLOAT = null;
    public static final Long DEFAULT_DISCOUNT = null;
    public static final Float DEFAULT_EXACT_PRICE = null;
    public static final Long DEFAULT_ID = null;
    public static final Long DEFAULT_ORIGINAL_PRICE = null;
    public static final Long DEFAULT_PRICE = null;
    public static final Long DEFAULT_VALID_SECONDS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long coupon_discount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 13)
    public final Float coupon_discount_float;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long discount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 11)
    public final Float exact_price;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 10)
    public final List<Long> flags;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long original_price;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long price;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long valid_seconds;

    public static final class Builder extends Message.Builder<PriceItem, Builder> {
        public long coupon_discount;
        public float coupon_discount_float;
        public long discount;
        public float exact_price;
        public List<Long> flags;
        public long id;
        public long original_price;
        public long price;
        public long valid_seconds;

        public Builder() {
            this.flags = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PriceItem build() {
            return new PriceItem(Long.valueOf(this.price), Long.valueOf(this.original_price), Long.valueOf(this.discount), Long.valueOf(this.valid_seconds), Long.valueOf(this.id), this.flags, Float.valueOf(this.exact_price), Long.valueOf(this.coupon_discount), Float.valueOf(this.coupon_discount_float), super.buildUnknownFields());
        }

        public Builder coupon_discount(Long r3) {
            this.coupon_discount = r3.longValue();
            return this;
        }

        public Builder coupon_discount_float(Float r1) {
            this.coupon_discount_float = r1.floatValue();
            return this;
        }

        public Builder discount(Long r3) {
            this.discount = r3.longValue();
            return this;
        }

        public Builder exact_price(Float r1) {
            this.exact_price = r1.floatValue();
            return this;
        }

        public Builder flags(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.flags = r1;
            return this;
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }

        public Builder original_price(Long r3) {
            this.original_price = r3.longValue();
            return this;
        }

        public Builder price(Long r3) {
            this.price = r3.longValue();
            return this;
        }

        public Builder valid_seconds(Long r3) {
            this.valid_seconds = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PriceItem> r0 = ProtoAdapter.newMessageAdapter(PriceItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PRICE = 0L;
        DEFAULT_ORIGINAL_PRICE = 0L;
        DEFAULT_DISCOUNT = 0L;
        DEFAULT_VALID_SECONDS = 0L;
        DEFAULT_ID = 0L;
        Float r1 = Float.valueOf(0.0f);
        DEFAULT_EXACT_PRICE = r1;
        DEFAULT_COUPON_DISCOUNT = 0L;
        DEFAULT_COUPON_DISCOUNT_FLOAT = r1;
    }

    public PriceItem(Long r12, Long r13, Long r14, Long r15, Long r16, List<Long> r17, Float r18, Long r19, Float r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public PriceItem(Long r2, Long r3, Long r4, Long r5, Long r6, List<Long> r7, Float r8, Long r9, Float r10, ByteString r11) {
        super(ADAPTER, r11);
        this.price = r2;
        this.original_price = r3;
        this.discount = r4;
        this.valid_seconds = r5;
        this.id = r6;
        this.flags = Internal.immutableCopyOf("flags", r7);
        this.exact_price = r8;
        this.coupon_discount = r9;
        this.coupon_discount_float = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PriceItem) == true) goto L8;
        return false;
    L8:
        PriceItem r6 = (PriceItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.price, r6.price) == false) goto L29;
        if (Internal.equals(this.original_price, r6.original_price) == false) goto L29;
        if (Internal.equals(this.discount, r6.discount) == false) goto L29;
        if (Internal.equals(this.valid_seconds, r6.valid_seconds) == false) goto L29;
        if (Internal.equals(this.id, r6.id) == false) goto L29;
        if (this.flags.equals(r6.flags) == false) goto L29;
        if (Internal.equals(this.exact_price, r6.exact_price) == false) goto L29;
        if (Internal.equals(this.coupon_discount, r6.coupon_discount) == false) goto L29;
        if (Internal.equals(this.coupon_discount_float, r6.coupon_discount_float) == false) goto L29;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.price;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.original_price;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.discount;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.valid_seconds;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.id;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((r14 + r16) * 37) + this.flags.hashCode()) * 37;
        Float r18 = this.exact_price;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.coupon_discount;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Float r24 = this.coupon_discount_float;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
        this.hashCode = r25;
        return r25;
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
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
    L37:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.price = this.price.longValue();
        r0.original_price = this.original_price.longValue();
        r0.discount = this.discount.longValue();
        r0.valid_seconds = this.valid_seconds.longValue();
        r0.id = this.id.longValue();
        r0.flags = Internal.copyOf(this.flags);
        r0.exact_price = this.exact_price.floatValue();
        r0.coupon_discount = this.coupon_discount.longValue();
        r0.coupon_discount_float = this.coupon_discount_float.floatValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
