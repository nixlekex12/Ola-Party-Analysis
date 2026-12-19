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
public final class TeamGetGameInfoRes extends AndroidMessage<TeamGetGameInfoRes, Builder> {
    public static final ProtoAdapter<TeamGetGameInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<TeamGetGameInfoRes> CREATOR = null;
    public static final String DEFAULT_GAME_ID = "";
    public static final String DEFAULT_ROOM_ID = "";
    public static final Integer DEFAULT_TEAM_TEMPLATE = null;
    public static final String DEFAULT_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String game_id;

    @WireField(adapter = "ikxd.pkgame.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 5)
    public final List<UserInfo> players;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String room_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer team_template;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String url;

    public static final class Builder extends Message.Builder<TeamGetGameInfoRes, Builder> {
        public String game_id;
        public List<UserInfo> players;
        public String room_id;
        public int team_template;
        public String url;

        public Builder() {
            this.players = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TeamGetGameInfoRes build() {
            return new TeamGetGameInfoRes(this.game_id, Integer.valueOf(this.team_template), this.room_id, this.url, this.players, super.buildUnknownFields());
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder players(List<UserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.players = r1;
            return this;
        }

        public Builder room_id(String r1) {
            this.room_id = r1;
            return this;
        }

        public Builder team_template(Integer r1) {
            this.team_template = r1.intValue();
            return this;
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<TeamGetGameInfoRes> r0 = ProtoAdapter.newMessageAdapter(TeamGetGameInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TEAM_TEMPLATE = 0;
    }

    public TeamGetGameInfoRes(String r8, Integer r9, String r10, String r11, List<UserInfo> r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public TeamGetGameInfoRes(String r2, Integer r3, String r4, String r5, List<UserInfo> r6, ByteString r7) {
        super(ADAPTER, r7);
        this.game_id = r2;
        this.team_template = r3;
        this.room_id = r4;
        this.url = r5;
        this.players = Internal.immutableCopyOf("players", r6);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TeamGetGameInfoRes) == true) goto L8;
        return false;
    L8:
        TeamGetGameInfoRes r6 = (TeamGetGameInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L21;
        if (Internal.equals(this.team_template, r6.team_template) == false) goto L21;
        if (Internal.equals(this.room_id, r6.room_id) == false) goto L21;
        if (Internal.equals(this.url, r6.url) == false) goto L21;
        if (this.players.equals(r6.players) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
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
        String r9 = this.room_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.url;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = ((r11 + r3) * 37) + this.players.hashCode();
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
        r0.game_id = this.game_id;
        r0.team_template = this.team_template.intValue();
        r0.room_id = this.room_id;
        r0.url = this.url;
        r0.players = Internal.copyOf(this.players);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
