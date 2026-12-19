package ikxd.apigateway;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import net.ihago.online.srv.online.OnlineStatus;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class UserInfo extends AndroidMessage<UserInfo, Builder> {
    public static final ProtoAdapter<UserInfo> ADAPTER = null;
    public static final Parcelable.Creator<UserInfo> CREATOR = null;
    public static final String DEFAULT_ALIAS = "";
    public static final String DEFAULT_AVATAR = "";
    public static final Long DEFAULT_BHAGOFRIEND = null;
    public static final String DEFAULT_CID_NAME = "";
    public static final Float DEFAULT_DIST = null;
    public static final String DEFAULT_GAME_ID = "";
    public static final Long DEFAULT_GAME_STATUS = null;
    public static final Boolean DEFAULT_IS_FOLLOW = null;
    public static final Long DEFAULT_LAST_LOGIN_TIME = null;
    public static final String DEFAULT_NICK = "";
    public static final Long DEFAULT_ONLINE_STATUS = null;
    public static final Long DEFAULT_PARTY_GAME_PLAY_TYPE = null;
    public static final Long DEFAULT_SEX = null;
    public static final Long DEFAULT_TYPE = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String alias;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long bHagoFriend;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 17)
    public final String cid_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 6)
    public final Float dist;

    @WireField(adapter = "ikxd.apigateway.FriendType#ADAPTER", tag = 14)
    public final FriendType friend_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long game_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 13)
    public final Boolean is_follow;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 15)
    public final Long last_login_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long online_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 16)
    public final Long party_game_play_type;

    @WireField(adapter = "net.ihago.online.srv.online.OnlineStatus#ADAPTER", tag = 12)
    public final OnlineStatus party_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long sex;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<UserInfo, Builder> {
        public String alias;
        public String avatar;
        public long bHagoFriend;
        public String cid_name;
        public float dist;
        public FriendType friend_type;
        public String game_id;
        public long game_status;
        public boolean is_follow;
        public long last_login_time;
        public String nick;
        public long online_status;
        public long party_game_play_type;
        public OnlineStatus party_status;
        public long sex;
        public long type;
        public long uid;

        public Builder() {
        }

        public Builder alias(String r1) {
            this.alias = r1;
            return this;
        }

        public Builder avatar(String r1) {
            this.avatar = r1;
            return this;
        }

        public Builder bHagoFriend(Long r3) {
            this.bHagoFriend = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UserInfo build() {
            return new UserInfo(this, super.buildUnknownFields());
        }

        public Builder cid_name(String r1) {
            this.cid_name = r1;
            return this;
        }

        public Builder dist(Float r1) {
            this.dist = r1.floatValue();
            return this;
        }

        public Builder friend_type(FriendType r1) {
            this.friend_type = r1;
            return this;
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder game_status(Long r3) {
            this.game_status = r3.longValue();
            return this;
        }

        public Builder is_follow(Boolean r1) {
            this.is_follow = r1.booleanValue();
            return this;
        }

        public Builder last_login_time(Long r3) {
            this.last_login_time = r3.longValue();
            return this;
        }

        public Builder nick(String r1) {
            this.nick = r1;
            return this;
        }

        public Builder online_status(Long r3) {
            this.online_status = r3.longValue();
            return this;
        }

        public Builder party_game_play_type(Long r3) {
            this.party_game_play_type = r3.longValue();
            return this;
        }

        public Builder party_status(OnlineStatus r1) {
            this.party_status = r1;
            return this;
        }

        public Builder sex(Long r3) {
            this.sex = r3.longValue();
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
        ProtoAdapter<UserInfo> r0 = ProtoAdapter.newMessageAdapter(UserInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_TYPE = 0L;
        DEFAULT_ONLINE_STATUS = 0L;
        DEFAULT_DIST = Float.valueOf(0.0f);
        DEFAULT_BHAGOFRIEND = 0L;
        DEFAULT_SEX = 0L;
        DEFAULT_GAME_STATUS = 0L;
        DEFAULT_IS_FOLLOW = Boolean.FALSE;
        DEFAULT_LAST_LOGIN_TIME = 0L;
        DEFAULT_PARTY_GAME_PLAY_TYPE = 0L;
    }

    public UserInfo(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.uid = Long.valueOf(r3.uid);
        this.nick = r3.nick;
        this.avatar = r3.avatar;
        this.type = Long.valueOf(r3.type);
        this.online_status = Long.valueOf(r3.online_status);
        this.dist = Float.valueOf(r3.dist);
        this.bHagoFriend = Long.valueOf(r3.bHagoFriend);
        this.alias = r3.alias;
        this.sex = Long.valueOf(r3.sex);
        this.game_status = Long.valueOf(r3.game_status);
        this.game_id = r3.game_id;
        this.party_status = r3.party_status;
        this.is_follow = Boolean.valueOf(r3.is_follow);
        this.friend_type = r3.friend_type;
        this.last_login_time = Long.valueOf(r3.last_login_time);
        this.party_game_play_type = Long.valueOf(r3.party_game_play_type);
        this.cid_name = r3.cid_name;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UserInfo) == true) goto L8;
        return false;
    L8:
        UserInfo r6 = (UserInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L45:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L45;
        if (Internal.equals(this.nick, r6.nick) == false) goto L45;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L45;
        if (Internal.equals(this.type, r6.type) == false) goto L45;
        if (Internal.equals(this.online_status, r6.online_status) == false) goto L45;
        if (Internal.equals(this.dist, r6.dist) == false) goto L45;
        if (Internal.equals(this.bHagoFriend, r6.bHagoFriend) == false) goto L45;
        if (Internal.equals(this.alias, r6.alias) == false) goto L45;
        if (Internal.equals(this.sex, r6.sex) == false) goto L45;
        if (Internal.equals(this.game_status, r6.game_status) == false) goto L45;
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L45;
        if (Internal.equals(this.party_status, r6.party_status) == false) goto L45;
        if (Internal.equals(this.is_follow, r6.is_follow) == false) goto L45;
        if (Internal.equals(this.friend_type, r6.friend_type) == false) goto L45;
        if (Internal.equals(this.last_login_time, r6.last_login_time) == false) goto L45;
        if (Internal.equals(this.party_game_play_type, r6.party_game_play_type) == false) goto L45;
        if (Internal.equals(this.cid_name, r6.cid_name) == false) goto L45;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L73;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.nick;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.avatar;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.type;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.online_status;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Float r18 = this.dist;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.bHagoFriend;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.alias;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.sex;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.game_status;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.game_id;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        OnlineStatus r36 = this.party_status;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Boolean r39 = this.is_follow;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        FriendType r42 = this.friend_type;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        Long r45 = this.last_login_time;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        Long r48 = this.party_game_play_type;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        String r51 = this.cid_name;
        if (r51 == null) goto L71;
        r3 = r51.hashCode();
    L71:
        int r52 = r50 + r3;
        this.hashCode = r52;
        return r52;
    L67:
        r49 = 0;
        goto L68
    L63:
        r46 = 0;
        goto L64
    L59:
        r43 = 0;
        goto L60
    L55:
        r40 = 0;
        goto L56
    L51:
        r37 = 0;
        goto L52
    L47:
        r34 = 0;
        goto L48
    L43:
        r31 = 0;
        goto L44
    L39:
        r28 = 0;
        goto L40
    L35:
        r25 = 0;
        goto L36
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
    L73:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.uid = this.uid.longValue();
        r0.nick = this.nick;
        r0.avatar = this.avatar;
        r0.type = this.type.longValue();
        r0.online_status = this.online_status.longValue();
        r0.dist = this.dist.floatValue();
        r0.bHagoFriend = this.bHagoFriend.longValue();
        r0.alias = this.alias;
        r0.sex = this.sex.longValue();
        r0.game_status = this.game_status.longValue();
        r0.game_id = this.game_id;
        r0.party_status = this.party_status;
        r0.is_follow = this.is_follow.booleanValue();
        r0.friend_type = this.friend_type;
        r0.last_login_time = this.last_login_time.longValue();
        r0.party_game_play_type = this.party_game_play_type.longValue();
        r0.cid_name = this.cid_name;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
