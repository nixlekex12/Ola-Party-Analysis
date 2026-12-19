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
public final class MallInfoConfig extends AndroidMessage<MallInfoConfig, Builder> {
    public static final ProtoAdapter<MallInfoConfig> ADAPTER = null;
    public static final Parcelable.Creator<MallInfoConfig> CREATOR = null;
    public static final Integer DEFAULT_COIN = null;
    public static final String DEFAULT_COUNTRY = "";
    public static final Long DEFAULT_DAILY_REMAIN = null;
    public static final Long DEFAULT_DAILY_TOTAL = null;
    public static final String DEFAULT_DESC = "";
    public static final Integer DEFAULT_EXPIRE_SECOND = null;
    public static final Long DEFAULT_EXPIRE_TIME = null;
    public static final Integer DEFAULT_ITEM_ID = null;
    public static final Long DEFAULT_LAUNCH_TIME = null;
    public static final Long DEFAULT_OPERATE_UID = null;
    public static final String DEFAULT_OPERATE_USERNAME = "";
    public static final Integer DEFAULT_ORDER = null;
    public static final Integer DEFAULT_PERSON_DAILY_LIMIT = null;
    public static final Integer DEFAULT_PERSON_LIMIT = null;
    public static final Long DEFAULT_REMAIN = null;
    public static final String DEFAULT_TAG = "";
    public static final Long DEFAULT_TOTAL = null;
    public static final ItemType DEFAULT_TYPE = null;
    public static final Long DEFAULT_UPDATE_TIME = null;
    public static final Integer DEFAULT_VERSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _type_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer coin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String country;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long daily_remain;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long daily_total;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String desc;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.TypeDetail#ADAPTER", tag = 5)
    public final TypeDetail detail;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 17)
    public final Integer expire_second;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final Long expire_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer item_id;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.GoodsLangInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<GoodsLangInfo> lang;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 30)
    public final Long launch_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 33)
    public final Long operate_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = TJ.FLAG_FORCESSE2)
    public final String operate_username;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public final Integer order;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 16)
    public final Integer person_daily_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 15)
    public final Integer person_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long remain;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String tag;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long total;

    @WireField(adapter = "net.ihago.act.api.goldcoingame.ItemType#ADAPTER", tag = 2)
    public final ItemType type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 34)
    public final Long update_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer version;

    public static final class Builder extends Message.Builder<MallInfoConfig, Builder> {
        private int _type_value;
        public int coin;
        public String country;
        public long daily_remain;
        public long daily_total;
        public String desc;
        public TypeDetail detail;
        public int expire_second;
        public long expire_time;
        public int item_id;
        public List<GoodsLangInfo> lang;
        public long launch_time;
        public long operate_uid;
        public String operate_username;
        public int order;
        public int person_daily_limit;
        public int person_limit;
        public long remain;
        public String tag;
        public long total;
        public ItemType type;
        public long update_time;
        public int version;

        public Builder() {
            this.lang = Internal.newMutableList();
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
        public MallInfoConfig build() {
            return new MallInfoConfig(this, super.buildUnknownFields());
        }

        public Builder coin(Integer r1) {
            this.coin = r1.intValue();
            return this;
        }

        public Builder country(String r1) {
            this.country = r1;
            return this;
        }

        public Builder daily_remain(Long r3) {
            this.daily_remain = r3.longValue();
            return this;
        }

        public Builder daily_total(Long r3) {
            this.daily_total = r3.longValue();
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

        public Builder expire_second(Integer r1) {
            this.expire_second = r1.intValue();
            return this;
        }

        public Builder expire_time(Long r3) {
            this.expire_time = r3.longValue();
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

        public Builder person_daily_limit(Integer r1) {
            this.person_daily_limit = r1.intValue();
            return this;
        }

        public Builder person_limit(Integer r1) {
            this.person_limit = r1.intValue();
            return this;
        }

        public Builder remain(Long r3) {
            this.remain = r3.longValue();
            return this;
        }

        public Builder tag(String r1) {
            this.tag = r1;
            return this;
        }

        public Builder total(Long r3) {
            this.total = r3.longValue();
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

        public Builder version(Integer r1) {
            this.version = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<MallInfoConfig> r0 = ProtoAdapter.newMessageAdapter(MallInfoConfig.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ITEM_ID = 0;
        DEFAULT_TYPE = ItemType.kPhoneCharge;
        DEFAULT_VERSION = 0;
        DEFAULT_ORDER = 0;
        DEFAULT_COIN = 0;
        DEFAULT_TOTAL = 0L;
        DEFAULT_REMAIN = 0L;
        DEFAULT_DAILY_TOTAL = 0L;
        DEFAULT_DAILY_REMAIN = 0L;
        DEFAULT_PERSON_LIMIT = 0;
        DEFAULT_PERSON_DAILY_LIMIT = 0;
        DEFAULT_EXPIRE_SECOND = 0;
        DEFAULT_LAUNCH_TIME = 0L;
        DEFAULT_EXPIRE_TIME = 0L;
        DEFAULT_OPERATE_UID = 0L;
        DEFAULT_UPDATE_TIME = 0L;
    }

    public MallInfoConfig(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this._type_value = DEFAULT_TYPE.getValue();
        this.item_id = Integer.valueOf(r3.item_id);
        this.type = r3.type;
        this._type_value = Builder.access$000(r3);
        this.country = r3.country;
        this.lang = Internal.immutableCopyOf("lang", r3.lang);
        this.detail = r3.detail;
        this.tag = r3.tag;
        this.version = Integer.valueOf(r3.version);
        this.order = Integer.valueOf(r3.order);
        this.desc = r3.desc;
        this.coin = Integer.valueOf(r3.coin);
        this.total = Long.valueOf(r3.total);
        this.remain = Long.valueOf(r3.remain);
        this.daily_total = Long.valueOf(r3.daily_total);
        this.daily_remain = Long.valueOf(r3.daily_remain);
        this.person_limit = Integer.valueOf(r3.person_limit);
        this.person_daily_limit = Integer.valueOf(r3.person_daily_limit);
        this.expire_second = Integer.valueOf(r3.expire_second);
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
        if ((r5 instanceof MallInfoConfig) == true) goto L8;
        return false;
    L8:
        MallInfoConfig r6 = (MallInfoConfig) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L57:
        return false;
    L11:
        if (Internal.equals(this.item_id, r6.item_id) == false) goto L57;
        if (Internal.equals(this.type, r6.type) == false) goto L57;
        if (Internal.equals(Integer.valueOf(this._type_value), Integer.valueOf(r6._type_value)) == false) goto L57;
        if (Internal.equals(this.country, r6.country) == false) goto L57;
        if (this.lang.equals(r6.lang) == false) goto L57;
        if (Internal.equals(this.detail, r6.detail) == false) goto L57;
        if (Internal.equals(this.tag, r6.tag) == false) goto L57;
        if (Internal.equals(this.version, r6.version) == false) goto L57;
        if (Internal.equals(this.order, r6.order) == false) goto L57;
        if (Internal.equals(this.desc, r6.desc) == false) goto L57;
        if (Internal.equals(this.coin, r6.coin) == false) goto L57;
        if (Internal.equals(this.total, r6.total) == false) goto L57;
        if (Internal.equals(this.remain, r6.remain) == false) goto L57;
        if (Internal.equals(this.daily_total, r6.daily_total) == false) goto L57;
        if (Internal.equals(this.daily_remain, r6.daily_remain) == false) goto L57;
        if (Internal.equals(this.person_limit, r6.person_limit) == false) goto L57;
        if (Internal.equals(this.person_daily_limit, r6.person_daily_limit) == false) goto L57;
        if (Internal.equals(this.expire_second, r6.expire_second) == false) goto L57;
        if (Internal.equals(this.launch_time, r6.launch_time) == false) goto L57;
        if (Internal.equals(this.expire_time, r6.expire_time) == false) goto L57;
        if (Internal.equals(this.operate_username, r6.operate_username) == false) goto L57;
        if (Internal.equals(this.operate_uid, r6.operate_uid) == false) goto L57;
        if (Internal.equals(this.update_time, r6.update_time) == false) goto L57;
        return true;
    }

    public final int getTypeValue() {
        return this._type_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L89;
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
        String r15 = this.tag;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.version;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.order;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.desc;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Integer r27 = this.coin;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.total;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Long r33 = this.remain;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Long r36 = this.daily_total;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Long r39 = this.daily_remain;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Integer r42 = this.person_limit;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        Integer r45 = this.person_daily_limit;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        Integer r48 = this.expire_second;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (r47 + r49) * 37;
        Long r51 = this.launch_time;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (r50 + r52) * 37;
        Long r54 = this.expire_time;
        if (r54 == null) goto L75;
        int r55 = r54.hashCode();
    L76:
        int r56 = (r53 + r55) * 37;
        String r57 = this.operate_username;
        if (r57 == null) goto L79;
        int r58 = r57.hashCode();
    L80:
        int r59 = (r56 + r58) * 37;
        Long r60 = this.operate_uid;
        if (r60 == null) goto L83;
        int r61 = r60.hashCode();
    L84:
        int r62 = (r59 + r61) * 37;
        Long r63 = this.update_time;
        if (r63 == null) goto L87;
        r3 = r63.hashCode();
    L87:
        int r64 = r62 + r3;
        this.hashCode = r64;
        return r64;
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
    L89:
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
        r0.tag = this.tag;
        r0.version = this.version.intValue();
        r0.order = this.order.intValue();
        r0.desc = this.desc;
        r0.coin = this.coin.intValue();
        r0.total = this.total.longValue();
        r0.remain = this.remain.longValue();
        r0.daily_total = this.daily_total.longValue();
        r0.daily_remain = this.daily_remain.longValue();
        r0.person_limit = this.person_limit.intValue();
        r0.person_daily_limit = this.person_daily_limit.intValue();
        r0.expire_second = this.expire_second.intValue();
        r0.launch_time = this.launch_time.longValue();
        r0.expire_time = this.expire_time.longValue();
        r0.operate_username = this.operate_username;
        r0.operate_uid = this.operate_uid.longValue();
        r0.update_time = this.update_time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
