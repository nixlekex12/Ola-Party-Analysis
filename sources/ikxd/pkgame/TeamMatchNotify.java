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
public final class TeamMatchNotify extends AndroidMessage<TeamMatchNotify, Builder> {
    public static final ProtoAdapter<TeamMatchNotify> ADAPTER = null;
    public static final Parcelable.Creator<TeamMatchNotify> CREATOR = null;
    public static final String DEFAULT_GAME_ID = "";
    public static final Boolean DEFAULT_IS_GOLD = null;
    public static final String DEFAULT_ROOM_ID = "";
    public static final String DEFAULT_TEAM_ID = "";
    public static final Integer DEFAULT_TEAM_TEMPLATE = null;
    public static final Long DEFAULT_TS = null;
    public static final String DEFAULT_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public final Boolean is_gold;

    @WireField(adapter = "ikxd.pkgame.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 6)
    public final List<UserInfo> players;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String room_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String team_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer team_template;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long ts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String url;

    public static final class Builder extends Message.Builder<TeamMatchNotify, Builder> {
        public String game_id;
        public boolean is_gold;
        public List<UserInfo> players;
        public String room_id;
        public String team_id;
        public int team_template;
        public long ts;
        public String url;

        public Builder() {
            this.players = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TeamMatchNotify build() {
            return new TeamMatchNotify(this.game_id, Integer.valueOf(this.team_template), this.team_id, this.room_id, this.url, this.players, Long.valueOf(this.ts), Boolean.valueOf(this.is_gold), super.buildUnknownFields());
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder is_gold(Boolean r1) {
            this.is_gold = r1.booleanValue();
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

        public Builder team_id(String r1) {
            this.team_id = r1;
            return this;
        }

        public Builder team_template(Integer r1) {
            this.team_template = r1.intValue();
            return this;
        }

        public Builder ts(Long r3) {
            this.ts = r3.longValue();
            return this;
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<TeamMatchNotify> r0 = ProtoAdapter.newMessageAdapter(TeamMatchNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TEAM_TEMPLATE = 0;
        DEFAULT_TS = 0L;
        DEFAULT_IS_GOLD = Boolean.FALSE;
    }

    public TeamMatchNotify(String r11, Integer r12, String r13, String r14, String r15, List<UserInfo> r16, Long r17, Boolean r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public TeamMatchNotify(String r2, Integer r3, String r4, String r5, String r6, List<UserInfo> r7, Long r8, Boolean r9, ByteString r10) {
        super(ADAPTER, r10);
        this.game_id = r2;
        this.team_template = r3;
        this.team_id = r4;
        this.room_id = r5;
        this.url = r6;
        this.players = Internal.immutableCopyOf("players", r7);
        this.ts = r8;
        this.is_gold = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TeamMatchNotify) == true) goto L8;
        return false;
    L8:
        TeamMatchNotify r6 = (TeamMatchNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L27;
        if (Internal.equals(this.team_template, r6.team_template) == false) goto L27;
        if (Internal.equals(this.team_id, r6.team_id) == false) goto L27;
        if (Internal.equals(this.room_id, r6.room_id) == false) goto L27;
        if (Internal.equals(this.url, r6.url) == false) goto L27;
        if (this.players.equals(r6.players) == false) goto L27;
        if (Internal.equals(this.ts, r6.ts) == false) goto L27;
        if (Internal.equals(this.is_gold, r6.is_gold) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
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
        String r12 = this.room_id;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.url;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((r14 + r16) * 37) + this.players.hashCode()) * 37;
        Long r18 = this.ts;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Boolean r21 = this.is_gold;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
    L27:
        r19 = 0;
        goto L28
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
    L33:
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
        r0.room_id = this.room_id;
        r0.url = this.url;
        r0.players = Internal.copyOf(this.players);
        r0.ts = this.ts.longValue();
        r0.is_gold = this.is_gold.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
