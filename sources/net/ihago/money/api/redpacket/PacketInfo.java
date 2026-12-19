package net.ihago.money.api.redpacket;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PacketInfo extends AndroidMessage<PacketInfo, Builder> {
    public static final ProtoAdapter<PacketInfo> ADAPTER = null;
    public static final Parcelable.Creator<PacketInfo> CREATOR = null;
    public static final Long DEFAULT_CREATE_TIME = null;
    public static final Integer DEFAULT_CURRENT = null;
    public static final Integer DEFAULT_CURRENT_DIAMONDS = null;
    public static final Integer DEFAULT_DIAMONDS = null;
    public static final GearId DEFAULT_GEAR_ID = null;
    public static final String DEFAULT_ID = "";
    public static final PacketType DEFAULT_PACKET_TYPE = null;
    public static final String DEFAULT_PIC_URL = "";
    public static final Integer DEFAULT_RAIN_SECOND = null;
    public static final Integer DEFAULT_REMAIN_SECONDS = null;
    public static final Long DEFAULT_SENDER = null;
    public static final String DEFAULT_SENDER_AVATAR = "";
    public static final String DEFAULT_SENDER_NICK = "";
    public static final Integer DEFAULT_TOTAL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _gear_id_value;
    private int _packet_type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long create_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer current;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public final Integer current_diamonds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer diamonds;

    @WireField(adapter = "net.ihago.money.api.redpacket.GearId#ADAPTER", tag = 14)
    public final GearId gear_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String id;

    @WireField(adapter = "net.ihago.money.api.redpacket.PacketType#ADAPTER", tag = 2)
    public final PacketType packet_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String pic_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer rain_second;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer remain_seconds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long sender;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String sender_avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String sender_nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer total;

    public static final class Builder extends Message.Builder<PacketInfo, Builder> {
        private int _gear_id_value;
        private int _packet_type_value;
        public long create_time;
        public int current;
        public int current_diamonds;
        public int diamonds;
        public GearId gear_id;
        public String id;
        public PacketType packet_type;
        public String pic_url;
        public int rain_second;
        public int remain_seconds;
        public long sender;
        public String sender_avatar;
        public String sender_nick;
        public int total;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._packet_type_value = r1;
            return r1;
        }

        static /* synthetic */ int access$102(Builder r0, int r1) {
            r0._gear_id_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PacketInfo build() {
            return new PacketInfo(this.id, this.packet_type, this._packet_type_value, Integer.valueOf(this.diamonds), Long.valueOf(this.sender), this.sender_nick, this.sender_avatar, Integer.valueOf(this.total), Integer.valueOf(this.current), Long.valueOf(this.create_time), Integer.valueOf(this.remain_seconds), this.pic_url, Integer.valueOf(this.rain_second), Integer.valueOf(this.current_diamonds), this.gear_id, this._gear_id_value, super.buildUnknownFields());
        }

        public Builder create_time(Long r3) {
            this.create_time = r3.longValue();
            return this;
        }

        public Builder current(Integer r1) {
            this.current = r1.intValue();
            return this;
        }

        public Builder current_diamonds(Integer r1) {
            this.current_diamonds = r1.intValue();
            return this;
        }

        public Builder diamonds(Integer r1) {
            this.diamonds = r1.intValue();
            return this;
        }

        public Builder gear_id(GearId r2) {
            this.gear_id = r2;
            if (r2 == GearId.UNRECOGNIZED) goto L5;
            this._gear_id_value = r2.getValue();
        L5:
            return this;
        }

        public Builder id(String r1) {
            this.id = r1;
            return this;
        }

        public Builder packet_type(PacketType r2) {
            this.packet_type = r2;
            if (r2 == PacketType.UNRECOGNIZED) goto L5;
            this._packet_type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder pic_url(String r1) {
            this.pic_url = r1;
            return this;
        }

        public Builder rain_second(Integer r1) {
            this.rain_second = r1.intValue();
            return this;
        }

        public Builder remain_seconds(Integer r1) {
            this.remain_seconds = r1.intValue();
            return this;
        }

        public Builder sender(Long r3) {
            this.sender = r3.longValue();
            return this;
        }

        public Builder sender_avatar(String r1) {
            this.sender_avatar = r1;
            return this;
        }

        public Builder sender_nick(String r1) {
            this.sender_nick = r1;
            return this;
        }

        public Builder total(Integer r1) {
            this.total = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PacketInfo> r0 = ProtoAdapter.newMessageAdapter(PacketInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PACKET_TYPE = PacketType.Normal;
        DEFAULT_DIAMONDS = 0;
        DEFAULT_SENDER = 0L;
        DEFAULT_TOTAL = 0;
        DEFAULT_CURRENT = 0;
        DEFAULT_CREATE_TIME = 0L;
        DEFAULT_REMAIN_SECONDS = 0;
        DEFAULT_RAIN_SECOND = 0;
        DEFAULT_CURRENT_DIAMONDS = 0;
        DEFAULT_GEAR_ID = GearId.Low;
    }

    public PacketInfo(String r19, PacketType r20, int r21, Integer r22, Long r23, String r24, String r25, Integer r26, Integer r27, Long r28, Integer r29, String r30, Integer r31, Integer r32, GearId r33, int r34) {
        this(r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, ByteString.EMPTY);
    }

    public PacketInfo(String r4, PacketType r5, int r6, Integer r7, Long r8, String r9, String r10, Integer r11, Integer r12, Long r13, Integer r14, String r15, Integer r16, Integer r17, GearId r18, int r19, ByteString r20) {
        super(ADAPTER, r20);
        this._packet_type_value = DEFAULT_PACKET_TYPE.getValue();
        DEFAULT_GEAR_ID.getValue();
        this.id = r4;
        this.packet_type = r5;
        this._packet_type_value = r6;
        this.diamonds = r7;
        this.sender = r8;
        this.sender_nick = r9;
        this.sender_avatar = r10;
        this.total = r11;
        this.current = r12;
        this.create_time = r13;
        this.remain_seconds = r14;
        this.pic_url = r15;
        this.rain_second = r16;
        this.current_diamonds = r17;
        this.gear_id = r18;
        this._gear_id_value = r19;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PacketInfo) == true) goto L8;
        return false;
    L8:
        PacketInfo r6 = (PacketInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L43:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L43;
        if (Internal.equals(this.packet_type, r6.packet_type) == false) goto L43;
        if (Internal.equals(Integer.valueOf(this._packet_type_value), Integer.valueOf(r6._packet_type_value)) == false) goto L43;
        if (Internal.equals(this.diamonds, r6.diamonds) == false) goto L43;
        if (Internal.equals(this.sender, r6.sender) == false) goto L43;
        if (Internal.equals(this.sender_nick, r6.sender_nick) == false) goto L43;
        if (Internal.equals(this.sender_avatar, r6.sender_avatar) == false) goto L43;
        if (Internal.equals(this.total, r6.total) == false) goto L43;
        if (Internal.equals(this.current, r6.current) == false) goto L43;
        if (Internal.equals(this.create_time, r6.create_time) == false) goto L43;
        if (Internal.equals(this.remain_seconds, r6.remain_seconds) == false) goto L43;
        if (Internal.equals(this.pic_url, r6.pic_url) == false) goto L43;
        if (Internal.equals(this.rain_second, r6.rain_second) == false) goto L43;
        if (Internal.equals(this.current_diamonds, r6.current_diamonds) == false) goto L43;
        if (Internal.equals(this.gear_id, r6.gear_id) == false) goto L43;
        if (Internal.equals(Integer.valueOf(this._gear_id_value), Integer.valueOf(r6._gear_id_value)) == false) goto L43;
        return true;
    }

    public final int getGear_idValue() {
        return this._gear_id_value;
    }

    public final int getPacket_typeValue() {
        return this._packet_type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L61;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        PacketType r6 = this.packet_type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._packet_type_value) * 37;
        Integer r9 = this.diamonds;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.sender;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.sender_nick;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.sender_avatar;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.total;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.current;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.create_time;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Integer r30 = this.remain_seconds;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.pic_url;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Integer r36 = this.rain_second;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Integer r39 = this.current_diamonds;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        GearId r42 = this.gear_id;
        if (r42 == null) goto L59;
        r3 = r42.hashCode();
    L59:
        int r43 = ((r41 + r3) * 37) + this._gear_id_value;
        this.hashCode = r43;
        return r43;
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
    L61:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.id = this.id;
        r0.packet_type = this.packet_type;
        Builder.access$002(r0, this._packet_type_value);
        r0.diamonds = this.diamonds.intValue();
        r0.sender = this.sender.longValue();
        r0.sender_nick = this.sender_nick;
        r0.sender_avatar = this.sender_avatar;
        r0.total = this.total.intValue();
        r0.current = this.current.intValue();
        r0.create_time = this.create_time.longValue();
        r0.remain_seconds = this.remain_seconds.intValue();
        r0.pic_url = this.pic_url;
        r0.rain_second = this.rain_second.intValue();
        r0.current_diamonds = this.current_diamonds.intValue();
        r0.gear_id = this.gear_id;
        Builder.access$102(r0, this._gear_id_value);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
