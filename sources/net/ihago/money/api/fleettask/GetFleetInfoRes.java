package net.ihago.money.api.fleettask;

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
public final class GetFleetInfoRes extends AndroidMessage<GetFleetInfoRes, Builder> {
    public static final ProtoAdapter<GetFleetInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetFleetInfoRes> CREATOR = null;
    public static final Long DEFAULT_FLEET_LEVEL = null;
    public static final Long DEFAULT_FLEET_SCORE = null;
    public static final Long DEFAULT_SEQUENCE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long fleet_level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long fleet_score;

    @WireField(adapter = "net.ihago.money.api.fleettask.FleetMember#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<FleetMember> members;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 15)
    public final List<Long> mission_score;

    @WireField(adapter = "net.ihago.money.api.fleettask.FleetMission#ADAPTER", label = WireField.Label.REPEATED, tag = 14)
    public final List<FleetMission> missions;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.money.api.fleettask.MissionReward#ADAPTER", label = WireField.Label.REPEATED, tag = 13)
    public final List<MissionReward> rewards;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long sequence;

    public static final class Builder extends Message.Builder<GetFleetInfoRes, Builder> {
        public long fleet_level;
        public long fleet_score;
        public List<FleetMember> members;
        public List<Long> mission_score;
        public List<FleetMission> missions;
        public Result result;
        public List<MissionReward> rewards;
        public long sequence;

        public Builder() {
            this.members = Internal.newMutableList();
            this.rewards = Internal.newMutableList();
            this.missions = Internal.newMutableList();
            this.mission_score = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetFleetInfoRes build() {
            return new GetFleetInfoRes(this.result, Long.valueOf(this.sequence), this.members, Long.valueOf(this.fleet_level), Long.valueOf(this.fleet_score), this.rewards, this.missions, this.mission_score, super.buildUnknownFields());
        }

        public Builder fleet_level(Long r3) {
            this.fleet_level = r3.longValue();
            return this;
        }

        public Builder fleet_score(Long r3) {
            this.fleet_score = r3.longValue();
            return this;
        }

        public Builder members(List<FleetMember> r1) {
            Internal.checkElementsNotNull(r1);
            this.members = r1;
            return this;
        }

        public Builder mission_score(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.mission_score = r1;
            return this;
        }

        public Builder missions(List<FleetMission> r1) {
            Internal.checkElementsNotNull(r1);
            this.missions = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder rewards(List<MissionReward> r1) {
            Internal.checkElementsNotNull(r1);
            this.rewards = r1;
            return this;
        }

        public Builder sequence(Long r3) {
            this.sequence = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetFleetInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetFleetInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQUENCE = 0L;
        DEFAULT_FLEET_LEVEL = 0L;
        DEFAULT_FLEET_SCORE = 0L;
    }

    public GetFleetInfoRes(Result r11, Long r12, List<FleetMember> r13, Long r14, Long r15, List<MissionReward> r16, List<FleetMission> r17, List<Long> r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public GetFleetInfoRes(Result r2, Long r3, List<FleetMember> r4, Long r5, Long r6, List<MissionReward> r7, List<FleetMission> r8, List<Long> r9, ByteString r10) {
        super(ADAPTER, r10);
        this.result = r2;
        this.sequence = r3;
        this.members = Internal.immutableCopyOf("members", r4);
        this.fleet_level = r5;
        this.fleet_score = r6;
        this.rewards = Internal.immutableCopyOf("rewards", r7);
        this.missions = Internal.immutableCopyOf("missions", r8);
        this.mission_score = Internal.immutableCopyOf("mission_score", r9);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetFleetInfoRes) == true) goto L8;
        return false;
    L8:
        GetFleetInfoRes r6 = (GetFleetInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L27;
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L27;
        if (this.members.equals(r6.members) == false) goto L27;
        if (Internal.equals(this.fleet_level, r6.fleet_level) == false) goto L27;
        if (Internal.equals(this.fleet_score, r6.fleet_score) == false) goto L27;
        if (this.rewards.equals(r6.rewards) == false) goto L27;
        if (this.missions.equals(r6.missions) == false) goto L27;
        if (this.mission_score.equals(r6.mission_score) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.sequence;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.members.hashCode()) * 37;
        Long r9 = this.fleet_level;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.fleet_score;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = ((((((r11 + r3) * 37) + this.rewards.hashCode()) * 37) + this.missions.hashCode()) * 37) + this.mission_score.hashCode();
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
        r0.result = this.result;
        r0.sequence = this.sequence.longValue();
        r0.members = Internal.copyOf(this.members);
        r0.fleet_level = this.fleet_level.longValue();
        r0.fleet_score = this.fleet_score.longValue();
        r0.rewards = Internal.copyOf(this.rewards);
        r0.missions = Internal.copyOf(this.missions);
        r0.mission_score = Internal.copyOf(this.mission_score);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
