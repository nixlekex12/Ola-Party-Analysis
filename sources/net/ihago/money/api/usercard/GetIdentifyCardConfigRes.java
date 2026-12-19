package net.ihago.money.api.usercard;

import android.os.Parcelable;
import com.inmobi.commons.core.configs.CrashConfig;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import common.Result;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetIdentifyCardConfigRes extends AndroidMessage<GetIdentifyCardConfigRes, Builder> {
    public static final ProtoAdapter<GetIdentifyCardConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<GetIdentifyCardConfigRes> CREATOR = null;
    public static final Boolean DEFAULT_SAME_VERSION = null;
    public static final String DEFAULT_VERSION = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.usercard.CardConf#ADAPTER", label = WireField.Label.REPEATED, tag = 15)
    public final List<CardConf> custom_medal_conf;

    @WireField(adapter = "net.ihago.money.api.usercard.CardConfList#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 30)
    public final Map<Integer, CardConfList> extra_card_conf;

    @WireField(adapter = "net.ihago.money.api.usercard.CardConf#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public final List<CardConf> family_conf;

    @WireField(adapter = "net.ihago.money.api.usercard.CardConf#ADAPTER", label = WireField.Label.REPEATED, tag = 13)
    public final List<CardConf> family_member_conf;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 100)
    public final List<Integer> ignore_medal_ids;

    @WireField(adapter = "net.ihago.money.api.usercard.CardConf#ADAPTER", label = WireField.Label.REPEATED, tag = 20)
    public final List<CardConf> noble_conf;

    @WireField(adapter = "net.ihago.money.api.usercard.CardConf#ADAPTER", label = WireField.Label.REPEATED, tag = 23)
    public final List<CardConf> nt_user_level_conf;

    @WireField(adapter = "net.ihago.money.api.usercard.CardConf#ADAPTER", label = WireField.Label.REPEATED, tag = 14)
    public final List<CardConf> operate_medal_conf;

    @WireField(adapter = "net.ihago.money.api.usercard.CardConf#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<CardConf> pay_level_conf;

    @WireField(adapter = "net.ihago.money.api.usercard.CardConf#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<CardConf> recharge_conf;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = CrashConfig.DEFAULT_MAX_NO_OF_LINES)
    public final Boolean same_version;

    @WireField(adapter = "net.ihago.money.api.usercard.CardConf#ADAPTER", label = WireField.Label.REPEATED, tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final List<CardConf> user_level_conf;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 201)
    public final String version;

    @WireField(adapter = "net.ihago.money.api.usercard.CardConf#ADAPTER", label = WireField.Label.REPEATED, tag = 21)
    public final List<CardConf> vid_conf;

    @WireField(adapter = "net.ihago.money.api.usercard.CardConf#ADAPTER", label = WireField.Label.REPEATED, tag = 24)
    public final List<CardConf> vip_shading_conf;

    public static final class Builder extends Message.Builder<GetIdentifyCardConfigRes, Builder> {
        public List<CardConf> custom_medal_conf;
        public Map<Integer, CardConfList> extra_card_conf;
        public List<CardConf> family_conf;
        public List<CardConf> family_member_conf;
        public List<Integer> ignore_medal_ids;
        public List<CardConf> noble_conf;
        public List<CardConf> nt_user_level_conf;
        public List<CardConf> operate_medal_conf;
        public List<CardConf> pay_level_conf;
        public List<CardConf> recharge_conf;
        public Result result;
        public boolean same_version;
        public List<CardConf> user_level_conf;
        public String version;
        public List<CardConf> vid_conf;
        public List<CardConf> vip_shading_conf;

        public Builder() {
            this.pay_level_conf = Internal.newMutableList();
            this.recharge_conf = Internal.newMutableList();
            this.family_conf = Internal.newMutableList();
            this.family_member_conf = Internal.newMutableList();
            this.operate_medal_conf = Internal.newMutableList();
            this.custom_medal_conf = Internal.newMutableList();
            this.noble_conf = Internal.newMutableList();
            this.vid_conf = Internal.newMutableList();
            this.user_level_conf = Internal.newMutableList();
            this.nt_user_level_conf = Internal.newMutableList();
            this.vip_shading_conf = Internal.newMutableList();
            this.extra_card_conf = Internal.newMutableMap();
            this.ignore_medal_ids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetIdentifyCardConfigRes build() {
            return new GetIdentifyCardConfigRes(this, super.buildUnknownFields());
        }

        public Builder custom_medal_conf(List<CardConf> r1) {
            Internal.checkElementsNotNull(r1);
            this.custom_medal_conf = r1;
            return this;
        }

        public Builder extra_card_conf(Map<Integer, CardConfList> r1) {
            Internal.checkElementsNotNull(r1);
            this.extra_card_conf = r1;
            return this;
        }

        public Builder family_conf(List<CardConf> r1) {
            Internal.checkElementsNotNull(r1);
            this.family_conf = r1;
            return this;
        }

        public Builder family_member_conf(List<CardConf> r1) {
            Internal.checkElementsNotNull(r1);
            this.family_member_conf = r1;
            return this;
        }

        public Builder ignore_medal_ids(List<Integer> r1) {
            Internal.checkElementsNotNull(r1);
            this.ignore_medal_ids = r1;
            return this;
        }

        public Builder noble_conf(List<CardConf> r1) {
            Internal.checkElementsNotNull(r1);
            this.noble_conf = r1;
            return this;
        }

        public Builder nt_user_level_conf(List<CardConf> r1) {
            Internal.checkElementsNotNull(r1);
            this.nt_user_level_conf = r1;
            return this;
        }

        public Builder operate_medal_conf(List<CardConf> r1) {
            Internal.checkElementsNotNull(r1);
            this.operate_medal_conf = r1;
            return this;
        }

        public Builder pay_level_conf(List<CardConf> r1) {
            Internal.checkElementsNotNull(r1);
            this.pay_level_conf = r1;
            return this;
        }

        public Builder recharge_conf(List<CardConf> r1) {
            Internal.checkElementsNotNull(r1);
            this.recharge_conf = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder same_version(Boolean r1) {
            this.same_version = r1.booleanValue();
            return this;
        }

        public Builder user_level_conf(List<CardConf> r1) {
            Internal.checkElementsNotNull(r1);
            this.user_level_conf = r1;
            return this;
        }

        public Builder version(String r1) {
            this.version = r1;
            return this;
        }

        public Builder vid_conf(List<CardConf> r1) {
            Internal.checkElementsNotNull(r1);
            this.vid_conf = r1;
            return this;
        }

        public Builder vip_shading_conf(List<CardConf> r1) {
            Internal.checkElementsNotNull(r1);
            this.vip_shading_conf = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetIdentifyCardConfigRes> r0 = ProtoAdapter.newMessageAdapter(GetIdentifyCardConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SAME_VERSION = Boolean.FALSE;
    }

    public GetIdentifyCardConfigRes(Builder r2, ByteString r3) {
        super(ADAPTER, r3);
        this.result = r2.result;
        this.pay_level_conf = Internal.immutableCopyOf("pay_level_conf", r2.pay_level_conf);
        this.recharge_conf = Internal.immutableCopyOf("recharge_conf", r2.recharge_conf);
        this.family_conf = Internal.immutableCopyOf("family_conf", r2.family_conf);
        this.family_member_conf = Internal.immutableCopyOf("family_member_conf", r2.family_member_conf);
        this.operate_medal_conf = Internal.immutableCopyOf("operate_medal_conf", r2.operate_medal_conf);
        this.custom_medal_conf = Internal.immutableCopyOf("custom_medal_conf", r2.custom_medal_conf);
        this.noble_conf = Internal.immutableCopyOf("noble_conf", r2.noble_conf);
        this.vid_conf = Internal.immutableCopyOf("vid_conf", r2.vid_conf);
        this.user_level_conf = Internal.immutableCopyOf("user_level_conf", r2.user_level_conf);
        this.nt_user_level_conf = Internal.immutableCopyOf("nt_user_level_conf", r2.nt_user_level_conf);
        this.vip_shading_conf = Internal.immutableCopyOf("vip_shading_conf", r2.vip_shading_conf);
        this.extra_card_conf = Internal.immutableCopyOf("extra_card_conf", r2.extra_card_conf);
        this.ignore_medal_ids = Internal.immutableCopyOf("ignore_medal_ids", r2.ignore_medal_ids);
        this.same_version = Boolean.valueOf(r2.same_version);
        this.version = r2.version;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetIdentifyCardConfigRes) == true) goto L8;
        return false;
    L8:
        GetIdentifyCardConfigRes r6 = (GetIdentifyCardConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L43:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L43;
        if (this.pay_level_conf.equals(r6.pay_level_conf) == false) goto L43;
        if (this.recharge_conf.equals(r6.recharge_conf) == false) goto L43;
        if (this.family_conf.equals(r6.family_conf) == false) goto L43;
        if (this.family_member_conf.equals(r6.family_member_conf) == false) goto L43;
        if (this.operate_medal_conf.equals(r6.operate_medal_conf) == false) goto L43;
        if (this.custom_medal_conf.equals(r6.custom_medal_conf) == false) goto L43;
        if (this.noble_conf.equals(r6.noble_conf) == false) goto L43;
        if (this.vid_conf.equals(r6.vid_conf) == false) goto L43;
        if (this.user_level_conf.equals(r6.user_level_conf) == false) goto L43;
        if (this.nt_user_level_conf.equals(r6.nt_user_level_conf) == false) goto L43;
        if (this.vip_shading_conf.equals(r6.vip_shading_conf) == false) goto L43;
        if (this.extra_card_conf.equals(r6.extra_card_conf) == false) goto L43;
        if (this.ignore_medal_ids.equals(r6.ignore_medal_ids) == false) goto L43;
        if (Internal.equals(this.same_version, r6.same_version) == false) goto L43;
        if (Internal.equals(this.version, r6.version) == false) goto L43;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((((((((((((((((((((((((((r1 + r4) * 37) + this.pay_level_conf.hashCode()) * 37) + this.recharge_conf.hashCode()) * 37) + this.family_conf.hashCode()) * 37) + this.family_member_conf.hashCode()) * 37) + this.operate_medal_conf.hashCode()) * 37) + this.custom_medal_conf.hashCode()) * 37) + this.noble_conf.hashCode()) * 37) + this.vid_conf.hashCode()) * 37) + this.user_level_conf.hashCode()) * 37) + this.nt_user_level_conf.hashCode()) * 37) + this.vip_shading_conf.hashCode()) * 37) + this.extra_card_conf.hashCode()) * 37) + this.ignore_medal_ids.hashCode()) * 37;
        Boolean r6 = this.same_version;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.version;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.result = this.result;
        r0.pay_level_conf = Internal.copyOf(this.pay_level_conf);
        r0.recharge_conf = Internal.copyOf(this.recharge_conf);
        r0.family_conf = Internal.copyOf(this.family_conf);
        r0.family_member_conf = Internal.copyOf(this.family_member_conf);
        r0.operate_medal_conf = Internal.copyOf(this.operate_medal_conf);
        r0.custom_medal_conf = Internal.copyOf(this.custom_medal_conf);
        r0.noble_conf = Internal.copyOf(this.noble_conf);
        r0.vid_conf = Internal.copyOf(this.vid_conf);
        r0.user_level_conf = Internal.copyOf(this.user_level_conf);
        r0.nt_user_level_conf = Internal.copyOf(this.nt_user_level_conf);
        r0.vip_shading_conf = Internal.copyOf(this.vip_shading_conf);
        r0.extra_card_conf = Internal.copyOf(this.extra_card_conf);
        r0.ignore_medal_ids = Internal.copyOf(this.ignore_medal_ids);
        r0.same_version = this.same_version.booleanValue();
        r0.version = this.version;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
