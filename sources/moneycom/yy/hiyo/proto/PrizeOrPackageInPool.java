package moneycom.yy.hiyo.proto;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class PrizeOrPackageInPool extends AndroidMessage<PrizeOrPackageInPool, Builder> {
    public static final ProtoAdapter<PrizeOrPackageInPool> ADAPTER = null;
    public static final Parcelable.Creator<PrizeOrPackageInPool> CREATOR = null;
    public static final Long DEFAULT_CALM_DOWN_SEC = null;
    public static final Long DEFAULT_CREATE_TIME = null;
    public static final Long DEFAULT_DRAW_LIMIT = null;
    public static final Long DEFAULT_DRAW_NUM = null;
    public static final Integer DEFAULT_ID = null;
    public static final Integer DEFAULT_IS_PACKAGE = null;
    public static final String DEFAULT_OPERATOR = "";
    public static final Integer DEFAULT_PRIZE_OR_PACKAGE_ID = null;
    public static final String DEFAULT_PROBABILITY = "";
    public static final String DEFAULT_REAL_PROBABILITY = "";
    public static final Integer DEFAULT_REWARD_POOL_ID = null;
    public static final Long DEFAULT_UPDATE_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long calm_down_sec;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long create_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long draw_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long draw_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer is_package;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String operator;

    @WireField(adapter = "moneycom.yy.hiyo.proto.PrizeConfig#ADAPTER", tag = 11)
    public final PrizeConfig prize_config;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer prize_or_package_id;

    @WireField(adapter = "moneycom.yy.hiyo.proto.PrizePackageConfig#ADAPTER", tag = 12)
    public final PrizePackageConfig prize_package_config;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String probability;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String real_probability;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer reward_pool_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long update_time;

    public static final class Builder extends Message.Builder<PrizeOrPackageInPool, Builder> {
        public long calm_down_sec;
        public long create_time;
        public long draw_limit;
        public long draw_num;
        public int id;
        public int is_package;
        public String operator;
        public PrizeConfig prize_config;
        public int prize_or_package_id;
        public PrizePackageConfig prize_package_config;
        public String probability;
        public String real_probability;
        public int reward_pool_id;
        public long update_time;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PrizeOrPackageInPool build() {
            return new PrizeOrPackageInPool(Integer.valueOf(this.id), Integer.valueOf(this.reward_pool_id), Integer.valueOf(this.is_package), Integer.valueOf(this.prize_or_package_id), this.real_probability, this.probability, Long.valueOf(this.draw_limit), Long.valueOf(this.calm_down_sec), Long.valueOf(this.draw_num), Long.valueOf(this.update_time), this.prize_config, this.prize_package_config, this.operator, Long.valueOf(this.create_time), super.buildUnknownFields());
        }

        public Builder calm_down_sec(Long r3) {
            this.calm_down_sec = r3.longValue();
            return this;
        }

        public Builder create_time(Long r3) {
            this.create_time = r3.longValue();
            return this;
        }

        public Builder draw_limit(Long r3) {
            this.draw_limit = r3.longValue();
            return this;
        }

        public Builder draw_num(Long r3) {
            this.draw_num = r3.longValue();
            return this;
        }

        public Builder id(Integer r1) {
            this.id = r1.intValue();
            return this;
        }

        public Builder is_package(Integer r1) {
            this.is_package = r1.intValue();
            return this;
        }

        public Builder operator(String r1) {
            this.operator = r1;
            return this;
        }

        public Builder prize_config(PrizeConfig r1) {
            this.prize_config = r1;
            return this;
        }

        public Builder prize_or_package_id(Integer r1) {
            this.prize_or_package_id = r1.intValue();
            return this;
        }

        public Builder prize_package_config(PrizePackageConfig r1) {
            this.prize_package_config = r1;
            return this;
        }

        public Builder probability(String r1) {
            this.probability = r1;
            return this;
        }

        public Builder real_probability(String r1) {
            this.real_probability = r1;
            return this;
        }

        public Builder reward_pool_id(Integer r1) {
            this.reward_pool_id = r1.intValue();
            return this;
        }

        public Builder update_time(Long r3) {
            this.update_time = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PrizeOrPackageInPool> r0 = ProtoAdapter.newMessageAdapter(PrizeOrPackageInPool.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0;
        DEFAULT_REWARD_POOL_ID = 0;
        DEFAULT_IS_PACKAGE = 0;
        DEFAULT_PRIZE_OR_PACKAGE_ID = 0;
        DEFAULT_DRAW_LIMIT = 0L;
        DEFAULT_CALM_DOWN_SEC = 0L;
        DEFAULT_DRAW_NUM = 0L;
        DEFAULT_UPDATE_TIME = 0L;
        DEFAULT_CREATE_TIME = 0L;
    }

    public PrizeOrPackageInPool(Integer r17, Integer r18, Integer r19, Integer r20, String r21, String r22, Long r23, Long r24, Long r25, Long r26, PrizeConfig r27, PrizePackageConfig r28, String r29, Long r30) {
        this(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, ByteString.EMPTY);
    }

    public PrizeOrPackageInPool(Integer r4, Integer r5, Integer r6, Integer r7, String r8, String r9, Long r10, Long r11, Long r12, Long r13, PrizeConfig r14, PrizePackageConfig r15, String r16, Long r17, ByteString r18) {
        super(ADAPTER, r18);
        this.id = r4;
        this.reward_pool_id = r5;
        this.is_package = r6;
        this.prize_or_package_id = r7;
        this.real_probability = r8;
        this.probability = r9;
        this.draw_limit = r10;
        this.calm_down_sec = r11;
        this.draw_num = r12;
        this.update_time = r13;
        this.prize_config = r14;
        this.prize_package_config = r15;
        this.operator = r16;
        this.create_time = r17;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PrizeOrPackageInPool) == true) goto L8;
        return false;
    L8:
        PrizeOrPackageInPool r6 = (PrizeOrPackageInPool) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L39:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L39;
        if (Internal.equals(this.reward_pool_id, r6.reward_pool_id) == false) goto L39;
        if (Internal.equals(this.is_package, r6.is_package) == false) goto L39;
        if (Internal.equals(this.prize_or_package_id, r6.prize_or_package_id) == false) goto L39;
        if (Internal.equals(this.real_probability, r6.real_probability) == false) goto L39;
        if (Internal.equals(this.probability, r6.probability) == false) goto L39;
        if (Internal.equals(this.draw_limit, r6.draw_limit) == false) goto L39;
        if (Internal.equals(this.calm_down_sec, r6.calm_down_sec) == false) goto L39;
        if (Internal.equals(this.draw_num, r6.draw_num) == false) goto L39;
        if (Internal.equals(this.update_time, r6.update_time) == false) goto L39;
        if (Internal.equals(this.prize_config, r6.prize_config) == false) goto L39;
        if (Internal.equals(this.prize_package_config, r6.prize_package_config) == false) goto L39;
        if (Internal.equals(this.operator, r6.operator) == false) goto L39;
        if (Internal.equals(this.create_time, r6.create_time) == false) goto L39;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L61;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.reward_pool_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.is_package;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.prize_or_package_id;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.real_probability;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.probability;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.draw_limit;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.calm_down_sec;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.draw_num;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.update_time;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        PrizeConfig r33 = this.prize_config;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        PrizePackageConfig r36 = this.prize_package_config;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        String r39 = this.operator;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Long r42 = this.create_time;
        if (r42 == null) goto L59;
        r3 = r42.hashCode();
    L59:
        int r43 = r41 + r3;
        this.hashCode = r43;
        return r43;
    L55:
        r40 = 0;
        goto L56
    L51:
        r37 = 0;
        goto L52
    L47:
        r34 = 0;
        goto L48
    L43:
        r31 = 0;
        goto L44
    L39:
        r28 = 0;
        goto L40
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
    L61:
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
        r0.reward_pool_id = this.reward_pool_id.intValue();
        r0.is_package = this.is_package.intValue();
        r0.prize_or_package_id = this.prize_or_package_id.intValue();
        r0.real_probability = this.real_probability;
        r0.probability = this.probability;
        r0.draw_limit = this.draw_limit.longValue();
        r0.calm_down_sec = this.calm_down_sec.longValue();
        r0.draw_num = this.draw_num.longValue();
        r0.update_time = this.update_time.longValue();
        r0.prize_config = this.prize_config;
        r0.prize_package_config = this.prize_package_config;
        r0.operator = this.operator;
        r0.create_time = this.create_time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
