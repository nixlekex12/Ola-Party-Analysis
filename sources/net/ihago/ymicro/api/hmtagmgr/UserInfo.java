package net.ihago.ymicro.api.hmtagmgr;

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
    public static final String DEFAULT_CHARM_CONTENT = "";
    public static final Integer DEFAULT_CHARM_VALUE = null;
    public static final String DEFAULT_LOCATION = "";
    public static final String DEFAULT_MOST_FREQUENTLY_GAME = "";
    public static final String DEFAULT_NICKNAME = "";
    public static final String DEFAULT_OPEN_ID = "";
    public static final Integer DEFAULT_SEX = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer age;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String birth;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String charm_content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public final Integer charm_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String location;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String most_frequently_game;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String nickname;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String open_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 10)
    public final List<Integer> rec_tags;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 12)
    public final List<String> recom_tips;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer sex;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 11)
    public final List<String> tag_names;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long uid;

    public static final class Builder extends Message.Builder<UserInfo, Builder> {
        public int age;
        public String avatar;
        public String birth;
        public String charm_content;
        public int charm_value;
        public String location;
        public String most_frequently_game;
        public String nickname;
        public String open_id;
        public List<Integer> rec_tags;
        public List<String> recom_tips;
        public int sex;
        public List<String> tag_names;
        public long uid;

        public Builder() {
            this.rec_tags = Internal.newMutableList();
            this.tag_names = Internal.newMutableList();
            this.recom_tips = Internal.newMutableList();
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
            return new UserInfo(this.open_id, this.nickname, this.avatar, Integer.valueOf(this.age), this.birth, this.location, Integer.valueOf(this.sex), Long.valueOf(this.uid), this.rec_tags, this.tag_names, this.recom_tips, Integer.valueOf(this.charm_value), this.most_frequently_game, this.charm_content, super.buildUnknownFields());
        }

        public Builder charm_content(String r1) {
            this.charm_content = r1;
            return this;
        }

        public Builder charm_value(Integer r1) {
            this.charm_value = r1.intValue();
            return this;
        }

        public Builder location(String r1) {
            this.location = r1;
            return this;
        }

        public Builder most_frequently_game(String r1) {
            this.most_frequently_game = r1;
            return this;
        }

        public Builder nickname(String r1) {
            this.nickname = r1;
            return this;
        }

        public Builder open_id(String r1) {
            this.open_id = r1;
            return this;
        }

        public Builder rec_tags(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.rec_tags = r1;
            return this;
        }

        public Builder recom_tips(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.recom_tips = r1;
            return this;
        }

        public Builder sex(Integer r1) {
            this.sex = r1.intValue();
            return this;
        }

        public Builder tag_names(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.tag_names = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<UserInfo> r0 = ProtoAdapter.newMessageAdapter(UserInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_AGE = 0;
        DEFAULT_SEX = 0;
        DEFAULT_UID = 0L;
        DEFAULT_CHARM_VALUE = 0;
    }

    public UserInfo(String r17, String r18, String r19, Integer r20, String r21, String r22, Integer r23, Long r24, List<Integer> r25, List<String> r26, List<String> r27, Integer r28, String r29, String r30) {
        this(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, ByteString.EMPTY);
    }

    public UserInfo(String r4, String r5, String r6, Integer r7, String r8, String r9, Integer r10, Long r11, List<Integer> r12, List<String> r13, List<String> r14, Integer r15, String r16, String r17, ByteString r18) {
        super(ADAPTER, r18);
        this.open_id = r4;
        this.nickname = r5;
        this.avatar = r6;
        this.age = r7;
        this.birth = r8;
        this.location = r9;
        this.sex = r10;
        this.uid = r11;
        this.rec_tags = Internal.immutableCopyOf("rec_tags", r12);
        this.tag_names = Internal.immutableCopyOf("tag_names", r13);
        this.recom_tips = Internal.immutableCopyOf("recom_tips", r14);
        this.charm_value = r15;
        this.most_frequently_game = r16;
        this.charm_content = r17;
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
    L39:
        return false;
    L11:
        if (Internal.equals(this.open_id, r6.open_id) == false) goto L39;
        if (Internal.equals(this.nickname, r6.nickname) == false) goto L39;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L39;
        if (Internal.equals(this.age, r6.age) == false) goto L39;
        if (Internal.equals(this.birth, r6.birth) == false) goto L39;
        if (Internal.equals(this.location, r6.location) == false) goto L39;
        if (Internal.equals(this.sex, r6.sex) == false) goto L39;
        if (Internal.equals(this.uid, r6.uid) == false) goto L39;
        if (this.rec_tags.equals(r6.rec_tags) == false) goto L39;
        if (this.tag_names.equals(r6.tag_names) == false) goto L39;
        if (this.recom_tips.equals(r6.recom_tips) == false) goto L39;
        if (Internal.equals(this.charm_value, r6.charm_value) == false) goto L39;
        if (Internal.equals(this.most_frequently_game, r6.most_frequently_game) == false) goto L39;
        if (Internal.equals(this.charm_content, r6.charm_content) == false) goto L39;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L49;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.open_id;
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
        int r23 = (r20 + r22) * 37;
        Long r24 = this.uid;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (((((((r23 + r25) * 37) + this.rec_tags.hashCode()) * 37) + this.tag_names.hashCode()) * 37) + this.recom_tips.hashCode()) * 37;
        Integer r27 = this.charm_value;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.most_frequently_game;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.charm_content;
        if (r33 == null) goto L47;
        r3 = r33.hashCode();
    L47:
        int r34 = r32 + r3;
        this.hashCode = r34;
        return r34;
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
    L49:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.open_id = this.open_id;
        r0.nickname = this.nickname;
        r0.avatar = this.avatar;
        r0.age = this.age.intValue();
        r0.birth = this.birth;
        r0.location = this.location;
        r0.sex = this.sex.intValue();
        r0.uid = this.uid.longValue();
        r0.rec_tags = Internal.copyOf(this.rec_tags);
        r0.tag_names = Internal.copyOf(this.tag_names);
        r0.recom_tips = Internal.copyOf(this.recom_tips);
        r0.charm_value = this.charm_value.intValue();
        r0.most_frequently_game = this.most_frequently_game;
        r0.charm_content = this.charm_content;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
