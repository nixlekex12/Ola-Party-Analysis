package net.ihago.room.srv.teamupmatch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetTeamUpRoomStatusRes extends AndroidMessage<GetTeamUpRoomStatusRes, Builder> {
    public static final ProtoAdapter<GetTeamUpRoomStatusRes> ADAPTER = null;
    public static final Parcelable.Creator<GetTeamUpRoomStatusRes> CREATOR = null;
    public static final Integer DEFAULT_ROOM_STATUS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer room_status;

    public static final class Builder extends Message.Builder<GetTeamUpRoomStatusRes, Builder> {
        public Result result;
        public int room_status;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetTeamUpRoomStatusRes build() {
            return new GetTeamUpRoomStatusRes(this.result, Integer.valueOf(this.room_status), super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder room_status(Integer r1) {
            this.room_status = r1.intValue();
            return this;
        }
    }

    public static final enum TeamUpRoomStatus extends Enum<TeamUpRoomStatus> implements WireEnum {
        private static final /* synthetic */ TeamUpRoomStatus[] $VALUES = null;
        public static final ProtoAdapter<TeamUpRoomStatus> ADAPTER = null;
        public static final TeamUpRoomStatus TEAM_UP_ROOM_CREATED = null;
        public static final TeamUpRoomStatus TEAM_UP_ROOM_ENDED = null;
        public static final TeamUpRoomStatus TEAM_UP_ROOM_INVALID = null;
        public static final TeamUpRoomStatus TEAM_UP_ROOM_NONE = null;
        public static final TeamUpRoomStatus TEAM_UP_ROOM_NOT_EXIST = null;
        public static final TeamUpRoomStatus TEAM_UP_ROOM_STARTED = null;
        public static final TeamUpRoomStatus UNRECOGNIZED = null;
        private final int value;

        static {
            TeamUpRoomStatus r0 = new TeamUpRoomStatus("TEAM_UP_ROOM_NONE", 0, 0);
            TEAM_UP_ROOM_NONE = r0;
            TeamUpRoomStatus r1 = new TeamUpRoomStatus("TEAM_UP_ROOM_CREATED", 1, 1);
            TEAM_UP_ROOM_CREATED = r1;
            TeamUpRoomStatus r3 = new TeamUpRoomStatus("TEAM_UP_ROOM_STARTED", 2, 2);
            TEAM_UP_ROOM_STARTED = r3;
            TeamUpRoomStatus r5 = new TeamUpRoomStatus("TEAM_UP_ROOM_ENDED", 3, 3);
            TEAM_UP_ROOM_ENDED = r5;
            TeamUpRoomStatus r7 = new TeamUpRoomStatus("TEAM_UP_ROOM_NOT_EXIST", 4, 4);
            TEAM_UP_ROOM_NOT_EXIST = r7;
            TeamUpRoomStatus r9 = new TeamUpRoomStatus("TEAM_UP_ROOM_INVALID", 5, 5);
            TEAM_UP_ROOM_INVALID = r9;
            TeamUpRoomStatus r11 = new TeamUpRoomStatus("UNRECOGNIZED", 6, -1);
            UNRECOGNIZED = r11;
            $VALUES = new TeamUpRoomStatus[]{r0, r1, r3, r5, r7, r9, r11};
            ADAPTER = ProtoAdapter.newEnumAdapter(TeamUpRoomStatus.class);
        }

        private TeamUpRoomStatus(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static TeamUpRoomStatus fromValue(int r1) {
            if (r1 == 0) goto L26;
            if (r1 == 1) goto L24;
            if (r1 == 2) goto L22;
            if (r1 == 3) goto L20;
            if (r1 == 4) goto L18;
            if (r1 == 5) goto L16;
            return UNRECOGNIZED;
        L16:
            return TEAM_UP_ROOM_INVALID;
        L18:
            return TEAM_UP_ROOM_NOT_EXIST;
        L20:
            return TEAM_UP_ROOM_ENDED;
        L22:
            return TEAM_UP_ROOM_STARTED;
        L24:
            return TEAM_UP_ROOM_CREATED;
        L26:
            return TEAM_UP_ROOM_NONE;
        }

        public static TeamUpRoomStatus valueOf(String r1) {
            return (TeamUpRoomStatus) Enum.valueOf(TeamUpRoomStatus.class, r1);
        }

        public static TeamUpRoomStatus[] values() {
            return (TeamUpRoomStatus[]) $VALUES.clone();
        }

        @Override // com.squareup.wire.WireEnum
        public int getValue() {
            return this.value;
        }
    }

    static {
        ProtoAdapter<GetTeamUpRoomStatusRes> r0 = ProtoAdapter.newMessageAdapter(GetTeamUpRoomStatusRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ROOM_STATUS = 0;
    }

    public GetTeamUpRoomStatusRes(Result r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetTeamUpRoomStatusRes(Result r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.room_status = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetTeamUpRoomStatusRes) == true) goto L8;
        return false;
    L8:
        GetTeamUpRoomStatusRes r6 = (GetTeamUpRoomStatusRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (Internal.equals(this.room_status, r6.room_status) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.room_status;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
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
        r0.result = this.result;
        r0.room_status = this.room_status.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
