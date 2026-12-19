package net.ihago.money.api.family;

import android.os.Parcelable;
import biz.CInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetUpgradeRewardRes extends AndroidMessage<GetUpgradeRewardRes, Builder> {
    public static final ProtoAdapter<GetUpgradeRewardRes> ADAPTER = null;
    public static final Parcelable.Creator<GetUpgradeRewardRes> CREATOR = null;
    public static final String DEFAULT_FAMILY_BIG_MEDAL = "";
    public static final String DEFAULT_JUM_URL = "";
    public static final Long DEFAULT_LV = null;
    public static final String DEFAULT_LV_NAME = "";
    public static final Boolean DEFAULT_UPGRADE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.CInfo#ADAPTER", tag = 12)
    public final CInfo cinfo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String family_big_medal;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final String jum_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long lv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String lv_name;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean upgrade;

    public static final class Builder extends Message.Builder<GetUpgradeRewardRes, Builder> {
        public CInfo cinfo;
        public String family_big_medal;
        public String jum_url;
        public long lv;
        public String lv_name;
        public Result result;
        public boolean upgrade;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUpgradeRewardRes build() {
            return new GetUpgradeRewardRes(this.result, Boolean.valueOf(this.upgrade), this.cinfo, Long.valueOf(this.lv), this.lv_name, this.family_big_medal, this.jum_url, super.buildUnknownFields());
        }

        public Builder cinfo(CInfo r1) {
            this.cinfo = r1;
            return this;
        }

        public Builder family_big_medal(String r1) {
            this.family_big_medal = r1;
            return this;
        }

        public Builder jum_url(String r1) {
            this.jum_url = r1;
            return this;
        }

        public Builder lv(Long r3) {
            this.lv = r3.longValue();
            return this;
        }

        public Builder lv_name(String r1) {
            this.lv_name = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder upgrade(Boolean r1) {
            this.upgrade = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetUpgradeRewardRes> r0 = ProtoAdapter.newMessageAdapter(GetUpgradeRewardRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UPGRADE = Boolean.FALSE;
        DEFAULT_LV = 0L;
    }

    public GetUpgradeRewardRes(Result r10, Boolean r11, CInfo r12, Long r13, String r14, String r15, String r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GetUpgradeRewardRes(Result r2, Boolean r3, CInfo r4, Long r5, String r6, String r7, String r8, ByteString r9) {
        super(ADAPTER, r9);
        this.result = r2;
        this.upgrade = r3;
        this.cinfo = r4;
        this.lv = r5;
        this.lv_name = r6;
        this.family_big_medal = r7;
        this.jum_url = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUpgradeRewardRes) == true) goto L8;
        return false;
    L8:
        GetUpgradeRewardRes r6 = (GetUpgradeRewardRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L25;
        if (Internal.equals(this.upgrade, r6.upgrade) == false) goto L25;
        if (Internal.equals(this.cinfo, r6.cinfo) == false) goto L25;
        if (Internal.equals(this.lv, r6.lv) == false) goto L25;
        if (Internal.equals(this.lv_name, r6.lv_name) == false) goto L25;
        if (Internal.equals(this.family_big_medal, r6.family_big_medal) == false) goto L25;
        if (Internal.equals(this.jum_url, r6.jum_url) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.upgrade;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        CInfo r9 = this.cinfo;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.lv;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.lv_name;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.family_big_medal;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.jum_url;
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
        r0.result = this.result;
        r0.upgrade = this.upgrade.booleanValue();
        r0.cinfo = this.cinfo;
        r0.lv = this.lv.longValue();
        r0.lv_name = this.lv_name;
        r0.family_big_medal = this.family_big_medal;
        r0.jum_url = this.jum_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
