package net.ihago.money.api.fleettask;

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
public final class MissionReward extends AndroidMessage<MissionReward, Builder> {
    public static final ProtoAdapter<MissionReward> ADAPTER = null;
    public static final Parcelable.Creator<MissionReward> CREATOR = null;
    public static final Long DEFAULT_FLEET_LEVEL = null;
    public static final Long DEFAULT_FLEET_SCORE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long fleet_level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long fleet_score;

    @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<Reward> reward;

    public static final class Builder extends Message.Builder<MissionReward, Builder> {
        public long fleet_level;
        public long fleet_score;
        public List<Reward> reward;

        public Builder() {
            this.reward = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MissionReward build() {
            return new MissionReward(Long.valueOf(this.fleet_level), Long.valueOf(this.fleet_score), this.reward, super.buildUnknownFields());
        }

        public Builder fleet_level(Long r3) {
            this.fleet_level = r3.longValue();
            return this;
        }

        public Builder fleet_score(Long r3) {
            this.fleet_score = r3.longValue();
            return this;
        }

        public Builder reward(List<Reward> r1) {
            Internal.checkElementsNotNull(r1);
            this.reward = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<MissionReward> r0 = ProtoAdapter.newMessageAdapter(MissionReward.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_FLEET_LEVEL = 0L;
        DEFAULT_FLEET_SCORE = 0L;
    }

    public MissionReward(Long r2, Long r3, List<Reward> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public MissionReward(Long r2, Long r3, List<Reward> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.fleet_level = r2;
        this.fleet_score = r3;
        this.reward = Internal.immutableCopyOf("reward", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MissionReward) == true) goto L8;
        return false;
    L8:
        MissionReward r6 = (MissionReward) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.fleet_level, r6.fleet_level) == false) goto L17;
        if (Internal.equals(this.fleet_score, r6.fleet_score) == false) goto L17;
        if (this.reward.equals(r6.reward) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.fleet_level;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.fleet_score;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.reward.hashCode();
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
        r0.fleet_level = this.fleet_level.longValue();
        r0.fleet_score = this.fleet_score.longValue();
        r0.reward = Internal.copyOf(this.reward);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
