package ikxd.pkgame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class UserMatchToIMReq extends AndroidMessage<UserMatchToIMReq, Builder> {
    public static final ProtoAdapter<UserMatchToIMReq> ADAPTER = null;
    public static final Parcelable.Creator<UserMatchToIMReq> CREATOR = null;
    public static final Long DEFAULT_AGE = null;
    public static final String DEFAULT_AVATAR_URL = "";
    public static final Long DEFAULT_CONSTELLATION = null;
    public static final String DEFAULT_HOMETOWN = "";
    public static final Float DEFAULT_LATITUDE = null;
    public static final Float DEFAULT_LONGITUDE = null;
    public static final Long DEFAULT_MATCHTARGET = null;
    public static final Boolean DEFAULT_MATCH_AI = null;
    public static final Boolean DEFAULT_MATCH_TO_GUIDE_AI = null;
    public static final String DEFAULT_NICK = "";
    public static final Long DEFAULT_SEX = null;
    public static final Long DEFAULT_TYPE = null;
    public static final Long DEFAULT_WANTSEX = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long age;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String avatar_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long constellation;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String hometown;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 4)
    public final Float latitude;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 3)
    public final Float longitude;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long matchTarget;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 13)
    public final Boolean match_ai;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public final Boolean match_to_guide_ai;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long sex;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long wantsex;

    public static final class Builder extends Message.Builder<UserMatchToIMReq, Builder> {
        public long age;
        public String avatar_url;
        public long constellation;
        public String hometown;
        public float latitude;
        public float longitude;
        public long matchTarget;
        public boolean match_ai;
        public boolean match_to_guide_ai;
        public String nick;
        public long sex;
        public long type;
        public long wantsex;

        public Builder() {
        }

        public Builder age(Long r3) {
            this.age = r3.longValue();
            return this;
        }

        public Builder avatar_url(String r1) {
            this.avatar_url = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public UserMatchToIMReq build() {
            return new UserMatchToIMReq(Long.valueOf(this.sex), Long.valueOf(this.age), Float.valueOf(this.longitude), Float.valueOf(this.latitude), Long.valueOf(this.type), this.nick, this.avatar_url, Long.valueOf(this.wantsex), Boolean.valueOf(this.match_to_guide_ai), Long.valueOf(this.constellation), this.hometown, Long.valueOf(this.matchTarget), Boolean.valueOf(this.match_ai), super.buildUnknownFields());
        }

        public Builder constellation(Long r3) {
            this.constellation = r3.longValue();
            return this;
        }

        public Builder hometown(String r1) {
            this.hometown = r1;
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

        public Builder matchTarget(Long r3) {
            this.matchTarget = r3.longValue();
            return this;
        }

        public Builder match_ai(Boolean r1) {
            this.match_ai = r1.booleanValue();
            return this;
        }

        public Builder match_to_guide_ai(Boolean r1) {
            this.match_to_guide_ai = r1.booleanValue();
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

        public Builder type(Long r3) {
            this.type = r3.longValue();
            return this;
        }

        public Builder wantsex(Long r3) {
            this.wantsex = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<UserMatchToIMReq> r0 = ProtoAdapter.newMessageAdapter(UserMatchToIMReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEX = 0L;
        DEFAULT_AGE = 0L;
        Float r1 = Float.valueOf(0.0f);
        DEFAULT_LONGITUDE = r1;
        DEFAULT_LATITUDE = r1;
        DEFAULT_TYPE = 0L;
        DEFAULT_WANTSEX = 0L;
        Boolean r2 = Boolean.FALSE;
        DEFAULT_MATCH_TO_GUIDE_AI = r2;
        DEFAULT_CONSTELLATION = 0L;
        DEFAULT_MATCHTARGET = 0L;
        DEFAULT_MATCH_AI = r2;
    }

    public UserMatchToIMReq(Long r16, Long r17, Float r18, Float r19, Long r20, String r21, String r22, Long r23, Boolean r24, Long r25, String r26, Long r27, Boolean r28) {
        this(r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, ByteString.EMPTY);
    }

    public UserMatchToIMReq(Long r2, Long r3, Float r4, Float r5, Long r6, String r7, String r8, Long r9, Boolean r10, Long r11, String r12, Long r13, Boolean r14, ByteString r15) {
        super(ADAPTER, r15);
        this.sex = r2;
        this.age = r3;
        this.longitude = r4;
        this.latitude = r5;
        this.type = r6;
        this.nick = r7;
        this.avatar_url = r8;
        this.wantsex = r9;
        this.match_to_guide_ai = r10;
        this.constellation = r11;
        this.hometown = r12;
        this.matchTarget = r13;
        this.match_ai = r14;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof UserMatchToIMReq) == true) goto L8;
        return false;
    L8:
        UserMatchToIMReq r6 = (UserMatchToIMReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L37:
        return false;
    L11:
        if (Internal.equals(this.sex, r6.sex) == false) goto L37;
        if (Internal.equals(this.age, r6.age) == false) goto L37;
        if (Internal.equals(this.longitude, r6.longitude) == false) goto L37;
        if (Internal.equals(this.latitude, r6.latitude) == false) goto L37;
        if (Internal.equals(this.type, r6.type) == false) goto L37;
        if (Internal.equals(this.nick, r6.nick) == false) goto L37;
        if (Internal.equals(this.avatar_url, r6.avatar_url) == false) goto L37;
        if (Internal.equals(this.wantsex, r6.wantsex) == false) goto L37;
        if (Internal.equals(this.match_to_guide_ai, r6.match_to_guide_ai) == false) goto L37;
        if (Internal.equals(this.constellation, r6.constellation) == false) goto L37;
        if (Internal.equals(this.hometown, r6.hometown) == false) goto L37;
        if (Internal.equals(this.matchTarget, r6.matchTarget) == false) goto L37;
        if (Internal.equals(this.match_ai, r6.match_ai) == false) goto L37;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L57;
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
        Long r15 = this.type;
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
        Long r24 = this.wantsex;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Boolean r27 = this.match_to_guide_ai;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.constellation;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.hometown;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Long r36 = this.matchTarget;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Boolean r39 = this.match_ai;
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
        r0.sex = this.sex.longValue();
        r0.age = this.age.longValue();
        r0.longitude = this.longitude.floatValue();
        r0.latitude = this.latitude.floatValue();
        r0.type = this.type.longValue();
        r0.nick = this.nick;
        r0.avatar_url = this.avatar_url;
        r0.wantsex = this.wantsex.longValue();
        r0.match_to_guide_ai = this.match_to_guide_ai.booleanValue();
        r0.constellation = this.constellation.longValue();
        r0.hometown = this.hometown;
        r0.matchTarget = this.matchTarget.longValue();
        r0.match_ai = this.match_ai.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
