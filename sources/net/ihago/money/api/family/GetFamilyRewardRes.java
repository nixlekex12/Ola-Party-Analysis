package net.ihago.money.api.family;

import android.os.Parcelable;
import biz.CInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetFamilyRewardRes extends AndroidMessage<GetFamilyRewardRes, Builder> {
    public static final ProtoAdapter<GetFamilyRewardRes> ADAPTER = null;
    public static final Parcelable.Creator<GetFamilyRewardRes> CREATOR = null;
    public static final Boolean DEFAULT_IS_JOIN = null;
    public static final Long DEFAULT_LV = null;
    public static final Boolean DEFAULT_NEW_VERSION = null;
    public static final Long DEFAULT_RANK = null;
    public static final Long DEFAULT_SCORE = null;
    public static final Long DEFAULT_SUB_LV = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.CInfo#ADAPTER", tag = 10)
    public final CInfo cinfo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public final Boolean is_join;

    @WireField(adapter = "net.ihago.money.api.family.FamilyLevelReward#ADAPTER", label = WireField.Label.REPEATED, tag = 20)
    public final List<FamilyLevelReward> level_rewards;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long lv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public final Boolean new_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 16)
    public final Long rank;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long score;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long sub_lv;

    public static final class Builder extends Message.Builder<GetFamilyRewardRes, Builder> {
        public CInfo cinfo;
        public boolean is_join;
        public List<FamilyLevelReward> level_rewards;
        public long lv;
        public boolean new_version;
        public long rank;
        public Result result;
        public long score;
        public long sub_lv;

        public Builder() {
            this.level_rewards = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetFamilyRewardRes build() {
            return new GetFamilyRewardRes(this.result, Boolean.valueOf(this.is_join), Boolean.valueOf(this.new_version), this.cinfo, Long.valueOf(this.lv), Long.valueOf(this.sub_lv), Long.valueOf(this.score), Long.valueOf(this.rank), this.level_rewards, super.buildUnknownFields());
        }

        public Builder cinfo(CInfo r1) {
            this.cinfo = r1;
            return this;
        }

        public Builder is_join(Boolean r1) {
            this.is_join = r1.booleanValue();
            return this;
        }

        public Builder level_rewards(List<FamilyLevelReward> r1) {
            Internal.checkElementsNotNull(r1);
            this.level_rewards = r1;
            return this;
        }

        public Builder lv(Long r3) {
            this.lv = r3.longValue();
            return this;
        }

        public Builder new_version(Boolean r1) {
            this.new_version = r1.booleanValue();
            return this;
        }

        public Builder rank(Long r3) {
            this.rank = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder score(Long r3) {
            this.score = r3.longValue();
            return this;
        }

        public Builder sub_lv(Long r3) {
            this.sub_lv = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetFamilyRewardRes> r0 = ProtoAdapter.newMessageAdapter(GetFamilyRewardRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_IS_JOIN = r1;
        DEFAULT_NEW_VERSION = r1;
        DEFAULT_LV = 0L;
        DEFAULT_SUB_LV = 0L;
        DEFAULT_SCORE = 0L;
        DEFAULT_RANK = 0L;
    }

    public GetFamilyRewardRes(Result r12, Boolean r13, Boolean r14, CInfo r15, Long r16, Long r17, Long r18, Long r19, List<FamilyLevelReward> r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public GetFamilyRewardRes(Result r2, Boolean r3, Boolean r4, CInfo r5, Long r6, Long r7, Long r8, Long r9, List<FamilyLevelReward> r10, ByteString r11) {
        super(ADAPTER, r11);
        this.result = r2;
        this.is_join = r3;
        this.new_version = r4;
        this.cinfo = r5;
        this.lv = r6;
        this.sub_lv = r7;
        this.score = r8;
        this.rank = r9;
        this.level_rewards = Internal.immutableCopyOf("level_rewards", r10);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetFamilyRewardRes) == true) goto L8;
        return false;
    L8:
        GetFamilyRewardRes r6 = (GetFamilyRewardRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L29;
        if (Internal.equals(this.is_join, r6.is_join) == false) goto L29;
        if (Internal.equals(this.new_version, r6.new_version) == false) goto L29;
        if (Internal.equals(this.cinfo, r6.cinfo) == false) goto L29;
        if (Internal.equals(this.lv, r6.lv) == false) goto L29;
        if (Internal.equals(this.sub_lv, r6.sub_lv) == false) goto L29;
        if (Internal.equals(this.score, r6.score) == false) goto L29;
        if (Internal.equals(this.rank, r6.rank) == false) goto L29;
        if (this.level_rewards.equals(r6.level_rewards) == false) goto L29;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.is_join;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.new_version;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        CInfo r12 = this.cinfo;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.lv;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.sub_lv;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.score;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.rank;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = ((r23 + r3) * 37) + this.level_rewards.hashCode();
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
        r0.result = this.result;
        r0.is_join = this.is_join.booleanValue();
        r0.new_version = this.new_version.booleanValue();
        r0.cinfo = this.cinfo;
        r0.lv = this.lv.longValue();
        r0.sub_lv = this.sub_lv.longValue();
        r0.score = this.score.longValue();
        r0.rank = this.rank.longValue();
        r0.level_rewards = Internal.copyOf(this.level_rewards);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
