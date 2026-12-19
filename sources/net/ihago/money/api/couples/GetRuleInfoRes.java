package net.ihago.money.api.couples;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetRuleInfoRes extends AndroidMessage<GetRuleInfoRes, Builder> {
    public static final ProtoAdapter<GetRuleInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetRuleInfoRes> CREATOR = null;
    public static final Long DEFAULT_ACCOMPANY_CP_NUM = null;
    public static final Long DEFAULT_ACCOMPANY_INTERVAL = null;
    public static final Long DEFAULT_DAILY_DIAMOND_CP_NUM = null;
    public static final Long DEFAULT_DIAMOND_CP_NUM = null;
    public static final Long DEFAULT_FREE_CP_NUM = null;
    public static final Long DEFAULT_HUG_CP_NUM = null;
    public static final Long DEFAULT_PRIVILEGE_TS = null;
    public static final Long DEFAULT_SEAT_LABEL_TS = null;
    public static final Long DEFAULT_WEAKEN_TS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long accompany_cp_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long accompany_interval;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long daily_diamond_cp_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long diamond_cp_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long free_cp_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 15)
    public final Long hug_cp_num;

    @WireField(adapter = "net.ihago.money.api.couples.LevelConf#ADAPTER", label = WireField.Label.REPEATED, tag = 17)
    public final List<LevelConf> levels;

    @WireField(adapter = "net.ihago.money.api.couples.NestLevelConfig#ADAPTER", label = WireField.Label.REPEATED, tag = 30)
    public final List<NestLevelConfig> nest_level_cfgs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 21)
    public final Long privilege_ts;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 20)
    public final Long seat_label_ts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 16)
    public final Long weaken_ts;

    public static final class Builder extends Message.Builder<GetRuleInfoRes, Builder> {
        public long accompany_cp_num;
        public long accompany_interval;
        public long daily_diamond_cp_num;
        public long diamond_cp_num;
        public long free_cp_num;
        public long hug_cp_num;
        public List<LevelConf> levels;
        public List<NestLevelConfig> nest_level_cfgs;
        public long privilege_ts;
        public Result result;
        public long seat_label_ts;
        public long weaken_ts;

        public Builder() {
            this.levels = Internal.newMutableList();
            this.nest_level_cfgs = Internal.newMutableList();
        }

        public Builder accompany_cp_num(Long r3) {
            this.accompany_cp_num = r3.longValue();
            return this;
        }

        public Builder accompany_interval(Long r3) {
            this.accompany_interval = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRuleInfoRes build() {
            return new GetRuleInfoRes(this.result, Long.valueOf(this.diamond_cp_num), Long.valueOf(this.free_cp_num), Long.valueOf(this.daily_diamond_cp_num), Long.valueOf(this.accompany_interval), Long.valueOf(this.accompany_cp_num), Long.valueOf(this.hug_cp_num), Long.valueOf(this.weaken_ts), this.levels, Long.valueOf(this.seat_label_ts), Long.valueOf(this.privilege_ts), this.nest_level_cfgs, super.buildUnknownFields());
        }

        public Builder daily_diamond_cp_num(Long r3) {
            this.daily_diamond_cp_num = r3.longValue();
            return this;
        }

        public Builder diamond_cp_num(Long r3) {
            this.diamond_cp_num = r3.longValue();
            return this;
        }

        public Builder free_cp_num(Long r3) {
            this.free_cp_num = r3.longValue();
            return this;
        }

        public Builder hug_cp_num(Long r3) {
            this.hug_cp_num = r3.longValue();
            return this;
        }

        public Builder levels(List<LevelConf> r1) {
            Internal.checkElementsNotNull(r1);
            this.levels = r1;
            return this;
        }

        public Builder nest_level_cfgs(List<NestLevelConfig> r1) {
            Internal.checkElementsNotNull(r1);
            this.nest_level_cfgs = r1;
            return this;
        }

        public Builder privilege_ts(Long r3) {
            this.privilege_ts = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder seat_label_ts(Long r3) {
            this.seat_label_ts = r3.longValue();
            return this;
        }

        public Builder weaken_ts(Long r3) {
            this.weaken_ts = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetRuleInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetRuleInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_DIAMOND_CP_NUM = 0L;
        DEFAULT_FREE_CP_NUM = 0L;
        DEFAULT_DAILY_DIAMOND_CP_NUM = 0L;
        DEFAULT_ACCOMPANY_INTERVAL = 0L;
        DEFAULT_ACCOMPANY_CP_NUM = 0L;
        DEFAULT_HUG_CP_NUM = 0L;
        DEFAULT_WEAKEN_TS = 0L;
        DEFAULT_SEAT_LABEL_TS = 0L;
        DEFAULT_PRIVILEGE_TS = 0L;
    }

    public GetRuleInfoRes(Result r15, Long r16, Long r17, Long r18, Long r19, Long r20, Long r21, Long r22, List<LevelConf> r23, Long r24, Long r25, List<NestLevelConfig> r26) {
        this(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, ByteString.EMPTY);
    }

    public GetRuleInfoRes(Result r2, Long r3, Long r4, Long r5, Long r6, Long r7, Long r8, Long r9, List<LevelConf> r10, Long r11, Long r12, List<NestLevelConfig> r13, ByteString r14) {
        super(ADAPTER, r14);
        this.result = r2;
        this.diamond_cp_num = r3;
        this.free_cp_num = r4;
        this.daily_diamond_cp_num = r5;
        this.accompany_interval = r6;
        this.accompany_cp_num = r7;
        this.hug_cp_num = r8;
        this.weaken_ts = r9;
        this.levels = Internal.immutableCopyOf("levels", r10);
        this.seat_label_ts = r11;
        this.privilege_ts = r12;
        this.nest_level_cfgs = Internal.immutableCopyOf("nest_level_cfgs", r13);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRuleInfoRes) == true) goto L8;
        return false;
    L8:
        GetRuleInfoRes r6 = (GetRuleInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L35:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L35;
        if (Internal.equals(this.diamond_cp_num, r6.diamond_cp_num) == false) goto L35;
        if (Internal.equals(this.free_cp_num, r6.free_cp_num) == false) goto L35;
        if (Internal.equals(this.daily_diamond_cp_num, r6.daily_diamond_cp_num) == false) goto L35;
        if (Internal.equals(this.accompany_interval, r6.accompany_interval) == false) goto L35;
        if (Internal.equals(this.accompany_cp_num, r6.accompany_cp_num) == false) goto L35;
        if (Internal.equals(this.hug_cp_num, r6.hug_cp_num) == false) goto L35;
        if (Internal.equals(this.weaken_ts, r6.weaken_ts) == false) goto L35;
        if (this.levels.equals(r6.levels) == false) goto L35;
        if (Internal.equals(this.seat_label_ts, r6.seat_label_ts) == false) goto L35;
        if (Internal.equals(this.privilege_ts, r6.privilege_ts) == false) goto L35;
        if (this.nest_level_cfgs.equals(r6.nest_level_cfgs) == false) goto L35;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L45;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.diamond_cp_num;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.free_cp_num;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.daily_diamond_cp_num;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.accompany_interval;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.accompany_cp_num;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.hug_cp_num;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.weaken_ts;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (((r23 + r25) * 37) + this.levels.hashCode()) * 37;
        Long r27 = this.seat_label_ts;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.privilege_ts;
        if (r30 == null) goto L43;
        r3 = r30.hashCode();
    L43:
        int r31 = ((r29 + r3) * 37) + this.nest_level_cfgs.hashCode();
        this.hashCode = r31;
        return r31;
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
    L45:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.result = this.result;
        r0.diamond_cp_num = this.diamond_cp_num.longValue();
        r0.free_cp_num = this.free_cp_num.longValue();
        r0.daily_diamond_cp_num = this.daily_diamond_cp_num.longValue();
        r0.accompany_interval = this.accompany_interval.longValue();
        r0.accompany_cp_num = this.accompany_cp_num.longValue();
        r0.hug_cp_num = this.hug_cp_num.longValue();
        r0.weaken_ts = this.weaken_ts.longValue();
        r0.levels = Internal.copyOf(this.levels);
        r0.seat_label_ts = this.seat_label_ts.longValue();
        r0.privilege_ts = this.privilege_ts.longValue();
        r0.nest_level_cfgs = Internal.copyOf(this.nest_level_cfgs);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
