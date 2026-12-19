package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class TreasureWinnerRsp extends AndroidMessage<TreasureWinnerRsp, Builder> {
    public static final ProtoAdapter<TreasureWinnerRsp> ADAPTER = null;
    public static final Parcelable.Creator<TreasureWinnerRsp> CREATOR = null;
    public static final String DEFAULT_AVATAR = "";
    public static final Long DEFAULT_IS_WINNERINFO = null;
    public static final Integer DEFAULT_ITEM_ID = null;
    public static final String DEFAULT_NAME = "";
    public static final String DEFAULT_NICK = "";
    public static final String DEFAULT_PIC_URL = "";
    public static final String DEFAULT_TREASURE_CODE = "";
    public static final Integer DEFAULT_TREASURE_ID = null;
    public static final ItemType DEFAULT_TYPE = null;
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String avatar;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.BaseRsp#ADAPTER", tag = 1)
    public final BaseRsp base;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long is_winnerinfo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer item_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String pic_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String treasure_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer treasure_id;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.ItemType#ADAPTER", tag = 4)
    public final ItemType type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long uid;

    public static final class Builder extends Message.Builder<TreasureWinnerRsp, Builder> {
        private int _type_value;
        public String avatar;
        public BaseRsp base;
        public long is_winnerinfo;
        public int item_id;
        public String name;
        public String nick;
        public String pic_url;
        public String treasure_code;
        public int treasure_id;
        public ItemType type;
        public long uid;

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

        public Builder base(BaseRsp r1) {
            this.base = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TreasureWinnerRsp build() {
            return new TreasureWinnerRsp(this.base, Integer.valueOf(this.item_id), Integer.valueOf(this.treasure_id), this.type, this._type_value, this.name, this.pic_url, this.treasure_code, Long.valueOf(this.uid), this.nick, this.avatar, Long.valueOf(this.is_winnerinfo), super.buildUnknownFields());
        }

        public Builder is_winnerinfo(Long r3) {
            this.is_winnerinfo = r3.longValue();
            return this;
        }

        public Builder item_id(Integer r1) {
            this.item_id = r1.intValue();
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

        public Builder pic_url(String r1) {
            this.pic_url = r1;
            return this;
        }

        public Builder treasure_code(String r1) {
            this.treasure_code = r1;
            return this;
        }

        public Builder treasure_id(Integer r1) {
            this.treasure_id = r1.intValue();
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
        ProtoAdapter<TreasureWinnerRsp> r0 = ProtoAdapter.newMessageAdapter(TreasureWinnerRsp.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ITEM_ID = 0;
        DEFAULT_TREASURE_ID = 0;
        DEFAULT_TYPE = ItemType.kPhoneCharge;
        DEFAULT_UID = 0L;
        DEFAULT_IS_WINNERINFO = 0L;
    }

    public TreasureWinnerRsp(BaseRsp r15, Integer r16, Integer r17, ItemType r18, int r19, String r20, String r21, String r22, Long r23, String r24, String r25, Long r26) {
        this(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, ByteString.EMPTY);
    }

    public TreasureWinnerRsp(BaseRsp r2, Integer r3, Integer r4, ItemType r5, int r6, String r7, String r8, String r9, Long r10, String r11, String r12, Long r13, ByteString r14) {
        super(ADAPTER, r14);
        DEFAULT_TYPE.getValue();
        this.base = r2;
        this.item_id = r3;
        this.treasure_id = r4;
        this.type = r5;
        this._type_value = r6;
        this.name = r7;
        this.pic_url = r8;
        this.treasure_code = r9;
        this.uid = r10;
        this.nick = r11;
        this.avatar = r12;
        this.is_winnerinfo = r13;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TreasureWinnerRsp) == true) goto L8;
        return false;
    L8:
        TreasureWinnerRsp r6 = (TreasureWinnerRsp) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L35:
        return false;
    L11:
        if (Internal.equals(this.base, r6.base) == false) goto L35;
        if (Internal.equals(this.item_id, r6.item_id) == false) goto L35;
        if (Internal.equals(this.treasure_id, r6.treasure_id) == false) goto L35;
        if (Internal.equals(this.type, r6.type) == false) goto L35;
        if (Internal.equals(Integer.valueOf(this._type_value), Integer.valueOf(r6._type_value)) == false) goto L35;
        if (Internal.equals(this.name, r6.name) == false) goto L35;
        if (Internal.equals(this.pic_url, r6.pic_url) == false) goto L35;
        if (Internal.equals(this.treasure_code, r6.treasure_code) == false) goto L35;
        if (Internal.equals(this.uid, r6.uid) == false) goto L35;
        if (Internal.equals(this.nick, r6.nick) == false) goto L35;
        if (Internal.equals(this.avatar, r6.avatar) == false) goto L35;
        if (Internal.equals(this.is_winnerinfo, r6.is_winnerinfo) == false) goto L35;
        return true;
    }

    public final int getTypeValue() {
        return this._type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L49;
        int r1 = unknownFields().hashCode() * 37;
        BaseRsp r2 = this.base;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.item_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.treasure_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        ItemType r12 = this.type;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (((r11 + r13) * 37) + this._type_value) * 37;
        String r15 = this.name;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.pic_url;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.treasure_code;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.uid;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.nick;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.avatar;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Long r33 = this.is_winnerinfo;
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
        r0.base = this.base;
        r0.item_id = this.item_id.intValue();
        r0.treasure_id = this.treasure_id.intValue();
        r0.type = this.type;
        Builder.access$002(r0, this._type_value);
        r0.name = this.name;
        r0.pic_url = this.pic_url;
        r0.treasure_code = this.treasure_code;
        r0.uid = this.uid.longValue();
        r0.nick = this.nick;
        r0.avatar = this.avatar;
        r0.is_winnerinfo = this.is_winnerinfo.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
