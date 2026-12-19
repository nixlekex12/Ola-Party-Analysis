package net.ihago.money.api.privilegemall;

import android.os.Parcelable;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.util.List;
import net.ihago.money.api.reward.Reward;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GoodsInfo extends AndroidMessage<GoodsInfo, Builder> {
    public static final ProtoAdapter<GoodsInfo> ADAPTER = null;
    public static final Parcelable.Creator<GoodsInfo> CREATOR = null;
    public static final Long DEFAULT_CREATE_TIME = null;
    public static final Boolean DEFAULT_DAILY_STOCK = null;
    public static final String DEFAULT_GOODS_ID = "";
    public static final Boolean DEFAULT_MANUAL_ISSUED = null;
    public static final String DEFAULT_NAME = "";
    public static final Integer DEFAULT_NOBLE_LEVEL = null;
    public static final Integer DEFAULT_NOBLE_TYPE = null;
    public static final Integer DEFAULT_PAY_LEVEL = null;
    public static final String DEFAULT_PHOTO = "";
    public static final Boolean DEFAULT_POINT_OUTLET = null;
    public static final Integer DEFAULT_PRICE_OPTION = null;
    public static final Long DEFAULT_REMAIN_STOCK = null;
    public static final Boolean DEFAULT_SHAKE = null;
    public static final Long DEFAULT_SUB_TYPE = null;
    public static final String DEFAULT_SVGA_PHOTO = "";
    public static final Integer DEFAULT_TAG = null;
    public static final Integer DEFAULT_TYPE = null;
    public static final Long DEFAULT_UPDATE_TIME = null;
    public static final String DEFAULT_VERSION = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long create_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 16)
    public final Boolean daily_stock;

    @WireField(adapter = "net.ihago.money.api.privilegemall.PriceGear#ADAPTER", label = WireField.Label.REPEATED, tag = 21)
    public final List<PriceGear> gears;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String goods_id;

    @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", label = WireField.Label.REPEATED, tag = AvailableCode.ERROR_NO_ACTIVITY)
    public final List<Reward> goods_rewards;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean manual_issued;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public final Integer noble_level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer noble_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 14)
    public final Integer pay_level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String photo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public final Boolean point_outlet;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 20)
    public final Integer price_option;

    @WireField(adapter = "net.ihago.money.api.privilegemall.Price#ADAPTER", label = WireField.Label.REPEATED, tag = 7)
    public final List<Price> prices;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 15)
    public final Long remain_stock;

    @WireField(adapter = "net.ihago.money.api.privilegemall.SimpleReward#ADAPTER", label = WireField.Label.REPEATED, tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final List<SimpleReward> rewards;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = AvailableCode.ERROR_ON_ACTIVITY_RESULT)
    public final Boolean shake;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 23)
    public final Long sub_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String svga_photo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer tag;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long update_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 24)
    public final String version;

    public static final class Builder extends Message.Builder<GoodsInfo, Builder> {
        public long create_time;
        public boolean daily_stock;
        public List<PriceGear> gears;
        public String goods_id;
        public List<Reward> goods_rewards;
        public boolean manual_issued;
        public String name;
        public int noble_level;
        public int noble_type;
        public int pay_level;
        public String photo;
        public boolean point_outlet;
        public int price_option;
        public List<Price> prices;
        public long remain_stock;
        public List<SimpleReward> rewards;
        public boolean shake;
        public long sub_type;
        public String svga_photo;
        public int tag;
        public int type;
        public long update_time;
        public String version;

        public Builder() {
            this.prices = Internal.newMutableList();
            this.gears = Internal.newMutableList();
            this.rewards = Internal.newMutableList();
            this.goods_rewards = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GoodsInfo build() {
            return new GoodsInfo(this, super.buildUnknownFields());
        }

        public Builder create_time(Long r3) {
            this.create_time = r3.longValue();
            return this;
        }

        public Builder daily_stock(Boolean r1) {
            this.daily_stock = r1.booleanValue();
            return this;
        }

        public Builder gears(List<PriceGear> r1) {
            Internal.checkElementsNotNull(r1);
            this.gears = r1;
            return this;
        }

        public Builder goods_id(String r1) {
            this.goods_id = r1;
            return this;
        }

        public Builder goods_rewards(List<Reward> r1) {
            Internal.checkElementsNotNull(r1);
            this.goods_rewards = r1;
            return this;
        }

        public Builder manual_issued(Boolean r1) {
            this.manual_issued = r1.booleanValue();
            return this;
        }

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder noble_level(Integer r1) {
            this.noble_level = r1.intValue();
            return this;
        }

        public Builder noble_type(Integer r1) {
            this.noble_type = r1.intValue();
            return this;
        }

        public Builder pay_level(Integer r1) {
            this.pay_level = r1.intValue();
            return this;
        }

        public Builder photo(String r1) {
            this.photo = r1;
            return this;
        }

        public Builder point_outlet(Boolean r1) {
            this.point_outlet = r1.booleanValue();
            return this;
        }

        public Builder price_option(Integer r1) {
            this.price_option = r1.intValue();
            return this;
        }

        public Builder prices(List<Price> r1) {
            Internal.checkElementsNotNull(r1);
            this.prices = r1;
            return this;
        }

        public Builder remain_stock(Long r3) {
            this.remain_stock = r3.longValue();
            return this;
        }

        public Builder rewards(List<SimpleReward> r1) {
            Internal.checkElementsNotNull(r1);
            this.rewards = r1;
            return this;
        }

        public Builder shake(Boolean r1) {
            this.shake = r1.booleanValue();
            return this;
        }

        public Builder sub_type(Long r3) {
            this.sub_type = r3.longValue();
            return this;
        }

        public Builder svga_photo(String r1) {
            this.svga_photo = r1;
            return this;
        }

        public Builder tag(Integer r1) {
            this.tag = r1.intValue();
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }

        public Builder update_time(Long r3) {
            this.update_time = r3.longValue();
            return this;
        }

        public Builder version(String r1) {
            this.version = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GoodsInfo> r0 = ProtoAdapter.newMessageAdapter(GoodsInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TAG = 0;
        DEFAULT_TYPE = 0;
        DEFAULT_UPDATE_TIME = 0L;
        Boolean r2 = Boolean.FALSE;
        DEFAULT_POINT_OUTLET = r2;
        DEFAULT_MANUAL_ISSUED = r2;
        DEFAULT_CREATE_TIME = 0L;
        DEFAULT_NOBLE_TYPE = 0;
        DEFAULT_NOBLE_LEVEL = 0;
        DEFAULT_PAY_LEVEL = 0;
        DEFAULT_REMAIN_STOCK = 0L;
        DEFAULT_DAILY_STOCK = r2;
        DEFAULT_PRICE_OPTION = 0;
        DEFAULT_SUB_TYPE = 0L;
        DEFAULT_SHAKE = r2;
    }

    public GoodsInfo(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.goods_id = r3.goods_id;
        this.name = r3.name;
        this.photo = r3.photo;
        this.svga_photo = r3.svga_photo;
        this.tag = Integer.valueOf(r3.tag);
        this.type = Integer.valueOf(r3.type);
        this.prices = Internal.immutableCopyOf("prices", r3.prices);
        this.update_time = Long.valueOf(r3.update_time);
        this.point_outlet = Boolean.valueOf(r3.point_outlet);
        this.manual_issued = Boolean.valueOf(r3.manual_issued);
        this.create_time = Long.valueOf(r3.create_time);
        this.noble_type = Integer.valueOf(r3.noble_type);
        this.noble_level = Integer.valueOf(r3.noble_level);
        this.pay_level = Integer.valueOf(r3.pay_level);
        this.remain_stock = Long.valueOf(r3.remain_stock);
        this.daily_stock = Boolean.valueOf(r3.daily_stock);
        this.price_option = Integer.valueOf(r3.price_option);
        this.gears = Internal.immutableCopyOf("gears", r3.gears);
        this.rewards = Internal.immutableCopyOf("rewards", r3.rewards);
        this.sub_type = Long.valueOf(r3.sub_type);
        this.version = r3.version;
        this.shake = Boolean.valueOf(r3.shake);
        this.goods_rewards = Internal.immutableCopyOf("goods_rewards", r3.goods_rewards);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GoodsInfo) == true) goto L8;
        return false;
    L8:
        GoodsInfo r6 = (GoodsInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L57:
        return false;
    L11:
        if (Internal.equals(this.goods_id, r6.goods_id) == false) goto L57;
        if (Internal.equals(this.name, r6.name) == false) goto L57;
        if (Internal.equals(this.photo, r6.photo) == false) goto L57;
        if (Internal.equals(this.svga_photo, r6.svga_photo) == false) goto L57;
        if (Internal.equals(this.tag, r6.tag) == false) goto L57;
        if (Internal.equals(this.type, r6.type) == false) goto L57;
        if (this.prices.equals(r6.prices) == false) goto L57;
        if (Internal.equals(this.update_time, r6.update_time) == false) goto L57;
        if (Internal.equals(this.point_outlet, r6.point_outlet) == false) goto L57;
        if (Internal.equals(this.manual_issued, r6.manual_issued) == false) goto L57;
        if (Internal.equals(this.create_time, r6.create_time) == false) goto L57;
        if (Internal.equals(this.noble_type, r6.noble_type) == false) goto L57;
        if (Internal.equals(this.noble_level, r6.noble_level) == false) goto L57;
        if (Internal.equals(this.pay_level, r6.pay_level) == false) goto L57;
        if (Internal.equals(this.remain_stock, r6.remain_stock) == false) goto L57;
        if (Internal.equals(this.daily_stock, r6.daily_stock) == false) goto L57;
        if (Internal.equals(this.price_option, r6.price_option) == false) goto L57;
        if (this.gears.equals(r6.gears) == false) goto L57;
        if (this.rewards.equals(r6.rewards) == false) goto L57;
        if (Internal.equals(this.sub_type, r6.sub_type) == false) goto L57;
        if (Internal.equals(this.version, r6.version) == false) goto L57;
        if (Internal.equals(this.shake, r6.shake) == false) goto L57;
        if (this.goods_rewards.equals(r6.goods_rewards) == false) goto L57;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L81;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.goods_id;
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
        String r9 = this.photo;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.svga_photo;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.tag;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Integer r18 = this.type;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (((r17 + r19) * 37) + this.prices.hashCode()) * 37;
        Long r21 = this.update_time;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Boolean r24 = this.point_outlet;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Boolean r27 = this.manual_issued;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Long r30 = this.create_time;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Integer r33 = this.noble_type;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Integer r36 = this.noble_level;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Integer r39 = this.pay_level;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        Long r42 = this.remain_stock;
        if (r42 == null) goto L59;
        int r43 = r42.hashCode();
    L60:
        int r44 = (r41 + r43) * 37;
        Boolean r45 = this.daily_stock;
        if (r45 == null) goto L63;
        int r46 = r45.hashCode();
    L64:
        int r47 = (r44 + r46) * 37;
        Integer r48 = this.price_option;
        if (r48 == null) goto L67;
        int r49 = r48.hashCode();
    L68:
        int r50 = (((((r47 + r49) * 37) + this.gears.hashCode()) * 37) + this.rewards.hashCode()) * 37;
        Long r51 = this.sub_type;
        if (r51 == null) goto L71;
        int r52 = r51.hashCode();
    L72:
        int r53 = (r50 + r52) * 37;
        String r54 = this.version;
        if (r54 == null) goto L75;
        int r55 = r54.hashCode();
    L76:
        int r56 = (r53 + r55) * 37;
        Boolean r57 = this.shake;
        if (r57 == null) goto L79;
        r3 = r57.hashCode();
    L79:
        int r58 = ((r56 + r3) * 37) + this.goods_rewards.hashCode();
        this.hashCode = r58;
        return r58;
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
    L81:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.goods_id = this.goods_id;
        r0.name = this.name;
        r0.photo = this.photo;
        r0.svga_photo = this.svga_photo;
        r0.tag = this.tag.intValue();
        r0.type = this.type.intValue();
        r0.prices = Internal.copyOf(this.prices);
        r0.update_time = this.update_time.longValue();
        r0.point_outlet = this.point_outlet.booleanValue();
        r0.manual_issued = this.manual_issued.booleanValue();
        r0.create_time = this.create_time.longValue();
        r0.noble_type = this.noble_type.intValue();
        r0.noble_level = this.noble_level.intValue();
        r0.pay_level = this.pay_level.intValue();
        r0.remain_stock = this.remain_stock.longValue();
        r0.daily_stock = this.daily_stock.booleanValue();
        r0.price_option = this.price_option.intValue();
        r0.gears = Internal.copyOf(this.gears);
        r0.rewards = Internal.copyOf(this.rewards);
        r0.sub_type = this.sub_type.longValue();
        r0.version = this.version;
        r0.shake = this.shake.booleanValue();
        r0.goods_rewards = Internal.copyOf(this.goods_rewards);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
