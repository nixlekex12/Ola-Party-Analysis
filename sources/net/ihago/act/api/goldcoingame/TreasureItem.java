package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class TreasureItem extends AndroidMessage<TreasureItem, Builder> {
    public static final ProtoAdapter<TreasureItem> ADAPTER = null;
    public static final Parcelable.Creator<TreasureItem> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final Integer DEFAULT_COIN = null;
    public static final Long DEFAULT_CURRENT_TIME = null;
    public static final String DEFAULT_DESCRIBE = "";
    public static final Long DEFAULT_END_TIME = null;
    public static final Long DEFAULT_HAVE_TREASURE_TIMES = null;
    public static final Integer DEFAULT_ITEM_ID = null;
    public static final Integer DEFAULT_JOIN_NUM = null;
    public static final String DEFAULT_NAME = "";
    public static final String DEFAULT_NICK = "";
    public static final Integer DEFAULT_PERSON_LIMIT = null;
    public static final String DEFAULT_PIC_URL = "";
    public static final Long DEFAULT_START_TIME = null;
    public static final Integer DEFAULT_STATUS = null;
    public static final Integer DEFAULT_TREASURE_ID = null;
    public static final Integer DEFAULT_TREASURE_TIMES = null;
    public static final ItemType DEFAULT_TYPE = null;
    public static final Long DEFAULT_VID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 16)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer coin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long current_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String describe;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long end_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 18)
    public final Long have_treasure_times;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer item_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer join_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 17)
    public final String nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer person_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String pic_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long start_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer treasure_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer treasure_times;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.ItemType#ADAPTER", tag = 6)
    public final ItemType type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 15)
    public final Long vid;

    public static final class Builder extends Message.Builder<TreasureItem, Builder> {
        private int _type_value;
        public String avatar;
        public int coin;
        public long current_time;
        public String describe;
        public long end_time;
        public long have_treasure_times;
        public int item_id;
        public int join_num;
        public String name;
        public String nick;
        public int person_limit;
        public String pic_url;
        public long start_time;
        public int status;
        public int treasure_id;
        public int treasure_times;
        public ItemType type;
        public long vid;

        public Builder() {
        }

        static /* synthetic */ int access$000(Builder r0) {
            return r0._type_value;
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._type_value = r1;
            return r1;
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
        public TreasureItem build() {
            return new TreasureItem(this, super.buildUnknownFields());
        }

        public Builder coin(Integer r1) {
            this.coin = r1.intValue();
            return this;
        }

        public Builder current_time(Long r3) {
            this.current_time = r3.longValue();
            return this;
        }

        public Builder describe(String r1) {
            this.describe = r1;
            return this;
        }

        public Builder end_time(Long r3) {
            this.end_time = r3.longValue();
            return this;
        }

        public Builder have_treasure_times(Long r3) {
            this.have_treasure_times = r3.longValue();
            return this;
        }

        public Builder item_id(Integer r1) {
            this.item_id = r1.intValue();
            return this;
        }

        public Builder join_num(Integer r1) {
            this.join_num = r1.intValue();
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder nick(String r1) {
            this.nick = r1;
            return this;
        }

        public Builder person_limit(Integer r1) {
            this.person_limit = r1.intValue();
            return this;
        }

        public Builder pic_url(String r1) {
            this.pic_url = r1;
            return this;
        }

        public Builder start_time(Long r3) {
            this.start_time = r3.longValue();
            return this;
        }

        public Builder status(Integer r1) {
            this.status = r1.intValue();
            return this;
        }

        public Builder treasure_id(Integer r1) {
            this.treasure_id = r1.intValue();
            return this;
        }

        public Builder treasure_times(Integer r1) {
            this.treasure_times = r1.intValue();
            return this;
        }

        public Builder type(ItemType r2) {
            this.type = r2;
            if (r2 == ItemType.UNRECOGNIZED) goto L5;
            this._type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder vid(Long r3) {
            this.vid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<TreasureItem> r0 = ProtoAdapter.newMessageAdapter(TreasureItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ITEM_ID = 0;
        DEFAULT_COIN = 0;
        DEFAULT_TYPE = ItemType.kPhoneCharge;
        DEFAULT_TREASURE_ID = 0;
        DEFAULT_STATUS = 0;
        DEFAULT_PERSON_LIMIT = 0;
        DEFAULT_TREASURE_TIMES = 0;
        DEFAULT_JOIN_NUM = 0;
        DEFAULT_START_TIME = 0L;
        DEFAULT_END_TIME = 0L;
        DEFAULT_CURRENT_TIME = 0L;
        DEFAULT_VID = 0L;
        DEFAULT_HAVE_TREASURE_TIMES = 0L;
    }

    public TreasureItem(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this._type_value = DEFAULT_TYPE.getValue();
        this.item_id = Integer.valueOf(r3.item_id);
        this.name = r3.name;
        this.pic_url = r3.pic_url;
        this.coin = Integer.valueOf(r3.coin);
        this.describe = r3.describe;
        this.type = r3.type;
        this._type_value = Builder.access$000(r3);
        this.treasure_id = Integer.valueOf(r3.treasure_id);
        this.status = Integer.valueOf(r3.status);
        this.person_limit = Integer.valueOf(r3.person_limit);
        this.treasure_times = Integer.valueOf(r3.treasure_times);
        this.join_num = Integer.valueOf(r3.join_num);
        this.start_time = Long.valueOf(r3.start_time);
        this.end_time = Long.valueOf(r3.end_time);
        this.current_time = Long.valueOf(r3.current_time);
        this.vid = Long.valueOf(r3.vid);
        this.avatar = r3.avatar;
        this.nick = r3.nick;
        this.have_treasure_times = Long.valueOf(r3.have_treasure_times);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TreasureItem) == true) goto L8;
        return false;
    L8:
        TreasureItem r6 = (TreasureItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L49:
        return false;
    L11:
        if (Internal.equals(this.item_id, r6.item_id) == false) goto L49;
        if (Internal.equals(this.name, r6.name) == false) goto L49;
        if (Internal.equals(this.pic_url, r6.pic_url) == false) goto L49;
        if (Internal.equals(this.coin, r6.coin) == false) goto L49;
        if (Internal.equals(this.describe, r6.describe) == false) goto L49;
        if (Internal.equals(this.type, r6.type) == false) goto L49;
        if (Internal.equals(Integer.valueOf(this._type_value), Integer.valueOf(r6._type_value)) == false) goto L49;
        if (Internal.equals(this.treasure_id, r6.treasure_id) == false) goto L49;
        if (Internal.equals(this.status, r6.status) == false) goto L49;
        if (Internal.equals(this.person_limit, r6.person_limit) == false) goto L49;
        if (Internal.equals(this.treasure_times, r6.treasure_times) == false) goto L49;
        if (Internal.equals(this.join_num, r6.join_num) == false) goto L49;
        if (Internal.equals(this.start_time, r6.start_time) == false) goto L49;
        if (Internal.equals(this.end_time, r6.end_time) == false) goto L49;
        if (Internal.equals(this.current_time, r6.current_time) == false) goto L49;
        if (Internal.equals(this.vid, r6.vid) == false) goto L49;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L49;
        if (Internal.equals(this.nick, r6.nick) == false) goto L49;
        if (Internal.equals(this.have_treasure_times, r6.have_treasure_times) == false) goto L49;
        return true;
    }

    public final int getTypeValue() {
        return this._type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L77;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.item_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.name;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.pic_url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.coin;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.describe;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        ItemType r18 = this.type;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (((r17 + r19) * 37) + this._type_value) * 37;
        Integer r21 = this.treasure_id;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.status;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Integer r27 = this.person_limit;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Integer r30 = this.treasure_times;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Integer r33 = this.join_num;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Long r36 = this.start_time;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Long r39 = this.end_time;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Long r42 = this.current_time;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        Long r45 = this.vid;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        String r48 = this.avatar;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        String r51 = this.nick;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (r50 + r52) * 37;
        Long r54 = this.have_treasure_times;
        if (r54 == null) goto L75;
        r3 = r54.hashCode();
    L75:
        int r55 = r53 + r3;
        this.hashCode = r55;
        return r55;
    L71:
        r52 = 0;
        goto L72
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
    L77:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.item_id = this.item_id.intValue();
        r0.name = this.name;
        r0.pic_url = this.pic_url;
        r0.coin = this.coin.intValue();
        r0.describe = this.describe;
        r0.type = this.type;
        Builder.access$002(r0, this._type_value);
        r0.treasure_id = this.treasure_id.intValue();
        r0.status = this.status.intValue();
        r0.person_limit = this.person_limit.intValue();
        r0.treasure_times = this.treasure_times.intValue();
        r0.join_num = this.join_num.intValue();
        r0.start_time = this.start_time.longValue();
        r0.end_time = this.end_time.longValue();
        r0.current_time = this.current_time.longValue();
        r0.vid = this.vid.longValue();
        r0.avatar = this.avatar;
        r0.nick = this.nick;
        r0.have_treasure_times = this.have_treasure_times.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
