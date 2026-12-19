package net.ihago.money.api.aipack;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.util.List;
import java.util.Map;
import moneycom.yy.hiyo.proto.PrizeInfo;
import net.ihago.money.api.reward.Reward;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PackInfo extends AndroidMessage<PackInfo, Builder> {
    public static final ProtoAdapter<PackInfo> ADAPTER = null;
    public static final Parcelable.Creator<PackInfo> CREATOR = null;
    public static final Boolean DEFAULT_CHECK_3RD_AUTH = null;
    public static final String DEFAULT_PACK_NAME = "";
    public static final String DEFAULT_PAY_PLATFORM_ID = "";
    public static final String DEFAULT_PKG_NAME = "";
    public static final Integer DEFAULT_PLAT_ACT_ID = null;
    public static final String DEFAULT_PRODUCT_ID = "";
    public static final Integer DEFAULT_PROPS_ID = null;
    public static final Integer DEFAULT_STATUS = null;
    public static final Integer DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 21)
    public final Boolean check_3rd_auth;

    @WireField(adapter = "net.ihago.money.api.aipack.CpackReward#ADAPTER", label = WireField.Label.REPEATED, tag = 8)
    public final List<CpackReward> cpack_rewards;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final Map<String, String> map_extend;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 24)
    public final String pack_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final String pay_platform_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 23)
    public final String pkg_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 20)
    public final Integer plat_act_id;

    @WireField(adapter = "net.ihago.money.api.aipack.PriceInfo#ADAPTER", tag = 5)
    public final PriceInfo price;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String product_id;

    @WireField(adapter = "moneycom.yy.hiyo.proto.PrizeInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 6)
    public final List<PrizeInfo> props;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer props_id;

    @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", label = WireField.Label.REPEATED, tag = 7)
    public final List<Reward> rewards;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer type;

    public static final class Builder extends Message.Builder<PackInfo, Builder> {
        public boolean check_3rd_auth;
        public List<CpackReward> cpack_rewards;
        public Map<String, String> map_extend;
        public String pack_name;
        public String pay_platform_id;
        public String pkg_name;
        public int plat_act_id;
        public PriceInfo price;
        public String product_id;
        public List<PrizeInfo> props;
        public int props_id;
        public List<Reward> rewards;
        public int status;
        public int type;

        public Builder() {
            this.props = Internal.newMutableList();
            this.rewards = Internal.newMutableList();
            this.cpack_rewards = Internal.newMutableList();
            this.map_extend = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PackInfo build() {
            return new PackInfo(this.product_id, Integer.valueOf(this.props_id), Integer.valueOf(this.status), Integer.valueOf(this.type), this.price, this.props, this.rewards, this.cpack_rewards, this.map_extend, Integer.valueOf(this.plat_act_id), Boolean.valueOf(this.check_3rd_auth), this.pay_platform_id, this.pkg_name, this.pack_name, super.buildUnknownFields());
        }

        public Builder check_3rd_auth(Boolean r1) {
            this.check_3rd_auth = r1.booleanValue();
            return this;
        }

        public Builder cpack_rewards(List<CpackReward> r1) {
            Internal.checkElementsNotNull(r1);
            this.cpack_rewards = r1;
            return this;
        }

        public Builder map_extend(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.map_extend = r1;
            return this;
        }

        public Builder pack_name(String r1) {
            this.pack_name = r1;
            return this;
        }

        public Builder pay_platform_id(String r1) {
            this.pay_platform_id = r1;
            return this;
        }

        public Builder pkg_name(String r1) {
            this.pkg_name = r1;
            return this;
        }

        public Builder plat_act_id(Integer r1) {
            this.plat_act_id = r1.intValue();
            return this;
        }

        public Builder price(PriceInfo r1) {
            this.price = r1;
            return this;
        }

        public Builder product_id(String r1) {
            this.product_id = r1;
            return this;
        }

        public Builder props(List<PrizeInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.props = r1;
            return this;
        }

        public Builder props_id(Integer r1) {
            this.props_id = r1.intValue();
            return this;
        }

        public Builder rewards(List<Reward> r1) {
            Internal.checkElementsNotNull(r1);
            this.rewards = r1;
            return this;
        }

        public Builder status(Integer r1) {
            this.status = r1.intValue();
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PackInfo> r0 = ProtoAdapter.newMessageAdapter(PackInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PROPS_ID = 0;
        DEFAULT_STATUS = 0;
        DEFAULT_TYPE = 0;
        DEFAULT_PLAT_ACT_ID = 0;
        DEFAULT_CHECK_3RD_AUTH = Boolean.FALSE;
    }

    public PackInfo(String r17, Integer r18, Integer r19, Integer r20, PriceInfo r21, List<PrizeInfo> r22, List<Reward> r23, List<CpackReward> r24, Map<String, String> r25, Integer r26, Boolean r27, String r28, String r29, String r30) {
        this(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, ByteString.EMPTY);
    }

    public PackInfo(String r4, Integer r5, Integer r6, Integer r7, PriceInfo r8, List<PrizeInfo> r9, List<Reward> r10, List<CpackReward> r11, Map<String, String> r12, Integer r13, Boolean r14, String r15, String r16, String r17, ByteString r18) {
        super(ADAPTER, r18);
        this.product_id = r4;
        this.props_id = r5;
        this.status = r6;
        this.type = r7;
        this.price = r8;
        this.props = Internal.immutableCopyOf("props", r9);
        this.rewards = Internal.immutableCopyOf("rewards", r10);
        this.cpack_rewards = Internal.immutableCopyOf("cpack_rewards", r11);
        this.map_extend = Internal.immutableCopyOf("map_extend", r12);
        this.plat_act_id = r13;
        this.check_3rd_auth = r14;
        this.pay_platform_id = r15;
        this.pkg_name = r16;
        this.pack_name = r17;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PackInfo) == true) goto L8;
        return false;
    L8:
        PackInfo r6 = (PackInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L39:
        return false;
    L11:
        if (Internal.equals(this.product_id, r6.product_id) == false) goto L39;
        if (Internal.equals(this.props_id, r6.props_id) == false) goto L39;
        if (Internal.equals(this.status, r6.status) == false) goto L39;
        if (Internal.equals(this.type, r6.type) == false) goto L39;
        if (Internal.equals(this.price, r6.price) == false) goto L39;
        if (this.props.equals(r6.props) == false) goto L39;
        if (this.rewards.equals(r6.rewards) == false) goto L39;
        if (this.cpack_rewards.equals(r6.cpack_rewards) == false) goto L39;
        if (this.map_extend.equals(r6.map_extend) == false) goto L39;
        if (Internal.equals(this.plat_act_id, r6.plat_act_id) == false) goto L39;
        if (Internal.equals(this.check_3rd_auth, r6.check_3rd_auth) == false) goto L39;
        if (Internal.equals(this.pay_platform_id, r6.pay_platform_id) == false) goto L39;
        if (Internal.equals(this.pkg_name, r6.pkg_name) == false) goto L39;
        if (Internal.equals(this.pack_name, r6.pack_name) == false) goto L39;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L45;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.product_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.props_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.status;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.type;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        PriceInfo r15 = this.price;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((((((((r14 + r16) * 37) + this.props.hashCode()) * 37) + this.rewards.hashCode()) * 37) + this.cpack_rewards.hashCode()) * 37) + this.map_extend.hashCode()) * 37;
        Integer r18 = this.plat_act_id;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Boolean r21 = this.check_3rd_auth;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.pay_platform_id;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.pkg_name;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.pack_name;
        if (r30 == null) goto L43;
        r3 = r30.hashCode();
    L43:
        int r31 = r29 + r3;
        this.hashCode = r31;
        return r31;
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
    L45:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.product_id = this.product_id;
        r0.props_id = this.props_id.intValue();
        r0.status = this.status.intValue();
        r0.type = this.type.intValue();
        r0.price = this.price;
        r0.props = Internal.copyOf(this.props);
        r0.rewards = Internal.copyOf(this.rewards);
        r0.cpack_rewards = Internal.copyOf(this.cpack_rewards);
        r0.map_extend = Internal.copyOf(this.map_extend);
        r0.plat_act_id = this.plat_act_id.intValue();
        r0.check_3rd_auth = this.check_3rd_auth.booleanValue();
        r0.pay_platform_id = this.pay_platform_id;
        r0.pkg_name = this.pkg_name;
        r0.pack_name = this.pack_name;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
