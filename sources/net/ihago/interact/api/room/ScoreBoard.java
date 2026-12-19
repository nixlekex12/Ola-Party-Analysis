package net.ihago.interact.api.room;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ScoreBoard extends AndroidMessage<ScoreBoard, Builder> {
    public static final ProtoAdapter<ScoreBoard> ADAPTER = null;
    public static final Parcelable.Creator<ScoreBoard> CREATOR = null;
    public static final Integer DEFAULT_TEAM_BLUE_SCORE = null;
    public static final Integer DEFAULT_TEAM_RED_SCORE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer team_blue_score;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer team_red_score;

    public static final class Builder extends Message.Builder<ScoreBoard, Builder> {
        public int team_blue_score;
        public int team_red_score;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ScoreBoard build() {
            return new ScoreBoard(Integer.valueOf(this.team_red_score), Integer.valueOf(this.team_blue_score), super.buildUnknownFields());
        }

        public Builder team_blue_score(Integer r1) {
            this.team_blue_score = r1.intValue();
            return this;
        }

        public Builder team_red_score(Integer r1) {
            this.team_red_score = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ScoreBoard> r0 = ProtoAdapter.newMessageAdapter(ScoreBoard.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TEAM_RED_SCORE = 0;
        DEFAULT_TEAM_BLUE_SCORE = 0;
    }

    public ScoreBoard(Integer r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public ScoreBoard(Integer r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.team_red_score = r2;
        this.team_blue_score = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ScoreBoard) == true) goto L8;
        return false;
    L8:
        ScoreBoard r6 = (ScoreBoard) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.team_red_score, r6.team_red_score) == false) goto L15;
        if (Internal.equals(this.team_blue_score, r6.team_blue_score) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.team_red_score;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.team_blue_score;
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
        r0.team_red_score = this.team_red_score.intValue();
        r0.team_blue_score = this.team_blue_score.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
