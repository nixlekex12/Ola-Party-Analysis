package net.ihago.money.api.giftpanel;

import android.os.Parcelable;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import common.Result;
import okio.ByteString;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes11.dex */
public final class GetGiftDescriptionRes extends AndroidMessage<GetGiftDescriptionRes, Builder> {
    public static final ProtoAdapter<GetGiftDescriptionRes> ADAPTER = null;
    public static final Parcelable.Creator<GetGiftDescriptionRes> CREATOR = null;
    public static final Integer DEFAULT_GIFT_ID = null;
    public static final Integer DEFAULT_GIFT_PANEL_TYPE = null;
    public static final Boolean DEFAULT_HAS_ACT_TEXT = null;
    public static final String DEFAULT_JUMP_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.giftpanel.GiftAd3dDesc#ADAPTER", tag = TJ.FLAG_FORCESSE2)
    public final GiftAd3dDesc ad3d_desc;

    @WireField(adapter = "net.ihago.money.api.giftpanel.BlindGiftDesc#ADAPTER", tag = 33)
    public final BlindGiftDesc blind_desc;

    @WireField(adapter = "net.ihago.money.api.giftpanel.GiftBoxDesc#ADAPTER", tag = 30)
    public final GiftBoxDesc box_desc;

    @WireField(adapter = "net.ihago.money.api.giftpanel.GiftDescWithComponent#ADAPTER", tag = 12)
    public final GiftDescWithComponent component;

    @WireField(adapter = "net.ihago.money.api.giftpanel.GiftDescription#ADAPTER", tag = 11)
    public final GiftDescription description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 20)
    public final Integer gift_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final Integer gift_panel_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean has_act_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 21)
    public final String jump_url;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.money.api.giftpanel.GiftSvgDesc#ADAPTER", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final GiftSvgDesc svg_desc;

    @WireField(adapter = "net.ihago.money.api.giftpanel.GiftSvgDescV2#ADAPTER", tag = 34)
    public final GiftSvgDescV2 svg_desc_v2;

    public static final class Builder extends Message.Builder<GetGiftDescriptionRes, Builder> {
        public GiftAd3dDesc ad3d_desc;
        public BlindGiftDesc blind_desc;
        public GiftBoxDesc box_desc;
        public GiftDescWithComponent component;
        public GiftDescription description;
        public int gift_id;
        public int gift_panel_type;
        public boolean has_act_text;
        public String jump_url;
        public Result result;
        public GiftSvgDesc svg_desc;
        public GiftSvgDescV2 svg_desc_v2;

        public Builder() {
        }

        public Builder ad3d_desc(GiftAd3dDesc r1) {
            this.ad3d_desc = r1;
            return this;
        }

        public Builder blind_desc(BlindGiftDesc r1) {
            this.blind_desc = r1;
            return this;
        }

        public Builder box_desc(GiftBoxDesc r1) {
            this.box_desc = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGiftDescriptionRes build() {
            return new GetGiftDescriptionRes(this.result, Boolean.valueOf(this.has_act_text), this.description, this.component, Integer.valueOf(this.gift_id), this.jump_url, Integer.valueOf(this.gift_panel_type), this.box_desc, this.svg_desc, this.ad3d_desc, this.blind_desc, this.svg_desc_v2, super.buildUnknownFields());
        }

        public Builder component(GiftDescWithComponent r1) {
            this.component = r1;
            return this;
        }

        public Builder description(GiftDescription r1) {
            this.description = r1;
            return this;
        }

        public Builder gift_id(Integer r1) {
            this.gift_id = r1.intValue();
            return this;
        }

        public Builder gift_panel_type(Integer r1) {
            this.gift_panel_type = r1.intValue();
            return this;
        }

        public Builder has_act_text(Boolean r1) {
            this.has_act_text = r1.booleanValue();
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder svg_desc(GiftSvgDesc r1) {
            this.svg_desc = r1;
            return this;
        }

        public Builder svg_desc_v2(GiftSvgDescV2 r1) {
            this.svg_desc_v2 = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetGiftDescriptionRes> r0 = ProtoAdapter.newMessageAdapter(GetGiftDescriptionRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_HAS_ACT_TEXT = Boolean.FALSE;
        DEFAULT_GIFT_ID = 0;
        DEFAULT_GIFT_PANEL_TYPE = 0;
    }

    public GetGiftDescriptionRes(Result r15, Boolean r16, GiftDescription r17, GiftDescWithComponent r18, Integer r19, String r20, Integer r21, GiftBoxDesc r22, GiftSvgDesc r23, GiftAd3dDesc r24, BlindGiftDesc r25, GiftSvgDescV2 r26) {
        this(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, ByteString.EMPTY);
    }

    public GetGiftDescriptionRes(Result r2, Boolean r3, GiftDescription r4, GiftDescWithComponent r5, Integer r6, String r7, Integer r8, GiftBoxDesc r9, GiftSvgDesc r10, GiftAd3dDesc r11, BlindGiftDesc r12, GiftSvgDescV2 r13, ByteString r14) {
        super(ADAPTER, r14);
        this.result = r2;
        this.has_act_text = r3;
        this.description = r4;
        this.component = r5;
        this.gift_id = r6;
        this.jump_url = r7;
        this.gift_panel_type = r8;
        this.box_desc = r9;
        this.svg_desc = r10;
        this.ad3d_desc = r11;
        this.blind_desc = r12;
        this.svg_desc_v2 = r13;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGiftDescriptionRes) == true) goto L8;
        return false;
    L8:
        GetGiftDescriptionRes r6 = (GetGiftDescriptionRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L35:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L35;
        if (Internal.equals(this.has_act_text, r6.has_act_text) == false) goto L35;
        if (Internal.equals(this.description, r6.description) == false) goto L35;
        if (Internal.equals(this.component, r6.component) == false) goto L35;
        if (Internal.equals(this.gift_id, r6.gift_id) == false) goto L35;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L35;
        if (Internal.equals(this.gift_panel_type, r6.gift_panel_type) == false) goto L35;
        if (Internal.equals(this.box_desc, r6.box_desc) == false) goto L35;
        if (Internal.equals(this.svg_desc, r6.svg_desc) == false) goto L35;
        if (Internal.equals(this.ad3d_desc, r6.ad3d_desc) == false) goto L35;
        if (Internal.equals(this.blind_desc, r6.blind_desc) == false) goto L35;
        if (Internal.equals(this.svg_desc_v2, r6.svg_desc_v2) == false) goto L35;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L53;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.has_act_text;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        GiftDescription r9 = this.description;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        GiftDescWithComponent r12 = this.component;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.gift_id;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.jump_url;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Integer r21 = this.gift_panel_type;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        GiftBoxDesc r24 = this.box_desc;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        GiftSvgDesc r27 = this.svg_desc;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        GiftAd3dDesc r30 = this.ad3d_desc;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        BlindGiftDesc r33 = this.blind_desc;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        GiftSvgDescV2 r36 = this.svg_desc_v2;
        if (r36 == null) goto L51;
        r3 = r36.hashCode();
    L51:
        int r37 = r35 + r3;
        this.hashCode = r37;
        return r37;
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
    L53:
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
        r0.has_act_text = this.has_act_text.booleanValue();
        r0.description = this.description;
        r0.component = this.component;
        r0.gift_id = this.gift_id.intValue();
        r0.jump_url = this.jump_url;
        r0.gift_panel_type = this.gift_panel_type.intValue();
        r0.box_desc = this.box_desc;
        r0.svg_desc = this.svg_desc;
        r0.ad3d_desc = this.ad3d_desc;
        r0.blind_desc = this.blind_desc;
        r0.svg_desc_v2 = this.svg_desc_v2;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
