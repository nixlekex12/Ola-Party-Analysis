package net.ihago.money.api.pksys;

import android.os.Parcelable;
import biz.UserInfo;
import com.huawei.hms.api.ConnectionResult;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import net.ihago.money.api.reward.Reward;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AnchorInfoRes extends AndroidMessage<AnchorInfoRes, Builder> {
    public static final ProtoAdapter<AnchorInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<AnchorInfoRes> CREATOR = null;
    public static final Boolean DEFAULT_IS_MAX_LV = null;
    public static final Boolean DEFAULT_IS_NEW_SEASON = null;
    public static final Long DEFAULT_MAX_STAR = null;
    public static final Long DEFAULT_RANK = null;
    public static final Long DEFAULT_REMAIN_INTERVAL = null;
    public static final Long DEFAULT_SEASON_END = null;
    public static final Long DEFAULT_SEASON_NUM = null;
    public static final Long DEFAULT_SEASON_START = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 10)
    public final UserInfo anchor;

    @WireField(adapter = "net.ihago.money.api.pksys.StageLv#ADAPTER", tag = 11)
    public final StageLv info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 21)
    public final Boolean is_max_lv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 14)
    public final Boolean is_new_season;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 20)
    public final Long max_star;

    @WireField(adapter = "net.ihago.money.api.pksys.StageLv#ADAPTER", tag = 16)
    public final StageLv next_lv;

    @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", label = WireField.Label.REPEATED, tag = 13)
    public final List<Reward> next_rewards;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long rank;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 17)
    public final Long remain_interval;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final Long season_end;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 15)
    public final Long season_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 18)
    public final Long season_start;

    public static final class Builder extends Message.Builder<AnchorInfoRes, Builder> {
        public UserInfo anchor;
        public StageLv info;
        public boolean is_max_lv;
        public boolean is_new_season;
        public long max_star;
        public StageLv next_lv;
        public List<Reward> next_rewards;
        public long rank;
        public long remain_interval;
        public Result result;
        public long season_end;
        public long season_num;
        public long season_start;

        public Builder() {
            this.next_rewards = Internal.newMutableList();
        }

        public Builder anchor(UserInfo r1) {
            this.anchor = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AnchorInfoRes build() {
            return new AnchorInfoRes(this.result, this.anchor, this.info, Long.valueOf(this.rank), this.next_rewards, Boolean.valueOf(this.is_new_season), Long.valueOf(this.season_num), this.next_lv, Long.valueOf(this.remain_interval), Long.valueOf(this.season_start), Long.valueOf(this.season_end), Long.valueOf(this.max_star), Boolean.valueOf(this.is_max_lv), super.buildUnknownFields());
        }

        public Builder info(StageLv r1) {
            this.info = r1;
            return this;
        }

        public Builder is_max_lv(Boolean r1) {
            this.is_max_lv = r1.booleanValue();
            return this;
        }

        public Builder is_new_season(Boolean r1) {
            this.is_new_season = r1.booleanValue();
            return this;
        }

        public Builder max_star(Long r3) {
            this.max_star = r3.longValue();
            return this;
        }

        public Builder next_lv(StageLv r1) {
            this.next_lv = r1;
            return this;
        }

        public Builder next_rewards(List<Reward> r1) {
            Internal.checkElementsNotNull(r1);
            this.next_rewards = r1;
            return this;
        }

        public Builder rank(Long r3) {
            this.rank = r3.longValue();
            return this;
        }

        public Builder remain_interval(Long r3) {
            this.remain_interval = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder season_end(Long r3) {
            this.season_end = r3.longValue();
            return this;
        }

        public Builder season_num(Long r3) {
            this.season_num = r3.longValue();
            return this;
        }

        public Builder season_start(Long r3) {
            this.season_start = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<AnchorInfoRes> r0 = ProtoAdapter.newMessageAdapter(AnchorInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RANK = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_IS_NEW_SEASON = r1;
        DEFAULT_SEASON_NUM = 0L;
        DEFAULT_REMAIN_INTERVAL = 0L;
        DEFAULT_SEASON_START = 0L;
        DEFAULT_SEASON_END = 0L;
        DEFAULT_MAX_STAR = 0L;
        DEFAULT_IS_MAX_LV = r1;
    }

    public AnchorInfoRes(Result r16, UserInfo r17, StageLv r18, Long r19, List<Reward> r20, Boolean r21, Long r22, StageLv r23, Long r24, Long r25, Long r26, Long r27, Boolean r28) {
        this(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, ByteString.EMPTY);
    }

    public AnchorInfoRes(Result r2, UserInfo r3, StageLv r4, Long r5, List<Reward> r6, Boolean r7, Long r8, StageLv r9, Long r10, Long r11, Long r12, Long r13, Boolean r14, ByteString r15) {
        super(ADAPTER, r15);
        this.result = r2;
        this.anchor = r3;
        this.info = r4;
        this.rank = r5;
        this.next_rewards = Internal.immutableCopyOf("next_rewards", r6);
        this.is_new_season = r7;
        this.season_num = r8;
        this.next_lv = r9;
        this.remain_interval = r10;
        this.season_start = r11;
        this.season_end = r12;
        this.max_star = r13;
        this.is_max_lv = r14;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AnchorInfoRes) == true) goto L8;
        return false;
    L8:
        AnchorInfoRes r6 = (AnchorInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L37:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L37;
        if (Internal.equals(this.anchor, r6.anchor) == false) goto L37;
        if (Internal.equals(this.info, r6.info) == false) goto L37;
        if (Internal.equals(this.rank, r6.rank) == false) goto L37;
        if (this.next_rewards.equals(r6.next_rewards) == false) goto L37;
        if (Internal.equals(this.is_new_season, r6.is_new_season) == false) goto L37;
        if (Internal.equals(this.season_num, r6.season_num) == false) goto L37;
        if (Internal.equals(this.next_lv, r6.next_lv) == false) goto L37;
        if (Internal.equals(this.remain_interval, r6.remain_interval) == false) goto L37;
        if (Internal.equals(this.season_start, r6.season_start) == false) goto L37;
        if (Internal.equals(this.season_end, r6.season_end) == false) goto L37;
        if (Internal.equals(this.max_star, r6.max_star) == false) goto L37;
        if (Internal.equals(this.is_max_lv, r6.is_max_lv) == false) goto L37;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L53;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        UserInfo r6 = this.anchor;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        StageLv r9 = this.info;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.rank;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this.next_rewards.hashCode()) * 37;
        Boolean r15 = this.is_new_season;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.season_num;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        StageLv r21 = this.next_lv;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.remain_interval;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.season_start;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.season_end;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Long r33 = this.max_star;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Boolean r36 = this.is_max_lv;
        if (r36 == null) goto L51;
        r3 = r36.hashCode();
    L51:
        int r37 = r35 + r3;
        this.hashCode = r37;
        return r37;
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
    L53:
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
        r0.anchor = this.anchor;
        r0.info = this.info;
        r0.rank = this.rank.longValue();
        r0.next_rewards = Internal.copyOf(this.next_rewards);
        r0.is_new_season = this.is_new_season.booleanValue();
        r0.season_num = this.season_num.longValue();
        r0.next_lv = this.next_lv;
        r0.remain_interval = this.remain_interval.longValue();
        r0.season_start = this.season_start.longValue();
        r0.season_end = this.season_end.longValue();
        r0.max_star = this.max_star.longValue();
        r0.is_max_lv = this.is_max_lv.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
