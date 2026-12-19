package net.ihago.room.srv.teamupmatch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GangUpPlayer extends AndroidMessage<GangUpPlayer, Builder> {
    public static final ProtoAdapter<GangUpPlayer> ADAPTER = null;
    public static final Parcelable.Creator<GangUpPlayer> CREATOR = null;
    public static final Integer DEFAULT_AGE = null;
    public static final String DEFAULT_AVATAR = "";
    public static final String DEFAULT_CITY = "";
    public static final String DEFAULT_GID = "";
    public static final String DEFAULT_NICKNAME = "";
    public static final Boolean DEFAULT_ONLINE = null;
    public static final String DEFAULT_RANK_TITLE = "";
    public static final Integer DEFAULT_RECENT_PLAY_TIME = null;
    public static final Integer DEFAULT_RECENT_RESERVED_COUNT = null;
    public static final Long DEFAULT_SEX = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer age;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String city;

    @WireField(adapter = "net.ihago.room.srv.teamupmatch.GameInfo#ADAPTER", tag = 11)
    public final GameInfo game_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String nickname;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 12)
    public final Boolean online;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String rank_title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer recent_play_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer recent_reserved_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long sex;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long uid;

    public static final class Builder extends Message.Builder<GangUpPlayer, Builder> {
        public int age;
        public String avatar;
        public String city;
        public GameInfo game_info;
        public String gid;
        public String nickname;
        public boolean online;
        public String rank_title;
        public int recent_play_time;
        public int recent_reserved_count;
        public long sex;
        public long uid;

        public Builder() {
        }

        public Builder age(Integer r1) {
            this.age = r1.intValue();
            return this;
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
        public GangUpPlayer build() {
            return new GangUpPlayer(this.avatar, this.nickname, Long.valueOf(this.uid), Long.valueOf(this.sex), Integer.valueOf(this.age), this.gid, this.rank_title, this.city, Integer.valueOf(this.recent_play_time), Integer.valueOf(this.recent_reserved_count), this.game_info, Boolean.valueOf(this.online), super.buildUnknownFields());
        }

        public Builder city(String r1) {
            this.city = r1;
            return this;
        }

        public Builder game_info(GameInfo r1) {
            this.game_info = r1;
            return this;
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }

        public Builder nickname(String r1) {
            this.nickname = r1;
            return this;
        }

        public Builder online(Boolean r1) {
            this.online = r1.booleanValue();
            return this;
        }

        public Builder rank_title(String r1) {
            this.rank_title = r1;
            return this;
        }

        public Builder recent_play_time(Integer r1) {
            this.recent_play_time = r1.intValue();
            return this;
        }

        public Builder recent_reserved_count(Integer r1) {
            this.recent_reserved_count = r1.intValue();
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
        ProtoAdapter<GangUpPlayer> r0 = ProtoAdapter.newMessageAdapter(GangUpPlayer.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_SEX = 0L;
        DEFAULT_AGE = 0;
        DEFAULT_RECENT_PLAY_TIME = 0;
        DEFAULT_RECENT_RESERVED_COUNT = 0;
        DEFAULT_ONLINE = Boolean.FALSE;
    }

    public GangUpPlayer(String r15, String r16, Long r17, Long r18, Integer r19, String r20, String r21, String r22, Integer r23, Integer r24, GameInfo r25, Boolean r26) {
        this(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, ByteString.EMPTY);
    }

    public GangUpPlayer(String r2, String r3, Long r4, Long r5, Integer r6, String r7, String r8, String r9, Integer r10, Integer r11, GameInfo r12, Boolean r13, ByteString r14) {
        super(ADAPTER, r14);
        this.avatar = r2;
        this.nickname = r3;
        this.uid = r4;
        this.sex = r5;
        this.age = r6;
        this.gid = r7;
        this.rank_title = r8;
        this.city = r9;
        this.recent_play_time = r10;
        this.recent_reserved_count = r11;
        this.game_info = r12;
        this.online = r13;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GangUpPlayer) == true) goto L8;
        return false;
    L8:
        GangUpPlayer r6 = (GangUpPlayer) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L35:
        return false;
    L11:
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L35;
        if (Internal.equals(this.nickname, r6.nickname) == false) goto L35;
        if (Internal.equals(this.uid, r6.uid) == false) goto L35;
        if (Internal.equals(this.sex, r6.sex) == false) goto L35;
        if (Internal.equals(this.age, r6.age) == false) goto L35;
        if (Internal.equals(this.gid, r6.gid) == false) goto L35;
        if (Internal.equals(this.rank_title, r6.rank_title) == false) goto L35;
        if (Internal.equals(this.city, r6.city) == false) goto L35;
        if (Internal.equals(this.recent_play_time, r6.recent_play_time) == false) goto L35;
        if (Internal.equals(this.recent_reserved_count, r6.recent_reserved_count) == false) goto L35;
        if (Internal.equals(this.game_info, r6.game_info) == false) goto L35;
        if (Internal.equals(this.online, r6.online) == false) goto L35;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L53;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.avatar;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.nickname;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.uid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.sex;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.age;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.gid;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.rank_title;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.city;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Integer r27 = this.recent_play_time;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Integer r30 = this.recent_reserved_count;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        GameInfo r33 = this.game_info;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Boolean r36 = this.online;
        if (r36 == null) goto L51;
        r3 = r36.hashCode();
    L51:
        int r37 = r35 + r3;
        this.hashCode = r37;
        return r37;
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
    L53:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.avatar = this.avatar;
        r0.nickname = this.nickname;
        r0.uid = this.uid.longValue();
        r0.sex = this.sex.longValue();
        r0.age = this.age.intValue();
        r0.gid = this.gid;
        r0.rank_title = this.rank_title;
        r0.city = this.city;
        r0.recent_play_time = this.recent_play_time.intValue();
        r0.recent_reserved_count = this.recent_reserved_count.intValue();
        r0.game_info = this.game_info;
        r0.online = this.online.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
