package net.ihago.channel.srv.edge;

import android.os.Parcelable;
import com.huawei.hms.api.ConnectionResult;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import net.ihago.base.tag.Tag;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NoticeChannelInfo extends AndroidMessage<NoticeChannelInfo, Builder> {
    public static final ProtoAdapter<NoticeChannelInfo> ADAPTER = null;
    public static final Parcelable.Creator<NoticeChannelInfo> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final String DEFAULT_CHANNEL_ID = "";
    public static final String DEFAULT_CHANNEL_NAME = "";
    public static final Integer DEFAULT_GENDER = null;
    public static final Boolean DEFAULT_IS_FOLLOWED = null;
    public static final Boolean DEFAULT_IS_FRIENDS = null;
    public static final Boolean DEFAULT_IS_VIDEO_OPEN = null;
    public static final Long DEFAULT_MODE = null;
    public static final String DEFAULT_NICK = "";
    public static final Long DEFAULT_OFFLINE_AT = null;
    public static final Boolean DEFAULT_ON_SEAT = null;
    public static final Long DEFAULT_OWNER = null;
    public static final Integer DEFAULT_PLAYER_NUM = null;
    public static final String DEFAULT_PLUGIN_ID = "";
    public static final Integer DEFAULT_PLUGIN_TYPE = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String channel_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String channel_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public final Integer gender;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public final Boolean is_followed;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 16)
    public final Boolean is_friends;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 17)
    public final Boolean is_video_open;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long mode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 18)
    public final Long offline_at;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean on_seat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long owner;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer player_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String plugin_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 14)
    public final Integer plugin_type;

    @WireField(adapter = "net.ihago.channel.srv.edge.NoticeChannelRoomInnerUser#ADAPTER", label = WireField.Label.REPEATED, tag = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final List<NoticeChannelRoomInnerUser> room_users;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 9)
    public final List<Integer> tags;

    @WireField(adapter = "net.ihago.base.tag.Tag#ADAPTER", label = WireField.Label.REPEATED, tag = 15)
    public final List<Tag> ttags;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<NoticeChannelInfo, Builder> {
        public String avatar;
        public String channel_id;
        public String channel_name;
        public int gender;
        public boolean is_followed;
        public boolean is_friends;
        public boolean is_video_open;
        public long mode;
        public String nick;
        public long offline_at;
        public boolean on_seat;
        public long owner;
        public int player_num;
        public String plugin_id;
        public int plugin_type;
        public List<NoticeChannelRoomInnerUser> room_users;
        public List<Integer> tags;
        public List<Tag> ttags;
        public long uid;

        public Builder() {
            this.tags = Internal.newMutableList();
            this.ttags = Internal.newMutableList();
            this.room_users = Internal.newMutableList();
        }

        public Builder avatar(String r1) {
            this.avatar = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NoticeChannelInfo build() {
            return new NoticeChannelInfo(this, super.buildUnknownFields());
        }

        public Builder channel_id(String r1) {
            this.channel_id = r1;
            return this;
        }

        public Builder channel_name(String r1) {
            this.channel_name = r1;
            return this;
        }

        public Builder gender(Integer r1) {
            this.gender = r1.intValue();
            return this;
        }

        public Builder is_followed(Boolean r1) {
            this.is_followed = r1.booleanValue();
            return this;
        }

        public Builder is_friends(Boolean r1) {
            this.is_friends = r1.booleanValue();
            return this;
        }

        public Builder is_video_open(Boolean r1) {
            this.is_video_open = r1.booleanValue();
            return this;
        }

        public Builder mode(Long r3) {
            this.mode = r3.longValue();
            return this;
        }

        public Builder nick(String r1) {
            this.nick = r1;
            return this;
        }

        public Builder offline_at(Long r3) {
            this.offline_at = r3.longValue();
            return this;
        }

        public Builder on_seat(Boolean r1) {
            this.on_seat = r1.booleanValue();
            return this;
        }

        public Builder owner(Long r3) {
            this.owner = r3.longValue();
            return this;
        }

        public Builder player_num(Integer r1) {
            this.player_num = r1.intValue();
            return this;
        }

        public Builder plugin_id(String r1) {
            this.plugin_id = r1;
            return this;
        }

        public Builder plugin_type(Integer r1) {
            this.plugin_type = r1.intValue();
            return this;
        }

        public Builder room_users(List<NoticeChannelRoomInnerUser> r1) {
            Internal.checkElementsNotNull(r1);
            this.room_users = r1;
            return this;
        }

        public Builder tags(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.tags = r1;
            return this;
        }

        public Builder ttags(List<Tag> r1) {
            Internal.checkElementsNotNull(r1);
            this.ttags = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<NoticeChannelInfo> r0 = ProtoAdapter.newMessageAdapter(NoticeChannelInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_ON_SEAT = r1;
        DEFAULT_PLAYER_NUM = 0;
        DEFAULT_OWNER = 0L;
        DEFAULT_MODE = 0L;
        DEFAULT_IS_FOLLOWED = r1;
        DEFAULT_GENDER = 0;
        DEFAULT_PLUGIN_TYPE = 0;
        DEFAULT_IS_FRIENDS = r1;
        DEFAULT_IS_VIDEO_OPEN = r1;
        DEFAULT_OFFLINE_AT = 0L;
    }

    public NoticeChannelInfo(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.uid = Long.valueOf(r3.uid);
        this.on_seat = Boolean.valueOf(r3.on_seat);
        this.channel_id = r3.channel_id;
        this.channel_name = r3.channel_name;
        this.player_num = Integer.valueOf(r3.player_num);
        this.owner = Long.valueOf(r3.owner);
        this.mode = Long.valueOf(r3.mode);
        this.is_followed = Boolean.valueOf(r3.is_followed);
        this.tags = Internal.immutableCopyOf("tags", r3.tags);
        this.plugin_id = r3.plugin_id;
        this.nick = r3.nick;
        this.avatar = r3.avatar;
        this.gender = Integer.valueOf(r3.gender);
        this.plugin_type = Integer.valueOf(r3.plugin_type);
        this.ttags = Internal.immutableCopyOf("ttags", r3.ttags);
        this.is_friends = Boolean.valueOf(r3.is_friends);
        this.is_video_open = Boolean.valueOf(r3.is_video_open);
        this.offline_at = Long.valueOf(r3.offline_at);
        this.room_users = Internal.immutableCopyOf("room_users", r3.room_users);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NoticeChannelInfo) == true) goto L8;
        return false;
    L8:
        NoticeChannelInfo r6 = (NoticeChannelInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L49:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L49;
        if (Internal.equals(this.on_seat, r6.on_seat) == false) goto L49;
        if (Internal.equals(this.channel_id, r6.channel_id) == false) goto L49;
        if (Internal.equals(this.channel_name, r6.channel_name) == false) goto L49;
        if (Internal.equals(this.player_num, r6.player_num) == false) goto L49;
        if (Internal.equals(this.owner, r6.owner) == false) goto L49;
        if (Internal.equals(this.mode, r6.mode) == false) goto L49;
        if (Internal.equals(this.is_followed, r6.is_followed) == false) goto L49;
        if (this.tags.equals(r6.tags) == false) goto L49;
        if (Internal.equals(this.plugin_id, r6.plugin_id) == false) goto L49;
        if (Internal.equals(this.nick, r6.nick) == false) goto L49;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L49;
        if (Internal.equals(this.gender, r6.gender) == false) goto L49;
        if (Internal.equals(this.plugin_type, r6.plugin_type) == false) goto L49;
        if (this.ttags.equals(r6.ttags) == false) goto L49;
        if (Internal.equals(this.is_friends, r6.is_friends) == false) goto L49;
        if (Internal.equals(this.is_video_open, r6.is_video_open) == false) goto L49;
        if (Internal.equals(this.offline_at, r6.offline_at) == false) goto L49;
        if (this.room_users.equals(r6.room_users) == false) goto L49;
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
        Boolean r6 = this.on_seat;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.channel_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.channel_name;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.player_num;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.owner;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.mode;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Boolean r24 = this.is_followed;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (((r23 + r25) * 37) + this.tags.hashCode()) * 37;
        String r27 = this.plugin_id;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.nick;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.avatar;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Integer r36 = this.gender;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Integer r39 = this.plugin_type;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (((r38 + r40) * 37) + this.ttags.hashCode()) * 37;
        Boolean r42 = this.is_friends;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        Boolean r45 = this.is_video_open;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        Long r48 = this.offline_at;
        if (r48 == null) goto L67;
        r3 = r48.hashCode();
    L67:
        int r49 = ((r47 + r3) * 37) + this.room_users.hashCode();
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
        r0.on_seat = this.on_seat.booleanValue();
        r0.channel_id = this.channel_id;
        r0.channel_name = this.channel_name;
        r0.player_num = this.player_num.intValue();
        r0.owner = this.owner.longValue();
        r0.mode = this.mode.longValue();
        r0.is_followed = this.is_followed.booleanValue();
        r0.tags = Internal.copyOf(this.tags);
        r0.plugin_id = this.plugin_id;
        r0.nick = this.nick;
        r0.avatar = this.avatar;
        r0.gender = this.gender.intValue();
        r0.plugin_type = this.plugin_type.intValue();
        r0.ttags = Internal.copyOf(this.ttags);
        r0.is_friends = this.is_friends.booleanValue();
        r0.is_video_open = this.is_video_open.booleanValue();
        r0.offline_at = this.offline_at.longValue();
        r0.room_users = Internal.copyOf(this.room_users);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
