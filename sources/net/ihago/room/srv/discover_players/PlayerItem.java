package net.ihago.room.srv.discover_players;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PlayerItem extends AndroidMessage<PlayerItem, Builder> {
    public static final ProtoAdapter<PlayerItem> ADAPTER = null;
    public static final Parcelable.Creator<PlayerItem> CREATOR = null;
    public static final Integer DEFAULT_AGE = null;
    public static final String DEFAULT_AVATAR = "";
    public static final String DEFAULT_CID = "";
    public static final Float DEFAULT_DISTANCE = null;
    public static final Integer DEFAULT_FREE_SEATS = null;
    public static final String DEFAULT_GAME_ID = "";
    public static final String DEFAULT_NICK = "";
    public static final Long DEFAULT_SEX = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer age;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 5)
    public final Float distance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer free_seats;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long sex;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<PlayerItem, Builder> {
        public int age;
        public String avatar;
        public String cid;
        public float distance;
        public int free_seats;
        public String game_id;
        public String nick;
        public long sex;
        public long uid;

        public Builder() {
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
        public PlayerItem build() {
            return new PlayerItem(Long.valueOf(this.uid), this.nick, Long.valueOf(this.sex), Integer.valueOf(this.age), Float.valueOf(this.distance), Integer.valueOf(this.free_seats), this.cid, this.game_id, this.avatar, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder distance(Float r1) {
            this.distance = r1.floatValue();
            return this;
        }

        public Builder free_seats(Integer r1) {
            this.free_seats = r1.intValue();
            return this;
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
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
        ProtoAdapter<PlayerItem> r0 = ProtoAdapter.newMessageAdapter(PlayerItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_SEX = 0L;
        DEFAULT_AGE = 0;
        DEFAULT_DISTANCE = Float.valueOf(0.0f);
        DEFAULT_FREE_SEATS = 0;
    }

    public PlayerItem(Long r12, String r13, Long r14, Integer r15, Float r16, Integer r17, String r18, String r19, String r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public PlayerItem(Long r2, String r3, Long r4, Integer r5, Float r6, Integer r7, String r8, String r9, String r10, ByteString r11) {
        super(ADAPTER, r11);
        this.uid = r2;
        this.nick = r3;
        this.sex = r4;
        this.age = r5;
        this.distance = r6;
        this.free_seats = r7;
        this.cid = r8;
        this.game_id = r9;
        this.avatar = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PlayerItem) == true) goto L8;
        return false;
    L8:
        PlayerItem r6 = (PlayerItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L29;
        if (Internal.equals(this.nick, r6.nick) == false) goto L29;
        if (Internal.equals(this.sex, r6.sex) == false) goto L29;
        if (Internal.equals(this.age, r6.age) == false) goto L29;
        if (Internal.equals(this.distance, r6.distance) == false) goto L29;
        if (Internal.equals(this.free_seats, r6.free_seats) == false) goto L29;
        if (Internal.equals(this.cid, r6.cid) == false) goto L29;
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L29;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L29;
        return true;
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
        String r6 = this.nick;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.sex;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.age;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Float r15 = this.distance;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.free_seats;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.cid;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.game_id;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.avatar;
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
        r0.nick = this.nick;
        r0.sex = this.sex.longValue();
        r0.age = this.age.intValue();
        r0.distance = this.distance.floatValue();
        r0.free_seats = this.free_seats.intValue();
        r0.cid = this.cid;
        r0.game_id = this.game_id;
        r0.avatar = this.avatar;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
