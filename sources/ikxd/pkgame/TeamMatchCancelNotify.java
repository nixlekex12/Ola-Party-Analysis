package ikxd.pkgame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class TeamMatchCancelNotify extends AndroidMessage<TeamMatchCancelNotify, Builder> {
    public static final ProtoAdapter<TeamMatchCancelNotify> ADAPTER = null;
    public static final Parcelable.Creator<TeamMatchCancelNotify> CREATOR = null;
    public static final String DEFAULT_GAME_ID = "";
    public static final String DEFAULT_TEAM_ID = "";
    public static final Integer DEFAULT_TEAM_TEMPLATE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "ikxd.pkgame.UserInfo#ADAPTER", tag = 4)
    public final UserInfo cancel_user;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String team_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer team_template;

    public static final class Builder extends Message.Builder<TeamMatchCancelNotify, Builder> {
        public UserInfo cancel_user;
        public String game_id;
        public String team_id;
        public int team_template;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TeamMatchCancelNotify build() {
            return new TeamMatchCancelNotify(this.game_id, Integer.valueOf(this.team_template), this.team_id, this.cancel_user, super.buildUnknownFields());
        }

        public Builder cancel_user(UserInfo r1) {
            this.cancel_user = r1;
            return this;
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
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
        ProtoAdapter<TeamMatchCancelNotify> r0 = ProtoAdapter.newMessageAdapter(TeamMatchCancelNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TEAM_TEMPLATE = 0;
    }

    public TeamMatchCancelNotify(String r7, Integer r8, String r9, UserInfo r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public TeamMatchCancelNotify(String r2, Integer r3, String r4, UserInfo r5, ByteString r6) {
        super(ADAPTER, r6);
        this.game_id = r2;
        this.team_template = r3;
        this.team_id = r4;
        this.cancel_user = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TeamMatchCancelNotify) == true) goto L8;
        return false;
    L8:
        TeamMatchCancelNotify r6 = (TeamMatchCancelNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L19;
        if (Internal.equals(this.team_template, r6.team_template) == false) goto L19;
        if (Internal.equals(this.team_id, r6.team_id) == false) goto L19;
        if (Internal.equals(this.cancel_user, r6.cancel_user) == false) goto L19;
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
        String r9 = this.team_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        UserInfo r12 = this.cancel_user;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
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
        r0.team_id = this.team_id;
        r0.cancel_user = this.cancel_user;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
