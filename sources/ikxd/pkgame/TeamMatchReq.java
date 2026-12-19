package ikxd.pkgame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class TeamMatchReq extends AndroidMessage<TeamMatchReq, Builder> {
    public static final ProtoAdapter<TeamMatchReq> ADAPTER = null;
    public static final Parcelable.Creator<TeamMatchReq> CREATOR = null;
    public static final Boolean DEFAULT_B_START = null;
    public static final String DEFAULT_GAME_ID = "";
    public static final Boolean DEFAULT_IS_GOLD = null;
    public static final String DEFAULT_TEAM_ID = "";
    public static final Integer DEFAULT_TEAM_TEMPLATE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean b_start;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean is_gold;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String team_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer team_template;

    public static final class Builder extends Message.Builder<TeamMatchReq, Builder> {
        public boolean b_start;
        public String game_id;
        public boolean is_gold;
        public String team_id;
        public int team_template;

        public Builder() {
        }

        public Builder b_start(Boolean r1) {
            this.b_start = r1.booleanValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TeamMatchReq build() {
            return new TeamMatchReq(this.game_id, Integer.valueOf(this.team_template), this.team_id, Boolean.valueOf(this.b_start), Boolean.valueOf(this.is_gold), super.buildUnknownFields());
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder is_gold(Boolean r1) {
            this.is_gold = r1.booleanValue();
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
        ProtoAdapter<TeamMatchReq> r0 = ProtoAdapter.newMessageAdapter(TeamMatchReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TEAM_TEMPLATE = 0;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_B_START = r1;
        DEFAULT_IS_GOLD = r1;
    }

    public TeamMatchReq(String r8, Integer r9, String r10, Boolean r11, Boolean r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public TeamMatchReq(String r2, Integer r3, String r4, Boolean r5, Boolean r6, ByteString r7) {
        super(ADAPTER, r7);
        this.game_id = r2;
        this.team_template = r3;
        this.team_id = r4;
        this.b_start = r5;
        this.is_gold = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TeamMatchReq) == true) goto L8;
        return false;
    L8:
        TeamMatchReq r6 = (TeamMatchReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L21;
        if (Internal.equals(this.team_template, r6.team_template) == false) goto L21;
        if (Internal.equals(this.team_id, r6.team_id) == false) goto L21;
        if (Internal.equals(this.b_start, r6.b_start) == false) goto L21;
        if (Internal.equals(this.is_gold, r6.is_gold) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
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
        Boolean r12 = this.b_start;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.is_gold;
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
        r0.game_id = this.game_id;
        r0.team_template = this.team_template.intValue();
        r0.team_id = this.team_id;
        r0.b_start = this.b_start.booleanValue();
        r0.is_gold = this.is_gold.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
