package net.ihago.interact.api.room;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class JoinTeamReq extends AndroidMessage<JoinTeamReq, Builder> {
    public static final ProtoAdapter<JoinTeamReq> ADAPTER = null;
    public static final Parcelable.Creator<JoinTeamReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_GID = "";
    public static final TeamType DEFAULT_TEAM = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _team_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String gid;

    @WireField(adapter = "net.ihago.interact.api.room.TeamType#ADAPTER", tag = 4)
    public final TeamType team;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long uid;

    public static final class Builder extends Message.Builder<JoinTeamReq, Builder> {
        private int _team_value;
        public String cid;
        public String gid;
        public TeamType team;
        public long uid;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._team_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public JoinTeamReq build() {
            return new JoinTeamReq(this.cid, Long.valueOf(this.uid), this.gid, this.team, this._team_value, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }

        public Builder team(TeamType r2) {
            this.team = r2;
            if (r2 == TeamType.UNRECOGNIZED) goto L5;
            this._team_value = r2.getValue();
        L5:
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<JoinTeamReq> r0 = ProtoAdapter.newMessageAdapter(JoinTeamReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_TEAM = TeamType.TeamTypeNone;
    }

    public JoinTeamReq(String r8, Long r9, String r10, TeamType r11, int r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public JoinTeamReq(String r2, Long r3, String r4, TeamType r5, int r6, ByteString r7) {
        super(ADAPTER, r7);
        DEFAULT_TEAM.getValue();
        this.cid = r2;
        this.uid = r3;
        this.gid = r4;
        this.team = r5;
        this._team_value = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof JoinTeamReq) == true) goto L8;
        return false;
    L8:
        JoinTeamReq r6 = (JoinTeamReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L21;
        if (Internal.equals(this.uid, r6.uid) == false) goto L21;
        if (Internal.equals(this.gid, r6.gid) == false) goto L21;
        if (Internal.equals(this.team, r6.team) == false) goto L21;
        if (Internal.equals(Integer.valueOf(this._team_value), Integer.valueOf(r6._team_value)) == false) goto L21;
        return true;
    }

    public final int getTeamValue() {
        return this._team_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.gid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        TeamType r12 = this.team;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = ((r11 + r3) * 37) + this._team_value;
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
        r0.cid = this.cid;
        r0.uid = this.uid.longValue();
        r0.gid = this.gid;
        r0.team = this.team;
        Builder.access$002(r0, this._team_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
