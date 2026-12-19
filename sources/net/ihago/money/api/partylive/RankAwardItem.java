package net.ihago.money.api.partylive;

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
public final class RankAwardItem extends AndroidMessage<RankAwardItem, Builder> {
    public static final ProtoAdapter<RankAwardItem> ADAPTER = null;
    public static final Parcelable.Creator<RankAwardItem> CREATOR = null;
    public static final Long DEFAULT_FROM = null;
    public static final Long DEFAULT_SCORE_LIMIT = null;
    public static final Long DEFAULT_SUB_CONTRI_LIMIT = null;
    public static final Long DEFAULT_TO = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long from;

    @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<Reward> rewards;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long score_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long sub_contri_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long to;

    public static final class Builder extends Message.Builder<RankAwardItem, Builder> {
        public long from;
        public List<Reward> rewards;
        public long score_limit;
        public long sub_contri_limit;
        public long to;

        public Builder() {
            this.rewards = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RankAwardItem build() {
            return new RankAwardItem(Long.valueOf(this.from), Long.valueOf(this.to), Long.valueOf(this.score_limit), this.rewards, Long.valueOf(this.sub_contri_limit), super.buildUnknownFields());
        }

        public Builder from(Long r3) {
            this.from = r3.longValue();
            return this;
        }

        public Builder rewards(List<Reward> r1) {
            Internal.checkElementsNotNull(r1);
            this.rewards = r1;
            return this;
        }

        public Builder score_limit(Long r3) {
            this.score_limit = r3.longValue();
            return this;
        }

        public Builder sub_contri_limit(Long r3) {
            this.sub_contri_limit = r3.longValue();
            return this;
        }

        public Builder to(Long r3) {
            this.to = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<RankAwardItem> r0 = ProtoAdapter.newMessageAdapter(RankAwardItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_FROM = 0L;
        DEFAULT_TO = 0L;
        DEFAULT_SCORE_LIMIT = 0L;
        DEFAULT_SUB_CONTRI_LIMIT = 0L;
    }

    public RankAwardItem(Long r8, Long r9, Long r10, List<Reward> r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public RankAwardItem(Long r2, Long r3, Long r4, List<Reward> r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.from = r2;
        this.to = r3;
        this.score_limit = r4;
        this.rewards = Internal.immutableCopyOf("rewards", r5);
        this.sub_contri_limit = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RankAwardItem) == true) goto L8;
        return false;
    L8:
        RankAwardItem r6 = (RankAwardItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.from, r6.from) == false) goto L21;
        if (Internal.equals(this.to, r6.to) == false) goto L21;
        if (Internal.equals(this.score_limit, r6.score_limit) == false) goto L21;
        if (this.rewards.equals(r6.rewards) == false) goto L21;
        if (Internal.equals(this.sub_contri_limit, r6.sub_contri_limit) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.from;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.to;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.score_limit;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.rewards.hashCode()) * 37;
        Long r12 = this.sub_contri_limit;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.from = this.from.longValue();
        r0.to = this.to.longValue();
        r0.score_limit = this.score_limit.longValue();
        r0.rewards = Internal.copyOf(this.rewards);
        r0.sub_contri_limit = this.sub_contri_limit.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
