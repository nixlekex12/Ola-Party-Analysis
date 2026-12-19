package net.ihago.interact.api.room;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BallTeam extends AndroidMessage<BallTeam, Builder> {
    public static final ProtoAdapter<BallTeam> ADAPTER = null;
    public static final Parcelable.Creator<BallTeam> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public final List<Long> team_blue_players;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public final List<Long> team_red_players;

    public static final class Builder extends Message.Builder<BallTeam, Builder> {
        public List<Long> team_blue_players;
        public List<Long> team_red_players;

        public Builder() {
            this.team_red_players = Internal.newMutableList();
            this.team_blue_players = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BallTeam build() {
            return new BallTeam(this.team_red_players, this.team_blue_players, super.buildUnknownFields());
        }

        public Builder team_blue_players(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.team_blue_players = r1;
            return this;
        }

        public Builder team_red_players(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.team_red_players = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BallTeam> r0 = ProtoAdapter.newMessageAdapter(BallTeam.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public BallTeam(List<Long> r2, List<Long> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public BallTeam(List<Long> r2, List<Long> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.team_red_players = Internal.immutableCopyOf("team_red_players", r2);
        this.team_blue_players = Internal.immutableCopyOf("team_blue_players", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BallTeam) == true) goto L8;
        return false;
    L8:
        BallTeam r6 = (BallTeam) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.team_red_players.equals(r6.team_red_players) == false) goto L15;
        if (this.team_blue_players.equals(r6.team_blue_players) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (((unknownFields().hashCode() * 37) + this.team_red_players.hashCode()) * 37) + this.team_blue_players.hashCode();
        this.hashCode = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.team_red_players = Internal.copyOf(this.team_red_players);
        r0.team_blue_players = Internal.copyOf(this.team_blue_players);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
