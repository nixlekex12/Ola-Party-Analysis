package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import net.ihago.money.api.reward.Reward;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RankRewardConf extends AndroidMessage<RankRewardConf, Builder> {
    public static final ProtoAdapter<RankRewardConf> ADAPTER = null;
    public static final Parcelable.Creator<RankRewardConf> CREATOR = null;
    public static final Integer DEFAULT_MAX_RANK = null;
    public static final Integer DEFAULT_MIN_MEMBER_LV = null;
    public static final Integer DEFAULT_MIN_RANK = null;
    public static final Integer DEFAULT_MIN_SCORE = null;
    public static final Integer DEFAULT_RANK = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer max_rank;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer min_member_lv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer min_rank;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer min_score;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer rank;

    @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<Reward> rewards;

    public static final class Builder extends Message.Builder<RankRewardConf, Builder> {
        public int max_rank;
        public int min_member_lv;
        public int min_rank;
        public int min_score;
        public int rank;
        public List<Reward> rewards;

        public Builder() {
            this.rewards = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RankRewardConf build() {
            return new RankRewardConf(Integer.valueOf(this.rank), this.rewards, Integer.valueOf(this.min_score), Integer.valueOf(this.max_rank), Integer.valueOf(this.min_rank), Integer.valueOf(this.min_member_lv), super.buildUnknownFields());
        }

        public Builder max_rank(Integer r1) {
            this.max_rank = r1.intValue();
            return this;
        }

        public Builder min_member_lv(Integer r1) {
            this.min_member_lv = r1.intValue();
            return this;
        }

        public Builder min_rank(Integer r1) {
            this.min_rank = r1.intValue();
            return this;
        }

        public Builder min_score(Integer r1) {
            this.min_score = r1.intValue();
            return this;
        }

        public Builder rank(Integer r1) {
            this.rank = r1.intValue();
            return this;
        }

        public Builder rewards(List<Reward> r1) {
            Internal.checkElementsNotNull(r1);
            this.rewards = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RankRewardConf> r0 = ProtoAdapter.newMessageAdapter(RankRewardConf.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RANK = 0;
        DEFAULT_MIN_SCORE = 0;
        DEFAULT_MAX_RANK = 0;
        DEFAULT_MIN_RANK = 0;
        DEFAULT_MIN_MEMBER_LV = 0;
    }

    public RankRewardConf(Integer r9, List<Reward> r10, Integer r11, Integer r12, Integer r13, Integer r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public RankRewardConf(Integer r2, List<Reward> r3, Integer r4, Integer r5, Integer r6, Integer r7, ByteString r8) {
        super(ADAPTER, r8);
        this.rank = r2;
        this.rewards = Internal.immutableCopyOf("rewards", r3);
        this.min_score = r4;
        this.max_rank = r5;
        this.min_rank = r6;
        this.min_member_lv = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RankRewardConf) == true) goto L8;
        return false;
    L8:
        RankRewardConf r6 = (RankRewardConf) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.rank, r6.rank) == false) goto L23;
        if (this.rewards.equals(r6.rewards) == false) goto L23;
        if (Internal.equals(this.min_score, r6.min_score) == false) goto L23;
        if (Internal.equals(this.max_rank, r6.max_rank) == false) goto L23;
        if (Internal.equals(this.min_rank, r6.min_rank) == false) goto L23;
        if (Internal.equals(this.min_member_lv, r6.min_member_lv) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.rank;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.rewards.hashCode()) * 37;
        Integer r6 = this.min_score;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.max_rank;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.min_rank;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.min_member_lv;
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
        r0.rank = this.rank.intValue();
        r0.rewards = Internal.copyOf(this.rewards);
        r0.min_score = this.min_score.intValue();
        r0.max_rank = this.max_rank.intValue();
        r0.min_rank = this.min_rank.intValue();
        r0.min_member_lv = this.min_member_lv.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
