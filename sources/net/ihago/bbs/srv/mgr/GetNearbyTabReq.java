package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetNearbyTabReq extends AndroidMessage<GetNearbyTabReq, Builder> {
    public static final ProtoAdapter<GetNearbyTabReq> ADAPTER = null;
    public static final Parcelable.Creator<GetNearbyTabReq> CREATOR = null;
    public static final Integer DEFAULT_AGE = null;
    public static final Float DEFAULT_LAT = null;
    public static final Float DEFAULT_LNG = null;
    public static final Long DEFAULT_SEX = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final Integer age;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 12)
    public final Float lat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", tag = 11)
    public final Float lng;

    @WireField(adapter = "common.Page#ADAPTER", tag = 1)
    public final Page page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 20)
    public final Long sex;

    public static final class Builder extends Message.Builder<GetNearbyTabReq, Builder> {
        public int age;
        public float lat;
        public float lng;
        public Page page;
        public long sex;

        public Builder() {
        }

        public Builder age(Integer r1) {
            this.age = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetNearbyTabReq build() {
            return new GetNearbyTabReq(this.page, Float.valueOf(this.lng), Float.valueOf(this.lat), Long.valueOf(this.sex), Integer.valueOf(this.age), super.buildUnknownFields());
        }

        public Builder lat(Float r1) {
            this.lat = r1.floatValue();
            return this;
        }

        public Builder lng(Float r1) {
            this.lng = r1.floatValue();
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder sex(Long r3) {
            this.sex = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetNearbyTabReq> r0 = ProtoAdapter.newMessageAdapter(GetNearbyTabReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Float r1 = Float.valueOf(0.0f);
        DEFAULT_LNG = r1;
        DEFAULT_LAT = r1;
        DEFAULT_SEX = 0L;
        DEFAULT_AGE = 0;
    }

    public GetNearbyTabReq(Page r8, Float r9, Float r10, Long r11, Integer r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetNearbyTabReq(Page r2, Float r3, Float r4, Long r5, Integer r6, ByteString r7) {
        super(ADAPTER, r7);
        this.page = r2;
        this.lng = r3;
        this.lat = r4;
        this.sex = r5;
        this.age = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetNearbyTabReq) == true) goto L8;
        return false;
    L8:
        GetNearbyTabReq r6 = (GetNearbyTabReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.page, r6.page) == false) goto L21;
        if (Internal.equals(this.lng, r6.lng) == false) goto L21;
        if (Internal.equals(this.lat, r6.lat) == false) goto L21;
        if (Internal.equals(this.sex, r6.sex) == false) goto L21;
        if (Internal.equals(this.age, r6.age) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Page r2 = this.page;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Float r6 = this.lng;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Float r9 = this.lat;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.sex;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.age;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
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
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.page = this.page;
        r0.lng = this.lng.floatValue();
        r0.lat = this.lat.floatValue();
        r0.sex = this.sex.longValue();
        r0.age = this.age.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
