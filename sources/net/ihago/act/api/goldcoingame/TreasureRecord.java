package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class TreasureRecord extends AndroidMessage<TreasureRecord, Builder> {
    public static final ProtoAdapter<TreasureRecord> ADAPTER = null;
    public static final Parcelable.Creator<TreasureRecord> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final Integer DEFAULT_ITEM_ID = null;
    public static final String DEFAULT_NICK = "";
    public static final Integer DEFAULT_TREASURE_ID = null;
    public static final Integer DEFAULT_TREASURE_NUM = null;
    public static final ItemType DEFAULT_TYPE = null;
    public static final Long DEFAULT_UPDATE_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String avatar;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer item_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer treasure_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer treasure_num;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.ItemType#ADAPTER", tag = 3)
    public final ItemType type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long update_time;

    public static final class Builder extends Message.Builder<TreasureRecord, Builder> {
        private int _type_value;
        public String avatar;
        public int item_id;
        public String nick;
        public int treasure_id;
        public int treasure_num;
        public ItemType type;
        public long update_time;

        public Builder() {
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
        public TreasureRecord build() {
            return new TreasureRecord(Integer.valueOf(this.item_id), Integer.valueOf(this.treasure_id), this.type, this._type_value, this.nick, this.avatar, Integer.valueOf(this.treasure_num), Long.valueOf(this.update_time), super.buildUnknownFields());
        }

        public Builder item_id(Integer r1) {
            this.item_id = r1.intValue();
            return this;
        }

        public Builder nick(String r1) {
            this.nick = r1;
            return this;
        }

        public Builder treasure_id(Integer r1) {
            this.treasure_id = r1.intValue();
            return this;
        }

        public Builder treasure_num(Integer r1) {
            this.treasure_num = r1.intValue();
            return this;
        }

        public Builder type(ItemType r2) {
            this.type = r2;
            if (r2 == ItemType.UNRECOGNIZED) goto L5;
            this._type_value = r2.getValue();
        L5:
            return this;
        }

        public Builder update_time(Long r3) {
            this.update_time = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<TreasureRecord> r0 = ProtoAdapter.newMessageAdapter(TreasureRecord.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ITEM_ID = 0;
        DEFAULT_TREASURE_ID = 0;
        DEFAULT_TYPE = ItemType.kPhoneCharge;
        DEFAULT_TREASURE_NUM = 0;
        DEFAULT_UPDATE_TIME = 0L;
    }

    public TreasureRecord(Integer r11, Integer r12, ItemType r13, int r14, String r15, String r16, Integer r17, Long r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public TreasureRecord(Integer r2, Integer r3, ItemType r4, int r5, String r6, String r7, Integer r8, Long r9, ByteString r10) {
        super(ADAPTER, r10);
        DEFAULT_TYPE.getValue();
        this.item_id = r2;
        this.treasure_id = r3;
        this.type = r4;
        this._type_value = r5;
        this.nick = r6;
        this.avatar = r7;
        this.treasure_num = r8;
        this.update_time = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TreasureRecord) == true) goto L8;
        return false;
    L8:
        TreasureRecord r6 = (TreasureRecord) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.item_id, r6.item_id) == false) goto L27;
        if (Internal.equals(this.treasure_id, r6.treasure_id) == false) goto L27;
        if (Internal.equals(this.type, r6.type) == false) goto L27;
        if (Internal.equals(Integer.valueOf(this._type_value), Integer.valueOf(r6._type_value)) == false) goto L27;
        if (Internal.equals(this.nick, r6.nick) == false) goto L27;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L27;
        if (Internal.equals(this.treasure_num, r6.treasure_num) == false) goto L27;
        if (Internal.equals(this.update_time, r6.update_time) == false) goto L27;
        return true;
    }

    public final int getTypeValue() {
        return this._type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.item_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.treasure_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        ItemType r9 = this.type;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this._type_value) * 37;
        String r12 = this.nick;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.avatar;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.treasure_num;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.update_time;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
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
    L33:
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
        r0.treasure_id = this.treasure_id.intValue();
        r0.type = this.type;
        Builder.access$002(r0, this._type_value);
        r0.nick = this.nick;
        r0.avatar = this.avatar;
        r0.treasure_num = this.treasure_num.intValue();
        r0.update_time = this.update_time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
