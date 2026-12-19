package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class UserInfo extends AndroidMessage<UserInfo, Builder> {
    public static final ProtoAdapter<UserInfo> ADAPTER = null;
    public static final Parcelable.Creator<UserInfo> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final String DEFAULT_BIRTHDAY = "";
    public static final String DEFAULT_CONTRY_CODE = "";
    public static final Long DEFAULT_DISTANCE = null;
    public static final String DEFAULT_NICK = "";
    public static final Integer DEFAULT_SEAT = null;
    public static final Boolean DEFAULT_SELECTED = null;
    public static final Long DEFAULT_SEX = null;
    public static final Long DEFAULT_STATUS = null;
    public static final Long DEFAULT_TS = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String birthday;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String contry_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 100)
    public final Long distance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer seat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 101)
    public final Boolean selected;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long sex;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long ts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<UserInfo, Builder> {
        public String avatar;
        public String birthday;
        public String contry_code;
        public long distance;
        public String nick;
        public int seat;
        public boolean selected;
        public long sex;
        public long status;
        public long ts;
        public long uid;

        public Builder() {
        }

        public Builder avatar(String r1) {
            this.avatar = r1;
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
        public UserInfo build() {
            return new UserInfo(Long.valueOf(this.uid), Integer.valueOf(this.seat), Long.valueOf(this.status), Long.valueOf(this.ts), Long.valueOf(this.sex), this.nick, this.avatar, this.birthday, this.contry_code, Long.valueOf(this.distance), Boolean.valueOf(this.selected), super.buildUnknownFields());
        }

        public Builder contry_code(String r1) {
            this.contry_code = r1;
            return this;
        }

        public Builder distance(Long r3) {
            this.distance = r3.longValue();
            return this;
        }

        public Builder nick(String r1) {
            this.nick = r1;
            return this;
        }

        public Builder seat(Integer r1) {
            this.seat = r1.intValue();
            return this;
        }

        public Builder selected(Boolean r1) {
            this.selected = r1.booleanValue();
            return this;
        }

        public Builder sex(Long r3) {
            this.sex = r3.longValue();
            return this;
        }

        public Builder status(Long r3) {
            this.status = r3.longValue();
            return this;
        }

        public Builder ts(Long r3) {
            this.ts = r3.longValue();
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
        DEFAULT_UID = 0L;
        DEFAULT_SEAT = 0;
        DEFAULT_STATUS = 0L;
        DEFAULT_TS = 0L;
        DEFAULT_SEX = 0L;
        DEFAULT_DISTANCE = 0L;
        DEFAULT_SELECTED = Boolean.FALSE;
    }

    public UserInfo(Long r14, Integer r15, Long r16, Long r17, Long r18, String r19, String r20, String r21, String r22, Long r23, Boolean r24) {
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, ByteString.EMPTY);
    }

    public UserInfo(Long r2, Integer r3, Long r4, Long r5, Long r6, String r7, String r8, String r9, String r10, Long r11, Boolean r12, ByteString r13) {
        super(ADAPTER, r13);
        this.uid = r2;
        this.seat = r3;
        this.status = r4;
        this.ts = r5;
        this.sex = r6;
        this.nick = r7;
        this.avatar = r8;
        this.birthday = r9;
        this.contry_code = r10;
        this.distance = r11;
        this.selected = r12;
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
    L33:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L33;
        if (Internal.equals(this.seat, r6.seat) == false) goto L33;
        if (Internal.equals(this.status, r6.status) == false) goto L33;
        if (Internal.equals(this.ts, r6.ts) == false) goto L33;
        if (Internal.equals(this.sex, r6.sex) == false) goto L33;
        if (Internal.equals(this.nick, r6.nick) == false) goto L33;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L33;
        if (Internal.equals(this.birthday, r6.birthday) == false) goto L33;
        if (Internal.equals(this.contry_code, r6.contry_code) == false) goto L33;
        if (Internal.equals(this.distance, r6.distance) == false) goto L33;
        if (Internal.equals(this.selected, r6.selected) == false) goto L33;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L49;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.seat;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.status;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.ts;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.sex;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.nick;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.avatar;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.birthday;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.contry_code;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.distance;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Boolean r33 = this.selected;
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
        r0.uid = this.uid.longValue();
        r0.seat = this.seat.intValue();
        r0.status = this.status.longValue();
        r0.ts = this.ts.longValue();
        r0.sex = this.sex.longValue();
        r0.nick = this.nick;
        r0.avatar = this.avatar;
        r0.birthday = this.birthday;
        r0.contry_code = this.contry_code;
        r0.distance = this.distance.longValue();
        r0.selected = this.selected.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
