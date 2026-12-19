package net.ihago.interact.api.room;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GameFootball extends AndroidMessage<GameFootball, Builder> {
    public static final ProtoAdapter<GameFootball> ADAPTER = null;
    public static final Parcelable.Creator<GameFootball> CREATOR = null;
    public static final Integer DEFAULT_MAX_SCORE = null;
    public static final Integer DEFAULT_TEAM_PLAYER_MAX = null;
    public static final Integer DEFAULT_TIPS_SCORE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer max_score;

    @WireField(adapter = "net.ihago.interact.api.room.ScoreBoard#ADAPTER", tag = 2)
    public final ScoreBoard score;

    @WireField(adapter = "net.ihago.interact.api.room.BallTeam#ADAPTER", tag = 1)
    public final BallTeam team;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer team_player_max;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer tips_score;

    public static final class Builder extends Message.Builder<GameFootball, Builder> {
        public int max_score;
        public ScoreBoard score;
        public BallTeam team;
        public int team_player_max;
        public int tips_score;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameFootball build() {
            return new GameFootball(this.team, this.score, Integer.valueOf(this.team_player_max), Integer.valueOf(this.tips_score), Integer.valueOf(this.max_score), super.buildUnknownFields());
        }

        public Builder max_score(Integer r1) {
            this.max_score = r1.intValue();
            return this;
        }

        public Builder score(ScoreBoard r1) {
            this.score = r1;
            return this;
        }

        public Builder team(BallTeam r1) {
            this.team = r1;
            return this;
        }

        public Builder team_player_max(Integer r1) {
            this.team_player_max = r1.intValue();
            return this;
        }

        public Builder tips_score(Integer r1) {
            this.tips_score = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GameFootball> r0 = ProtoAdapter.newMessageAdapter(GameFootball.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TEAM_PLAYER_MAX = 0;
        DEFAULT_TIPS_SCORE = 0;
        DEFAULT_MAX_SCORE = 0;
    }

    public GameFootball(BallTeam r8, ScoreBoard r9, Integer r10, Integer r11, Integer r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GameFootball(BallTeam r2, ScoreBoard r3, Integer r4, Integer r5, Integer r6, ByteString r7) {
        super(ADAPTER, r7);
        this.team = r2;
        this.score = r3;
        this.team_player_max = r4;
        this.tips_score = r5;
        this.max_score = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameFootball) == true) goto L8;
        return false;
    L8:
        GameFootball r6 = (GameFootball) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.team, r6.team) == false) goto L21;
        if (Internal.equals(this.score, r6.score) == false) goto L21;
        if (Internal.equals(this.team_player_max, r6.team_player_max) == false) goto L21;
        if (Internal.equals(this.tips_score, r6.tips_score) == false) goto L21;
        if (Internal.equals(this.max_score, r6.max_score) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        BallTeam r2 = this.team;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        ScoreBoard r6 = this.score;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.team_player_max;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.tips_score;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.max_score;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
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
        r0.team = this.team;
        r0.score = this.score;
        r0.team_player_max = this.team_player_max.intValue();
        r0.tips_score = this.tips_score.intValue();
        r0.max_score = this.max_score.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
