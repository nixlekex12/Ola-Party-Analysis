package ikxd.pkgame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class PPkGameImPkReq extends AndroidMessage<PPkGameImPkReq, Builder> {
    public static final ProtoAdapter<PPkGameImPkReq> ADAPTER = null;
    public static final Parcelable.Creator<PPkGameImPkReq> CREATOR = null;
    public static final Boolean DEFAULT_B_EXPERIMENT = null;
    public static final Long DEFAULT_FROM_TYPE = null;
    public static final Integer DEFAULT_GAME_DEFEAT_COUNT = null;
    public static final String DEFAULT_GAME_ID = "";
    public static final Long DEFAULT_GAME_VER = null;
    public static final Integer DEFAULT_GOLD_GRADE = null;
    public static final Boolean DEFAULT_IS_GOLD = null;
    public static final Boolean DEFAULT_IS_NEW_USER = null;
    public static final String DEFAULT_MY_NICK = "";
    public static final String DEFAULT_MY_PIC_URL = "";
    public static final Integer DEFAULT_MY_SEX = null;
    public static final Long DEFAULT_TARGET_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean b_experiment;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long from_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer game_defeat_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long game_ver;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer gold_grade;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean is_gold;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public final Boolean is_new_user;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String my_nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String my_pic_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer my_sex;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long target_uid;

    public static final class Builder extends Message.Builder<PPkGameImPkReq, Builder> {
        public boolean b_experiment;
        public long from_type;
        public int game_defeat_count;
        public String game_id;
        public long game_ver;
        public int gold_grade;
        public boolean is_gold;
        public boolean is_new_user;
        public String my_nick;
        public String my_pic_url;
        public int my_sex;
        public long target_uid;

        public Builder() {
        }

        public Builder b_experiment(Boolean r1) {
            this.b_experiment = r1.booleanValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PPkGameImPkReq build() {
            return new PPkGameImPkReq(Long.valueOf(this.target_uid), this.game_id, this.my_nick, this.my_pic_url, Long.valueOf(this.from_type), Integer.valueOf(this.my_sex), Integer.valueOf(this.game_defeat_count), Long.valueOf(this.game_ver), Boolean.valueOf(this.is_new_user), Boolean.valueOf(this.is_gold), Boolean.valueOf(this.b_experiment), Integer.valueOf(this.gold_grade), super.buildUnknownFields());
        }

        public Builder from_type(Long r3) {
            this.from_type = r3.longValue();
            return this;
        }

        public Builder game_defeat_count(Integer r1) {
            this.game_defeat_count = r1.intValue();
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

        public Builder gold_grade(Integer r1) {
            this.gold_grade = r1.intValue();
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

        public Builder my_nick(String r1) {
            this.my_nick = r1;
            return this;
        }

        public Builder my_pic_url(String r1) {
            this.my_pic_url = r1;
            return this;
        }

        public Builder my_sex(Integer r1) {
            this.my_sex = r1.intValue();
            return this;
        }

        public Builder target_uid(Long r3) {
            this.target_uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PPkGameImPkReq> r0 = ProtoAdapter.newMessageAdapter(PPkGameImPkReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TARGET_UID = 0L;
        DEFAULT_FROM_TYPE = 0L;
        DEFAULT_MY_SEX = 0;
        DEFAULT_GAME_DEFEAT_COUNT = 0;
        DEFAULT_GAME_VER = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_IS_NEW_USER = r1;
        DEFAULT_IS_GOLD = r1;
        DEFAULT_B_EXPERIMENT = r1;
        DEFAULT_GOLD_GRADE = 0;
    }

    public PPkGameImPkReq(Long r15, String r16, String r17, String r18, Long r19, Integer r20, Integer r21, Long r22, Boolean r23, Boolean r24, Boolean r25, Integer r26) {
        this(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, ByteString.EMPTY);
    }

    public PPkGameImPkReq(Long r2, String r3, String r4, String r5, Long r6, Integer r7, Integer r8, Long r9, Boolean r10, Boolean r11, Boolean r12, Integer r13, ByteString r14) {
        super(ADAPTER, r14);
        this.target_uid = r2;
        this.game_id = r3;
        this.my_nick = r4;
        this.my_pic_url = r5;
        this.from_type = r6;
        this.my_sex = r7;
        this.game_defeat_count = r8;
        this.game_ver = r9;
        this.is_new_user = r10;
        this.is_gold = r11;
        this.b_experiment = r12;
        this.gold_grade = r13;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PPkGameImPkReq) == true) goto L8;
        return false;
    L8:
        PPkGameImPkReq r6 = (PPkGameImPkReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L35:
        return false;
    L11:
        if (Internal.equals(this.target_uid, r6.target_uid) == false) goto L35;
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L35;
        if (Internal.equals(this.my_nick, r6.my_nick) == false) goto L35;
        if (Internal.equals(this.my_pic_url, r6.my_pic_url) == false) goto L35;
        if (Internal.equals(this.from_type, r6.from_type) == false) goto L35;
        if (Internal.equals(this.my_sex, r6.my_sex) == false) goto L35;
        if (Internal.equals(this.game_defeat_count, r6.game_defeat_count) == false) goto L35;
        if (Internal.equals(this.game_ver, r6.game_ver) == false) goto L35;
        if (Internal.equals(this.is_new_user, r6.is_new_user) == false) goto L35;
        if (Internal.equals(this.is_gold, r6.is_gold) == false) goto L35;
        if (Internal.equals(this.b_experiment, r6.b_experiment) == false) goto L35;
        if (Internal.equals(this.gold_grade, r6.gold_grade) == false) goto L35;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L53;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.target_uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.game_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.my_nick;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.my_pic_url;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.from_type;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.my_sex;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.game_defeat_count;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.game_ver;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Boolean r27 = this.is_new_user;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Boolean r30 = this.is_gold;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Boolean r33 = this.b_experiment;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Integer r36 = this.gold_grade;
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
        r0.target_uid = this.target_uid.longValue();
        r0.game_id = this.game_id;
        r0.my_nick = this.my_nick;
        r0.my_pic_url = this.my_pic_url;
        r0.from_type = this.from_type.longValue();
        r0.my_sex = this.my_sex.intValue();
        r0.game_defeat_count = this.game_defeat_count.intValue();
        r0.game_ver = this.game_ver.longValue();
        r0.is_new_user = this.is_new_user.booleanValue();
        r0.is_gold = this.is_gold.booleanValue();
        r0.b_experiment = this.b_experiment.booleanValue();
        r0.gold_grade = this.gold_grade.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
