package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Coupon2DExtend extends AndroidMessage<Coupon2DExtend, Builder> {
    public static final ProtoAdapter<Coupon2DExtend> ADAPTER = null;
    public static final Parcelable.Creator<Coupon2DExtend> CREATOR = null;
    public static final Long DEFAULT_AMOUNT = null;
    public static final Long DEFAULT_DEDUCT_LIMIT_AMOUNT = null;
    public static final Long DEFAULT_END_TIME = null;
    public static final Long DEFAULT_START_TIME = null;
    public static final Coupon2DType DEFAULT_TYPE = null;
    public static final Coupon2DUseWay DEFAULT_USE_WAY = null;
    public static final String DEFAULT_USE_WAY_INFO = "";
    public static final String DEFAULT_VALID_TIME_INFO = "";
    public static final Coupon2DValidTimeType DEFAULT_VALID_TIME_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _type_value;
    private int _use_way_value;
    private int _valid_time_type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long amount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long deduct_limit_amount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final Map<String, String> descriptions;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long end_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long start_time;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.Coupon2DType#ADAPTER", tag = 10)
    public final Coupon2DType type;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.Coupon2DUseWay#ADAPTER", tag = 4)
    public final Coupon2DUseWay use_way;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String use_way_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String valid_time_info;

    @WireField(adapter = "net.ihago.money.api.globalmetadata.Coupon2DValidTimeType#ADAPTER", tag = 6)
    public final Coupon2DValidTimeType valid_time_type;

    public static final class Builder extends Message.Builder<Coupon2DExtend, Builder> {
        private int _type_value;
        private int _use_way_value;
        private int _valid_time_type_value;
        public long amount;
        public long deduct_limit_amount;
        public Map<String, String> descriptions;
        public long end_time;
        public long start_time;
        public Coupon2DType type;
        public Coupon2DUseWay use_way;
        public String use_way_info;
        public String valid_time_info;
        public Coupon2DValidTimeType valid_time_type;

        public Builder() {
            this.descriptions = Internal.newMutableMap();
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._use_way_value = r1;
            return r1;
        }

        static /* synthetic */ int access$102(Builder r0, int r1) {
            r0._valid_time_type_value = r1;
            return r1;
        }

        static /* synthetic */ int access$202(Builder r0, int r1) {
            r0._type_value = r1;
            return r1;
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
        public Coupon2DExtend build() {
            return new Coupon2DExtend(Long.valueOf(this.amount), Long.valueOf(this.start_time), Long.valueOf(this.end_time), this.use_way, this._use_way_value, this.use_way_info, this.valid_time_type, this._valid_time_type_value, this.valid_time_info, this.descriptions, this.type, this._type_value, Long.valueOf(this.deduct_limit_amount), super.buildUnknownFields());
        }

        public Builder deduct_limit_amount(Long r3) {
            this.deduct_limit_amount = r3.longValue();
            return this;
        }

        public Builder descriptions(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.descriptions = r1;
            return this;
        }

        public Builder end_time(Long r3) {
            this.end_time = r3.longValue();
            return this;
        }

        public Builder start_time(Long r3) {
            this.start_time = r3.longValue();
            return this;
        }

        public Builder type(Coupon2DType r2) {
            this.type = r2;
            if (r2 == Coupon2DType.UNRECOGNIZED) goto L5;
            this._type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder use_way(Coupon2DUseWay r2) {
            this.use_way = r2;
            if (r2 == Coupon2DUseWay.UNRECOGNIZED) goto L5;
            this._use_way_value = r2.getValue();
        L5:
            return this;
        }

        public Builder use_way_info(String r1) {
            this.use_way_info = r1;
            return this;
        }

        public Builder valid_time_info(String r1) {
            this.valid_time_info = r1;
            return this;
        }

        public Builder valid_time_type(Coupon2DValidTimeType r2) {
            this.valid_time_type = r2;
            if (r2 == Coupon2DValidTimeType.UNRECOGNIZED) goto L5;
            this._valid_time_type_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<Coupon2DExtend> r0 = ProtoAdapter.newMessageAdapter(Coupon2DExtend.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_AMOUNT = 0L;
        DEFAULT_START_TIME = 0L;
        DEFAULT_END_TIME = 0L;
        DEFAULT_USE_WAY = Coupon2DUseWay.Coupon2DUseWayNone;
        DEFAULT_VALID_TIME_TYPE = Coupon2DValidTimeType.Coupon2DValidTimeTypeNone;
        DEFAULT_TYPE = Coupon2DType.Coupon2DTypeNone;
        DEFAULT_DEDUCT_LIMIT_AMOUNT = 0L;
    }

    public Coupon2DExtend(Long r16, Long r17, Long r18, Coupon2DUseWay r19, int r20, String r21, Coupon2DValidTimeType r22, int r23, String r24, Map<String, String> r25, Coupon2DType r26, int r27, Long r28) {
        this(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, ByteString.EMPTY);
    }

    public Coupon2DExtend(Long r2, Long r3, Long r4, Coupon2DUseWay r5, int r6, String r7, Coupon2DValidTimeType r8, int r9, String r10, Map<String, String> r11, Coupon2DType r12, int r13, Long r14, ByteString r15) {
        super(ADAPTER, r15);
        this._use_way_value = DEFAULT_USE_WAY.getValue();
        this._valid_time_type_value = DEFAULT_VALID_TIME_TYPE.getValue();
        this._type_value = DEFAULT_TYPE.getValue();
        this.amount = r2;
        this.start_time = r3;
        this.end_time = r4;
        this.use_way = r5;
        this._use_way_value = r6;
        this.use_way_info = r7;
        this.valid_time_type = r8;
        this._valid_time_type_value = r9;
        this.valid_time_info = r10;
        this.descriptions = Internal.immutableCopyOf("descriptions", r11);
        this.type = r12;
        this._type_value = r13;
        this.deduct_limit_amount = r14;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Coupon2DExtend) == true) goto L8;
        return false;
    L8:
        Coupon2DExtend r6 = (Coupon2DExtend) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L37:
        return false;
    L11:
        if (Internal.equals(this.amount, r6.amount) == false) goto L37;
        if (Internal.equals(this.start_time, r6.start_time) == false) goto L37;
        if (Internal.equals(this.end_time, r6.end_time) == false) goto L37;
        if (Internal.equals(this.use_way, r6.use_way) == false) goto L37;
        if (Internal.equals(Integer.valueOf(this._use_way_value), Integer.valueOf(r6._use_way_value)) == false) goto L37;
        if (Internal.equals(this.use_way_info, r6.use_way_info) == false) goto L37;
        if (Internal.equals(this.valid_time_type, r6.valid_time_type) == false) goto L37;
        if (Internal.equals(Integer.valueOf(this._valid_time_type_value), Integer.valueOf(r6._valid_time_type_value)) == false) goto L37;
        if (Internal.equals(this.valid_time_info, r6.valid_time_info) == false) goto L37;
        if (this.descriptions.equals(r6.descriptions) == false) goto L37;
        if (Internal.equals(this.type, r6.type) == false) goto L37;
        if (Internal.equals(Integer.valueOf(this._type_value), Integer.valueOf(r6._type_value)) == false) goto L37;
        if (Internal.equals(this.deduct_limit_amount, r6.deduct_limit_amount) == false) goto L37;
        return true;
    }

    public final int getTypeValue() {
        return this._type_value;
    }

    public final int getUse_wayValue() {
        return this._use_way_value;
    }

    public final int getValid_time_typeValue() {
        return this._valid_time_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L41;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.amount;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.start_time;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.end_time;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Coupon2DUseWay r12 = this.use_way;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this._use_way_value) * 37;
        String r15 = this.use_way_info;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Coupon2DValidTimeType r18 = this.valid_time_type;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (((r17 + r19) * 37) + this._valid_time_type_value) * 37;
        String r21 = this.valid_time_info;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (((r20 + r22) * 37) + this.descriptions.hashCode()) * 37;
        Coupon2DType r24 = this.type;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (((r23 + r25) * 37) + this._type_value) * 37;
        Long r27 = this.deduct_limit_amount;
        if (r27 == null) goto L39;
        r3 = r27.hashCode();
    L39:
        int r28 = r26 + r3;
        this.hashCode = r28;
        return r28;
    L35:
        r25 = 0;
        goto L36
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
    L41:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.amount = this.amount.longValue();
        r0.start_time = this.start_time.longValue();
        r0.end_time = this.end_time.longValue();
        r0.use_way = this.use_way;
        Builder.access$002(r0, this._use_way_value);
        r0.use_way_info = this.use_way_info;
        r0.valid_time_type = this.valid_time_type;
        Builder.access$102(r0, this._valid_time_type_value);
        r0.valid_time_info = this.valid_time_info;
        r0.descriptions = Internal.copyOf(this.descriptions);
        r0.type = this.type;
        Builder.access$202(r0, this._type_value);
        r0.deduct_limit_amount = this.deduct_limit_amount.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
