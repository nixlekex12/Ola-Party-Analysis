package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.api.ConnectionResult;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class MallItem extends AndroidMessage<MallItem, Builder> {
    public static final ProtoAdapter<MallItem> ADAPTER = null;
    public static final Parcelable.Creator<MallItem> CREATOR = null;
    public static final Integer DEFAULT_COINS = null;
    public static final String DEFAULT_COUNTRY = "";
    public static final Long DEFAULT_CURRENT_TIME = null;
    public static final Integer DEFAULT_DENOMINATION = null;
    public static final String DEFAULT_DENOMINATION_CODE = "";
    public static final String DEFAULT_DESC = "";
    public static final Long DEFAULT_EXPIRE_SECOND = null;
    public static final Long DEFAULT_EXPIRE_TIME = null;
    public static final String DEFAULT_GAME_ID = "";
    public static final String DEFAULT_GAME_NAME = "";
    public static final Integer DEFAULT_GAME_TYPE = null;
    public static final Boolean DEFAULT_HAS_REACH_LIMIT = null;
    public static final Integer DEFAULT_ITEM_ID = null;
    public static final String DEFAULT_JUMP_URL = "";
    public static final String DEFAULT_NAME = "";
    public static final Integer DEFAULT_PERSON_LIMIT = null;
    public static final String DEFAULT_PIC_URL = "";
    public static final String DEFAULT_REDEEM_CODE = "";
    public static final Integer DEFAULT_REMAIN = null;
    public static final String DEFAULT_TAG = "";
    public static final Integer DEFAULT_TOTAL = null;
    public static final ItemType DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer coins;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final String country;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 17)
    public final Long current_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer denomination;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 23)
    public final String denomination_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String desc;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long expire_second;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 16)
    public final Long expire_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 18)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = ConnectionResult.SERVICE_MISSING_PERMISSION)
    public final String game_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 20)
    public final Integer game_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 24)
    public final Boolean has_reach_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer item_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 21)
    public final String jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 14)
    public final Integer person_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String pic_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = AvailableCode.ERROR_ON_ACTIVITY_RESULT)
    public final String redeem_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public final Integer remain;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String tag;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer total;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.ItemType#ADAPTER", tag = 2)
    public final ItemType type;

    public static final class Builder extends Message.Builder<MallItem, Builder> {
        private int _type_value;
        public int coins;
        public String country;
        public long current_time;
        public int denomination;
        public String denomination_code;
        public String desc;
        public long expire_second;
        public long expire_time;
        public String game_id;
        public String game_name;
        public int game_type;
        public boolean has_reach_limit;
        public int item_id;
        public String jump_url;
        public String name;
        public int person_limit;
        public String pic_url;
        public String redeem_code;
        public int remain;
        public String tag;
        public int total;
        public ItemType type;

        public Builder() {
        }

        static /* synthetic */ int access$000(Builder r0) {
            return r0._type_value;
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
        public MallItem build() {
            return new MallItem(this, super.buildUnknownFields());
        }

        public Builder coins(Integer r1) {
            this.coins = r1.intValue();
            return this;
        }

        public Builder country(String r1) {
            this.country = r1;
            return this;
        }

        public Builder current_time(Long r3) {
            this.current_time = r3.longValue();
            return this;
        }

        public Builder denomination(Integer r1) {
            this.denomination = r1.intValue();
            return this;
        }

        public Builder denomination_code(String r1) {
            this.denomination_code = r1;
            return this;
        }

        public Builder desc(String r1) {
            this.desc = r1;
            return this;
        }

        public Builder expire_second(Long r3) {
            this.expire_second = r3.longValue();
            return this;
        }

        public Builder expire_time(Long r3) {
            this.expire_time = r3.longValue();
            return this;
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder game_name(String r1) {
            this.game_name = r1;
            return this;
        }

        public Builder game_type(Integer r1) {
            this.game_type = r1.intValue();
            return this;
        }

        public Builder has_reach_limit(Boolean r1) {
            this.has_reach_limit = r1.booleanValue();
            return this;
        }

        public Builder item_id(Integer r1) {
            this.item_id = r1.intValue();
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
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

        public Builder redeem_code(String r1) {
            this.redeem_code = r1;
            return this;
        }

        public Builder remain(Integer r1) {
            this.remain = r1.intValue();
            return this;
        }

        public Builder tag(String r1) {
            this.tag = r1;
            return this;
        }

        public Builder total(Integer r1) {
            this.total = r1.intValue();
            return this;
        }

        public Builder type(ItemType r2) {
            this.type = r2;
            if (r2 == ItemType.UNRECOGNIZED) goto L5;
            this._type_value = r2.getValue();
        L5:
            return this;
        }
    }

    static {
        ProtoAdapter<MallItem> r0 = ProtoAdapter.newMessageAdapter(MallItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ITEM_ID = 0;
        DEFAULT_TYPE = ItemType.kPhoneCharge;
        DEFAULT_EXPIRE_SECOND = 0L;
        DEFAULT_COINS = 0;
        DEFAULT_DENOMINATION = 0;
        DEFAULT_TOTAL = 0;
        DEFAULT_REMAIN = 0;
        DEFAULT_PERSON_LIMIT = 0;
        DEFAULT_EXPIRE_TIME = 0L;
        DEFAULT_CURRENT_TIME = 0L;
        DEFAULT_GAME_TYPE = 0;
        DEFAULT_HAS_REACH_LIMIT = Boolean.FALSE;
    }

    public MallItem(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this._type_value = DEFAULT_TYPE.getValue();
        this.item_id = Integer.valueOf(r3.item_id);
        this.type = r3.type;
        this._type_value = Builder.access$000(r3);
        this.name = r3.name;
        this.pic_url = r3.pic_url;
        this.expire_second = Long.valueOf(r3.expire_second);
        this.coins = Integer.valueOf(r3.coins);
        this.denomination = Integer.valueOf(r3.denomination);
        this.desc = r3.desc;
        this.total = Integer.valueOf(r3.total);
        this.remain = Integer.valueOf(r3.remain);
        this.person_limit = Integer.valueOf(r3.person_limit);
        this.tag = r3.tag;
        this.expire_time = Long.valueOf(r3.expire_time);
        this.current_time = Long.valueOf(r3.current_time);
        this.game_id = r3.game_id;
        this.game_name = r3.game_name;
        this.game_type = Integer.valueOf(r3.game_type);
        this.jump_url = r3.jump_url;
        this.country = r3.country;
        this.denomination_code = r3.denomination_code;
        this.has_reach_limit = Boolean.valueOf(r3.has_reach_limit);
        this.redeem_code = r3.redeem_code;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MallItem) == true) goto L8;
        return false;
    L8:
        MallItem r6 = (MallItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L57:
        return false;
    L11:
        if (Internal.equals(this.item_id, r6.item_id) == false) goto L57;
        if (Internal.equals(this.type, r6.type) == false) goto L57;
        if (Internal.equals(Integer.valueOf(this._type_value), Integer.valueOf(r6._type_value)) == false) goto L57;
        if (Internal.equals(this.name, r6.name) == false) goto L57;
        if (Internal.equals(this.pic_url, r6.pic_url) == false) goto L57;
        if (Internal.equals(this.expire_second, r6.expire_second) == false) goto L57;
        if (Internal.equals(this.coins, r6.coins) == false) goto L57;
        if (Internal.equals(this.denomination, r6.denomination) == false) goto L57;
        if (Internal.equals(this.desc, r6.desc) == false) goto L57;
        if (Internal.equals(this.total, r6.total) == false) goto L57;
        if (Internal.equals(this.remain, r6.remain) == false) goto L57;
        if (Internal.equals(this.person_limit, r6.person_limit) == false) goto L57;
        if (Internal.equals(this.tag, r6.tag) == false) goto L57;
        if (Internal.equals(this.expire_time, r6.expire_time) == false) goto L57;
        if (Internal.equals(this.current_time, r6.current_time) == false) goto L57;
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L57;
        if (Internal.equals(this.game_name, r6.game_name) == false) goto L57;
        if (Internal.equals(this.game_type, r6.game_type) == false) goto L57;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L57;
        if (Internal.equals(this.country, r6.country) == false) goto L57;
        if (Internal.equals(this.denomination_code, r6.denomination_code) == false) goto L57;
        if (Internal.equals(this.has_reach_limit, r6.has_reach_limit) == false) goto L57;
        if (Internal.equals(this.redeem_code, r6.redeem_code) == false) goto L57;
        return true;
    }

    public final int getTypeValue() {
        return this._type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L93;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.item_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        ItemType r6 = this.type;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this._type_value) * 37;
        String r9 = this.name;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.pic_url;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.expire_second;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.coins;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.denomination;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.desc;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Integer r27 = this.total;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Integer r30 = this.remain;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Integer r33 = this.person_limit;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        String r36 = this.tag;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Long r39 = this.expire_time;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Long r42 = this.current_time;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        String r45 = this.game_id;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        String r48 = this.game_name;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        Integer r51 = this.game_type;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (r50 + r52) * 37;
        String r54 = this.jump_url;
        if (r54 == null) goto L75;
        int r55 = r54.hashCode();
    L76:
        int r56 = (r53 + r55) * 37;
        String r57 = this.country;
        if (r57 == null) goto L79;
        int r58 = r57.hashCode();
    L80:
        int r59 = (r56 + r58) * 37;
        String r60 = this.denomination_code;
        if (r60 == null) goto L83;
        int r61 = r60.hashCode();
    L84:
        int r62 = (r59 + r61) * 37;
        Boolean r63 = this.has_reach_limit;
        if (r63 == null) goto L87;
        int r64 = r63.hashCode();
    L88:
        int r65 = (r62 + r64) * 37;
        String r66 = this.redeem_code;
        if (r66 == null) goto L91;
        r3 = r66.hashCode();
    L91:
        int r67 = r65 + r3;
        this.hashCode = r67;
        return r67;
    L87:
        r64 = 0;
        goto L88
    L83:
        r61 = 0;
        goto L84
    L79:
        r58 = 0;
        goto L80
    L75:
        r55 = 0;
        goto L76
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
    L93:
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
        r0.type = this.type;
        Builder.access$002(r0, this._type_value);
        r0.name = this.name;
        r0.pic_url = this.pic_url;
        r0.expire_second = this.expire_second.longValue();
        r0.coins = this.coins.intValue();
        r0.denomination = this.denomination.intValue();
        r0.desc = this.desc;
        r0.total = this.total.intValue();
        r0.remain = this.remain.intValue();
        r0.person_limit = this.person_limit.intValue();
        r0.tag = this.tag;
        r0.expire_time = this.expire_time.longValue();
        r0.current_time = this.current_time.longValue();
        r0.game_id = this.game_id;
        r0.game_name = this.game_name;
        r0.game_type = this.game_type.intValue();
        r0.jump_url = this.jump_url;
        r0.country = this.country;
        r0.denomination_code = this.denomination_code;
        r0.has_reach_limit = this.has_reach_limit.booleanValue();
        r0.redeem_code = this.redeem_code;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
