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
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BigEmojiGoodsInfo extends AndroidMessage<BigEmojiGoodsInfo, Builder> {
    public static final ProtoAdapter<BigEmojiGoodsInfo> ADAPTER = null;
    public static final Parcelable.Creator<BigEmojiGoodsInfo> CREATOR = null;
    public static final String DEFAULT_GOODS_ID = "";
    public static final String DEFAULT_NAME = "";
    public static final Integer DEFAULT_PRICE_OPTION = null;
    public static final String DEFAULT_VERSION = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.privilegemall.PriceGear#ADAPTER", label = WireField.Label.REPEATED, tag = 21)
    public final List<PriceGear> gears;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String goods_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 20)
    public final Integer price_option;

    @WireField(adapter = "net.ihago.money.api.privilegemall.SimpleReward#ADAPTER", label = WireField.Label.REPEATED, tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final List<SimpleReward> rewards;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final String version;

    public static final class Builder extends Message.Builder<BigEmojiGoodsInfo, Builder> {
        public List<PriceGear> gears;
        public String goods_id;
        public String name;
        public int price_option;
        public List<SimpleReward> rewards;
        public String version;

        public Builder() {
            this.gears = Internal.newMutableList();
            this.rewards = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BigEmojiGoodsInfo build() {
            return new BigEmojiGoodsInfo(this.goods_id, this.name, Integer.valueOf(this.price_option), this.gears, this.rewards, this.version, super.buildUnknownFields());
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

        public Builder name(String r1) {
            this.name = r1;
            return this;
        }

        public Builder price_option(Integer r1) {
            this.price_option = r1.intValue();
            return this;
        }

        public Builder rewards(List<SimpleReward> r1) {
            Internal.checkElementsNotNull(r1);
            this.rewards = r1;
            return this;
        }

        public Builder version(String r1) {
            this.version = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<BigEmojiGoodsInfo> r0 = ProtoAdapter.newMessageAdapter(BigEmojiGoodsInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PRICE_OPTION = 0;
    }

    public BigEmojiGoodsInfo(String r9, String r10, Integer r11, List<PriceGear> r12, List<SimpleReward> r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public BigEmojiGoodsInfo(String r2, String r3, Integer r4, List<PriceGear> r5, List<SimpleReward> r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.goods_id = r2;
        this.name = r3;
        this.price_option = r4;
        this.gears = Internal.immutableCopyOf("gears", r5);
        this.rewards = Internal.immutableCopyOf("rewards", r6);
        this.version = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BigEmojiGoodsInfo) == true) goto L8;
        return false;
    L8:
        BigEmojiGoodsInfo r6 = (BigEmojiGoodsInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.goods_id, r6.goods_id) == false) goto L23;
        if (Internal.equals(this.name, r6.name) == false) goto L23;
        if (Internal.equals(this.price_option, r6.price_option) == false) goto L23;
        if (this.gears.equals(r6.gears) == false) goto L23;
        if (this.rewards.equals(r6.rewards) == false) goto L23;
        if (Internal.equals(this.version, r6.version) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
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
        Integer r9 = this.price_option;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((((r8 + r10) * 37) + this.gears.hashCode()) * 37) + this.rewards.hashCode()) * 37;
        String r12 = this.version;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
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
        r0.price_option = this.price_option.intValue();
        r0.gears = Internal.copyOf(this.gears);
        r0.rewards = Internal.copyOf(this.rewards);
        r0.version = this.version;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
