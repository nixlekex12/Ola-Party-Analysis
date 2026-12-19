package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ExchangeRecord extends AndroidMessage<ExchangeRecord, Builder> {
    public static final ProtoAdapter<ExchangeRecord> ADAPTER = null;
    public static final Parcelable.Creator<ExchangeRecord> CREATOR = null;
    public static final Integer DEFAULT_COINS = null;
    public static final Integer DEFAULT_DENOMINATION = null;
    public static final Long DEFAULT_EXCHANGE_ID = null;
    public static final String DEFAULT_EXCHANGE_TIME = "";
    public static final String DEFAULT_EXPIRE_TIME = "";
    public static final Integer DEFAULT_FRAME_ID = null;
    public static final Integer DEFAULT_GAME_TIMES = null;
    public static final Long DEFAULT_ID = null;
    public static final Integer DEFAULT_ITEM_ID = null;
    public static final String DEFAULT_ITEM_NAME = "";
    public static final String DEFAULT_REGISTER_TIME = "";
    public static final ItemType DEFAULT_TYPE = null;
    public static final Long DEFAULT_UID = null;
    public static final Integer DEFAULT_WIN_TIMES = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer coins;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer denomination;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long exchange_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String exchange_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String expire_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer frame_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 14)
    public final Integer game_times;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer item_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String item_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String register_time;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.ItemType#ADAPTER", tag = 5)
    public final ItemType type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 15)
    public final Integer win_times;

    public static final class Builder extends Message.Builder<ExchangeRecord, Builder> {
        private int _type_value;
        public int coins;
        public int denomination;
        public long exchange_id;
        public String exchange_time;
        public String expire_time;
        public int frame_id;
        public int game_times;
        public long id;
        public int item_id;
        public String item_name;
        public String register_time;
        public ItemType type;
        public long uid;
        public int win_times;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._type_value = r1;
            return r1;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ExchangeRecord build() {
            return new ExchangeRecord(Long.valueOf(this.id), Long.valueOf(this.uid), Integer.valueOf(this.item_id), this.type, this._type_value, this.item_name, Integer.valueOf(this.coins), Long.valueOf(this.exchange_id), Integer.valueOf(this.denomination), Integer.valueOf(this.frame_id), this.exchange_time, this.expire_time, this.register_time, Integer.valueOf(this.game_times), Integer.valueOf(this.win_times), super.buildUnknownFields());
        }

        public Builder coins(Integer r1) {
            this.coins = r1.intValue();
            return this;
        }

        public Builder denomination(Integer r1) {
            this.denomination = r1.intValue();
            return this;
        }

        public Builder exchange_id(Long r3) {
            this.exchange_id = r3.longValue();
            return this;
        }

        public Builder exchange_time(String r1) {
            this.exchange_time = r1;
            return this;
        }

        public Builder expire_time(String r1) {
            this.expire_time = r1;
            return this;
        }

        public Builder frame_id(Integer r1) {
            this.frame_id = r1.intValue();
            return this;
        }

        public Builder game_times(Integer r1) {
            this.game_times = r1.intValue();
            return this;
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }

        public Builder item_id(Integer r1) {
            this.item_id = r1.intValue();
            return this;
        }

        public Builder item_name(String r1) {
            this.item_name = r1;
            return this;
        }

        public Builder register_time(String r1) {
            this.register_time = r1;
            return this;
        }

        public Builder type(ItemType r2) {
            this.type = r2;
            if (r2 == ItemType.UNRECOGNIZED) goto L5;
            this._type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }

        public Builder win_times(Integer r1) {
            this.win_times = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ExchangeRecord> r0 = ProtoAdapter.newMessageAdapter(ExchangeRecord.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
        DEFAULT_UID = 0L;
        DEFAULT_ITEM_ID = 0;
        DEFAULT_TYPE = ItemType.kPhoneCharge;
        DEFAULT_COINS = 0;
        DEFAULT_EXCHANGE_ID = 0L;
        DEFAULT_DENOMINATION = 0;
        DEFAULT_FRAME_ID = 0;
        DEFAULT_GAME_TIMES = 0;
        DEFAULT_WIN_TIMES = 0;
    }

    public ExchangeRecord(Long r18, Long r19, Integer r20, ItemType r21, int r22, String r23, Integer r24, Long r25, Integer r26, Integer r27, String r28, String r29, String r30, Integer r31, Integer r32) {
        this(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, ByteString.EMPTY);
    }

    public ExchangeRecord(Long r4, Long r5, Integer r6, ItemType r7, int r8, String r9, Integer r10, Long r11, Integer r12, Integer r13, String r14, String r15, String r16, Integer r17, Integer r18, ByteString r19) {
        super(ADAPTER, r19);
        DEFAULT_TYPE.getValue();
        this.id = r4;
        this.uid = r5;
        this.item_id = r6;
        this.type = r7;
        this._type_value = r8;
        this.item_name = r9;
        this.coins = r10;
        this.exchange_id = r11;
        this.denomination = r12;
        this.frame_id = r13;
        this.exchange_time = r14;
        this.expire_time = r15;
        this.register_time = r16;
        this.game_times = r17;
        this.win_times = r18;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ExchangeRecord) == true) goto L8;
        return false;
    L8:
        ExchangeRecord r6 = (ExchangeRecord) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L41:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L41;
        if (Internal.equals(this.uid, r6.uid) == false) goto L41;
        if (Internal.equals(this.item_id, r6.item_id) == false) goto L41;
        if (Internal.equals(this.type, r6.type) == false) goto L41;
        if (Internal.equals(Integer.valueOf(this._type_value), Integer.valueOf(r6._type_value)) == false) goto L41;
        if (Internal.equals(this.item_name, r6.item_name) == false) goto L41;
        if (Internal.equals(this.coins, r6.coins) == false) goto L41;
        if (Internal.equals(this.exchange_id, r6.exchange_id) == false) goto L41;
        if (Internal.equals(this.denomination, r6.denomination) == false) goto L41;
        if (Internal.equals(this.frame_id, r6.frame_id) == false) goto L41;
        if (Internal.equals(this.exchange_time, r6.exchange_time) == false) goto L41;
        if (Internal.equals(this.expire_time, r6.expire_time) == false) goto L41;
        if (Internal.equals(this.register_time, r6.register_time) == false) goto L41;
        if (Internal.equals(this.game_times, r6.game_times) == false) goto L41;
        if (Internal.equals(this.win_times, r6.win_times) == false) goto L41;
        return true;
    }

    public final int getTypeValue() {
        return this._type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L61;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.item_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        ItemType r12 = this.type;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this._type_value) * 37;
        String r15 = this.item_name;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.coins;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.exchange_id;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.denomination;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Integer r27 = this.frame_id;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.exchange_time;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        String r33 = this.expire_time;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.register_time;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Integer r39 = this.game_times;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Integer r42 = this.win_times;
        if (r42 == null) goto L59;
        r3 = r42.hashCode();
    L59:
        int r43 = r41 + r3;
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
        r0.id = this.id.longValue();
        r0.uid = this.uid.longValue();
        r0.item_id = this.item_id.intValue();
        r0.type = this.type;
        Builder.access$002(r0, this._type_value);
        r0.item_name = this.item_name;
        r0.coins = this.coins.intValue();
        r0.exchange_id = this.exchange_id.longValue();
        r0.denomination = this.denomination.intValue();
        r0.frame_id = this.frame_id.intValue();
        r0.exchange_time = this.exchange_time;
        r0.expire_time = this.expire_time;
        r0.register_time = this.register_time;
        r0.game_times = this.game_times.intValue();
        r0.win_times = this.win_times.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
