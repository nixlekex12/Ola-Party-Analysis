package net.ihago.money.api.noble;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NoblePurchaseProgress extends AndroidMessage<NoblePurchaseProgress, Builder> {
    public static final ProtoAdapter<NoblePurchaseProgress> ADAPTER = null;
    public static final Parcelable.Creator<NoblePurchaseProgress> CREATOR = null;
    public static final Long DEFAULT_LIMIT_SECONDS = null;
    public static final Long DEFAULT_NOT_PAYED_DIAMOND = null;
    public static final Float DEFAULT_NOT_PAY_MONEY = null;
    public static final Long DEFAULT_PAYED_DIAMOND = null;
    public static final Float DEFAULT_PAYED_MONEY = null;
    public static final Long DEFAULT_REMAIN_SECONDS = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long limit_seconds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 5)
    public final Float not_pay_money;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long not_payed_diamond;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long payed_diamond;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 4)
    public final Float payed_money;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long remain_seconds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<NoblePurchaseProgress, Builder> {
        public long limit_seconds;
        public float not_pay_money;
        public long not_payed_diamond;
        public long payed_diamond;
        public float payed_money;
        public long remain_seconds;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NoblePurchaseProgress build() {
            return new NoblePurchaseProgress(Long.valueOf(this.uid), Long.valueOf(this.limit_seconds), Long.valueOf(this.remain_seconds), Float.valueOf(this.payed_money), Float.valueOf(this.not_pay_money), Long.valueOf(this.payed_diamond), Long.valueOf(this.not_payed_diamond), super.buildUnknownFields());
        }

        public Builder limit_seconds(Long r3) {
            this.limit_seconds = r3.longValue();
            return this;
        }

        public Builder not_pay_money(Float r1) {
            this.not_pay_money = r1.floatValue();
            return this;
        }

        public Builder not_payed_diamond(Long r3) {
            this.not_payed_diamond = r3.longValue();
            return this;
        }

        public Builder payed_diamond(Long r3) {
            this.payed_diamond = r3.longValue();
            return this;
        }

        public Builder payed_money(Float r1) {
            this.payed_money = r1.floatValue();
            return this;
        }

        public Builder remain_seconds(Long r3) {
            this.remain_seconds = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<NoblePurchaseProgress> r0 = ProtoAdapter.newMessageAdapter(NoblePurchaseProgress.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_LIMIT_SECONDS = 0L;
        DEFAULT_REMAIN_SECONDS = 0L;
        Float r1 = Float.valueOf(0.0f);
        DEFAULT_PAYED_MONEY = r1;
        DEFAULT_NOT_PAY_MONEY = r1;
        DEFAULT_PAYED_DIAMOND = 0L;
        DEFAULT_NOT_PAYED_DIAMOND = 0L;
    }

    public NoblePurchaseProgress(Long r10, Long r11, Long r12, Float r13, Float r14, Long r15, Long r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public NoblePurchaseProgress(Long r2, Long r3, Long r4, Float r5, Float r6, Long r7, Long r8, ByteString r9) {
        super(ADAPTER, r9);
        this.uid = r2;
        this.limit_seconds = r3;
        this.remain_seconds = r4;
        this.payed_money = r5;
        this.not_pay_money = r6;
        this.payed_diamond = r7;
        this.not_payed_diamond = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NoblePurchaseProgress) == true) goto L8;
        return false;
    L8:
        NoblePurchaseProgress r6 = (NoblePurchaseProgress) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L25;
        if (Internal.equals(this.limit_seconds, r6.limit_seconds) == false) goto L25;
        if (Internal.equals(this.remain_seconds, r6.remain_seconds) == false) goto L25;
        if (Internal.equals(this.payed_money, r6.payed_money) == false) goto L25;
        if (Internal.equals(this.not_pay_money, r6.not_pay_money) == false) goto L25;
        if (Internal.equals(this.payed_diamond, r6.payed_diamond) == false) goto L25;
        if (Internal.equals(this.not_payed_diamond, r6.not_payed_diamond) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.limit_seconds;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.remain_seconds;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Float r12 = this.payed_money;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Float r15 = this.not_pay_money;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.payed_diamond;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.not_payed_diamond;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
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
    L33:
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
        r0.limit_seconds = this.limit_seconds.longValue();
        r0.remain_seconds = this.remain_seconds.longValue();
        r0.payed_money = this.payed_money.floatValue();
        r0.not_pay_money = this.not_pay_money.floatValue();
        r0.payed_diamond = this.payed_diamond.longValue();
        r0.not_payed_diamond = this.not_payed_diamond.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
