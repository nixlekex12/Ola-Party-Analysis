package net.ihago.channel.srv.teamBattle;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class TeamListUpdate extends AndroidMessage<TeamListUpdate, Builder> {
    public static final ProtoAdapter<TeamListUpdate> ADAPTER = null;
    public static final Parcelable.Creator<TeamListUpdate> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final UpdateType DEFAULT_UPDATETYPE = null;
    public static final UpdateTypeV2 DEFAULT_UPDATETYPEV2 = null;
    public static final Integer DEFAULT_VERSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _updateTypeV2_value;
    private int _updateType_value;

    @WireField(adapter = "net.ihago.channel.srv.teamBattle.ChallengeInfo#ADAPTER", tag = 4)
    public final ChallengeInfo challengeInfo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "net.ihago.channel.srv.teamBattle.TeamInfo#ADAPTER", tag = 5)
    public final TeamInfo teamInfo;

    @WireField(adapter = "net.ihago.channel.srv.teamBattle.UpdateType#ADAPTER", tag = 2)
    public final UpdateType updateType;

    @WireField(adapter = "net.ihago.channel.srv.teamBattle.UpdateTypeV2#ADAPTER", tag = 3)
    public final UpdateTypeV2 updateTypeV2;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer version;

    public static final class Builder extends Message.Builder<TeamListUpdate, Builder> {
        private int _updateTypeV2_value;
        private int _updateType_value;
        public ChallengeInfo challengeInfo;
        public String cid;
        public TeamInfo teamInfo;
        public UpdateType updateType;
        public UpdateTypeV2 updateTypeV2;
        public int version;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._updateType_value = r1;
            return r1;
        }

        static /* synthetic */ int access$102(Builder r0, int r1) {
            r0._updateTypeV2_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TeamListUpdate build() {
            return new TeamListUpdate(this.cid, this.updateType, this._updateType_value, this.updateTypeV2, this._updateTypeV2_value, this.challengeInfo, this.teamInfo, Integer.valueOf(this.version), super.buildUnknownFields());
        }

        public Builder challengeInfo(ChallengeInfo r1) {
            this.challengeInfo = r1;
            return this;
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder teamInfo(TeamInfo r1) {
            this.teamInfo = r1;
            return this;
        }

        public Builder updateType(UpdateType r2) {
            this.updateType = r2;
            if (r2 == UpdateType.UNRECOGNIZED) goto L5;
            this._updateType_value = r2.getValue();
        L5:
            return this;
        }

        public Builder updateTypeV2(UpdateTypeV2 r2) {
            this.updateTypeV2 = r2;
            if (r2 == UpdateTypeV2.UNRECOGNIZED) goto L5;
            this._updateTypeV2_value = r2.getValue();
        L5:
            return this;
        }

        public Builder version(Integer r1) {
            this.version = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<TeamListUpdate> r0 = ProtoAdapter.newMessageAdapter(TeamListUpdate.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UPDATETYPE = UpdateType.ChallengeUpdating;
        DEFAULT_UPDATETYPEV2 = UpdateTypeV2.ChallengeUpdatingV2;
        DEFAULT_VERSION = 0;
    }

    public TeamListUpdate(String r11, UpdateType r12, int r13, UpdateTypeV2 r14, int r15, ChallengeInfo r16, TeamInfo r17, Integer r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public TeamListUpdate(String r2, UpdateType r3, int r4, UpdateTypeV2 r5, int r6, ChallengeInfo r7, TeamInfo r8, Integer r9, ByteString r10) {
        super(ADAPTER, r10);
        this._updateType_value = DEFAULT_UPDATETYPE.getValue();
        DEFAULT_UPDATETYPEV2.getValue();
        this.cid = r2;
        this.updateType = r3;
        this._updateType_value = r4;
        this.updateTypeV2 = r5;
        this._updateTypeV2_value = r6;
        this.challengeInfo = r7;
        this.teamInfo = r8;
        this.version = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TeamListUpdate) == true) goto L8;
        return false;
    L8:
        TeamListUpdate r6 = (TeamListUpdate) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L27;
        if (Internal.equals(this.updateType, r6.updateType) == false) goto L27;
        if (Internal.equals(Integer.valueOf(this._updateType_value), Integer.valueOf(r6._updateType_value)) == false) goto L27;
        if (Internal.equals(this.updateTypeV2, r6.updateTypeV2) == false) goto L27;
        if (Internal.equals(Integer.valueOf(this._updateTypeV2_value), Integer.valueOf(r6._updateTypeV2_value)) == false) goto L27;
        if (Internal.equals(this.challengeInfo, r6.challengeInfo) == false) goto L27;
        if (Internal.equals(this.teamInfo, r6.teamInfo) == false) goto L27;
        if (Internal.equals(this.version, r6.version) == false) goto L27;
        return true;
    }

    public final int getUpdateTypeV2Value() {
        return this._updateTypeV2_value;
    }

    public final int getUpdateTypeValue() {
        return this._updateType_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        UpdateType r6 = this.updateType;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._updateType_value) * 37;
        UpdateTypeV2 r9 = this.updateTypeV2;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this._updateTypeV2_value) * 37;
        ChallengeInfo r12 = this.challengeInfo;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        TeamInfo r15 = this.teamInfo;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.version;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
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
    L29:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.cid = this.cid;
        r0.updateType = this.updateType;
        Builder.access$002(r0, this._updateType_value);
        r0.updateTypeV2 = this.updateTypeV2;
        Builder.access$102(r0, this._updateTypeV2_value);
        r0.challengeInfo = this.challengeInfo;
        r0.teamInfo = this.teamInfo;
        r0.version = this.version.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
