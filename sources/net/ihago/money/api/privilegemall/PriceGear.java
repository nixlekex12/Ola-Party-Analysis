package net.ihago.money.api.privilegemall;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PriceGear extends AndroidMessage<PriceGear, Builder> {
    public static final ProtoAdapter<PriceGear> ADAPTER = null;
    public static final Parcelable.Creator<PriceGear> CREATOR = null;
    public static final Long DEFAULT_AMOUNT = null;
    public static final Integer DEFAULT_ID = null;
    public static final Integer DEFAULT_PRICE = null;
    public static final Integer DEFAULT_REAL_PRICE = null;
    public static final Integer DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long amount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer price;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer real_price;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer type;

    public static final class Builder extends Message.Builder<PriceGear, Builder> {
        public long amount;
        public int id;
        public int price;
        public int real_price;
        public int type;

        public Builder() {
        }

        public Builder amount(Long r3) {
            this.amount = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PriceGear build() {
            return new PriceGear(Integer.valueOf(this.id), Long.valueOf(this.amount), Integer.valueOf(this.type), Integer.valueOf(this.real_price), Integer.valueOf(this.price), super.buildUnknownFields());
        }

        public Builder id(Integer r1) {
            this.id = r1.intValue();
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
        ProtoAdapter<PriceGear> r0 = ProtoAdapter.newMessageAdapter(PriceGear.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0;
        DEFAULT_AMOUNT = 0L;
        DEFAULT_TYPE = 0;
        DEFAULT_REAL_PRICE = 0;
        DEFAULT_PRICE = 0;
    }

    public PriceGear(Integer r8, Long r9, Integer r10, Integer r11, Integer r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public PriceGear(Integer r2, Long r3, Integer r4, Integer r5, Integer r6, ByteString r7) {
        super(ADAPTER, r7);
        this.id = r2;
        this.amount = r3;
        this.type = r4;
        this.real_price = r5;
        this.price = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PriceGear) == true) goto L8;
        return false;
    L8:
        PriceGear r6 = (PriceGear) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L21;
        if (Internal.equals(this.amount, r6.amount) == false) goto L21;
        if (Internal.equals(this.type, r6.type) == false) goto L21;
        if (Internal.equals(this.real_price, r6.real_price) == false) goto L21;
        if (Internal.equals(this.price, r6.price) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.amount;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.type;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.real_price;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.price;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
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
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.id = this.id.intValue();
        r0.amount = this.amount.longValue();
        r0.type = this.type.intValue();
        r0.real_price = this.real_price.intValue();
        r0.price = this.price.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
