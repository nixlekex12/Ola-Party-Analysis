package net.ihago.channel.srv.teamBattle;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GameMatch extends AndroidMessage<GameMatch, Builder> {
    public static final ProtoAdapter<GameMatch> ADAPTER = null;
    public static final Parcelable.Creator<GameMatch> CREATOR = null;
    public static final GameMode DEFAULT_GAMEMODE = null;
    public static final TeamBattleType DEFAULT_TEAMBATTLETYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _gameMode_value;
    private int _teamBattleType_value;

    @WireField(adapter = "net.ihago.channel.srv.teamBattle.GameMatch2v2#ADAPTER", tag = 4)
    public final GameMatch2v2 gameMatch2v2;

    @WireField(adapter = "net.ihago.channel.srv.teamBattle.GameMatchPk#ADAPTER", tag = 2)
    public final GameMatchPk gameMatchPk;

    @WireField(adapter = "net.ihago.channel.srv.teamBattle.GameMatchTeam#ADAPTER", tag = 3)
    public final GameMatchTeam gameMatchTeam;

    @WireField(adapter = "net.ihago.channel.srv.teamBattle.GameMode#ADAPTER", tag = 1)
    public final GameMode gameMode;

    @WireField(adapter = "net.ihago.channel.srv.teamBattle.TeamBattleType#ADAPTER", tag = 5)
    public final TeamBattleType teamBattleType;

    public static final class Builder extends Message.Builder<GameMatch, Builder> {
        private int _gameMode_value;
        private int _teamBattleType_value;
        public GameMatch2v2 gameMatch2v2;
        public GameMatchPk gameMatchPk;
        public GameMatchTeam gameMatchTeam;
        public GameMode gameMode;
        public TeamBattleType teamBattleType;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._gameMode_value = r1;
            return r1;
        }

        static /* synthetic */ int access$102(Builder r0, int r1) {
            r0._teamBattleType_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameMatch build() {
            return new GameMatch(this.gameMode, this._gameMode_value, this.gameMatchPk, this.gameMatchTeam, this.gameMatch2v2, this.teamBattleType, this._teamBattleType_value, super.buildUnknownFields());
        }

        public Builder gameMatch2v2(GameMatch2v2 r1) {
            this.gameMatch2v2 = r1;
            return this;
        }

        public Builder gameMatchPk(GameMatchPk r1) {
            this.gameMatchPk = r1;
            return this;
        }

        public Builder gameMatchTeam(GameMatchTeam r1) {
            this.gameMatchTeam = r1;
            return this;
        }

        public Builder gameMode(GameMode r2) {
            this.gameMode = r2;
            if (r2 == GameMode.UNRECOGNIZED) goto L5;
            this._gameMode_value = r2.getValue();
        L5:
            return this;
        }

        public Builder teamBattleType(TeamBattleType r2) {
            this.teamBattleType = r2;
            if (r2 == TeamBattleType.UNRECOGNIZED) goto L5;
            this._teamBattleType_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<GameMatch> r0 = ProtoAdapter.newMessageAdapter(GameMatch.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GAMEMODE = GameMode.GameModeNone;
        DEFAULT_TEAMBATTLETYPE = TeamBattleType.TBTeam;
    }

    public GameMatch(GameMode r10, int r11, GameMatchPk r12, GameMatchTeam r13, GameMatch2v2 r14, TeamBattleType r15, int r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GameMatch(GameMode r2, int r3, GameMatchPk r4, GameMatchTeam r5, GameMatch2v2 r6, TeamBattleType r7, int r8, ByteString r9) {
        super(ADAPTER, r9);
        this._gameMode_value = DEFAULT_GAMEMODE.getValue();
        DEFAULT_TEAMBATTLETYPE.getValue();
        this.gameMode = r2;
        this._gameMode_value = r3;
        this.gameMatchPk = r4;
        this.gameMatchTeam = r5;
        this.gameMatch2v2 = r6;
        this.teamBattleType = r7;
        this._teamBattleType_value = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameMatch) == true) goto L8;
        return false;
    L8:
        GameMatch r6 = (GameMatch) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.gameMode, r6.gameMode) == false) goto L25;
        if (Internal.equals(Integer.valueOf(this._gameMode_value), Integer.valueOf(r6._gameMode_value)) == false) goto L25;
        if (Internal.equals(this.gameMatchPk, r6.gameMatchPk) == false) goto L25;
        if (Internal.equals(this.gameMatchTeam, r6.gameMatchTeam) == false) goto L25;
        if (Internal.equals(this.gameMatch2v2, r6.gameMatch2v2) == false) goto L25;
        if (Internal.equals(this.teamBattleType, r6.teamBattleType) == false) goto L25;
        if (Internal.equals(Integer.valueOf(this._teamBattleType_value), Integer.valueOf(r6._teamBattleType_value)) == false) goto L25;
        return true;
    }

    public final int getGameModeValue() {
        return this._gameMode_value;
    }

    public final int getTeamBattleTypeValue() {
        return this._teamBattleType_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        GameMode r2 = this.gameMode;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this._gameMode_value) * 37;
        GameMatchPk r6 = this.gameMatchPk;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        GameMatchTeam r9 = this.gameMatchTeam;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        GameMatch2v2 r12 = this.gameMatch2v2;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        TeamBattleType r15 = this.teamBattleType;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = ((r14 + r3) * 37) + this._teamBattleType_value;
        this.hashCode = r16;
        return r16;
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
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.gameMode = this.gameMode;
        Builder.access$002(r0, this._gameMode_value);
        r0.gameMatchPk = this.gameMatchPk;
        r0.gameMatchTeam = this.gameMatchTeam;
        r0.gameMatch2v2 = this.gameMatch2v2;
        r0.teamBattleType = this.teamBattleType;
        Builder.access$102(r0, this._teamBattleType_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
