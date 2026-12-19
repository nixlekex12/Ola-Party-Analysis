package net.ihago.ymicro.srv.adstrategy;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetJointOpGameAdStategyRes extends AndroidMessage<GetJointOpGameAdStategyRes, Builder> {
    public static final ProtoAdapter<GetJointOpGameAdStategyRes> ADAPTER = null;
    public static final Parcelable.Creator<GetJointOpGameAdStategyRes> CREATOR = null;
    public static final String DEFAULT_AD_ID = "";
    public static final Long DEFAULT_DAILY_PLAY_LIMIT = null;
    public static final Long DEFAULT_LOCATION_ID = null;
    public static final Boolean DEFAULT_NO_NEED_TO_PLAY_ADS = null;
    public static final Long DEFAULT_PLAY_INTERVAL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String ad_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long daily_play_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 15)
    public final Long location_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 13)
    public final Boolean no_need_to_play_ads;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long play_interval;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetJointOpGameAdStategyRes, Builder> {
        public String ad_id;
        public long daily_play_limit;
        public long location_id;
        public boolean no_need_to_play_ads;
        public long play_interval;
        public Result result;

        public Builder() {
        }

        public Builder ad_id(String r1) {
            this.ad_id = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetJointOpGameAdStategyRes build() {
            return new GetJointOpGameAdStategyRes(this.result, Long.valueOf(this.daily_play_limit), Long.valueOf(this.play_interval), Boolean.valueOf(this.no_need_to_play_ads), this.ad_id, Long.valueOf(this.location_id), super.buildUnknownFields());
        }

        public Builder daily_play_limit(Long r3) {
            this.daily_play_limit = r3.longValue();
            return this;
        }

        public Builder location_id(Long r3) {
            this.location_id = r3.longValue();
            return this;
        }

        public Builder no_need_to_play_ads(Boolean r1) {
            this.no_need_to_play_ads = r1.booleanValue();
            return this;
        }

        public Builder play_interval(Long r3) {
            this.play_interval = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetJointOpGameAdStategyRes> r0 = ProtoAdapter.newMessageAdapter(GetJointOpGameAdStategyRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_DAILY_PLAY_LIMIT = 0L;
        DEFAULT_PLAY_INTERVAL = 0L;
        DEFAULT_NO_NEED_TO_PLAY_ADS = Boolean.FALSE;
        DEFAULT_LOCATION_ID = 0L;
    }

    public GetJointOpGameAdStategyRes(Result r9, Long r10, Long r11, Boolean r12, String r13, Long r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetJointOpGameAdStategyRes(Result r2, Long r3, Long r4, Boolean r5, String r6, Long r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.daily_play_limit = r3;
        this.play_interval = r4;
        this.no_need_to_play_ads = r5;
        this.ad_id = r6;
        this.location_id = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetJointOpGameAdStategyRes) == true) goto L8;
        return false;
    L8:
        GetJointOpGameAdStategyRes r6 = (GetJointOpGameAdStategyRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.daily_play_limit, r6.daily_play_limit) == false) goto L23;
        if (Internal.equals(this.play_interval, r6.play_interval) == false) goto L23;
        if (Internal.equals(this.no_need_to_play_ads, r6.no_need_to_play_ads) == false) goto L23;
        if (Internal.equals(this.ad_id, r6.ad_id) == false) goto L23;
        if (Internal.equals(this.location_id, r6.location_id) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.daily_play_limit;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.play_interval;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.no_need_to_play_ads;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.ad_id;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.location_id;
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
        r0.result = this.result;
        r0.daily_play_limit = this.daily_play_limit.longValue();
        r0.play_interval = this.play_interval.longValue();
        r0.no_need_to_play_ads = this.no_need_to_play_ads.booleanValue();
        r0.ad_id = this.ad_id;
        r0.location_id = this.location_id.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
