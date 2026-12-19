package net.ihago.room.srv.teamupmatch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetRecommendTeamRes extends AndroidMessage<GetRecommendTeamRes, Builder> {
    public static final ProtoAdapter<GetRecommendTeamRes> ADAPTER = null;
    public static final Parcelable.Creator<GetRecommendTeamRes> CREATOR = null;
    public static final Integer DEFAULT_TEAM_ROOMS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.room.srv.teamupmatch.Team#ADAPTER", tag = 10)
    public final Team team;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer team_rooms;

    public static final class Builder extends Message.Builder<GetRecommendTeamRes, Builder> {
        public Result result;
        public Team team;
        public int team_rooms;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRecommendTeamRes build() {
            return new GetRecommendTeamRes(this.result, this.team, Integer.valueOf(this.team_rooms), super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder team(Team r1) {
            this.team = r1;
            return this;
        }

        public Builder team_rooms(Integer r1) {
            this.team_rooms = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetRecommendTeamRes> r0 = ProtoAdapter.newMessageAdapter(GetRecommendTeamRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TEAM_ROOMS = 0;
    }

    public GetRecommendTeamRes(Result r2, Team r3, Integer r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetRecommendTeamRes(Result r2, Team r3, Integer r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.team = r3;
        this.team_rooms = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRecommendTeamRes) == true) goto L8;
        return false;
    L8:
        GetRecommendTeamRes r6 = (GetRecommendTeamRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.team, r6.team) == false) goto L17;
        if (Internal.equals(this.team_rooms, r6.team_rooms) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Team r6 = this.team;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.team_rooms;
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
        r0.result = this.result;
        r0.team = this.team;
        r0.team_rooms = this.team_rooms.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
