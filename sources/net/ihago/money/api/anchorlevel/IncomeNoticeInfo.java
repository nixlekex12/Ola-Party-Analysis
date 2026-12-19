package net.ihago.money.api.anchorlevel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class IncomeNoticeInfo extends AndroidMessage<IncomeNoticeInfo, Builder> {
    public static final ProtoAdapter<IncomeNoticeInfo> ADAPTER = null;
    public static final Parcelable.Creator<IncomeNoticeInfo> CREATOR = null;
    public static final Long DEFAULT_BEANEXCHANGEDIAMOND = null;
    public static final Long DEFAULT_BEANEXCHANGEDIAMONDMAX = null;
    public static final Long DEFAULT_BEANEXCHANGEDIAMONDMIN = null;
    public static final Long DEFAULT_BEANEXCHANGEMONEY = null;
    public static final Long DEFAULT_BEANEXCHANGEMONEYMAX = null;
    public static final Long DEFAULT_BEANEXCHANGEMONEYMIN = null;
    public static final Float DEFAULT_BEANINCREASERATIO = null;
    public static final Float DEFAULT_EXCHANGEMONEY = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long beanExchangeDiamond;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long beanExchangeDiamondMax;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long beanExchangeDiamondMin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long beanExchangeMoney;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long beanExchangeMoneyMax;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long beanExchangeMoneyMin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 1)
    public final Float beanIncreaseRatio;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 6)
    public final Float exchangeMoney;

    public static final class Builder extends Message.Builder<IncomeNoticeInfo, Builder> {
        public long beanExchangeDiamond;
        public long beanExchangeDiamondMax;
        public long beanExchangeDiamondMin;
        public long beanExchangeMoney;
        public long beanExchangeMoneyMax;
        public long beanExchangeMoneyMin;
        public float beanIncreaseRatio;
        public float exchangeMoney;

        public Builder() {
        }

        public Builder beanExchangeDiamond(Long r3) {
            this.beanExchangeDiamond = r3.longValue();
            return this;
        }

        public Builder beanExchangeDiamondMax(Long r3) {
            this.beanExchangeDiamondMax = r3.longValue();
            return this;
        }

        public Builder beanExchangeDiamondMin(Long r3) {
            this.beanExchangeDiamondMin = r3.longValue();
            return this;
        }

        public Builder beanExchangeMoney(Long r3) {
            this.beanExchangeMoney = r3.longValue();
            return this;
        }

        public Builder beanExchangeMoneyMax(Long r3) {
            this.beanExchangeMoneyMax = r3.longValue();
            return this;
        }

        public Builder beanExchangeMoneyMin(Long r3) {
            this.beanExchangeMoneyMin = r3.longValue();
            return this;
        }

        public Builder beanIncreaseRatio(Float r1) {
            this.beanIncreaseRatio = r1.floatValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public IncomeNoticeInfo build() {
            return new IncomeNoticeInfo(Float.valueOf(this.beanIncreaseRatio), Long.valueOf(this.beanExchangeDiamondMin), Long.valueOf(this.beanExchangeDiamondMax), Long.valueOf(this.beanExchangeMoneyMin), Long.valueOf(this.beanExchangeMoneyMax), Float.valueOf(this.exchangeMoney), Long.valueOf(this.beanExchangeDiamond), Long.valueOf(this.beanExchangeMoney), super.buildUnknownFields());
        }

        public Builder exchangeMoney(Float r1) {
            this.exchangeMoney = r1.floatValue();
            return this;
        }
    }

    static {
        ProtoAdapter<IncomeNoticeInfo> r0 = ProtoAdapter.newMessageAdapter(IncomeNoticeInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Float r1 = Float.valueOf(0.0f);
        DEFAULT_BEANINCREASERATIO = r1;
        DEFAULT_BEANEXCHANGEDIAMONDMIN = 0L;
        DEFAULT_BEANEXCHANGEDIAMONDMAX = 0L;
        DEFAULT_BEANEXCHANGEMONEYMIN = 0L;
        DEFAULT_BEANEXCHANGEMONEYMAX = 0L;
        DEFAULT_EXCHANGEMONEY = r1;
        DEFAULT_BEANEXCHANGEDIAMOND = 0L;
        DEFAULT_BEANEXCHANGEMONEY = 0L;
    }

    public IncomeNoticeInfo(Float r11, Long r12, Long r13, Long r14, Long r15, Float r16, Long r17, Long r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public IncomeNoticeInfo(Float r2, Long r3, Long r4, Long r5, Long r6, Float r7, Long r8, Long r9, ByteString r10) {
        super(ADAPTER, r10);
        this.beanIncreaseRatio = r2;
        this.beanExchangeDiamondMin = r3;
        this.beanExchangeDiamondMax = r4;
        this.beanExchangeMoneyMin = r5;
        this.beanExchangeMoneyMax = r6;
        this.exchangeMoney = r7;
        this.beanExchangeDiamond = r8;
        this.beanExchangeMoney = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof IncomeNoticeInfo) == true) goto L8;
        return false;
    L8:
        IncomeNoticeInfo r6 = (IncomeNoticeInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.beanIncreaseRatio, r6.beanIncreaseRatio) == false) goto L27;
        if (Internal.equals(this.beanExchangeDiamondMin, r6.beanExchangeDiamondMin) == false) goto L27;
        if (Internal.equals(this.beanExchangeDiamondMax, r6.beanExchangeDiamondMax) == false) goto L27;
        if (Internal.equals(this.beanExchangeMoneyMin, r6.beanExchangeMoneyMin) == false) goto L27;
        if (Internal.equals(this.beanExchangeMoneyMax, r6.beanExchangeMoneyMax) == false) goto L27;
        if (Internal.equals(this.exchangeMoney, r6.exchangeMoney) == false) goto L27;
        if (Internal.equals(this.beanExchangeDiamond, r6.beanExchangeDiamond) == false) goto L27;
        if (Internal.equals(this.beanExchangeMoney, r6.beanExchangeMoney) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Float r2 = this.beanIncreaseRatio;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.beanExchangeDiamondMin;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.beanExchangeDiamondMax;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.beanExchangeMoneyMin;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.beanExchangeMoneyMax;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Float r18 = this.exchangeMoney;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.beanExchangeDiamond;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.beanExchangeMoney;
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
        r0.beanIncreaseRatio = this.beanIncreaseRatio.floatValue();
        r0.beanExchangeDiamondMin = this.beanExchangeDiamondMin.longValue();
        r0.beanExchangeDiamondMax = this.beanExchangeDiamondMax.longValue();
        r0.beanExchangeMoneyMin = this.beanExchangeMoneyMin.longValue();
        r0.beanExchangeMoneyMax = this.beanExchangeMoneyMax.longValue();
        r0.exchangeMoney = this.exchangeMoney.floatValue();
        r0.beanExchangeDiamond = this.beanExchangeDiamond.longValue();
        r0.beanExchangeMoney = this.beanExchangeMoney.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
