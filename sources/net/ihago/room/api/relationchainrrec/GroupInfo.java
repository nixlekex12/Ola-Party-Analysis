package net.ihago.room.api.relationchainrrec;

import android.os.Parcelable;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.api.ConnectionResult;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GroupInfo extends AndroidMessage<GroupInfo, Builder> {
    public static final ProtoAdapter<GroupInfo> ADAPTER = null;
    public static final Parcelable.Creator<GroupInfo> CREATOR = null;
    public static final Integer DEFAULT_ACTIVE_LABEL = null;
    public static final String DEFAULT_BG_URL = "";
    public static final String DEFAULT_BRIEF = "";
    public static final Long DEFAULT_CMEMBER_JOINED = null;
    public static final Long DEFAULT_CMEMBER_TOTAL = null;
    public static final String DEFAULT_COVER_URL = "";
    public static final Long DEFAULT_DIST = null;
    public static final Integer DEFAULT_FIRST_TYPE = null;
    public static final Integer DEFAULT_GROUP_TYPE = null;
    public static final Boolean DEFAULT_HAS_JOINED = null;
    public static final String DEFAULT_ICON_CONTENT = "";
    public static final String DEFAULT_ID = "";
    public static final Boolean DEFAULT_IS_PRIVATE = null;
    public static final Integer DEFAULT_LABEL = null;
    public static final Long DEFAULT_LEVEL = null;
    public static final String DEFAULT_NAME = "";
    public static final Long DEFAULT_OWNER = null;
    public static final Long DEFAULT_RANK_RATE = null;
    public static final String DEFAULT_REC_CONTENT = "";
    public static final Integer DEFAULT_REC_TYPE = null;
    public static final Integer DEFAULT_SECOND_TYPE = null;
    public static final Long DEFAULT_SHOW_PLAYER_NUM = null;
    public static final String DEFAULT_URL = "";
    public static final Long DEFAULT_VERSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = AvailableCode.APP_IS_BACKGROUND_OR_LOCKED)
    public final Integer active_label;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 23)
    public final String bg_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final String brief;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long cmember_joined;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long cmember_total;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String cover_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long dist;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer first_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 18)
    public final List<String> friend_avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 17)
    public final List<String> friend_nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 20)
    public final Integer group_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = AvailableCode.ERROR_ON_ACTIVITY_RESULT)
    public final Boolean has_joined;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 21)
    public final String icon_content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 14)
    public final Boolean is_private;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer label;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = AvailableCode.USER_IGNORE_PREVIOUS_POPUP)
    public final Long level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final List<String> member_avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long owner;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = AvailableCode.ERROR_NO_ACTIVITY)
    public final Long rank_rate;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 24)
    public final String rec_content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 16)
    public final Integer rec_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer second_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 15)
    public final Long show_player_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long version;

    public static final class Builder extends Message.Builder<GroupInfo, Builder> {
        public int active_label;
        public String bg_url;
        public String brief;
        public long cmember_joined;
        public long cmember_total;
        public String cover_url;
        public long dist;
        public int first_type;
        public List<String> friend_avatar;
        public List<String> friend_nick;
        public int group_type;
        public boolean has_joined;
        public String icon_content;
        public String id;
        public boolean is_private;
        public int label;
        public long level;
        public List<String> member_avatar;
        public String name;
        public long owner;
        public long rank_rate;
        public String rec_content;
        public int rec_type;
        public int second_type;
        public long show_player_num;
        public String url;
        public long version;

        public Builder() {
            this.friend_nick = Internal.newMutableList();
            this.friend_avatar = Internal.newMutableList();
            this.member_avatar = Internal.newMutableList();
        }

        public Builder active_label(Integer r1) {
            this.active_label = r1.intValue();
            return this;
        }

        public Builder bg_url(String r1) {
            this.bg_url = r1;
            return this;
        }

        public Builder brief(String r1) {
            this.brief = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GroupInfo build() {
            return new GroupInfo(this, super.buildUnknownFields());
        }

        public Builder cmember_joined(Long r3) {
            this.cmember_joined = r3.longValue();
            return this;
        }

        public Builder cmember_total(Long r3) {
            this.cmember_total = r3.longValue();
            return this;
        }

        public Builder cover_url(String r1) {
            this.cover_url = r1;
            return this;
        }

        public Builder dist(Long r3) {
            this.dist = r3.longValue();
            return this;
        }

        public Builder first_type(Integer r1) {
            this.first_type = r1.intValue();
            return this;
        }

        public Builder friend_avatar(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.friend_avatar = r1;
            return this;
        }

        public Builder friend_nick(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.friend_nick = r1;
            return this;
        }

        public Builder group_type(Integer r1) {
            this.group_type = r1.intValue();
            return this;
        }

        public Builder has_joined(Boolean r1) {
            this.has_joined = r1.booleanValue();
            return this;
        }

        public Builder icon_content(String r1) {
            this.icon_content = r1;
            return this;
        }

        public Builder id(String r1) {
            this.id = r1;
            return this;
        }

        public Builder is_private(Boolean r1) {
            this.is_private = r1.booleanValue();
            return this;
        }

        public Builder label(Integer r1) {
            this.label = r1.intValue();
            return this;
        }

        public Builder level(Long r3) {
            this.level = r3.longValue();
            return this;
        }

        public Builder member_avatar(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.member_avatar = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder owner(Long r3) {
            this.owner = r3.longValue();
            return this;
        }

        public Builder rank_rate(Long r3) {
            this.rank_rate = r3.longValue();
            return this;
        }

        public Builder rec_content(String r1) {
            this.rec_content = r1;
            return this;
        }

        public Builder rec_type(Integer r1) {
            this.rec_type = r1.intValue();
            return this;
        }

        public Builder second_type(Integer r1) {
            this.second_type = r1.intValue();
            return this;
        }

        public Builder show_player_num(Long r3) {
            this.show_player_num = r3.longValue();
            return this;
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }

        public Builder version(Long r3) {
            this.version = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GroupInfo> r0 = ProtoAdapter.newMessageAdapter(GroupInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OWNER = 0L;
        DEFAULT_CMEMBER_TOTAL = 0L;
        DEFAULT_CMEMBER_JOINED = 0L;
        DEFAULT_FIRST_TYPE = 0;
        DEFAULT_SECOND_TYPE = 0;
        DEFAULT_LABEL = 0;
        DEFAULT_VERSION = 0L;
        DEFAULT_DIST = 0L;
        Boolean r2 = Boolean.FALSE;
        DEFAULT_IS_PRIVATE = r2;
        DEFAULT_SHOW_PLAYER_NUM = 0L;
        DEFAULT_REC_TYPE = 0;
        DEFAULT_GROUP_TYPE = 0;
        DEFAULT_HAS_JOINED = r2;
        DEFAULT_RANK_RATE = 0L;
        DEFAULT_LEVEL = 0L;
        DEFAULT_ACTIVE_LABEL = 0;
    }

    public GroupInfo(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.id = r3.id;
        this.cover_url = r3.cover_url;
        this.name = r3.name;
        this.owner = Long.valueOf(r3.owner);
        this.cmember_total = Long.valueOf(r3.cmember_total);
        this.cmember_joined = Long.valueOf(r3.cmember_joined);
        this.first_type = Integer.valueOf(r3.first_type);
        this.second_type = Integer.valueOf(r3.second_type);
        this.label = Integer.valueOf(r3.label);
        this.url = r3.url;
        this.version = Long.valueOf(r3.version);
        this.dist = Long.valueOf(r3.dist);
        this.is_private = Boolean.valueOf(r3.is_private);
        this.show_player_num = Long.valueOf(r3.show_player_num);
        this.rec_type = Integer.valueOf(r3.rec_type);
        this.friend_nick = Internal.immutableCopyOf("friend_nick", r3.friend_nick);
        this.friend_avatar = Internal.immutableCopyOf("friend_avatar", r3.friend_avatar);
        this.member_avatar = Internal.immutableCopyOf("member_avatar", r3.member_avatar);
        this.group_type = Integer.valueOf(r3.group_type);
        this.icon_content = r3.icon_content;
        this.brief = r3.brief;
        this.bg_url = r3.bg_url;
        this.rec_content = r3.rec_content;
        this.has_joined = Boolean.valueOf(r3.has_joined);
        this.rank_rate = Long.valueOf(r3.rank_rate);
        this.level = Long.valueOf(r3.level);
        this.active_label = Integer.valueOf(r3.active_label);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GroupInfo) == true) goto L8;
        return false;
    L8:
        GroupInfo r6 = (GroupInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L65:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L65;
        if (Internal.equals(this.cover_url, r6.cover_url) == false) goto L65;
        if (Internal.equals(this.name, r6.name) == false) goto L65;
        if (Internal.equals(this.owner, r6.owner) == false) goto L65;
        if (Internal.equals(this.cmember_total, r6.cmember_total) == false) goto L65;
        if (Internal.equals(this.cmember_joined, r6.cmember_joined) == false) goto L65;
        if (Internal.equals(this.first_type, r6.first_type) == false) goto L65;
        if (Internal.equals(this.second_type, r6.second_type) == false) goto L65;
        if (Internal.equals(this.label, r6.label) == false) goto L65;
        if (Internal.equals(this.url, r6.url) == false) goto L65;
        if (Internal.equals(this.version, r6.version) == false) goto L65;
        if (Internal.equals(this.dist, r6.dist) == false) goto L65;
        if (Internal.equals(this.is_private, r6.is_private) == false) goto L65;
        if (Internal.equals(this.show_player_num, r6.show_player_num) == false) goto L65;
        if (Internal.equals(this.rec_type, r6.rec_type) == false) goto L65;
        if (this.friend_nick.equals(r6.friend_nick) == false) goto L65;
        if (this.friend_avatar.equals(r6.friend_avatar) == false) goto L65;
        if (this.member_avatar.equals(r6.member_avatar) == false) goto L65;
        if (Internal.equals(this.group_type, r6.group_type) == false) goto L65;
        if (Internal.equals(this.icon_content, r6.icon_content) == false) goto L65;
        if (Internal.equals(this.brief, r6.brief) == false) goto L65;
        if (Internal.equals(this.bg_url, r6.bg_url) == false) goto L65;
        if (Internal.equals(this.rec_content, r6.rec_content) == false) goto L65;
        if (Internal.equals(this.has_joined, r6.has_joined) == false) goto L65;
        if (Internal.equals(this.rank_rate, r6.rank_rate) == false) goto L65;
        if (Internal.equals(this.level, r6.level) == false) goto L65;
        if (Internal.equals(this.active_label, r6.active_label) == false) goto L65;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L101;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.cover_url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.name;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.owner;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.cmember_total;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.cmember_joined;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.first_type;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.second_type;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Integer r27 = this.label;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.url;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Long r33 = this.version;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Long r36 = this.dist;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Boolean r39 = this.is_private;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Long r42 = this.show_player_num;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        Integer r45 = this.rec_type;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (((((((r44 + r46) * 37) + this.friend_nick.hashCode()) * 37) + this.friend_avatar.hashCode()) * 37) + this.member_avatar.hashCode()) * 37;
        Integer r48 = this.group_type;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        String r51 = this.icon_content;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (r50 + r52) * 37;
        String r54 = this.brief;
        if (r54 == null) goto L75;
        int r55 = r54.hashCode();
    L76:
        int r56 = (r53 + r55) * 37;
        String r57 = this.bg_url;
        if (r57 == null) goto L79;
        int r58 = r57.hashCode();
    L80:
        int r59 = (r56 + r58) * 37;
        String r60 = this.rec_content;
        if (r60 == null) goto L83;
        int r61 = r60.hashCode();
    L84:
        int r62 = (r59 + r61) * 37;
        Boolean r63 = this.has_joined;
        if (r63 == null) goto L87;
        int r64 = r63.hashCode();
    L88:
        int r65 = (r62 + r64) * 37;
        Long r66 = this.rank_rate;
        if (r66 == null) goto L91;
        int r67 = r66.hashCode();
    L92:
        int r68 = (r65 + r67) * 37;
        Long r69 = this.level;
        if (r69 == null) goto L95;
        int r70 = r69.hashCode();
    L96:
        int r71 = (r68 + r70) * 37;
        Integer r72 = this.active_label;
        if (r72 == null) goto L99;
        r3 = r72.hashCode();
    L99:
        int r73 = r71 + r3;
        this.hashCode = r73;
        return r73;
    L95:
        r70 = 0;
        goto L96
    L91:
        r67 = 0;
        goto L92
    L87:
        r64 = 0;
        goto L88
    L83:
        r61 = 0;
        goto L84
    L79:
        r58 = 0;
        goto L80
    L75:
        r55 = 0;
        goto L76
    L71:
        r52 = 0;
        goto L72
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
    L101:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.id = this.id;
        r0.cover_url = this.cover_url;
        r0.name = this.name;
        r0.owner = this.owner.longValue();
        r0.cmember_total = this.cmember_total.longValue();
        r0.cmember_joined = this.cmember_joined.longValue();
        r0.first_type = this.first_type.intValue();
        r0.second_type = this.second_type.intValue();
        r0.label = this.label.intValue();
        r0.url = this.url;
        r0.version = this.version.longValue();
        r0.dist = this.dist.longValue();
        r0.is_private = this.is_private.booleanValue();
        r0.show_player_num = this.show_player_num.longValue();
        r0.rec_type = this.rec_type.intValue();
        r0.friend_nick = Internal.copyOf(this.friend_nick);
        r0.friend_avatar = Internal.copyOf(this.friend_avatar);
        r0.member_avatar = Internal.copyOf(this.member_avatar);
        r0.group_type = this.group_type.intValue();
        r0.icon_content = this.icon_content;
        r0.brief = this.brief;
        r0.bg_url = this.bg_url;
        r0.rec_content = this.rec_content;
        r0.has_joined = this.has_joined.booleanValue();
        r0.rank_rate = this.rank_rate.longValue();
        r0.level = this.level.longValue();
        r0.active_label = this.active_label.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
