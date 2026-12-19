package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FamilyUserInfo extends AndroidMessage<FamilyUserInfo, Builder> {
    public static final ProtoAdapter<FamilyUserInfo> ADAPTER = null;
    public static final Parcelable.Creator<FamilyUserInfo> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final String DEFAULT_COUNTRY = "";
    public static final String DEFAULT_FAMILY_NAME = "";
    public static final Boolean DEFAULT_IS_MY_FAMILY = null;
    public static final Long DEFAULT_LEVEL = null;
    public static final String DEFAULT_NICK = "";
    public static final Long DEFAULT_SEX = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String country;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String family_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public final Boolean is_my_family;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long sex;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<FamilyUserInfo, Builder> {
        public String avatar;
        public String country;
        public String family_name;
        public boolean is_my_family;
        public long level;
        public String nick;
        public long sex;
        public long uid;

        public Builder() {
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
        public FamilyUserInfo build() {
            return new FamilyUserInfo(Long.valueOf(this.uid), Long.valueOf(this.sex), this.nick, this.avatar, this.family_name, Boolean.valueOf(this.is_my_family), Long.valueOf(this.level), this.country, super.buildUnknownFields());
        }

        public Builder country(String r1) {
            this.country = r1;
            return this;
        }

        public Builder family_name(String r1) {
            this.family_name = r1;
            return this;
        }

        public Builder is_my_family(Boolean r1) {
            this.is_my_family = r1.booleanValue();
            return this;
        }

        public Builder level(Long r3) {
            this.level = r3.longValue();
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

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<FamilyUserInfo> r0 = ProtoAdapter.newMessageAdapter(FamilyUserInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_SEX = 0L;
        DEFAULT_IS_MY_FAMILY = Boolean.FALSE;
        DEFAULT_LEVEL = 0L;
    }

    public FamilyUserInfo(Long r11, Long r12, String r13, String r14, String r15, Boolean r16, Long r17, String r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public FamilyUserInfo(Long r2, Long r3, String r4, String r5, String r6, Boolean r7, Long r8, String r9, ByteString r10) {
        super(ADAPTER, r10);
        this.uid = r2;
        this.sex = r3;
        this.nick = r4;
        this.avatar = r5;
        this.family_name = r6;
        this.is_my_family = r7;
        this.level = r8;
        this.country = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FamilyUserInfo) == true) goto L8;
        return false;
    L8:
        FamilyUserInfo r6 = (FamilyUserInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L27;
        if (Internal.equals(this.sex, r6.sex) == false) goto L27;
        if (Internal.equals(this.nick, r6.nick) == false) goto L27;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L27;
        if (Internal.equals(this.family_name, r6.family_name) == false) goto L27;
        if (Internal.equals(this.is_my_family, r6.is_my_family) == false) goto L27;
        if (Internal.equals(this.level, r6.level) == false) goto L27;
        if (Internal.equals(this.country, r6.country) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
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
        String r15 = this.family_name;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Boolean r18 = this.is_my_family;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.level;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.country;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
        this.hashCode = r25;
        return r25;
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
    L37:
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
        r0.family_name = this.family_name;
        r0.is_my_family = this.is_my_family.booleanValue();
        r0.level = this.level.longValue();
        r0.country = this.country;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
