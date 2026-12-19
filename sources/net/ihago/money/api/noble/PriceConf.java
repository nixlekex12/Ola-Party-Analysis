package net.ihago.money.api.noble;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PriceConf extends AndroidMessage<PriceConf, Builder> {
    public static final ProtoAdapter<PriceConf> ADAPTER = null;
    public static final Parcelable.Creator<PriceConf> CREATOR = null;
    public static final Float DEFAULT_FIRST_REBATE_RATIO = null;
    public static final Long DEFAULT_PERIOD_INTERVAL_SECONDS = null;
    public static final Float DEFAULT_PERIOD_REBATE_RATIO = null;
    public static final Integer DEFAULT_PERIOD_REBATE_TIMES = null;
    public static final Float DEFAULT_PRICE = null;
    public static final Long DEFAULT_TOTAL_REBATE_DIAMOND = null;
    public static final Long DEFAULT_TURNOVER_PACK_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 11)
    public final Float first_rebate_ratio;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long period_interval_seconds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 12)
    public final Float period_rebate_ratio;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public final Integer period_rebate_times;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 1)
    public final Float price;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long total_rebate_diamond;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long turnover_pack_id;

    public static final class Builder extends Message.Builder<PriceConf, Builder> {
        public float first_rebate_ratio;
        public long period_interval_seconds;
        public float period_rebate_ratio;
        public int period_rebate_times;
        public float price;
        public long total_rebate_diamond;
        public long turnover_pack_id;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PriceConf build() {
            return new PriceConf(Float.valueOf(this.price), Long.valueOf(this.total_rebate_diamond), Long.valueOf(this.turnover_pack_id), Float.valueOf(this.first_rebate_ratio), Float.valueOf(this.period_rebate_ratio), Integer.valueOf(this.period_rebate_times), Long.valueOf(this.period_interval_seconds), super.buildUnknownFields());
        }

        public Builder first_rebate_ratio(Float r1) {
            this.first_rebate_ratio = r1.floatValue();
            return this;
        }

        public Builder period_interval_seconds(Long r3) {
            this.period_interval_seconds = r3.longValue();
            return this;
        }

        public Builder period_rebate_ratio(Float r1) {
            this.period_rebate_ratio = r1.floatValue();
            return this;
        }

        public Builder period_rebate_times(Integer r1) {
            this.period_rebate_times = r1.intValue();
            return this;
        }

        public Builder price(Float r1) {
            this.price = r1.floatValue();
            return this;
        }

        public Builder total_rebate_diamond(Long r3) {
            this.total_rebate_diamond = r3.longValue();
            return this;
        }

        public Builder turnover_pack_id(Long r3) {
            this.turnover_pack_id = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PriceConf> r0 = ProtoAdapter.newMessageAdapter(PriceConf.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Float r1 = Float.valueOf(0.0f);
        DEFAULT_PRICE = r1;
        DEFAULT_TOTAL_REBATE_DIAMOND = 0L;
        DEFAULT_TURNOVER_PACK_ID = 0L;
        DEFAULT_FIRST_REBATE_RATIO = r1;
        DEFAULT_PERIOD_REBATE_RATIO = r1;
        DEFAULT_PERIOD_REBATE_TIMES = 0;
        DEFAULT_PERIOD_INTERVAL_SECONDS = 0L;
    }

    public PriceConf(Float r10, Long r11, Long r12, Float r13, Float r14, Integer r15, Long r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public PriceConf(Float r2, Long r3, Long r4, Float r5, Float r6, Integer r7, Long r8, ByteString r9) {
        super(ADAPTER, r9);
        this.price = r2;
        this.total_rebate_diamond = r3;
        this.turnover_pack_id = r4;
        this.first_rebate_ratio = r5;
        this.period_rebate_ratio = r6;
        this.period_rebate_times = r7;
        this.period_interval_seconds = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PriceConf) == true) goto L8;
        return false;
    L8:
        PriceConf r6 = (PriceConf) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.price, r6.price) == false) goto L25;
        if (Internal.equals(this.total_rebate_diamond, r6.total_rebate_diamond) == false) goto L25;
        if (Internal.equals(this.turnover_pack_id, r6.turnover_pack_id) == false) goto L25;
        if (Internal.equals(this.first_rebate_ratio, r6.first_rebate_ratio) == false) goto L25;
        if (Internal.equals(this.period_rebate_ratio, r6.period_rebate_ratio) == false) goto L25;
        if (Internal.equals(this.period_rebate_times, r6.period_rebate_times) == false) goto L25;
        if (Internal.equals(this.period_interval_seconds, r6.period_interval_seconds) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Float r2 = this.price;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.total_rebate_diamond;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.turnover_pack_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Float r12 = this.first_rebate_ratio;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Float r15 = this.period_rebate_ratio;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.period_rebate_times;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.period_interval_seconds;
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
        r0.price = this.price.floatValue();
        r0.total_rebate_diamond = this.total_rebate_diamond.longValue();
        r0.turnover_pack_id = this.turnover_pack_id.longValue();
        r0.first_rebate_ratio = this.first_rebate_ratio.floatValue();
        r0.period_rebate_ratio = this.period_rebate_ratio.floatValue();
        r0.period_rebate_times = this.period_rebate_times.intValue();
        r0.period_interval_seconds = this.period_interval_seconds.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
