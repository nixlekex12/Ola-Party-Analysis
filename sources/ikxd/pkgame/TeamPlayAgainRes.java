package ikxd.pkgame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class TeamPlayAgainRes extends AndroidMessage<TeamPlayAgainRes, Builder> {
    public static final ProtoAdapter<TeamPlayAgainRes> ADAPTER = null;
    public static final Parcelable.Creator<TeamPlayAgainRes> CREATOR = null;
    public static final Boolean DEFAULT_CAN_PLAY = null;
    public static final String DEFAULT_GAME_ID = "";
    public static final Long DEFAULT_HEARTBEAT_INTERVAL_SECONDS = null;
    public static final Integer DEFAULT_PLAYER_NUMBER = null;
    public static final String DEFAULT_TEAM_ID = "";
    public static final Integer DEFAULT_TEAM_TEMPLATE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean can_play;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long heartbeat_interval_seconds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer player_number;

    @WireField(adapter = "ikxd.pkgame.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 6)
    public final List<UserInfo> players;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String team_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer team_template;

    public static final class Builder extends Message.Builder<TeamPlayAgainRes, Builder> {
        public boolean can_play;
        public String game_id;
        public long heartbeat_interval_seconds;
        public int player_number;
        public List<UserInfo> players;
        public String team_id;
        public int team_template;

        public Builder() {
            this.players = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TeamPlayAgainRes build() {
            return new TeamPlayAgainRes(this.game_id, Integer.valueOf(this.team_template), this.team_id, Integer.valueOf(this.player_number), Boolean.valueOf(this.can_play), this.players, Long.valueOf(this.heartbeat_interval_seconds), super.buildUnknownFields());
        }

        public Builder can_play(Boolean r1) {
            this.can_play = r1.booleanValue();
            return this;
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder heartbeat_interval_seconds(Long r3) {
            this.heartbeat_interval_seconds = r3.longValue();
            return this;
        }

        public Builder player_number(Integer r1) {
            this.player_number = r1.intValue();
            return this;
        }

        public Builder players(List<UserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.players = r1;
            return this;
        }

        public Builder team_id(String r1) {
            this.team_id = r1;
            return this;
        }

        public Builder team_template(Integer r1) {
            this.team_template = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<TeamPlayAgainRes> r0 = ProtoAdapter.newMessageAdapter(TeamPlayAgainRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TEAM_TEMPLATE = 0;
        DEFAULT_PLAYER_NUMBER = 0;
        DEFAULT_CAN_PLAY = Boolean.FALSE;
        DEFAULT_HEARTBEAT_INTERVAL_SECONDS = 0L;
    }

    public TeamPlayAgainRes(String r10, Integer r11, String r12, Integer r13, Boolean r14, List<UserInfo> r15, Long r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public TeamPlayAgainRes(String r2, Integer r3, String r4, Integer r5, Boolean r6, List<UserInfo> r7, Long r8, ByteString r9) {
        super(ADAPTER, r9);
        this.game_id = r2;
        this.team_template = r3;
        this.team_id = r4;
        this.player_number = r5;
        this.can_play = r6;
        this.players = Internal.immutableCopyOf("players", r7);
        this.heartbeat_interval_seconds = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TeamPlayAgainRes) == true) goto L8;
        return false;
    L8:
        TeamPlayAgainRes r6 = (TeamPlayAgainRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L25;
        if (Internal.equals(this.team_template, r6.team_template) == false) goto L25;
        if (Internal.equals(this.team_id, r6.team_id) == false) goto L25;
        if (Internal.equals(this.player_number, r6.player_number) == false) goto L25;
        if (Internal.equals(this.can_play, r6.can_play) == false) goto L25;
        if (this.players.equals(r6.players) == false) goto L25;
        if (Internal.equals(this.heartbeat_interval_seconds, r6.heartbeat_interval_seconds) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.game_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.team_template;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.team_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.player_number;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.can_play;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((r14 + r16) * 37) + this.players.hashCode()) * 37;
        Long r18 = this.heartbeat_interval_seconds;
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
        r0.game_id = this.game_id;
        r0.team_template = this.team_template.intValue();
        r0.team_id = this.team_id;
        r0.player_number = this.player_number.intValue();
        r0.can_play = this.can_play.booleanValue();
        r0.players = Internal.copyOf(this.players);
        r0.heartbeat_interval_seconds = this.heartbeat_interval_seconds.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
