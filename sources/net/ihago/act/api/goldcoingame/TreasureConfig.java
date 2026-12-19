package net.ihago.act.api.goldcoingame;

import android.os.Parcelable;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
public final class TreasureConfig extends AndroidMessage<TreasureConfig, Builder> {
    public static final ProtoAdapter<TreasureConfig> ADAPTER = null;
    public static final Parcelable.Creator<TreasureConfig> CREATOR = null;
    public static final Integer DEFAULT_COIN = null;
    public static final String DEFAULT_COUNTRY = "";
    public static final String DEFAULT_DESC = "";
    public static final Long DEFAULT_EXPIRE_TIME = null;
    public static final Integer DEFAULT_INTERVAL = null;
    public static final Integer DEFAULT_ITEM_ID = null;
    public static final Long DEFAULT_LAUNCH_TIME = null;
    public static final String DEFAULT_OPEN_TIME = "";
    public static final Long DEFAULT_OPERATE_UID = null;
    public static final String DEFAULT_OPERATE_USERNAME = "";
    public static final Integer DEFAULT_ORDER = null;
    public static final Integer DEFAULT_PERSON_LIMIT = null;
    public static final ItemType DEFAULT_TYPE = null;
    public static final Long DEFAULT_UPDATE_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer coin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String country;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String desc;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.TypeDetail#ADAPTER", tag = 5)
    public final TypeDetail detail;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final Long expire_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer interval;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer item_id;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.GoodsLangInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<GoodsLangInfo> lang;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 30)
    public final Long launch_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String open_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 33)
    public final Long operate_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = TJ.FLAG_FORCESSE2)
    public final String operate_username;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer order;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 14)
    public final Integer person_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 13)
    public final List<Integer> robot_wins;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.ItemType#ADAPTER", tag = 2)
    public final ItemType type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 34)
    public final Long update_time;

    public static final class Builder extends Message.Builder<TreasureConfig, Builder> {
        private int _type_value;
        public int coin;
        public String country;
        public String desc;
        public TypeDetail detail;
        public long expire_time;
        public int interval;
        public int item_id;
        public List<GoodsLangInfo> lang;
        public long launch_time;
        public String open_time;
        public long operate_uid;
        public String operate_username;
        public int order;
        public int person_limit;
        public List<Integer> robot_wins;
        public ItemType type;
        public long update_time;

        public Builder() {
            this.lang = Internal.newMutableList();
            this.robot_wins = Internal.newMutableList();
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
        public TreasureConfig build() {
            return new TreasureConfig(this, super.buildUnknownFields());
        }

        public Builder coin(Integer r1) {
            this.coin = r1.intValue();
            return this;
        }

        public Builder country(String r1) {
            this.country = r1;
            return this;
        }

        public Builder desc(String r1) {
            this.desc = r1;
            return this;
        }

        public Builder detail(TypeDetail r1) {
            this.detail = r1;
            return this;
        }

        public Builder expire_time(Long r3) {
            this.expire_time = r3.longValue();
            return this;
        }

        public Builder interval(Integer r1) {
            this.interval = r1.intValue();
            return this;
        }

        public Builder item_id(Integer r1) {
            this.item_id = r1.intValue();
            return this;
        }

        public Builder lang(List<GoodsLangInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.lang = r1;
            return this;
        }

        public Builder launch_time(Long r3) {
            this.launch_time = r3.longValue();
            return this;
        }

        public Builder open_time(String r1) {
            this.open_time = r1;
            return this;
        }

        public Builder operate_uid(Long r3) {
            this.operate_uid = r3.longValue();
            return this;
        }

        public Builder operate_username(String r1) {
            this.operate_username = r1;
            return this;
        }

        public Builder order(Integer r1) {
            this.order = r1.intValue();
            return this;
        }

        public Builder person_limit(Integer r1) {
            this.person_limit = r1.intValue();
            return this;
        }

        public Builder robot_wins(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.robot_wins = r1;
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
        ProtoAdapter<TreasureConfig> r0 = ProtoAdapter.newMessageAdapter(TreasureConfig.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ITEM_ID = 0;
        DEFAULT_TYPE = ItemType.kPhoneCharge;
        DEFAULT_ORDER = 0;
        DEFAULT_COIN = 0;
        DEFAULT_INTERVAL = 0;
        DEFAULT_PERSON_LIMIT = 0;
        DEFAULT_LAUNCH_TIME = 0L;
        DEFAULT_EXPIRE_TIME = 0L;
        DEFAULT_OPERATE_UID = 0L;
        DEFAULT_UPDATE_TIME = 0L;
    }

    public TreasureConfig(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this._type_value = DEFAULT_TYPE.getValue();
        this.item_id = Integer.valueOf(r3.item_id);
        this.type = r3.type;
        this._type_value = Builder.access$000(r3);
        this.country = r3.country;
        this.lang = Internal.immutableCopyOf("lang", r3.lang);
        this.detail = r3.detail;
        this.order = Integer.valueOf(r3.order);
        this.desc = r3.desc;
        this.coin = Integer.valueOf(r3.coin);
        this.interval = Integer.valueOf(r3.interval);
        this.open_time = r3.open_time;
        this.robot_wins = Internal.immutableCopyOf("robot_wins", r3.robot_wins);
        this.person_limit = Integer.valueOf(r3.person_limit);
        this.launch_time = Long.valueOf(r3.launch_time);
        this.expire_time = Long.valueOf(r3.expire_time);
        this.operate_username = r3.operate_username;
        this.operate_uid = Long.valueOf(r3.operate_uid);
        this.update_time = Long.valueOf(r3.update_time);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TreasureConfig) == true) goto L8;
        return false;
    L8:
        TreasureConfig r6 = (TreasureConfig) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L47:
        return false;
    L11:
        if (Internal.equals(this.item_id, r6.item_id) == false) goto L47;
        if (Internal.equals(this.type, r6.type) == false) goto L47;
        if (Internal.equals(Integer.valueOf(this._type_value), Integer.valueOf(r6._type_value)) == false) goto L47;
        if (Internal.equals(this.country, r6.country) == false) goto L47;
        if (this.lang.equals(r6.lang) == false) goto L47;
        if (Internal.equals(this.detail, r6.detail) == false) goto L47;
        if (Internal.equals(this.order, r6.order) == false) goto L47;
        if (Internal.equals(this.desc, r6.desc) == false) goto L47;
        if (Internal.equals(this.coin, r6.coin) == false) goto L47;
        if (Internal.equals(this.interval, r6.interval) == false) goto L47;
        if (Internal.equals(this.open_time, r6.open_time) == false) goto L47;
        if (this.robot_wins.equals(r6.robot_wins) == false) goto L47;
        if (Internal.equals(this.person_limit, r6.person_limit) == false) goto L47;
        if (Internal.equals(this.launch_time, r6.launch_time) == false) goto L47;
        if (Internal.equals(this.expire_time, r6.expire_time) == false) goto L47;
        if (Internal.equals(this.operate_username, r6.operate_username) == false) goto L47;
        if (Internal.equals(this.operate_uid, r6.operate_uid) == false) goto L47;
        if (Internal.equals(this.update_time, r6.update_time) == false) goto L47;
        return true;
    }

    public final int getTypeValue() {
        return this._type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L65;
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
        String r9 = this.country;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.lang.hashCode()) * 37;
        TypeDetail r12 = this.detail;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.order;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.desc;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.coin;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Integer r24 = this.interval;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.open_time;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (((r26 + r28) * 37) + this.robot_wins.hashCode()) * 37;
        Integer r30 = this.person_limit;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Long r33 = this.launch_time;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Long r36 = this.expire_time;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        String r39 = this.operate_username;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Long r42 = this.operate_uid;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        Long r45 = this.update_time;
        if (r45 == null) goto L63;
        r3 = r45.hashCode();
    L63:
        int r46 = r44 + r3;
        this.hashCode = r46;
        return r46;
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
    L65:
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
        r0.country = this.country;
        r0.lang = Internal.copyOf(this.lang);
        r0.detail = this.detail;
        r0.order = this.order.intValue();
        r0.desc = this.desc;
        r0.coin = this.coin.intValue();
        r0.interval = this.interval.intValue();
        r0.open_time = this.open_time;
        r0.robot_wins = Internal.copyOf(this.robot_wins);
        r0.person_limit = this.person_limit.intValue();
        r0.launch_time = this.launch_time.longValue();
        r0.expire_time = this.expire_time.longValue();
        r0.operate_username = this.operate_username;
        r0.operate_uid = this.operate_uid.longValue();
        r0.update_time = this.update_time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
