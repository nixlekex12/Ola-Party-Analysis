package net.ihago.money.api.giftpanel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GiftAd3dDesc extends AndroidMessage<GiftAd3dDesc, Builder> {
    public static final ProtoAdapter<GiftAd3dDesc> ADAPTER = null;
    public static final Parcelable.Creator<GiftAd3dDesc> CREATOR = null;
    public static final Long DEFAULT_AD_ACT_ID = null;
    public static final String DEFAULT_AD_CUS_PARAM = "";
    public static final Long DEFAULT_AD_LOC_ID = null;
    public static final Long DEFAULT_COUNT_DOWN = null;
    public static final String DEFAULT_LEFT_PIC = "";
    public static final String DEFAULT_MIDDLE_TEXT = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long ad_act_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String ad_cus_param;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long ad_loc_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long count_down;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String left_pic;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String middle_text;

    public static final class Builder extends Message.Builder<GiftAd3dDesc, Builder> {
        public long ad_act_id;
        public String ad_cus_param;
        public long ad_loc_id;
        public long count_down;
        public String left_pic;
        public String middle_text;

        public Builder() {
        }

        public Builder ad_act_id(Long r3) {
            this.ad_act_id = r3.longValue();
            return this;
        }

        public Builder ad_cus_param(String r1) {
            this.ad_cus_param = r1;
            return this;
        }

        public Builder ad_loc_id(Long r3) {
            this.ad_loc_id = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GiftAd3dDesc build() {
            return new GiftAd3dDesc(this.left_pic, this.middle_text, Long.valueOf(this.ad_loc_id), Long.valueOf(this.ad_act_id), this.ad_cus_param, Long.valueOf(this.count_down), super.buildUnknownFields());
        }

        public Builder count_down(Long r3) {
            this.count_down = r3.longValue();
            return this;
        }

        public Builder left_pic(String r1) {
            this.left_pic = r1;
            return this;
        }

        public Builder middle_text(String r1) {
            this.middle_text = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GiftAd3dDesc> r0 = ProtoAdapter.newMessageAdapter(GiftAd3dDesc.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_AD_LOC_ID = 0L;
        DEFAULT_AD_ACT_ID = 0L;
        DEFAULT_COUNT_DOWN = 0L;
    }

    public GiftAd3dDesc(String r9, String r10, Long r11, Long r12, String r13, Long r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GiftAd3dDesc(String r2, String r3, Long r4, Long r5, String r6, Long r7, ByteString r8) {
        super(ADAPTER, r8);
        this.left_pic = r2;
        this.middle_text = r3;
        this.ad_loc_id = r4;
        this.ad_act_id = r5;
        this.ad_cus_param = r6;
        this.count_down = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GiftAd3dDesc) == true) goto L8;
        return false;
    L8:
        GiftAd3dDesc r6 = (GiftAd3dDesc) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.left_pic, r6.left_pic) == false) goto L23;
        if (Internal.equals(this.middle_text, r6.middle_text) == false) goto L23;
        if (Internal.equals(this.ad_loc_id, r6.ad_loc_id) == false) goto L23;
        if (Internal.equals(this.ad_act_id, r6.ad_act_id) == false) goto L23;
        if (Internal.equals(this.ad_cus_param, r6.ad_cus_param) == false) goto L23;
        if (Internal.equals(this.count_down, r6.count_down) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.left_pic;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.middle_text;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.ad_loc_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.ad_act_id;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.ad_cus_param;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.count_down;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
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
    L29:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.left_pic = this.left_pic;
        r0.middle_text = this.middle_text;
        r0.ad_loc_id = this.ad_loc_id.longValue();
        r0.ad_act_id = this.ad_act_id.longValue();
        r0.ad_cus_param = this.ad_cus_param;
        r0.count_down = this.count_down.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
