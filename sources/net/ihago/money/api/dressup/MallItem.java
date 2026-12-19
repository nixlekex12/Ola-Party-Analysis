package net.ihago.money.api.dressup;

import android.os.Parcelable;
import com.alibaba.sdk.android.oss_android_sdk.BuildConfig;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.util.List;
import okio.ByteString;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes11.dex */
public final class MallItem extends AndroidMessage<MallItem, Builder> {
    public static final ProtoAdapter<MallItem> ADAPTER = null;
    public static final Parcelable.Creator<MallItem> CREATOR = null;
    public static final Integer DEFAULT_CATEGORY = null;
    public static final Long DEFAULT_DISCOUNT = null;
    public static final Long DEFAULT_DOWN_TIMESTAMP = null;
    public static final Long DEFAULT_ID = null;
    public static final Long DEFAULT_ORIGINAL_PRICE = null;
    public static final Long DEFAULT_PRICE = null;
    public static final Long DEFAULT_STOCK = null;
    public static final Long DEFAULT_TAB_ID = null;
    public static final Long DEFAULT_UP_TIMESTAMP = null;
    public static final Long DEFAULT_VALID_SECONDS = null;
    public static final Long DEFAULT_VER = null;
    public static final Boolean DEFAULT_WISHING = null;
    public static final Long DEFAULT_WISH_TS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.dressup.BannerItem#ADAPTER", label = WireField.Label.REPEATED, tag = 50)
    public final List<BannerItem> banners;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 60)
    public final Integer category;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Long discount;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final Long down_timestamp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = BuildConfig.VERSION_CODE)
    public final List<Integer> labels;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 21)
    public final Long original_price;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 20)
    public final Long price;

    @WireField(adapter = "net.ihago.money.api.dressup.PriceItem#ADAPTER", label = WireField.Label.REPEATED, tag = 24)
    public final List<PriceItem> price_items;

    @WireField(adapter = "net.ihago.money.api.dressup.RenewInfo#ADAPTER", tag = 80)
    public final RenewInfo renew;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 23)
    public final Long stock;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 61)
    public final Long tab_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 30)
    public final Long up_timestamp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = TJ.FLAG_FORCESSE2)
    public final Long valid_seconds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long ver;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 71)
    public final Long wish_ts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = ModuleDescriptor.MODULE_VERSION)
    public final Boolean wishing;

    public static final class Builder extends Message.Builder<MallItem, Builder> {
        public List<BannerItem> banners;
        public int category;
        public long discount;
        public long down_timestamp;
        public long id;
        public List<Integer> labels;
        public long original_price;
        public long price;
        public List<PriceItem> price_items;
        public RenewInfo renew;
        public long stock;
        public long tab_id;
        public long up_timestamp;
        public long valid_seconds;
        public long ver;
        public long wish_ts;
        public boolean wishing;

        public Builder() {
            this.price_items = Internal.newMutableList();
            this.labels = Internal.newMutableList();
            this.banners = Internal.newMutableList();
        }

        public Builder banners(List<BannerItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.banners = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MallItem build() {
            return new MallItem(this, super.buildUnknownFields());
        }

        public Builder category(Integer r1) {
            this.category = r1.intValue();
            return this;
        }

        public Builder discount(Long r3) {
            this.discount = r3.longValue();
            return this;
        }

        public Builder down_timestamp(Long r3) {
            this.down_timestamp = r3.longValue();
            return this;
        }

        public Builder id(Long r3) {
            this.id = r3.longValue();
            return this;
        }

        public Builder labels(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.labels = r1;
            return this;
        }

        public Builder original_price(Long r3) {
            this.original_price = r3.longValue();
            return this;
        }

        public Builder price(Long r3) {
            this.price = r3.longValue();
            return this;
        }

        public Builder price_items(List<PriceItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.price_items = r1;
            return this;
        }

        public Builder renew(RenewInfo r1) {
            this.renew = r1;
            return this;
        }

        public Builder stock(Long r3) {
            this.stock = r3.longValue();
            return this;
        }

        public Builder tab_id(Long r3) {
            this.tab_id = r3.longValue();
            return this;
        }

        public Builder up_timestamp(Long r3) {
            this.up_timestamp = r3.longValue();
            return this;
        }

        public Builder valid_seconds(Long r3) {
            this.valid_seconds = r3.longValue();
            return this;
        }

        public Builder ver(Long r3) {
            this.ver = r3.longValue();
            return this;
        }

        public Builder wish_ts(Long r3) {
            this.wish_ts = r3.longValue();
            return this;
        }

        public Builder wishing(Boolean r1) {
            this.wishing = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<MallItem> r0 = ProtoAdapter.newMessageAdapter(MallItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0L;
        DEFAULT_VER = 0L;
        DEFAULT_PRICE = 0L;
        DEFAULT_ORIGINAL_PRICE = 0L;
        DEFAULT_DISCOUNT = 0L;
        DEFAULT_STOCK = 0L;
        DEFAULT_UP_TIMESTAMP = 0L;
        DEFAULT_DOWN_TIMESTAMP = 0L;
        DEFAULT_VALID_SECONDS = 0L;
        DEFAULT_CATEGORY = 0;
        DEFAULT_TAB_ID = 0L;
        DEFAULT_WISHING = Boolean.FALSE;
        DEFAULT_WISH_TS = 0L;
    }

    public MallItem(Builder r3, ByteString r4) {
        super(ADAPTER, r4);
        this.id = Long.valueOf(r3.id);
        this.ver = Long.valueOf(r3.ver);
        this.price = Long.valueOf(r3.price);
        this.original_price = Long.valueOf(r3.original_price);
        this.discount = Long.valueOf(r3.discount);
        this.stock = Long.valueOf(r3.stock);
        this.price_items = Internal.immutableCopyOf("price_items", r3.price_items);
        this.up_timestamp = Long.valueOf(r3.up_timestamp);
        this.down_timestamp = Long.valueOf(r3.down_timestamp);
        this.valid_seconds = Long.valueOf(r3.valid_seconds);
        this.labels = Internal.immutableCopyOf("labels", r3.labels);
        this.banners = Internal.immutableCopyOf("banners", r3.banners);
        this.category = Integer.valueOf(r3.category);
        this.tab_id = Long.valueOf(r3.tab_id);
        this.wishing = Boolean.valueOf(r3.wishing);
        this.wish_ts = Long.valueOf(r3.wish_ts);
        this.renew = r3.renew;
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
    L45:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L45;
        if (Internal.equals(this.ver, r6.ver) == false) goto L45;
        if (Internal.equals(this.price, r6.price) == false) goto L45;
        if (Internal.equals(this.original_price, r6.original_price) == false) goto L45;
        if (Internal.equals(this.discount, r6.discount) == false) goto L45;
        if (Internal.equals(this.stock, r6.stock) == false) goto L45;
        if (this.price_items.equals(r6.price_items) == false) goto L45;
        if (Internal.equals(this.up_timestamp, r6.up_timestamp) == false) goto L45;
        if (Internal.equals(this.down_timestamp, r6.down_timestamp) == false) goto L45;
        if (Internal.equals(this.valid_seconds, r6.valid_seconds) == false) goto L45;
        if (this.labels.equals(r6.labels) == false) goto L45;
        if (this.banners.equals(r6.banners) == false) goto L45;
        if (Internal.equals(this.category, r6.category) == false) goto L45;
        if (Internal.equals(this.tab_id, r6.tab_id) == false) goto L45;
        if (Internal.equals(this.wishing, r6.wishing) == false) goto L45;
        if (Internal.equals(this.wish_ts, r6.wish_ts) == false) goto L45;
        if (Internal.equals(this.renew, r6.renew) == false) goto L45;
        return true;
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
        Long r6 = this.ver;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.price;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.original_price;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.discount;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.stock;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (((r17 + r19) * 37) + this.price_items.hashCode()) * 37;
        Long r21 = this.up_timestamp;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.down_timestamp;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.valid_seconds;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (((((r26 + r28) * 37) + this.labels.hashCode()) * 37) + this.banners.hashCode()) * 37;
        Integer r30 = this.category;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        Long r33 = this.tab_id;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        Boolean r36 = this.wishing;
        if (r36 == null) goto L51;
        int r37 = r36.hashCode();
    L52:
        int r38 = (r35 + r37) * 37;
        Long r39 = this.wish_ts;
        if (r39 == null) goto L55;
        int r40 = r39.hashCode();
    L56:
        int r41 = (r38 + r40) * 37;
        RenewInfo r42 = this.renew;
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
        r0.ver = this.ver.longValue();
        r0.price = this.price.longValue();
        r0.original_price = this.original_price.longValue();
        r0.discount = this.discount.longValue();
        r0.stock = this.stock.longValue();
        r0.price_items = Internal.copyOf(this.price_items);
        r0.up_timestamp = this.up_timestamp.longValue();
        r0.down_timestamp = this.down_timestamp.longValue();
        r0.valid_seconds = this.valid_seconds.longValue();
        r0.labels = Internal.copyOf(this.labels);
        r0.banners = Internal.copyOf(this.banners);
        r0.category = this.category.intValue();
        r0.tab_id = this.tab_id.longValue();
        r0.wishing = this.wishing.booleanValue();
        r0.wish_ts = this.wish_ts.longValue();
        r0.renew = this.renew;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
