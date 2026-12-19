package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PartyMaster extends AndroidMessage<PartyMaster, Builder> {
    public static final ProtoAdapter<PartyMaster> ADAPTER = null;
    public static final Parcelable.Creator<PartyMaster> CREATOR = null;
    public static final Integer DEFAULT_AGE = null;
    public static final String DEFAULT_AVATAR = "";
    public static final Integer DEFAULT_DISTANCE_M = null;
    public static final String DEFAULT_GAME_ID = "";
    public static final String DEFAULT_NAME = "";
    public static final String DEFAULT_ROOM_ID = "";
    public static final Integer DEFAULT_SEX = null;
    public static final Status DEFAULT_STATUS = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _status_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer age;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer distance_m;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String room_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer sex;

    @WireField(adapter = "net.ihago.room.api.rrec.PartyMaster$Status#ADAPTER", tag = 8)
    public final Status status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<PartyMaster, Builder> {
        private int _status_value;
        public int age;
        public String avatar;
        public int distance_m;
        public String game_id;
        public String name;
        public String room_id;
        public int sex;
        public Status status;
        public long uid;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._status_value = r1;
            return r1;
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
        public PartyMaster build() {
            return new PartyMaster(Long.valueOf(this.uid), this.avatar, this.name, this.game_id, Integer.valueOf(this.sex), Integer.valueOf(this.age), Integer.valueOf(this.distance_m), this.status, this._status_value, this.room_id, super.buildUnknownFields());
        }

        public Builder distance_m(Integer r1) {
            this.distance_m = r1.intValue();
            return this;
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder room_id(String r1) {
            this.room_id = r1;
            return this;
        }

        public Builder sex(Integer r1) {
            this.sex = r1.intValue();
            return this;
        }

        public Builder status(Status r2) {
            this.status = r2;
            if (r2 == Status.UNRECOGNIZED) goto L5;
            this._status_value = r2.getValue();
        L5:
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    public static final enum Status extends Enum<Status> implements WireEnum {
        private static final /* synthetic */ Status[] $VALUES = null;
        public static final ProtoAdapter<Status> ADAPTER = null;
        public static final Status AT_SEAT = null;
        public static final Status IS_OWNER = null;
        public static final Status UNRECOGNIZED = null;
        private final int value;

        static {
            Status r0 = new Status("AT_SEAT", 0, 0);
            AT_SEAT = r0;
            Status r1 = new Status("IS_OWNER", 1, 1);
            IS_OWNER = r1;
            Status r3 = new Status("UNRECOGNIZED", 2, -1);
            UNRECOGNIZED = r3;
            $VALUES = new Status[]{r0, r1, r3};
            ADAPTER = ProtoAdapter.newEnumAdapter(Status.class);
        }

        private Status(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static Status fromValue(int r1) {
            if (r1 == 0) goto L10;
            if (r1 == 1) goto L8;
            return UNRECOGNIZED;
        L8:
            return IS_OWNER;
        L10:
            return AT_SEAT;
        }

        public static Status valueOf(String r1) {
            return (Status) Enum.valueOf(Status.class, r1);
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }

        @Override // com.squareup.wire.WireEnum
        public int getValue() {
            return this.value;
        }
    }

    static {
        ProtoAdapter<PartyMaster> r0 = ProtoAdapter.newMessageAdapter(PartyMaster.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_SEX = 0;
        DEFAULT_AGE = 0;
        DEFAULT_DISTANCE_M = 0;
        DEFAULT_STATUS = Status.AT_SEAT;
    }

    public PartyMaster(Long r13, String r14, String r15, String r16, Integer r17, Integer r18, Integer r19, Status r20, int r21, String r22) {
        this(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, ByteString.EMPTY);
    }

    public PartyMaster(Long r2, String r3, String r4, String r5, Integer r6, Integer r7, Integer r8, Status r9, int r10, String r11, ByteString r12) {
        super(ADAPTER, r12);
        DEFAULT_STATUS.getValue();
        this.uid = r2;
        this.avatar = r3;
        this.name = r4;
        this.game_id = r5;
        this.sex = r6;
        this.age = r7;
        this.distance_m = r8;
        this.status = r9;
        this._status_value = r10;
        this.room_id = r11;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PartyMaster) == true) goto L8;
        return false;
    L8:
        PartyMaster r6 = (PartyMaster) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L31:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L31;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L31;
        if (Internal.equals(this.name, r6.name) == false) goto L31;
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L31;
        if (Internal.equals(this.sex, r6.sex) == false) goto L31;
        if (Internal.equals(this.age, r6.age) == false) goto L31;
        if (Internal.equals(this.distance_m, r6.distance_m) == false) goto L31;
        if (Internal.equals(this.status, r6.status) == false) goto L31;
        if (Internal.equals(Integer.valueOf(this._status_value), Integer.valueOf(r6._status_value)) == false) goto L31;
        if (Internal.equals(this.room_id, r6.room_id) == false) goto L31;
        return true;
    }

    public final int getStatusValue() {
        return this._status_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L41;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.avatar;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.name;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.game_id;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.sex;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.age;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.distance_m;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Status r24 = this.status;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (((r23 + r25) * 37) + this._status_value) * 37;
        String r27 = this.room_id;
        if (r27 == null) goto L39;
        r3 = r27.hashCode();
    L39:
        int r28 = r26 + r3;
        this.hashCode = r28;
        return r28;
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
    L41:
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
        r0.avatar = this.avatar;
        r0.name = this.name;
        r0.game_id = this.game_id;
        r0.sex = this.sex.intValue();
        r0.age = this.age.intValue();
        r0.distance_m = this.distance_m.intValue();
        r0.status = this.status;
        Builder.access$002(r0, this._status_value);
        r0.room_id = this.room_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
