package net.ihago.channel.srv.teamBattle;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GameMatchPk extends AndroidMessage<GameMatchPk, Builder> {
    public static final ProtoAdapter<GameMatchPk> ADAPTER = null;
    public static final Parcelable.Creator<GameMatchPk> CREATOR = null;
    public static final String DEFAULT_AVATAR_URL = "";
    public static final String DEFAULT_GAME_ID = "";
    public static final String DEFAULT_NICK = "";
    public static final Long DEFAULT_SEX = null;
    public static final String DEFAULT_TEAMID = "";
    public static final Long DEFAULT_TYPE = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String avatar_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String nick;

    @WireField(adapter = "net.ihago.channel.srv.teamBattle.PPkGameGameResource#ADAPTER", tag = 6)
    public final PPkGameGameResource resource;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long sex;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String teamID;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long uid;

    public static final class Builder extends Message.Builder<GameMatchPk, Builder> {
        public String avatar_url;
        public String game_id;
        public String nick;
        public PPkGameGameResource resource;
        public long sex;
        public String teamID;
        public long type;
        public long uid;

        public Builder() {
        }

        public Builder avatar_url(String r1) {
            this.avatar_url = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GameMatchPk build() {
            return new GameMatchPk(this.teamID, Long.valueOf(this.uid), Long.valueOf(this.sex), this.game_id, this.resource, Long.valueOf(this.type), this.avatar_url, this.nick, super.buildUnknownFields());
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder nick(String r1) {
            this.nick = r1;
            return this;
        }

        public Builder resource(PPkGameGameResource r1) {
            this.resource = r1;
            return this;
        }

        public Builder sex(Long r3) {
            this.sex = r3.longValue();
            return this;
        }

        public Builder teamID(String r1) {
            this.teamID = r1;
            return this;
        }

        public Builder type(Long r3) {
            this.type = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GameMatchPk> r0 = ProtoAdapter.newMessageAdapter(GameMatchPk.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_SEX = 0L;
        DEFAULT_TYPE = 0L;
    }

    public GameMatchPk(String r11, Long r12, Long r13, String r14, PPkGameGameResource r15, Long r16, String r17, String r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public GameMatchPk(String r2, Long r3, Long r4, String r5, PPkGameGameResource r6, Long r7, String r8, String r9, ByteString r10) {
        super(ADAPTER, r10);
        this.teamID = r2;
        this.uid = r3;
        this.sex = r4;
        this.game_id = r5;
        this.resource = r6;
        this.type = r7;
        this.avatar_url = r8;
        this.nick = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GameMatchPk) == true) goto L8;
        return false;
    L8:
        GameMatchPk r6 = (GameMatchPk) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.teamID, r6.teamID) == false) goto L27;
        if (Internal.equals(this.uid, r6.uid) == false) goto L27;
        if (Internal.equals(this.sex, r6.sex) == false) goto L27;
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L27;
        if (Internal.equals(this.resource, r6.resource) == false) goto L27;
        if (Internal.equals(this.type, r6.type) == false) goto L27;
        if (Internal.equals(this.avatar_url, r6.avatar_url) == false) goto L27;
        if (Internal.equals(this.nick, r6.nick) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.teamID;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.sex;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.game_id;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        PPkGameGameResource r15 = this.resource;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.type;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.avatar_url;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.nick;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
        this.hashCode = r25;
        return r25;
    L31:
        r22 = 0;
        goto L32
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
    L37:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.teamID = this.teamID;
        r0.uid = this.uid.longValue();
        r0.sex = this.sex.longValue();
        r0.game_id = this.game_id;
        r0.resource = this.resource;
        r0.type = this.type.longValue();
        r0.avatar_url = this.avatar_url;
        r0.nick = this.nick;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
