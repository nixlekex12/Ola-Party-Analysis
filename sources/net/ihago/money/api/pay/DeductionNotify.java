package net.ihago.money.api.pay;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class DeductionNotify extends AndroidMessage<DeductionNotify, Builder> {
    public static final ProtoAdapter<DeductionNotify> ADAPTER = null;
    public static final Parcelable.Creator<DeductionNotify> CREATOR = null;
    public static final Double DEFAULT_AMOUNT = null;
    public static final Integer DEFAULT_CURRENCYAMOUNT = null;
    public static final Integer DEFAULT_CURRENCYTYPE = null;
    public static final String DEFAULT_ORDERID = "";
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 2)
    public final Double amount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer currencyAmount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer currencyType;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String orderId;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<DeductionNotify, Builder> {
        public double amount;
        public int currencyAmount;
        public int currencyType;
        public String orderId;
        public long uid;

        public Builder() {
        }

        public Builder amount(Double r3) {
            this.amount = r3.doubleValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public DeductionNotify build() {
            return new DeductionNotify(Long.valueOf(this.uid), Double.valueOf(this.amount), Integer.valueOf(this.currencyType), Integer.valueOf(this.currencyAmount), this.orderId, super.buildUnknownFields());
        }

        public Builder currencyAmount(Integer r1) {
            this.currencyAmount = r1.intValue();
            return this;
        }

        public Builder currencyType(Integer r1) {
            this.currencyType = r1.intValue();
            return this;
        }

        public Builder orderId(String r1) {
            this.orderId = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<DeductionNotify> r0 = ProtoAdapter.newMessageAdapter(DeductionNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_AMOUNT = Double.valueOf(0.0d);
        DEFAULT_CURRENCYTYPE = 0;
        DEFAULT_CURRENCYAMOUNT = 0;
    }

    public DeductionNotify(Long r8, Double r9, Integer r10, Integer r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public DeductionNotify(Long r2, Double r3, Integer r4, Integer r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.uid = r2;
        this.amount = r3;
        this.currencyType = r4;
        this.currencyAmount = r5;
        this.orderId = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof DeductionNotify) == true) goto L8;
        return false;
    L8:
        DeductionNotify r6 = (DeductionNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L21;
        if (Internal.equals(this.amount, r6.amount) == false) goto L21;
        if (Internal.equals(this.currencyType, r6.currencyType) == false) goto L21;
        if (Internal.equals(this.currencyAmount, r6.currencyAmount) == false) goto L21;
        if (Internal.equals(this.orderId, r6.orderId) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Double r6 = this.amount;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.currencyType;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.currencyAmount;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.orderId;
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
        r0.uid = this.uid.longValue();
        r0.amount = this.amount.doubleValue();
        r0.currencyType = this.currencyType.intValue();
        r0.currencyAmount = this.currencyAmount.intValue();
        r0.orderId = this.orderId;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
