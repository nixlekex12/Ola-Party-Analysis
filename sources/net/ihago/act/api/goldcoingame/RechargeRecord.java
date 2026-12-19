package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class RechargeRecord extends AndroidMessage<RechargeRecord, Builder> {
    public static final ProtoAdapter<RechargeRecord> ADAPTER = null;
    public static final Parcelable.Creator<RechargeRecord> CREATOR = null;
    public static final Long DEFAULT_BIND_STATE = null;
    public static final Integer DEFAULT_DENOMINATION = null;
    public static final Long DEFAULT_EXCHANGE_ID = null;
    public static final Long DEFAULT_ID = null;
    public static final Integer DEFAULT_ITEM_ID = null;
    public static final String DEFAULT_ITEM_NAME = "";
    public static final String DEFAULT_PHONE = "";
    public static final Long DEFAULT_RECHARGE_STATE = null;
    public static final String DEFAULT_RECHARGE_TIME = "";
    public static final ItemType DEFAULT_TYPE = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long bind_state;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer denomination;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long exchange_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer item_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String item_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String phone;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long recharge_state;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String recharge_time;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.ItemType#ADAPTER", tag = 4)
    public final ItemType type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long uid;

    public static final class Builder extends Message.Builder<RechargeRecord, Builder> {
        private int _type_value;
        public long bind_state;
        public int denomination;
        public long exchange_id;
        public long id;
        public int item_id;
        public String item_name;
        public String phone;
        public long recharge_state;
        public String recharge_time;
        public ItemType type;
        public long uid;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._type_value = r1;
            return r1;
        }

        public Builder bind_state(Long r3) {
            this.bind_state = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RechargeRecord build() {
            return new RechargeRecord(Long.valueOf(this.id), Long.valueOf(this.uid), Integer.valueOf(this.item_id), this.type, this._type_value, this.item_name, Integer.valueOf(this.denomination), this.phone, Long.valueOf(this.exchange_id), this.recharge_time, Long.valueOf(this.recharge_state), Long.valueOf(this.bind_state), super.buildUnknownFields());
        }

        public Builder denomination(Integer r1) {
            this.denomination = r1.intValue();
            return this;
        }

        public Builder exchange_id(Long r3) {
            this.exchange_id = r3.longValue();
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

        public Builder phone(String r1) {
            this.phone = r1;
            return this;
        }

        public Builder recharge_state(Long r3) {
            this.recharge_state = r3.longValue();
            return this;
        }

        public Builder recharge_time(String r1) {
            this.recharge_time = r1;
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
    }

    static {
        ProtoAdapter<RechargeRecord> r0 = ProtoAdapter.newMessageAdapter(RechargeRecord.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
        DEFAULT_UID = 0L;
        DEFAULT_ITEM_ID = 0;
        DEFAULT_TYPE = ItemType.kPhoneCharge;
        DEFAULT_DENOMINATION = 0;
        DEFAULT_EXCHANGE_ID = 0L;
        DEFAULT_RECHARGE_STATE = 0L;
        DEFAULT_BIND_STATE = 0L;
    }

    public RechargeRecord(Long r15, Long r16, Integer r17, ItemType r18, int r19, String r20, Integer r21, String r22, Long r23, String r24, Long r25, Long r26) {
        this(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, ByteString.EMPTY);
    }

    public RechargeRecord(Long r2, Long r3, Integer r4, ItemType r5, int r6, String r7, Integer r8, String r9, Long r10, String r11, Long r12, Long r13, ByteString r14) {
        super(ADAPTER, r14);
        DEFAULT_TYPE.getValue();
        this.id = r2;
        this.uid = r3;
        this.item_id = r4;
        this.type = r5;
        this._type_value = r6;
        this.item_name = r7;
        this.denomination = r8;
        this.phone = r9;
        this.exchange_id = r10;
        this.recharge_time = r11;
        this.recharge_state = r12;
        this.bind_state = r13;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RechargeRecord) == true) goto L8;
        return false;
    L8:
        RechargeRecord r6 = (RechargeRecord) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L35:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L35;
        if (Internal.equals(this.uid, r6.uid) == false) goto L35;
        if (Internal.equals(this.item_id, r6.item_id) == false) goto L35;
        if (Internal.equals(this.type, r6.type) == false) goto L35;
        if (Internal.equals(Integer.valueOf(this._type_value), Integer.valueOf(r6._type_value)) == false) goto L35;
        if (Internal.equals(this.item_name, r6.item_name) == false) goto L35;
        if (Internal.equals(this.denomination, r6.denomination) == false) goto L35;
        if (Internal.equals(this.phone, r6.phone) == false) goto L35;
        if (Internal.equals(this.exchange_id, r6.exchange_id) == false) goto L35;
        if (Internal.equals(this.recharge_time, r6.recharge_time) == false) goto L35;
        if (Internal.equals(this.recharge_state, r6.recharge_state) == false) goto L35;
        if (Internal.equals(this.bind_state, r6.bind_state) == false) goto L35;
        return true;
    }

    public final int getTypeValue() {
        return this._type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L49;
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
        Integer r18 = this.denomination;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.phone;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.exchange_id;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.recharge_time;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.recharge_state;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Long r33 = this.bind_state;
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
        r0.id = this.id.longValue();
        r0.uid = this.uid.longValue();
        r0.item_id = this.item_id.intValue();
        r0.type = this.type;
        Builder.access$002(r0, this._type_value);
        r0.item_name = this.item_name;
        r0.denomination = this.denomination.intValue();
        r0.phone = this.phone;
        r0.exchange_id = this.exchange_id.longValue();
        r0.recharge_time = this.recharge_time;
        r0.recharge_state = this.recharge_state.longValue();
        r0.bind_state = this.bind_state.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
