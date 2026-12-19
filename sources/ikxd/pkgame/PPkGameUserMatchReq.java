package ikxd.pkgame;

import android.os.Parcelable;
import com.huawei.hms.api.ConnectionResult;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class PPkGameUserMatchReq extends AndroidMessage<PPkGameUserMatchReq, Builder> {
    public static final ProtoAdapter<PPkGameUserMatchReq> ADAPTER = null;
    public static final Parcelable.Creator<PPkGameUserMatchReq> CREATOR = null;
    public static final Long DEFAULT_AGE = null;
    public static final Long DEFAULT_AI_UID = null;
    public static final String DEFAULT_AVATAR_URL = "";
    public static final String DEFAULT_BIRTHDAY = "";
    public static final Boolean DEFAULT_CLIENT_RANDOM = null;
    public static final Long DEFAULT_GAME_DEFEAT_COUNT = null;
    public static final String DEFAULT_GAME_ID = "";
    public static final Long DEFAULT_GAME_VER = null;
    public static final Long DEFAULT_GOLD_BALANCE = null;
    public static final Integer DEFAULT_GOLD_GRADE = null;
    public static final Long DEFAULT_GOLD_TIMES = null;
    public static final Boolean DEFAULT_IS_FIRST_PLAY = null;
    public static final Boolean DEFAULT_IS_GOLD = null;
    public static final Boolean DEFAULT_IS_NEW_USER = null;
    public static final Float DEFAULT_LATITUDE = null;
    public static final Float DEFAULT_LONGITUDE = null;
    public static final Boolean DEFAULT_MATCH_AI = null;
    public static final String DEFAULT_NICK = "";
    public static final String DEFAULT_PK_ID = "";
    public static final Long DEFAULT_SEX = null;
    public static final String DEFAULT_SOURCE = "";
    public static final Long DEFAULT_TARGET_SEX = null;
    public static final Long DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long age;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 18)
    public final Long ai_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String avatar_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final String birthday;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public final Boolean client_random;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long game_defeat_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long game_ver;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 20)
    public final Long gold_balance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 23)
    public final Integer gold_grade;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final Long gold_times;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean is_first_play;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 17)
    public final Boolean is_gold;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 13)
    public final Boolean is_new_user;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 4)
    public final Float latitude;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 3)
    public final Float longitude;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 16)
    public final Boolean match_ai;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String pk_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long sex;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 21)
    public final String source;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long target_sex;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long type;

    public static final class Builder extends Message.Builder<PPkGameUserMatchReq, Builder> {
        public long age;
        public long ai_uid;
        public String avatar_url;
        public String birthday;
        public boolean client_random;
        public long game_defeat_count;
        public String game_id;
        public long game_ver;
        public long gold_balance;
        public int gold_grade;
        public long gold_times;
        public boolean is_first_play;
        public boolean is_gold;
        public boolean is_new_user;
        public float latitude;
        public float longitude;
        public boolean match_ai;
        public String nick;
        public String pk_id;
        public long sex;
        public String source;
        public long target_sex;
        public long type;

        public Builder() {
        }

        public Builder age(Long r3) {
            this.age = r3.longValue();
            return this;
        }

        public Builder ai_uid(Long r3) {
            this.ai_uid = r3.longValue();
            return this;
        }

        public Builder avatar_url(String r1) {
            this.avatar_url = r1;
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
        public PPkGameUserMatchReq build() {
            return new PPkGameUserMatchReq(this, super.buildUnknownFields());
        }

        public Builder client_random(Boolean r1) {
            this.client_random = r1.booleanValue();
            return this;
        }

        public Builder game_defeat_count(Long r3) {
            this.game_defeat_count = r3.longValue();
            return this;
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder game_ver(Long r3) {
            this.game_ver = r3.longValue();
            return this;
        }

        public Builder gold_balance(Long r3) {
            this.gold_balance = r3.longValue();
            return this;
        }

        public Builder gold_grade(Integer r1) {
            this.gold_grade = r1.intValue();
            return this;
        }

        public Builder gold_times(Long r3) {
            this.gold_times = r3.longValue();
            return this;
        }

        public Builder is_first_play(Boolean r1) {
            this.is_first_play = r1.booleanValue();
            return this;
        }

        public Builder is_gold(Boolean r1) {
            this.is_gold = r1.booleanValue();
            return this;
        }

        public Builder is_new_user(Boolean r1) {
            this.is_new_user = r1.booleanValue();
            return this;
        }

        public Builder latitude(Float r1) {
            this.latitude = r1.floatValue();
            return this;
        }

        public Builder longitude(Float r1) {
            this.longitude = r1.floatValue();
            return this;
        }

        public Builder match_ai(Boolean r1) {
            this.match_ai = r1.booleanValue();
            return this;
        }

        public Builder nick(String r1) {
            this.nick = r1;
            return this;
        }

        public Builder pk_id(String r1) {
            this.pk_id = r1;
            return this;
        }

        public Builder sex(Long r3) {
            this.sex = r3.longValue();
            return this;
        }

        public Builder source(String r1) {
            this.source = r1;
            return this;
        }

        public Builder target_sex(Long r3) {
            this.target_sex = r3.longValue();
            return this;
        }

        public Builder type(Long r3) {
            this.type = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PPkGameUserMatchReq> r0 = ProtoAdapter.newMessageAdapter(PPkGameUserMatchReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEX = 0L;
        DEFAULT_AGE = 0L;
        Float r1 = Float.valueOf(0.0f);
        DEFAULT_LONGITUDE = r1;
        DEFAULT_LATITUDE = r1;
        DEFAULT_TYPE = 0L;
        Boolean r2 = Boolean.FALSE;
        DEFAULT_CLIENT_RANDOM = r2;
        DEFAULT_GAME_DEFEAT_COUNT = 0L;
        DEFAULT_IS_FIRST_PLAY = r2;
        DEFAULT_GAME_VER = 0L;
        DEFAULT_IS_NEW_USER = r2;
        DEFAULT_TARGET_SEX = 0L;
        DEFAULT_MATCH_AI = r2;
        DEFAULT_IS_GOLD = r2;
        DEFAULT_AI_UID = 0L;
        DEFAULT_GOLD_TIMES = 0L;
        DEFAULT_GOLD_BALANCE = 0L;
        DEFAULT_GOLD_GRADE = 0;
    }

    public PPkGameUserMatchReq(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.sex = Long.valueOf(r3.sex);
        this.age = Long.valueOf(r3.age);
        this.longitude = Float.valueOf(r3.longitude);
        this.latitude = Float.valueOf(r3.latitude);
        this.game_id = r3.game_id;
        this.nick = r3.nick;
        this.avatar_url = r3.avatar_url;
        this.type = Long.valueOf(r3.type);
        this.client_random = Boolean.valueOf(r3.client_random);
        this.game_defeat_count = Long.valueOf(r3.game_defeat_count);
        this.is_first_play = Boolean.valueOf(r3.is_first_play);
        this.game_ver = Long.valueOf(r3.game_ver);
        this.is_new_user = Boolean.valueOf(r3.is_new_user);
        this.target_sex = Long.valueOf(r3.target_sex);
        this.pk_id = r3.pk_id;
        this.match_ai = Boolean.valueOf(r3.match_ai);
        this.is_gold = Boolean.valueOf(r3.is_gold);
        this.ai_uid = Long.valueOf(r3.ai_uid);
        this.gold_times = Long.valueOf(r3.gold_times);
        this.gold_balance = Long.valueOf(r3.gold_balance);
        this.source = r3.source;
        this.birthday = r3.birthday;
        this.gold_grade = Integer.valueOf(r3.gold_grade);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PPkGameUserMatchReq) == true) goto L8;
        return false;
    L8:
        PPkGameUserMatchReq r6 = (PPkGameUserMatchReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L57:
        return false;
    L11:
        if (Internal.equals(this.sex, r6.sex) == false) goto L57;
        if (Internal.equals(this.age, r6.age) == false) goto L57;
        if (Internal.equals(this.longitude, r6.longitude) == false) goto L57;
        if (Internal.equals(this.latitude, r6.latitude) == false) goto L57;
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L57;
        if (Internal.equals(this.nick, r6.nick) == false) goto L57;
        if (Internal.equals(this.avatar_url, r6.avatar_url) == false) goto L57;
        if (Internal.equals(this.type, r6.type) == false) goto L57;
        if (Internal.equals(this.client_random, r6.client_random) == false) goto L57;
        if (Internal.equals(this.game_defeat_count, r6.game_defeat_count) == false) goto L57;
        if (Internal.equals(this.is_first_play, r6.is_first_play) == false) goto L57;
        if (Internal.equals(this.game_ver, r6.game_ver) == false) goto L57;
        if (Internal.equals(this.is_new_user, r6.is_new_user) == false) goto L57;
        if (Internal.equals(this.target_sex, r6.target_sex) == false) goto L57;
        if (Internal.equals(this.pk_id, r6.pk_id) == false) goto L57;
        if (Internal.equals(this.match_ai, r6.match_ai) == false) goto L57;
        if (Internal.equals(this.is_gold, r6.is_gold) == false) goto L57;
        if (Internal.equals(this.ai_uid, r6.ai_uid) == false) goto L57;
        if (Internal.equals(this.gold_times, r6.gold_times) == false) goto L57;
        if (Internal.equals(this.gold_balance, r6.gold_balance) == false) goto L57;
        if (Internal.equals(this.source, r6.source) == false) goto L57;
        if (Internal.equals(this.birthday, r6.birthday) == false) goto L57;
        if (Internal.equals(this.gold_grade, r6.gold_grade) == false) goto L57;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L97;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.sex;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.age;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Float r9 = this.longitude;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Float r12 = this.latitude;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.game_id;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.nick;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.avatar_url;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.type;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Boolean r27 = this.client_random;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.game_defeat_count;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Boolean r33 = this.is_first_play;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Long r36 = this.game_ver;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Boolean r39 = this.is_new_user;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Long r42 = this.target_sex;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        String r45 = this.pk_id;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        Boolean r48 = this.match_ai;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        Boolean r51 = this.is_gold;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (r50 + r52) * 37;
        Long r54 = this.ai_uid;
        if (r54 == null) goto L75;
        int r55 = r54.hashCode();
    L76:
        int r56 = (r53 + r55) * 37;
        Long r57 = this.gold_times;
        if (r57 == null) goto L79;
        int r58 = r57.hashCode();
    L80:
        int r59 = (r56 + r58) * 37;
        Long r60 = this.gold_balance;
        if (r60 == null) goto L83;
        int r61 = r60.hashCode();
    L84:
        int r62 = (r59 + r61) * 37;
        String r63 = this.source;
        if (r63 == null) goto L87;
        int r64 = r63.hashCode();
    L88:
        int r65 = (r62 + r64) * 37;
        String r66 = this.birthday;
        if (r66 == null) goto L91;
        int r67 = r66.hashCode();
    L92:
        int r68 = (r65 + r67) * 37;
        Integer r69 = this.gold_grade;
        if (r69 == null) goto L95;
        r3 = r69.hashCode();
    L95:
        int r70 = r68 + r3;
        this.hashCode = r70;
        return r70;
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
    L97:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.sex = this.sex.longValue();
        r0.age = this.age.longValue();
        r0.longitude = this.longitude.floatValue();
        r0.latitude = this.latitude.floatValue();
        r0.game_id = this.game_id;
        r0.nick = this.nick;
        r0.avatar_url = this.avatar_url;
        r0.type = this.type.longValue();
        r0.client_random = this.client_random.booleanValue();
        r0.game_defeat_count = this.game_defeat_count.longValue();
        r0.is_first_play = this.is_first_play.booleanValue();
        r0.game_ver = this.game_ver.longValue();
        r0.is_new_user = this.is_new_user.booleanValue();
        r0.target_sex = this.target_sex.longValue();
        r0.pk_id = this.pk_id;
        r0.match_ai = this.match_ai.booleanValue();
        r0.is_gold = this.is_gold.booleanValue();
        r0.ai_uid = this.ai_uid.longValue();
        r0.gold_times = this.gold_times.longValue();
        r0.gold_balance = this.gold_balance.longValue();
        r0.source = this.source;
        r0.birthday = this.birthday;
        r0.gold_grade = this.gold_grade.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
