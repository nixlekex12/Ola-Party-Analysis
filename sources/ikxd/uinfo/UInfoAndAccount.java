package ikxd.uinfo;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class UInfoAndAccount extends AndroidMessage<UInfoAndAccount, Builder> {
    public static final ProtoAdapter<UInfoAndAccount> ADAPTER = null;
    public static final Parcelable.Creator<UInfoAndAccount> CREATOR = null;
    public static final String DEFAULT_ACCOUNT_TYPE = "";
    public static final Long DEFAULT_ATYPE = null;
    public static final String DEFAULT_AVATAR = "";
    public static final String DEFAULT_BIND_ACCOUNT = "";
    public static final String DEFAULT_BIRTHDAY = "";
    public static final Long DEFAULT_HIDE_LOCATION = null;
    public static final Long DEFAULT_HIDE_RECOMM = null;
    public static final String DEFAULT_HOMETOWN = "";
    public static final String DEFAULT_JOB = "";
    public static final String DEFAULT_LAST_LOGIN_LOCATION = "";
    public static final String DEFAULT_LOCATION_TUDE = "";
    public static final String DEFAULT_NICK = "";
    public static final Long DEFAULT_SEX = null;
    public static final String DEFAULT_SIGN = "";
    public static final Long DEFAULT_UID = null;
    public static final Long DEFAULT_UPDATE_TYPE = null;
    public static final Long DEFAULT_VID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 17)
    public final String account_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long atype;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 16)
    public final String bind_account;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String birthday;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long hide_location;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long hide_recomm;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String hometown;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String job;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String last_login_location;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String location_tude;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long sex;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String sign;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long update_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long vid;

    public static final class Builder extends Message.Builder<UInfoAndAccount, Builder> {
        public String account_type;
        public long atype;
        public String avatar;
        public String bind_account;
        public String birthday;
        public long hide_location;
        public long hide_recomm;
        public String hometown;
        public String job;
        public String last_login_location;
        public String location_tude;
        public String nick;
        public long sex;
        public String sign;
        public long uid;
        public long update_type;
        public long vid;

        public Builder() {
        }

        public Builder account_type(String r1) {
            this.account_type = r1;
            return this;
        }

        public Builder atype(Long r3) {
            this.atype = r3.longValue();
            return this;
        }

        public Builder avatar(String r1) {
            this.avatar = r1;
            return this;
        }

        public Builder bind_account(String r1) {
            this.bind_account = r1;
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
        public UInfoAndAccount build() {
            return new UInfoAndAccount(this, super.buildUnknownFields());
        }

        public Builder hide_location(Long r3) {
            this.hide_location = r3.longValue();
            return this;
        }

        public Builder hide_recomm(Long r3) {
            this.hide_recomm = r3.longValue();
            return this;
        }

        public Builder hometown(String r1) {
            this.hometown = r1;
            return this;
        }

        public Builder job(String r1) {
            this.job = r1;
            return this;
        }

        public Builder last_login_location(String r1) {
            this.last_login_location = r1;
            return this;
        }

        public Builder location_tude(String r1) {
            this.location_tude = r1;
            return this;
        }

        public Builder nick(String r1) {
            this.nick = r1;
            return this;
        }

        public Builder sex(Long r3) {
            this.sex = r3.longValue();
            return this;
        }

        public Builder sign(String r1) {
            this.sign = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }

        public Builder update_type(Long r3) {
            this.update_type = r3.longValue();
            return this;
        }

        public Builder vid(Long r3) {
            this.vid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<UInfoAndAccount> r0 = ProtoAdapter.newMessageAdapter(UInfoAndAccount.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_VID = 0L;
        DEFAULT_SEX = 0L;
        DEFAULT_HIDE_LOCATION = 0L;
        DEFAULT_ATYPE = 0L;
        DEFAULT_HIDE_RECOMM = 0L;
        DEFAULT_UPDATE_TYPE = 0L;
    }

    public UInfoAndAccount(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.uid = Long.valueOf(r3.uid);
        this.vid = Long.valueOf(r3.vid);
        this.sex = Long.valueOf(r3.sex);
        this.nick = r3.nick;
        this.avatar = r3.avatar;
        this.birthday = r3.birthday;
        this.sign = r3.sign;
        this.last_login_location = r3.last_login_location;
        this.location_tude = r3.location_tude;
        this.hide_location = Long.valueOf(r3.hide_location);
        this.atype = Long.valueOf(r3.atype);
        this.hide_recomm = Long.valueOf(r3.hide_recomm);
        this.update_type = Long.valueOf(r3.update_type);
        this.hometown = r3.hometown;
        this.job = r3.job;
        this.bind_account = r3.bind_account;
        this.account_type = r3.account_type;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UInfoAndAccount) == true) goto L8;
        return false;
    L8:
        UInfoAndAccount r6 = (UInfoAndAccount) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L45:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L45;
        if (Internal.equals(this.vid, r6.vid) == false) goto L45;
        if (Internal.equals(this.sex, r6.sex) == false) goto L45;
        if (Internal.equals(this.nick, r6.nick) == false) goto L45;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L45;
        if (Internal.equals(this.birthday, r6.birthday) == false) goto L45;
        if (Internal.equals(this.sign, r6.sign) == false) goto L45;
        if (Internal.equals(this.last_login_location, r6.last_login_location) == false) goto L45;
        if (Internal.equals(this.location_tude, r6.location_tude) == false) goto L45;
        if (Internal.equals(this.hide_location, r6.hide_location) == false) goto L45;
        if (Internal.equals(this.atype, r6.atype) == false) goto L45;
        if (Internal.equals(this.hide_recomm, r6.hide_recomm) == false) goto L45;
        if (Internal.equals(this.update_type, r6.update_type) == false) goto L45;
        if (Internal.equals(this.hometown, r6.hometown) == false) goto L45;
        if (Internal.equals(this.job, r6.job) == false) goto L45;
        if (Internal.equals(this.bind_account, r6.bind_account) == false) goto L45;
        if (Internal.equals(this.account_type, r6.account_type) == false) goto L45;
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
        Long r6 = this.vid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.sex;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.nick;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.avatar;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.birthday;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.sign;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.last_login_location;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.location_tude;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.hide_location;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Long r33 = this.atype;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Long r36 = this.hide_recomm;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Long r39 = this.update_type;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        String r42 = this.hometown;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        String r45 = this.job;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        String r48 = this.bind_account;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        String r51 = this.account_type;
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
        r0.vid = this.vid.longValue();
        r0.sex = this.sex.longValue();
        r0.nick = this.nick;
        r0.avatar = this.avatar;
        r0.birthday = this.birthday;
        r0.sign = this.sign;
        r0.last_login_location = this.last_login_location;
        r0.location_tude = this.location_tude;
        r0.hide_location = this.hide_location.longValue();
        r0.atype = this.atype.longValue();
        r0.hide_recomm = this.hide_recomm.longValue();
        r0.update_type = this.update_type.longValue();
        r0.hometown = this.hometown;
        r0.job = this.job;
        r0.bind_account = this.bind_account;
        r0.account_type = this.account_type;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
