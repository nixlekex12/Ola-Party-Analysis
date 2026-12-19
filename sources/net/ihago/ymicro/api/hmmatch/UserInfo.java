package net.ihago.ymicro.api.hmmatch;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UserInfo extends AndroidMessage<UserInfo, Builder> {
    public static final ProtoAdapter<UserInfo> ADAPTER = null;
    public static final Parcelable.Creator<UserInfo> CREATOR = null;
    public static final Integer DEFAULT_AGE = null;
    public static final String DEFAULT_AVATAR = "";
    public static final String DEFAULT_BIRTH = "";
    public static final String DEFAULT_LOCATION = "";
    public static final String DEFAULT_NICKNAME = "";
    public static final Integer DEFAULT_SEX = null;
    public static final Long DEFAULT_UID = null;
    public static final Boolean DEFAULT_USED_PACKAGE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer age;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String birth;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String location;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String nickname;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 10)
    public final List<Integer> rec_tags;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer sex;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean used_package;

    public static final class Builder extends Message.Builder<UserInfo, Builder> {
        public int age;
        public String avatar;
        public String birth;
        public String location;
        public String nickname;
        public List<Integer> rec_tags;
        public int sex;
        public long uid;
        public boolean used_package;

        public Builder() {
            this.rec_tags = Internal.newMutableList();
        }

        public Builder age(Integer r1) {
            this.age = r1.intValue();
            return this;
        }

        public Builder avatar(String r1) {
            this.avatar = r1;
            return this;
        }

        public Builder birth(String r1) {
            this.birth = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UserInfo build() {
            return new UserInfo(Long.valueOf(this.uid), this.nickname, this.avatar, Integer.valueOf(this.age), this.birth, this.location, Integer.valueOf(this.sex), this.rec_tags, Boolean.valueOf(this.used_package), super.buildUnknownFields());
        }

        public Builder location(String r1) {
            this.location = r1;
            return this;
        }

        public Builder nickname(String r1) {
            this.nickname = r1;
            return this;
        }

        public Builder rec_tags(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.rec_tags = r1;
            return this;
        }

        public Builder sex(Integer r1) {
            this.sex = r1.intValue();
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }

        public Builder used_package(Boolean r1) {
            this.used_package = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<UserInfo> r0 = ProtoAdapter.newMessageAdapter(UserInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_AGE = 0;
        DEFAULT_SEX = 0;
        DEFAULT_USED_PACKAGE = Boolean.FALSE;
    }

    public UserInfo(Long r12, String r13, String r14, Integer r15, String r16, String r17, Integer r18, List<Integer> r19, Boolean r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public UserInfo(Long r2, String r3, String r4, Integer r5, String r6, String r7, Integer r8, List<Integer> r9, Boolean r10, ByteString r11) {
        super(ADAPTER, r11);
        this.uid = r2;
        this.nickname = r3;
        this.avatar = r4;
        this.age = r5;
        this.birth = r6;
        this.location = r7;
        this.sex = r8;
        this.rec_tags = Internal.immutableCopyOf("rec_tags", r9);
        this.used_package = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UserInfo) == true) goto L8;
        return false;
    L8:
        UserInfo r6 = (UserInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L29;
        if (Internal.equals(this.nickname, r6.nickname) == false) goto L29;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L29;
        if (Internal.equals(this.age, r6.age) == false) goto L29;
        if (Internal.equals(this.birth, r6.birth) == false) goto L29;
        if (Internal.equals(this.location, r6.location) == false) goto L29;
        if (Internal.equals(this.sex, r6.sex) == false) goto L29;
        if (this.rec_tags.equals(r6.rec_tags) == false) goto L29;
        if (Internal.equals(this.used_package, r6.used_package) == false) goto L29;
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
        String r6 = this.nickname;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.avatar;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.age;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.birth;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.location;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.sex;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (((r20 + r22) * 37) + this.rec_tags.hashCode()) * 37;
        Boolean r24 = this.used_package;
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
        r0.nickname = this.nickname;
        r0.avatar = this.avatar;
        r0.age = this.age.intValue();
        r0.birth = this.birth;
        r0.location = this.location;
        r0.sex = this.sex.intValue();
        r0.rec_tags = Internal.copyOf(this.rec_tags);
        r0.used_package = this.used_package.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
