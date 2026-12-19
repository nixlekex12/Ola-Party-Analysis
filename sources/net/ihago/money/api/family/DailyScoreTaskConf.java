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
public final class DailyScoreTaskConf extends AndroidMessage<DailyScoreTaskConf, Builder> {
    public static final ProtoAdapter<DailyScoreTaskConf> ADAPTER = null;
    public static final Parcelable.Creator<DailyScoreTaskConf> CREATOR = null;
    public static final Integer DEFAULT_ID = null;
    public static final Long DEFAULT_SCORE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer id;

    @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<Reward> rewards;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long score;

    public static final class Builder extends Message.Builder<DailyScoreTaskConf, Builder> {
        public int id;
        public List<Reward> rewards;
        public long score;

        public Builder() {
            this.rewards = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public DailyScoreTaskConf build() {
            return new DailyScoreTaskConf(Integer.valueOf(this.id), Long.valueOf(this.score), this.rewards, super.buildUnknownFields());
        }

        public Builder id(Integer r1) {
            this.id = r1.intValue();
            return this;
        }

        public Builder rewards(List<Reward> r1) {
            Internal.checkElementsNotNull(r1);
            this.rewards = r1;
            return this;
        }

        public Builder score(Long r3) {
            this.score = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<DailyScoreTaskConf> r0 = ProtoAdapter.newMessageAdapter(DailyScoreTaskConf.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0;
        DEFAULT_SCORE = 0L;
    }

    public DailyScoreTaskConf(Integer r2, Long r3, List<Reward> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public DailyScoreTaskConf(Integer r2, Long r3, List<Reward> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.id = r2;
        this.score = r3;
        this.rewards = Internal.immutableCopyOf("rewards", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof DailyScoreTaskConf) == true) goto L8;
        return false;
    L8:
        DailyScoreTaskConf r6 = (DailyScoreTaskConf) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L17;
        if (Internal.equals(this.score, r6.score) == false) goto L17;
        if (this.rewards.equals(r6.rewards) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.score;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.rewards.hashCode();
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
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
        r0.score = this.score.longValue();
        r0.rewards = Internal.copyOf(this.rewards);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
