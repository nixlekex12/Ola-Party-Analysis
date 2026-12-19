package net.ihago.room.srv.follow;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NoticeUserInfo extends AndroidMessage<NoticeUserInfo, Builder> {
    public static final ProtoAdapter<NoticeUserInfo> ADAPTER = null;
    public static final Parcelable.Creator<NoticeUserInfo> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final Integer DEFAULT_GENDER = null;
    public static final String DEFAULT_GID = "";
    public static final Boolean DEFAULT_IS_FOLLOWED = null;
    public static final Boolean DEFAULT_IS_FRIENDS = null;
    public static final String DEFAULT_NICK = "";
    public static final Boolean DEFAULT_ON_SEAT = null;
    public static final String DEFAULT_ROOM_ID = "";
    public static final Long DEFAULT_ROOM_MODE = null;
    public static final String DEFAULT_ROOM_NAME = "";
    public static final Long DEFAULT_ROOM_OWNER = null;
    public static final Long DEFAULT_ROOM_PLAYER_NUM = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public final Integer gender;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public final Boolean is_followed;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 14)
    public final Boolean is_friends;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean on_seat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String room_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long room_mode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String room_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long room_owner;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long room_player_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 9)
    public final List<String> tags;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<NoticeUserInfo, Builder> {
        public String avatar;
        public int gender;
        public String gid;
        public boolean is_followed;
        public boolean is_friends;
        public String nick;
        public boolean on_seat;
        public String room_id;
        public long room_mode;
        public String room_name;
        public long room_owner;
        public long room_player_num;
        public List<String> tags;
        public long uid;

        public Builder() {
            this.tags = Internal.newMutableList();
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
        public NoticeUserInfo build() {
            return new NoticeUserInfo(Long.valueOf(this.uid), Boolean.valueOf(this.on_seat), this.room_id, this.room_name, Long.valueOf(this.room_player_num), Long.valueOf(this.room_owner), Long.valueOf(this.room_mode), Boolean.valueOf(this.is_followed), this.tags, this.gid, this.nick, this.avatar, Integer.valueOf(this.gender), Boolean.valueOf(this.is_friends), super.buildUnknownFields());
        }

        public Builder gender(Integer r1) {
            this.gender = r1.intValue();
            return this;
        }

        public Builder gid(String r1) {
            this.gid = r1;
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

        public Builder nick(String r1) {
            this.nick = r1;
            return this;
        }

        public Builder on_seat(Boolean r1) {
            this.on_seat = r1.booleanValue();
            return this;
        }

        public Builder room_id(String r1) {
            this.room_id = r1;
            return this;
        }

        public Builder room_mode(Long r3) {
            this.room_mode = r3.longValue();
            return this;
        }

        public Builder room_name(String r1) {
            this.room_name = r1;
            return this;
        }

        public Builder room_owner(Long r3) {
            this.room_owner = r3.longValue();
            return this;
        }

        public Builder room_player_num(Long r3) {
            this.room_player_num = r3.longValue();
            return this;
        }

        public Builder tags(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.tags = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<NoticeUserInfo> r0 = ProtoAdapter.newMessageAdapter(NoticeUserInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_ON_SEAT = r1;
        DEFAULT_ROOM_PLAYER_NUM = 0L;
        DEFAULT_ROOM_OWNER = 0L;
        DEFAULT_ROOM_MODE = 0L;
        DEFAULT_IS_FOLLOWED = r1;
        DEFAULT_GENDER = 0;
        DEFAULT_IS_FRIENDS = r1;
    }

    public NoticeUserInfo(Long r17, Boolean r18, String r19, String r20, Long r21, Long r22, Long r23, Boolean r24, List<String> r25, String r26, String r27, String r28, Integer r29, Boolean r30) {
        this(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, ByteString.EMPTY);
    }

    public NoticeUserInfo(Long r4, Boolean r5, String r6, String r7, Long r8, Long r9, Long r10, Boolean r11, List<String> r12, String r13, String r14, String r15, Integer r16, Boolean r17, ByteString r18) {
        super(ADAPTER, r18);
        this.uid = r4;
        this.on_seat = r5;
        this.room_id = r6;
        this.room_name = r7;
        this.room_player_num = r8;
        this.room_owner = r9;
        this.room_mode = r10;
        this.is_followed = r11;
        this.tags = Internal.immutableCopyOf("tags", r12);
        this.gid = r13;
        this.nick = r14;
        this.avatar = r15;
        this.gender = r16;
        this.is_friends = r17;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NoticeUserInfo) == true) goto L8;
        return false;
    L8:
        NoticeUserInfo r6 = (NoticeUserInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L39:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L39;
        if (Internal.equals(this.on_seat, r6.on_seat) == false) goto L39;
        if (Internal.equals(this.room_id, r6.room_id) == false) goto L39;
        if (Internal.equals(this.room_name, r6.room_name) == false) goto L39;
        if (Internal.equals(this.room_player_num, r6.room_player_num) == false) goto L39;
        if (Internal.equals(this.room_owner, r6.room_owner) == false) goto L39;
        if (Internal.equals(this.room_mode, r6.room_mode) == false) goto L39;
        if (Internal.equals(this.is_followed, r6.is_followed) == false) goto L39;
        if (this.tags.equals(r6.tags) == false) goto L39;
        if (Internal.equals(this.gid, r6.gid) == false) goto L39;
        if (Internal.equals(this.nick, r6.nick) == false) goto L39;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L39;
        if (Internal.equals(this.gender, r6.gender) == false) goto L39;
        if (Internal.equals(this.is_friends, r6.is_friends) == false) goto L39;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L57;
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
        String r9 = this.room_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.room_name;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.room_player_num;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.room_owner;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.room_mode;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Boolean r24 = this.is_followed;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (((r23 + r25) * 37) + this.tags.hashCode()) * 37;
        String r27 = this.gid;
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
        Boolean r39 = this.is_friends;
        if (r39 == null) goto L55;
        r3 = r39.hashCode();
    L55:
        int r40 = r38 + r3;
        this.hashCode = r40;
        return r40;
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
    L57:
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
        r0.room_id = this.room_id;
        r0.room_name = this.room_name;
        r0.room_player_num = this.room_player_num.longValue();
        r0.room_owner = this.room_owner.longValue();
        r0.room_mode = this.room_mode.longValue();
        r0.is_followed = this.is_followed.booleanValue();
        r0.tags = Internal.copyOf(this.tags);
        r0.gid = this.gid;
        r0.nick = this.nick;
        r0.avatar = this.avatar;
        r0.gender = this.gender.intValue();
        r0.is_friends = this.is_friends.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
