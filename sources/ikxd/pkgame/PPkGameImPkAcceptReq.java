package ikxd.pkgame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class PPkGameImPkAcceptReq extends AndroidMessage<PPkGameImPkAcceptReq, Builder> {
    public static final ProtoAdapter<PPkGameImPkAcceptReq> ADAPTER = null;
    public static final Parcelable.Creator<PPkGameImPkAcceptReq> CREATOR = null;
    public static final Boolean DEFAULT_ACCEPT = null;
    public static final Long DEFAULT_GAME_VER = null;
    public static final Integer DEFAULT_GOLD_GRADE = null;
    public static final Boolean DEFAULT_IS_GOLD = null;
    public static final Boolean DEFAULT_IS_NEW_USER = null;
    public static final String DEFAULT_MY_NICK = "";
    public static final String DEFAULT_MY_PIC_URL = "";
    public static final Integer DEFAULT_MY_SEX = null;
    public static final String DEFAULT_PK_ID = "";
    public static final Integer DEFAULT_REFUSE_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean accept;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long game_ver;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer gold_grade;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public final Boolean is_gold;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public final Boolean is_new_user;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String my_nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String my_pic_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer my_sex;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String pk_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer refuse_type;

    public static final class Builder extends Message.Builder<PPkGameImPkAcceptReq, Builder> {
        public boolean accept;
        public long game_ver;
        public int gold_grade;
        public boolean is_gold;
        public boolean is_new_user;
        public String my_nick;
        public String my_pic_url;
        public int my_sex;
        public String pk_id;
        public int refuse_type;

        public Builder() {
        }

        public Builder accept(Boolean r1) {
            this.accept = r1.booleanValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PPkGameImPkAcceptReq build() {
            return new PPkGameImPkAcceptReq(this.pk_id, Boolean.valueOf(this.accept), this.my_nick, this.my_pic_url, Integer.valueOf(this.my_sex), Integer.valueOf(this.refuse_type), Long.valueOf(this.game_ver), Boolean.valueOf(this.is_new_user), Boolean.valueOf(this.is_gold), Integer.valueOf(this.gold_grade), super.buildUnknownFields());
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

        public Builder pk_id(String r1) {
            this.pk_id = r1;
            return this;
        }

        public Builder refuse_type(Integer r1) {
            this.refuse_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PPkGameImPkAcceptReq> r0 = ProtoAdapter.newMessageAdapter(PPkGameImPkAcceptReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_ACCEPT = r1;
        DEFAULT_MY_SEX = 0;
        DEFAULT_REFUSE_TYPE = 0;
        DEFAULT_GAME_VER = 0L;
        DEFAULT_IS_NEW_USER = r1;
        DEFAULT_IS_GOLD = r1;
        DEFAULT_GOLD_GRADE = 0;
    }

    public PPkGameImPkAcceptReq(String r13, Boolean r14, String r15, String r16, Integer r17, Integer r18, Long r19, Boolean r20, Boolean r21, Integer r22) {
        this(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, ByteString.EMPTY);
    }

    public PPkGameImPkAcceptReq(String r2, Boolean r3, String r4, String r5, Integer r6, Integer r7, Long r8, Boolean r9, Boolean r10, Integer r11, ByteString r12) {
        super(ADAPTER, r12);
        this.pk_id = r2;
        this.accept = r3;
        this.my_nick = r4;
        this.my_pic_url = r5;
        this.my_sex = r6;
        this.refuse_type = r7;
        this.game_ver = r8;
        this.is_new_user = r9;
        this.is_gold = r10;
        this.gold_grade = r11;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PPkGameImPkAcceptReq) == true) goto L8;
        return false;
    L8:
        PPkGameImPkAcceptReq r6 = (PPkGameImPkAcceptReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L31:
        return false;
    L11:
        if (Internal.equals(this.pk_id, r6.pk_id) == false) goto L31;
        if (Internal.equals(this.accept, r6.accept) == false) goto L31;
        if (Internal.equals(this.my_nick, r6.my_nick) == false) goto L31;
        if (Internal.equals(this.my_pic_url, r6.my_pic_url) == false) goto L31;
        if (Internal.equals(this.my_sex, r6.my_sex) == false) goto L31;
        if (Internal.equals(this.refuse_type, r6.refuse_type) == false) goto L31;
        if (Internal.equals(this.game_ver, r6.game_ver) == false) goto L31;
        if (Internal.equals(this.is_new_user, r6.is_new_user) == false) goto L31;
        if (Internal.equals(this.is_gold, r6.is_gold) == false) goto L31;
        if (Internal.equals(this.gold_grade, r6.gold_grade) == false) goto L31;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L45;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.pk_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.accept;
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
        Integer r15 = this.my_sex;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.refuse_type;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.game_ver;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Boolean r24 = this.is_new_user;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Boolean r27 = this.is_gold;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Integer r30 = this.gold_grade;
        if (r30 == null) goto L43;
        r3 = r30.hashCode();
    L43:
        int r31 = r29 + r3;
        this.hashCode = r31;
        return r31;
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
    L45:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.pk_id = this.pk_id;
        r0.accept = this.accept.booleanValue();
        r0.my_nick = this.my_nick;
        r0.my_pic_url = this.my_pic_url;
        r0.my_sex = this.my_sex.intValue();
        r0.refuse_type = this.refuse_type.intValue();
        r0.game_ver = this.game_ver.longValue();
        r0.is_new_user = this.is_new_user.booleanValue();
        r0.is_gold = this.is_gold.booleanValue();
        r0.gold_grade = this.gold_grade.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
