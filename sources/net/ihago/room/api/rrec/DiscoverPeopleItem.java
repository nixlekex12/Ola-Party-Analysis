package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class DiscoverPeopleItem extends AndroidMessage<DiscoverPeopleItem, Builder> {
    public static final ProtoAdapter<DiscoverPeopleItem> ADAPTER = null;
    public static final Parcelable.Creator<DiscoverPeopleItem> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final String DEFAULT_BIRTHDAY = "";
    public static final String DEFAULT_CHANNEL_NAME = "";
    public static final String DEFAULT_CID = "";
    public static final Float DEFAULT_DISTANCE = null;
    public static final String DEFAULT_GAMEID = "";
    public static final String DEFAULT_NICK = "";
    public static final String DEFAULT_OWNER_AVATAR = "";
    public static final Long DEFAULT_OWNER_ID = null;
    public static final String DEFAULT_OWNER_NICK = "";
    public static final Long DEFAULT_PLAYER_NUM = null;
    public static final String DEFAULT_REASON = "";
    public static final Long DEFAULT_RELATION = null;
    public static final Integer DEFAULT_ROOM_TYPE = null;
    public static final Long DEFAULT_SEX = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String birthday;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 23)
    public final String channel_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 20)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 5)
    public final Float distance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = AvailableCode.ERROR_NO_ACTIVITY)
    public final String gameid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final String owner_avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 21)
    public final Long owner_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = AvailableCode.APP_IS_BACKGROUND_OR_LOCKED)
    public final String owner_nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 24)
    public final Long player_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String reason;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long relation;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = AvailableCode.HMS_IS_SPOOF)
    public final Integer room_type;

    @WireField(adapter = "biz.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 30)
    public final List<biz.UserInfo> seat_users;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long sex;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<DiscoverPeopleItem, Builder> {
        public String avatar;
        public String birthday;
        public String channel_name;
        public String cid;
        public float distance;
        public String gameid;
        public String nick;
        public String owner_avatar;
        public long owner_id;
        public String owner_nick;
        public long player_num;
        public String reason;
        public long relation;
        public int room_type;
        public List<biz.UserInfo> seat_users;
        public long sex;
        public long uid;

        public Builder() {
            this.seat_users = Internal.newMutableList();
        }

        public Builder avatar(String r1) {
            this.avatar = r1;
            return this;
        }

        public Builder birthday(String r1) {
            this.birthday = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public DiscoverPeopleItem build() {
            return new DiscoverPeopleItem(this, super.buildUnknownFields());
        }

        public Builder channel_name(String r1) {
            this.channel_name = r1;
            return this;
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder distance(Float r1) {
            this.distance = r1.floatValue();
            return this;
        }

        public Builder gameid(String r1) {
            this.gameid = r1;
            return this;
        }

        public Builder nick(String r1) {
            this.nick = r1;
            return this;
        }

        public Builder owner_avatar(String r1) {
            this.owner_avatar = r1;
            return this;
        }

        public Builder owner_id(Long r3) {
            this.owner_id = r3.longValue();
            return this;
        }

        public Builder owner_nick(String r1) {
            this.owner_nick = r1;
            return this;
        }

        public Builder player_num(Long r3) {
            this.player_num = r3.longValue();
            return this;
        }

        public Builder reason(String r1) {
            this.reason = r1;
            return this;
        }

        public Builder relation(Long r3) {
            this.relation = r3.longValue();
            return this;
        }

        public Builder room_type(Integer r1) {
            this.room_type = r1.intValue();
            return this;
        }

        public Builder seat_users(List<biz.UserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.seat_users = r1;
            return this;
        }

        public Builder sex(Long r3) {
            this.sex = r3.longValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<DiscoverPeopleItem> r0 = ProtoAdapter.newMessageAdapter(DiscoverPeopleItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_SEX = 0L;
        DEFAULT_DISTANCE = Float.valueOf(0.0f);
        DEFAULT_RELATION = 0L;
        DEFAULT_OWNER_ID = 0L;
        DEFAULT_PLAYER_NUM = 0L;
        DEFAULT_ROOM_TYPE = 0;
    }

    public DiscoverPeopleItem(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.uid = Long.valueOf(r3.uid);
        this.sex = Long.valueOf(r3.sex);
        this.nick = r3.nick;
        this.avatar = r3.avatar;
        this.distance = Float.valueOf(r3.distance);
        this.relation = Long.valueOf(r3.relation);
        this.reason = r3.reason;
        this.birthday = r3.birthday;
        this.cid = r3.cid;
        this.owner_id = Long.valueOf(r3.owner_id);
        this.owner_avatar = r3.owner_avatar;
        this.channel_name = r3.channel_name;
        this.player_num = Long.valueOf(r3.player_num);
        this.gameid = r3.gameid;
        this.owner_nick = r3.owner_nick;
        this.room_type = Integer.valueOf(r3.room_type);
        this.seat_users = Internal.immutableCopyOf("seat_users", r3.seat_users);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof DiscoverPeopleItem) == true) goto L8;
        return false;
    L8:
        DiscoverPeopleItem r6 = (DiscoverPeopleItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L45:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L45;
        if (Internal.equals(this.sex, r6.sex) == false) goto L45;
        if (Internal.equals(this.nick, r6.nick) == false) goto L45;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L45;
        if (Internal.equals(this.distance, r6.distance) == false) goto L45;
        if (Internal.equals(this.relation, r6.relation) == false) goto L45;
        if (Internal.equals(this.reason, r6.reason) == false) goto L45;
        if (Internal.equals(this.birthday, r6.birthday) == false) goto L45;
        if (Internal.equals(this.cid, r6.cid) == false) goto L45;
        if (Internal.equals(this.owner_id, r6.owner_id) == false) goto L45;
        if (Internal.equals(this.owner_avatar, r6.owner_avatar) == false) goto L45;
        if (Internal.equals(this.channel_name, r6.channel_name) == false) goto L45;
        if (Internal.equals(this.player_num, r6.player_num) == false) goto L45;
        if (Internal.equals(this.gameid, r6.gameid) == false) goto L45;
        if (Internal.equals(this.owner_nick, r6.owner_nick) == false) goto L45;
        if (Internal.equals(this.room_type, r6.room_type) == false) goto L45;
        if (this.seat_users.equals(r6.seat_users) == false) goto L45;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L69;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.sex;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.nick;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.avatar;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Float r15 = this.distance;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.relation;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.reason;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.birthday;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.cid;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.owner_id;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.owner_avatar;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.channel_name;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Long r39 = this.player_num;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        String r42 = this.gameid;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        String r45 = this.owner_nick;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        Integer r48 = this.room_type;
        if (r48 == null) goto L67;
        r3 = r48.hashCode();
    L67:
        int r49 = ((r47 + r3) * 37) + this.seat_users.hashCode();
        this.hashCode = r49;
        return r49;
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
    L69:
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
        r0.sex = this.sex.longValue();
        r0.nick = this.nick;
        r0.avatar = this.avatar;
        r0.distance = this.distance.floatValue();
        r0.relation = this.relation.longValue();
        r0.reason = this.reason;
        r0.birthday = this.birthday;
        r0.cid = this.cid;
        r0.owner_id = this.owner_id.longValue();
        r0.owner_avatar = this.owner_avatar;
        r0.channel_name = this.channel_name;
        r0.player_num = this.player_num.longValue();
        r0.gameid = this.gameid;
        r0.owner_nick = this.owner_nick;
        r0.room_type = this.room_type.intValue();
        r0.seat_users = Internal.copyOf(this.seat_users);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
