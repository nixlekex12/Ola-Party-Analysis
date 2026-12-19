package net.ihago.room.srv.teamupmatch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UpdateTeamNotify extends AndroidMessage<UpdateTeamNotify, Builder> {
    public static final ProtoAdapter<UpdateTeamNotify> ADAPTER = null;
    public static final Parcelable.Creator<UpdateTeamNotify> CREATOR = null;
    public static final Long DEFAULT_FROM_UID = null;
    public static final Long DEFAULT_TIMESTAMP = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long from_uid;

    @WireField(adapter = "net.ihago.room.srv.teamupmatch.Team#ADAPTER", tag = 2)
    public final Team team;

    @WireField(adapter = "net.ihago.room.srv.teamupmatch.Team#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<Team> team_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 20)
    public final Long timestamp;

    public static final class Builder extends Message.Builder<UpdateTeamNotify, Builder> {
        public long from_uid;
        public Team team;
        public List<Team> team_list;
        public long timestamp;

        public Builder() {
            this.team_list = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UpdateTeamNotify build() {
            return new UpdateTeamNotify(Long.valueOf(this.from_uid), this.team, this.team_list, Long.valueOf(this.timestamp), super.buildUnknownFields());
        }

        public Builder from_uid(Long r3) {
            this.from_uid = r3.longValue();
            return this;
        }

        public Builder team(Team r1) {
            this.team = r1;
            return this;
        }

        public Builder team_list(List<Team> r1) {
            Internal.checkElementsNotNull(r1);
            this.team_list = r1;
            return this;
        }

        public Builder timestamp(Long r3) {
            this.timestamp = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<UpdateTeamNotify> r0 = ProtoAdapter.newMessageAdapter(UpdateTeamNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_FROM_UID = 0L;
        DEFAULT_TIMESTAMP = 0L;
    }

    public UpdateTeamNotify(Long r7, Team r8, List<Team> r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public UpdateTeamNotify(Long r2, Team r3, List<Team> r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.from_uid = r2;
        this.team = r3;
        this.team_list = Internal.immutableCopyOf("team_list", r4);
        this.timestamp = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UpdateTeamNotify) == true) goto L8;
        return false;
    L8:
        UpdateTeamNotify r6 = (UpdateTeamNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.from_uid, r6.from_uid) == false) goto L19;
        if (Internal.equals(this.team, r6.team) == false) goto L19;
        if (this.team_list.equals(r6.team_list) == false) goto L19;
        if (Internal.equals(this.timestamp, r6.timestamp) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.from_uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Team r6 = this.team;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.team_list.hashCode()) * 37;
        Long r9 = this.timestamp;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.from_uid = this.from_uid.longValue();
        r0.team = this.team;
        r0.team_list = Internal.copyOf(this.team_list);
        r0.timestamp = this.timestamp.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
